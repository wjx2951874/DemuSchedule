package h2;

import android.animation.FloatEvaluator;
import android.animation.TypeEvaluator;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a implements TypeEvaluator<Float> {

    /* renamed from: a, reason: collision with root package name */
    public final FloatEvaluator f2603a = new FloatEvaluator();

    @Override // android.animation.TypeEvaluator
    public final Float evaluate(float f4, Float f5, Float f6) {
        float floatValue = this.f2603a.evaluate(f4, (Number) f5, (Number) f6).floatValue();
        if (floatValue < 0.1f) {
            floatValue = 0.0f;
        }
        return Float.valueOf(floatValue);
    }
}
