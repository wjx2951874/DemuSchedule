package d;

import android.view.View;
import androidx.appcompat.app.AlertController;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class d implements Runnable {
    public final /* synthetic */ View c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f2201d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AlertController f2202e;

    public d(AlertController alertController, View view, View view2) {
        this.f2202e = alertController;
        this.c = view;
        this.f2201d = view2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AlertController.a(this.f2202e.f93e, this.c, this.f2201d);
    }
}
