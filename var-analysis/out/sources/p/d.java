package p;

import java.util.Arrays;
import p.b;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class d {

    /* renamed from: p, reason: collision with root package name */
    public static boolean f3259p = false;

    /* renamed from: q, reason: collision with root package name */
    public static int f3260q = 1000;
    public final f c;

    /* renamed from: f, reason: collision with root package name */
    public b[] f3265f;

    /* renamed from: l, reason: collision with root package name */
    public final c f3270l;
    public b o;

    /* renamed from: a, reason: collision with root package name */
    public boolean f3261a = false;

    /* renamed from: b, reason: collision with root package name */
    public int f3262b = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f3263d = 32;

    /* renamed from: e, reason: collision with root package name */
    public int f3264e = 32;
    public boolean g = false;

    /* renamed from: h, reason: collision with root package name */
    public boolean[] f3266h = new boolean[32];

    /* renamed from: i, reason: collision with root package name */
    public int f3267i = 1;

    /* renamed from: j, reason: collision with root package name */
    public int f3268j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f3269k = 32;

    /* renamed from: m, reason: collision with root package name */
    public h[] f3271m = new h[f3260q];

    /* renamed from: n, reason: collision with root package name */
    public int f3272n = 0;

    public interface a {
        h a(boolean[] zArr);
    }

    public d() {
        this.f3265f = null;
        this.f3265f = new b[32];
        t();
        c cVar = new c(0);
        this.f3270l = cVar;
        this.c = new f(cVar);
        this.o = new b(cVar);
    }

    public static int o(q.c cVar) {
        h hVar = cVar.f3324i;
        if (hVar != null) {
            return (int) (hVar.f3282e + 0.5f);
        }
        return 0;
    }

    public final h a(int i4) {
        h hVar = (h) ((e) this.f3270l.c).a();
        if (hVar == null) {
            hVar = new h(i4);
        } else {
            hVar.c();
        }
        hVar.f3285i = i4;
        int i5 = this.f3272n;
        int i6 = f3260q;
        if (i5 >= i6) {
            int i7 = i6 * 2;
            f3260q = i7;
            this.f3271m = (h[]) Arrays.copyOf(this.f3271m, i7);
        }
        h[] hVarArr = this.f3271m;
        int i8 = this.f3272n;
        this.f3272n = i8 + 1;
        hVarArr[i8] = hVar;
        return hVar;
    }

    public final void b(h hVar, h hVar2, int i4, float f4, h hVar3, h hVar4, int i5, int i6) {
        int i7;
        float f5;
        b m4 = m();
        if (hVar2 == hVar3) {
            m4.f3254d.f(hVar, 1.0f);
            m4.f3254d.f(hVar4, 1.0f);
            m4.f3254d.f(hVar2, -2.0f);
        } else {
            if (f4 == 0.5f) {
                m4.f3254d.f(hVar, 1.0f);
                m4.f3254d.f(hVar2, -1.0f);
                m4.f3254d.f(hVar3, -1.0f);
                m4.f3254d.f(hVar4, 1.0f);
                if (i4 > 0 || i5 > 0) {
                    i7 = (-i4) + i5;
                    f5 = i7;
                }
            } else if (f4 <= 0.0f) {
                m4.f3254d.f(hVar, -1.0f);
                m4.f3254d.f(hVar2, 1.0f);
                f5 = i4;
            } else if (f4 >= 1.0f) {
                m4.f3254d.f(hVar4, -1.0f);
                m4.f3254d.f(hVar3, 1.0f);
                i7 = -i5;
                f5 = i7;
            } else {
                float f6 = 1.0f - f4;
                m4.f3254d.f(hVar, f6 * 1.0f);
                m4.f3254d.f(hVar2, f6 * (-1.0f));
                m4.f3254d.f(hVar3, (-1.0f) * f4);
                m4.f3254d.f(hVar4, 1.0f * f4);
                if (i4 > 0 || i5 > 0) {
                    m4.f3253b = (i5 * f4) + ((-i4) * f6);
                }
            }
            m4.f3253b = f5;
        }
        if (i6 != 8) {
            m4.b(this, i6);
        }
        c(m4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ba, code lost:
    
        if (r4.f3288l <= 1) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00c7, code lost:
    
        r12 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00c5, code lost:
    
        r12 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00c3, code lost:
    
        if (r4.f3288l <= 1) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x00e4, code lost:
    
        if (r4.f3288l <= 1) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x00f1, code lost:
    
        r14 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x00ef, code lost:
    
        r14 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x00ed, code lost:
    
        if (r4.f3288l <= 1) goto L79;
     */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01b8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(p.b r17) {
        /*
            Method dump skipped, instructions count: 450
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p.d.c(p.b):void");
    }

    public final void d(h hVar, int i4) {
        b m4;
        b.a aVar;
        float f4;
        int i5 = hVar.c;
        if (i5 == -1) {
            hVar.d(this, i4);
            for (int i6 = 0; i6 < this.f3262b + 1; i6++) {
                h hVar2 = ((h[]) this.f3270l.f3258d)[i6];
            }
            return;
        }
        if (i5 != -1) {
            b bVar = this.f3265f[i5];
            if (!bVar.f3255e) {
                if (bVar.f3254d.k() == 0) {
                    bVar.f3255e = true;
                } else {
                    m4 = m();
                    if (i4 < 0) {
                        m4.f3253b = i4 * (-1);
                        aVar = m4.f3254d;
                        f4 = 1.0f;
                    } else {
                        m4.f3253b = i4;
                        aVar = m4.f3254d;
                        f4 = -1.0f;
                    }
                    aVar.f(hVar, f4);
                }
            }
            bVar.f3253b = i4;
            return;
        }
        m4 = m();
        m4.f3252a = hVar;
        float f5 = i4;
        hVar.f3282e = f5;
        m4.f3253b = f5;
        m4.f3255e = true;
        c(m4);
    }

    public final void e(h hVar, h hVar2, int i4, int i5) {
        if (i5 == 8 && hVar2.f3283f && hVar.c == -1) {
            hVar.d(this, hVar2.f3282e + i4);
            return;
        }
        b m4 = m();
        boolean z3 = false;
        if (i4 != 0) {
            if (i4 < 0) {
                i4 *= -1;
                z3 = true;
            }
            m4.f3253b = i4;
        }
        if (z3) {
            m4.f3254d.f(hVar, 1.0f);
            m4.f3254d.f(hVar2, -1.0f);
        } else {
            m4.f3254d.f(hVar, -1.0f);
            m4.f3254d.f(hVar2, 1.0f);
        }
        if (i5 != 8) {
            m4.b(this, i5);
        }
        c(m4);
    }

    public final void f(h hVar, h hVar2, int i4, int i5) {
        b m4 = m();
        h n4 = n();
        n4.f3281d = 0;
        m4.c(hVar, hVar2, n4, i4);
        if (i5 != 8) {
            m4.f3254d.f(k(i5), (int) (m4.f3254d.e(n4) * (-1.0f)));
        }
        c(m4);
    }

    public final void g(h hVar, h hVar2, int i4, int i5) {
        b m4 = m();
        h n4 = n();
        n4.f3281d = 0;
        m4.d(hVar, hVar2, n4, i4);
        if (i5 != 8) {
            m4.f3254d.f(k(i5), (int) (m4.f3254d.e(n4) * (-1.0f)));
        }
        c(m4);
    }

    public final void h(h hVar, h hVar2, h hVar3, h hVar4, float f4) {
        b m4 = m();
        m4.f3254d.f(hVar, -1.0f);
        m4.f3254d.f(hVar2, 1.0f);
        m4.f3254d.f(hVar3, f4);
        m4.f3254d.f(hVar4, -f4);
        c(m4);
    }

    public final void i(b bVar) {
        int i4;
        if (bVar.f3255e) {
            bVar.f3252a.d(this, bVar.f3253b);
        } else {
            b[] bVarArr = this.f3265f;
            int i5 = this.f3268j;
            bVarArr[i5] = bVar;
            h hVar = bVar.f3252a;
            hVar.c = i5;
            this.f3268j = i5 + 1;
            hVar.e(this, bVar);
        }
        if (this.f3261a) {
            int i6 = 0;
            while (i6 < this.f3268j) {
                if (this.f3265f[i6] == null) {
                    System.out.println("WTF");
                }
                b bVar2 = this.f3265f[i6];
                if (bVar2 != null && bVar2.f3255e) {
                    bVar2.f3252a.d(this, bVar2.f3253b);
                    ((e) this.f3270l.f3257b).b(bVar2);
                    this.f3265f[i6] = null;
                    int i7 = i6 + 1;
                    int i8 = i7;
                    while (true) {
                        i4 = this.f3268j;
                        if (i7 >= i4) {
                            break;
                        }
                        b[] bVarArr2 = this.f3265f;
                        int i9 = i7 - 1;
                        b bVar3 = bVarArr2[i7];
                        bVarArr2[i9] = bVar3;
                        h hVar2 = bVar3.f3252a;
                        if (hVar2.c == i7) {
                            hVar2.c = i9;
                        }
                        i8 = i7;
                        i7++;
                    }
                    if (i8 < i4) {
                        this.f3265f[i8] = null;
                    }
                    this.f3268j = i4 - 1;
                    i6--;
                }
                i6++;
            }
            this.f3261a = false;
        }
    }

    public final void j() {
        for (int i4 = 0; i4 < this.f3268j; i4++) {
            b bVar = this.f3265f[i4];
            bVar.f3252a.f3282e = bVar.f3253b;
        }
    }

    public final h k(int i4) {
        if (this.f3267i + 1 >= this.f3264e) {
            p();
        }
        h a4 = a(4);
        int i5 = this.f3262b + 1;
        this.f3262b = i5;
        this.f3267i++;
        a4.f3280b = i5;
        a4.f3281d = i4;
        ((h[]) this.f3270l.f3258d)[i5] = a4;
        f fVar = this.c;
        fVar.f3277i.c = a4;
        float[] fArr = a4.f3284h;
        Arrays.fill(fArr, 0.0f);
        fArr[a4.f3281d] = 1.0f;
        fVar.j(a4);
        return a4;
    }

    public final h l(Object obj) {
        h hVar = null;
        if (obj == null) {
            return null;
        }
        if (this.f3267i + 1 >= this.f3264e) {
            p();
        }
        if (obj instanceof q.c) {
            q.c cVar = (q.c) obj;
            hVar = cVar.f3324i;
            if (hVar == null) {
                cVar.h();
                hVar = cVar.f3324i;
            }
            int i4 = hVar.f3280b;
            c cVar2 = this.f3270l;
            if (i4 == -1 || i4 > this.f3262b || ((h[]) cVar2.f3258d)[i4] == null) {
                if (i4 != -1) {
                    hVar.c();
                }
                int i5 = this.f3262b + 1;
                this.f3262b = i5;
                this.f3267i++;
                hVar.f3280b = i5;
                hVar.f3285i = 1;
                ((h[]) cVar2.f3258d)[i5] = hVar;
            }
        }
        return hVar;
    }

    public final b m() {
        c cVar = this.f3270l;
        b bVar = (b) ((e) cVar.f3257b).a();
        if (bVar == null) {
            return new b(cVar);
        }
        bVar.f3252a = null;
        bVar.f3254d.clear();
        bVar.f3253b = 0.0f;
        bVar.f3255e = false;
        return bVar;
    }

    public final h n() {
        if (this.f3267i + 1 >= this.f3264e) {
            p();
        }
        h a4 = a(3);
        int i4 = this.f3262b + 1;
        this.f3262b = i4;
        this.f3267i++;
        a4.f3280b = i4;
        ((h[]) this.f3270l.f3258d)[i4] = a4;
        return a4;
    }

    public final void p() {
        int i4 = this.f3263d * 2;
        this.f3263d = i4;
        this.f3265f = (b[]) Arrays.copyOf(this.f3265f, i4);
        c cVar = this.f3270l;
        cVar.f3258d = (h[]) Arrays.copyOf((h[]) cVar.f3258d, this.f3263d);
        int i5 = this.f3263d;
        this.f3266h = new boolean[i5];
        this.f3264e = i5;
        this.f3269k = i5;
    }

    public final void q() {
        f fVar = this.c;
        if (fVar.e()) {
            j();
            return;
        }
        if (this.g) {
            boolean z3 = false;
            int i4 = 0;
            while (true) {
                if (i4 >= this.f3268j) {
                    z3 = true;
                    break;
                } else if (!this.f3265f[i4].f3255e) {
                    break;
                } else {
                    i4++;
                }
            }
            if (z3) {
                j();
                return;
            }
        }
        r(fVar);
    }

    public final void r(f fVar) {
        float f4;
        int i4;
        boolean z3;
        int i5 = 0;
        while (true) {
            f4 = 0.0f;
            i4 = 1;
            if (i5 >= this.f3268j) {
                z3 = false;
                break;
            }
            b bVar = this.f3265f[i5];
            if (bVar.f3252a.f3285i != 1 && bVar.f3253b < 0.0f) {
                z3 = true;
                break;
            }
            i5++;
        }
        if (z3) {
            boolean z4 = false;
            int i6 = 0;
            while (!z4) {
                i6 += i4;
                float f5 = Float.MAX_VALUE;
                int i7 = 0;
                int i8 = -1;
                int i9 = -1;
                int i10 = 0;
                while (i7 < this.f3268j) {
                    b bVar2 = this.f3265f[i7];
                    if (bVar2.f3252a.f3285i != i4 && !bVar2.f3255e && bVar2.f3253b < f4) {
                        int k4 = bVar2.f3254d.k();
                        int i11 = 0;
                        while (i11 < k4) {
                            h d4 = bVar2.f3254d.d(i11);
                            float e4 = bVar2.f3254d.e(d4);
                            if (e4 > f4) {
                                for (int i12 = 0; i12 < 9; i12++) {
                                    float f6 = d4.g[i12] / e4;
                                    if ((f6 < f5 && i12 == i10) || i12 > i10) {
                                        i9 = d4.f3280b;
                                        i10 = i12;
                                        f5 = f6;
                                        i8 = i7;
                                    }
                                }
                            }
                            i11++;
                            f4 = 0.0f;
                        }
                    }
                    i7++;
                    f4 = 0.0f;
                    i4 = 1;
                }
                if (i8 != -1) {
                    b bVar3 = this.f3265f[i8];
                    bVar3.f3252a.c = -1;
                    bVar3.g(((h[]) this.f3270l.f3258d)[i9]);
                    h hVar = bVar3.f3252a;
                    hVar.c = i8;
                    hVar.e(this, bVar3);
                } else {
                    z4 = true;
                }
                if (i6 > this.f3267i / 2) {
                    z4 = true;
                }
                f4 = 0.0f;
                i4 = 1;
            }
        }
        s(fVar);
        j();
    }

    public final void s(b bVar) {
        for (int i4 = 0; i4 < this.f3267i; i4++) {
            this.f3266h[i4] = false;
        }
        boolean z3 = false;
        int i5 = 0;
        while (!z3) {
            i5++;
            if (i5 >= this.f3267i * 2) {
                return;
            }
            h hVar = bVar.f3252a;
            if (hVar != null) {
                this.f3266h[hVar.f3280b] = true;
            }
            h a4 = bVar.a(this.f3266h);
            if (a4 != null) {
                boolean[] zArr = this.f3266h;
                int i6 = a4.f3280b;
                if (zArr[i6]) {
                    return;
                } else {
                    zArr[i6] = true;
                }
            }
            if (a4 != null) {
                float f4 = Float.MAX_VALUE;
                int i7 = -1;
                for (int i8 = 0; i8 < this.f3268j; i8++) {
                    b bVar2 = this.f3265f[i8];
                    if (bVar2.f3252a.f3285i != 1 && !bVar2.f3255e && bVar2.f3254d.g(a4)) {
                        float e4 = bVar2.f3254d.e(a4);
                        if (e4 < 0.0f) {
                            float f5 = (-bVar2.f3253b) / e4;
                            if (f5 < f4) {
                                i7 = i8;
                                f4 = f5;
                            }
                        }
                    }
                }
                if (i7 > -1) {
                    b bVar3 = this.f3265f[i7];
                    bVar3.f3252a.c = -1;
                    bVar3.g(a4);
                    h hVar2 = bVar3.f3252a;
                    hVar2.c = i7;
                    hVar2.e(this, bVar3);
                }
            } else {
                z3 = true;
            }
        }
    }

    public final void t() {
        for (int i4 = 0; i4 < this.f3268j; i4++) {
            b bVar = this.f3265f[i4];
            if (bVar != null) {
                ((e) this.f3270l.f3257b).b(bVar);
            }
            this.f3265f[i4] = null;
        }
    }

    public final void u() {
        c cVar;
        int i4 = 0;
        while (true) {
            cVar = this.f3270l;
            h[] hVarArr = (h[]) cVar.f3258d;
            if (i4 >= hVarArr.length) {
                break;
            }
            h hVar = hVarArr[i4];
            if (hVar != null) {
                hVar.c();
            }
            i4++;
        }
        e eVar = (e) cVar.c;
        h[] hVarArr2 = this.f3271m;
        int i5 = this.f3272n;
        eVar.getClass();
        if (i5 > hVarArr2.length) {
            i5 = hVarArr2.length;
        }
        for (int i6 = 0; i6 < i5; i6++) {
            h hVar2 = hVarArr2[i6];
            int i7 = eVar.c;
            Object[] objArr = eVar.f3274b;
            if (i7 < objArr.length) {
                objArr[i7] = hVar2;
                eVar.c = i7 + 1;
            }
        }
        this.f3272n = 0;
        Arrays.fill((h[]) cVar.f3258d, (Object) null);
        this.f3262b = 0;
        f fVar = this.c;
        fVar.f3276h = 0;
        fVar.f3253b = 0.0f;
        this.f3267i = 1;
        for (int i8 = 0; i8 < this.f3268j; i8++) {
            b bVar = this.f3265f[i8];
        }
        t();
        this.f3268j = 0;
        this.o = new b(cVar);
    }
}
