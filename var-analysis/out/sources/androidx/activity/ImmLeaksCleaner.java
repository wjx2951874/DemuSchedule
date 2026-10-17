package androidx.activity;

import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.d;
import androidx.lifecycle.f;
import androidx.lifecycle.h;
import java.lang.reflect.Field;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
final class ImmLeaksCleaner implements f {

    /* renamed from: b, reason: collision with root package name */
    public static int f52b;
    public static Field c;

    /* renamed from: d, reason: collision with root package name */
    public static Field f53d;

    /* renamed from: e, reason: collision with root package name */
    public static Field f54e;

    /* renamed from: a, reason: collision with root package name */
    public final Activity f55a;

    public ImmLeaksCleaner(Activity activity) {
        this.f55a = activity;
    }

    @Override // androidx.lifecycle.f
    public final void c(h hVar, d.b bVar) {
        if (bVar != d.b.ON_DESTROY) {
            return;
        }
        if (f52b == 0) {
            try {
                f52b = 2;
                Field declaredField = InputMethodManager.class.getDeclaredField("mServedView");
                f53d = declaredField;
                declaredField.setAccessible(true);
                Field declaredField2 = InputMethodManager.class.getDeclaredField("mNextServedView");
                f54e = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = InputMethodManager.class.getDeclaredField("mH");
                c = declaredField3;
                declaredField3.setAccessible(true);
                f52b = 1;
            } catch (NoSuchFieldException unused) {
            }
        }
        if (f52b == 1) {
            InputMethodManager inputMethodManager = (InputMethodManager) this.f55a.getSystemService("input_method");
            try {
                Object obj = c.get(inputMethodManager);
                if (obj == null) {
                    return;
                }
                synchronized (obj) {
                    try {
                        try {
                            View view = (View) f53d.get(inputMethodManager);
                            if (view == null) {
                                return;
                            }
                            if (view.isAttachedToWindow()) {
                                return;
                            }
                            try {
                                f54e.set(inputMethodManager, null);
                                inputMethodManager.isActive();
                            } catch (IllegalAccessException unused2) {
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    } catch (ClassCastException unused3) {
                    } catch (IllegalAccessException unused4) {
                    }
                }
            } catch (IllegalAccessException unused5) {
            }
        }
    }
}
