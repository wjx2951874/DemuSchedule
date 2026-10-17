package f1;

import android.app.AlertDialog;
import android.content.Intent;
import android.view.View;
import com.azuma.syclass.ui.home.HomeFragment;
import com.azuma.syclass.ui.io.TimetableIoActivity;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final /* synthetic */ class c implements View.OnClickListener {
    public final /* synthetic */ int c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View.OnCreateContextMenuListener f2435d;

    public /* synthetic */ c(View.OnCreateContextMenuListener onCreateContextMenuListener, int i4) {
        this.c = i4;
        this.f2435d = onCreateContextMenuListener;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i4 = this.c;
        View.OnCreateContextMenuListener onCreateContextMenuListener = this.f2435d;
        switch (i4) {
            case 0:
                HomeFragment homeFragment = (HomeFragment) onCreateContextMenuListener;
                int i5 = HomeFragment.Z;
                c3.b.e(homeFragment, "this$0");
                homeFragment.X(null, false);
                break;
            case 1:
                HomeFragment homeFragment2 = (HomeFragment) onCreateContextMenuListener;
                int i6 = HomeFragment.Z;
                c3.b.e(homeFragment2, "this$0");
                homeFragment2.S(new Intent(homeFragment2.O(), (Class<?>) TimetableIoActivity.class));
                break;
            default:
                int i7 = HomeFragment.Z;
                ((AlertDialog) onCreateContextMenuListener).dismiss();
                break;
        }
    }
}
