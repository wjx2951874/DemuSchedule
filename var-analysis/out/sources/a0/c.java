package a0;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.util.Log;
import java.lang.reflect.Method;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static Method f2a;

    /* renamed from: b, reason: collision with root package name */
    public static boolean f3b;
    public static Method c;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f4d;

    public static boolean a(Drawable drawable) {
        boolean canApplyTheme;
        if (Build.VERSION.SDK_INT < 21) {
            return false;
        }
        canApplyTheme = drawable.canApplyTheme();
        return canApplyTheme;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void b(Drawable drawable) {
        DrawableContainer.DrawableContainerState drawableContainerState;
        Drawable a4;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 23 || i4 < 21) {
            drawable.clearColorFilter();
            return;
        }
        drawable.clearColorFilter();
        if (drawable instanceof InsetDrawable) {
            a4 = ((InsetDrawable) drawable).getDrawable();
        } else {
            if (!(drawable instanceof f)) {
                if (!(drawable instanceof DrawableContainer) || (drawableContainerState = (DrawableContainer.DrawableContainerState) ((DrawableContainer) drawable).getConstantState()) == null) {
                    return;
                }
                int childCount = drawableContainerState.getChildCount();
                for (int i5 = 0; i5 < childCount; i5++) {
                    Drawable child = drawableContainerState.getChild(i5);
                    if (child != null) {
                        b(child);
                    }
                }
                return;
            }
            a4 = ((f) drawable).a();
        }
        b(a4);
    }

    public static int c(Drawable drawable) {
        int layoutDirection;
        if (Build.VERSION.SDK_INT >= 23) {
            layoutDirection = drawable.getLayoutDirection();
            return layoutDirection;
        }
        if (!f4d) {
            try {
                Method declaredMethod = Drawable.class.getDeclaredMethod("getLayoutDirection", new Class[0]);
                c = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException e4) {
                Log.i("DrawableCompat", "Failed to retrieve getLayoutDirection() method", e4);
            }
            f4d = true;
        }
        Method method = c;
        if (method != null) {
            try {
                return ((Integer) method.invoke(drawable, new Object[0])).intValue();
            } catch (Exception e5) {
                Log.i("DrawableCompat", "Failed to invoke getLayoutDirection() via reflection", e5);
                c = null;
            }
        }
        return 0;
    }

    public static void d(Drawable drawable, float f4, float f5) {
        if (Build.VERSION.SDK_INT >= 21) {
            drawable.setHotspot(f4, f5);
        }
    }

    public static void e(Drawable drawable, int i4, int i5, int i6, int i7) {
        if (Build.VERSION.SDK_INT >= 21) {
            drawable.setHotspotBounds(i4, i5, i6, i7);
        }
    }

    public static boolean f(Drawable drawable, int i4) {
        boolean layoutDirection;
        if (Build.VERSION.SDK_INT >= 23) {
            layoutDirection = drawable.setLayoutDirection(i4);
            return layoutDirection;
        }
        if (!f3b) {
            try {
                Method declaredMethod = Drawable.class.getDeclaredMethod("setLayoutDirection", Integer.TYPE);
                f2a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException e4) {
                Log.i("DrawableCompat", "Failed to retrieve setLayoutDirection(int) method", e4);
            }
            f3b = true;
        }
        Method method = f2a;
        if (method != null) {
            try {
                method.invoke(drawable, Integer.valueOf(i4));
                return true;
            } catch (Exception e5) {
                Log.i("DrawableCompat", "Failed to invoke setLayoutDirection(int) via reflection", e5);
                f2a = null;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void g(Drawable drawable, int i4) {
        if (Build.VERSION.SDK_INT >= 21) {
            drawable.setTint(i4);
        } else if (drawable instanceof e) {
            ((e) drawable).setTint(i4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void h(Drawable drawable, ColorStateList colorStateList) {
        if (Build.VERSION.SDK_INT >= 21) {
            drawable.setTintList(colorStateList);
        } else if (drawable instanceof e) {
            ((e) drawable).setTintList(colorStateList);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void i(Drawable drawable, PorterDuff.Mode mode) {
        if (Build.VERSION.SDK_INT >= 21) {
            drawable.setTintMode(mode);
        } else if (drawable instanceof e) {
            ((e) drawable).setTintMode(mode);
        }
    }

    public static Drawable j(Drawable drawable) {
        int i4 = Build.VERSION.SDK_INT;
        return i4 >= 23 ? drawable : i4 >= 21 ? !(drawable instanceof e) ? new h(drawable) : drawable : !(drawable instanceof e) ? new g(drawable) : drawable;
    }
}
