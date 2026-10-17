package j1;

import com.azuma.syclass.ui.settings.SettingsFragment;
import m1.e;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class g extends c3.c implements b3.b<e.b, u2.d> {
    public final /* synthetic */ SettingsFragment c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(SettingsFragment settingsFragment) {
        super(1);
        this.c = settingsFragment;
    }

    @Override // b3.b
    public final u2.d c(e.b bVar) {
        e.b bVar2 = bVar;
        c3.b.e(bVar2, "result");
        SettingsFragment settingsFragment = this.c;
        settingsFragment.N().runOnUiThread(new x0.b(bVar2, settingsFragment));
        return u2.d.f3706a;
    }
}
