package n2;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import java.util.ArrayList;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    @Deprecated
    public float f3153a;

    /* renamed from: b, reason: collision with root package name */
    @Deprecated
    public float f3154b;

    @Deprecated
    public float c;

    /* renamed from: d, reason: collision with root package name */
    @Deprecated
    public float f3155d;

    /* renamed from: e, reason: collision with root package name */
    @Deprecated
    public float f3156e;

    /* renamed from: f, reason: collision with root package name */
    @Deprecated
    public float f3157f;
    public final ArrayList g = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f3158h = new ArrayList();

    public static class a extends f {

        /* renamed from: b, reason: collision with root package name */
        public final c f3159b;

        public a(c cVar) {
            this.f3159b = cVar;
        }

        @Override // n2.l.f
        public final void a(Matrix matrix, m2.a aVar, int i4, Canvas canvas) {
            c cVar = this.f3159b;
            float f4 = cVar.f3166f;
            float f5 = cVar.g;
            RectF rectF = new RectF(cVar.f3163b, cVar.c, cVar.f3164d, cVar.f3165e);
            aVar.getClass();
            boolean z3 = f5 < 0.0f;
            Path path = aVar.g;
            int[] iArr = m2.a.f3005k;
            if (z3) {
                iArr[0] = 0;
                iArr[1] = aVar.f3011f;
                iArr[2] = aVar.f3010e;
                iArr[3] = aVar.f3009d;
            } else {
                path.rewind();
                path.moveTo(rectF.centerX(), rectF.centerY());
                path.arcTo(rectF, f4, f5);
                path.close();
                float f6 = -i4;
                rectF.inset(f6, f6);
                iArr[0] = 0;
                iArr[1] = aVar.f3009d;
                iArr[2] = aVar.f3010e;
                iArr[3] = aVar.f3011f;
            }
            float width = rectF.width() / 2.0f;
            if (width <= 0.0f) {
                return;
            }
            float f7 = 1.0f - (i4 / width);
            float[] fArr = m2.a.f3006l;
            fArr[1] = f7;
            fArr[2] = ((1.0f - f7) / 2.0f) + f7;
            Paint paint = aVar.f3008b;
            paint.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), width, iArr, fArr, Shader.TileMode.CLAMP));
            canvas.save();
            canvas.concat(matrix);
            if (!z3) {
                canvas.clipPath(path, Region.Op.DIFFERENCE);
                canvas.drawPath(path, aVar.f3012h);
            }
            canvas.drawArc(rectF, f4, f5, true, paint);
            canvas.restore();
        }
    }

    public static class b extends f {

        /* renamed from: b, reason: collision with root package name */
        public final d f3160b;
        public final float c;

        /* renamed from: d, reason: collision with root package name */
        public final float f3161d;

        public b(d dVar, float f4, float f5) {
            this.f3160b = dVar;
            this.c = f4;
            this.f3161d = f5;
        }

        @Override // n2.l.f
        public final void a(Matrix matrix, m2.a aVar, int i4, Canvas canvas) {
            d dVar = this.f3160b;
            float f4 = dVar.c;
            float f5 = this.f3161d;
            float f6 = dVar.f3167b;
            float f7 = this.c;
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(f4 - f5, f6 - f7), 0.0f);
            Matrix matrix2 = new Matrix(matrix);
            matrix2.preTranslate(f7, f5);
            matrix2.preRotate(b());
            aVar.getClass();
            rectF.bottom += i4;
            rectF.offset(0.0f, -i4);
            int[] iArr = m2.a.f3003i;
            iArr[0] = aVar.f3011f;
            iArr[1] = aVar.f3010e;
            iArr[2] = aVar.f3009d;
            Paint paint = aVar.c;
            float f8 = rectF.left;
            paint.setShader(new LinearGradient(f8, rectF.top, f8, rectF.bottom, iArr, m2.a.f3004j, Shader.TileMode.CLAMP));
            canvas.save();
            canvas.concat(matrix2);
            canvas.drawRect(rectF, paint);
            canvas.restore();
        }

        public final float b() {
            d dVar = this.f3160b;
            return (float) Math.toDegrees(Math.atan((dVar.c - this.f3161d) / (dVar.f3167b - this.c)));
        }
    }

    public static class c extends e {

        /* renamed from: h, reason: collision with root package name */
        public static final RectF f3162h = new RectF();

        /* renamed from: b, reason: collision with root package name */
        @Deprecated
        public float f3163b;

        @Deprecated
        public float c;

        /* renamed from: d, reason: collision with root package name */
        @Deprecated
        public float f3164d;

        /* renamed from: e, reason: collision with root package name */
        @Deprecated
        public float f3165e;

        /* renamed from: f, reason: collision with root package name */
        @Deprecated
        public float f3166f;

        @Deprecated
        public float g;

        public c(float f4, float f5, float f6, float f7) {
            this.f3163b = f4;
            this.c = f5;
            this.f3164d = f6;
            this.f3165e = f7;
        }

        @Override // n2.l.e
        public final void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f3168a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = f3162h;
            rectF.set(this.f3163b, this.c, this.f3164d, this.f3165e);
            path.arcTo(rectF, this.f3166f, this.g, false);
            path.transform(matrix);
        }
    }

    public static class d extends e {

        /* renamed from: b, reason: collision with root package name */
        public float f3167b;
        public float c;

        @Override // n2.l.e
        public final void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f3168a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f3167b, this.c);
            path.transform(matrix);
        }
    }

    public static abstract class e {

        /* renamed from: a, reason: collision with root package name */
        public final Matrix f3168a = new Matrix();

        public abstract void a(Matrix matrix, Path path);
    }

    public static abstract class f {

        /* renamed from: a, reason: collision with root package name */
        public static final Matrix f3169a = new Matrix();

        public abstract void a(Matrix matrix, m2.a aVar, int i4, Canvas canvas);
    }

    public l() {
        e(0.0f, 270.0f, 0.0f);
    }

    public final void a(float f4, float f5, float f6, float f7, float f8, float f9) {
        c cVar = new c(f4, f5, f6, f7);
        cVar.f3166f = f8;
        cVar.g = f9;
        this.g.add(cVar);
        a aVar = new a(cVar);
        float f10 = f8 + f9;
        boolean z3 = f9 < 0.0f;
        if (z3) {
            f8 = (f8 + 180.0f) % 360.0f;
        }
        float f11 = z3 ? (180.0f + f10) % 360.0f : f10;
        b(f8);
        this.f3158h.add(aVar);
        this.f3156e = f11;
        double d4 = f10;
        this.c = (((f6 - f4) / 2.0f) * ((float) Math.cos(Math.toRadians(d4)))) + ((f4 + f6) * 0.5f);
        this.f3155d = (((f7 - f5) / 2.0f) * ((float) Math.sin(Math.toRadians(d4)))) + ((f5 + f7) * 0.5f);
    }

    public final void b(float f4) {
        float f5 = this.f3156e;
        if (f5 == f4) {
            return;
        }
        float f6 = ((f4 - f5) + 360.0f) % 360.0f;
        if (f6 > 180.0f) {
            return;
        }
        float f7 = this.c;
        float f8 = this.f3155d;
        c cVar = new c(f7, f8, f7, f8);
        cVar.f3166f = this.f3156e;
        cVar.g = f6;
        this.f3158h.add(new a(cVar));
        this.f3156e = f4;
    }

    public final void c(Matrix matrix, Path path) {
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((e) arrayList.get(i4)).a(matrix, path);
        }
    }

    public final void d(float f4, float f5) {
        d dVar = new d();
        dVar.f3167b = f4;
        dVar.c = f5;
        this.g.add(dVar);
        b bVar = new b(dVar, this.c, this.f3155d);
        float b4 = bVar.b() + 270.0f;
        float b5 = bVar.b() + 270.0f;
        b(b4);
        this.f3158h.add(bVar);
        this.f3156e = b5;
        this.c = f4;
        this.f3155d = f5;
    }

    public final void e(float f4, float f5, float f6) {
        this.f3153a = 0.0f;
        this.f3154b = f4;
        this.c = 0.0f;
        this.f3155d = f4;
        this.f3156e = f5;
        this.f3157f = (f5 + f6) % 360.0f;
        this.g.clear();
        this.f3158h.clear();
    }
}
