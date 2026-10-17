package g0;

import android.animation.ValueAnimator;
import android.view.View;
import d.v;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class y implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b0 f2546a;

    public y(v.c cVar, View view) {
        this.f2546a = cVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ((View) d.v.this.f2289d.getParent()).invalidate();
    }
}
