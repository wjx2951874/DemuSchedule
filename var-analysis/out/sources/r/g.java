package r;

import java.util.Iterator;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class g extends f {

    /* renamed from: m, reason: collision with root package name */
    public int f3476m;

    public g(p pVar) {
        super(pVar);
        this.f3469e = pVar instanceof l ? 2 : 3;
    }

    @Override // r.f
    public final void d(int i4) {
        if (this.f3473j) {
            return;
        }
        this.f3473j = true;
        this.g = i4;
        Iterator it = this.f3474k.iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            dVar.a(dVar);
        }
    }
}
