package f1;

import android.content.DialogInterface;
import com.azuma.syclass.ui.home.HomeFragment;
import com.azuma.syclass.ui.io.AiTimetableImportActivity;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final /* synthetic */ class k implements DialogInterface.OnMultiChoiceClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2457a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean[] f2458b;

    public /* synthetic */ k(boolean[] zArr, int i4) {
        this.f2457a = i4;
        this.f2458b = zArr;
    }

    @Override // android.content.DialogInterface.OnMultiChoiceClickListener
    public final void onClick(DialogInterface dialogInterface, int i4, boolean z3) {
        int i5 = this.f2457a;
        boolean[] zArr = this.f2458b;
        switch (i5) {
            case 0:
                int i6 = HomeFragment.Z;
                c3.b.e(zArr, "$checkedItems");
                zArr[i4] = z3;
                break;
            default:
                int i7 = AiTimetableImportActivity.f1664x;
                c3.b.e(zArr, "$checkedItems");
                zArr[i4] = z3;
                break;
        }
    }
}
