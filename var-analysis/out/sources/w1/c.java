package w1;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import h0.f;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class c implements f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3866a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BottomSheetBehavior f3867b;

    public c(BottomSheetBehavior bottomSheetBehavior, int i4) {
        this.f3867b = bottomSheetBehavior;
        this.f3866a = i4;
    }

    @Override // h0.f
    public final boolean a(View view) {
        this.f3867b.B(this.f3866a);
        return true;
    }
}
