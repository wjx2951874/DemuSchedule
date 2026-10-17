package n2;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.navigation.s;
import java.util.ArrayList;
import java.util.BitSet;
import n2.f;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final l[] f3141a = new l[4];

    /* renamed from: b, reason: collision with root package name */
    public final Matrix[] f3142b = new Matrix[4];
    public final Matrix[] c = new Matrix[4];

    /* renamed from: d, reason: collision with root package name */
    public final PointF f3143d = new PointF();

    /* renamed from: e, reason: collision with root package name */
    public final Path f3144e = new Path();

    /* renamed from: f, reason: collision with root package name */
    public final Path f3145f = new Path();
    public final l g = new l();

    /* renamed from: h, reason: collision with root package name */
    public final float[] f3146h = new float[2];

    /* renamed from: i, reason: collision with root package name */
    public final float[] f3147i = new float[2];

    /* renamed from: j, reason: collision with root package name */
    public final Path f3148j = new Path();

    /* renamed from: k, reason: collision with root package name */
    public final Path f3149k = new Path();

    /* renamed from: l, reason: collision with root package name */
    public final boolean f3150l = true;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public static final j f3151a = new j();
    }

    public j() {
        for (int i4 = 0; i4 < 4; i4++) {
            this.f3141a[i4] = new l();
            this.f3142b[i4] = new Matrix();
            this.c[i4] = new Matrix();
        }
    }

    public final void a(i iVar, float f4, RectF rectF, f.a aVar, Path path) {
        int i4;
        Matrix[] matrixArr;
        float[] fArr;
        Matrix[] matrixArr2;
        l[] lVarArr;
        float centerX;
        float f5;
        Path path2;
        float f6;
        float f7;
        float f8;
        j jVar = this;
        i iVar2 = iVar;
        RectF rectF2 = rectF;
        f.a aVar2 = aVar;
        Path path3 = path;
        path.rewind();
        Path path4 = jVar.f3144e;
        path4.rewind();
        Path path5 = jVar.f3145f;
        path5.rewind();
        path5.addRect(rectF2, Path.Direction.CW);
        int i5 = 0;
        while (true) {
            i4 = 4;
            matrixArr = jVar.c;
            fArr = jVar.f3146h;
            matrixArr2 = jVar.f3142b;
            lVarArr = jVar.f3141a;
            if (i5 >= 4) {
                break;
            }
            c cVar = i5 != 1 ? i5 != 2 ? i5 != 3 ? iVar2.f3125f : iVar2.f3124e : iVar2.f3126h : iVar2.g;
            s sVar = i5 != 1 ? i5 != 2 ? i5 != 3 ? iVar2.f3122b : iVar2.f3121a : iVar2.f3123d : iVar2.c;
            l lVar = lVarArr[i5];
            sVar.getClass();
            sVar.v(f4, cVar.a(rectF2), lVar);
            int i6 = i5 + 1;
            float f9 = i6 * 90;
            matrixArr2[i5].reset();
            PointF pointF = jVar.f3143d;
            if (i5 == 1) {
                f6 = rectF2.right;
            } else if (i5 != 2) {
                f7 = i5 != 3 ? rectF2.right : rectF2.left;
                f8 = rectF2.top;
                pointF.set(f7, f8);
                matrixArr2[i5].setTranslate(pointF.x, pointF.y);
                matrixArr2[i5].preRotate(f9);
                l lVar2 = lVarArr[i5];
                fArr[0] = lVar2.c;
                fArr[1] = lVar2.f3155d;
                matrixArr2[i5].mapPoints(fArr);
                matrixArr[i5].reset();
                matrixArr[i5].setTranslate(fArr[0], fArr[1]);
                matrixArr[i5].preRotate(f9);
                rectF2 = rectF;
                i5 = i6;
            } else {
                f6 = rectF2.left;
            }
            f7 = f6;
            f8 = rectF2.bottom;
            pointF.set(f7, f8);
            matrixArr2[i5].setTranslate(pointF.x, pointF.y);
            matrixArr2[i5].preRotate(f9);
            l lVar22 = lVarArr[i5];
            fArr[0] = lVar22.c;
            fArr[1] = lVar22.f3155d;
            matrixArr2[i5].mapPoints(fArr);
            matrixArr[i5].reset();
            matrixArr[i5].setTranslate(fArr[0], fArr[1]);
            matrixArr[i5].preRotate(f9);
            rectF2 = rectF;
            i5 = i6;
        }
        char c = 1;
        char c4 = 0;
        int i7 = 0;
        while (i7 < i4) {
            l lVar3 = lVarArr[i7];
            fArr[c4] = lVar3.f3153a;
            fArr[c] = lVar3.f3154b;
            matrixArr2[i7].mapPoints(fArr);
            if (i7 == 0) {
                path3.moveTo(fArr[c4], fArr[c]);
            } else {
                path3.lineTo(fArr[c4], fArr[c]);
            }
            lVarArr[i7].c(matrixArr2[i7], path3);
            if (aVar2 != null) {
                l lVar4 = lVarArr[i7];
                Matrix matrix = matrixArr2[i7];
                f fVar = f.this;
                BitSet bitSet = fVar.f3086f;
                lVar4.getClass();
                bitSet.set(i7, false);
                lVar4.b(lVar4.f3157f);
                fVar.f3084d[i7] = new k(new ArrayList(lVar4.f3158h), new Matrix(matrix));
            }
            int i8 = i7 + 1;
            int i9 = i8 % 4;
            l lVar5 = lVarArr[i7];
            fArr[0] = lVar5.c;
            fArr[1] = lVar5.f3155d;
            matrixArr2[i7].mapPoints(fArr);
            l lVar6 = lVarArr[i9];
            float f10 = lVar6.f3153a;
            float[] fArr2 = jVar.f3147i;
            fArr2[0] = f10;
            fArr2[1] = lVar6.f3154b;
            matrixArr2[i9].mapPoints(fArr2);
            Path path6 = path4;
            float max = Math.max(((float) Math.hypot(fArr[0] - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, 0.0f);
            l lVar7 = lVarArr[i7];
            fArr[0] = lVar7.c;
            fArr[1] = lVar7.f3155d;
            matrixArr2[i7].mapPoints(fArr);
            if (i7 == 1 || i7 == 3) {
                centerX = rectF.centerX();
                f5 = fArr[0];
            } else {
                centerX = rectF.centerY();
                f5 = fArr[1];
            }
            float abs = Math.abs(centerX - f5);
            l lVar8 = jVar.g;
            lVar8.e(0.0f, 270.0f, 0.0f);
            (i7 != 1 ? i7 != 2 ? i7 != 3 ? iVar2.f3128j : iVar2.f3127i : iVar2.f3130l : iVar2.f3129k).a(max, abs, f4, lVar8);
            Path path7 = jVar.f3148j;
            path7.reset();
            lVar8.c(matrixArr[i7], path7);
            if (jVar.f3150l && (jVar.b(path7, i7) || jVar.b(path7, i9))) {
                path7.op(path7, path5, Path.Op.DIFFERENCE);
                fArr[0] = lVar8.f3153a;
                fArr[1] = lVar8.f3154b;
                matrixArr[i7].mapPoints(fArr);
                path2 = path6;
                path2.moveTo(fArr[0], fArr[1]);
                lVar8.c(matrixArr[i7], path2);
                aVar2 = aVar;
                path3 = path;
            } else {
                path2 = path6;
                path3 = path;
                lVar8.c(matrixArr[i7], path3);
                aVar2 = aVar;
            }
            if (aVar2 != null) {
                Matrix matrix2 = matrixArr[i7];
                f fVar2 = f.this;
                fVar2.f3086f.set(i7 + 4, false);
                lVar8.b(lVar8.f3157f);
                fVar2.f3085e[i7] = new k(new ArrayList(lVar8.f3158h), new Matrix(matrix2));
            }
            jVar = this;
            iVar2 = iVar;
            path4 = path2;
            i7 = i8;
            c = 1;
            i4 = 4;
            c4 = 0;
        }
        Path path8 = path4;
        path.close();
        path8.close();
        if (path8.isEmpty()) {
            return;
        }
        path3.op(path8, Path.Op.UNION);
    }

    public final boolean b(Path path, int i4) {
        Path path2 = this.f3149k;
        path2.reset();
        this.f3141a[i4].c(this.f3142b[i4], path2);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        path2.computeBounds(rectF, true);
        path.op(path2, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        if (rectF.isEmpty()) {
            return rectF.width() > 1.0f && rectF.height() > 1.0f;
        }
        return true;
    }
}
