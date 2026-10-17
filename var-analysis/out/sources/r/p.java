package r;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public abstract class p implements d {

    /* renamed from: a, reason: collision with root package name */
    public int f3488a;

    /* renamed from: b, reason: collision with root package name */
    public q.d f3489b;
    public m c;

    /* renamed from: d, reason: collision with root package name */
    public int f3490d;

    /* renamed from: e, reason: collision with root package name */
    public final g f3491e = new g(this);

    /* renamed from: f, reason: collision with root package name */
    public int f3492f = 0;
    public boolean g = false;

    /* renamed from: h, reason: collision with root package name */
    public final f f3493h = new f(this);

    /* renamed from: i, reason: collision with root package name */
    public final f f3494i = new f(this);

    /* renamed from: j, reason: collision with root package name */
    public int f3495j = 1;

    public p(q.d dVar) {
        this.f3489b = dVar;
    }

    public static void b(f fVar, f fVar2, int i4) {
        fVar.f3475l.add(fVar2);
        fVar.f3470f = i4;
        fVar2.f3474k.add(fVar);
    }

    public static f h(q.c cVar) {
        p pVar;
        p pVar2;
        q.c cVar2 = cVar.f3322f;
        if (cVar2 == null) {
            return null;
        }
        int ordinal = cVar2.f3321e.ordinal();
        q.d dVar = cVar2.f3320d;
        if (ordinal == 1) {
            pVar = dVar.f3337d;
        } else {
            if (ordinal != 2) {
                if (ordinal == 3) {
                    pVar2 = dVar.f3337d;
                } else {
                    if (ordinal != 4) {
                        if (ordinal != 5) {
                            return null;
                        }
                        return dVar.f3339e.f3481k;
                    }
                    pVar2 = dVar.f3339e;
                }
                return pVar2.f3494i;
            }
            pVar = dVar.f3339e;
        }
        return pVar.f3493h;
    }

    public static f i(q.c cVar, int i4) {
        q.c cVar2 = cVar.f3322f;
        if (cVar2 == null) {
            return null;
        }
        q.d dVar = cVar2.f3320d;
        p pVar = i4 == 0 ? dVar.f3337d : dVar.f3339e;
        int ordinal = cVar2.f3321e.ordinal();
        if (ordinal == 1 || ordinal == 2) {
            return pVar.f3493h;
        }
        if (ordinal == 3 || ordinal == 4) {
            return pVar.f3494i;
        }
        return null;
    }

    @Override // r.d
    public void a(d dVar) {
    }

    public final void c(f fVar, f fVar2, int i4, g gVar) {
        fVar.f3475l.add(fVar2);
        fVar.f3475l.add(this.f3491e);
        fVar.f3471h = i4;
        fVar.f3472i = gVar;
        fVar2.f3474k.add(fVar);
        gVar.f3474k.add(fVar);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public final int g(int i4, int i5) {
        int max;
        if (i5 == 0) {
            q.d dVar = this.f3489b;
            int i6 = dVar.f3357q;
            max = Math.max(dVar.f3356p, i4);
            if (i6 > 0) {
                max = Math.min(i6, i4);
            }
            if (max == i4) {
                return i4;
            }
        } else {
            q.d dVar2 = this.f3489b;
            int i7 = dVar2.t;
            max = Math.max(dVar2.f3359s, i4);
            if (i7 > 0) {
                max = Math.min(i7, i4);
            }
            if (max == i4) {
                return i4;
            }
        }
        return max;
    }

    public long j() {
        if (this.f3491e.f3473j) {
            return r0.g;
        }
        return 0L;
    }

    public abstract boolean k();

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0051, code lost:
    
        if (r9.f3488a == 3) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l(q.c r12, q.c r13, int r14) {
        /*
            Method dump skipped, instructions count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r.p.l(q.c, q.c, int):void");
    }
}
