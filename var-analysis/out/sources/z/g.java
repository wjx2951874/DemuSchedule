package z;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import y.c;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class g extends e {
    public final Class<?> g;

    /* renamed from: h, reason: collision with root package name */
    public final Constructor<?> f3939h;

    /* renamed from: i, reason: collision with root package name */
    public final Method f3940i;

    /* renamed from: j, reason: collision with root package name */
    public final Method f3941j;

    /* renamed from: k, reason: collision with root package name */
    public final Method f3942k;

    /* renamed from: l, reason: collision with root package name */
    public final Method f3943l;

    /* renamed from: m, reason: collision with root package name */
    public final Method f3944m;

    public g() {
        Class<?> cls;
        Method method;
        Constructor<?> constructor;
        Method method2;
        Method method3;
        Method method4;
        Method method5;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            method2 = o(cls);
            method3 = p(cls);
            method4 = cls.getMethod("freeze", new Class[0]);
            method = cls.getMethod("abortCreation", new Class[0]);
            method5 = q(cls);
        } catch (ClassNotFoundException | NoSuchMethodException e4) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class ".concat(e4.getClass().getName()), e4);
            cls = null;
            method = null;
            constructor = null;
            method2 = null;
            method3 = null;
            method4 = null;
            method5 = null;
        }
        this.g = cls;
        this.f3939h = constructor;
        this.f3940i = method2;
        this.f3941j = method3;
        this.f3942k = method4;
        this.f3943l = method;
        this.f3944m = method5;
    }

    public static Method o(Class cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    public static Method p(Class cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromBuffer", ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
    }

    @Override // z.e, z.l
    public final Typeface a(Context context, c.b bVar, Resources resources, int i4) {
        Object obj;
        FontVariationAxis[] fromFontVariationSettings;
        if (!n()) {
            return super.a(context, bVar, resources, i4);
        }
        try {
            obj = this.f3939h.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            obj = null;
        }
        if (obj == null) {
            return null;
        }
        for (c.C0072c c0072c : bVar.f3894a) {
            String str = c0072c.f3895a;
            int i5 = c0072c.f3898e;
            int i6 = c0072c.f3896b;
            boolean z3 = c0072c.c;
            fromFontVariationSettings = FontVariationAxis.fromFontVariationSettings(c0072c.f3897d);
            if (!k(context, obj, str, i5, i6, z3 ? 1 : 0, fromFontVariationSettings)) {
                try {
                    this.f3943l.invoke(obj, new Object[0]);
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                }
                return null;
            }
        }
        if (m(obj)) {
            return l(obj);
        }
        return null;
    }

    @Override // z.e, z.l
    public final Typeface b(Context context, d0.l[] lVarArr, int i4) {
        Object obj;
        Typeface l4;
        boolean z3;
        if (lVarArr.length < 1) {
            return null;
        }
        if (n()) {
            HashMap hashMap = new HashMap();
            for (d0.l lVar : lVarArr) {
                if (lVar.f2341e == 0) {
                    Uri uri = lVar.f2338a;
                    if (!hashMap.containsKey(uri)) {
                        hashMap.put(uri, m.e(context, uri));
                    }
                }
            }
            Map unmodifiableMap = Collections.unmodifiableMap(hashMap);
            try {
                obj = this.f3939h.newInstance(new Object[0]);
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
                obj = null;
            }
            if (obj == null) {
                return null;
            }
            int length = lVarArr.length;
            int i5 = 0;
            boolean z4 = false;
            while (true) {
                Method method = this.f3943l;
                if (i5 >= length) {
                    if (!z4) {
                        try {
                            method.invoke(obj, new Object[0]);
                            return null;
                        } catch (IllegalAccessException | InvocationTargetException unused2) {
                            return null;
                        }
                    }
                    if (m(obj) && (l4 = l(obj)) != null) {
                        return Typeface.create(l4, i4);
                    }
                    return null;
                }
                d0.l lVar2 = lVarArr[i5];
                ByteBuffer byteBuffer = (ByteBuffer) unmodifiableMap.get(lVar2.f2338a);
                if (byteBuffer != null) {
                    try {
                        z3 = ((Boolean) this.f3941j.invoke(obj, byteBuffer, Integer.valueOf(lVar2.f2339b), null, Integer.valueOf(lVar2.c), Integer.valueOf(lVar2.f2340d ? 1 : 0))).booleanValue();
                    } catch (IllegalAccessException | InvocationTargetException unused3) {
                        z3 = false;
                    }
                    if (!z3) {
                        try {
                            method.invoke(obj, new Object[0]);
                            return null;
                        } catch (IllegalAccessException | InvocationTargetException unused4) {
                            return null;
                        }
                    }
                    z4 = true;
                }
                i5++;
            }
        } else {
            d0.l f4 = f(i4, lVarArr);
            try {
                ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(f4.f2338a, "r", null);
                if (openFileDescriptor == null) {
                    if (openFileDescriptor != null) {
                        openFileDescriptor.close();
                    }
                    return null;
                }
                try {
                    Typeface build = new Typeface.Builder(openFileDescriptor.getFileDescriptor()).setWeight(f4.c).setItalic(f4.f2340d).build();
                    openFileDescriptor.close();
                    return build;
                } finally {
                }
            } catch (IOException unused5) {
                return null;
            }
        }
    }

    @Override // z.l
    public final Typeface d(Context context, Resources resources, int i4, String str, int i5) {
        Object obj;
        if (!n()) {
            return super.d(context, resources, i4, str, i5);
        }
        try {
            obj = this.f3939h.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            obj = null;
        }
        if (obj == null) {
            return null;
        }
        if (!k(context, obj, str, 0, -1, -1, null)) {
            try {
                this.f3943l.invoke(obj, new Object[0]);
            } catch (IllegalAccessException | InvocationTargetException unused2) {
            }
            return null;
        }
        if (m(obj)) {
            return l(obj);
        }
        return null;
    }

    public final boolean k(Context context, Object obj, String str, int i4, int i5, int i6, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f3940i.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Typeface l(Object obj) {
        try {
            Object newInstance = Array.newInstance(this.g, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) this.f3944m.invoke(null, newInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean m(Object obj) {
        try {
            return ((Boolean) this.f3942k.invoke(obj, new Object[0])).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public final boolean n() {
        Method method = this.f3940i;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return method != null;
    }

    public Method q(Class<?> cls) {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass(), cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
