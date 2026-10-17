package f1;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.view.View;
import android.widget.TextView;
import com.azuma.syclass.ui.home.HomeFragment;
import com.azuma.syclass.ui.io.AiTimetableImportActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final /* synthetic */ class h implements View.OnClickListener {
    public final /* synthetic */ int c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2452d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2453e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f2454f;

    public /* synthetic */ h(Object obj, Object obj2, Object obj3, int i4) {
        this.c = i4;
        this.f2452d = obj;
        this.f2453e = obj2;
        this.f2454f = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i4 = this.c;
        int i5 = 0;
        int i6 = 1;
        Object obj = this.f2454f;
        Object obj2 = this.f2453e;
        Object obj3 = this.f2452d;
        switch (i4) {
            case 0:
                HomeFragment homeFragment = (HomeFragment) obj2;
                int i7 = HomeFragment.Z;
                c3.b.e(homeFragment, "this$0");
                ((AlertDialog) obj3).dismiss();
                homeFragment.X((e1.a) obj, true);
                return;
            case 1:
                HomeFragment homeFragment2 = (HomeFragment) obj2;
                e1.a aVar = (e1.a) obj;
                int i8 = HomeFragment.Z;
                c3.b.e(homeFragment2, "this$0");
                ((AlertDialog) obj3).dismiss();
                new AlertDialog.Builder(homeFragment2.O()).setTitle("确认删除").setMessage("确定要删除课程「" + aVar.b() + "」吗？").setPositiveButton("删除", new i(i5, homeFragment2, aVar)).setNegativeButton("取消", new DialogInterface.OnClickListener() { // from class: f1.j
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i9) {
                        int i10 = HomeFragment.Z;
                        dialogInterface.dismiss();
                    }
                }).show();
                return;
            default:
                AiTimetableImportActivity aiTimetableImportActivity = (AiTimetableImportActivity) obj3;
                c3.d dVar = (c3.d) obj2;
                int i9 = AiTimetableImportActivity.f1664x;
                c3.b.e(aiTimetableImportActivity, "this$0");
                c3.b.e(dVar, "$selectedWeeks");
                List list = (List) dVar.c;
                g1.f fVar = new g1.f((TextView) obj, dVar);
                f3.c cVar = new f3.c(1, 20);
                ArrayList arrayList = new ArrayList(h3.g.r(cVar, 10));
                Iterator<Integer> it = cVar.iterator();
                while (((f3.b) it).f2471e) {
                    arrayList.add("第" + ((v2.m) it).nextInt() + (char) 21608);
                }
                Object[] array = arrayList.toArray(new String[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                }
                String[] strArr = (String[]) array;
                boolean[] zArr = new boolean[20];
                while (i5 < 20) {
                    int i10 = i5 + 1;
                    zArr[i5] = list.contains(Integer.valueOf(i10));
                    i5 = i10;
                }
                new AlertDialog.Builder(aiTimetableImportActivity).setTitle("选择周数").setMultiChoiceItems(strArr, zArr, new k(zArr, i6)).setPositiveButton("确定", new l(fVar, zArr, i6)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).setNeutralButton("清除", new m(fVar, i6)).show();
                return;
        }
    }
}
