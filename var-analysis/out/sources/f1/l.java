package f1;

import android.content.DialogInterface;
import com.azuma.syclass.ui.home.HomeFragment;
import com.azuma.syclass.ui.io.AiTimetableImportActivity;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final /* synthetic */ class l implements DialogInterface.OnClickListener {
    public final /* synthetic */ int c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b3.b f2459d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean[] f2460e;

    public /* synthetic */ l(b3.b bVar, boolean[] zArr, int i4) {
        this.c = i4;
        this.f2459d = bVar;
        this.f2460e = zArr;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i4) {
        int i5 = this.c;
        boolean[] zArr = this.f2460e;
        b3.b bVar = this.f2459d;
        switch (i5) {
            case 0:
                int i6 = HomeFragment.Z;
                c3.b.e(bVar, "$onConfirm");
                c3.b.e(zArr, "$checkedItems");
                f3.c cVar = new f3.c(1, 20);
                ArrayList arrayList = new ArrayList();
                Iterator<Integer> it = cVar.iterator();
                while (((f3.b) it).f2471e) {
                    Object next = ((v2.m) it).next();
                    if (zArr[((Number) next).intValue() - 1]) {
                        arrayList.add(next);
                    }
                }
                bVar.c(arrayList);
                break;
            default:
                int i7 = AiTimetableImportActivity.f1664x;
                c3.b.e(bVar, "$onConfirm");
                c3.b.e(zArr, "$checkedItems");
                f3.c cVar2 = new f3.c(1, 20);
                ArrayList arrayList2 = new ArrayList();
                Iterator<Integer> it2 = cVar2.iterator();
                while (((f3.b) it2).f2471e) {
                    Object next2 = ((v2.m) it2).next();
                    if (zArr[((Number) next2).intValue() - 1]) {
                        arrayList2.add(next2);
                    }
                }
                bVar.c(arrayList2);
                break;
        }
    }
}
