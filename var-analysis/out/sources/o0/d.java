package o0;

import android.view.animation.Interpolator;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public abstract class d implements Interpolator {

    /* renamed from: a, reason: collision with root package name */
    public final float[] f3225a;

    /* renamed from: b, reason: collision with root package name */
    public final float f3226b;

    public d(float[] fArr) {
        this.f3225a = fArr;
        this.f3226b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f4) {
        if (f4 >= 1.0f) {
            return 1.0f;
        }
        if (f4 <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f3225a;
        int min = Math.min((int) ((fArr.length - 1) * f4), fArr.length - 2);
        float f5 = this.f3226b;
        float f6 = (f4 - (min * f5)) / f5;
        float f7 = fArr[min];
        return ((fArr[min + 1] - f7) * f6) + f7;
    }
}
