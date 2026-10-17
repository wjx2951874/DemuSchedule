package i2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.util.ArrayList;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList<b> f2715a = new ArrayList<>();

    /* renamed from: b, reason: collision with root package name */
    public b f2716b = null;
    public ValueAnimator c = null;

    /* renamed from: d, reason: collision with root package name */
    public final a f2717d = new a();

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            h hVar = h.this;
            if (hVar.c == animator) {
                hVar.c = null;
            }
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final int[] f2719a;

        /* renamed from: b, reason: collision with root package name */
        public final ValueAnimator f2720b;

        public b(int[] iArr, ValueAnimator valueAnimator) {
            this.f2719a = iArr;
            this.f2720b = valueAnimator;
        }
    }

    public final void a(int[] iArr, ValueAnimator valueAnimator) {
        b bVar = new b(iArr, valueAnimator);
        valueAnimator.addListener(this.f2717d);
        this.f2715a.add(bVar);
    }
}
