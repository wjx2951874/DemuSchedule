package r;

import java.util.ArrayList;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class n extends p {

    /* renamed from: k, reason: collision with root package name */
    public final f f3481k;

    /* renamed from: l, reason: collision with root package name */
    public a f3482l;

    public n(q.d dVar) {
        super(dVar);
        f fVar = new f(this);
        this.f3481k = fVar;
        this.f3482l = null;
        this.f3493h.f3469e = 6;
        this.f3494i.f3469e = 7;
        fVar.f3469e = 8;
        this.f3492f = 1;
    }

    @Override // r.p, r.d
    public final void a(d dVar) {
        float f4;
        int i4;
        if (p.g.b(this.f3495j) == 3) {
            q.d dVar2 = this.f3489b;
            l(dVar2.F, dVar2.H, 1);
            return;
        }
        g gVar = this.f3491e;
        if (gVar.c && !gVar.f3473j && this.f3490d == 3) {
            q.d dVar3 = this.f3489b;
            int i5 = dVar3.f3355n;
            if (i5 == 2) {
                q.d dVar4 = dVar3.Q;
                if (dVar4 != null) {
                    if (dVar4.f3339e.f3491e.f3473j) {
                        f4 = r5.g * dVar3.f3360u;
                        i4 = (int) (f4 + 0.5f);
                    }
                }
            } else if (i5 == 3) {
                if (dVar3.f3337d.f3491e.f3473j) {
                    int i6 = dVar3.U;
                    if (i6 != -1) {
                        if (i6 == 0) {
                            f4 = r5.g * dVar3.T;
                            i4 = (int) (f4 + 0.5f);
                        } else if (i6 != 1) {
                            i4 = 0;
                        }
                    }
                    f4 = r5.g / dVar3.T;
                    i4 = (int) (f4 + 0.5f);
                }
            }
            gVar.d(i4);
        }
        f fVar = this.f3493h;
        if (fVar.c) {
            f fVar2 = this.f3494i;
            if (fVar2.c) {
                if (fVar.f3473j && fVar2.f3473j && gVar.f3473j) {
                    return;
                }
                boolean z3 = gVar.f3473j;
                ArrayList arrayList = fVar.f3475l;
                ArrayList arrayList2 = fVar2.f3475l;
                if (!z3 && this.f3490d == 3) {
                    q.d dVar5 = this.f3489b;
                    if (dVar5.f3354m == 0 && !dVar5.r()) {
                        f fVar3 = (f) arrayList.get(0);
                        f fVar4 = (f) arrayList2.get(0);
                        int i7 = fVar3.g + fVar.f3470f;
                        int i8 = fVar4.g + fVar2.f3470f;
                        fVar.d(i7);
                        fVar2.d(i8);
                        gVar.d(i8 - i7);
                        return;
                    }
                }
                if (!gVar.f3473j && this.f3490d == 3 && this.f3488a == 1 && arrayList.size() > 0 && arrayList2.size() > 0) {
                    f fVar5 = (f) arrayList.get(0);
                    int i9 = (((f) arrayList2.get(0)).g + fVar2.f3470f) - (fVar5.g + fVar.f3470f);
                    int i10 = gVar.f3476m;
                    if (i9 < i10) {
                        gVar.d(i9);
                    } else {
                        gVar.d(i10);
                    }
                }
                if (gVar.f3473j && arrayList.size() > 0 && arrayList2.size() > 0) {
                    f fVar6 = (f) arrayList.get(0);
                    f fVar7 = (f) arrayList2.get(0);
                    int i11 = fVar6.g;
                    int i12 = fVar.f3470f + i11;
                    int i13 = fVar7.g;
                    int i14 = fVar2.f3470f + i13;
                    float f5 = this.f3489b.f3335b0;
                    if (fVar6 == fVar7) {
                        f5 = 0.5f;
                    } else {
                        i11 = i12;
                        i13 = i14;
                    }
                    fVar.d((int) ((((i13 - i11) - gVar.g) * f5) + i11 + 0.5f));
                    fVar2.d(fVar.g + gVar.g);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x02b6, code lost:
    
        c(r7, r3, 1, r15.f3482l);
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x028e, code lost:
    
        if (r0.f3490d == 3) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0307, code lost:
    
        r0.f3491e.f3474k.add(r2);
        r10.add(r15.f3489b.f3337d.f3491e);
        r2.f3466a = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x02b4, code lost:
    
        if (r15.f3489b.f3364z != false) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0305, code lost:
    
        if (r0.f3490d == 3) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0257, code lost:
    
        if (r15.f3489b.f3364z != false) goto L129;
     */
    @Override // r.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d() {
        /*
            Method dump skipped, instructions count: 802
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r.n.d():void");
    }

    @Override // r.p
    public final void e() {
        f fVar = this.f3493h;
        if (fVar.f3473j) {
            this.f3489b.W = fVar.g;
        }
    }

    @Override // r.p
    public final void f() {
        this.c = null;
        this.f3493h.c();
        this.f3494i.c();
        this.f3481k.c();
        this.f3491e.c();
        this.g = false;
    }

    @Override // r.p
    public final boolean k() {
        return this.f3490d != 3 || this.f3489b.f3355n == 0;
    }

    public final void m() {
        this.g = false;
        f fVar = this.f3493h;
        fVar.c();
        fVar.f3473j = false;
        f fVar2 = this.f3494i;
        fVar2.c();
        fVar2.f3473j = false;
        f fVar3 = this.f3481k;
        fVar3.c();
        fVar3.f3473j = false;
        this.f3491e.f3473j = false;
    }

    public final String toString() {
        return "VerticalRun " + this.f3489b.f3340e0;
    }
}
