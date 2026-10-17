package v1;

import android.view.View;
import g0.c0;
import g0.s;
import i2.o;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class g implements o.b {
    @Override // i2.o.b
    public final c0 a(View view, c0 c0Var, o.c cVar) {
        cVar.f2743d = c0Var.a() + cVar.f2743d;
        WeakHashMap<View, String> weakHashMap = s.f2530a;
        boolean z3 = view.getLayoutDirection() == 1;
        int b4 = c0Var.b();
        int c = c0Var.c();
        int i4 = cVar.f2741a + (z3 ? c : b4);
        cVar.f2741a = i4;
        int i5 = cVar.c;
        if (!z3) {
            b4 = c;
        }
        int i6 = i5 + b4;
        cVar.c = i6;
        view.setPaddingRelative(i4, cVar.f2742b, i6, cVar.f2743d);
        return c0Var;
    }
}
