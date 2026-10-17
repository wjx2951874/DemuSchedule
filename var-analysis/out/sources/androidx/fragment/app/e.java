package androidx.fragment.app;

import android.animation.Animator;
import c0.a;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class e implements a.InterfaceC0017a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Animator f883a;

    public e(Animator animator) {
        this.f883a = animator;
    }

    @Override // c0.a.InterfaceC0017a
    public final void onCancel() {
        this.f883a.end();
    }
}
