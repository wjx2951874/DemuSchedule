package x2;

import x2.e;
import x2.f;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class g extends c3.c implements b3.c<f, f.a, f> {
    public static final g c = new g();

    public g() {
        super(2);
    }

    @Override // b3.c
    public final f b(f fVar, f.a aVar) {
        c cVar;
        f fVar2 = fVar;
        f.a aVar2 = aVar;
        c3.b.e(fVar2, "acc");
        c3.b.e(aVar2, "element");
        f minusKey = fVar2.minusKey(aVar2.getKey());
        h hVar = h.c;
        if (minusKey == hVar) {
            return aVar2;
        }
        int i4 = e.f3891b;
        e.a aVar3 = e.a.c;
        e eVar = (e) minusKey.get(aVar3);
        if (eVar == null) {
            cVar = new c(aVar2, minusKey);
        } else {
            f minusKey2 = minusKey.minusKey(aVar3);
            if (minusKey2 == hVar) {
                return new c(eVar, aVar2);
            }
            cVar = new c(eVar, new c(aVar2, minusKey2));
        }
        return cVar;
    }
}
