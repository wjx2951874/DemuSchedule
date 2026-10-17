package com.google.android.material.behavior;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import o0.d;
import q1.a;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* renamed from: a, reason: collision with root package name */
    public int f1754a;

    /* renamed from: b, reason: collision with root package name */
    public int f1755b;
    public int c;

    /* renamed from: d, reason: collision with root package name */
    public ViewPropertyAnimator f1756d;

    public HideBottomViewOnScrollBehavior() {
        this.f1754a = 0;
        this.f1755b = 2;
        this.c = 0;
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1754a = 0;
        this.f1755b = 2;
        this.c = 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean h(CoordinatorLayout coordinatorLayout, V v, int i4) {
        this.f1754a = v.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) v.getLayoutParams()).bottomMargin;
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void l(CoordinatorLayout coordinatorLayout, View view, int i4, int i5, int i6, int[] iArr) {
        if (i4 > 0) {
            if (this.f1755b == 1) {
                return;
            }
            ViewPropertyAnimator viewPropertyAnimator = this.f1756d;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                view.clearAnimation();
            }
            this.f1755b = 1;
            s(view, this.f1754a + this.c, 175L, a.c);
            return;
        }
        if (i4 >= 0 || this.f1755b == 2) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator2 = this.f1756d;
        if (viewPropertyAnimator2 != null) {
            viewPropertyAnimator2.cancel();
            view.clearAnimation();
        }
        this.f1755b = 2;
        s(view, 0, 225L, a.f3382d);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean p(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i4, int i5) {
        return i4 == 2;
    }

    public final void s(View view, int i4, long j4, d dVar) {
        this.f1756d = view.animate().translationY(i4).setInterpolator(dVar).setDuration(j4).setListener(new t1.a(this));
    }
}
