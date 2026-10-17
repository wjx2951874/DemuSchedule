package q1;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final long f3392a;

    /* renamed from: b, reason: collision with root package name */
    public final long f3393b;
    public final TimeInterpolator c;

    /* renamed from: d, reason: collision with root package name */
    public int f3394d;

    /* renamed from: e, reason: collision with root package name */
    public int f3395e;

    public h(long j4) {
        this.f3392a = 0L;
        this.f3393b = 300L;
        this.c = null;
        this.f3394d = 0;
        this.f3395e = 1;
        this.f3392a = j4;
        this.f3393b = 150L;
    }

    public h(long j4, long j5, TimeInterpolator timeInterpolator) {
        this.f3392a = 0L;
        this.f3393b = 300L;
        this.c = null;
        this.f3394d = 0;
        this.f3395e = 1;
        this.f3392a = j4;
        this.f3393b = j5;
        this.c = timeInterpolator;
    }

    public final void a(Animator animator) {
        animator.setStartDelay(this.f3392a);
        animator.setDuration(this.f3393b);
        animator.setInterpolator(b());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(this.f3394d);
            valueAnimator.setRepeatMode(this.f3395e);
        }
    }

    public final TimeInterpolator b() {
        TimeInterpolator timeInterpolator = this.c;
        return timeInterpolator != null ? timeInterpolator : a.f3381b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f3392a == hVar.f3392a && this.f3393b == hVar.f3393b && this.f3394d == hVar.f3394d && this.f3395e == hVar.f3395e) {
            return b().getClass().equals(hVar.b().getClass());
        }
        return false;
    }

    public final int hashCode() {
        long j4 = this.f3392a;
        long j5 = this.f3393b;
        return ((((b().getClass().hashCode() + (((((int) (j4 ^ (j4 >>> 32))) * 31) + ((int) (j5 ^ (j5 >>> 32)))) * 31)) * 31) + this.f3394d) * 31) + this.f3395e;
    }

    public final String toString() {
        return "\n" + h.class.getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + this.f3392a + " duration: " + this.f3393b + " interpolator: " + b().getClass() + " repeatCount: " + this.f3394d + " repeatMode: " + this.f3395e + "}\n";
    }
}
