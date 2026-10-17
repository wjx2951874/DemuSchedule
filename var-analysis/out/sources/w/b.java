package w;

import android.app.Activity;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b implements Runnable {
    public final /* synthetic */ Activity c;

    public b(Activity activity) {
        this.c = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Activity activity = this.c;
        if (activity.isFinishing() || d.a(activity)) {
            return;
        }
        activity.recreate();
    }
}
