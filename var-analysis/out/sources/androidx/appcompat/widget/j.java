package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import androidx.appcompat.widget.q0;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class j {

    /* renamed from: b, reason: collision with root package name */
    public static final PorterDuff.Mode f517b = PorterDuff.Mode.SRC_IN;
    public static j c;

    /* renamed from: a, reason: collision with root package name */
    public q0 f518a;

    public class a implements q0.f {

        /* renamed from: a, reason: collision with root package name */
        public final int[] f519a = {2131165267, 2131165265, 2131165191};

        /* renamed from: b, reason: collision with root package name */
        public final int[] f520b = {2131165215, 2131165250, 2131165222, 2131165217, 2131165218, 2131165221, 2131165220};
        public final int[] c = {2131165264, 2131165266, 2131165208, 2131165260, 2131165261, 2131165262, 2131165263};

        /* renamed from: d, reason: collision with root package name */
        public final int[] f521d = {2131165240, 2131165206, 2131165239};

        /* renamed from: e, reason: collision with root package name */
        public final int[] f522e = {2131165258, 2131165268};

        /* renamed from: f, reason: collision with root package name */
        public final int[] f523f = {2131165194, 2131165200, 2131165195, 2131165201};

        public static boolean a(int[] iArr, int i4) {
            for (int i5 : iArr) {
                if (i5 == i4) {
                    return true;
                }
            }
            return false;
        }

        public static ColorStateList b(Context context, int i4) {
            int c = v0.c(context, 2130903227);
            return new ColorStateList(new int[][]{v0.f619b, v0.f620d, v0.c, v0.f622f}, new int[]{v0.b(context, 2130903225), z.a.a(c, i4), z.a.a(c, i4), i4});
        }

        public static void d(Drawable drawable, int i4, PorterDuff.Mode mode) {
            if (i0.a(drawable)) {
                drawable = drawable.mutate();
            }
            if (mode == null) {
                mode = j.f517b;
            }
            drawable.setColorFilter(j.c(i4, mode));
        }

        public final ColorStateList c(Context context, int i4) {
            if (i4 == 2131165211) {
                return e.a.b(context, 2131034133);
            }
            if (i4 == 2131165257) {
                return e.a.b(context, 2131034136);
            }
            if (i4 != 2131165256) {
                if (i4 == 2131165199) {
                    return b(context, v0.c(context, 2130903225));
                }
                if (i4 == 2131165193) {
                    return b(context, 0);
                }
                if (i4 == 2131165198) {
                    return b(context, v0.c(context, 2130903223));
                }
                if (i4 == 2131165252 || i4 == 2131165253) {
                    return e.a.b(context, 2131034135);
                }
                if (a(this.f520b, i4)) {
                    return v0.d(context, 2130903228);
                }
                if (a(this.f522e, i4)) {
                    return e.a.b(context, 2131034132);
                }
                if (a(this.f523f, i4)) {
                    return e.a.b(context, 2131034131);
                }
                if (i4 == 2131165249) {
                    return e.a.b(context, 2131034134);
                }
                return null;
            }
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            ColorStateList d4 = v0.d(context, 2130903243);
            if (d4 == null || !d4.isStateful()) {
                iArr[0] = v0.f619b;
                iArr2[0] = v0.b(context, 2130903243);
                iArr[1] = v0.f621e;
                iArr2[1] = v0.c(context, 2130903226);
                iArr[2] = v0.f622f;
                iArr2[2] = v0.c(context, 2130903243);
            } else {
                int[] iArr3 = v0.f619b;
                iArr[0] = iArr3;
                iArr2[0] = d4.getColorForState(iArr3, 0);
                iArr[1] = v0.f621e;
                iArr2[1] = v0.c(context, 2130903226);
                iArr[2] = v0.f622f;
                iArr2[2] = d4.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }
    }

    public static synchronized j a() {
        j jVar;
        synchronized (j.class) {
            if (c == null) {
                d();
            }
            jVar = c;
        }
        return jVar;
    }

    public static synchronized PorterDuffColorFilter c(int i4, PorterDuff.Mode mode) {
        PorterDuffColorFilter h4;
        synchronized (j.class) {
            h4 = q0.h(i4, mode);
        }
        return h4;
    }

    public static synchronized void d() {
        synchronized (j.class) {
            if (c == null) {
                j jVar = new j();
                c = jVar;
                jVar.f518a = q0.d();
                c.f518a.l(new a());
            }
        }
    }

    public static void e(Drawable drawable, y0 y0Var, int[] iArr) {
        PorterDuff.Mode mode = q0.f580h;
        if (i0.a(drawable) && drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        boolean z3 = y0Var.f641d;
        if (z3 || y0Var.c) {
            PorterDuffColorFilter porterDuffColorFilter = null;
            ColorStateList colorStateList = z3 ? y0Var.f639a : null;
            PorterDuff.Mode mode2 = y0Var.c ? y0Var.f640b : q0.f580h;
            if (colorStateList != null && mode2 != null) {
                porterDuffColorFilter = q0.h(colorStateList.getColorForState(iArr, 0), mode2);
            }
            drawable.setColorFilter(porterDuffColorFilter);
        } else {
            drawable.clearColorFilter();
        }
        if (Build.VERSION.SDK_INT <= 23) {
            drawable.invalidateSelf();
        }
    }

    public final synchronized Drawable b(Context context, int i4) {
        return this.f518a.f(context, i4);
    }
}
