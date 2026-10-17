package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.l;
import androidx.fragment.app.s0;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class d extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f879a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f880b;
    public final /* synthetic */ boolean c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0.b f881d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l.a f882e;

    public d(ViewGroup viewGroup, View view, boolean z3, s0.b bVar, l.a aVar) {
        this.f879a = viewGroup;
        this.f880b = view;
        this.c = z3;
        this.f881d = bVar;
        this.f882e = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ViewGroup viewGroup = this.f879a;
        View view = this.f880b;
        viewGroup.endViewTransition(view);
        if (this.c) {
            u0.a(this.f881d.f1012a, view);
        }
        this.f882e.a();
    }
}
