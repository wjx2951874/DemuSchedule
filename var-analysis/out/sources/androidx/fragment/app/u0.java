package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final /* synthetic */ class u0 {
    public static final void a(int i4, View view) {
        int i5;
        if (i4 == 0) {
            throw null;
        }
        int i6 = i4 - 1;
        if (i6 == 0) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup != null) {
                if (z.J(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
                }
                viewGroup.removeView(view);
                return;
            }
            return;
        }
        if (i6 == 1) {
            if (z.J(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
            }
            i5 = 0;
        } else if (i6 == 2) {
            if (z.J(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
            }
            i5 = 8;
        } else {
            if (i6 != 3) {
                return;
            }
            if (z.J(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
            }
            i5 = 4;
        }
        view.setVisibility(i5);
    }

    public static int b(int i4) {
        if (i4 == 0) {
            return 2;
        }
        if (i4 == 4) {
            return 4;
        }
        if (i4 == 8) {
            return 3;
        }
        throw new IllegalArgumentException("Unknown visibility " + i4);
    }

    public static int c(View view) {
        if (view.getAlpha() == 0.0f && view.getVisibility() == 0) {
            return 4;
        }
        return b(view.getVisibility());
    }

    public static /* synthetic */ int d(int i4) {
        if (i4 == 1) {
            return 2;
        }
        if (i4 == 2) {
            return 8;
        }
        if (i4 == 3) {
            return 16;
        }
        if (i4 == 4) {
            return 1;
        }
        if (i4 == 5) {
            return 4;
        }
        if (i4 == 6) {
            return 32;
        }
        if (i4 == 7) {
            return 128;
        }
        throw null;
    }

    public static String e(Exception exc, StringBuilder sb) {
        sb.append(exc.getMessage());
        return sb.toString();
    }

    public static String f(String str, String str2) {
        return str + str2;
    }

    public static String g(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static /* bridge */ /* synthetic */ void h(int i4, int i5, Class cls) {
        throw null;
    }

    public static /* synthetic */ void i(int i4, String str) {
        if (i4 != 0) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(c3.b.f(str));
        c3.b.g(c3.b.class.getName(), nullPointerException);
        throw nullPointerException;
    }

    public static /* bridge */ /* synthetic */ void j(Object obj) {
        throw null;
    }

    public static /* bridge */ /* synthetic */ void k(Object obj, int i4, int i5, int i6) {
        throw null;
    }

    public static /* synthetic */ String l(int i4) {
        return i4 == 1 ? "NONE" : i4 == 2 ? "ADDING" : i4 == 3 ? "REMOVING" : "null";
    }

    public static /* synthetic */ String m(int i4) {
        return i4 == 1 ? "REMOVED" : i4 == 2 ? "VISIBLE" : i4 == 3 ? "GONE" : i4 == 4 ? "INVISIBLE" : "null";
    }

    public static /* synthetic */ String n(int i4) {
        return i4 == 1 ? "UNKNOWN" : i4 == 2 ? "HORIZONTAL_DIMENSION" : i4 == 3 ? "VERTICAL_DIMENSION" : i4 == 4 ? "LEFT" : i4 == 5 ? "RIGHT" : i4 == 6 ? "TOP" : i4 == 7 ? "BOTTOM" : i4 == 8 ? "BASELINE" : "null";
    }
}
