package g0;

import java.util.Objects;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final Object f2512a;

    public d(Object obj) {
        this.f2512a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f2512a, ((d) obj).f2512a);
    }

    public final int hashCode() {
        Object obj = this.f2512a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.f2512a + "}";
    }
}
