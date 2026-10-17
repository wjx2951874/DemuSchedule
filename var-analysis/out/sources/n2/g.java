package n2;

import android.graphics.RectF;
import java.util.Arrays;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class g implements c {

    /* renamed from: a, reason: collision with root package name */
    public final float f3119a;

    public g(float f4) {
        this.f3119a = f4;
    }

    @Override // n2.c
    public final float a(RectF rectF) {
        return rectF.height() * this.f3119a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && this.f3119a == ((g) obj).f3119a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f3119a)});
    }
}
