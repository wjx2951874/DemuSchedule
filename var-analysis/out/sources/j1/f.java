package j1;

import com.azuma.syclass.ui.settings.SettingsFragment;
import m1.e;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class f extends c3.c implements b3.b<e.a, u2.d> {
    public final /* synthetic */ SettingsFragment c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(SettingsFragment settingsFragment) {
        super(1);
        this.c = settingsFragment;
    }

    @Override // b3.b
    public final u2.d c(e.a aVar) {
        e.a aVar2 = aVar;
        c3.b.e(aVar2, "versions");
        SettingsFragment settingsFragment = this.c;
        settingsFragment.N().runOnUiThread(new x0.b(3, aVar2, settingsFragment));
        return u2.d.f3706a;
    }
}
