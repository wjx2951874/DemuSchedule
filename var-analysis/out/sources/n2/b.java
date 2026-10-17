package n2;

import android.graphics.RectF;
import java.util.Arrays;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b implements c {

    /* renamed from: a, reason: collision with root package name */
    public final c f3080a;

    /* renamed from: b, reason: collision with root package name */
    public final float f3081b;

    public b(float f4, c cVar) {
        while (cVar instanceof b) {
            cVar = ((b) cVar).f3080a;
            f4 += ((b) cVar).f3081b;
        }
        this.f3080a = cVar;
        this.f3081b = f4;
    }

    @Override // n2.c
    public final float a(RectF rectF) {
        return Math.max(0.0f, this.f3080a.a(rectF) + this.f3081b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f3080a.equals(bVar.f3080a) && this.f3081b == bVar.f3081b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3080a, Float.valueOf(this.f3081b)});
    }
}
