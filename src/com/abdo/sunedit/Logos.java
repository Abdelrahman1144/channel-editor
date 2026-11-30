package com.abdo.sunedit;

import android.content.Context;
import android.graphics.*;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.MessageDigest;
import java.util.*;
import java.util.concurrent.*;

/** Channel logos by name. Index (name -> image URL) is bundled from the open iptv-org database; images are downloaded on demand and cached on disk. */
public class Logos {
    static Map<String, String> idx;
    static final Map<String, Bitmap> mem = new LinkedHashMap<String, Bitmap>(200, 0.75f, true) {
        protected boolean removeEldestEntry(Map.Entry<String, Bitmap> e) { return size() > 300; }
    };
    static final Set<String> failed = Collections.synchronizedSet(new HashSet<String>());
    static final ExecutorService ex = Executors.newFixedThreadPool(3);
    static final Handler ui = new Handler(Looper.getMainLooper());

    static synchronized void init(Context c) {
        if (idx != null) return;
        idx = new HashMap<>();
        try {
            BufferedReader r = new BufferedReader(new InputStreamReader(c.getAssets().open("logos.tsv"), "UTF-8"));
            String l;
            while ((l = r.readLine()) != null) {
                int t = l.indexOf('\t');
                if (t > 0) idx.put(l.substring(0, t), "https://" + l.substring(t + 1));
            }
            r.close();
        } catch (Exception e) { }
    }

    public static String norm(String s) {
        s = s.toLowerCase(Locale.ROOT);
        s = s.replaceAll("[\\u064b-\\u0652\\u0640]", "");
        s = s.replaceAll("[^a-z0-9\\u0600-\\u06ff]+", " ");
        s = s.replaceAll("\\b(hd|sd|fhd|uhd|4k|tv|channel|television)\\b", " ");
        return s.replaceAll("\\s+", "");
    }

    static String find(String name) {
        String k = norm(Arab.clean(name));
        if (k.length() < 3) return null;
        String u = idx.get(k);
        if (u == null) u = idx.get(k.replaceAll("[0-9]+$", ""));
        return u;
    }

    static Bitmap placeholder(Context c, String name) {
        int s = (int) (44 * c.getResources().getDisplayMetrics().density);
        Bitmap b = Bitmap.createBitmap(s, s, Bitmap.Config.ARGB_8888);
        Canvas cv = new Canvas(b);
        Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
        p.setColor(0xFFEDE7FB);
        cv.drawRoundRect(new RectF(0, 0, s, s), s * 0.25f, s * 0.25f, p);
        String t = Arab.clean(name).trim();
        String ch = t.isEmpty() ? "?" : t.substring(0, t.offsetByCodePoints(0, 1));
        p.setColor(0xFF7C4DDB);
        p.setTextSize(s * 0.5f);
        p.setTextAlign(Paint.Align.CENTER);
        p.setTypeface(Typeface.DEFAULT_BOLD);
        cv.drawText(ch, s / 2f, s / 2f + s * 0.18f, p);
        return b;
    }

    public static void into(final Context c, final ImageView iv, final String name) {
        init(c);
        iv.setTag(name);
        final String url = find(name);
        if (url == null || failed.contains(url)) { iv.setImageBitmap(placeholder(c, name)); return; }
        Bitmap m;
        synchronized (mem) { m = mem.get(url); }
        if (m != null) { iv.setImageBitmap(m); return; }
        iv.setImageBitmap(placeholder(c, name));
        ex.execute(() -> {
            Bitmap b = load(c, url);
            if (b == null) { failed.add(url); return; }
            synchronized (mem) { mem.put(url, b); }
            ui.post(() -> { if (name.equals(iv.getTag())) iv.setImageBitmap(b); });
        });
    }

    static Bitmap load(Context c, String url) {
        try {
            File dir = new File(c.getCacheDir(), "logos");
            dir.mkdirs();
            byte[] h = MessageDigest.getInstance("MD5").digest(url.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder();
            for (byte x : h) sb.append(String.format("%02x", x));
            File f = new File(dir, sb.toString());
            if (!f.exists()) {
                HttpURLConnection con = (HttpURLConnection) new URL(url).openConnection();
                con.setConnectTimeout(6000);
                con.setReadTimeout(8000);
                con.setRequestProperty("User-Agent", "Mozilla/5.0");
                if (con.getResponseCode() != 200) return null;
                InputStream in = con.getInputStream();
                File tmp = new File(dir, sb + ".tmp");
                OutputStream o = new FileOutputStream(tmp);
                byte[] buf = new byte[16384];
                int n, tot = 0;
                while ((n = in.read(buf)) > 0) { o.write(buf, 0, n); tot += n; if (tot > 2_000_000) { o.close(); tmp.delete(); return null; } }
                o.close(); in.close();
                tmp.renameTo(f);
            }
            BitmapFactory.Options op = new BitmapFactory.Options();
            op.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(f.getPath(), op);
            int ss = 1;
            while (op.outWidth / ss > 200) ss *= 2;
            op = new BitmapFactory.Options();
            op.inSampleSize = ss;
            return BitmapFactory.decodeFile(f.getPath(), op);
        } catch (Exception e) { return null; }
    }

    public static String urlFor(Context c, String name) { init(c); return find(name); }

    /** Download one logo into the disk cache. Returns true if available afterwards. */
    public static boolean fetch(Context c, String url) {
        Bitmap b = load(c, url);
        if (b == null) return false;
        synchronized (mem) { mem.put(url, b); }
        return true;
    }
}
