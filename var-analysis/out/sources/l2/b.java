package l2;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.util.Log;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f2932a;

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f2933b;
    public static final int[] c;

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f2934d;

    /* renamed from: e, reason: collision with root package name */
    public static final int[] f2935e;

    /* renamed from: f, reason: collision with root package name */
    public static final int[] f2936f;
    public static final int[] g;

    /* renamed from: h, reason: collision with root package name */
    public static final int[] f2937h;

    /* renamed from: i, reason: collision with root package name */
    public static final int[] f2938i;

    /* renamed from: j, reason: collision with root package name */
    public static final int[] f2939j;

    /* renamed from: k, reason: collision with root package name */
    public static final int[] f2940k;

    /* renamed from: l, reason: collision with root package name */
    public static final String f2941l;

    static {
        f2932a = Build.VERSION.SDK_INT >= 21;
        f2933b = new int[]{R.attr.state_pressed};
        c = new int[]{R.attr.state_hovered, R.attr.state_focused};
        f2934d = new int[]{R.attr.state_focused};
        f2935e = new int[]{R.attr.state_hovered};
        f2936f = new int[]{R.attr.state_selected, R.attr.state_pressed};
        g = new int[]{R.attr.state_selected, R.attr.state_hovered, R.attr.state_focused};
        f2937h = new int[]{R.attr.state_selected, R.attr.state_focused};
        f2938i = new int[]{R.attr.state_selected, R.attr.state_hovered};
        f2939j = new int[]{R.attr.state_selected};
        f2940k = new int[]{R.attr.state_enabled, R.attr.state_pressed};
        f2941l = b.class.getSimpleName();
    }

    public static int a(ColorStateList colorStateList, int[] iArr) {
        int colorForState = colorStateList != null ? colorStateList.getColorForState(iArr, colorStateList.getDefaultColor()) : 0;
        return f2932a ? z.a.c(colorForState, Math.min(Color.alpha(colorForState) * 2, 255)) : colorForState;
    }

    public static ColorStateList b(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return ColorStateList.valueOf(0);
        }
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 22 && i4 <= 27 && Color.alpha(colorStateList.getDefaultColor()) == 0 && Color.alpha(colorStateList.getColorForState(f2940k, 0)) != 0) {
            Log.w(f2941l, "Use a non-transparent color for the default color as it will be used to finish ripple animations.");
        }
        return colorStateList;
    }

    public static boolean c(int[] iArr) {
        boolean z3 = false;
        boolean z4 = false;
        for (int i4 : iArr) {
            if (i4 == 16842910) {
                z3 = true;
            } else if (i4 == 16842908 || i4 == 16842919 || i4 == 16843623) {
                z4 = true;
            }
        }
        return z3 && z4;
    }
}
