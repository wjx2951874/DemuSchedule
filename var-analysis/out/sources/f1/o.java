package f1;

import android.widget.TextView;
import com.azuma.syclass.ui.home.HomeFragment;
import e1.a;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class o extends c3.c implements b3.b<List<? extends Integer>, u2.d> {
    public final /* synthetic */ c3.d<List<Integer>> c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f2462d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(TextView textView, c3.d dVar) {
        super(1);
        this.c = dVar;
        this.f2462d = textView;
    }

    @Override // b3.b
    public final u2.d c(List<? extends Integer> list) {
        List<? extends Integer> list2 = list;
        c3.b.e(list2, "newWeeks");
        ArrayList B = v2.h.B(list2);
        c3.d<List<Integer>> dVar = this.c;
        dVar.c = B;
        int i4 = HomeFragment.Z;
        this.f2462d.setText(B.isEmpty() ? "" : a.C0037a.a((List) dVar.c));
        return u2.d.f3706a;
    }
}
