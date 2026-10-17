package q2;

import android.animation.ValueAnimator;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class c implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.textfield.a f3398a;

    public c(com.google.android.material.textfield.a aVar) {
        this.f3398a = aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f3398a.c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
