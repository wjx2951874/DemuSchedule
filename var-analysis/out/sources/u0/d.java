package u0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class d extends c0 {

    public static class a extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        public final View f3631a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f3632b = false;

        public a(View view) {
            this.f3631a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            v vVar = u.f3686a;
            View view = this.f3631a;
            vVar.M(view, 1.0f);
            if (this.f3632b) {
                view.setLayerType(0, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
            View view = this.f3631a;
            if (view.hasOverlappingRendering() && view.getLayerType() == 0) {
                this.f3632b = true;
                view.setLayerType(2, null);
            }
        }
    }

    public d(int i4) {
        if ((i4 & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.f3620z = i4;
    }

    public final ObjectAnimator K(View view, float f4, float f5) {
        if (f4 == f5) {
            return null;
        }
        u.f3686a.M(view, f4);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, u.f3687b, f5);
        ofFloat.addListener(new a(view));
        a(new c(view));
        return ofFloat;
    }

    @Override // u0.l
    public final void h(s sVar) {
        I(sVar);
        sVar.f3683a.put("android:fade:transitionAlpha", Float.valueOf(u.f3686a.L(sVar.f3684b)));
    }
}
