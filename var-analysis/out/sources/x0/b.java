package x0;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Handler;
import android.widget.Toast;
import c1.h;
import com.azuma.syclass.MainActivity;
import com.azuma.syclass.ui.io.AiTimetableImportActivity;
import com.azuma.syclass.ui.settings.SettingsFragment;
import com.xiaomi.xms.wearable.node.DataSubscribeResult;
import f1.i;
import java.util.ArrayList;
import l1.g;
import m1.e;
import u2.c;
import y0.b;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f3871d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f3872e;

    public /* synthetic */ b(int i4, Object obj, Object obj2) {
        this.c = i4;
        this.f3871d = obj;
        this.f3872e = obj2;
    }

    public /* synthetic */ b(e.b bVar, SettingsFragment settingsFragment) {
        this.c = 4;
        this.f3872e = bVar;
        this.f3871d = settingsFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.c;
        Object obj = this.f3872e;
        Object obj2 = this.f3871d;
        switch (i4) {
            case 0:
                MainActivity mainActivity = (MainActivity) obj2;
                e.b bVar = (e.b) obj;
                c3.b.e(mainActivity, "this$0");
                c3.b.e(bVar, "$result");
                new AlertDialog.Builder(mainActivity).setTitle("版本更新").setMessage(bVar.f3001e).setPositiveButton("知道了", (DialogInterface.OnClickListener) null).show();
                return;
            case 1:
                AiTimetableImportActivity aiTimetableImportActivity = (AiTimetableImportActivity) obj2;
                int i5 = AiTimetableImportActivity.f1664x;
                c3.b.e(aiTimetableImportActivity, "this$0");
                aiTimetableImportActivity.y(false);
                if (!(obj instanceof c.a)) {
                    b.a aVar = (b.a) obj;
                    ArrayList arrayList = aiTimetableImportActivity.t;
                    arrayList.clear();
                    arrayList.addAll(aVar.f3913a);
                    if (arrayList.isEmpty()) {
                        c1.a aVar2 = aiTimetableImportActivity.f1665q;
                        if (aVar2 == null) {
                            c3.b.h("binding");
                            throw null;
                        }
                        aVar2.f1585j.setVisibility(8);
                        c1.a aVar3 = aiTimetableImportActivity.f1665q;
                        if (aVar3 == null) {
                            c3.b.h("binding");
                            throw null;
                        }
                        aVar3.f1589n.setText("状态：识别完成，但未解析到有效课程");
                        String str = aVar.f3914b;
                        if (str == null) {
                            str = "未解析到有效课程";
                        }
                        aiTimetableImportActivity.z(str);
                    } else {
                        c1.a aVar4 = aiTimetableImportActivity.f1665q;
                        if (aVar4 == null) {
                            c3.b.h("binding");
                            throw null;
                        }
                        aVar4.f1585j.setVisibility(0);
                        c1.a aVar5 = aiTimetableImportActivity.f1665q;
                        if (aVar5 == null) {
                            c3.b.h("binding");
                            throw null;
                        }
                        aVar5.f1589n.setText("状态：识别成功，共 " + arrayList.size() + " 节；请检查后保存");
                        aiTimetableImportActivity.w();
                    }
                }
                Throwable a4 = c.a(obj);
                if (a4 != null) {
                    c1.a aVar6 = aiTimetableImportActivity.f1665q;
                    if (aVar6 == null) {
                        c3.b.h("binding");
                        throw null;
                    }
                    aVar6.f1589n.setText("状态：AI 导入失败 " + a4.getMessage());
                    aiTimetableImportActivity.z("AI 导入失败：" + a4.getMessage());
                    return;
                }
                return;
            case 2:
                SettingsFragment settingsFragment = (SettingsFragment) obj2;
                Exception exc = (Exception) obj;
                int i6 = SettingsFragment.f1711e0;
                c3.b.e(settingsFragment, "this$0");
                c3.b.e(exc, "$e");
                Toast.makeText(settingsFragment.O(), "导出日志失败：" + exc.getMessage(), 1).show();
                return;
            case 3:
                e.a aVar7 = (e.a) obj2;
                SettingsFragment settingsFragment2 = (SettingsFragment) obj;
                c3.b.e(aVar7, "$versions");
                c3.b.e(settingsFragment2, "this$0");
                ArrayList arrayList2 = new ArrayList();
                String str2 = aVar7.f2995a;
                if (str2 != null) {
                    arrayList2.add("安卓最新：".concat(str2));
                }
                String str3 = aVar7.f2996b;
                if (str3 != null) {
                    arrayList2.add("插件最新：".concat(str3));
                }
                String str4 = aVar7.c;
                if (str4 != null) {
                    arrayList2.add("手表最新：".concat(str4));
                }
                h hVar = settingsFragment2.U;
                c3.b.c(hVar);
                hVar.f1651z.setText(v2.h.v(arrayList2, "\n", null, null, null, 62));
                h hVar2 = settingsFragment2.U;
                c3.b.c(hVar2);
                hVar2.f1651z.setVisibility(arrayList2.isEmpty() ^ true ? 0 : 8);
                String str5 = aVar7.f2997d;
                if (str5 != null) {
                    Toast.makeText(settingsFragment2.O(), str5, 0).show();
                    return;
                }
                return;
            case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                e.b bVar2 = (e.b) obj;
                SettingsFragment settingsFragment3 = (SettingsFragment) obj2;
                c3.b.e(bVar2, "$result");
                c3.b.e(settingsFragment3, "this$0");
                if (bVar2.f3002f == null) {
                    if (!bVar2.f2998a || bVar2.f3000d == null) {
                        Toast.makeText(settingsFragment3.O(), "当前已是最新版本", 0).show();
                        return;
                    }
                    String str6 = bVar2.f3001e;
                    if (str6 == null) {
                        StringBuilder sb = new StringBuilder("发现新版本 ");
                        String str7 = bVar2.c;
                        if (str7 == null) {
                            str7 = "";
                        }
                        sb.append(str7);
                        sb.append("，是否下载并安装？");
                        str6 = sb.toString();
                    }
                    new AlertDialog.Builder(settingsFragment3.O()).setTitle("版本更新").setMessage(str6).setPositiveButton("下载并安装", new i(3, settingsFragment3, bVar2)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
                    return;
                }
                return;
            case 5:
                g.a aVar8 = (g.a) obj2;
                Exception exc2 = (Exception) obj;
                Handler handler = g.f2924a;
                c3.b.e(exc2, "$e");
                if (aVar8 != null) {
                    aVar8.onFailure(exc2);
                    return;
                }
                return;
            default:
                b3.c cVar = (b3.c) obj2;
                Exception exc3 = (Exception) obj;
                c3.b.e(cVar, "$onProgress");
                c3.b.e(exc3, "$e");
                String message = exc3.getMessage();
                if (message == null) {
                    message = "未知错误";
                }
                cVar.b(0, "下载失败：".concat(message));
                return;
        }
    }
}
