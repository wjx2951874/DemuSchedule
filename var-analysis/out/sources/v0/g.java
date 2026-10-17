package v0;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import android.view.InflateException;
import android.view.animation.Interpolator;
import androidx.fragment.app.u0;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class g implements Interpolator {

    /* renamed from: a, reason: collision with root package name */
    public float[] f3726a;

    /* renamed from: b, reason: collision with root package name */
    public float[] f3727b;

    public g(Context context, AttributeSet attributeSet, XmlResourceParser xmlResourceParser) {
        TypedArray f4 = y.i.f(context.getResources(), context.getTheme(), attributeSet, a.f3716l);
        if (y.i.e(xmlResourceParser, "pathData")) {
            String d4 = y.i.d(f4, xmlResourceParser, "pathData", 4);
            Path d5 = z.c.d(d4);
            if (d5 == null) {
                throw new InflateException(u0.f("The path is null, which is created from ", d4));
            }
            a(d5);
        } else {
            if (!y.i.e(xmlResourceParser, "controlX1")) {
                throw new InflateException("pathInterpolator requires the controlX1 attribute");
            }
            if (!y.i.e(xmlResourceParser, "controlY1")) {
                throw new InflateException("pathInterpolator requires the controlY1 attribute");
            }
            float b4 = y.i.b(f4, xmlResourceParser, "controlX1", 0, 0.0f);
            float b5 = y.i.b(f4, xmlResourceParser, "controlY1", 1, 0.0f);
            boolean e4 = y.i.e(xmlResourceParser, "controlX2");
            if (e4 != y.i.e(xmlResourceParser, "controlY2")) {
                throw new InflateException("pathInterpolator requires both controlX2 and controlY2 for cubic Beziers.");
            }
            if (e4) {
                float b6 = y.i.b(f4, xmlResourceParser, "controlX2", 2, 0.0f);
                float b7 = y.i.b(f4, xmlResourceParser, "controlY2", 3, 0.0f);
                Path path = new Path();
                path.moveTo(0.0f, 0.0f);
                path.cubicTo(b4, b5, b6, b7, 1.0f, 1.0f);
                a(path);
            } else {
                Path path2 = new Path();
                path2.moveTo(0.0f, 0.0f);
                path2.quadTo(b4, b5, 1.0f, 1.0f);
                a(path2);
            }
        }
        f4.recycle();
    }

    public final void a(Path path) {
        int i4 = 0;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float length = pathMeasure.getLength();
        int min = Math.min(3000, ((int) (length / 0.002f)) + 1);
        if (min <= 0) {
            throw new IllegalArgumentException("The Path has a invalid length " + length);
        }
        this.f3726a = new float[min];
        this.f3727b = new float[min];
        float[] fArr = new float[2];
        for (int i5 = 0; i5 < min; i5++) {
            pathMeasure.getPosTan((i5 * length) / (min - 1), fArr, null);
            this.f3726a[i5] = fArr[0];
            this.f3727b[i5] = fArr[1];
        }
        if (Math.abs(this.f3726a[0]) <= 1.0E-5d && Math.abs(this.f3727b[0]) <= 1.0E-5d) {
            int i6 = min - 1;
            if (Math.abs(this.f3726a[i6] - 1.0f) <= 1.0E-5d && Math.abs(this.f3727b[i6] - 1.0f) <= 1.0E-5d) {
                float f4 = 0.0f;
                int i7 = 0;
                while (i4 < min) {
                    float[] fArr2 = this.f3726a;
                    int i8 = i7 + 1;
                    float f5 = fArr2[i7];
                    if (f5 < f4) {
                        throw new IllegalArgumentException("The Path cannot loop back on itself, x :" + f5);
                    }
                    fArr2[i4] = f5;
                    i4++;
                    f4 = f5;
                    i7 = i8;
                }
                if (pathMeasure.nextContour()) {
                    throw new IllegalArgumentException("The Path should be continuous, can't have 2+ contours");
                }
                return;
            }
        }
        StringBuilder sb = new StringBuilder("The Path must start at (0,0) and end at (1,1) start: ");
        sb.append(this.f3726a[0]);
        sb.append(",");
        sb.append(this.f3727b[0]);
        sb.append(" end:");
        int i9 = min - 1;
        sb.append(this.f3726a[i9]);
        sb.append(",");
        sb.append(this.f3727b[i9]);
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f4) {
        if (f4 <= 0.0f) {
            return 0.0f;
        }
        if (f4 >= 1.0f) {
            return 1.0f;
        }
        int length = this.f3726a.length - 1;
        int i4 = 0;
        while (length - i4 > 1) {
            int i5 = (i4 + length) / 2;
            if (f4 < this.f3726a[i5]) {
                length = i5;
            } else {
                i4 = i5;
            }
        }
        float[] fArr = this.f3726a;
        float f5 = fArr[length];
        float f6 = fArr[i4];
        float f7 = f5 - f6;
        if (f7 == 0.0f) {
            return this.f3727b[i4];
        }
        float f8 = (f4 - f6) / f7;
        float[] fArr2 = this.f3727b;
        float f9 = fArr2[i4];
        return ((fArr2[length] - f9) * f8) + f9;
    }
}
