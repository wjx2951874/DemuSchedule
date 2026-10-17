package com.google.android.material.bottomappbar;

import a0.c;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import g0.s;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import n.h;
import u1.d;
import u1.e;
import u1.f;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class BottomAppBar extends Toolbar implements CoordinatorLayout.b {
    public static final /* synthetic */ int W = 0;
    public Animator O;
    public Animator P;
    public int Q;
    public int R;
    public boolean S;
    public int T;
    public boolean U;
    public Behavior V;

    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        /* renamed from: e, reason: collision with root package name */
        public final Rect f1765e;

        /* renamed from: f, reason: collision with root package name */
        public WeakReference<BottomAppBar> f1766f;
        public final a g;

        public class a implements View.OnLayoutChangeListener {
            public a() {
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
                Behavior behavior = Behavior.this;
                if (behavior.f1766f.get() == null || !(view instanceof FloatingActionButton)) {
                    view.removeOnLayoutChangeListener(this);
                } else {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) view;
                    behavior.f1765e.set(0, 0, floatingActionButton.getMeasuredWidth(), floatingActionButton.getMeasuredHeight());
                    throw null;
                }
            }
        }

        public Behavior() {
            this.g = new a();
            this.f1765e = new Rect();
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.g = new a();
            this.f1765e = new Rect();
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i4) {
            BottomAppBar bottomAppBar = (BottomAppBar) view;
            this.f1766f = new WeakReference<>(bottomAppBar);
            int i5 = BottomAppBar.W;
            View r4 = bottomAppBar.r();
            if (r4 != null) {
                WeakHashMap<View, String> weakHashMap = s.f2530a;
                if (!r4.isLaidOut()) {
                    ((CoordinatorLayout.f) r4.getLayoutParams()).f800d = 49;
                    if (r4 instanceof FloatingActionButton) {
                        FloatingActionButton floatingActionButton = (FloatingActionButton) r4;
                        floatingActionButton.addOnLayoutChangeListener(this.g);
                        floatingActionButton.c();
                        floatingActionButton.d(new e(bottomAppBar));
                        floatingActionButton.e();
                    }
                    bottomAppBar.u();
                    throw null;
                }
            }
            coordinatorLayout.q(bottomAppBar, i4);
            super.h(coordinatorLayout, bottomAppBar, i4);
            return false;
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean p(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i4, int i5) {
            BottomAppBar bottomAppBar = (BottomAppBar) view;
            return bottomAppBar.getHideOnScroll() && super.p(coordinatorLayout, bottomAppBar, view2, view3, i4, i5);
        }
    }

    public class a implements Runnable {
        public final /* synthetic */ ActionMenuView c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f1768d;

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ boolean f1769e;

        public a(ActionMenuView actionMenuView, int i4, boolean z3) {
            this.c = actionMenuView;
            this.f1768d = i4;
            this.f1769e = z3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i4 = this.f1768d;
            boolean z3 = this.f1769e;
            BottomAppBar bottomAppBar = BottomAppBar.this;
            this.c.setTranslationX(bottomAppBar.s(r3, i4, z3));
        }
    }

    public static class b extends l0.a {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* renamed from: e, reason: collision with root package name */
        public int f1771e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f1772f;

        public static class a implements Parcelable.ClassLoaderCreator<b> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new b(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i4) {
                return new b[i4];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final b createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new b(parcel, classLoader);
            }
        }

        public b(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1771e = parcel.readInt();
            this.f1772f = parcel.readInt() != 0;
        }

        public b(Toolbar.g gVar) {
            super(gVar);
        }

        @Override // l0.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i4) {
            parcel.writeParcelable(this.c, i4);
            parcel.writeInt(this.f1771e);
            parcel.writeInt(this.f1772f ? 1 : 0);
        }
    }

    private ActionMenuView getActionMenuView() {
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    private int getBottomInset() {
        return 0;
    }

    private float getFabTranslationX() {
        return t(this.Q);
    }

    private float getFabTranslationY() {
        return -getTopEdgeTreatment().f3704e;
    }

    private int getLeftInset() {
        return 0;
    }

    private int getRightInset() {
        return 0;
    }

    private f getTopEdgeTreatment() {
        throw null;
    }

    public ColorStateList getBackgroundTint() {
        throw null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public Behavior getBehavior() {
        if (this.V == null) {
            this.V = new Behavior();
        }
        return this.V;
    }

    public float getCradleVerticalOffset() {
        return getTopEdgeTreatment().f3704e;
    }

    public int getFabAlignmentMode() {
        return this.Q;
    }

    public int getFabAnimationMode() {
        return this.R;
    }

    public float getFabCradleMargin() {
        return getTopEdgeTreatment().f3703d;
    }

    public float getFabCradleRoundedCornerRadius() {
        return getTopEdgeTreatment().c;
    }

    public boolean getHideOnScroll() {
        return this.S;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        androidx.navigation.s.A(this, null);
        throw null;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i4, int i5, int i6, int i7) {
        super.onLayout(z3, i4, i5, i6, i7);
        if (z3) {
            Animator animator = this.P;
            if (animator != null) {
                animator.cancel();
            }
            Animator animator2 = this.O;
            if (animator2 != null) {
                animator2.cancel();
            }
            u();
            throw null;
        }
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null || this.P != null) {
            return;
        }
        actionMenuView.setAlpha(1.0f);
        View r4 = r();
        FloatingActionButton floatingActionButton = r4 instanceof FloatingActionButton ? (FloatingActionButton) r4 : null;
        if (floatingActionButton != null && floatingActionButton.i()) {
            v(actionMenuView, this.Q, this.U, false);
        } else {
            v(actionMenuView, 0, false, false);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        b bVar = (b) parcelable;
        super.onRestoreInstanceState(bVar.c);
        this.Q = bVar.f1771e;
        this.U = bVar.f1772f;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final Parcelable onSaveInstanceState() {
        b bVar = new b((Toolbar.g) super.onSaveInstanceState());
        bVar.f1771e = this.Q;
        bVar.f1772f = this.U;
        return bVar;
    }

    public final View r() {
        if (!(getParent() instanceof CoordinatorLayout)) {
            return null;
        }
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) getParent();
        List list = (List) ((h) coordinatorLayout.f781d.f3257b).getOrDefault(this, null);
        ArrayList arrayList = coordinatorLayout.f783f;
        arrayList.clear();
        if (list != null) {
            arrayList.addAll(list);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            if ((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton)) {
                return view;
            }
        }
        return null;
    }

    public final int s(ActionMenuView actionMenuView, int i4, boolean z3) {
        if (i4 != 1 || !z3) {
            return 0;
        }
        WeakHashMap<View, String> weakHashMap = s.f2530a;
        boolean z4 = getLayoutDirection() == 1;
        int measuredWidth = z4 ? getMeasuredWidth() : 0;
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if ((childAt.getLayoutParams() instanceof Toolbar.e) && (((Toolbar.e) childAt.getLayoutParams()).f2198a & 8388615) == 8388611) {
                measuredWidth = z4 ? Math.min(measuredWidth, childAt.getLeft()) : Math.max(measuredWidth, childAt.getRight());
            }
        }
        return measuredWidth - ((z4 ? actionMenuView.getRight() : actionMenuView.getLeft()) + 0);
    }

    public void setBackgroundTint(ColorStateList colorStateList) {
        c.h(null, colorStateList);
    }

    public void setCradleVerticalOffset(float f4) {
        if (f4 != getCradleVerticalOffset()) {
            f topEdgeTreatment = getTopEdgeTreatment();
            if (f4 >= 0.0f) {
                topEdgeTreatment.f3704e = f4;
                throw null;
            }
            topEdgeTreatment.getClass();
            throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
        }
    }

    @Override // android.view.View
    public void setElevation(float f4) {
        throw null;
    }

    public void setFabAlignmentMode(int i4) {
        int i5;
        this.T = 0;
        boolean z3 = this.U;
        WeakHashMap<View, String> weakHashMap = s.f2530a;
        if (isLaidOut()) {
            Animator animator = this.P;
            if (animator != null) {
                animator.cancel();
            }
            ArrayList arrayList = new ArrayList();
            View r4 = r();
            FloatingActionButton floatingActionButton = r4 instanceof FloatingActionButton ? (FloatingActionButton) r4 : null;
            if (floatingActionButton != null && floatingActionButton.i()) {
                i5 = i4;
            } else {
                z3 = false;
                i5 = 0;
            }
            ActionMenuView actionMenuView = getActionMenuView();
            if (actionMenuView != null) {
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
                if (Math.abs(actionMenuView.getTranslationX() - s(actionMenuView, i5, z3)) > 1.0f) {
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(actionMenuView, "alpha", 0.0f);
                    ofFloat2.addListener(new d(this, actionMenuView, i5, z3));
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.setDuration(150L);
                    animatorSet.playSequentially(ofFloat2, ofFloat);
                    arrayList.add(animatorSet);
                } else if (actionMenuView.getAlpha() < 1.0f) {
                    arrayList.add(ofFloat);
                }
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playTogether(arrayList);
            this.P = animatorSet2;
            animatorSet2.addListener(new u1.c(this));
            this.P.start();
        } else {
            int i6 = this.T;
            if (i6 != 0) {
                this.T = 0;
                getMenu().clear();
                k(i6);
            }
        }
        if (this.Q != i4 && isLaidOut()) {
            Animator animator2 = this.O;
            if (animator2 != null) {
                animator2.cancel();
            }
            ArrayList arrayList2 = new ArrayList();
            if (this.R == 1) {
                View r5 = r();
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(r5 instanceof FloatingActionButton ? (FloatingActionButton) r5 : null, "translationX", t(i4));
                ofFloat3.setDuration(300L);
                arrayList2.add(ofFloat3);
            } else {
                View r6 = r();
                FloatingActionButton floatingActionButton2 = r6 instanceof FloatingActionButton ? (FloatingActionButton) r6 : null;
                if (floatingActionButton2 != null && !floatingActionButton2.h()) {
                    floatingActionButton2.g(new u1.b(this, i4), true);
                }
            }
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.playTogether(arrayList2);
            this.O = animatorSet3;
            animatorSet3.addListener(new u1.a(this));
            this.O.start();
        }
        this.Q = i4;
    }

    public void setFabAnimationMode(int i4) {
        this.R = i4;
    }

    public void setFabCradleMargin(float f4) {
        if (f4 == getFabCradleMargin()) {
            return;
        }
        getTopEdgeTreatment().f3703d = f4;
        throw null;
    }

    public void setFabCradleRoundedCornerRadius(float f4) {
        if (f4 == getFabCradleRoundedCornerRadius()) {
            return;
        }
        getTopEdgeTreatment().c = f4;
        throw null;
    }

    public void setHideOnScroll(boolean z3) {
        this.S = z3;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }

    public final float t(int i4) {
        WeakHashMap<View, String> weakHashMap = s.f2530a;
        boolean z3 = getLayoutDirection() == 1;
        if (i4 == 1) {
            return ((getMeasuredWidth() / 2) + 0) * (z3 ? -1 : 1);
        }
        return 0.0f;
    }

    public final void u() {
        f topEdgeTreatment = getTopEdgeTreatment();
        getFabTranslationX();
        topEdgeTreatment.getClass();
        r();
        if (!this.U) {
            throw null;
        }
        View r4 = r();
        FloatingActionButton floatingActionButton = r4 instanceof FloatingActionButton ? (FloatingActionButton) r4 : null;
        if (floatingActionButton == null) {
            throw null;
        }
        floatingActionButton.i();
        throw null;
    }

    public final void v(ActionMenuView actionMenuView, int i4, boolean z3, boolean z4) {
        a aVar = new a(actionMenuView, i4, z3);
        if (z4) {
            actionMenuView.post(aVar);
        } else {
            aVar.run();
        }
    }
}
