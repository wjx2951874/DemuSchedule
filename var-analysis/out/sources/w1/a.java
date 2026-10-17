package w1;

import android.animation.ValueAnimator;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import n2.f;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BottomSheetBehavior f3864a;

    public a(BottomSheetBehavior bottomSheetBehavior) {
        this.f3864a = bottomSheetBehavior;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        f fVar = this.f3864a.f1785i;
        if (fVar != null) {
            f.b bVar = fVar.c;
            if (bVar.f3109j != floatValue) {
                bVar.f3109j = floatValue;
                fVar.g = true;
                fVar.invalidateSelf();
            }
        }
    }
}
