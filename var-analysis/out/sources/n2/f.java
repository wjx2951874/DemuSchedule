package n2;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import androidx.navigation.s;
import java.util.BitSet;
import java.util.Objects;
import n2.j;
import n2.l;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class f extends Drawable implements a0.e, m {

    /* renamed from: y, reason: collision with root package name */
    public static final Paint f3083y = new Paint(1);
    public b c;

    /* renamed from: d, reason: collision with root package name */
    public final l.f[] f3084d;

    /* renamed from: e, reason: collision with root package name */
    public final l.f[] f3085e;

    /* renamed from: f, reason: collision with root package name */
    public final BitSet f3086f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public final Matrix f3087h;

    /* renamed from: i, reason: collision with root package name */
    public final Path f3088i;

    /* renamed from: j, reason: collision with root package name */
    public final Path f3089j;

    /* renamed from: k, reason: collision with root package name */
    public final RectF f3090k;

    /* renamed from: l, reason: collision with root package name */
    public final RectF f3091l;

    /* renamed from: m, reason: collision with root package name */
    public final Region f3092m;

    /* renamed from: n, reason: collision with root package name */
    public final Region f3093n;
    public i o;

    /* renamed from: p, reason: collision with root package name */
    public final Paint f3094p;

    /* renamed from: q, reason: collision with root package name */
    public final Paint f3095q;

    /* renamed from: r, reason: collision with root package name */
    public final m2.a f3096r;

    /* renamed from: s, reason: collision with root package name */
    public final a f3097s;
    public final j t;

    /* renamed from: u, reason: collision with root package name */
    public PorterDuffColorFilter f3098u;
    public PorterDuffColorFilter v;

    /* renamed from: w, reason: collision with root package name */
    public final RectF f3099w;

    /* renamed from: x, reason: collision with root package name */
    public final boolean f3100x;

    public class a {
        public a() {
        }
    }

    public static final class b extends Drawable.ConstantState {

        /* renamed from: a, reason: collision with root package name */
        public i f3102a;

        /* renamed from: b, reason: collision with root package name */
        public f2.a f3103b;
        public ColorStateList c;

        /* renamed from: d, reason: collision with root package name */
        public ColorStateList f3104d;

        /* renamed from: e, reason: collision with root package name */
        public final ColorStateList f3105e;

        /* renamed from: f, reason: collision with root package name */
        public ColorStateList f3106f;
        public PorterDuff.Mode g;

        /* renamed from: h, reason: collision with root package name */
        public Rect f3107h;

        /* renamed from: i, reason: collision with root package name */
        public final float f3108i;

        /* renamed from: j, reason: collision with root package name */
        public float f3109j;

        /* renamed from: k, reason: collision with root package name */
        public float f3110k;

        /* renamed from: l, reason: collision with root package name */
        public int f3111l;

        /* renamed from: m, reason: collision with root package name */
        public float f3112m;

        /* renamed from: n, reason: collision with root package name */
        public float f3113n;
        public final float o;

        /* renamed from: p, reason: collision with root package name */
        public final int f3114p;

        /* renamed from: q, reason: collision with root package name */
        public int f3115q;

        /* renamed from: r, reason: collision with root package name */
        public int f3116r;

        /* renamed from: s, reason: collision with root package name */
        public int f3117s;
        public final boolean t;

        /* renamed from: u, reason: collision with root package name */
        public final Paint.Style f3118u;

        public b(b bVar) {
            this.c = null;
            this.f3104d = null;
            this.f3105e = null;
            this.f3106f = null;
            this.g = PorterDuff.Mode.SRC_IN;
            this.f3107h = null;
            this.f3108i = 1.0f;
            this.f3109j = 1.0f;
            this.f3111l = 255;
            this.f3112m = 0.0f;
            this.f3113n = 0.0f;
            this.o = 0.0f;
            this.f3114p = 0;
            this.f3115q = 0;
            this.f3116r = 0;
            this.f3117s = 0;
            this.t = false;
            this.f3118u = Paint.Style.FILL_AND_STROKE;
            this.f3102a = bVar.f3102a;
            this.f3103b = bVar.f3103b;
            this.f3110k = bVar.f3110k;
            this.c = bVar.c;
            this.f3104d = bVar.f3104d;
            this.g = bVar.g;
            this.f3106f = bVar.f3106f;
            this.f3111l = bVar.f3111l;
            this.f3108i = bVar.f3108i;
            this.f3116r = bVar.f3116r;
            this.f3114p = bVar.f3114p;
            this.t = bVar.t;
            this.f3109j = bVar.f3109j;
            this.f3112m = bVar.f3112m;
            this.f3113n = bVar.f3113n;
            this.o = bVar.o;
            this.f3115q = bVar.f3115q;
            this.f3117s = bVar.f3117s;
            this.f3105e = bVar.f3105e;
            this.f3118u = bVar.f3118u;
            if (bVar.f3107h != null) {
                this.f3107h = new Rect(bVar.f3107h);
            }
        }

        public b(i iVar) {
            this.c = null;
            this.f3104d = null;
            this.f3105e = null;
            this.f3106f = null;
            this.g = PorterDuff.Mode.SRC_IN;
            this.f3107h = null;
            this.f3108i = 1.0f;
            this.f3109j = 1.0f;
            this.f3111l = 255;
            this.f3112m = 0.0f;
            this.f3113n = 0.0f;
            this.o = 0.0f;
            this.f3114p = 0;
            this.f3115q = 0;
            this.f3116r = 0;
            this.f3117s = 0;
            this.t = false;
            this.f3118u = Paint.Style.FILL_AND_STROKE;
            this.f3102a = iVar;
            this.f3103b = null;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            f fVar = new f(this);
            fVar.g = true;
            return fVar;
        }
    }

    public f() {
        this(new i());
    }

    public f(Context context, AttributeSet attributeSet, int i4, int i5) {
        this(i.b(context, attributeSet, i4, i5).a());
    }

    public f(b bVar) {
        this.f3084d = new l.f[4];
        this.f3085e = new l.f[4];
        this.f3086f = new BitSet(8);
        this.f3087h = new Matrix();
        this.f3088i = new Path();
        this.f3089j = new Path();
        this.f3090k = new RectF();
        this.f3091l = new RectF();
        this.f3092m = new Region();
        this.f3093n = new Region();
        Paint paint = new Paint(1);
        this.f3094p = paint;
        Paint paint2 = new Paint(1);
        this.f3095q = paint2;
        this.f3096r = new m2.a();
        this.t = Looper.getMainLooper().getThread() == Thread.currentThread() ? j.a.f3151a : new j();
        this.f3099w = new RectF();
        this.f3100x = true;
        this.c = bVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        Paint paint3 = f3083y;
        paint3.setColor(-1);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        l();
        k(getState());
        this.f3097s = new a();
    }

    public f(i iVar) {
        this(new b(iVar));
    }

    public final void b(RectF rectF, Path path) {
        j jVar = this.t;
        b bVar = this.c;
        jVar.a(bVar.f3102a, bVar.f3109j, rectF, this.f3097s, path);
        if (this.c.f3108i != 1.0f) {
            Matrix matrix = this.f3087h;
            matrix.reset();
            float f4 = this.c.f3108i;
            matrix.setScale(f4, f4, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.f3099w, true);
    }

    public final PorterDuffColorFilter c(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z3) {
        int color;
        int d4;
        if (colorStateList == null || mode == null) {
            return (!z3 || (d4 = d((color = paint.getColor()))) == color) ? null : new PorterDuffColorFilter(d4, PorterDuff.Mode.SRC_IN);
        }
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z3) {
            colorForState = d(colorForState);
        }
        return new PorterDuffColorFilter(colorForState, mode);
    }

    public final int d(int i4) {
        b bVar = this.c;
        float f4 = bVar.f3113n + bVar.o + bVar.f3112m;
        f2.a aVar = bVar.f3103b;
        if (aVar == null || !aVar.f2465a) {
            return i4;
        }
        if (!(z.a.c(i4, 255) == aVar.c)) {
            return i4;
        }
        float f5 = 0.0f;
        if (aVar.f2467d > 0.0f && f4 > 0.0f) {
            f5 = Math.min(((((float) Math.log1p(f4 / r3)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        }
        return z.a.c(s.w(z.a.c(i4, 255), aVar.f2466b, f5), Color.alpha(i4));
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0128, code lost:
    
        if (r12 < 29) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x012e, code lost:
    
        if (r0 == false) goto L61;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x024e  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void draw(android.graphics.Canvas r21) {
        /*
            Method dump skipped, instructions count: 662
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n2.f.draw(android.graphics.Canvas):void");
    }

    public final void e(Canvas canvas) {
        if (this.f3086f.cardinality() > 0) {
            Log.w("f", "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        int i4 = this.c.f3116r;
        Path path = this.f3088i;
        m2.a aVar = this.f3096r;
        if (i4 != 0) {
            canvas.drawPath(path, aVar.f3007a);
        }
        for (int i5 = 0; i5 < 4; i5++) {
            l.f fVar = this.f3084d[i5];
            int i6 = this.c.f3115q;
            Matrix matrix = l.f.f3169a;
            fVar.a(matrix, aVar, i6, canvas);
            this.f3085e[i5].a(matrix, aVar, this.c.f3115q, canvas);
        }
        if (this.f3100x) {
            double d4 = this.c.f3116r;
            double sin = Math.sin(Math.toRadians(r0.f3117s));
            Double.isNaN(d4);
            Double.isNaN(d4);
            int i7 = (int) (sin * d4);
            double d5 = this.c.f3116r;
            double cos = Math.cos(Math.toRadians(r2.f3117s));
            Double.isNaN(d5);
            Double.isNaN(d5);
            canvas.translate(-i7, -r2);
            canvas.drawPath(path, f3083y);
            canvas.translate(i7, (int) (cos * d5));
        }
    }

    public final void f(Canvas canvas, Paint paint, Path path, i iVar, RectF rectF) {
        if (!iVar.d(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float a4 = iVar.f3125f.a(rectF) * this.c.f3109j;
            canvas.drawRoundRect(rectF, a4, a4, paint);
        }
    }

    public final RectF g() {
        RectF rectF = this.f3090k;
        rectF.set(getBounds());
        return rectF;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        boolean isConvex;
        b bVar = this.c;
        if (bVar.f3114p == 2) {
            return;
        }
        if (bVar.f3102a.d(g())) {
            outline.setRoundRect(getBounds(), this.c.f3102a.f3124e.a(g()) * this.c.f3109j);
            return;
        }
        RectF g = g();
        Path path = this.f3088i;
        b(g, path);
        isConvex = path.isConvex();
        if (isConvex || Build.VERSION.SDK_INT >= 29) {
            try {
                outline.setConvexPath(path);
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.c.f3107h;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.f3092m;
        region.set(bounds);
        RectF g = g();
        Path path = this.f3088i;
        b(g, path);
        Region region2 = this.f3093n;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    public final void h(Context context) {
        this.c.f3103b = new f2.a(context);
        m();
    }

    public final void i(float f4) {
        b bVar = this.c;
        if (bVar.f3113n != f4) {
            bVar.f3113n = f4;
            m();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.g = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        ColorStateList colorStateList4;
        return super.isStateful() || ((colorStateList = this.c.f3106f) != null && colorStateList.isStateful()) || (((colorStateList2 = this.c.f3105e) != null && colorStateList2.isStateful()) || (((colorStateList3 = this.c.f3104d) != null && colorStateList3.isStateful()) || ((colorStateList4 = this.c.c) != null && colorStateList4.isStateful())));
    }

    public final void j(ColorStateList colorStateList) {
        b bVar = this.c;
        if (bVar.c != colorStateList) {
            bVar.c = colorStateList;
            onStateChange(getState());
        }
    }

    public final boolean k(int[] iArr) {
        boolean z3;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.c.c == null || color2 == (colorForState2 = this.c.c.getColorForState(iArr, (color2 = (paint2 = this.f3094p).getColor())))) {
            z3 = false;
        } else {
            paint2.setColor(colorForState2);
            z3 = true;
        }
        if (this.c.f3104d == null || color == (colorForState = this.c.f3104d.getColorForState(iArr, (color = (paint = this.f3095q).getColor())))) {
            return z3;
        }
        paint.setColor(colorForState);
        return true;
    }

    public final boolean l() {
        PorterDuffColorFilter porterDuffColorFilter = this.f3098u;
        PorterDuffColorFilter porterDuffColorFilter2 = this.v;
        b bVar = this.c;
        this.f3098u = c(bVar.f3106f, bVar.g, this.f3094p, true);
        b bVar2 = this.c;
        this.v = c(bVar2.f3105e, bVar2.g, this.f3095q, false);
        b bVar3 = this.c;
        if (bVar3.t) {
            this.f3096r.a(bVar3.f3106f.getColorForState(getState(), 0));
        }
        return (Objects.equals(porterDuffColorFilter, this.f3098u) && Objects.equals(porterDuffColorFilter2, this.v)) ? false : true;
    }

    public final void m() {
        b bVar = this.c;
        float f4 = bVar.f3113n + bVar.o;
        bVar.f3115q = (int) Math.ceil(0.75f * f4);
        this.c.f3116r = (int) Math.ceil(f4 * 0.25f);
        l();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        this.c = new b(this.c);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.g = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable, i2.k.b
    public boolean onStateChange(int[] iArr) {
        boolean z3 = k(iArr) || l();
        if (z3) {
            invalidateSelf();
        }
        return z3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i4) {
        b bVar = this.c;
        if (bVar.f3111l != i4) {
            bVar.f3111l = i4;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.c.getClass();
        super.invalidateSelf();
    }

    @Override // n2.m
    public final void setShapeAppearanceModel(i iVar) {
        this.c.f3102a = iVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, a0.e
    public final void setTint(int i4) {
        setTintList(ColorStateList.valueOf(i4));
    }

    @Override // android.graphics.drawable.Drawable, a0.e
    public void setTintList(ColorStateList colorStateList) {
        this.c.f3106f = colorStateList;
        l();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, a0.e
    public void setTintMode(PorterDuff.Mode mode) {
        b bVar = this.c;
        if (bVar.g != mode) {
            bVar.g = mode;
            l();
            super.invalidateSelf();
        }
    }
}
