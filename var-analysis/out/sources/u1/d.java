package u1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.appcompat.widget.ActionMenuView;
import com.google.android.material.bottomappbar.BottomAppBar;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class d extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public boolean f3698a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActionMenuView f3699b;
    public final /* synthetic */ int c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f3700d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BottomAppBar f3701e;

    public d(BottomAppBar bottomAppBar, ActionMenuView actionMenuView, int i4, boolean z3) {
        this.f3701e = bottomAppBar;
        this.f3699b = actionMenuView;
        this.c = i4;
        this.f3700d = z3;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f3698a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.f3698a) {
            return;
        }
        BottomAppBar bottomAppBar = this.f3701e;
        int i4 = bottomAppBar.T;
        boolean z3 = i4 != 0;
        if (i4 != 0) {
            bottomAppBar.T = 0;
            bottomAppBar.getMenu().clear();
            bottomAppBar.k(i4);
        }
        bottomAppBar.v(this.f3699b, this.c, this.f3700d, z3);
    }
}
