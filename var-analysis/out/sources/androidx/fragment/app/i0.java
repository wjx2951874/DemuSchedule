package androidx.fragment.app;

import android.os.Build;
import android.view.View;
import java.util.ArrayList;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class i0 {

    /* renamed from: a, reason: collision with root package name */
    public static final k0 f928a;

    /* renamed from: b, reason: collision with root package name */
    public static final n0 f929b;

    static {
        n0 n0Var = null;
        f928a = Build.VERSION.SDK_INT >= 21 ? new k0() : null;
        try {
            n0Var = (n0) u0.f.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
        }
        f929b = n0Var;
    }

    public static void a(n nVar, n nVar2, boolean z3) {
        if (z3) {
            nVar2.getClass();
        } else {
            nVar.getClass();
        }
    }

    public static void b(ArrayList<View> arrayList, int i4) {
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            arrayList.get(size).setVisibility(i4);
        }
    }
}
