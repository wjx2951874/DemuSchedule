package f1;

import android.R;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import com.azuma.syclass.ui.home.HomeFragment;
import com.azuma.syclass.ui.io.AiTimetableImportActivity;
import e1.a;
import i3.j;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final /* synthetic */ class e implements View.OnClickListener {
    public final /* synthetic */ int c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2437d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2438e;

    public /* synthetic */ e(int i4, int i5, Object obj) {
        this.c = i5;
        this.f2438e = obj;
        this.f2437d = i4;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        String obj;
        int i4 = this.c;
        Object obj2 = this.f2438e;
        switch (i4) {
            case 0:
                HomeFragment homeFragment = (HomeFragment) obj2;
                int i5 = HomeFragment.Z;
                c3.b.e(homeFragment, "this$0");
                homeFragment.X = this.f2437d + 1;
                homeFragment.b0();
                homeFragment.V();
                break;
            default:
                final AiTimetableImportActivity aiTimetableImportActivity = (AiTimetableImportActivity) obj2;
                final int i6 = this.f2437d;
                int i7 = AiTimetableImportActivity.f1664x;
                c3.b.e(aiTimetableImportActivity, "this$0");
                e1.a aVar = (e1.a) aiTimetableImportActivity.t.get(i6);
                View inflate = LayoutInflater.from(aiTimetableImportActivity).inflate(2131427380, (ViewGroup) null);
                final EditText editText = (EditText) inflate.findViewById(2131230917);
                final EditText editText2 = (EditText) inflate.findViewById(2131230918);
                final EditText editText3 = (EditText) inflate.findViewById(2131230916);
                final EditText editText4 = (EditText) inflate.findViewById(2131230922);
                final EditText editText5 = (EditText) inflate.findViewById(2131230920);
                final Spinner spinner = (Spinner) inflate.findViewById(2131231146);
                final Spinner spinner2 = (Spinner) inflate.findViewById(2131231148);
                TextView textView = (TextView) inflate.findViewById(2131231255);
                spinner.setAdapter((SpinnerAdapter) new ArrayAdapter(aiTimetableImportActivity, R.layout.simple_spinner_dropdown_item, v2.e.i("周一", "周二", "周三", "周四", "周五", "周六", "周日")));
                spinner2.setAdapter((SpinnerAdapter) new ArrayAdapter(aiTimetableImportActivity, R.layout.simple_spinner_dropdown_item, v2.e.i("全周", "A周", "B周")));
                editText.setText(aVar.f2376b);
                editText2.setText(aVar.f2378e);
                editText3.setText(aVar.g);
                editText4.setText(aVar.c);
                editText5.setText(aVar.f2377d);
                spinner.setSelection(v2.e.c(aVar.f2375a - 1, 0, 6));
                String str2 = aVar.f2379f;
                if (str2 == null || (obj = i3.j.Q(str2).toString()) == null) {
                    str = null;
                } else {
                    str = obj.toLowerCase(Locale.ROOT);
                    c3.b.d(str, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                }
                String str3 = c3.b.a(str, "a") ? "a" : c3.b.a(str, "b") ? "b" : "all";
                int i8 = 2;
                spinner2.setSelection(c3.b.a(str3, "a") ? 1 : c3.b.a(str3, "b") ? 2 : 0);
                final c3.d dVar = new c3.d();
                ArrayList B = v2.h.B(aVar.f2380h);
                dVar.c = B;
                textView.setText(B.isEmpty() ? "" : a.C0037a.a((List) dVar.c));
                textView.setOnClickListener(new h(aiTimetableImportActivity, dVar, textView, i8));
                new AlertDialog.Builder(aiTimetableImportActivity).setTitle("检查课程").setView(inflate).setNegativeButton("删除", new DialogInterface.OnClickListener() { // from class: g1.d
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i9) {
                        int i10 = AiTimetableImportActivity.f1664x;
                        AiTimetableImportActivity aiTimetableImportActivity2 = AiTimetableImportActivity.this;
                        c3.b.e(aiTimetableImportActivity2, "this$0");
                        aiTimetableImportActivity2.t.remove(i6);
                        aiTimetableImportActivity2.w();
                    }
                }).setNeutralButton("取消", (DialogInterface.OnClickListener) null).setPositiveButton("保存", new DialogInterface.OnClickListener() { // from class: g1.e
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i9) {
                        int i10 = AiTimetableImportActivity.f1664x;
                        AiTimetableImportActivity aiTimetableImportActivity2 = aiTimetableImportActivity;
                        c3.b.e(aiTimetableImportActivity2, "this$0");
                        c3.d dVar2 = dVar;
                        c3.b.e(dVar2, "$selectedWeeks");
                        int selectedItemPosition = spinner.getSelectedItemPosition() + 1;
                        String obj3 = j.Q(editText.getText().toString()).toString();
                        String u3 = AiTimetableImportActivity.u(editText4.getText().toString());
                        String u4 = AiTimetableImportActivity.u(editText5.getText().toString());
                        String obj4 = j.Q(editText2.getText().toString()).toString();
                        int selectedItemPosition2 = spinner2.getSelectedItemPosition();
                        e1.a aVar2 = new e1.a(selectedItemPosition, obj3, u3, u4, obj4, selectedItemPosition2 != 1 ? selectedItemPosition2 != 2 ? "all" : "b" : "a", j.Q(editText3.getText().toString()).toString(), v2.h.w((Iterable) dVar2.c));
                        if (!AiTimetableImportActivity.s(aVar2)) {
                            aiTimetableImportActivity2.z("课程名称和 HH:mm 时间不能为空");
                        } else {
                            aiTimetableImportActivity2.t.set(i6, aVar2);
                            aiTimetableImportActivity2.w();
                        }
                    }
                }).show();
                break;
        }
    }
}
