package v0;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Build;
import android.util.AttributeSet;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import z.c;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class i extends v0.h {

    /* renamed from: l, reason: collision with root package name */
    public static final PorterDuff.Mode f3728l = PorterDuff.Mode.SRC_IN;

    /* renamed from: d, reason: collision with root package name */
    public g f3729d;

    /* renamed from: e, reason: collision with root package name */
    public PorterDuffColorFilter f3730e;

    /* renamed from: f, reason: collision with root package name */
    public ColorFilter f3731f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f3732h;

    /* renamed from: i, reason: collision with root package name */
    public final float[] f3733i;

    /* renamed from: j, reason: collision with root package name */
    public final Matrix f3734j;

    /* renamed from: k, reason: collision with root package name */
    public final Rect f3735k;

    public static class a extends e {
        public a() {
        }

        public a(a aVar) {
            super(aVar);
        }
    }

    public static class b extends e {

        /* renamed from: e, reason: collision with root package name */
        public y.b f3736e;

        /* renamed from: f, reason: collision with root package name */
        public float f3737f;
        public y.b g;

        /* renamed from: h, reason: collision with root package name */
        public float f3738h;

        /* renamed from: i, reason: collision with root package name */
        public float f3739i;

        /* renamed from: j, reason: collision with root package name */
        public float f3740j;

        /* renamed from: k, reason: collision with root package name */
        public float f3741k;

        /* renamed from: l, reason: collision with root package name */
        public float f3742l;

        /* renamed from: m, reason: collision with root package name */
        public Paint.Cap f3743m;

        /* renamed from: n, reason: collision with root package name */
        public Paint.Join f3744n;
        public float o;

        public b() {
            this.f3737f = 0.0f;
            this.f3738h = 1.0f;
            this.f3739i = 1.0f;
            this.f3740j = 0.0f;
            this.f3741k = 1.0f;
            this.f3742l = 0.0f;
            this.f3743m = Paint.Cap.BUTT;
            this.f3744n = Paint.Join.MITER;
            this.o = 4.0f;
        }

        public b(b bVar) {
            super(bVar);
            this.f3737f = 0.0f;
            this.f3738h = 1.0f;
            this.f3739i = 1.0f;
            this.f3740j = 0.0f;
            this.f3741k = 1.0f;
            this.f3742l = 0.0f;
            this.f3743m = Paint.Cap.BUTT;
            this.f3744n = Paint.Join.MITER;
            this.o = 4.0f;
            this.f3736e = bVar.f3736e;
            this.f3737f = bVar.f3737f;
            this.f3738h = bVar.f3738h;
            this.g = bVar.g;
            this.c = bVar.c;
            this.f3739i = bVar.f3739i;
            this.f3740j = bVar.f3740j;
            this.f3741k = bVar.f3741k;
            this.f3742l = bVar.f3742l;
            this.f3743m = bVar.f3743m;
            this.f3744n = bVar.f3744n;
            this.o = bVar.o;
        }

        @Override // v0.i.d
        public final boolean a() {
            return this.g.b() || this.f3736e.b();
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
        @Override // v0.i.d
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean b(int[] r7) {
            /*
                r6 = this;
                y.b r0 = r6.g
                boolean r1 = r0.b()
                r2 = 1
                r3 = 0
                if (r1 == 0) goto L1c
                android.content.res.ColorStateList r1 = r0.f3893b
                int r4 = r1.getDefaultColor()
                int r1 = r1.getColorForState(r7, r4)
                int r4 = r0.c
                if (r1 == r4) goto L1c
                r0.c = r1
                r0 = 1
                goto L1d
            L1c:
                r0 = 0
            L1d:
                y.b r1 = r6.f3736e
                boolean r4 = r1.b()
                if (r4 == 0) goto L36
                android.content.res.ColorStateList r4 = r1.f3893b
                int r5 = r4.getDefaultColor()
                int r7 = r4.getColorForState(r7, r5)
                int r4 = r1.c
                if (r7 == r4) goto L36
                r1.c = r7
                goto L37
            L36:
                r2 = 0
            L37:
                r7 = r2 | r0
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: v0.i.b.b(int[]):boolean");
        }

        public float getFillAlpha() {
            return this.f3739i;
        }

        public int getFillColor() {
            return this.g.c;
        }

        public float getStrokeAlpha() {
            return this.f3738h;
        }

        public int getStrokeColor() {
            return this.f3736e.c;
        }

        public float getStrokeWidth() {
            return this.f3737f;
        }

        public float getTrimPathEnd() {
            return this.f3741k;
        }

        public float getTrimPathOffset() {
            return this.f3742l;
        }

        public float getTrimPathStart() {
            return this.f3740j;
        }

        public void setFillAlpha(float f4) {
            this.f3739i = f4;
        }

        public void setFillColor(int i4) {
            this.g.c = i4;
        }

        public void setStrokeAlpha(float f4) {
            this.f3738h = f4;
        }

        public void setStrokeColor(int i4) {
            this.f3736e.c = i4;
        }

        public void setStrokeWidth(float f4) {
            this.f3737f = f4;
        }

        public void setTrimPathEnd(float f4) {
            this.f3741k = f4;
        }

        public void setTrimPathOffset(float f4) {
            this.f3742l = f4;
        }

        public void setTrimPathStart(float f4) {
            this.f3740j = f4;
        }
    }

    public static abstract class d {
        public boolean a() {
            return false;
        }

        public boolean b(int[] iArr) {
            return false;
        }
    }

    public static class f {

        /* renamed from: p, reason: collision with root package name */
        public static final Matrix f3758p = new Matrix();

        /* renamed from: a, reason: collision with root package name */
        public final Path f3759a;

        /* renamed from: b, reason: collision with root package name */
        public final Path f3760b;
        public final Matrix c;

        /* renamed from: d, reason: collision with root package name */
        public Paint f3761d;

        /* renamed from: e, reason: collision with root package name */
        public Paint f3762e;

        /* renamed from: f, reason: collision with root package name */
        public PathMeasure f3763f;
        public final c g;

        /* renamed from: h, reason: collision with root package name */
        public float f3764h;

        /* renamed from: i, reason: collision with root package name */
        public float f3765i;

        /* renamed from: j, reason: collision with root package name */
        public float f3766j;

        /* renamed from: k, reason: collision with root package name */
        public float f3767k;

        /* renamed from: l, reason: collision with root package name */
        public int f3768l;

        /* renamed from: m, reason: collision with root package name */
        public String f3769m;

        /* renamed from: n, reason: collision with root package name */
        public Boolean f3770n;
        public final n.b<String, Object> o;

        public f() {
            this.c = new Matrix();
            this.f3764h = 0.0f;
            this.f3765i = 0.0f;
            this.f3766j = 0.0f;
            this.f3767k = 0.0f;
            this.f3768l = 255;
            this.f3769m = null;
            this.f3770n = null;
            this.o = new n.b<>();
            this.g = new c();
            this.f3759a = new Path();
            this.f3760b = new Path();
        }

        public f(f fVar) {
            this.c = new Matrix();
            this.f3764h = 0.0f;
            this.f3765i = 0.0f;
            this.f3766j = 0.0f;
            this.f3767k = 0.0f;
            this.f3768l = 255;
            this.f3769m = null;
            this.f3770n = null;
            n.b<String, Object> bVar = new n.b<>();
            this.o = bVar;
            this.g = new c(fVar.g, bVar);
            this.f3759a = new Path(fVar.f3759a);
            this.f3760b = new Path(fVar.f3760b);
            this.f3764h = fVar.f3764h;
            this.f3765i = fVar.f3765i;
            this.f3766j = fVar.f3766j;
            this.f3767k = fVar.f3767k;
            this.f3768l = fVar.f3768l;
            this.f3769m = fVar.f3769m;
            String str = fVar.f3769m;
            if (str != null) {
                bVar.put(str, this);
            }
            this.f3770n = fVar.f3770n;
        }

        public final void a(c cVar, Matrix matrix, Canvas canvas, int i4, int i5) {
            int i6;
            float f4;
            boolean z3;
            cVar.f3745a.set(matrix);
            Matrix matrix2 = cVar.f3745a;
            matrix2.preConcat(cVar.f3752j);
            canvas.save();
            char c = 0;
            int i7 = 0;
            while (true) {
                ArrayList<d> arrayList = cVar.f3746b;
                if (i7 >= arrayList.size()) {
                    canvas.restore();
                    return;
                }
                d dVar = arrayList.get(i7);
                if (dVar instanceof c) {
                    a((c) dVar, matrix2, canvas, i4, i5);
                } else if (dVar instanceof e) {
                    e eVar = (e) dVar;
                    float f5 = i4 / this.f3766j;
                    float f6 = i5 / this.f3767k;
                    float min = Math.min(f5, f6);
                    Matrix matrix3 = this.c;
                    matrix3.set(matrix2);
                    matrix3.postScale(f5, f6);
                    float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
                    matrix2.mapVectors(fArr);
                    float hypot = (float) Math.hypot(fArr[c], fArr[1]);
                    i6 = i7;
                    float hypot2 = (float) Math.hypot(fArr[2], fArr[3]);
                    float f7 = (fArr[0] * fArr[3]) - (fArr[1] * fArr[2]);
                    float max = Math.max(hypot, hypot2);
                    float abs = max > 0.0f ? Math.abs(f7) / max : 0.0f;
                    if (abs != 0.0f) {
                        eVar.getClass();
                        Path path = this.f3759a;
                        path.reset();
                        c.a[] aVarArr = eVar.f3755a;
                        if (aVarArr != null) {
                            c.a.b(aVarArr, path);
                        }
                        Path path2 = this.f3760b;
                        path2.reset();
                        if (eVar instanceof a) {
                            path2.setFillType(eVar.c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                            path2.addPath(path, matrix3);
                            canvas.clipPath(path2);
                        } else {
                            b bVar = (b) eVar;
                            float f8 = bVar.f3740j;
                            if (f8 != 0.0f || bVar.f3741k != 1.0f) {
                                float f9 = bVar.f3742l;
                                float f10 = (f8 + f9) % 1.0f;
                                float f11 = (bVar.f3741k + f9) % 1.0f;
                                if (this.f3763f == null) {
                                    this.f3763f = new PathMeasure();
                                }
                                this.f3763f.setPath(path, false);
                                float length = this.f3763f.getLength();
                                float f12 = f10 * length;
                                float f13 = f11 * length;
                                path.reset();
                                if (f12 > f13) {
                                    this.f3763f.getSegment(f12, length, path, true);
                                    f4 = 0.0f;
                                    this.f3763f.getSegment(0.0f, f13, path, true);
                                } else {
                                    f4 = 0.0f;
                                    this.f3763f.getSegment(f12, f13, path, true);
                                }
                                path.rLineTo(f4, f4);
                            }
                            path2.addPath(path, matrix3);
                            y.b bVar2 = bVar.g;
                            if ((bVar2.f3892a != null) || bVar2.c != 0) {
                                if (this.f3762e == null) {
                                    Paint paint = new Paint(1);
                                    this.f3762e = paint;
                                    paint.setStyle(Paint.Style.FILL);
                                }
                                Paint paint2 = this.f3762e;
                                Shader shader = bVar2.f3892a;
                                if (shader != null) {
                                    shader.setLocalMatrix(matrix3);
                                    paint2.setShader(shader);
                                    paint2.setAlpha(Math.round(bVar.f3739i * 255.0f));
                                } else {
                                    paint2.setShader(null);
                                    paint2.setAlpha(255);
                                    int i8 = bVar2.c;
                                    float f14 = bVar.f3739i;
                                    PorterDuff.Mode mode = i.f3728l;
                                    paint2.setColor((i8 & 16777215) | (((int) (Color.alpha(i8) * f14)) << 24));
                                }
                                paint2.setColorFilter(null);
                                path2.setFillType(bVar.c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                                canvas.drawPath(path2, paint2);
                            }
                            y.b bVar3 = bVar.f3736e;
                            if ((bVar3.f3892a != null) || bVar3.c != 0) {
                                if (this.f3761d == null) {
                                    z3 = true;
                                    Paint paint3 = new Paint(1);
                                    this.f3761d = paint3;
                                    paint3.setStyle(Paint.Style.STROKE);
                                } else {
                                    z3 = true;
                                }
                                Paint paint4 = this.f3761d;
                                Paint.Join join = bVar.f3744n;
                                if (join != null) {
                                    paint4.setStrokeJoin(join);
                                }
                                Paint.Cap cap = bVar.f3743m;
                                if (cap != null) {
                                    paint4.setStrokeCap(cap);
                                }
                                paint4.setStrokeMiter(bVar.o);
                                Shader shader2 = bVar3.f3892a;
                                if (shader2 == null) {
                                    z3 = false;
                                }
                                if (z3) {
                                    shader2.setLocalMatrix(matrix3);
                                    paint4.setShader(shader2);
                                    paint4.setAlpha(Math.round(bVar.f3738h * 255.0f));
                                } else {
                                    paint4.setShader(null);
                                    paint4.setAlpha(255);
                                    int i9 = bVar3.c;
                                    float f15 = bVar.f3738h;
                                    PorterDuff.Mode mode2 = i.f3728l;
                                    paint4.setColor((i9 & 16777215) | (((int) (Color.alpha(i9) * f15)) << 24));
                                }
                                paint4.setColorFilter(null);
                                paint4.setStrokeWidth(bVar.f3737f * abs * min);
                                canvas.drawPath(path2, paint4);
                            }
                        }
                    }
                    i7 = i6 + 1;
                    c = 0;
                }
                i6 = i7;
                i7 = i6 + 1;
                c = 0;
            }
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.f3768l;
        }

        public void setAlpha(float f4) {
            setRootAlpha((int) (f4 * 255.0f));
        }

        public void setRootAlpha(int i4) {
            this.f3768l = i4;
        }
    }

    public static class g extends Drawable.ConstantState {

        /* renamed from: a, reason: collision with root package name */
        public int f3771a;

        /* renamed from: b, reason: collision with root package name */
        public f f3772b;
        public ColorStateList c;

        /* renamed from: d, reason: collision with root package name */
        public PorterDuff.Mode f3773d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f3774e;

        /* renamed from: f, reason: collision with root package name */
        public Bitmap f3775f;
        public ColorStateList g;

        /* renamed from: h, reason: collision with root package name */
        public PorterDuff.Mode f3776h;

        /* renamed from: i, reason: collision with root package name */
        public int f3777i;

        /* renamed from: j, reason: collision with root package name */
        public boolean f3778j;

        /* renamed from: k, reason: collision with root package name */
        public boolean f3779k;

        /* renamed from: l, reason: collision with root package name */
        public Paint f3780l;

        public g() {
            this.c = null;
            this.f3773d = i.f3728l;
            this.f3772b = new f();
        }

        public g(g gVar) {
            this.c = null;
            this.f3773d = i.f3728l;
            if (gVar != null) {
                this.f3771a = gVar.f3771a;
                f fVar = new f(gVar.f3772b);
                this.f3772b = fVar;
                if (gVar.f3772b.f3762e != null) {
                    fVar.f3762e = new Paint(gVar.f3772b.f3762e);
                }
                if (gVar.f3772b.f3761d != null) {
                    this.f3772b.f3761d = new Paint(gVar.f3772b.f3761d);
                }
                this.c = gVar.c;
                this.f3773d = gVar.f3773d;
                this.f3774e = gVar.f3774e;
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f3771a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            return new i(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            return new i(this);
        }
    }

    public static class h extends Drawable.ConstantState {

        /* renamed from: a, reason: collision with root package name */
        public final Drawable.ConstantState f3781a;

        public h(Drawable.ConstantState constantState) {
            this.f3781a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final boolean canApplyTheme() {
            boolean canApplyTheme;
            canApplyTheme = this.f3781a.canApplyTheme();
            return canApplyTheme;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f3781a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            i iVar = new i();
            iVar.c = (VectorDrawable) this.f3781a.newDrawable();
            return iVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            i iVar = new i();
            iVar.c = (VectorDrawable) this.f3781a.newDrawable(resources);
            return iVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
            Drawable newDrawable;
            i iVar = new i();
            newDrawable = this.f3781a.newDrawable(resources, theme);
            iVar.c = (VectorDrawable) newDrawable;
            return iVar;
        }
    }

    public i() {
        this.f3732h = true;
        this.f3733i = new float[9];
        this.f3734j = new Matrix();
        this.f3735k = new Rect();
        this.f3729d = new g();
    }

    public i(g gVar) {
        this.f3732h = true;
        this.f3733i = new float[9];
        this.f3734j = new Matrix();
        this.f3735k = new Rect();
        this.f3729d = gVar;
        this.f3730e = a(gVar.c, gVar.f3773d);
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.c;
        if (drawable == null) {
            return false;
        }
        a0.c.a(drawable);
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00bf, code lost:
    
        if ((r5 == r10.getWidth() && r6 == r9.f3775f.getHeight()) == false) goto L40;
     */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void draw(android.graphics.Canvas r19) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.i.draw(android.graphics.Canvas):void");
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.c;
        return drawable != null ? drawable.getAlpha() : this.f3729d.f3772b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.c;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f3729d.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        ColorFilter colorFilter;
        Drawable drawable = this.c;
        if (drawable == null) {
            return this.f3731f;
        }
        if (Build.VERSION.SDK_INT < 21) {
            return null;
        }
        colorFilter = drawable.getColorFilter();
        return colorFilter;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.c != null && Build.VERSION.SDK_INT >= 24) {
            return new h(this.c.getConstantState());
        }
        this.f3729d.f3771a = getChangingConfigurations();
        return this.f3729d;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.c;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f3729d.f3772b.f3765i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.c;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f3729d.f3772b.f3764h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.c;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        Drawable drawable = this.c;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e0  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void inflate(android.content.res.Resources r23, org.xmlpull.v1.XmlPullParser r24, android.util.AttributeSet r25, android.content.res.Resources.Theme r26) {
        /*
            Method dump skipped, instructions count: 1024
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.i.inflate(android.content.res.Resources, org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.content.res.Resources$Theme):void");
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = this.c;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.c;
        return drawable != null ? drawable.isAutoMirrored() : this.f3729d.f3774e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        Drawable drawable = this.c;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (!super.isStateful()) {
            g gVar = this.f3729d;
            if (gVar != null) {
                f fVar = gVar.f3772b;
                if (fVar.f3770n == null) {
                    fVar.f3770n = Boolean.valueOf(fVar.g.a());
                }
                if (fVar.f3770n.booleanValue() || ((colorStateList = this.f3729d.c) != null && colorStateList.isStateful())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.c;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.g && super.mutate() == this) {
            this.f3729d = new g(this.f3729d);
            this.g = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.c;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z3;
        PorterDuff.Mode mode;
        Drawable drawable = this.c;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        g gVar = this.f3729d;
        ColorStateList colorStateList = gVar.c;
        if (colorStateList == null || (mode = gVar.f3773d) == null) {
            z3 = false;
        } else {
            this.f3730e = a(colorStateList, mode);
            invalidateSelf();
            z3 = true;
        }
        f fVar = gVar.f3772b;
        if (fVar.f3770n == null) {
            fVar.f3770n = Boolean.valueOf(fVar.g.a());
        }
        if (fVar.f3770n.booleanValue()) {
            boolean b4 = gVar.f3772b.g.b(iArr);
            gVar.f3779k |= b4;
            if (b4) {
                invalidateSelf();
                return true;
            }
        }
        return z3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j4) {
        Drawable drawable = this.c;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j4);
        } else {
            super.scheduleSelf(runnable, j4);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i4) {
        Drawable drawable = this.c;
        if (drawable != null) {
            drawable.setAlpha(i4);
        } else if (this.f3729d.f3772b.getRootAlpha() != i4) {
            this.f3729d.f3772b.setRootAlpha(i4);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z3) {
        Drawable drawable = this.c;
        if (drawable != null) {
            drawable.setAutoMirrored(z3);
        } else {
            this.f3729d.f3774e = z3;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.c;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f3731f = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable, a0.e
    public final void setTint(int i4) {
        Drawable drawable = this.c;
        if (drawable != null) {
            a0.c.g(drawable, i4);
        } else {
            setTintList(ColorStateList.valueOf(i4));
        }
    }

    @Override // android.graphics.drawable.Drawable, a0.e
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.c;
        if (drawable != null) {
            a0.c.h(drawable, colorStateList);
            return;
        }
        g gVar = this.f3729d;
        if (gVar.c != colorStateList) {
            gVar.c = colorStateList;
            this.f3730e = a(colorStateList, gVar.f3773d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable, a0.e
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.c;
        if (drawable != null) {
            a0.c.i(drawable, mode);
            return;
        }
        g gVar = this.f3729d;
        if (gVar.f3773d != mode) {
            gVar.f3773d = mode;
            this.f3730e = a(gVar.c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z3, boolean z4) {
        Drawable drawable = this.c;
        return drawable != null ? drawable.setVisible(z3, z4) : super.setVisible(z3, z4);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.c;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    public static class c extends d {

        /* renamed from: a, reason: collision with root package name */
        public final Matrix f3745a;

        /* renamed from: b, reason: collision with root package name */
        public final ArrayList<d> f3746b;
        public float c;

        /* renamed from: d, reason: collision with root package name */
        public float f3747d;

        /* renamed from: e, reason: collision with root package name */
        public float f3748e;

        /* renamed from: f, reason: collision with root package name */
        public float f3749f;
        public float g;

        /* renamed from: h, reason: collision with root package name */
        public float f3750h;

        /* renamed from: i, reason: collision with root package name */
        public float f3751i;

        /* renamed from: j, reason: collision with root package name */
        public final Matrix f3752j;

        /* renamed from: k, reason: collision with root package name */
        public final int f3753k;

        /* renamed from: l, reason: collision with root package name */
        public String f3754l;

        public c() {
            this.f3745a = new Matrix();
            this.f3746b = new ArrayList<>();
            this.c = 0.0f;
            this.f3747d = 0.0f;
            this.f3748e = 0.0f;
            this.f3749f = 1.0f;
            this.g = 1.0f;
            this.f3750h = 0.0f;
            this.f3751i = 0.0f;
            this.f3752j = new Matrix();
            this.f3754l = null;
        }

        @Override // v0.i.d
        public final boolean a() {
            int i4 = 0;
            while (true) {
                ArrayList<d> arrayList = this.f3746b;
                if (i4 >= arrayList.size()) {
                    return false;
                }
                if (arrayList.get(i4).a()) {
                    return true;
                }
                i4++;
            }
        }

        @Override // v0.i.d
        public final boolean b(int[] iArr) {
            int i4 = 0;
            boolean z3 = false;
            while (true) {
                ArrayList<d> arrayList = this.f3746b;
                if (i4 >= arrayList.size()) {
                    return z3;
                }
                z3 |= arrayList.get(i4).b(iArr);
                i4++;
            }
        }

        public final void c() {
            Matrix matrix = this.f3752j;
            matrix.reset();
            matrix.postTranslate(-this.f3747d, -this.f3748e);
            matrix.postScale(this.f3749f, this.g);
            matrix.postRotate(this.c, 0.0f, 0.0f);
            matrix.postTranslate(this.f3750h + this.f3747d, this.f3751i + this.f3748e);
        }

        public String getGroupName() {
            return this.f3754l;
        }

        public Matrix getLocalMatrix() {
            return this.f3752j;
        }

        public float getPivotX() {
            return this.f3747d;
        }

        public float getPivotY() {
            return this.f3748e;
        }

        public float getRotation() {
            return this.c;
        }

        public float getScaleX() {
            return this.f3749f;
        }

        public float getScaleY() {
            return this.g;
        }

        public float getTranslateX() {
            return this.f3750h;
        }

        public float getTranslateY() {
            return this.f3751i;
        }

        public void setPivotX(float f4) {
            if (f4 != this.f3747d) {
                this.f3747d = f4;
                c();
            }
        }

        public void setPivotY(float f4) {
            if (f4 != this.f3748e) {
                this.f3748e = f4;
                c();
            }
        }

        public void setRotation(float f4) {
            if (f4 != this.c) {
                this.c = f4;
                c();
            }
        }

        public void setScaleX(float f4) {
            if (f4 != this.f3749f) {
                this.f3749f = f4;
                c();
            }
        }

        public void setScaleY(float f4) {
            if (f4 != this.g) {
                this.g = f4;
                c();
            }
        }

        public void setTranslateX(float f4) {
            if (f4 != this.f3750h) {
                this.f3750h = f4;
                c();
            }
        }

        public void setTranslateY(float f4) {
            if (f4 != this.f3751i) {
                this.f3751i = f4;
                c();
            }
        }

        public c(c cVar, n.b<String, Object> bVar) {
            e aVar;
            this.f3745a = new Matrix();
            this.f3746b = new ArrayList<>();
            this.c = 0.0f;
            this.f3747d = 0.0f;
            this.f3748e = 0.0f;
            this.f3749f = 1.0f;
            this.g = 1.0f;
            this.f3750h = 0.0f;
            this.f3751i = 0.0f;
            Matrix matrix = new Matrix();
            this.f3752j = matrix;
            this.f3754l = null;
            this.c = cVar.c;
            this.f3747d = cVar.f3747d;
            this.f3748e = cVar.f3748e;
            this.f3749f = cVar.f3749f;
            this.g = cVar.g;
            this.f3750h = cVar.f3750h;
            this.f3751i = cVar.f3751i;
            String str = cVar.f3754l;
            this.f3754l = str;
            this.f3753k = cVar.f3753k;
            if (str != null) {
                bVar.put(str, this);
            }
            matrix.set(cVar.f3752j);
            ArrayList<d> arrayList = cVar.f3746b;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                d dVar = arrayList.get(i4);
                if (dVar instanceof c) {
                    this.f3746b.add(new c((c) dVar, bVar));
                } else {
                    if (dVar instanceof b) {
                        aVar = new b((b) dVar);
                    } else {
                        if (!(dVar instanceof a)) {
                            throw new IllegalStateException("Unknown object in the tree!");
                        }
                        aVar = new a((a) dVar);
                    }
                    this.f3746b.add(aVar);
                    String str2 = aVar.f3756b;
                    if (str2 != null) {
                        bVar.put(str2, aVar);
                    }
                }
            }
        }
    }

    public static abstract class e extends d {

        /* renamed from: a, reason: collision with root package name */
        public c.a[] f3755a;

        /* renamed from: b, reason: collision with root package name */
        public String f3756b;
        public int c;

        /* renamed from: d, reason: collision with root package name */
        public final int f3757d;

        public e() {
            this.f3755a = null;
            this.c = 0;
        }

        public c.a[] getPathData() {
            return this.f3755a;
        }

        public String getPathName() {
            return this.f3756b;
        }

        public void setPathData(c.a[] aVarArr) {
            if (!z.c.a(this.f3755a, aVarArr)) {
                this.f3755a = z.c.e(aVarArr);
                return;
            }
            c.a[] aVarArr2 = this.f3755a;
            for (int i4 = 0; i4 < aVarArr.length; i4++) {
                aVarArr2[i4].f3927a = aVarArr[i4].f3927a;
                int i5 = 0;
                while (true) {
                    float[] fArr = aVarArr[i4].f3928b;
                    if (i5 < fArr.length) {
                        aVarArr2[i4].f3928b[i5] = fArr[i5];
                        i5++;
                    }
                }
            }
        }

        public e(e eVar) {
            this.f3755a = null;
            this.c = 0;
            this.f3756b = eVar.f3756b;
            this.f3757d = eVar.f3757d;
            this.f3755a = z.c.e(eVar.f3755a);
        }
    }
}
