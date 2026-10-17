package z;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentHashMap;
import y.c;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    @SuppressLint({"BanConcurrentHashMap"})
    public final ConcurrentHashMap<Long, c.b> f3945a = new ConcurrentHashMap<>();

    public interface a<T> {
        int a(T t);

        boolean b(T t);
    }

    public static <T> T e(T[] tArr, int i4, a<T> aVar) {
        int i5 = (i4 & 1) == 0 ? 400 : 700;
        boolean z3 = (i4 & 2) != 0;
        T t = null;
        int i6 = Integer.MAX_VALUE;
        for (T t3 : tArr) {
            int abs = (Math.abs(aVar.a(t3) - i5) * 2) + (aVar.b(t3) == z3 ? 0 : 1);
            if (t == null || i6 > abs) {
                t = t3;
                i6 = abs;
            }
        }
        return t;
    }

    public static long g(Typeface typeface) {
        if (typeface == null) {
            return 0L;
        }
        try {
            Field declaredField = Typeface.class.getDeclaredField("native_instance");
            declaredField.setAccessible(true);
            return ((Number) declaredField.get(typeface)).longValue();
        } catch (IllegalAccessException e4) {
            Log.e("TypefaceCompatBaseImpl", "Could not retrieve font from family.", e4);
            return 0L;
        } catch (NoSuchFieldException e5) {
            Log.e("TypefaceCompatBaseImpl", "Could not retrieve font from family.", e5);
            return 0L;
        }
    }

    public Typeface a(Context context, c.b bVar, Resources resources, int i4) {
        c.C0072c c0072c = (c.C0072c) e(bVar.f3894a, i4, new k());
        if (c0072c == null) {
            return null;
        }
        int i5 = c0072c.f3899f;
        Typeface d4 = d.f3929a.d(context, resources, i5, c0072c.f3895a, i4);
        if (d4 != null) {
            d.f3930b.b(d.b(resources, i5, i4), d4);
        }
        long g = g(d4);
        if (g != 0) {
            this.f3945a.put(Long.valueOf(g), bVar);
        }
        return d4;
    }

    public Typeface b(Context context, d0.l[] lVarArr, int i4) {
        InputStream inputStream;
        InputStream inputStream2 = null;
        if (lVarArr.length < 1) {
            return null;
        }
        try {
            inputStream = context.getContentResolver().openInputStream(f(i4, lVarArr).f2338a);
            try {
                Typeface c = c(context, inputStream);
                m.a(inputStream);
                return c;
            } catch (IOException unused) {
                m.a(inputStream);
                return null;
            } catch (Throwable th) {
                th = th;
                inputStream2 = inputStream;
                m.a(inputStream2);
                throw th;
            }
        } catch (IOException unused2) {
            inputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public Typeface c(Context context, InputStream inputStream) {
        File d4 = m.d(context);
        if (d4 == null) {
            return null;
        }
        try {
            if (m.c(d4, inputStream)) {
                return Typeface.createFromFile(d4.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            d4.delete();
        }
    }

    public Typeface d(Context context, Resources resources, int i4, String str, int i5) {
        File d4 = m.d(context);
        if (d4 == null) {
            return null;
        }
        try {
            if (m.b(d4, resources, i4)) {
                return Typeface.createFromFile(d4.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            d4.delete();
        }
    }

    public d0.l f(int i4, d0.l[] lVarArr) {
        return (d0.l) e(lVarArr, i4, new j());
    }
}
