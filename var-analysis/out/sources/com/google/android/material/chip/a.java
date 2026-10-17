package com.google.android.material.chip;

import a0.c;
import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import i2.k;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import k2.d;
import l2.b;
import n2.f;
import n2.j;
import q1.g;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a extends f implements Drawable.Callback, k.b {
    public static final int[] I0 = {R.attr.state_enabled};
    public static final ShapeDrawable J0 = new ShapeDrawable(new OvalShape());
    public ColorStateList A;
    public int[] A0;
    public float B;
    public boolean B0;
    public float C;
    public ColorStateList C0;
    public ColorStateList D;
    public WeakReference<InterfaceC0019a> D0;
    public float E;
    public TextUtils.TruncateAt E0;
    public ColorStateList F;
    public boolean F0;
    public CharSequence G;
    public int G0;
    public boolean H;
    public boolean H0;
    public Drawable I;
    public ColorStateList J;
    public float K;
    public boolean L;
    public boolean M;
    public Drawable N;
    public Drawable O;
    public ColorStateList P;
    public float Q;
    public SpannableStringBuilder R;
    public boolean S;
    public boolean T;
    public Drawable U;
    public ColorStateList V;
    public g W;
    public g X;
    public float Y;
    public float Z;

    /* renamed from: a0, reason: collision with root package name */
    public float f1867a0;

    /* renamed from: b0, reason: collision with root package name */
    public float f1868b0;

    /* renamed from: c0, reason: collision with root package name */
    public float f1869c0;

    /* renamed from: d0, reason: collision with root package name */
    public float f1870d0;

    /* renamed from: e0, reason: collision with root package name */
    public float f1871e0;

    /* renamed from: f0, reason: collision with root package name */
    public float f1872f0;

    /* renamed from: g0, reason: collision with root package name */
    public final Context f1873g0;

    /* renamed from: h0, reason: collision with root package name */
    public final Paint f1874h0;

    /* renamed from: i0, reason: collision with root package name */
    public final Paint.FontMetrics f1875i0;

    /* renamed from: j0, reason: collision with root package name */
    public final RectF f1876j0;

    /* renamed from: k0, reason: collision with root package name */
    public final PointF f1877k0;

    /* renamed from: l0, reason: collision with root package name */
    public final Path f1878l0;

    /* renamed from: m0, reason: collision with root package name */
    public final k f1879m0;
    public int n0;

    /* renamed from: o0, reason: collision with root package name */
    public int f1880o0;

    /* renamed from: p0, reason: collision with root package name */
    public int f1881p0;
    public int q0;

    /* renamed from: r0, reason: collision with root package name */
    public int f1882r0;
    public int s0;

    /* renamed from: t0, reason: collision with root package name */
    public boolean f1883t0;

    /* renamed from: u0, reason: collision with root package name */
    public int f1884u0;

    /* renamed from: v0, reason: collision with root package name */
    public int f1885v0;

    /* renamed from: w0, reason: collision with root package name */
    public ColorFilter f1886w0;

    /* renamed from: x0, reason: collision with root package name */
    public PorterDuffColorFilter f1887x0;

    /* renamed from: y0, reason: collision with root package name */
    public ColorStateList f1888y0;

    /* renamed from: z, reason: collision with root package name */
    public ColorStateList f1889z;
    public PorterDuff.Mode z0;

    /* renamed from: com.google.android.material.chip.a$a, reason: collision with other inner class name */
    public interface InterfaceC0019a {
        void a();
    }

    public a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130903199, 2131821179);
        this.C = -1.0f;
        this.f1874h0 = new Paint(1);
        this.f1875i0 = new Paint.FontMetrics();
        this.f1876j0 = new RectF();
        this.f1877k0 = new PointF();
        this.f1878l0 = new Path();
        this.f1885v0 = 255;
        this.z0 = PorterDuff.Mode.SRC_IN;
        this.D0 = new WeakReference<>(null);
        h(context);
        this.f1873g0 = context;
        k kVar = new k(this);
        this.f1879m0 = kVar;
        this.G = "";
        kVar.f2731a.density = context.getResources().getDisplayMetrics().density;
        int[] iArr = I0;
        setState(iArr);
        if (!Arrays.equals(this.A0, iArr)) {
            this.A0 = iArr;
            if (S()) {
                v(getState(), iArr);
            }
        }
        this.F0 = true;
        if (b.f2932a) {
            J0.setTint(-1);
        }
    }

    public static void T(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public static boolean s(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    public static boolean t(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    @Deprecated
    public final void A(float f4) {
        if (this.C != f4) {
            this.C = f4;
            setShapeAppearanceModel(this.c.f3102a.e(f4));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void B(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.I;
        if (drawable3 != 0) {
            boolean z3 = drawable3 instanceof a0.f;
            drawable2 = drawable3;
            if (z3) {
                drawable2 = ((a0.f) drawable3).a();
            }
        } else {
            drawable2 = null;
        }
        if (drawable2 != drawable) {
            float p4 = p();
            this.I = drawable != null ? c.j(drawable).mutate() : null;
            float p5 = p();
            T(drawable2);
            if (R()) {
                n(this.I);
            }
            invalidateSelf();
            if (p4 != p5) {
                u();
            }
        }
    }

    public final void C(float f4) {
        if (this.K != f4) {
            float p4 = p();
            this.K = f4;
            float p5 = p();
            invalidateSelf();
            if (p4 != p5) {
                u();
            }
        }
    }

    public final void D(ColorStateList colorStateList) {
        this.L = true;
        if (this.J != colorStateList) {
            this.J = colorStateList;
            if (R()) {
                c.h(this.I, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void E(boolean z3) {
        if (this.H != z3) {
            boolean R = R();
            this.H = z3;
            boolean R2 = R();
            if (R != R2) {
                if (R2) {
                    n(this.I);
                } else {
                    T(this.I);
                }
                invalidateSelf();
                u();
            }
        }
    }

    public final void F(ColorStateList colorStateList) {
        if (this.D != colorStateList) {
            this.D = colorStateList;
            if (this.H0) {
                f.b bVar = this.c;
                if (bVar.f3104d != colorStateList) {
                    bVar.f3104d = colorStateList;
                    onStateChange(getState());
                }
            }
            onStateChange(getState());
        }
    }

    public final void G(float f4) {
        if (this.E != f4) {
            this.E = f4;
            this.f1874h0.setStrokeWidth(f4);
            if (this.H0) {
                this.c.f3110k = f4;
                invalidateSelf();
            }
            invalidateSelf();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.N;
        if (drawable3 != 0) {
            boolean z3 = drawable3 instanceof a0.f;
            drawable2 = drawable3;
            if (z3) {
                drawable2 = ((a0.f) drawable3).a();
            }
        } else {
            drawable2 = null;
        }
        if (drawable2 != drawable) {
            float q4 = q();
            this.N = drawable != null ? c.j(drawable).mutate() : null;
            if (b.f2932a) {
                this.O = new RippleDrawable(b.b(this.F), this.N, J0);
            }
            float q5 = q();
            T(drawable2);
            if (S()) {
                n(this.N);
            }
            invalidateSelf();
            if (q4 != q5) {
                u();
            }
        }
    }

    public final void I(float f4) {
        if (this.f1871e0 != f4) {
            this.f1871e0 = f4;
            invalidateSelf();
            if (S()) {
                u();
            }
        }
    }

    public final void J(float f4) {
        if (this.Q != f4) {
            this.Q = f4;
            invalidateSelf();
            if (S()) {
                u();
            }
        }
    }

    public final void K(float f4) {
        if (this.f1870d0 != f4) {
            this.f1870d0 = f4;
            invalidateSelf();
            if (S()) {
                u();
            }
        }
    }

    public final void L(ColorStateList colorStateList) {
        if (this.P != colorStateList) {
            this.P = colorStateList;
            if (S()) {
                c.h(this.N, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void M(boolean z3) {
        if (this.M != z3) {
            boolean S = S();
            this.M = z3;
            boolean S2 = S();
            if (S != S2) {
                if (S2) {
                    n(this.N);
                } else {
                    T(this.N);
                }
                invalidateSelf();
                u();
            }
        }
    }

    public final void N(float f4) {
        if (this.f1867a0 != f4) {
            float p4 = p();
            this.f1867a0 = f4;
            float p5 = p();
            invalidateSelf();
            if (p4 != p5) {
                u();
            }
        }
    }

    public final void O(float f4) {
        if (this.Z != f4) {
            float p4 = p();
            this.Z = f4;
            float p5 = p();
            invalidateSelf();
            if (p4 != p5) {
                u();
            }
        }
    }

    public final void P(ColorStateList colorStateList) {
        if (this.F != colorStateList) {
            this.F = colorStateList;
            this.C0 = this.B0 ? b.b(colorStateList) : null;
            onStateChange(getState());
        }
    }

    public final boolean Q() {
        return this.T && this.U != null && this.f1883t0;
    }

    public final boolean R() {
        return this.H && this.I != null;
    }

    public final boolean S() {
        return this.M && this.N != null;
    }

    @Override // i2.k.b
    public final void a() {
        u();
        invalidateSelf();
    }

    @Override // n2.f, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i4;
        int i5;
        int i6;
        RectF rectF;
        int i7;
        int i8;
        Drawable drawable;
        int i9;
        float f4;
        int saveLayerAlpha;
        int saveLayerAlpha2;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || (i4 = this.f1885v0) == 0) {
            return;
        }
        if (i4 < 255) {
            float f5 = bounds.left;
            float f6 = bounds.top;
            float f7 = bounds.right;
            float f8 = bounds.bottom;
            if (Build.VERSION.SDK_INT > 21) {
                saveLayerAlpha2 = canvas.saveLayerAlpha(f5, f6, f7, f8, i4);
                saveLayerAlpha = saveLayerAlpha2;
            } else {
                saveLayerAlpha = canvas.saveLayerAlpha(f5, f6, f7, f8, i4, 31);
            }
            i5 = saveLayerAlpha;
        } else {
            i5 = 0;
        }
        boolean z3 = this.H0;
        Paint paint = this.f1874h0;
        RectF rectF2 = this.f1876j0;
        if (!z3) {
            paint.setColor(this.n0);
            paint.setStyle(Paint.Style.FILL);
            rectF2.set(bounds);
            canvas.drawRoundRect(rectF2, r(), r(), paint);
        }
        if (!this.H0) {
            paint.setColor(this.f1880o0);
            paint.setStyle(Paint.Style.FILL);
            ColorFilter colorFilter = this.f1886w0;
            if (colorFilter == null) {
                colorFilter = this.f1887x0;
            }
            paint.setColorFilter(colorFilter);
            rectF2.set(bounds);
            canvas.drawRoundRect(rectF2, r(), r(), paint);
        }
        if (this.H0) {
            super.draw(canvas);
        }
        if (this.E > 0.0f && !this.H0) {
            paint.setColor(this.q0);
            paint.setStyle(Paint.Style.STROKE);
            if (!this.H0) {
                ColorFilter colorFilter2 = this.f1886w0;
                if (colorFilter2 == null) {
                    colorFilter2 = this.f1887x0;
                }
                paint.setColorFilter(colorFilter2);
            }
            float f9 = bounds.left;
            float f10 = this.E / 2.0f;
            rectF2.set(f9 + f10, bounds.top + f10, bounds.right - f10, bounds.bottom - f10);
            float f11 = this.C - (this.E / 2.0f);
            canvas.drawRoundRect(rectF2, f11, f11, paint);
        }
        paint.setColor(this.f1882r0);
        paint.setStyle(Paint.Style.FILL);
        rectF2.set(bounds);
        if (this.H0) {
            RectF rectF3 = new RectF(bounds);
            Path path = this.f1878l0;
            j jVar = this.t;
            f.b bVar = this.c;
            jVar.a(bVar.f3102a, bVar.f3109j, rectF3, this.f3097s, path);
            i6 = 0;
            f(canvas, paint, path, this.c.f3102a, g());
        } else {
            canvas.drawRoundRect(rectF2, r(), r(), paint);
            i6 = 0;
        }
        if (R()) {
            o(bounds, rectF2);
            float f12 = rectF2.left;
            float f13 = rectF2.top;
            canvas.translate(f12, f13);
            this.I.setBounds(i6, i6, (int) rectF2.width(), (int) rectF2.height());
            this.I.draw(canvas);
            canvas.translate(-f12, -f13);
        }
        if (Q()) {
            o(bounds, rectF2);
            float f14 = rectF2.left;
            float f15 = rectF2.top;
            canvas.translate(f14, f15);
            this.U.setBounds(i6, i6, (int) rectF2.width(), (int) rectF2.height());
            this.U.draw(canvas);
            canvas.translate(-f14, -f15);
        }
        if (!this.F0 || this.G == null) {
            rectF = rectF2;
            i7 = i5;
            i8 = 255;
        } else {
            PointF pointF = this.f1877k0;
            pointF.set(0.0f, 0.0f);
            Paint.Align align = Paint.Align.LEFT;
            CharSequence charSequence = this.G;
            k kVar = this.f1879m0;
            if (charSequence != null) {
                float p4 = p() + this.Y + this.f1868b0;
                if (c.c(this) == 0) {
                    pointF.x = bounds.left + p4;
                    align = Paint.Align.LEFT;
                } else {
                    pointF.x = bounds.right - p4;
                    align = Paint.Align.RIGHT;
                }
                float centerY = bounds.centerY();
                TextPaint textPaint = kVar.f2731a;
                Paint.FontMetrics fontMetrics = this.f1875i0;
                textPaint.getFontMetrics(fontMetrics);
                pointF.y = centerY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f);
            }
            rectF2.setEmpty();
            if (this.G != null) {
                float p5 = p() + this.Y + this.f1868b0;
                float q4 = q() + this.f1872f0 + this.f1869c0;
                if (c.c(this) == 0) {
                    rectF2.left = bounds.left + p5;
                    f4 = bounds.right - q4;
                } else {
                    rectF2.left = bounds.left + q4;
                    f4 = bounds.right - p5;
                }
                rectF2.right = f4;
                rectF2.top = bounds.top;
                rectF2.bottom = bounds.bottom;
            }
            d dVar = kVar.f2735f;
            TextPaint textPaint2 = kVar.f2731a;
            if (dVar != null) {
                textPaint2.drawableState = getState();
                kVar.f2735f.c(this.f1873g0, textPaint2, kVar.f2732b);
            }
            textPaint2.setTextAlign(align);
            boolean z4 = Math.round(kVar.a(this.G.toString())) > Math.round(rectF2.width());
            if (z4) {
                i9 = canvas.save();
                canvas.clipRect(rectF2);
            } else {
                i9 = 0;
            }
            CharSequence charSequence2 = this.G;
            if (z4 && this.E0 != null) {
                charSequence2 = TextUtils.ellipsize(charSequence2, textPaint2, rectF2.width(), this.E0);
            }
            CharSequence charSequence3 = charSequence2;
            int length = charSequence3.length();
            float f16 = pointF.x;
            float f17 = pointF.y;
            i8 = 255;
            rectF = rectF2;
            i7 = i5;
            canvas.drawText(charSequence3, 0, length, f16, f17, textPaint2);
            if (z4) {
                canvas.restoreToCount(i9);
            }
        }
        if (S()) {
            rectF.setEmpty();
            if (S()) {
                float f18 = this.f1872f0 + this.f1871e0;
                if (c.c(this) == 0) {
                    float f19 = bounds.right - f18;
                    rectF.right = f19;
                    rectF.left = f19 - this.Q;
                } else {
                    float f20 = bounds.left + f18;
                    rectF.left = f20;
                    rectF.right = f20 + this.Q;
                }
                float exactCenterY = bounds.exactCenterY();
                float f21 = this.Q;
                float f22 = exactCenterY - (f21 / 2.0f);
                rectF.top = f22;
                rectF.bottom = f22 + f21;
            }
            float f23 = rectF.left;
            float f24 = rectF.top;
            canvas.translate(f23, f24);
            this.N.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            if (b.f2932a) {
                this.O.setBounds(this.N.getBounds());
                this.O.jumpToCurrentState();
                drawable = this.O;
            } else {
                drawable = this.N;
            }
            drawable.draw(canvas);
            canvas.translate(-f23, -f24);
        }
        if (this.f1885v0 < i8) {
            canvas.restoreToCount(i7);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f1885v0;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.f1886w0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.B;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return Math.min(Math.round(q() + this.f1879m0.a(this.G.toString()) + p() + this.Y + this.f1868b0 + this.f1869c0 + this.f1872f0), this.G0);
    }

    @Override // n2.f, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // n2.f, android.graphics.drawable.Drawable
    @TargetApi(21)
    public final void getOutline(Outline outline) {
        if (this.H0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), (int) this.B, this.C);
        } else {
            outline.setRoundRect(bounds, this.C);
        }
        outline.setAlpha(this.f1885v0 / 255.0f);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // n2.f, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        if (s(this.f1889z) || s(this.A) || s(this.D)) {
            return true;
        }
        if (this.B0 && s(this.C0)) {
            return true;
        }
        d dVar = this.f1879m0.f2735f;
        if ((dVar == null || (colorStateList = dVar.f2850a) == null || !colorStateList.isStateful()) ? false : true) {
            return true;
        }
        return (this.T && this.U != null && this.S) || t(this.I) || t(this.U) || s(this.f1888y0);
    }

    public final void n(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        c.f(drawable, c.c(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.N) {
            if (drawable.isStateful()) {
                drawable.setState(this.A0);
            }
            c.h(drawable, this.P);
            return;
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
        Drawable drawable2 = this.I;
        if (drawable == drawable2 && this.L) {
            c.h(drawable2, this.J);
        }
    }

    public final void o(Rect rect, RectF rectF) {
        float f4;
        rectF.setEmpty();
        if (R() || Q()) {
            float f5 = this.Y + this.Z;
            Drawable drawable = this.f1883t0 ? this.U : this.I;
            float f6 = this.K;
            if (f6 <= 0.0f && drawable != null) {
                f6 = drawable.getIntrinsicWidth();
            }
            if (c.c(this) == 0) {
                float f7 = rect.left + f5;
                rectF.left = f7;
                rectF.right = f7 + f6;
            } else {
                float f8 = rect.right - f5;
                rectF.right = f8;
                rectF.left = f8 - f6;
            }
            Drawable drawable2 = this.f1883t0 ? this.U : this.I;
            float f9 = this.K;
            if (f9 <= 0.0f && drawable2 != null) {
                f9 = (float) Math.ceil(TypedValue.applyDimension(1, 24, this.f1873g0.getResources().getDisplayMetrics()));
                if (drawable2.getIntrinsicHeight() <= f9) {
                    f4 = drawable2.getIntrinsicHeight();
                    float exactCenterY = rect.exactCenterY() - (f4 / 2.0f);
                    rectF.top = exactCenterY;
                    rectF.bottom = exactCenterY + f4;
                }
            }
            f4 = f9;
            float exactCenterY2 = rect.exactCenterY() - (f4 / 2.0f);
            rectF.top = exactCenterY2;
            rectF.bottom = exactCenterY2 + f4;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i4) {
        boolean onLayoutDirectionChanged = super.onLayoutDirectionChanged(i4);
        if (R()) {
            onLayoutDirectionChanged |= c.f(this.I, i4);
        }
        if (Q()) {
            onLayoutDirectionChanged |= c.f(this.U, i4);
        }
        if (S()) {
            onLayoutDirectionChanged |= c.f(this.N, i4);
        }
        if (!onLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i4) {
        boolean onLevelChange = super.onLevelChange(i4);
        if (R()) {
            onLevelChange |= this.I.setLevel(i4);
        }
        if (Q()) {
            onLevelChange |= this.U.setLevel(i4);
        }
        if (S()) {
            onLevelChange |= this.N.setLevel(i4);
        }
        if (onLevelChange) {
            invalidateSelf();
        }
        return onLevelChange;
    }

    @Override // n2.f, android.graphics.drawable.Drawable, i2.k.b
    public final boolean onStateChange(int[] iArr) {
        if (this.H0) {
            super.onStateChange(iArr);
        }
        return v(iArr, this.A0);
    }

    public final float p() {
        if (!R() && !Q()) {
            return 0.0f;
        }
        float f4 = this.Z;
        Drawable drawable = this.f1883t0 ? this.U : this.I;
        float f5 = this.K;
        if (f5 <= 0.0f && drawable != null) {
            f5 = drawable.getIntrinsicWidth();
        }
        return f5 + f4 + this.f1867a0;
    }

    public final float q() {
        if (S()) {
            return this.f1870d0 + this.Q + this.f1871e0;
        }
        return 0.0f;
    }

    public final float r() {
        return this.H0 ? this.c.f3102a.f3124e.a(g()) : this.C;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j4) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j4);
        }
    }

    @Override // n2.f, android.graphics.drawable.Drawable
    public final void setAlpha(int i4) {
        if (this.f1885v0 != i4) {
            this.f1885v0 = i4;
            invalidateSelf();
        }
    }

    @Override // n2.f, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.f1886w0 != colorFilter) {
            this.f1886w0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // n2.f, android.graphics.drawable.Drawable, a0.e
    public final void setTintList(ColorStateList colorStateList) {
        if (this.f1888y0 != colorStateList) {
            this.f1888y0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // n2.f, android.graphics.drawable.Drawable, a0.e
    public final void setTintMode(PorterDuff.Mode mode) {
        if (this.z0 != mode) {
            this.z0 = mode;
            ColorStateList colorStateList = this.f1888y0;
            this.f1887x0 = (colorStateList == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z3, boolean z4) {
        boolean visible = super.setVisible(z3, z4);
        if (R()) {
            visible |= this.I.setVisible(z3, z4);
        }
        if (Q()) {
            visible |= this.U.setVisible(z3, z4);
        }
        if (S()) {
            visible |= this.N.setVisible(z3, z4);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public final void u() {
        InterfaceC0019a interfaceC0019a = this.D0.get();
        if (interfaceC0019a != null) {
            interfaceC0019a.a();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean v(int[] r9, int[] r10) {
        /*
            Method dump skipped, instructions count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.a.v(int[], int[]):boolean");
    }

    public final void w(boolean z3) {
        if (this.S != z3) {
            this.S = z3;
            float p4 = p();
            if (!z3 && this.f1883t0) {
                this.f1883t0 = false;
            }
            float p5 = p();
            invalidateSelf();
            if (p4 != p5) {
                u();
            }
        }
    }

    public final void x(Drawable drawable) {
        if (this.U != drawable) {
            float p4 = p();
            this.U = drawable;
            float p5 = p();
            T(this.U);
            n(this.U);
            invalidateSelf();
            if (p4 != p5) {
                u();
            }
        }
    }

    public final void y(ColorStateList colorStateList) {
        if (this.V != colorStateList) {
            this.V = colorStateList;
            if (this.T && this.U != null && this.S) {
                c.h(this.U, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void z(boolean z3) {
        if (this.T != z3) {
            boolean Q = Q();
            this.T = z3;
            boolean Q2 = Q();
            if (Q != Q2) {
                if (Q2) {
                    n(this.U);
                } else {
                    T(this.U);
                }
                invalidateSelf();
                u();
            }
        }
    }
}
