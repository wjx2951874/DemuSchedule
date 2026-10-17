package g1;

import android.content.Intent;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import com.azuma.syclass.ui.io.AiTimetableImportActivity;
import com.azuma.syclass.ui.settings.SettingsFragment;
import d.r;
import java.io.File;
import u2.c;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2551d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2552e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f2553f;

    public /* synthetic */ c(Object obj, Object obj2, Object obj3, int i4) {
        this.c = i4;
        this.f2551d = obj;
        this.f2552e = obj2;
        this.f2553f = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object aVar;
        int i4 = this.c;
        int i5 = 1;
        Object obj = this.f2553f;
        Object obj2 = this.f2552e;
        Object obj3 = this.f2551d;
        switch (i4) {
            case 0:
                AiTimetableImportActivity aiTimetableImportActivity = (AiTimetableImportActivity) obj3;
                y0.c cVar = (y0.c) obj2;
                y0.a aVar2 = (y0.a) obj;
                int i6 = AiTimetableImportActivity.f1664x;
                c3.b.e(aiTimetableImportActivity, "this$0");
                c3.b.e(cVar, "$config");
                c3.b.e(aVar2, "$mode");
                try {
                    String c = new r(aiTimetableImportActivity).c(cVar, v2.h.A(aiTimetableImportActivity.f1667s), aVar2);
                    y0.b.f3912a.getClass();
                    aVar = y0.b.b(c);
                } catch (Throwable th) {
                    aVar = new c.a(th);
                }
                aiTimetableImportActivity.runOnUiThread(new x0.b(i5, aiTimetableImportActivity, aVar));
                break;
            default:
                SettingsFragment settingsFragment = (SettingsFragment) obj3;
                String str = (String) obj2;
                File file = (File) obj;
                int i7 = SettingsFragment.f1711e0;
                c3.b.e(settingsFragment, "this$0");
                c3.b.e(str, "$message");
                c3.b.e(file, "$exportFile");
                Toast.makeText(settingsFragment.O(), str, 1).show();
                try {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setDataAndType(FileProvider.a(settingsFragment.O(), settingsFragment.O().getPackageName() + ".fileprovider").b(file), "application/zip");
                    intent.addFlags(1);
                    settingsFragment.S(Intent.createChooser(intent, "打开日志文件"));
                    break;
                } catch (Exception e4) {
                    File file2 = l1.b.f2912a;
                    l1.b.g("SettingsFragment", "打开日志文件失败", e4);
                    return;
                }
        }
    }
}
