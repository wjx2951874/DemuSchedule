package e;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import androidx.appcompat.widget.q0;
import java.util.WeakHashMap;

@SuppressLint({"RestrictedAPI"})
/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final ThreadLocal<TypedValue> f2352a = new ThreadLocal<>();

    /* renamed from: b, reason: collision with root package name */
    public static final WeakHashMap<Context, SparseArray<C0035a>> f2353b = new WeakHashMap<>(0);
    public static final Object c = new Object();

    /* renamed from: e.a$a, reason: collision with other inner class name */
    public static class C0035a {

        /* renamed from: a, reason: collision with root package name */
        public final ColorStateList f2354a;

        /* renamed from: b, reason: collision with root package name */
        public final Configuration f2355b;

        public C0035a(ColorStateList colorStateList, Configuration configuration) {
            this.f2354a = colorStateList;
            this.f2355b = configuration;
        }
    }

    public static void a(Context context, int i4, ColorStateList colorStateList) {
        synchronized (c) {
            WeakHashMap<Context, SparseArray<C0035a>> weakHashMap = f2353b;
            SparseArray<C0035a> sparseArray = weakHashMap.get(context);
            if (sparseArray == null) {
                sparseArray = new SparseArray<>();
                weakHashMap.put(context, sparseArray);
            }
            sparseArray.append(i4, new C0035a(colorStateList, context.getResources().getConfiguration()));
        }
    }

    public static ColorStateList b(Context context, int i4) {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        C0035a c0035a;
        ColorStateList colorStateList4;
        if (Build.VERSION.SDK_INT >= 23) {
            colorStateList4 = context.getColorStateList(i4);
            return colorStateList4;
        }
        synchronized (c) {
            SparseArray<C0035a> sparseArray = f2353b.get(context);
            colorStateList = null;
            if (sparseArray != null && sparseArray.size() > 0 && (c0035a = sparseArray.get(i4)) != null) {
                if (c0035a.f2355b.equals(context.getResources().getConfiguration())) {
                    colorStateList2 = c0035a.f2354a;
                } else {
                    sparseArray.remove(i4);
                }
            }
            colorStateList2 = null;
        }
        if (colorStateList2 != null) {
            return colorStateList2;
        }
        Resources resources = context.getResources();
        ThreadLocal<TypedValue> threadLocal = f2352a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        resources.getValue(i4, typedValue, true);
        int i5 = typedValue.type;
        if (!(i5 >= 28 && i5 <= 31)) {
            Resources resources2 = context.getResources();
            try {
                colorStateList = y.a.a(resources2, resources2.getXml(i4), context.getTheme());
            } catch (Exception e4) {
                Log.e("AppCompatResources", "Failed to inflate ColorStateList, leaving it to the framework", e4);
            }
        }
        if (colorStateList != null) {
            a(context, i4, colorStateList);
            return colorStateList;
        }
        Object obj = x.a.f3868a;
        if (Build.VERSION.SDK_INT < 23) {
            return context.getResources().getColorStateList(i4);
        }
        colorStateList3 = context.getColorStateList(i4);
        return colorStateList3;
    }

    public static Drawable c(Context context, int i4) {
        return q0.d().f(context, i4);
    }
}
