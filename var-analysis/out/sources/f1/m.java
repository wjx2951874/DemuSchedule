package f1;

import android.content.DialogInterface;
import com.azuma.syclass.ui.home.HomeFragment;
import com.azuma.syclass.ui.io.AiTimetableImportActivity;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final /* synthetic */ class m implements DialogInterface.OnClickListener {
    public final /* synthetic */ int c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b3.b f2461d;

    public /* synthetic */ m(b3.b bVar, int i4) {
        this.c = i4;
        this.f2461d = bVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i4) {
        v2.j jVar = v2.j.c;
        int i5 = this.c;
        b3.b bVar = this.f2461d;
        switch (i5) {
            case 0:
                int i6 = HomeFragment.Z;
                c3.b.e(bVar, "$onConfirm");
                bVar.c(jVar);
                break;
            default:
                int i7 = AiTimetableImportActivity.f1664x;
                c3.b.e(bVar, "$onConfirm");
                bVar.c(jVar);
                break;
        }
    }
}
