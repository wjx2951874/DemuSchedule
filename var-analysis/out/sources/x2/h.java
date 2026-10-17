package x2;

import java.io.Serializable;
import x2.f;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class h implements f, Serializable {
    public static final h c = new h();

    @Override // x2.f
    public final <R> R fold(R r4, b3.c<? super R, ? super f.a, ? extends R> cVar) {
        return r4;
    }

    @Override // x2.f
    public final <E extends f.a> E get(f.b<E> bVar) {
        c3.b.e(bVar, "key");
        return null;
    }

    public final int hashCode() {
        return 0;
    }

    @Override // x2.f
    public final f minusKey(f.b<?> bVar) {
        c3.b.e(bVar, "key");
        return this;
    }

    public final String toString() {
        return "EmptyCoroutineContext";
    }
}
