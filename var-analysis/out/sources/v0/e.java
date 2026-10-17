package v0;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.InflateException;
import java.util.ArrayList;
import z.c;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class e {

    public static class a implements TypeEvaluator<c.a[]> {

        /* renamed from: a, reason: collision with root package name */
        public c.a[] f3724a;

        @Override // android.animation.TypeEvaluator
        public final c.a[] evaluate(float f4, c.a[] aVarArr, c.a[] aVarArr2) {
            c.a[] aVarArr3 = aVarArr;
            c.a[] aVarArr4 = aVarArr2;
            if (!z.c.a(aVarArr3, aVarArr4)) {
                throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
            }
            if (!z.c.a(this.f3724a, aVarArr3)) {
                this.f3724a = z.c.e(aVarArr3);
            }
            for (int i4 = 0; i4 < aVarArr3.length; i4++) {
                c.a aVar = this.f3724a[i4];
                c.a aVar2 = aVarArr3[i4];
                c.a aVar3 = aVarArr4[i4];
                aVar.getClass();
                aVar.f3927a = aVar2.f3927a;
                int i5 = 0;
                while (true) {
                    float[] fArr = aVar2.f3928b;
                    if (i5 < fArr.length) {
                        aVar.f3928b[i5] = (aVar3.f3928b[i5] * f4) + ((1.0f - f4) * fArr[i5]);
                        i5++;
                    }
                }
            }
            return this.f3724a;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0335, code lost:
    
        r1 = new android.animation.Animator[r13.size()];
        r2 = r13.iterator();
        r14 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0344, code lost:
    
        if (r2.hasNext() == false) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0346, code lost:
    
        r1[r14] = (android.animation.Animator) r2.next();
        r14 = r14 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0352, code lost:
    
        if (r33 != 0) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0354, code lost:
    
        r32.playTogether(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0358, code lost:
    
        r32.playSequentially(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x035b, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0331, code lost:
    
        if (r32 == null) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0333, code lost:
    
        if (r13 == null) goto L178;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x030a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.animation.Animator a(android.content.Context r27, android.content.res.Resources r28, android.content.res.Resources.Theme r29, android.content.res.XmlResourceParser r30, android.util.AttributeSet r31, android.animation.AnimatorSet r32, int r33) {
        /*
            Method dump skipped, instructions count: 860
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.e.a(android.content.Context, android.content.res.Resources, android.content.res.Resources$Theme, android.content.res.XmlResourceParser, android.util.AttributeSet, android.animation.AnimatorSet, int):android.animation.Animator");
    }

    public static Keyframe b(Keyframe keyframe, float f4) {
        return keyframe.getType() == Float.TYPE ? Keyframe.ofFloat(f4) : keyframe.getType() == Integer.TYPE ? Keyframe.ofInt(f4) : Keyframe.ofObject(f4);
    }

    public static PropertyValuesHolder c(TypedArray typedArray, int i4, int i5, int i6, String str) {
        PropertyValuesHolder ofFloat;
        PropertyValuesHolder ofObject;
        TypedValue peekValue = typedArray.peekValue(i5);
        boolean z3 = peekValue != null;
        int i7 = z3 ? peekValue.type : 0;
        TypedValue peekValue2 = typedArray.peekValue(i6);
        boolean z4 = peekValue2 != null;
        int i8 = z4 ? peekValue2.type : 0;
        if (i4 == 4) {
            i4 = ((z3 && d(i7)) || (z4 && d(i8))) ? 3 : 0;
        }
        boolean z5 = i4 == 0;
        PropertyValuesHolder propertyValuesHolder = null;
        if (i4 != 2) {
            f fVar = i4 == 3 ? f.f3725a : null;
            if (z5) {
                if (z3) {
                    float dimension = i7 == 5 ? typedArray.getDimension(i5, 0.0f) : typedArray.getFloat(i5, 0.0f);
                    if (z4) {
                        ofFloat = PropertyValuesHolder.ofFloat(str, dimension, i8 == 5 ? typedArray.getDimension(i6, 0.0f) : typedArray.getFloat(i6, 0.0f));
                    } else {
                        ofFloat = PropertyValuesHolder.ofFloat(str, dimension);
                    }
                } else {
                    ofFloat = PropertyValuesHolder.ofFloat(str, i8 == 5 ? typedArray.getDimension(i6, 0.0f) : typedArray.getFloat(i6, 0.0f));
                }
                propertyValuesHolder = ofFloat;
            } else if (z3) {
                int dimension2 = i7 == 5 ? (int) typedArray.getDimension(i5, 0.0f) : d(i7) ? typedArray.getColor(i5, 0) : typedArray.getInt(i5, 0);
                if (z4) {
                    propertyValuesHolder = PropertyValuesHolder.ofInt(str, dimension2, i8 == 5 ? (int) typedArray.getDimension(i6, 0.0f) : d(i8) ? typedArray.getColor(i6, 0) : typedArray.getInt(i6, 0));
                } else {
                    propertyValuesHolder = PropertyValuesHolder.ofInt(str, dimension2);
                }
            } else if (z4) {
                propertyValuesHolder = PropertyValuesHolder.ofInt(str, i8 == 5 ? (int) typedArray.getDimension(i6, 0.0f) : d(i8) ? typedArray.getColor(i6, 0) : typedArray.getInt(i6, 0));
            }
            if (propertyValuesHolder == null || fVar == null) {
                return propertyValuesHolder;
            }
            propertyValuesHolder.setEvaluator(fVar);
            return propertyValuesHolder;
        }
        String string = typedArray.getString(i5);
        String string2 = typedArray.getString(i6);
        c.a[] c = z.c.c(string);
        c.a[] c4 = z.c.c(string2);
        if (c == null && c4 == null) {
            return null;
        }
        if (c == null) {
            if (c4 != null) {
                return PropertyValuesHolder.ofObject(str, new a(), c4);
            }
            return null;
        }
        a aVar = new a();
        if (c4 == null) {
            ofObject = PropertyValuesHolder.ofObject(str, aVar, c);
        } else {
            if (!z.c.a(c, c4)) {
                throw new InflateException(" Can't morph from " + string + " to " + string2);
            }
            ofObject = PropertyValuesHolder.ofObject(str, aVar, c, c4);
        }
        return ofObject;
    }

    public static boolean d(int i4) {
        return i4 >= 28 && i4 <= 31;
    }

    public static ValueAnimator e(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, ObjectAnimator objectAnimator, XmlResourceParser xmlResourceParser) {
        ValueAnimator valueAnimator;
        TypedArray typedArray;
        TypedArray typedArray2;
        ValueAnimator valueAnimator2;
        TypedArray f4 = y.i.f(resources, theme, attributeSet, v0.a.g);
        TypedArray f5 = y.i.f(resources, theme, attributeSet, v0.a.f3715k);
        ValueAnimator valueAnimator3 = objectAnimator == null ? new ValueAnimator() : objectAnimator;
        long c = y.i.c(f4, xmlResourceParser, "duration", 1, 300);
        int i4 = 0;
        long c4 = y.i.c(f4, xmlResourceParser, "startOffset", 2, 0);
        int c5 = y.i.c(f4, xmlResourceParser, "valueType", 7, 4);
        if (y.i.e(xmlResourceParser, "valueFrom") && y.i.e(xmlResourceParser, "valueTo")) {
            if (c5 == 4) {
                TypedValue peekValue = f4.peekValue(5);
                boolean z3 = peekValue != null;
                int i5 = z3 ? peekValue.type : 0;
                TypedValue peekValue2 = f4.peekValue(6);
                boolean z4 = peekValue2 != null;
                c5 = ((z3 && d(i5)) || (z4 && d(z4 ? peekValue2.type : 0))) ? 3 : 0;
            }
            PropertyValuesHolder c6 = c(f4, c5, 5, 6, "");
            if (c6 != null) {
                valueAnimator3.setValues(c6);
            }
        }
        valueAnimator3.setDuration(c);
        valueAnimator3.setStartDelay(c4);
        valueAnimator3.setRepeatCount(y.i.c(f4, xmlResourceParser, "repeatCount", 3, 0));
        valueAnimator3.setRepeatMode(y.i.c(f4, xmlResourceParser, "repeatMode", 4, 1));
        if (f5 != null) {
            ObjectAnimator objectAnimator2 = (ObjectAnimator) valueAnimator3;
            String d4 = y.i.d(f5, xmlResourceParser, "pathData", 1);
            if (d4 != null) {
                String d5 = y.i.d(f5, xmlResourceParser, "propertyXName", 2);
                String d6 = y.i.d(f5, xmlResourceParser, "propertyYName", 3);
                if (d5 == null && d6 == null) {
                    throw new InflateException(f5.getPositionDescription() + " propertyXName or propertyYName is needed for PathData");
                }
                Path d7 = z.c.d(d4);
                PathMeasure pathMeasure = new PathMeasure(d7, false);
                ArrayList arrayList = new ArrayList();
                arrayList.add(Float.valueOf(0.0f));
                float f6 = 0.0f;
                do {
                    f6 += pathMeasure.getLength();
                    arrayList.add(Float.valueOf(f6));
                } while (pathMeasure.nextContour());
                PathMeasure pathMeasure2 = new PathMeasure(d7, false);
                int min = Math.min(100, ((int) (f6 / 0.5f)) + 1);
                float[] fArr = new float[min];
                float[] fArr2 = new float[min];
                float[] fArr3 = new float[2];
                float f7 = f6 / (min - 1);
                valueAnimator = valueAnimator3;
                typedArray = f4;
                int i6 = 0;
                float f8 = 0.0f;
                while (true) {
                    if (i4 >= min) {
                        break;
                    }
                    int i7 = min;
                    pathMeasure2.getPosTan(f8 - ((Float) arrayList.get(i6)).floatValue(), fArr3, null);
                    fArr[i4] = fArr3[0];
                    fArr2[i4] = fArr3[1];
                    f8 += f7;
                    int i8 = i6 + 1;
                    if (i8 < arrayList.size() && f8 > ((Float) arrayList.get(i8)).floatValue()) {
                        pathMeasure2.nextContour();
                        i6 = i8;
                    }
                    i4++;
                    min = i7;
                }
                PropertyValuesHolder ofFloat = d5 != null ? PropertyValuesHolder.ofFloat(d5, fArr) : null;
                PropertyValuesHolder ofFloat2 = d6 != null ? PropertyValuesHolder.ofFloat(d6, fArr2) : null;
                if (ofFloat == null) {
                    i4 = 0;
                    objectAnimator2.setValues(ofFloat2);
                } else {
                    i4 = 0;
                    if (ofFloat2 == null) {
                        objectAnimator2.setValues(ofFloat);
                    } else {
                        objectAnimator2.setValues(ofFloat, ofFloat2);
                    }
                }
            } else {
                valueAnimator = valueAnimator3;
                typedArray = f4;
                objectAnimator2.setPropertyName(y.i.d(f5, xmlResourceParser, "propertyName", 0));
            }
        } else {
            valueAnimator = valueAnimator3;
            typedArray = f4;
        }
        if (y.i.e(xmlResourceParser, "interpolator")) {
            typedArray2 = typedArray;
            i4 = typedArray2.getResourceId(i4, i4);
        } else {
            typedArray2 = typedArray;
        }
        if (i4 > 0) {
            valueAnimator2 = valueAnimator;
            valueAnimator2.setInterpolator(d.b(context, i4));
        } else {
            valueAnimator2 = valueAnimator;
        }
        typedArray2.recycle();
        if (f5 != null) {
            f5.recycle();
        }
        return valueAnimator2;
    }
}
