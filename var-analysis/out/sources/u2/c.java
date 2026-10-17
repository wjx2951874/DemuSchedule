package u2;

import java.io.Serializable;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class c<T> implements Serializable {

    public static final class a implements Serializable {
        public final Throwable c;

        public a(Throwable th) {
            this.c = th;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                if (c3.b.a(this.c, ((a) obj).c)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return this.c.hashCode();
        }

        public final String toString() {
            return "Failure(" + this.c + ')';
        }
    }

    public static final Throwable a(Object obj) {
        if (obj instanceof a) {
            return ((a) obj).c;
        }
        return null;
    }
}
