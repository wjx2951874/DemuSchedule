package n2;

import android.graphics.RectF;
import java.util.Arrays;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a implements c {

    /* renamed from: a, reason: collision with root package name */
    public final float f3079a;

    public a(float f4) {
        this.f3079a = f4;
    }

    @Override // n2.c
    public final float a(RectF rectF) {
        return this.f3079a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f3079a == ((a) obj).f3079a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f3079a)});
    }
}
