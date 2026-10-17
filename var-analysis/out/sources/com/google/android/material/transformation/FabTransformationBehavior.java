package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.navigation.s;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import q1.g;
import q1.h;

@Deprecated
/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {
    public final Rect c;

    /* renamed from: d, reason: collision with root package name */
    public final RectF f2118d;

    /* renamed from: e, reason: collision with root package name */
    public final RectF f2119e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f2120f;
    public float g;

    /* renamed from: h, reason: collision with root package name */
    public float f2121h;

    public class a extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f2122a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ View f2123b;
        public final /* synthetic */ View c;

        public a(boolean z3, View view, View view2) {
            this.f2122a = z3;
            this.f2123b = view;
            this.c = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (this.f2122a) {
                return;
            }
            this.f2123b.setVisibility(4);
            View view = this.c;
            view.setAlpha(1.0f);
            view.setVisibility(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            if (this.f2122a) {
                this.f2123b.setVisibility(0);
                View view = this.c;
                view.setAlpha(0.0f);
                view.setVisibility(4);
            }
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public g f2124a;

        /* renamed from: b, reason: collision with root package name */
        public s f2125b;
    }

    public FabTransformationBehavior() {
        this.c = new Rect();
        this.f2118d = new RectF();
        this.f2119e = new RectF();
        this.f2120f = new int[2];
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = new Rect();
        this.f2118d = new RectF();
        this.f2119e = new RectF();
        this.f2120f = new int[2];
    }

    public static Pair u(float f4, float f5, boolean z3, b bVar) {
        h c;
        g gVar;
        String str;
        if (f4 == 0.0f || f5 == 0.0f) {
            c = bVar.f2124a.c("translationXLinear");
            gVar = bVar.f2124a;
            str = "translationYLinear";
        } else if ((!z3 || f5 >= 0.0f) && (z3 || f5 <= 0.0f)) {
            c = bVar.f2124a.c("translationXCurveDownwards");
            gVar = bVar.f2124a;
            str = "translationYCurveDownwards";
        } else {
            c = bVar.f2124a.c("translationXCurveUpwards");
            gVar = bVar.f2124a;
            str = "translationYCurveUpwards";
        }
        return new Pair(c, gVar.c(str));
    }

    public static float x(b bVar, h hVar, float f4) {
        long j4 = hVar.f3392a;
        h c = bVar.f2124a.c("expansion");
        float interpolation = hVar.b().getInterpolation((((c.f3392a + c.f3393b) + 17) - j4) / hVar.f3393b);
        LinearInterpolator linearInterpolator = q1.a.f3380a;
        return ((0.0f - f4) * interpolation) + f4;
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean b(View view, View view2) {
        int expandedComponentIdHint;
        if (view.getVisibility() != 8) {
            return (view2 instanceof FloatingActionButton) && ((expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint()) == 0 || expandedComponentIdHint == view.getId());
        }
        throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void c(CoordinatorLayout.f fVar) {
        if (fVar.f803h == 0) {
            fVar.f803h = 80;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x043b A[LOOP:0: B:66:0x0439->B:67:0x043b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01c3  */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r27v0, types: [android.view.View, java.lang.Object] */
    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.animation.AnimatorSet t(android.view.View r26, android.view.View r27, boolean r28, boolean r29) {
        /*
            Method dump skipped, instructions count: 1112
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.transformation.FabTransformationBehavior.t(android.view.View, android.view.View, boolean, boolean):android.animation.AnimatorSet");
    }

    public final float v(View view, View view2, s sVar) {
        RectF rectF = this.f2118d;
        RectF rectF2 = this.f2119e;
        y(view, rectF);
        rectF.offset(this.g, this.f2121h);
        y(view2, rectF2);
        sVar.getClass();
        return (rectF2.centerX() - rectF.centerX()) + 0.0f;
    }

    public final float w(View view, View view2, s sVar) {
        RectF rectF = this.f2118d;
        RectF rectF2 = this.f2119e;
        y(view, rectF);
        rectF.offset(this.g, this.f2121h);
        y(view2, rectF2);
        sVar.getClass();
        return (rectF2.centerY() - rectF.centerY()) + 0.0f;
    }

    public final void y(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        view.getLocationInWindow(this.f2120f);
        rectF.offsetTo(r0[0], r0[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    public abstract b z(Context context, boolean z3);
}
