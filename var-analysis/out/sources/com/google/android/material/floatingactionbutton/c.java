package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.floatingactionbutton.d;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class c extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f1976a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d.f f1977b;
    public final /* synthetic */ d c;

    public c(d dVar, boolean z3, a aVar) {
        this.c = dVar;
        this.f1976a = z3;
        this.f1977b = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        d dVar = this.c;
        dVar.o = 0;
        dVar.f1988j = null;
        d.f fVar = this.f1977b;
        if (fVar != null) {
            ((a) fVar).f1971a.b();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        d dVar = this.c;
        dVar.f1996s.b(0, this.f1976a);
        dVar.o = 2;
        dVar.f1988j = animator;
    }
}
