package r;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class j extends p {
    public j(q.d dVar) {
        super(dVar);
        dVar.f3337d.f();
        dVar.f3339e.f();
        this.f3492f = ((q.f) dVar).q0;
    }

    @Override // r.p, r.d
    public final void a(d dVar) {
        f fVar = this.f3493h;
        if (fVar.c && !fVar.f3473j) {
            fVar.d((int) ((((f) fVar.f3475l.get(0)).g * ((q.f) this.f3489b).f3374m0) + 0.5f));
        }
    }

    @Override // r.p
    public final void d() {
        p pVar;
        q.d dVar = this.f3489b;
        q.f fVar = (q.f) dVar;
        int i4 = fVar.n0;
        int i5 = fVar.f3375o0;
        int i6 = fVar.q0;
        f fVar2 = this.f3493h;
        if (i6 == 1) {
            if (i4 != -1) {
                fVar2.f3475l.add(dVar.Q.f3337d.f3493h);
                this.f3489b.Q.f3337d.f3493h.f3474k.add(fVar2);
                fVar2.f3470f = i4;
            } else if (i5 != -1) {
                fVar2.f3475l.add(dVar.Q.f3337d.f3494i);
                this.f3489b.Q.f3337d.f3494i.f3474k.add(fVar2);
                fVar2.f3470f = -i5;
            } else {
                fVar2.f3467b = true;
                fVar2.f3475l.add(dVar.Q.f3337d.f3494i);
                this.f3489b.Q.f3337d.f3494i.f3474k.add(fVar2);
            }
            m(this.f3489b.f3337d.f3493h);
            pVar = this.f3489b.f3337d;
        } else {
            if (i4 != -1) {
                fVar2.f3475l.add(dVar.Q.f3339e.f3493h);
                this.f3489b.Q.f3339e.f3493h.f3474k.add(fVar2);
                fVar2.f3470f = i4;
            } else if (i5 != -1) {
                fVar2.f3475l.add(dVar.Q.f3339e.f3494i);
                this.f3489b.Q.f3339e.f3494i.f3474k.add(fVar2);
                fVar2.f3470f = -i5;
            } else {
                fVar2.f3467b = true;
                fVar2.f3475l.add(dVar.Q.f3339e.f3494i);
                this.f3489b.Q.f3339e.f3494i.f3474k.add(fVar2);
            }
            m(this.f3489b.f3339e.f3493h);
            pVar = this.f3489b.f3339e;
        }
        m(pVar.f3494i);
    }

    @Override // r.p
    public final void e() {
        q.d dVar = this.f3489b;
        int i4 = ((q.f) dVar).q0;
        f fVar = this.f3493h;
        if (i4 == 1) {
            dVar.V = fVar.g;
        } else {
            dVar.W = fVar.g;
        }
    }

    @Override // r.p
    public final void f() {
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
