package j0;

import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static Method f2804a;

    /* renamed from: b, reason: collision with root package name */
    public static boolean f2805b;
    public static Field c;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f2806d;

    public static void a(PopupWindow popupWindow, boolean z3) {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 23) {
            popupWindow.setOverlapAnchor(z3);
            return;
        }
        if (i4 >= 21) {
            if (!f2806d) {
                try {
                    Field declaredField = PopupWindow.class.getDeclaredField("mOverlapAnchor");
                    c = declaredField;
                    declaredField.setAccessible(true);
                } catch (NoSuchFieldException e4) {
                    Log.i("PopupWindowCompatApi21", "Could not fetch mOverlapAnchor field from PopupWindow", e4);
                }
                f2806d = true;
            }
            Field field = c;
            if (field != null) {
                try {
                    field.set(popupWindow, Boolean.valueOf(z3));
                } catch (IllegalAccessException e5) {
                    Log.i("PopupWindowCompatApi21", "Could not set overlap anchor field in PopupWindow", e5);
                }
            }
        }
    }

    public static void b(PopupWindow popupWindow, int i4) {
        if (Build.VERSION.SDK_INT >= 23) {
            popupWindow.setWindowLayoutType(i4);
            return;
        }
        if (!f2805b) {
            try {
                Method declaredMethod = PopupWindow.class.getDeclaredMethod("setWindowLayoutType", Integer.TYPE);
                f2804a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (Exception unused) {
            }
            f2805b = true;
        }
        Method method = f2804a;
        if (method != null) {
            try {
                method.invoke(popupWindow, Integer.valueOf(i4));
            } catch (Exception unused2) {
            }
        }
    }
}
