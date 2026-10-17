package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class d0 {

    /* renamed from: l, reason: collision with root package name */
    public static final RectF f459l = new RectF();

    /* renamed from: m, reason: collision with root package name */
    @SuppressLint({"BanConcurrentHashMap"})
    public static final ConcurrentHashMap<String, Method> f460m = new ConcurrentHashMap<>();

    /* renamed from: a, reason: collision with root package name */
    public int f461a = 0;

    /* renamed from: b, reason: collision with root package name */
    public boolean f462b = false;
    public float c = -1.0f;

    /* renamed from: d, reason: collision with root package name */
    public float f463d = -1.0f;

    /* renamed from: e, reason: collision with root package name */
    public float f464e = -1.0f;

    /* renamed from: f, reason: collision with root package name */
    public int[] f465f = new int[0];
    public boolean g = false;

    /* renamed from: h, reason: collision with root package name */
    public TextPaint f466h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f467i;

    /* renamed from: j, reason: collision with root package name */
    public final Context f468j;

    /* renamed from: k, reason: collision with root package name */
    public final c f469k;

    public static class a extends c {
        @Override // androidx.appcompat.widget.d0.c
        public void a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection((TextDirectionHeuristic) d0.e(textView, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR));
        }
    }

    public static class b extends a {
        @Override // androidx.appcompat.widget.d0.a, androidx.appcompat.widget.d0.c
        public void a(StaticLayout.Builder builder, TextView textView) {
            TextDirectionHeuristic textDirectionHeuristic;
            textDirectionHeuristic = textView.getTextDirectionHeuristic();
            builder.setTextDirection(textDirectionHeuristic);
        }

        @Override // androidx.appcompat.widget.d0.c
        public boolean b(TextView textView) {
            boolean isHorizontallyScrollable;
            isHorizontallyScrollable = textView.isHorizontallyScrollable();
            return isHorizontallyScrollable;
        }
    }

    public static class c {
        public void a(StaticLayout.Builder builder, TextView textView) {
        }

        public boolean b(TextView textView) {
            return ((Boolean) d0.e(textView, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue();
        }
    }

    static {
        new ConcurrentHashMap();
    }

    public d0(TextView textView) {
        this.f467i = textView;
        this.f468j = textView.getContext();
        int i4 = Build.VERSION.SDK_INT;
        this.f469k = i4 >= 29 ? new b() : i4 >= 23 ? new a() : new c();
    }

    public static int[] b(int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            return iArr;
        }
        Arrays.sort(iArr);
        ArrayList arrayList = new ArrayList();
        for (int i4 : iArr) {
            if (i4 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i4)) < 0) {
                arrayList.add(Integer.valueOf(i4));
            }
        }
        if (length == arrayList.size()) {
            return iArr;
        }
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        for (int i5 = 0; i5 < size; i5++) {
            iArr2[i5] = ((Integer) arrayList.get(i5)).intValue();
        }
        return iArr2;
    }

    public static Method d(String str) {
        try {
            ConcurrentHashMap<String, Method> concurrentHashMap = f460m;
            Method method = concurrentHashMap.get(str);
            if (method == null && (method = TextView.class.getDeclaredMethod(str, new Class[0])) != null) {
                method.setAccessible(true);
                concurrentHashMap.put(str, method);
            }
            return method;
        } catch (Exception e4) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e4);
            return null;
        }
    }

    public static <T> T e(Object obj, String str, T t) {
        try {
            return (T) d(str).invoke(obj, new Object[0]);
        } catch (Exception e4) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e4);
            return t;
        }
    }

    public final void a() {
        if (i() && this.f461a != 0) {
            if (this.f462b) {
                if (this.f467i.getMeasuredHeight() <= 0 || this.f467i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.f469k.b(this.f467i) ? 1048576 : (this.f467i.getMeasuredWidth() - this.f467i.getTotalPaddingLeft()) - this.f467i.getTotalPaddingRight();
                int height = (this.f467i.getHeight() - this.f467i.getCompoundPaddingBottom()) - this.f467i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f459l;
                synchronized (rectF) {
                    rectF.setEmpty();
                    rectF.right = measuredWidth;
                    rectF.bottom = height;
                    float c4 = c(rectF);
                    if (c4 != this.f467i.getTextSize()) {
                        f(0, c4);
                    }
                }
            }
            this.f462b = true;
        }
    }

    public final int c(RectF rectF) {
        int i4;
        int i5;
        StaticLayout staticLayout;
        StaticLayout.Builder obtain;
        StaticLayout.Builder alignment;
        StaticLayout.Builder lineSpacing;
        StaticLayout.Builder includePad;
        int breakStrategy;
        StaticLayout.Builder breakStrategy2;
        int hyphenationFrequency;
        StaticLayout.Builder hyphenationFrequency2;
        CharSequence transformation;
        int length = this.f465f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i6 = length - 1;
        int i7 = 1;
        int i8 = 0;
        while (i7 <= i6) {
            int i9 = (i7 + i6) / 2;
            int i10 = this.f465f[i9];
            TextView textView = this.f467i;
            CharSequence text = textView.getText();
            TransformationMethod transformationMethod = textView.getTransformationMethod();
            if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, textView)) != null) {
                text = transformation;
            }
            int i11 = Build.VERSION.SDK_INT;
            int maxLines = textView.getMaxLines();
            TextPaint textPaint = this.f466h;
            if (textPaint == null) {
                this.f466h = new TextPaint();
            } else {
                textPaint.reset();
            }
            this.f466h.set(textView.getPaint());
            this.f466h.setTextSize(i10);
            Layout.Alignment alignment2 = (Layout.Alignment) e(textView, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL);
            int round = Math.round(rectF.right);
            if (i11 >= 23) {
                obtain = StaticLayout.Builder.obtain(text, 0, text.length(), this.f466h, round);
                alignment = obtain.setAlignment(alignment2);
                lineSpacing = alignment.setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier());
                includePad = lineSpacing.setIncludePad(textView.getIncludeFontPadding());
                breakStrategy = textView.getBreakStrategy();
                breakStrategy2 = includePad.setBreakStrategy(breakStrategy);
                hyphenationFrequency = textView.getHyphenationFrequency();
                hyphenationFrequency2 = breakStrategy2.setHyphenationFrequency(hyphenationFrequency);
                hyphenationFrequency2.setMaxLines(maxLines == -1 ? Integer.MAX_VALUE : maxLines);
                try {
                    this.f469k.a(obtain, textView);
                } catch (ClassCastException unused) {
                    Log.w("ACTVAutoSizeHelper", "Failed to obtain TextDirectionHeuristic, auto size may be incorrect");
                }
                staticLayout = obtain.build();
                i5 = maxLines;
                i4 = -1;
            } else {
                i4 = -1;
                i5 = maxLines;
                staticLayout = new StaticLayout(text, this.f466h, round, alignment2, textView.getLineSpacingMultiplier(), textView.getLineSpacingExtra(), textView.getIncludeFontPadding());
            }
            if ((i5 == i4 || (staticLayout.getLineCount() <= i5 && staticLayout.getLineEnd(staticLayout.getLineCount() - 1) == text.length())) && ((float) staticLayout.getHeight()) <= rectF.bottom) {
                int i12 = i9 + 1;
                i8 = i7;
                i7 = i12;
            } else {
                i8 = i9 - 1;
                i6 = i8;
            }
        }
        return this.f465f[i8];
    }

    public final void f(int i4, float f4) {
        Context context = this.f468j;
        float applyDimension = TypedValue.applyDimension(i4, f4, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics());
        TextView textView = this.f467i;
        if (applyDimension != textView.getPaint().getTextSize()) {
            textView.getPaint().setTextSize(applyDimension);
            boolean isInLayout = textView.isInLayout();
            if (textView.getLayout() != null) {
                this.f462b = false;
                try {
                    Method d4 = d("nullLayouts");
                    if (d4 != null) {
                        d4.invoke(textView, new Object[0]);
                    }
                } catch (Exception e4) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e4);
                }
                if (isInLayout) {
                    textView.forceLayout();
                } else {
                    textView.requestLayout();
                }
                textView.invalidate();
            }
        }
    }

    public final boolean g() {
        if (i() && this.f461a == 1) {
            if (!this.g || this.f465f.length == 0) {
                int floor = ((int) Math.floor((this.f464e - this.f463d) / this.c)) + 1;
                int[] iArr = new int[floor];
                for (int i4 = 0; i4 < floor; i4++) {
                    iArr[i4] = Math.round((i4 * this.c) + this.f463d);
                }
                this.f465f = b(iArr);
            }
            this.f462b = true;
        } else {
            this.f462b = false;
        }
        return this.f462b;
    }

    public final boolean h() {
        boolean z3 = this.f465f.length > 0;
        this.g = z3;
        if (z3) {
            this.f461a = 1;
            this.f463d = r0[0];
            this.f464e = r0[r1 - 1];
            this.c = -1.0f;
        }
        return z3;
    }

    public final boolean i() {
        return !(this.f467i instanceof k);
    }

    public final void j(float f4, float f5, float f6) {
        if (f4 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f4 + "px) is less or equal to (0px)");
        }
        if (f5 <= f4) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f5 + "px) is less or equal to minimum auto-size text size (" + f4 + "px)");
        }
        if (f6 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f6 + "px) is less or equal to (0px)");
        }
        this.f461a = 1;
        this.f463d = f4;
        this.f464e = f5;
        this.c = f6;
        this.g = false;
    }
}
