package d;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import g0.c0;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class k implements g0.m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f2257a;

    public k(j jVar) {
        this.f2257a = jVar;
    }

    @Override // g0.m
    public final c0 a(View view, c0 c0Var) {
        WindowInsets f4;
        WindowInsets onApplyWindowInsets;
        boolean equals;
        int d4 = c0Var.d();
        int P = this.f2257a.P(c0Var, null);
        if (d4 != P) {
            int b4 = c0Var.b();
            int c = c0Var.c();
            int a4 = c0Var.a();
            int i4 = Build.VERSION.SDK_INT;
            c0.e dVar = i4 >= 30 ? new c0.d(c0Var) : i4 >= 29 ? new c0.c(c0Var) : i4 >= 20 ? new c0.b(c0Var) : new c0.e(c0Var);
            dVar.d(z.b.a(b4, P, c, a4));
            c0Var = dVar.b();
        }
        WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
        if (Build.VERSION.SDK_INT < 21 || (f4 = c0Var.f()) == null) {
            return c0Var;
        }
        onApplyWindowInsets = view.onApplyWindowInsets(f4);
        equals = onApplyWindowInsets.equals(f4);
        return !equals ? c0.g(view, onApplyWindowInsets) : c0Var;
    }
}
