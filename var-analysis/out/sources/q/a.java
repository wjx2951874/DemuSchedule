package q;

import q.c;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a extends h {

    /* renamed from: o0, reason: collision with root package name */
    public int f3301o0 = 0;

    /* renamed from: p0, reason: collision with root package name */
    public boolean f3302p0 = true;
    public int q0 = 0;

    /* renamed from: r0, reason: collision with root package name */
    public boolean f3303r0 = false;

    public final boolean G() {
        int i4;
        c g;
        c g4;
        c g5;
        int i5;
        int i6;
        int i7 = 0;
        boolean z3 = true;
        while (true) {
            i4 = this.n0;
            if (i7 >= i4) {
                break;
            }
            d dVar = this.f3378m0[i7];
            if ((this.f3302p0 || dVar.c()) && ((((i5 = this.f3301o0) == 0 || i5 == 1) && !dVar.t()) || (((i6 = this.f3301o0) == 2 || i6 == 3) && !dVar.u()))) {
                z3 = false;
            }
            i7++;
        }
        if (!z3 || i4 <= 0) {
            return false;
        }
        int i8 = 0;
        boolean z4 = false;
        for (int i9 = 0; i9 < this.n0; i9++) {
            d dVar2 = this.f3378m0[i9];
            if (this.f3302p0 || dVar2.c()) {
                c.a aVar = c.a.BOTTOM;
                c.a aVar2 = c.a.TOP;
                c.a aVar3 = c.a.RIGHT;
                c.a aVar4 = c.a.LEFT;
                if (!z4) {
                    int i10 = this.f3301o0;
                    if (i10 == 0) {
                        g5 = dVar2.g(aVar4);
                    } else if (i10 == 1) {
                        g5 = dVar2.g(aVar3);
                    } else if (i10 == 2) {
                        g5 = dVar2.g(aVar2);
                    } else {
                        if (i10 == 3) {
                            g5 = dVar2.g(aVar);
                        }
                        z4 = true;
                    }
                    i8 = g5.c();
                    z4 = true;
                }
                int i11 = this.f3301o0;
                if (i11 == 0) {
                    g4 = dVar2.g(aVar4);
                } else {
                    if (i11 == 1) {
                        g = dVar2.g(aVar3);
                    } else if (i11 == 2) {
                        g4 = dVar2.g(aVar2);
                    } else if (i11 == 3) {
                        g = dVar2.g(aVar);
                    }
                    i8 = Math.max(i8, g.c());
                }
                i8 = Math.min(i8, g4.c());
            }
        }
        int i12 = i8 + this.q0;
        int i13 = this.f3301o0;
        if (i13 == 0 || i13 == 1) {
            x(i12, i12);
        } else {
            y(i12, i12);
        }
        this.f3303r0 = true;
        return true;
    }

    public final int H() {
        int i4 = this.f3301o0;
        if (i4 == 0 || i4 == 1) {
            return 0;
        }
        return (i4 == 2 || i4 == 3) ? 1 : -1;
    }

    @Override // q.d
    public final void b(p.d dVar, boolean z3) {
        boolean z4;
        p.h hVar;
        c cVar;
        int i4;
        int i5;
        p.h hVar2;
        int i6;
        c[] cVarArr = this.M;
        c cVar2 = this.E;
        cVarArr[0] = cVar2;
        int i7 = 2;
        c cVar3 = this.F;
        cVarArr[2] = cVar3;
        c cVar4 = this.G;
        cVarArr[1] = cVar4;
        c cVar5 = this.H;
        cVarArr[3] = cVar5;
        for (c cVar6 : cVarArr) {
            cVar6.f3324i = dVar.l(cVar6);
        }
        int i8 = this.f3301o0;
        if (i8 < 0 || i8 >= 4) {
            return;
        }
        c cVar7 = cVarArr[i8];
        if (!this.f3303r0) {
            G();
        }
        if (this.f3303r0) {
            this.f3303r0 = false;
            int i9 = this.f3301o0;
            if (i9 == 0 || i9 == 1) {
                dVar.d(cVar2.f3324i, this.V);
                hVar2 = cVar4.f3324i;
                i6 = this.V;
            } else {
                if (i9 != 2 && i9 != 3) {
                    return;
                }
                dVar.d(cVar3.f3324i, this.W);
                hVar2 = cVar5.f3324i;
                i6 = this.W;
            }
            dVar.d(hVar2, i6);
            return;
        }
        for (int i10 = 0; i10 < this.n0; i10++) {
            d dVar2 = this.f3378m0[i10];
            if ((this.f3302p0 || dVar2.c()) && ((((i5 = this.f3301o0) == 0 || i5 == 1) && dVar2.P[0] == 3 && dVar2.E.f3322f != null && dVar2.G.f3322f != null) || ((i5 == 2 || i5 == 3) && dVar2.P[1] == 3 && dVar2.F.f3322f != null && dVar2.H.f3322f != null))) {
                z4 = true;
                break;
            }
        }
        z4 = false;
        boolean z5 = cVar2.e() || cVar4.e();
        boolean z6 = cVar3.e() || cVar5.e();
        int i11 = !(!z4 && (((i4 = this.f3301o0) == 0 && z5) || ((i4 == 2 && z6) || ((i4 == 1 && z5) || (i4 == 3 && z6))))) ? 4 : 5;
        int i12 = 0;
        while (i12 < this.n0) {
            d dVar3 = this.f3378m0[i12];
            if (this.f3302p0 || dVar3.c()) {
                p.h l4 = dVar.l(dVar3.M[this.f3301o0]);
                int i13 = this.f3301o0;
                c cVar8 = dVar3.M[i13];
                cVar8.f3324i = l4;
                c cVar9 = cVar8.f3322f;
                int i14 = (cVar9 == null || cVar9.f3320d != this) ? 0 : cVar8.g + 0;
                if (i13 == 0 || i13 == i7) {
                    p.h hVar3 = cVar7.f3324i;
                    int i15 = this.q0 - i14;
                    p.b m4 = dVar.m();
                    p.h n4 = dVar.n();
                    n4.f3281d = 0;
                    m4.d(hVar3, l4, n4, i15);
                    dVar.c(m4);
                } else {
                    p.h hVar4 = cVar7.f3324i;
                    int i16 = this.q0 + i14;
                    p.b m5 = dVar.m();
                    p.h n5 = dVar.n();
                    n5.f3281d = 0;
                    m5.c(hVar4, l4, n5, i16);
                    dVar.c(m5);
                }
                dVar.e(cVar7.f3324i, l4, this.q0 + i14, i11);
            }
            i12++;
            i7 = 2;
        }
        int i17 = this.f3301o0;
        if (i17 == 0) {
            dVar.e(cVar4.f3324i, cVar2.f3324i, 0, 8);
            dVar.e(cVar2.f3324i, this.Q.G.f3324i, 0, 4);
            hVar = cVar2.f3324i;
            cVar = this.Q.E;
        } else if (i17 == 1) {
            dVar.e(cVar2.f3324i, cVar4.f3324i, 0, 8);
            dVar.e(cVar2.f3324i, this.Q.E.f3324i, 0, 4);
            hVar = cVar2.f3324i;
            cVar = this.Q.G;
        } else if (i17 == 2) {
            dVar.e(cVar5.f3324i, cVar3.f3324i, 0, 8);
            dVar.e(cVar3.f3324i, this.Q.H.f3324i, 0, 4);
            hVar = cVar3.f3324i;
            cVar = this.Q.F;
        } else {
            if (i17 != 3) {
                return;
            }
            dVar.e(cVar3.f3324i, cVar5.f3324i, 0, 8);
            dVar.e(cVar3.f3324i, this.Q.F.f3324i, 0, 4);
            hVar = cVar3.f3324i;
            cVar = this.Q.H;
        }
        dVar.e(hVar, cVar.f3324i, 0, 0);
    }

    @Override // q.d
    public final boolean c() {
        return true;
    }

    @Override // q.d
    public final boolean t() {
        return this.f3303r0;
    }

    @Override // q.d
    public final String toString() {
        String str = "[Barrier] " + this.f3340e0 + " {";
        for (int i4 = 0; i4 < this.n0; i4++) {
            d dVar = this.f3378m0[i4];
            if (i4 > 0) {
                str = p.g.a(str, ", ");
            }
            str = str + dVar.f3340e0;
        }
        return p.g.a(str, "}");
    }

    @Override // q.d
    public final boolean u() {
        return this.f3303r0;
    }
}
