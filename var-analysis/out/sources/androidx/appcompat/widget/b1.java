package androidx.appcompat.widget;

import android.view.View;
import android.view.Window;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b1 implements View.OnClickListener {
    public final j.a c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d1 f432d;

    public b1(d1 d1Var) {
        this.f432d = d1Var;
        this.c = new j.a(d1Var.f470a.getContext(), d1Var.f476i);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        d1 d1Var = this.f432d;
        Window.Callback callback = d1Var.f479l;
        if (callback == null || !d1Var.f480m) {
            return;
        }
        callback.onMenuItemSelected(0, this.c);
    }
}
