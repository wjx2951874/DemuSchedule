package q2;

import android.animation.ValueAnimator;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class d implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.textfield.a f3399a;

    public d(com.google.android.material.textfield.a aVar) {
        this.f3399a = aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        com.google.android.material.textfield.a aVar = this.f3399a;
        aVar.c.setScaleX(floatValue);
        aVar.c.setScaleY(floatValue);
    }
}
