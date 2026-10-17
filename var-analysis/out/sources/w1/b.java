package w1;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import g0.c0;
import i2.o;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b implements o.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BottomSheetBehavior f3865a;

    public b(BottomSheetBehavior bottomSheetBehavior) {
        this.f3865a = bottomSheetBehavior;
    }

    @Override // i2.o.b
    public final c0 a(View view, c0 c0Var, o.c cVar) {
        int i4 = c0Var.f2487a.g().f3926d;
        BottomSheetBehavior bottomSheetBehavior = this.f3865a;
        bottomSheetBehavior.f1786j = i4;
        bottomSheetBehavior.K();
        return c0Var;
    }
}
