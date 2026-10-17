package u2;

import java.io.Serializable;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b<A, B> implements Serializable {
    public final A c;

    /* renamed from: d, reason: collision with root package name */
    public final B f3705d;

    public b(A a4, B b4) {
        this.c = a4;
        this.f3705d = b4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return c3.b.a(this.c, bVar.c) && c3.b.a(this.f3705d, bVar.f3705d);
    }

    public final int hashCode() {
        A a4 = this.c;
        int hashCode = (a4 == null ? 0 : a4.hashCode()) * 31;
        B b4 = this.f3705d;
        return hashCode + (b4 != null ? b4.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.c + ", " + this.f3705d + ')';
    }
}
