package z;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import y.c;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class e extends l {

    /* renamed from: b, reason: collision with root package name */
    public static Class<?> f3932b = null;
    public static Constructor<?> c = null;

    /* renamed from: d, reason: collision with root package name */
    public static Method f3933d = null;

    /* renamed from: e, reason: collision with root package name */
    public static Method f3934e = null;

    /* renamed from: f, reason: collision with root package name */
    public static boolean f3935f = false;

    public static boolean h(Object obj, String str, int i4, boolean z3) {
        j();
        try {
            return ((Boolean) f3933d.invoke(obj, str, Integer.valueOf(i4), Boolean.valueOf(z3))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e4) {
            throw new RuntimeException(e4);
        }
    }

    public static File i(ParcelFileDescriptor parcelFileDescriptor) {
        try {
            String readlink = Os.readlink("/proc/self/fd/" + parcelFileDescriptor.getFd());
            if (OsConstants.S_ISREG(Os.stat(readlink).st_mode)) {
                return new File(readlink);
            }
            return null;
        } catch (ErrnoException unused) {
            return null;
        }
    }

    public static void j() {
        Class<?> cls;
        Method method;
        Constructor<?> constructor;
        Method method2;
        if (f3935f) {
            return;
        }
        f3935f = true;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
        } catch (ClassNotFoundException | NoSuchMethodException e4) {
            Log.e("TypefaceCompatApi21Impl", e4.getClass().getName(), e4);
            cls = null;
            method = null;
            constructor = null;
            method2 = null;
        }
        c = constructor;
        f3932b = cls;
        f3933d = method2;
        f3934e = method;
    }

    @Override // z.l
    public Typeface a(Context context, c.b bVar, Resources resources, int i4) {
        j();
        try {
            Object newInstance = c.newInstance(new Object[0]);
            for (c.C0072c c0072c : bVar.f3894a) {
                File d4 = m.d(context);
                if (d4 == null) {
                    return null;
                }
                try {
                    if (!m.b(d4, resources, c0072c.f3899f)) {
                        return null;
                    }
                    if (!h(newInstance, d4.getPath(), c0072c.f3896b, c0072c.c)) {
                        return null;
                    }
                } catch (RuntimeException unused) {
                    return null;
                } finally {
                    d4.delete();
                }
            }
            j();
            try {
                Object newInstance2 = Array.newInstance(f3932b, 1);
                Array.set(newInstance2, 0, newInstance);
                return (Typeface) f3934e.invoke(null, newInstance2);
            } catch (IllegalAccessException | InvocationTargetException e4) {
                throw new RuntimeException(e4);
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // z.l
    public Typeface b(Context context, d0.l[] lVarArr, int i4) {
        if (lVarArr.length < 1) {
            return null;
        }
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
                File i5 = i(openFileDescriptor);
                if (i5 != null && i5.canRead()) {
                    Typeface createFromFile = Typeface.createFromFile(i5);
                    openFileDescriptor.close();
                    return createFromFile;
                }
                FileInputStream fileInputStream = new FileInputStream(openFileDescriptor.getFileDescriptor());
                try {
                    Typeface c4 = c(context, fileInputStream);
                    fileInputStream.close();
                    openFileDescriptor.close();
                    return c4;
                } finally {
                }
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }
}
