package r;

import java.util.ArrayList;
import q.c;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class l extends p {

    /* renamed from: k, reason: collision with root package name */
    public static final int[] f3478k = new int[2];

    public l(q.d dVar) {
        super(dVar);
        this.f3493h.f3469e = 4;
        this.f3494i.f3469e = 5;
        this.f3492f = 0;
    }

    public static void m(int[] iArr, int i4, int i5, int i6, int i7, float f4, int i8) {
        int i9 = i5 - i4;
        int i10 = i7 - i6;
        if (i8 != -1) {
            if (i8 == 0) {
                iArr[0] = (int) ((i10 * f4) + 0.5f);
                iArr[1] = i10;
                return;
            } else {
                if (i8 != 1) {
                    return;
                }
                iArr[0] = i9;
                iArr[1] = (int) ((i9 * f4) + 0.5f);
                return;
            }
        }
        int i11 = (int) ((i10 * f4) + 0.5f);
        int i12 = (int) ((i9 / f4) + 0.5f);
        if (i11 <= i9) {
            iArr[0] = i11;
            iArr[1] = i10;
        } else if (i12 <= i10) {
            iArr[0] = i9;
            iArr[1] = i12;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x022d, code lost:
    
        if (r3 != 1) goto L126;
     */
    @Override // r.p, r.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(r.d r24) {
        /*
            Method dump skipped, instructions count: 863
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r.l.a(r.d):void");
    }

    @Override // r.p
    public final void d() {
        q.d dVar;
        q.d dVar2;
        q.d dVar3;
        q.c cVar;
        ArrayList arrayList;
        q.d dVar4;
        q.d dVar5 = this.f3489b;
        boolean z3 = dVar5.f3332a;
        g gVar = this.f3491e;
        if (z3) {
            gVar.d(dVar5.k());
        }
        boolean z4 = gVar.f3473j;
        f fVar = this.f3494i;
        f fVar2 = this.f3493h;
        if (!z4) {
            q.d dVar6 = this.f3489b;
            int i4 = dVar6.P[0];
            this.f3490d = i4;
            if (i4 != 3) {
                if (i4 == 4 && (((dVar4 = dVar6.Q) != null && dVar4.P[0] == 1) || dVar4.P[0] == 4)) {
                    int k4 = (dVar4.k() - this.f3489b.E.d()) - this.f3489b.G.d();
                    p.b(fVar2, dVar4.f3337d.f3493h, this.f3489b.E.d());
                    p.b(fVar, dVar4.f3337d.f3494i, -this.f3489b.G.d());
                    gVar.d(k4);
                    return;
                }
                if (i4 == 1) {
                    gVar.d(dVar6.k());
                }
            }
        } else if (this.f3490d == 4 && (((dVar2 = (dVar = this.f3489b).Q) != null && dVar2.P[0] == 1) || dVar2.P[0] == 4)) {
            p.b(fVar2, dVar2.f3337d.f3493h, dVar.E.d());
            p.b(fVar, dVar2.f3337d.f3494i, -this.f3489b.G.d());
            return;
        }
        if (gVar.f3473j) {
            q.d dVar7 = this.f3489b;
            if (dVar7.f3332a) {
                q.c[] cVarArr = dVar7.M;
                q.c cVar2 = cVarArr[0];
                q.c cVar3 = cVar2.f3322f;
                if (cVar3 != null && cVarArr[1].f3322f != null) {
                    if (dVar7.q()) {
                        fVar2.f3470f = this.f3489b.M[0].d();
                        cVar = this.f3489b.M[1];
                        fVar.f3470f = -cVar.d();
                        return;
                    }
                    f h4 = p.h(this.f3489b.M[0]);
                    if (h4 != null) {
                        p.b(fVar2, h4, this.f3489b.M[0].d());
                    }
                    f h5 = p.h(this.f3489b.M[1]);
                    if (h5 != null) {
                        p.b(fVar, h5, -this.f3489b.M[1].d());
                    }
                    fVar2.f3467b = true;
                    fVar.f3467b = true;
                    return;
                }
                if (cVar3 != null) {
                    f h6 = p.h(cVar2);
                    if (h6 == null) {
                        return;
                    } else {
                        p.b(fVar2, h6, this.f3489b.M[0].d());
                    }
                } else {
                    q.c cVar4 = cVarArr[1];
                    if (cVar4.f3322f != null) {
                        f h7 = p.h(cVar4);
                        if (h7 != null) {
                            p.b(fVar, h7, -this.f3489b.M[1].d());
                            p.b(fVar2, fVar, -gVar.g);
                            return;
                        }
                        return;
                    }
                    if ((dVar7 instanceof q.g) || dVar7.Q == null || dVar7.g(c.a.CENTER).f3322f != null) {
                        return;
                    }
                    q.d dVar8 = this.f3489b;
                    p.b(fVar2, dVar8.Q.f3337d.f3493h, dVar8.l());
                }
                p.b(fVar, fVar2, gVar.g);
                return;
            }
        }
        if (this.f3490d == 3) {
            q.d dVar9 = this.f3489b;
            int i5 = dVar9.f3354m;
            ArrayList arrayList2 = gVar.f3474k;
            ArrayList arrayList3 = gVar.f3475l;
            if (i5 == 2) {
                q.d dVar10 = dVar9.Q;
                if (dVar10 != null) {
                    g gVar2 = dVar10.f3339e.f3491e;
                    arrayList3.add(gVar2);
                    gVar2.f3474k.add(gVar);
                    gVar.f3467b = true;
                    arrayList2.add(fVar2);
                    arrayList2.add(fVar);
                }
            } else if (i5 == 3) {
                if (dVar9.f3355n == 3) {
                    fVar2.f3466a = this;
                    fVar.f3466a = this;
                    n nVar = dVar9.f3339e;
                    nVar.f3493h.f3466a = this;
                    nVar.f3494i.f3466a = this;
                    gVar.f3466a = this;
                    if (dVar9.r()) {
                        arrayList3.add(this.f3489b.f3339e.f3491e);
                        this.f3489b.f3339e.f3491e.f3474k.add(gVar);
                        n nVar2 = this.f3489b.f3339e;
                        nVar2.f3491e.f3466a = this;
                        arrayList3.add(nVar2.f3493h);
                        arrayList3.add(this.f3489b.f3339e.f3494i);
                        this.f3489b.f3339e.f3493h.f3474k.add(gVar);
                        arrayList = this.f3489b.f3339e.f3494i.f3474k;
                    } else if (this.f3489b.q()) {
                        this.f3489b.f3339e.f3491e.f3475l.add(gVar);
                        arrayList2.add(this.f3489b.f3339e.f3491e);
                    } else {
                        arrayList = this.f3489b.f3339e.f3491e.f3475l;
                    }
                } else {
                    g gVar3 = dVar9.f3339e.f3491e;
                    arrayList3.add(gVar3);
                    gVar3.f3474k.add(gVar);
                    this.f3489b.f3339e.f3493h.f3474k.add(gVar);
                    this.f3489b.f3339e.f3494i.f3474k.add(gVar);
                    gVar.f3467b = true;
                    arrayList2.add(fVar2);
                    arrayList2.add(fVar);
                    fVar2.f3475l.add(gVar);
                    arrayList = fVar.f3475l;
                }
                arrayList.add(gVar);
            }
        }
        q.d dVar11 = this.f3489b;
        q.c[] cVarArr2 = dVar11.M;
        q.c cVar5 = cVarArr2[0];
        q.c cVar6 = cVar5.f3322f;
        if (cVar6 != null && cVarArr2[1].f3322f != null) {
            if (dVar11.q()) {
                fVar2.f3470f = this.f3489b.M[0].d();
                cVar = this.f3489b.M[1];
                fVar.f3470f = -cVar.d();
                return;
            } else {
                f h8 = p.h(this.f3489b.M[0]);
                f h9 = p.h(this.f3489b.M[1]);
                h8.b(this);
                h9.b(this);
                this.f3495j = 4;
                return;
            }
        }
        if (cVar6 != null) {
            f h10 = p.h(cVar5);
            if (h10 == null) {
                return;
            } else {
                p.b(fVar2, h10, this.f3489b.M[0].d());
            }
        } else {
            q.c cVar7 = cVarArr2[1];
            if (cVar7.f3322f != null) {
                f h11 = p.h(cVar7);
                if (h11 != null) {
                    p.b(fVar, h11, -this.f3489b.M[1].d());
                    c(fVar2, fVar, -1, gVar);
                    return;
                }
                return;
            }
            if ((dVar11 instanceof q.g) || (dVar3 = dVar11.Q) == null) {
                return;
            } else {
                p.b(fVar2, dVar3.f3337d.f3493h, dVar11.l());
            }
        }
        c(fVar, fVar2, 1, gVar);
    }

    @Override // r.p
    public final void e() {
        f fVar = this.f3493h;
        if (fVar.f3473j) {
            this.f3489b.V = fVar.g;
        }
    }

    @Override // r.p
    public final void f() {
        this.c = null;
        this.f3493h.c();
        this.f3494i.c();
        this.f3491e.c();
        this.g = false;
    }

    @Override // r.p
    public final boolean k() {
        return this.f3490d != 3 || this.f3489b.f3354m == 0;
    }

    public final void n() {
        this.g = false;
        f fVar = this.f3493h;
        fVar.c();
        fVar.f3473j = false;
        f fVar2 = this.f3494i;
        fVar2.c();
        fVar2.f3473j = false;
        this.f3491e.f3473j = false;
    }

    public final String toString() {
        return "HorizontalRun " + this.f3489b.f3340e0;
    }
}
