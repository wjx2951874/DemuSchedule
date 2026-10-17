package q;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.navigation.s;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import r.b;
import r.p;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class e extends j {
    public int s0;

    /* renamed from: t0, reason: collision with root package name */
    public int f3368t0;
    public final r.b n0 = new r.b(this);

    /* renamed from: o0, reason: collision with root package name */
    public final r.e f3365o0 = new r.e(this);

    /* renamed from: p0, reason: collision with root package name */
    public b.InterfaceC0062b f3366p0 = null;
    public boolean q0 = false;

    /* renamed from: r0, reason: collision with root package name */
    public final p.d f3367r0 = new p.d();

    /* renamed from: u0, reason: collision with root package name */
    public int f3369u0 = 0;

    /* renamed from: v0, reason: collision with root package name */
    public int f3370v0 = 0;

    /* renamed from: w0, reason: collision with root package name */
    public b[] f3371w0 = new b[4];

    /* renamed from: x0, reason: collision with root package name */
    public b[] f3372x0 = new b[4];

    /* renamed from: y0, reason: collision with root package name */
    public int f3373y0 = 257;
    public boolean z0 = false;
    public boolean A0 = false;
    public WeakReference<c> B0 = null;
    public WeakReference<c> C0 = null;
    public WeakReference<c> D0 = null;
    public WeakReference<c> E0 = null;
    public final b.a F0 = new b.a();

    public static void K(d dVar, b.InterfaceC0062b interfaceC0062b, b.a aVar) {
        int i4;
        int i5;
        if (interfaceC0062b == null) {
            return;
        }
        int[] iArr = dVar.P;
        aVar.f3450a = iArr[0];
        aVar.f3451b = iArr[1];
        aVar.c = dVar.k();
        aVar.f3452d = dVar.i();
        aVar.f3456i = false;
        aVar.f3457j = 0;
        boolean z3 = aVar.f3450a == 3;
        boolean z4 = aVar.f3451b == 3;
        boolean z5 = z3 && dVar.T > 0.0f;
        boolean z6 = z4 && dVar.T > 0.0f;
        if (z3 && dVar.n(0) && dVar.f3354m == 0 && !z5) {
            aVar.f3450a = 2;
            if (z4 && dVar.f3355n == 0) {
                aVar.f3450a = 1;
            }
            z3 = false;
        }
        if (z4 && dVar.n(1) && dVar.f3355n == 0 && !z6) {
            aVar.f3451b = 2;
            if (z3 && dVar.f3354m == 0) {
                aVar.f3451b = 1;
            }
            z4 = false;
        }
        if (dVar.t()) {
            aVar.f3450a = 1;
            z3 = false;
        }
        if (dVar.u()) {
            aVar.f3451b = 1;
            z4 = false;
        }
        int[] iArr2 = dVar.o;
        if (z5) {
            if (iArr2[0] == 4) {
                aVar.f3450a = 1;
            } else if (!z4) {
                if (aVar.f3451b == 1) {
                    i5 = aVar.f3452d;
                } else {
                    aVar.f3450a = 2;
                    ((ConstraintLayout.b) interfaceC0062b).b(dVar, aVar);
                    i5 = aVar.f3454f;
                }
                aVar.f3450a = 1;
                int i6 = dVar.U;
                aVar.c = (int) ((i6 == 0 || i6 == -1) ? dVar.T * i5 : dVar.T / i5);
            }
        }
        if (z6) {
            if (iArr2[1] == 4) {
                aVar.f3451b = 1;
            } else if (!z3) {
                if (aVar.f3450a == 1) {
                    i4 = aVar.c;
                } else {
                    aVar.f3451b = 2;
                    ((ConstraintLayout.b) interfaceC0062b).b(dVar, aVar);
                    i4 = aVar.f3453e;
                }
                aVar.f3451b = 1;
                int i7 = dVar.U;
                aVar.f3452d = (int) ((i7 == 0 || i7 == -1) ? i4 / dVar.T : i4 * dVar.T);
            }
        }
        ((ConstraintLayout.b) interfaceC0062b).b(dVar, aVar);
        dVar.C(aVar.f3453e);
        dVar.z(aVar.f3454f);
        dVar.f3364z = aVar.f3455h;
        int i8 = aVar.g;
        dVar.X = i8;
        dVar.f3364z = i8 > 0;
        aVar.f3457j = 0;
    }

    @Override // q.d
    public final void D(boolean z3, boolean z4) {
        super.D(z3, z4);
        int size = this.f3379m0.size();
        for (int i4 = 0; i4 < size; i4++) {
            this.f3379m0.get(i4).D(z3, z4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0651  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x068e  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x06a4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:229:0x06b2  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x06c3  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x06e0  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x07cd  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x080b  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0884  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x08a2  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x08af  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x08dd  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x08aa  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x088f  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x07f5  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x08eb  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0667  */
    /* JADX WARN: Removed duplicated region for block: B:600:0x05fa  */
    /* JADX WARN: Removed duplicated region for block: B:618:0x0626 A[ADDED_TO_REGION] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [boolean] */
    @Override // q.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void F() {
        /*
            Method dump skipped, instructions count: 2295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q.e.F():void");
    }

    public final void G(d dVar, int i4) {
        if (i4 == 0) {
            int i5 = this.f3369u0 + 1;
            b[] bVarArr = this.f3372x0;
            if (i5 >= bVarArr.length) {
                this.f3372x0 = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
            }
            b[] bVarArr2 = this.f3372x0;
            int i6 = this.f3369u0;
            bVarArr2[i6] = new b(dVar, 0, this.q0);
            this.f3369u0 = i6 + 1;
            return;
        }
        if (i4 == 1) {
            int i7 = this.f3370v0 + 1;
            b[] bVarArr3 = this.f3371w0;
            if (i7 >= bVarArr3.length) {
                this.f3371w0 = (b[]) Arrays.copyOf(bVarArr3, bVarArr3.length * 2);
            }
            b[] bVarArr4 = this.f3371w0;
            int i8 = this.f3370v0;
            bVarArr4[i8] = new b(dVar, 1, this.q0);
            this.f3370v0 = i8 + 1;
        }
    }

    public final void H(p.d dVar) {
        boolean L = L(64);
        b(dVar, L);
        int size = this.f3379m0.size();
        boolean z3 = false;
        for (int i4 = 0; i4 < size; i4++) {
            d dVar2 = this.f3379m0.get(i4);
            boolean[] zArr = dVar2.O;
            zArr[0] = false;
            zArr[1] = false;
            if (dVar2 instanceof a) {
                z3 = true;
            }
        }
        if (z3) {
            for (int i5 = 0; i5 < size; i5++) {
                d dVar3 = this.f3379m0.get(i5);
                if (dVar3 instanceof a) {
                    a aVar = (a) dVar3;
                    for (int i6 = 0; i6 < aVar.n0; i6++) {
                        d dVar4 = aVar.f3378m0[i6];
                        int i7 = aVar.f3301o0;
                        if (i7 == 0 || i7 == 1) {
                            dVar4.O[0] = true;
                        } else if (i7 == 2 || i7 == 3) {
                            dVar4.O[1] = true;
                        }
                    }
                }
            }
        }
        for (int i8 = 0; i8 < size; i8++) {
            d dVar5 = this.f3379m0.get(i8);
            dVar5.getClass();
            if ((dVar5 instanceof i) || (dVar5 instanceof f)) {
                dVar5.b(dVar, L);
            }
        }
        if (p.d.f3259p) {
            HashSet<d> hashSet = new HashSet<>();
            for (int i9 = 0; i9 < size; i9++) {
                d dVar6 = this.f3379m0.get(i9);
                dVar6.getClass();
                if (!((dVar6 instanceof i) || (dVar6 instanceof f))) {
                    hashSet.add(dVar6);
                }
            }
            a(this, dVar, hashSet, this.P[0] == 2 ? 0 : 1, false);
            Iterator<d> it = hashSet.iterator();
            while (it.hasNext()) {
                d next = it.next();
                s.m(this, dVar, next);
                next.b(dVar, L);
            }
        } else {
            for (int i10 = 0; i10 < size; i10++) {
                d dVar7 = this.f3379m0.get(i10);
                if (dVar7 instanceof e) {
                    int[] iArr = dVar7.P;
                    int i11 = iArr[0];
                    int i12 = iArr[1];
                    if (i11 == 2) {
                        dVar7.A(1);
                    }
                    if (i12 == 2) {
                        dVar7.B(1);
                    }
                    dVar7.b(dVar, L);
                    if (i11 == 2) {
                        dVar7.A(i11);
                    }
                    if (i12 == 2) {
                        dVar7.B(i12);
                    }
                } else {
                    s.m(this, dVar, dVar7);
                    if (!((dVar7 instanceof i) || (dVar7 instanceof f))) {
                        dVar7.b(dVar, L);
                    }
                }
            }
        }
        if (this.f3369u0 > 0) {
            s.g(this, dVar, null, 0);
        }
        if (this.f3370v0 > 0) {
            s.g(this, dVar, null, 1);
        }
    }

    public final void I(c cVar) {
        WeakReference<c> weakReference = this.B0;
        if (weakReference == null || weakReference.get() == null || cVar.c() > this.B0.get().c()) {
            this.B0 = new WeakReference<>(cVar);
        }
    }

    public final boolean J(int i4, boolean z3) {
        boolean z4;
        r.g gVar;
        int i5;
        boolean z5 = true;
        boolean z6 = z3 & true;
        r.e eVar = this.f3365o0;
        e eVar2 = eVar.f3460a;
        int h4 = eVar2.h(0);
        int h5 = eVar2.h(1);
        int l4 = eVar2.l();
        int m4 = eVar2.m();
        ArrayList<p> arrayList = eVar.f3463e;
        if (z6 && (h4 == 2 || h5 == 2)) {
            Iterator<p> it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                p next = it.next();
                if (next.f3492f == i4 && !next.k()) {
                    z6 = false;
                    break;
                }
            }
            if (i4 == 0) {
                if (z6 && h4 == 2) {
                    eVar2.A(1);
                    eVar2.C(eVar.d(eVar2, 0));
                    gVar = eVar2.f3337d.f3491e;
                    i5 = eVar2.k();
                    gVar.d(i5);
                }
            } else if (z6 && h5 == 2) {
                eVar2.B(1);
                eVar2.z(eVar.d(eVar2, 1));
                gVar = eVar2.f3339e.f3491e;
                i5 = eVar2.i();
                gVar.d(i5);
            }
        }
        int[] iArr = eVar2.P;
        if (i4 == 0) {
            int i6 = iArr[0];
            if (i6 == 1 || i6 == 4) {
                int k4 = eVar2.k() + l4;
                eVar2.f3337d.f3494i.d(k4);
                eVar2.f3337d.f3491e.d(k4 - l4);
                z4 = true;
            }
            z4 = false;
        } else {
            int i7 = iArr[1];
            if (i7 == 1 || i7 == 4) {
                int i8 = eVar2.i() + m4;
                eVar2.f3339e.f3494i.d(i8);
                eVar2.f3339e.f3491e.d(i8 - m4);
                z4 = true;
            }
            z4 = false;
        }
        eVar.g();
        Iterator<p> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            p next2 = it2.next();
            if (next2.f3492f == i4 && (next2.f3489b != eVar2 || next2.g)) {
                next2.e();
            }
        }
        Iterator<p> it3 = arrayList.iterator();
        while (it3.hasNext()) {
            p next3 = it3.next();
            if (next3.f3492f == i4 && (z4 || next3.f3489b != eVar2)) {
                if (!next3.f3493h.f3473j || !next3.f3494i.f3473j || (!(next3 instanceof r.c) && !next3.f3491e.f3473j)) {
                    z5 = false;
                    break;
                }
            }
        }
        eVar2.A(h4);
        eVar2.B(h5);
        return z5;
    }

    public final boolean L(int i4) {
        return (this.f3373y0 & i4) == i4;
    }

    @Override // q.j, q.d
    public final void v() {
        this.f3367r0.u();
        this.s0 = 0;
        this.f3368t0 = 0;
        super.v();
    }
}
