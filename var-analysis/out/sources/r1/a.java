package r1;

import android.animation.ValueAnimator;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n2.f f3499a;

    public a(n2.f fVar) {
        this.f3499a = fVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f3499a.i(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
