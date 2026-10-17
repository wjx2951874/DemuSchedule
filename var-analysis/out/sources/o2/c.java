package o2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.navigation.s;
import i2.o;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class c extends FrameLayout {

    /* renamed from: h, reason: collision with root package name */
    public static final a f3233h = new a();
    public int c;

    /* renamed from: d, reason: collision with root package name */
    public final float f3234d;

    /* renamed from: e, reason: collision with root package name */
    public final float f3235e;

    /* renamed from: f, reason: collision with root package name */
    public ColorStateList f3236f;
    public PorterDuff.Mode g;

    public static class a implements View.OnTouchListener {
        @Override // android.view.View.OnTouchListener
        @SuppressLint({"ClickableViewAccessibility"})
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    public c(Context context, AttributeSet attributeSet) {
        super(r2.a.a(context, attributeSet, 0, 0), attributeSet);
        Drawable j4;
        Context context2 = getContext();
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, s.f1227v0);
        if (obtainStyledAttributes.hasValue(6)) {
            float dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(6, 0);
            WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
            if (Build.VERSION.SDK_INT >= 21) {
                setElevation(dimensionPixelSize);
            }
        }
        this.c = obtainStyledAttributes.getInt(2, 0);
        this.f3234d = obtainStyledAttributes.getFloat(3, 1.0f);
        setBackgroundTintList(k2.c.a(context2, obtainStyledAttributes, 4));
        setBackgroundTintMode(o.b(obtainStyledAttributes.getInt(5, -1), PorterDuff.Mode.SRC_IN));
        this.f3235e = obtainStyledAttributes.getFloat(1, 1.0f);
        obtainStyledAttributes.recycle();
        setOnTouchListener(f3233h);
        setFocusable(true);
        if (getBackground() == null) {
            float dimension = getResources().getDimension(2131099998);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(dimension);
            gradientDrawable.setColor(s.w(s.u(this, 2130903242), s.u(this, 2130903235), getBackgroundOverlayColorAlpha()));
            if (this.f3236f != null) {
                j4 = a0.c.j(gradientDrawable);
                a0.c.h(j4, this.f3236f);
            } else {
                j4 = a0.c.j(gradientDrawable);
            }
            WeakHashMap<View, String> weakHashMap2 = g0.s.f2530a;
            setBackground(j4);
        }
    }

    public float getActionTextColorAlpha() {
        return this.f3235e;
    }

    public int getAnimationMode() {
        return this.c;
    }

    public float getBackgroundOverlayColorAlpha() {
        return this.f3234d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        g0.s.p(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i4, int i5, int i6, int i7) {
        super.onLayout(z3, i4, i5, i6, i7);
    }

    public void setAnimationMode(int i4) {
        this.c = i4;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable != null && this.f3236f != null) {
            drawable = a0.c.j(drawable.mutate());
            a0.c.h(drawable, this.f3236f);
            a0.c.i(drawable, this.g);
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        this.f3236f = colorStateList;
        if (getBackground() != null) {
            Drawable j4 = a0.c.j(getBackground().mutate());
            a0.c.h(j4, colorStateList);
            a0.c.i(j4, this.g);
            if (j4 != getBackground()) {
                super.setBackgroundDrawable(j4);
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        this.g = mode;
        if (getBackground() != null) {
            Drawable j4 = a0.c.j(getBackground().mutate());
            a0.c.i(j4, mode);
            if (j4 != getBackground()) {
                super.setBackgroundDrawable(j4);
            }
        }
    }

    public void setOnAttachStateChangeListener(o2.a aVar) {
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        setOnTouchListener(onClickListener != null ? null : f3233h);
        super.setOnClickListener(onClickListener);
    }

    public void setOnLayoutChangeListener(b bVar) {
    }
}
