package q2;

import android.animation.ValueAnimator;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class g implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.textfield.b f3401a;

    public g(com.google.android.material.textfield.b bVar) {
        this.f3401a = bVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f3401a.c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
