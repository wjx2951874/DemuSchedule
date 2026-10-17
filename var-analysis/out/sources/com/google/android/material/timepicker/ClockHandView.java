package com.google.android.material.timepicker;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.navigation.s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
class ClockHandView extends View {
    public final ArrayList c;

    /* renamed from: d, reason: collision with root package name */
    public final int f2099d;

    /* renamed from: e, reason: collision with root package name */
    public final float f2100e;

    /* renamed from: f, reason: collision with root package name */
    public final Paint f2101f;
    public final RectF g;

    /* renamed from: h, reason: collision with root package name */
    public final int f2102h;

    /* renamed from: i, reason: collision with root package name */
    public float f2103i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f2104j;

    /* renamed from: k, reason: collision with root package name */
    public double f2105k;

    /* renamed from: l, reason: collision with root package name */
    public int f2106l;

    public interface a {
        void a(float f4);
    }

    public ClockHandView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130903611);
        this.c = new ArrayList();
        Paint paint = new Paint();
        this.f2101f = paint;
        this.g = new RectF();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.f1196c0, 2130903611, 2131821249);
        this.f2106l = obtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f2099d = obtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.f2102h = getResources().getDimensionPixelSize(2131099812);
        this.f2100e = r4.getDimensionPixelSize(2131099810);
        int color = obtainStyledAttributes.getColor(0, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        a(0.0f);
        ViewConfiguration.get(context).getScaledTouchSlop();
        WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
        setImportantForAccessibility(2);
        obtainStyledAttributes.recycle();
    }

    public final void a(float f4) {
        b(f4, false);
    }

    public final void b(float f4, boolean z3) {
        float f5 = f4 % 360.0f;
        this.f2103i = f5;
        this.f2105k = Math.toRadians(f5 - 90.0f);
        int height = getHeight() / 2;
        float cos = (this.f2106l * ((float) Math.cos(this.f2105k))) + (getWidth() / 2);
        float sin = (this.f2106l * ((float) Math.sin(this.f2105k))) + height;
        float f6 = this.f2099d;
        this.g.set(cos - f6, sin - f6, cos + f6, sin + f6);
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ((a) it.next()).a(f5);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight() / 2;
        float width = getWidth() / 2;
        float cos = (this.f2106l * ((float) Math.cos(this.f2105k))) + width;
        float f4 = height;
        float sin = (this.f2106l * ((float) Math.sin(this.f2105k))) + f4;
        Paint paint = this.f2101f;
        paint.setStrokeWidth(0.0f);
        canvas.drawCircle(cos, sin, this.f2099d, paint);
        double sin2 = Math.sin(this.f2105k);
        double cos2 = Math.cos(this.f2105k);
        Double.isNaN(r11);
        Double.isNaN(r11);
        Double.isNaN(r11);
        Double.isNaN(r11);
        paint.setStrokeWidth(this.f2102h);
        canvas.drawLine(width, f4, r1 + ((int) (cos2 * r11)), height + ((int) (r11 * sin2)), paint);
        canvas.drawCircle(width, f4, this.f2100e, paint);
    }

    @Override // android.view.View
    public final void onLayout(boolean z3, int i4, int i5, int i6, int i7) {
        super.onLayout(z3, i4, i5, i6, i7);
        a(this.f2103i);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z3;
        boolean z4;
        int actionMasked = motionEvent.getActionMasked();
        float x3 = motionEvent.getX();
        float y3 = motionEvent.getY();
        boolean z5 = false;
        if (actionMasked != 0) {
            z3 = (actionMasked == 1 || actionMasked == 2) ? this.f2104j : false;
            z4 = false;
        } else {
            this.f2104j = false;
            z3 = false;
            z4 = true;
        }
        boolean z6 = this.f2104j;
        int degrees = ((int) Math.toDegrees(Math.atan2(y3 - (getHeight() / 2), x3 - (getWidth() / 2)))) + 90;
        if (degrees < 0) {
            degrees += 360;
        }
        float f4 = degrees;
        boolean z7 = this.f2103i != f4;
        if (!z4 || !z7) {
            if (z7 || z3) {
                a(f4);
            }
            this.f2104j = z6 | z5;
            return true;
        }
        z5 = true;
        this.f2104j = z6 | z5;
        return true;
    }
}
