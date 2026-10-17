package c2;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.Build;
import android.view.View;
import android.view.ViewAnimationUtils;
import c2.e;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b {
    /* JADX WARN: Multi-variable type inference failed */
    public static Animator a(e eVar, float f4, float f5, float f6) {
        Animator createCircularReveal;
        ObjectAnimator ofObject = ObjectAnimator.ofObject(eVar, e.b.f1656a, e.a.f1654b, new e.d(f4, f5, f6));
        if (Build.VERSION.SDK_INT < 21) {
            return ofObject;
        }
        e.d revealInfo = eVar.getRevealInfo();
        if (revealInfo == null) {
            throw new IllegalStateException("Caller must set a non-null RevealInfo before calling this.");
        }
        createCircularReveal = ViewAnimationUtils.createCircularReveal((View) eVar, (int) f4, (int) f5, revealInfo.c, f6);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ofObject, createCircularReveal);
        return animatorSet;
    }
}
