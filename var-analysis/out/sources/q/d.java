package q;

import androidx.navigation.s;
import com.xiaomi.xms.wearable.node.DataSubscribeResult;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import q.c;
import r.l;
import r.n;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class d {
    public boolean A;
    public final c E;
    public final c F;
    public final c G;
    public final c H;
    public final c I;
    public final c J;
    public final c K;
    public final c L;
    public final c[] M;
    public final ArrayList<c> N;
    public final boolean[] O;
    public final int[] P;
    public d Q;
    public int R;
    public int S;
    public float T;
    public int U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public int Z;

    /* renamed from: a0, reason: collision with root package name */
    public float f3333a0;

    /* renamed from: b, reason: collision with root package name */
    public r.c f3334b;

    /* renamed from: b0, reason: collision with root package name */
    public float f3335b0;
    public r.c c;

    /* renamed from: c0, reason: collision with root package name */
    public Object f3336c0;

    /* renamed from: d0, reason: collision with root package name */
    public int f3338d0;

    /* renamed from: e0, reason: collision with root package name */
    public String f3340e0;

    /* renamed from: f0, reason: collision with root package name */
    public int f3342f0;

    /* renamed from: g0, reason: collision with root package name */
    public int f3343g0;

    /* renamed from: h0, reason: collision with root package name */
    public final float[] f3345h0;

    /* renamed from: i0, reason: collision with root package name */
    public final d[] f3347i0;

    /* renamed from: j0, reason: collision with root package name */
    public final d[] f3349j0;

    /* renamed from: k0, reason: collision with root package name */
    public int f3351k0;

    /* renamed from: l0, reason: collision with root package name */
    public int f3353l0;

    /* renamed from: a, reason: collision with root package name */
    public boolean f3332a = false;

    /* renamed from: d, reason: collision with root package name */
    public l f3337d = null;

    /* renamed from: e, reason: collision with root package name */
    public n f3339e = null;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f3341f = {true, true};
    public boolean g = true;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f3344h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f3346i = false;

    /* renamed from: j, reason: collision with root package name */
    public boolean f3348j = false;

    /* renamed from: k, reason: collision with root package name */
    public int f3350k = -1;

    /* renamed from: l, reason: collision with root package name */
    public int f3352l = -1;

    /* renamed from: m, reason: collision with root package name */
    public int f3354m = 0;

    /* renamed from: n, reason: collision with root package name */
    public int f3355n = 0;
    public final int[] o = new int[2];

    /* renamed from: p, reason: collision with root package name */
    public int f3356p = 0;

    /* renamed from: q, reason: collision with root package name */
    public int f3357q = 0;

    /* renamed from: r, reason: collision with root package name */
    public float f3358r = 1.0f;

    /* renamed from: s, reason: collision with root package name */
    public int f3359s = 0;
    public int t = 0;

    /* renamed from: u, reason: collision with root package name */
    public float f3360u = 1.0f;
    public int v = -1;

    /* renamed from: w, reason: collision with root package name */
    public float f3361w = 1.0f;

    /* renamed from: x, reason: collision with root package name */
    public final int[] f3362x = {Integer.MAX_VALUE, Integer.MAX_VALUE};

    /* renamed from: y, reason: collision with root package name */
    public float f3363y = 0.0f;

    /* renamed from: z, reason: collision with root package name */
    public boolean f3364z = false;
    public boolean B = false;
    public int C = 0;
    public int D = 0;

    public d() {
        c cVar = new c(this, c.a.LEFT);
        this.E = cVar;
        c cVar2 = new c(this, c.a.TOP);
        this.F = cVar2;
        c cVar3 = new c(this, c.a.RIGHT);
        this.G = cVar3;
        c cVar4 = new c(this, c.a.BOTTOM);
        this.H = cVar4;
        c cVar5 = new c(this, c.a.BASELINE);
        this.I = cVar5;
        c cVar6 = new c(this, c.a.CENTER_X);
        this.J = cVar6;
        c cVar7 = new c(this, c.a.CENTER_Y);
        this.K = cVar7;
        c cVar8 = new c(this, c.a.CENTER);
        this.L = cVar8;
        this.M = new c[]{cVar, cVar3, cVar2, cVar4, cVar5, cVar8};
        ArrayList<c> arrayList = new ArrayList<>();
        this.N = arrayList;
        this.O = new boolean[2];
        this.P = new int[]{1, 1};
        this.Q = null;
        this.R = 0;
        this.S = 0;
        this.T = 0.0f;
        this.U = -1;
        this.V = 0;
        this.W = 0;
        this.X = 0;
        this.f3333a0 = 0.5f;
        this.f3335b0 = 0.5f;
        this.f3338d0 = 0;
        this.f3340e0 = null;
        this.f3342f0 = 0;
        this.f3343g0 = 0;
        this.f3345h0 = new float[]{-1.0f, -1.0f};
        this.f3347i0 = new d[]{null, null};
        this.f3349j0 = new d[]{null, null};
        this.f3351k0 = -1;
        this.f3353l0 = -1;
        arrayList.add(cVar);
        arrayList.add(cVar2);
        arrayList.add(cVar3);
        arrayList.add(cVar4);
        arrayList.add(cVar6);
        arrayList.add(cVar7);
        arrayList.add(cVar8);
        arrayList.add(cVar5);
    }

    public final void A(int i4) {
        this.P[0] = i4;
    }

    public final void B(int i4) {
        this.P[1] = i4;
    }

    public final void C(int i4) {
        this.R = i4;
        int i5 = this.Y;
        if (i4 < i5) {
            this.R = i5;
        }
    }

    public void D(boolean z3, boolean z4) {
        int i4;
        int i5;
        l lVar = this.f3337d;
        boolean z5 = z3 & lVar.g;
        n nVar = this.f3339e;
        boolean z6 = z4 & nVar.g;
        int i6 = lVar.f3493h.g;
        int i7 = nVar.f3493h.g;
        int i8 = lVar.f3494i.g;
        int i9 = nVar.f3494i.g;
        int i10 = i9 - i7;
        if (i8 - i6 < 0 || i10 < 0 || i6 == Integer.MIN_VALUE || i6 == Integer.MAX_VALUE || i7 == Integer.MIN_VALUE || i7 == Integer.MAX_VALUE || i8 == Integer.MIN_VALUE || i8 == Integer.MAX_VALUE || i9 == Integer.MIN_VALUE || i9 == Integer.MAX_VALUE) {
            i8 = 0;
            i9 = 0;
            i6 = 0;
            i7 = 0;
        }
        int i11 = i8 - i6;
        int i12 = i9 - i7;
        if (z5) {
            this.V = i6;
        }
        if (z6) {
            this.W = i7;
        }
        if (this.f3338d0 == 8) {
            this.R = 0;
            this.S = 0;
            return;
        }
        int[] iArr = this.P;
        if (z5) {
            if (iArr[0] == 1 && i11 < (i5 = this.R)) {
                i11 = i5;
            }
            this.R = i11;
            int i13 = this.Y;
            if (i11 < i13) {
                this.R = i13;
            }
        }
        if (z6) {
            if (iArr[1] == 1 && i12 < (i4 = this.S)) {
                i12 = i4;
            }
            this.S = i12;
            int i14 = this.Z;
            if (i12 < i14) {
                this.S = i14;
            }
        }
    }

    public void E(p.d dVar, boolean z3) {
        int i4;
        int i5;
        n nVar;
        l lVar;
        dVar.getClass();
        int o = p.d.o(this.E);
        int o4 = p.d.o(this.F);
        int o5 = p.d.o(this.G);
        int o6 = p.d.o(this.H);
        if (z3 && (lVar = this.f3337d) != null) {
            r.f fVar = lVar.f3493h;
            if (fVar.f3473j) {
                r.f fVar2 = lVar.f3494i;
                if (fVar2.f3473j) {
                    o = fVar.g;
                    o5 = fVar2.g;
                }
            }
        }
        if (z3 && (nVar = this.f3339e) != null) {
            r.f fVar3 = nVar.f3493h;
            if (fVar3.f3473j) {
                r.f fVar4 = nVar.f3494i;
                if (fVar4.f3473j) {
                    o4 = fVar3.g;
                    o6 = fVar4.g;
                }
            }
        }
        int i6 = o6 - o4;
        if (o5 - o < 0 || i6 < 0 || o == Integer.MIN_VALUE || o == Integer.MAX_VALUE || o4 == Integer.MIN_VALUE || o4 == Integer.MAX_VALUE || o5 == Integer.MIN_VALUE || o5 == Integer.MAX_VALUE || o6 == Integer.MIN_VALUE || o6 == Integer.MAX_VALUE) {
            o = 0;
            o4 = 0;
            o5 = 0;
            o6 = 0;
        }
        int i7 = o5 - o;
        int i8 = o6 - o4;
        this.V = o;
        this.W = o4;
        if (this.f3338d0 == 8) {
            this.R = 0;
            this.S = 0;
            return;
        }
        int[] iArr = this.P;
        if (iArr[0] == 1 && i7 < (i5 = this.R)) {
            i7 = i5;
        }
        if (iArr[1] == 1 && i8 < (i4 = this.S)) {
            i8 = i4;
        }
        this.R = i7;
        this.S = i8;
        int i9 = this.Z;
        if (i8 < i9) {
            this.S = i9;
        }
        int i10 = this.Y;
        if (i7 < i10) {
            this.R = i10;
        }
    }

    public final void a(e eVar, p.d dVar, HashSet<d> hashSet, int i4, boolean z3) {
        if (z3) {
            if (!hashSet.contains(this)) {
                return;
            }
            s.m(eVar, dVar, this);
            hashSet.remove(this);
            b(dVar, eVar.L(64));
        }
        if (i4 == 0) {
            HashSet<c> hashSet2 = this.E.f3318a;
            if (hashSet2 != null) {
                Iterator<c> it = hashSet2.iterator();
                while (it.hasNext()) {
                    it.next().f3320d.a(eVar, dVar, hashSet, i4, true);
                }
            }
            HashSet<c> hashSet3 = this.G.f3318a;
            if (hashSet3 != null) {
                Iterator<c> it2 = hashSet3.iterator();
                while (it2.hasNext()) {
                    it2.next().f3320d.a(eVar, dVar, hashSet, i4, true);
                }
                return;
            }
            return;
        }
        HashSet<c> hashSet4 = this.F.f3318a;
        if (hashSet4 != null) {
            Iterator<c> it3 = hashSet4.iterator();
            while (it3.hasNext()) {
                it3.next().f3320d.a(eVar, dVar, hashSet, i4, true);
            }
        }
        HashSet<c> hashSet5 = this.H.f3318a;
        if (hashSet5 != null) {
            Iterator<c> it4 = hashSet5.iterator();
            while (it4.hasNext()) {
                it4.next().f3320d.a(eVar, dVar, hashSet, i4, true);
            }
        }
        HashSet<c> hashSet6 = this.I.f3318a;
        if (hashSet6 != null) {
            Iterator<c> it5 = hashSet6.iterator();
            while (it5.hasNext()) {
                it5.next().f3320d.a(eVar, dVar, hashSet, i4, true);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:356:0x00ca, code lost:
    
        if (r1.c() > r3.E0.get().c()) goto L56;
     */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x05a2  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x05a7  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0621  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x066a  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x068d  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0624  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x05a4  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x058e  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x04b3  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b(p.d r60, boolean r61) {
        /*
            Method dump skipped, instructions count: 1886
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q.d.b(p.d, boolean):void");
    }

    public boolean c() {
        return this.f3338d0 != 8;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x03db A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0459 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x04a2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:272:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:274:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x017e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x047c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0327 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0336  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(p.d r34, boolean r35, boolean r36, boolean r37, boolean r38, p.h r39, p.h r40, int r41, boolean r42, q.c r43, q.c r44, int r45, int r46, int r47, int r48, float r49, boolean r50, boolean r51, boolean r52, boolean r53, boolean r54, int r55, int r56, int r57, int r58, float r59, boolean r60) {
        /*
            Method dump skipped, instructions count: 1249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q.d.d(p.d, boolean, boolean, boolean, boolean, p.h, p.h, int, boolean, q.c, q.c, int, int, int, int, float, boolean, boolean, boolean, boolean, boolean, int, int, int, int, float, boolean):void");
    }

    public final void e(p.d dVar) {
        dVar.l(this.E);
        dVar.l(this.F);
        dVar.l(this.G);
        dVar.l(this.H);
        if (this.X > 0) {
            dVar.l(this.I);
        }
    }

    public final void f() {
        if (this.f3337d == null) {
            this.f3337d = new l(this);
        }
        if (this.f3339e == null) {
            this.f3339e = new n(this);
        }
    }

    public c g(c.a aVar) {
        switch (aVar.ordinal()) {
            case 0:
                return null;
            case 1:
                return this.E;
            case 2:
                return this.F;
            case 3:
                return this.G;
            case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                return this.H;
            case 5:
                return this.I;
            case 6:
                return this.L;
            case 7:
                return this.J;
            case 8:
                return this.K;
            default:
                throw new AssertionError(aVar.name());
        }
    }

    public final int h(int i4) {
        int[] iArr = this.P;
        if (i4 == 0) {
            return iArr[0];
        }
        if (i4 == 1) {
            return iArr[1];
        }
        return 0;
    }

    public final int i() {
        if (this.f3338d0 == 8) {
            return 0;
        }
        return this.S;
    }

    public final d j(int i4) {
        c cVar;
        c cVar2;
        if (i4 != 0) {
            if (i4 == 1 && (cVar2 = (cVar = this.H).f3322f) != null && cVar2.f3322f == cVar) {
                return cVar2.f3320d;
            }
            return null;
        }
        c cVar3 = this.G;
        c cVar4 = cVar3.f3322f;
        if (cVar4 == null || cVar4.f3322f != cVar3) {
            return null;
        }
        return cVar4.f3320d;
    }

    public final int k() {
        if (this.f3338d0 == 8) {
            return 0;
        }
        return this.R;
    }

    public final int l() {
        d dVar = this.Q;
        return (dVar == null || !(dVar instanceof e)) ? this.V : ((e) dVar).s0 + this.V;
    }

    public final int m() {
        d dVar = this.Q;
        return (dVar == null || !(dVar instanceof e)) ? this.W : ((e) dVar).f3368t0 + this.W;
    }

    public final boolean n(int i4) {
        if (i4 == 0) {
            return (this.E.f3322f != null ? 1 : 0) + (this.G.f3322f != null ? 1 : 0) < 2;
        }
        return ((this.F.f3322f != null ? 1 : 0) + (this.H.f3322f != null ? 1 : 0)) + (this.I.f3322f != null ? 1 : 0) < 2;
    }

    public final void o(c.a aVar, d dVar, c.a aVar2, int i4, int i5) {
        g(aVar).a(dVar.g(aVar2), i4, i5);
    }

    public final boolean p(int i4) {
        c cVar;
        c cVar2;
        int i5 = i4 * 2;
        c[] cVarArr = this.M;
        c cVar3 = cVarArr[i5];
        c cVar4 = cVar3.f3322f;
        return (cVar4 == null || cVar4.f3322f == cVar3 || (cVar2 = (cVar = cVarArr[i5 + 1]).f3322f) == null || cVar2.f3322f != cVar) ? false : true;
    }

    public final boolean q() {
        c cVar = this.E;
        c cVar2 = cVar.f3322f;
        if (cVar2 != null && cVar2.f3322f == cVar) {
            return true;
        }
        c cVar3 = this.G;
        c cVar4 = cVar3.f3322f;
        return cVar4 != null && cVar4.f3322f == cVar3;
    }

    public final boolean r() {
        c cVar = this.F;
        c cVar2 = cVar.f3322f;
        if (cVar2 != null && cVar2.f3322f == cVar) {
            return true;
        }
        c cVar3 = this.H;
        c cVar4 = cVar3.f3322f;
        return cVar4 != null && cVar4.f3322f == cVar3;
    }

    public final boolean s() {
        return this.g && this.f3338d0 != 8;
    }

    public boolean t() {
        return this.f3346i || (this.E.c && this.G.c);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        String str = "";
        sb.append("");
        if (this.f3340e0 != null) {
            str = "id: " + this.f3340e0 + " ";
        }
        sb.append(str);
        sb.append("(");
        sb.append(this.V);
        sb.append(", ");
        sb.append(this.W);
        sb.append(") - (");
        sb.append(this.R);
        sb.append(" x ");
        sb.append(this.S);
        sb.append(")");
        return sb.toString();
    }

    public boolean u() {
        return this.f3348j || (this.F.c && this.H.c);
    }

    public void v() {
        this.E.g();
        this.F.g();
        this.G.g();
        this.H.g();
        this.I.g();
        this.J.g();
        this.K.g();
        this.L.g();
        this.Q = null;
        this.f3363y = 0.0f;
        this.R = 0;
        this.S = 0;
        this.T = 0.0f;
        this.U = -1;
        this.V = 0;
        this.W = 0;
        this.X = 0;
        this.Y = 0;
        this.Z = 0;
        this.f3333a0 = 0.5f;
        this.f3335b0 = 0.5f;
        int[] iArr = this.P;
        iArr[0] = 1;
        iArr[1] = 1;
        this.f3336c0 = null;
        this.f3338d0 = 0;
        this.f3342f0 = 0;
        this.f3343g0 = 0;
        float[] fArr = this.f3345h0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f3350k = -1;
        this.f3352l = -1;
        int[] iArr2 = this.f3362x;
        iArr2[0] = Integer.MAX_VALUE;
        iArr2[1] = Integer.MAX_VALUE;
        this.f3354m = 0;
        this.f3355n = 0;
        this.f3358r = 1.0f;
        this.f3360u = 1.0f;
        this.f3357q = Integer.MAX_VALUE;
        this.t = Integer.MAX_VALUE;
        this.f3356p = 0;
        this.f3359s = 0;
        this.v = -1;
        this.f3361w = 1.0f;
        boolean[] zArr = this.f3341f;
        zArr[0] = true;
        zArr[1] = true;
        this.B = false;
        boolean[] zArr2 = this.O;
        zArr2[0] = false;
        zArr2[1] = false;
        this.g = true;
    }

    public void w(p.c cVar) {
        this.E.h();
        this.F.h();
        this.G.h();
        this.H.h();
        this.I.h();
        this.L.h();
        this.J.h();
        this.K.h();
    }

    public final void x(int i4, int i5) {
        this.E.i(i4);
        this.G.i(i5);
        this.V = i4;
        this.R = i5 - i4;
        this.f3346i = true;
    }

    public final void y(int i4, int i5) {
        this.F.i(i4);
        this.H.i(i5);
        this.W = i4;
        this.S = i5 - i4;
        if (this.f3364z) {
            this.I.i(i4 + this.X);
        }
        this.f3348j = true;
    }

    public final void z(int i4) {
        this.S = i4;
        int i5 = this.Z;
        if (i4 < i5) {
            this.S = i5;
        }
    }
}
