package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class h extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.z f1464a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1465b;
    public final /* synthetic */ View c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1466d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f1467e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k f1468f;

    public h(k kVar, RecyclerView.z zVar, int i4, View view, int i5, ViewPropertyAnimator viewPropertyAnimator) {
        this.f1468f = kVar;
        this.f1464a = zVar;
        this.f1465b = i4;
        this.c = view;
        this.f1466d = i5;
        this.f1467e = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i4 = this.f1465b;
        View view = this.c;
        if (i4 != 0) {
            view.setTranslationX(0.0f);
        }
        if (this.f1466d != 0) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f1467e.setListener(null);
        k kVar = this.f1468f;
        RecyclerView.z zVar = this.f1464a;
        kVar.c(zVar);
        kVar.f1483p.remove(zVar);
        kVar.i();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f1468f.getClass();
    }
}
