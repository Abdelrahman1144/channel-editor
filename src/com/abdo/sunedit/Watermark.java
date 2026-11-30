package com.abdo.sunedit;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;

import java.util.Locale;

/** Faint repeated owner watermark. It is visual only and never touches exported data. */
public class Watermark extends View {
    final Paint namePaint = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.SUBPIXEL_TEXT_FLAG);
    final Paint phonePaint = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.SUBPIXEL_TEXT_FLAG);
    final boolean light;
    final float density;
    final String name;
    final String phone;

    public Watermark(Context context, boolean light) {
        super(context);
        this.light = light;
        density = getResources().getDisplayMetrics().density;
        boolean dark = Theme.dark(context);
        int color = light ? 0xFFFFFFFF : (dark ? 0xFFC4B5FD : 0xFF7C4DDB);
        namePaint.setColor(color);
        namePaint.setAlpha(light ? 22 : (dark ? 28 : 16));
        namePaint.setTextAlign(Paint.Align.CENTER);
        namePaint.setTypeface(android.graphics.Typeface.DEFAULT_BOLD);
        namePaint.setTextSize(14 * getResources().getDisplayMetrics().scaledDensity);
        namePaint.setTextLocale(new Locale("ar"));
        phonePaint.setColor(color);
        phonePaint.setAlpha(light ? 18 : (dark ? 23 : 13));
        phonePaint.setTextAlign(Paint.Align.CENTER);
        phonePaint.setTextSize(12 * getResources().getDisplayMetrics().scaledDensity);
        name = Brand.name(namePaint);
        phone = Brand.contact(phonePaint);
        setClickable(false);
        setFocusable(false);
        setLongClickable(false);
        setImportantForAccessibility(View.IMPORTANT_FOR_ACCESSIBILITY_NO);
        setWillNotDraw(false);
    }

    public static Watermark make(Context context) { return new Watermark(context, false); }
    public static Watermark make(Context context, boolean light) { return new Watermark(context, light); }

    public static void addToActivity(Activity activity) {
        ViewGroup content = activity.findViewById(android.R.id.content);
        if (content != null) content.addView(make(activity), new FrameLayout.LayoutParams(-1, -1));
    }

    public static void addToDialog(Dialog dialog) {
        Window window = dialog.getWindow();
        if (window == null) return;
        View decor = window.getDecorView();
        if (decor instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) decor;
            Watermark mark = make(dialog.getContext());
            decor.post(() -> {
                int w = decor.getWidth(), h = decor.getHeight();
                if (w > 0 && h > 0 && mark.getParent() == null) group.addView(mark, new FrameLayout.LayoutParams(w, h));
            });
        }
    }

    public static class Builder extends AlertDialog.Builder {
        public Builder(Context context) { super(context); }
        @Override public AlertDialog show() {
            AlertDialog dialog = super.show();
            addToDialog(dialog);
            return dialog;
        }
    }

    public static FrameLayout wrap(Context context, View content, boolean light, boolean fill) {
        FrameLayout frame = new FrameLayout(context);
        frame.addView(content, new FrameLayout.LayoutParams(-1, fill ? -1 : -2));
        frame.addView(make(context, light), new FrameLayout.LayoutParams(-1, -1));
        return frame;
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent event) { return false; }

    @Override
    public boolean onTouchEvent(MotionEvent event) { return false; }

    @Override
    protected void onDraw(Canvas canvas) {
        int w = getWidth(), h = getHeight();
        if (w == 0 || h == 0) return;
        float stepX = 255 * density;
        float stepY = 155 * density;
        float gap = 22 * getResources().getDisplayMetrics().scaledDensity;
        float diag = (float) Math.hypot(w, h) + stepX;
        canvas.save();
        canvas.rotate(-45, w / 2f, h / 2f);
        int row = 0;
        for (float y = -diag; y < h + diag; y += stepY, row++) {
            float shift = (row & 1) * stepX * 0.5f;
            for (float x = -diag - shift; x < w + diag; x += stepX) {
                canvas.drawText(name, x, y, namePaint);
                canvas.drawText(phone, x, y + gap, phonePaint);
            }
        }
        canvas.restore();
    }
}
