package i2;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.animation.LinearInterpolator;
import g0.s;
import i2.j;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class c {
    public float A;
    public float B;
    public int[] C;
    public boolean D;
    public final TextPaint E;
    public final TextPaint F;
    public TimeInterpolator G;
    public TimeInterpolator H;
    public float I;
    public float J;
    public float K;
    public ColorStateList L;
    public float M;
    public StaticLayout N;
    public CharSequence O;

    /* renamed from: a, reason: collision with root package name */
    public final View f2685a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f2686b;
    public float c;

    /* renamed from: d, reason: collision with root package name */
    public final Rect f2687d;

    /* renamed from: e, reason: collision with root package name */
    public final Rect f2688e;

    /* renamed from: f, reason: collision with root package name */
    public final RectF f2689f;
    public int g = 16;

    /* renamed from: h, reason: collision with root package name */
    public int f2690h = 16;

    /* renamed from: i, reason: collision with root package name */
    public float f2691i = 15.0f;

    /* renamed from: j, reason: collision with root package name */
    public float f2692j = 15.0f;

    /* renamed from: k, reason: collision with root package name */
    public ColorStateList f2693k;

    /* renamed from: l, reason: collision with root package name */
    public ColorStateList f2694l;

    /* renamed from: m, reason: collision with root package name */
    public float f2695m;

    /* renamed from: n, reason: collision with root package name */
    public float f2696n;
    public float o;

    /* renamed from: p, reason: collision with root package name */
    public float f2697p;

    /* renamed from: q, reason: collision with root package name */
    public float f2698q;

    /* renamed from: r, reason: collision with root package name */
    public float f2699r;

    /* renamed from: s, reason: collision with root package name */
    public Typeface f2700s;
    public Typeface t;

    /* renamed from: u, reason: collision with root package name */
    public Typeface f2701u;
    public k2.a v;

    /* renamed from: w, reason: collision with root package name */
    public CharSequence f2702w;

    /* renamed from: x, reason: collision with root package name */
    public CharSequence f2703x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f2704y;

    /* renamed from: z, reason: collision with root package name */
    public Bitmap f2705z;

    public c(View view) {
        this.f2685a = view;
        TextPaint textPaint = new TextPaint(129);
        this.E = textPaint;
        this.F = new TextPaint(textPaint);
        this.f2688e = new Rect();
        this.f2687d = new Rect();
        this.f2689f = new RectF();
    }

    public static int a(int i4, int i5, float f4) {
        float f5 = 1.0f - f4;
        return Color.argb((int) ((Color.alpha(i5) * f4) + (Color.alpha(i4) * f5)), (int) ((Color.red(i5) * f4) + (Color.red(i4) * f5)), (int) ((Color.green(i5) * f4) + (Color.green(i4) * f5)), (int) ((Color.blue(i5) * f4) + (Color.blue(i4) * f5)));
    }

    public static float f(float f4, float f5, float f6, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f6 = timeInterpolator.getInterpolation(f6);
        }
        LinearInterpolator linearInterpolator = q1.a.f3380a;
        return ((f5 - f4) * f6) + f4;
    }

    public final float b() {
        if (this.f2702w == null) {
            return 0.0f;
        }
        TextPaint textPaint = this.F;
        textPaint.setTextSize(this.f2692j);
        textPaint.setTypeface(this.f2700s);
        if (Build.VERSION.SDK_INT >= 21) {
            textPaint.setLetterSpacing(this.M);
        }
        CharSequence charSequence = this.f2702w;
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    public final boolean c(CharSequence charSequence) {
        WeakHashMap<View, String> weakHashMap = s.f2530a;
        return (this.f2685a.getLayoutDirection() == 1 ? e0.e.f2370d : e0.e.c).b(charSequence, charSequence.length());
    }

    public final void d(float f4) {
        boolean z3;
        float f5;
        StaticLayout staticLayout;
        if (this.f2702w == null) {
            return;
        }
        float width = this.f2688e.width();
        float width2 = this.f2687d.width();
        if (Math.abs(f4 - this.f2692j) < 0.001f) {
            f5 = this.f2692j;
            this.A = 1.0f;
            Typeface typeface = this.f2701u;
            Typeface typeface2 = this.f2700s;
            if (typeface != typeface2) {
                this.f2701u = typeface2;
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            float f6 = this.f2691i;
            Typeface typeface3 = this.f2701u;
            Typeface typeface4 = this.t;
            if (typeface3 != typeface4) {
                this.f2701u = typeface4;
                z3 = true;
            } else {
                z3 = false;
            }
            if (Math.abs(f4 - f6) < 0.001f) {
                this.A = 1.0f;
            } else {
                this.A = f4 / this.f2691i;
            }
            float f7 = this.f2692j / this.f2691i;
            width = width2 * f7 > width ? Math.min(width / f7, width2) : width2;
            f5 = f6;
        }
        if (width > 0.0f) {
            z3 = this.B != f5 || this.D || z3;
            this.B = f5;
            this.D = false;
        }
        if (this.f2703x == null || z3) {
            TextPaint textPaint = this.E;
            textPaint.setTextSize(this.B);
            textPaint.setTypeface(this.f2701u);
            textPaint.setLinearText(this.A != 1.0f);
            boolean c = c(this.f2702w);
            this.f2704y = c;
            try {
                j jVar = new j(this.f2702w, textPaint, (int) width);
                jVar.f2730i = TextUtils.TruncateAt.END;
                jVar.f2729h = c;
                jVar.f2727e = Layout.Alignment.ALIGN_NORMAL;
                jVar.g = false;
                jVar.f2728f = 1;
                staticLayout = jVar.a();
            } catch (j.a e4) {
                Log.e("CollapsingTextHelper", e4.getCause().getMessage(), e4);
                staticLayout = null;
            }
            staticLayout.getClass();
            this.N = staticLayout;
            this.f2703x = staticLayout.getText();
        }
    }

    public final int e(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.C;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    public final void g() {
        boolean z3;
        Rect rect = this.f2688e;
        if (rect.width() > 0 && rect.height() > 0) {
            Rect rect2 = this.f2687d;
            if (rect2.width() > 0 && rect2.height() > 0) {
                z3 = true;
                this.f2686b = z3;
            }
        }
        z3 = false;
        this.f2686b = z3;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h() {
        /*
            Method dump skipped, instructions count: 468
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i2.c.h():void");
    }

    public final void i(ColorStateList colorStateList) {
        if (this.f2694l != colorStateList) {
            this.f2694l = colorStateList;
            h();
        }
    }

    public final void j(float f4) {
        if (f4 < 0.0f) {
            f4 = 0.0f;
        } else if (f4 > 1.0f) {
            f4 = 1.0f;
        }
        if (f4 != this.c) {
            this.c = f4;
            RectF rectF = this.f2689f;
            float f5 = this.f2687d.left;
            Rect rect = this.f2688e;
            rectF.left = f(f5, rect.left, f4, this.G);
            rectF.top = f(this.f2695m, this.f2696n, f4, this.G);
            rectF.right = f(r3.right, rect.right, f4, this.G);
            rectF.bottom = f(r3.bottom, rect.bottom, f4, this.G);
            this.f2698q = f(this.o, this.f2697p, f4, this.G);
            this.f2699r = f(this.f2695m, this.f2696n, f4, this.G);
            k(f(this.f2691i, this.f2692j, f4, this.H));
            o0.b bVar = q1.a.f3381b;
            f(0.0f, 1.0f, 1.0f - f4, bVar);
            WeakHashMap<View, String> weakHashMap = s.f2530a;
            View view = this.f2685a;
            view.postInvalidateOnAnimation();
            f(1.0f, 0.0f, f4, bVar);
            view.postInvalidateOnAnimation();
            ColorStateList colorStateList = this.f2694l;
            ColorStateList colorStateList2 = this.f2693k;
            TextPaint textPaint = this.E;
            textPaint.setColor(colorStateList != colorStateList2 ? a(e(colorStateList2), e(this.f2694l), f4) : e(colorStateList));
            if (Build.VERSION.SDK_INT >= 21) {
                float f6 = this.M;
                if (f6 != 0.0f) {
                    textPaint.setLetterSpacing(f(0.0f, f6, f4, bVar));
                } else {
                    textPaint.setLetterSpacing(f6);
                }
            }
            textPaint.setShadowLayer(f(0.0f, this.I, f4, null), f(0.0f, this.J, f4, null), f(0.0f, this.K, f4, null), a(e(null), e(this.L), f4));
            view.postInvalidateOnAnimation();
        }
    }

    public final void k(float f4) {
        d(f4);
        WeakHashMap<View, String> weakHashMap = s.f2530a;
        this.f2685a.postInvalidateOnAnimation();
    }
}
