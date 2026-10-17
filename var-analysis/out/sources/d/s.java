package d;

import android.util.Log;
import android.util.LongSparseArray;
import java.lang.reflect.Field;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public static Field f2272a;

    /* renamed from: b, reason: collision with root package name */
    public static boolean f2273b;
    public static Class<?> c;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f2274d;

    /* renamed from: e, reason: collision with root package name */
    public static Field f2275e;

    /* renamed from: f, reason: collision with root package name */
    public static boolean f2276f;
    public static Field g;

    /* renamed from: h, reason: collision with root package name */
    public static boolean f2277h;

    public static void a(Object obj) {
        LongSparseArray longSparseArray;
        if (!f2274d) {
            try {
                c = Class.forName("android.content.res.ThemedResourceCache");
            } catch (ClassNotFoundException e4) {
                Log.e("ResourcesFlusher", "Could not find ThemedResourceCache class", e4);
            }
            f2274d = true;
        }
        Class<?> cls = c;
        if (cls == null) {
            return;
        }
        if (!f2276f) {
            try {
                Field declaredField = cls.getDeclaredField("mUnthemedEntries");
                f2275e = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e5) {
                Log.e("ResourcesFlusher", "Could not retrieve ThemedResourceCache#mUnthemedEntries field", e5);
            }
            f2276f = true;
        }
        Field field = f2275e;
        if (field == null) {
            return;
        }
        try {
            longSparseArray = (LongSparseArray) field.get(obj);
        } catch (IllegalAccessException e6) {
            Log.e("ResourcesFlusher", "Could not retrieve value from ThemedResourceCache#mUnthemedEntries", e6);
            longSparseArray = null;
        }
        if (longSparseArray != null) {
            longSparseArray.clear();
        }
    }
}
