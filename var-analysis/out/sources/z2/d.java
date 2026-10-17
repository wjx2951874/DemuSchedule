package z2;

import x2.f;
import x2.h;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public abstract class d extends a {
    public d(x2.d<Object> dVar) {
        super(dVar);
        if (dVar != null) {
            if (!(dVar.c() == h.c)) {
                throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext".toString());
            }
        }
    }

    @Override // x2.d
    public final f c() {
        return h.c;
    }
}
