package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.floatingactionbutton.d;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public boolean f1973a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f1974b;
    public final /* synthetic */ d.f c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f1975d;

    public b(d dVar, boolean z3, a aVar) {
        this.f1975d = dVar;
        this.f1974b = z3;
        this.c = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f1973a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        d dVar = this.f1975d;
        dVar.o = 0;
        dVar.f1988j = null;
        if (this.f1973a) {
            return;
        }
        boolean z3 = this.f1974b;
        dVar.f1996s.b(z3 ? 8 : 4, z3);
        d.f fVar = this.c;
        if (fVar != null) {
            a aVar = (a) fVar;
            aVar.f1971a.a(aVar.f1972b);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        d dVar = this.f1975d;
        dVar.f1996s.b(0, this.f1974b);
        dVar.o = 1;
        dVar.f1988j = animator;
        this.f1973a = false;
    }
}
