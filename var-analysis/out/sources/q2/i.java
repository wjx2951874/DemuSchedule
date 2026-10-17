package q2;

import android.widget.AutoCompleteTextView;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class i implements AutoCompleteTextView.OnDismissListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.textfield.b f3403a;

    public i(com.google.android.material.textfield.b bVar) {
        this.f3403a = bVar;
    }

    @Override // android.widget.AutoCompleteTextView.OnDismissListener
    public final void onDismiss() {
        com.google.android.material.textfield.b bVar = this.f3403a;
        bVar.f2076i = true;
        bVar.f2078k = System.currentTimeMillis();
        bVar.g(false);
    }
}
