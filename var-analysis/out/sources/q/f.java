package q;

import com.xiaomi.xms.wearable.node.DataSubscribeResult;
import java.util.ArrayList;
import q.c;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class f extends d {

    /* renamed from: m0, reason: collision with root package name */
    public float f3374m0 = -1.0f;
    public int n0 = -1;

    /* renamed from: o0, reason: collision with root package name */
    public int f3375o0 = -1;

    /* renamed from: p0, reason: collision with root package name */
    public c f3376p0 = this.F;
    public int q0 = 0;

    /* renamed from: r0, reason: collision with root package name */
    public boolean f3377r0;

    public f() {
        this.N.clear();
        this.N.add(this.f3376p0);
        int length = this.M.length;
        for (int i4 = 0; i4 < length; i4++) {
            this.M[i4] = this.f3376p0;
        }
    }

    @Override // q.d
    public final void E(p.d dVar, boolean z3) {
        if (this.Q == null) {
            return;
        }
        c cVar = this.f3376p0;
        dVar.getClass();
        int o = p.d.o(cVar);
        if (this.q0 == 1) {
            this.V = o;
            this.W = 0;
            z(this.Q.i());
            C(0);
            return;
        }
        this.V = 0;
        this.W = o;
        C(this.Q.k());
        z(0);
    }

    public final void F(int i4) {
        if (this.q0 == i4) {
            return;
        }
        this.q0 = i4;
        ArrayList<c> arrayList = this.N;
        arrayList.clear();
        this.f3376p0 = this.q0 == 1 ? this.E : this.F;
        arrayList.add(this.f3376p0);
        c[] cVarArr = this.M;
        int length = cVarArr.length;
        for (int i5 = 0; i5 < length; i5++) {
            cVarArr[i5] = this.f3376p0;
        }
    }

    @Override // q.d
    public final void b(p.d dVar, boolean z3) {
        e eVar = (e) this.Q;
        if (eVar == null) {
            return;
        }
        Object g = eVar.g(c.a.LEFT);
        Object g4 = eVar.g(c.a.RIGHT);
        d dVar2 = this.Q;
        boolean z4 = dVar2 != null && dVar2.P[0] == 2;
        if (this.q0 == 0) {
            g = eVar.g(c.a.TOP);
            g4 = eVar.g(c.a.BOTTOM);
            d dVar3 = this.Q;
            z4 = dVar3 != null && dVar3.P[1] == 2;
        }
        if (this.f3377r0) {
            c cVar = this.f3376p0;
            if (cVar.c) {
                p.h l4 = dVar.l(cVar);
                dVar.d(l4, this.f3376p0.c());
                if (this.n0 != -1) {
                    if (z4) {
                        dVar.f(dVar.l(g4), l4, 0, 5);
                    }
                } else if (this.f3375o0 != -1 && z4) {
                    p.h l5 = dVar.l(g4);
                    dVar.f(l4, dVar.l(g), 0, 5);
                    dVar.f(l5, l4, 0, 5);
                }
                this.f3377r0 = false;
                return;
            }
        }
        if (this.n0 != -1) {
            p.h l6 = dVar.l(this.f3376p0);
            dVar.e(l6, dVar.l(g), this.n0, 8);
            if (z4) {
                dVar.f(dVar.l(g4), l6, 0, 5);
                return;
            }
            return;
        }
        if (this.f3375o0 != -1) {
            p.h l7 = dVar.l(this.f3376p0);
            p.h l8 = dVar.l(g4);
            dVar.e(l7, l8, -this.f3375o0, 8);
            if (z4) {
                dVar.f(l7, dVar.l(g), 0, 5);
                dVar.f(l8, l7, 0, 5);
                return;
            }
            return;
        }
        if (this.f3374m0 != -1.0f) {
            p.h l9 = dVar.l(this.f3376p0);
            p.h l10 = dVar.l(g4);
            float f4 = this.f3374m0;
            p.b m4 = dVar.m();
            m4.f3254d.f(l9, -1.0f);
            m4.f3254d.f(l10, f4);
            dVar.c(m4);
        }
    }

    @Override // q.d
    public final boolean c() {
        return true;
    }

    @Override // q.d
    public final c g(c.a aVar) {
        switch (aVar.ordinal()) {
            case 0:
            case 5:
            case 6:
            case 7:
            case 8:
                return null;
            case 1:
            case 3:
                if (this.q0 == 1) {
                    return this.f3376p0;
                }
                break;
            case 2:
            case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                if (this.q0 == 0) {
                    return this.f3376p0;
                }
                break;
        }
        throw new AssertionError(aVar.name());
    }

    @Override // q.d
    public final boolean t() {
        return this.f3377r0;
    }

    @Override // q.d
    public final boolean u() {
        return this.f3377r0;
    }
}
