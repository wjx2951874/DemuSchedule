package j1;

import android.app.AlertDialog;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.azuma.syclass.ui.settings.SettingsFragment;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class h extends c3.c implements b3.c<Integer, String, u2.d> {
    public final /* synthetic */ ProgressBar c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f2817d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SettingsFragment f2818e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(ProgressBar progressBar, TextView textView, SettingsFragment settingsFragment) {
        super(2);
        this.c = progressBar;
        this.f2817d = textView;
        this.f2818e = settingsFragment;
    }

    @Override // b3.c
    public final u2.d b(Integer num, String str) {
        int intValue = num.intValue();
        String str2 = str;
        c3.b.e(str2, "status");
        this.c.setProgress(intValue);
        this.f2817d.setText(str2);
        if (intValue >= 100) {
            SettingsFragment settingsFragment = this.f2818e;
            AlertDialog alertDialog = settingsFragment.f1715d0;
            if (alertDialog != null) {
                alertDialog.dismiss();
            }
            settingsFragment.f1715d0 = null;
        }
        return u2.d.f3706a;
    }
}
