package r;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class k extends p {
    public k(q.d dVar) {
        super(dVar);
    }

    @Override // r.p, r.d
    public final void a(d dVar) {
        q.a aVar = (q.a) this.f3489b;
        int i4 = aVar.f3301o0;
        f fVar = this.f3493h;
        Iterator it = fVar.f3475l.iterator();
        int i5 = 0;
        int i6 = -1;
        while (it.hasNext()) {
            int i7 = ((f) it.next()).g;
            if (i6 == -1 || i7 < i6) {
                i6 = i7;
            }
            if (i5 < i7) {
                i5 = i7;
            }
        }
        if (i4 == 0 || i4 == 2) {
            fVar.d(i6 + aVar.q0);
        } else {
            fVar.d(i5 + aVar.q0);
        }
    }

    @Override // r.p
    public final void d() {
        p pVar;
        q.d dVar = this.f3489b;
        if (dVar instanceof q.a) {
            f fVar = this.f3493h;
            fVar.f3467b = true;
            q.a aVar = (q.a) dVar;
            int i4 = aVar.f3301o0;
            boolean z3 = aVar.f3302p0;
            ArrayList arrayList = fVar.f3475l;
            int i5 = 0;
            if (i4 == 0) {
                fVar.f3469e = 4;
                while (i5 < aVar.n0) {
                    q.d dVar2 = aVar.f3378m0[i5];
                    if (z3 || dVar2.f3338d0 != 8) {
                        f fVar2 = dVar2.f3337d.f3493h;
                        fVar2.f3474k.add(fVar);
                        arrayList.add(fVar2);
                    }
                    i5++;
                }
            } else {
                if (i4 != 1) {
                    if (i4 == 2) {
                        fVar.f3469e = 6;
                        while (i5 < aVar.n0) {
                            q.d dVar3 = aVar.f3378m0[i5];
                            if (z3 || dVar3.f3338d0 != 8) {
                                f fVar3 = dVar3.f3339e.f3493h;
                                fVar3.f3474k.add(fVar);
                                arrayList.add(fVar3);
                            }
                            i5++;
                        }
                    } else {
                        if (i4 != 3) {
                            return;
                        }
                        fVar.f3469e = 7;
                        while (i5 < aVar.n0) {
                            q.d dVar4 = aVar.f3378m0[i5];
                            if (z3 || dVar4.f3338d0 != 8) {
                                f fVar4 = dVar4.f3339e.f3494i;
                                fVar4.f3474k.add(fVar);
                                arrayList.add(fVar4);
                            }
                            i5++;
                        }
                    }
                    m(this.f3489b.f3339e.f3493h);
                    pVar = this.f3489b.f3339e;
                    m(pVar.f3494i);
                }
                fVar.f3469e = 5;
                while (i5 < aVar.n0) {
                    q.d dVar5 = aVar.f3378m0[i5];
                    if (z3 || dVar5.f3338d0 != 8) {
                        f fVar5 = dVar5.f3337d.f3494i;
                        fVar5.f3474k.add(fVar);
                        arrayList.add(fVar5);
                    }
                    i5++;
                }
            }
            m(this.f3489b.f3337d.f3493h);
            pVar = this.f3489b.f3337d;
            m(pVar.f3494i);
        }
    }

    @Override // r.p
    public final void e() {
        q.d dVar = this.f3489b;
        if (dVar instanceof q.a) {
            int i4 = ((q.a) dVar).f3301o0;
            f fVar = this.f3493h;
            if (i4 == 0 || i4 == 1) {
                dVar.V = fVar.g;
            } else {
                dVar.W = fVar.g;
            }
        }
    }

    @Override // r.p
    public final void f() {
        this.c = null;
        this.f3493h.c();
    }

    @Override // r.p
    public final boolean k() {
        return false;
    }

    public final void m(f fVar) {
        f fVar2 = this.f3493h;
        fVar2.f3474k.add(fVar);
        fVar.f3475l.add(fVar2);
    }
}
