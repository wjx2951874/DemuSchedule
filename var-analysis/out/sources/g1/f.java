package g1;

import android.widget.TextView;
import com.azuma.syclass.ui.io.AiTimetableImportActivity;
import e1.a;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class f extends c3.c implements b3.b<List<? extends Integer>, u2.d> {
    public final /* synthetic */ c3.d<List<Integer>> c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f2563d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(TextView textView, c3.d dVar) {
        super(1);
        this.c = dVar;
        this.f2563d = textView;
    }

    @Override // b3.b
    public final u2.d c(List<? extends Integer> list) {
        List<? extends Integer> list2 = list;
        c3.b.e(list2, "newWeeks");
        ArrayList B = v2.h.B(list2);
        c3.d<List<Integer>> dVar = this.c;
        dVar.c = B;
        int i4 = AiTimetableImportActivity.f1664x;
        this.f2563d.setText(B.isEmpty() ? "" : a.C0037a.a((List) dVar.c));
        return u2.d.f3706a;
    }
}
