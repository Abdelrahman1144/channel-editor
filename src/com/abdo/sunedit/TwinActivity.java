package com.abdo.sunedit;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;

import java.io.*;
import java.util.*;

/** Editor for Twin-type receivers: SQLite channel database. Works on a private copy, saves to a NEW file. */
public class TwinActivity extends Activity {
    static final int REQ_SAVE = 7;
    SQLiteDatabase sq;
    File work;
    boolean radio = false, dirty = false;
    String query = "";
    List<long[]> rows = new ArrayList<>(); // id
    List<String> names = new ArrayList<>();
    List<String> sats = new ArrayList<>();
    BaseAdapter ad;
    TextView info, tabTv, tabRadio;
    String fileName;

    int dp(int v) { return (int) (v * getResources().getDisplayMetrics().density + 0.5f); }

    GradientDrawable rr(int c, int r) { GradientDrawable g = new GradientDrawable(); g.setColor(c); g.setCornerRadius(dp(r)); return g; }

    TextView btn(String s, boolean filled) {
        TextView t = new TextView(this);
        t.setText(s); t.setTextSize(14); t.setGravity(Gravity.CENTER);
        t.setTypeface(Typeface.DEFAULT_BOLD);
        t.setTextColor(filled ? 0xFFFFFFFF : Theme.PUR);
        t.setBackground(rr(filled ? Theme.PUR : Theme.PUR_L, 12));
        t.setPadding(dp(10), dp(10), dp(10), dp(10));
        return t;
    }

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setTheme(Theme.dark(this) ? android.R.style.Theme_Material_NoActionBar : android.R.style.Theme_Material_Light_NoActionBar);
        Theme.apply(this);
        String path = getIntent().getStringExtra("path");
        fileName = getIntent().getStringExtra("name");
        work = new File(path);
        try {
            sq = SQLiteDatabase.openDatabase(work.getPath(), null, SQLiteDatabase.OPEN_READWRITE);
            sq.rawQuery("select count(*) from program_table", null).close();
        } catch (Exception e) {
            Toast.makeText(this, "تعذر فتح قاعدة البيانات: " + e.getMessage(), Toast.LENGTH_LONG).show();
            finish();
            return;
        }
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        Theme.applyBackground(root);
        root.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        root.setFitsSystemWindows(true);
        root.setPadding(dp(10), dp(14), dp(10), dp(10));
        TextView ttl = new TextView(this);
        ttl.setText("توين: " + fileName);
        ttl.setTextSize(18); ttl.setTypeface(Typeface.DEFAULT_BOLD); ttl.setTextColor(Theme.TXT);
        root.addView(ttl);
        TextView warn = new TextView(this);
        warn.setText("الملف الأصلي لا يتغيّر، والحفظ بملف جديد.");
        warn.setTextSize(12); warn.setTextColor(Theme.MUT);
        root.addView(warn);
        LinearLayout tabs = new LinearLayout(this);
        tabs.setPadding(0, dp(8), 0, dp(4));
        tabTv = btn("تلفزيون", true);
        tabRadio = btn("راديو", false);
        LinearLayout.LayoutParams tp = new LinearLayout.LayoutParams(0, -2, 1);
        tp.setMargins(dp(3), 0, dp(3), 0);
        tabs.addView(tabTv, tp); tabs.addView(tabRadio, tp);
        root.addView(tabs);
        tabTv.setOnClickListener(v -> { radio = false; tabs(); load(); });
        tabRadio.setOnClickListener(v -> { radio = true; tabs(); load(); });
        EditText s = new EditText(this);
        s.setHint("بحث بالاسم");
        s.setSingleLine(true);
        s.setBackground(rr(Theme.CARD, 12));
        s.setPadding(dp(12), dp(10), dp(12), dp(10));
        s.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence a, int x, int y, int z) { }
            public void onTextChanged(CharSequence a, int x, int y, int z) { }
            public void afterTextChanged(Editable e) { query = e.toString().trim(); load(); }
        });
        root.addView(s);
        info = new TextView(this);
        info.setTextSize(12); info.setTextColor(Theme.MUT);
        info.setPadding(dp(4), dp(6), dp(4), dp(4));
        root.addView(info);
        ListView lv = new ListView(this);
        lv.setDivider(null);
        ad = new BaseAdapter() {
            public int getCount() { return rows.size(); }
            public Object getItem(int i) { return null; }
            public long getItemId(int i) { return i; }
            public View getView(int i, View cv, ViewGroup pr) {
                LinearLayout r = new LinearLayout(TwinActivity.this);
                r.setGravity(Gravity.CENTER_VERTICAL);
                r.setBackground(rr(Theme.CARD, 12));
                r.setPadding(dp(12), dp(10), dp(8), dp(10));
                LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
                AbsListView.LayoutParams ap = new AbsListView.LayoutParams(-1, -2);
                FrameLayout w = new FrameLayout(TwinActivity.this);
                w.setPadding(0, dp(3), 0, dp(3));
                LinearLayout col = new LinearLayout(TwinActivity.this);
                col.setOrientation(LinearLayout.VERTICAL);
                TextView n = new TextView(TwinActivity.this);
                n.setText(names.get(i)); n.setTextSize(16); n.setTextColor(Theme.TXT);
                TextView sb = new TextView(TwinActivity.this);
                sb.setText(sats.get(i)); sb.setTextSize(12); sb.setTextColor(Theme.MUT);
                col.addView(n); col.addView(sb);
                ImageView lg = new ImageView(TwinActivity.this);
                Logos.into(TwinActivity.this, lg, names.get(i));
                LinearLayout.LayoutParams lgp = new LinearLayout.LayoutParams(dp(44), dp(44));
                lgp.setMargins(0, 0, dp(10), 0);
                r.addView(lg, lgp);
                r.addView(col, new LinearLayout.LayoutParams(0, -2, 1));
                TextView del = btn("حذف", false);
                final int idx = i;
                del.setOnClickListener(v -> confirmDelete(idx));
                r.addView(del);
                w.addView(r);
                w.setLayoutParams(ap);
                return w;
            }
        };
        lv.setAdapter(ad);
        lv.setOnItemClickListener((p, v, i, id) -> rename(i));
        root.addView(lv, new LinearLayout.LayoutParams(-1, 0, 1));
        LinearLayout bar = new LinearLayout(this);
        bar.setOrientation(LinearLayout.VERTICAL);
        bar.setPadding(0, dp(6), 0, 0);
        TextView bAr = btn("تعريب", false), bClean = btn("حذف اختبار/كبار", false), bLib = btn("حفظ في ملفاتي", false), bSave = btn("حفظ كملف جديد", true);
        LinearLayout row1 = new LinearLayout(this);
        LinearLayout row2 = new LinearLayout(this);
        for (TextView t : new TextView[]{bAr, bClean}) {
            LinearLayout.LayoutParams q = new LinearLayout.LayoutParams(0, -2, 1);
            q.setMargins(dp(3), 0, dp(3), 0);
            row1.addView(t, q);
        }
        for (TextView t : new TextView[]{bLib, bSave}) {
            LinearLayout.LayoutParams q = new LinearLayout.LayoutParams(0, -2, 1);
            q.setMargins(dp(3), dp(6), dp(3), 0);
            row2.addView(t, q);
        }
        bar.addView(row1);
        bar.addView(row2);
        root.addView(bar);
        bAr.setOnClickListener(v -> arabizeAll());
        bClean.setOnClickListener(v -> cleanAll());
        bLib.setOnClickListener(v -> saveToLibrary());
        bSave.setOnClickListener(v -> save());
        setContentView(root);
        Theme.applyWindow(this);
        Watermark.addToActivity(this);
        load();
    }

    void tabs() {
        tabTv.setTextColor(radio ? Theme.PUR : 0xFFFFFFFF); tabTv.setBackground(rr(radio ? Theme.PUR_L : Theme.PUR, 12));
        tabRadio.setTextColor(radio ? 0xFFFFFFFF : Theme.PUR); tabRadio.setBackground(rr(radio ? Theme.PUR : Theme.PUR_L, 12));
    }

    String satNameForTp(Map<Long, String> m, long tp) { String x = m.get(tp); return x == null ? "" : x; }

    void load() {
        rows.clear(); names.clear(); sats.clear();
        Map<Long, String> tpSat = new HashMap<>();
        Cursor c = sq.rawQuery("select t.id, s.name, t.freq, t.sym_rate, t.pol from satellite_transponder_table t left join satellite_table s on s.id=t.sat_id", null);
        while (c.moveToNext()) tpSat.put(c.getLong(0), c.getString(1) + "  " + c.getInt(2) + (c.getInt(4) == 1 ? " H " : " V ") + c.getInt(3));
        c.close();
        c = sq.rawQuery("select id, name, tp_id from program_table where tv_type=? order by disp_order, id", new String[]{radio ? "1" : "0"});
        int tot = 0;
        while (c.moveToNext()) {
            tot++;
            String n = c.getString(1);
            if (!query.isEmpty() && !n.toLowerCase().contains(query.toLowerCase())) continue;
            rows.add(new long[]{c.getLong(0)});
            names.add(n);
            sats.add(satNameForTp(tpSat, c.getLong(2)));
        }
        c.close();
        info.setText((radio ? "راديو: " : "تلفزيون: ") + tot + " قناة، المعروض " + rows.size() + (dirty ? "  (تعديلات غير محفوظة)" : ""));
        ad.notifyDataSetChanged();
    }

    void rename(int i) {
        final EditText e = new EditText(this);
        e.setText(names.get(i));
        e.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        final long id = rows.get(i)[0];
        new Watermark.Builder(this).setTitle("تعديل الاسم").setView(e)
            .setPositiveButton("حفظ", (d, w) -> {
                sq.execSQL("update program_table set name=? where id=?", new Object[]{e.getText().toString(), id});
                dirty = true; load();
            }).setNegativeButton("إلغاء", null).show();
    }

    void deleteIds(List<Long> ids) {
        sq.beginTransaction();
        try {
            for (long id : ids) {
                sq.execSQL("delete from program_table where id=?", new Object[]{id});
                sq.execSQL("delete from fav_prog_table where prog_id=?", new Object[]{id});
                sq.execSQL("delete from audio_table where prog_id=?", new Object[]{id});
                sq.execSQL("delete from subtitle_table where prog_id=?", new Object[]{id});
                sq.execSQL("delete from sat_program_mapping_table where program_id=?", new Object[]{id});
            }
            sq.setTransactionSuccessful();
        } finally { sq.endTransaction(); }
        dirty = true;
        load();
    }

    void confirmDelete(int i) {
        final long id = rows.get(i)[0];
        new Watermark.Builder(this).setMessage("حذف \"" + names.get(i) + "\"؟")
            .setPositiveButton("حذف", (d, w) -> deleteIds(Collections.singletonList(id)))
            .setNegativeButton("إلغاء", null).show();
    }

    void arabizeAll() {
        int n = 0;
        List<Object[]> ups = new ArrayList<>();
        Cursor c = sq.rawQuery("select id, name from program_table", null);
        while (c.moveToNext()) {
            String o = c.getString(1), nn = Arab.arabize(o);
            if (nn != null && !nn.equals(o)) ups.add(new Object[]{nn, c.getLong(0)});
        }
        c.close();
        sq.beginTransaction();
        try {
            for (Object[] u : ups) sq.execSQL("update program_table set name=? where id=?", u);
            sq.setTransactionSuccessful();
        } finally { sq.endTransaction(); }
        if (!ups.isEmpty()) dirty = true;
        Toast.makeText(this, "تم تعريب " + ups.size() + " قناة", Toast.LENGTH_SHORT).show();
        load();
    }

    void cleanAll() {
        final List<Long> ids = new ArrayList<>();
        Cursor c = sq.rawQuery("select id, name from program_table", null);
        while (c.moveToNext()) { String n = c.getString(1); if (Arab.isTest(n) || Arab.isAdult(n)) ids.add(c.getLong(0)); }
        c.close();
        if (ids.isEmpty()) { Toast.makeText(this, "لا توجد قنوات اختبار أو للكبار", Toast.LENGTH_SHORT).show(); return; }
        new Watermark.Builder(this).setMessage("حذف " + ids.size() + " قناة (اختبار وللكبار) من كل الأقمار؟")
            .setPositiveButton("حذف", (d, w) -> deleteIds(ids)).setNegativeButton("إلغاء", null).show();
    }

    void saveToLibrary() {
        final EditText e = new EditText(this);
        e.setText(fileName == null ? "ملف توين" : fileName);
        e.setHint("اسم النسخة");
        e.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        new Watermark.Builder(this).setTitle("حفظ نسخة في ملفاتي")
            .setMessage("سنحفظ نسخة جديدة داخل التطبيق. الملف الأصلي لا يتغير.")
            .setView(e)
            .setPositiveButton("حفظ", (d, w) -> {
                try {
                    sq.close();
                    byte[] bytes = Library.readFile(work);
                    Library.Entry saved = Library.save(this, e.getText().toString(), bytes);
                    dirty = false;
                    Toast.makeText(this, "تم الحفظ في ملفاتي: " + saved.name, Toast.LENGTH_SHORT).show();
                } catch (Exception error) {
                    Toast.makeText(this, "خطأ: " + error.getMessage(), Toast.LENGTH_LONG).show();
                } finally {
                    try { sq = SQLiteDatabase.openDatabase(work.getPath(), null, SQLiteDatabase.OPEN_READWRITE); } catch (Exception ignored) { }
                    load();
                }
            }).setNegativeButton("إلغاء", null).show();
    }

    void save() {
        Intent i = new Intent(Intent.ACTION_CREATE_DOCUMENT);
        i.addCategory(Intent.CATEGORY_OPENABLE);
        i.setType("application/octet-stream");
        String base = fileName == null ? "twin" : fileName.replaceAll("\\.[^.]*$", "");
        i.putExtra(Intent.EXTRA_TITLE, base + "_modified.db");
        startActivityForResult(i, REQ_SAVE);
    }

    @Override
    protected void onActivityResult(int req, int res, Intent data) {
        if (req != REQ_SAVE || res != RESULT_OK || data == null || data.getData() == null) return;
        try {
            sq.close();
            InputStream in = new FileInputStream(work);
            OutputStream os = getContentResolver().openOutputStream(data.getData(), "wt");
            byte[] buf = new byte[65536]; int n;
            while ((n = in.read(buf)) > 0) os.write(buf, 0, n);
            os.close(); in.close();
            sq = SQLiteDatabase.openDatabase(work.getPath(), null, SQLiteDatabase.OPEN_READWRITE);
            dirty = false;
            Toast.makeText(this, "تم حفظ الملف الجديد", Toast.LENGTH_SHORT).show();
            load();
        } catch (Exception e) {
            Toast.makeText(this, "خطأ: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    @Override
    public void onBackPressed() {
        if (dirty) new Watermark.Builder(this).setMessage("الخروج بدون حفظ؟")
            .setPositiveButton("خروج", (d, w) -> finish()).setNegativeButton("بقاء", null).show();
        else super.onBackPressed();
    }

    @Override
    protected void onDestroy() { super.onDestroy(); try { if (sq != null) sq.close(); } catch (Exception e) { } }
}
