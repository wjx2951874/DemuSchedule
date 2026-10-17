package t1;

import android.view.View;
import com.google.android.material.behavior.SwipeDismissBehavior;
import g0.s;
import h0.f;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b implements f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SwipeDismissBehavior f3588a;

    public b(SwipeDismissBehavior swipeDismissBehavior) {
        this.f3588a = swipeDismissBehavior;
    }

    @Override // h0.f
    public final boolean a(View view) {
        SwipeDismissBehavior swipeDismissBehavior = this.f3588a;
        boolean z3 = false;
        if (!swipeDismissBehavior.s(view)) {
            return false;
        }
        WeakHashMap<View, String> weakHashMap = s.f2530a;
        boolean z4 = view.getLayoutDirection() == 1;
        int i4 = swipeDismissBehavior.c;
        if ((i4 == 0 && z4) || (i4 == 1 && !z4)) {
            z3 = true;
        }
        int width = view.getWidth();
        if (z3) {
            width = -width;
        }
        s.j(view, width);
        view.setAlpha(0.0f);
        return true;
    }
}
