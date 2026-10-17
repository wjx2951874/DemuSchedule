package z;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;
import y.c;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class f extends l {

    /* renamed from: b, reason: collision with root package name */
    public static final Class<?> f3936b;
    public static final Constructor<?> c;

    /* renamed from: d, reason: collision with root package name */
    public static final Method f3937d;

    /* renamed from: e, reason: collision with root package name */
    public static final Method f3938e;

    static {
        Class<?> cls;
        Method method;
        Constructor<?> constructor;
        Method method2;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            Class<?> cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
        } catch (ClassNotFoundException | NoSuchMethodException e4) {
            Log.e("TypefaceCompatApi24Impl", e4.getClass().getName(), e4);
            cls = null;
            method = null;
            constructor = null;
            method2 = null;
        }
        c = constructor;
        f3936b = cls;
        f3937d = method2;
        f3938e = method;
    }

    public static boolean h(Object obj, ByteBuffer byteBuffer, int i4, int i5, boolean z3) {
        try {
            return ((Boolean) f3937d.invoke(obj, byteBuffer, Integer.valueOf(i4), null, Integer.valueOf(i5), Boolean.valueOf(z3))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    @Override // z.l
    public final Typeface a(Context context, c.b bVar, Resources resources, int i4) {
        Object obj;
        MappedByteBuffer mappedByteBuffer;
        FileInputStream fileInputStream;
        try {
            obj = c.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            obj = null;
        }
        if (obj == null) {
            return null;
        }
        for (c.C0072c c0072c : bVar.f3894a) {
            int i5 = c0072c.f3899f;
            File d4 = m.d(context);
            if (d4 != null) {
                try {
                    if (m.b(d4, resources, i5)) {
                        try {
                            fileInputStream = new FileInputStream(d4);
                        } catch (IOException unused2) {
                            mappedByteBuffer = null;
                        }
                        try {
                            FileChannel channel = fileInputStream.getChannel();
                            mappedByteBuffer = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                            fileInputStream.close();
                            if (mappedByteBuffer != null || !h(obj, mappedByteBuffer, c0072c.f3898e, c0072c.f3896b, c0072c.c)) {
                                return null;
                            }
                        } finally {
                        }
                    }
                } finally {
                    d4.delete();
                }
            }
            mappedByteBuffer = null;
            if (mappedByteBuffer != null) {
                return null;
            }
        }
        try {
            Object newInstance = Array.newInstance(f3936b, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) f3938e.invoke(null, newInstance);
        } catch (IllegalAccessException | InvocationTargetException unused3) {
            return null;
        }
    }

    @Override // z.l
    public final Typeface b(Context context, d0.l[] lVarArr, int i4) {
        Object obj;
        Typeface typeface;
        try {
            obj = c.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            obj = null;
        }
        if (obj == null) {
            return null;
        }
        n.h hVar = new n.h();
        for (d0.l lVar : lVarArr) {
            Uri uri = lVar.f2338a;
            ByteBuffer byteBuffer = (ByteBuffer) hVar.getOrDefault(uri, null);
            if (byteBuffer == null) {
                byteBuffer = m.e(context, uri);
                hVar.put(uri, byteBuffer);
            }
            if (byteBuffer == null || !h(obj, byteBuffer, lVar.f2339b, lVar.c, lVar.f2340d)) {
                return null;
            }
        }
        try {
            Object newInstance = Array.newInstance(f3936b, 1);
            Array.set(newInstance, 0, obj);
            typeface = (Typeface) f3938e.invoke(null, newInstance);
        } catch (IllegalAccessException | InvocationTargetException unused2) {
            typeface = null;
        }
        if (typeface == null) {
            return null;
        }
        return Typeface.create(typeface, i4);
    }
}
