package q2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.textfield.a f3397a;

    public b(com.google.android.material.textfield.a aVar) {
        this.f3397a = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f3397a.f3405a.setEndIconVisible(false);
    }
}
