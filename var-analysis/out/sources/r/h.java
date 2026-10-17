package r;

import java.util.HashSet;
import java.util.Iterator;
import q.c;
import r.b;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public static final b.a f3477a = new b.a();

    public static boolean a(q.d dVar) {
        int[] iArr = dVar.P;
        int i4 = iArr[0];
        int i5 = iArr[1];
        q.d dVar2 = dVar.Q;
        q.e eVar = dVar2 != null ? (q.e) dVar2 : null;
        if (eVar != null) {
            int i6 = eVar.P[0];
        }
        if (eVar != null) {
            int i7 = eVar.P[1];
        }
        boolean z3 = i4 == 1 || i4 == 2 || (i4 == 3 && dVar.f3354m == 0 && dVar.T == 0.0f && dVar.n(0)) || dVar.t();
        boolean z4 = i5 == 1 || i5 == 2 || (i5 == 3 && dVar.f3355n == 0 && dVar.T == 0.0f && dVar.n(1)) || dVar.u();
        if (dVar.T <= 0.0f || !(z3 || z4)) {
            return z3 && z4;
        }
        return true;
    }

    public static void b(q.d dVar, b.InterfaceC0062b interfaceC0062b, boolean z3) {
        HashSet<q.c> hashSet;
        q.c cVar;
        q.c cVar2;
        q.c cVar3;
        q.c cVar4;
        q.c cVar5;
        if (!(dVar instanceof q.e) && dVar.s() && a(dVar)) {
            q.e.K(dVar, interfaceC0062b, new b.a());
        }
        q.c g = dVar.g(c.a.LEFT);
        q.c g4 = dVar.g(c.a.RIGHT);
        int c = g.c();
        int c4 = g4.c();
        HashSet<q.c> hashSet2 = g.f3318a;
        char c5 = 0;
        if (hashSet2 != null && g.c) {
            Iterator<q.c> it = hashSet2.iterator();
            while (it.hasNext()) {
                q.c next = it.next();
                q.d dVar2 = next.f3320d;
                boolean a4 = a(dVar2);
                if (dVar2.s() && a4) {
                    q.e.K(dVar2, interfaceC0062b, new b.a());
                }
                int i4 = dVar2.P[c5];
                q.c cVar6 = dVar2.E;
                q.c cVar7 = dVar2.G;
                if (i4 != 3 || a4) {
                    if (!dVar2.s()) {
                        if (next == cVar6 && cVar7.f3322f == null) {
                            int d4 = cVar6.d() + c;
                            dVar2.x(d4, dVar2.k() + d4);
                        } else if (next == cVar7 && cVar6.f3322f == null) {
                            int d5 = c - cVar7.d();
                            dVar2.x(d5 - dVar2.k(), d5);
                        } else if (next == cVar6 && (cVar3 = cVar7.f3322f) != null && cVar3.c && !dVar2.q()) {
                            c(dVar2, interfaceC0062b, z3);
                        }
                        b(dVar2, interfaceC0062b, z3);
                    }
                } else if (i4 == 3 && dVar2.f3357q >= 0 && dVar2.f3356p >= 0 && ((dVar2.f3338d0 == 8 || (dVar2.f3354m == 0 && dVar2.T == 0.0f)) && !dVar2.q() && !dVar2.B)) {
                    if (((next == cVar6 && (cVar5 = cVar7.f3322f) != null && cVar5.c) || (next == cVar7 && (cVar4 = cVar6.f3322f) != null && cVar4.c)) && !dVar2.q()) {
                        d(dVar, interfaceC0062b, dVar2, z3);
                    }
                }
                c5 = 0;
            }
        }
        if ((dVar instanceof q.f) || (hashSet = g4.f3318a) == null || !g4.c) {
            return;
        }
        Iterator<q.c> it2 = hashSet.iterator();
        while (it2.hasNext()) {
            q.c next2 = it2.next();
            q.d dVar3 = next2.f3320d;
            boolean a5 = a(dVar3);
            if (dVar3.s() && a5) {
                q.e.K(dVar3, interfaceC0062b, new b.a());
            }
            q.c cVar8 = dVar3.E;
            q.c cVar9 = dVar3.G;
            boolean z4 = (next2 == cVar8 && (cVar2 = cVar9.f3322f) != null && cVar2.c) || (next2 == cVar9 && (cVar = cVar8.f3322f) != null && cVar.c);
            int i5 = dVar3.P[0];
            if (i5 != 3 || a5) {
                if (!dVar3.s()) {
                    if (next2 == cVar8 && cVar9.f3322f == null) {
                        int d6 = cVar8.d() + c4;
                        dVar3.x(d6, dVar3.k() + d6);
                    } else if (next2 == cVar9 && cVar8.f3322f == null) {
                        int d7 = c4 - cVar9.d();
                        dVar3.x(d7 - dVar3.k(), d7);
                    } else if (z4 && !dVar3.q()) {
                        c(dVar3, interfaceC0062b, z3);
                    }
                    b(dVar3, interfaceC0062b, z3);
                }
            } else if (i5 == 3 && dVar3.f3357q >= 0 && dVar3.f3356p >= 0 && (dVar3.f3338d0 == 8 || (dVar3.f3354m == 0 && dVar3.T == 0.0f))) {
                if (!dVar3.q() && !dVar3.B && z4 && !dVar3.q()) {
                    d(dVar, interfaceC0062b, dVar3, z3);
                }
            }
        }
    }

    public static void c(q.d dVar, b.InterfaceC0062b interfaceC0062b, boolean z3) {
        float f4 = dVar.f3333a0;
        q.c cVar = dVar.E;
        int c = cVar.f3322f.c();
        q.c cVar2 = dVar.G;
        int c4 = cVar2.f3322f.c();
        int d4 = cVar.d() + c;
        int d5 = c4 - cVar2.d();
        if (c == c4) {
            f4 = 0.5f;
        } else {
            c = d4;
            c4 = d5;
        }
        int k4 = dVar.k();
        int i4 = (c4 - c) - k4;
        if (c > c4) {
            i4 = (c - c4) - k4;
        }
        int i5 = ((int) ((f4 * i4) + 0.5f)) + c;
        int i6 = i5 + k4;
        if (c > c4) {
            i6 = i5 - k4;
        }
        dVar.x(i5, i6);
        b(dVar, interfaceC0062b, z3);
    }

    public static void d(q.d dVar, b.InterfaceC0062b interfaceC0062b, q.d dVar2, boolean z3) {
        float f4 = dVar2.f3333a0;
        q.c cVar = dVar2.E;
        int d4 = cVar.d() + cVar.f3322f.c();
        q.c cVar2 = dVar2.G;
        int c = cVar2.f3322f.c() - cVar2.d();
        if (c >= d4) {
            int k4 = dVar2.k();
            if (dVar2.f3338d0 != 8) {
                int i4 = dVar2.f3354m;
                if (i4 == 2) {
                    if (!(dVar instanceof q.e)) {
                        dVar = dVar.Q;
                    }
                    k4 = (int) (dVar2.f3333a0 * 0.5f * dVar.k());
                } else if (i4 == 0) {
                    k4 = c - d4;
                }
                k4 = Math.max(dVar2.f3356p, k4);
                int i5 = dVar2.f3357q;
                if (i5 > 0) {
                    k4 = Math.min(i5, k4);
                }
            }
            int i6 = d4 + ((int) ((f4 * ((c - d4) - k4)) + 0.5f));
            dVar2.x(i6, k4 + i6);
            b(dVar2, interfaceC0062b, z3);
        }
    }

    public static void e(q.d dVar, b.InterfaceC0062b interfaceC0062b) {
        float f4 = dVar.f3335b0;
        q.c cVar = dVar.F;
        int c = cVar.f3322f.c();
        q.c cVar2 = dVar.H;
        int c4 = cVar2.f3322f.c();
        int d4 = cVar.d() + c;
        int d5 = c4 - cVar2.d();
        if (c == c4) {
            f4 = 0.5f;
        } else {
            c = d4;
            c4 = d5;
        }
        int i4 = dVar.i();
        int i5 = (c4 - c) - i4;
        if (c > c4) {
            i5 = (c - c4) - i4;
        }
        int i6 = (int) ((f4 * i5) + 0.5f);
        int i7 = c + i6;
        int i8 = i7 + i4;
        if (c > c4) {
            i7 = c - i6;
            i8 = i7 - i4;
        }
        dVar.y(i7, i8);
        g(dVar, interfaceC0062b);
    }

    public static void f(q.d dVar, b.InterfaceC0062b interfaceC0062b, q.d dVar2) {
        float f4 = dVar2.f3335b0;
        q.c cVar = dVar2.F;
        int d4 = cVar.d() + cVar.f3322f.c();
        q.c cVar2 = dVar2.H;
        int c = cVar2.f3322f.c() - cVar2.d();
        if (c >= d4) {
            int i4 = dVar2.i();
            if (dVar2.f3338d0 != 8) {
                int i5 = dVar2.f3355n;
                if (i5 == 2) {
                    if (!(dVar instanceof q.e)) {
                        dVar = dVar.Q;
                    }
                    i4 = (int) (f4 * 0.5f * dVar.i());
                } else if (i5 == 0) {
                    i4 = c - d4;
                }
                i4 = Math.max(dVar2.f3359s, i4);
                int i6 = dVar2.t;
                if (i6 > 0) {
                    i4 = Math.min(i6, i4);
                }
            }
            int i7 = d4 + ((int) ((f4 * ((c - d4) - i4)) + 0.5f));
            dVar2.y(i7, i4 + i7);
            g(dVar2, interfaceC0062b);
        }
    }

    public static void g(q.d dVar, b.InterfaceC0062b interfaceC0062b) {
        q.c cVar;
        q.c cVar2;
        q.c cVar3;
        q.c cVar4;
        q.c cVar5;
        q.c cVar6;
        if (!(dVar instanceof q.e) && dVar.s() && a(dVar)) {
            q.e.K(dVar, interfaceC0062b, new b.a());
        }
        q.c g = dVar.g(c.a.TOP);
        q.c g4 = dVar.g(c.a.BOTTOM);
        int c = g.c();
        int c4 = g4.c();
        HashSet<q.c> hashSet = g.f3318a;
        if (hashSet != null && g.c) {
            Iterator<q.c> it = hashSet.iterator();
            while (it.hasNext()) {
                q.c next = it.next();
                q.d dVar2 = next.f3320d;
                boolean a4 = a(dVar2);
                if (dVar2.s() && a4) {
                    q.e.K(dVar2, interfaceC0062b, new b.a());
                }
                int i4 = dVar2.P[1];
                q.c cVar7 = dVar2.F;
                q.c cVar8 = dVar2.H;
                if (i4 != 3 || a4) {
                    if (!dVar2.s()) {
                        if (next == cVar7 && cVar8.f3322f == null) {
                            int d4 = cVar7.d() + c;
                            dVar2.y(d4, dVar2.i() + d4);
                        } else if (next == cVar8 && cVar8.f3322f == null) {
                            int d5 = c - cVar8.d();
                            dVar2.y(d5 - dVar2.i(), d5);
                        } else if (next == cVar7 && (cVar4 = cVar8.f3322f) != null && cVar4.c) {
                            e(dVar2, interfaceC0062b);
                        }
                        g(dVar2, interfaceC0062b);
                    }
                } else if (i4 == 3 && dVar2.t >= 0 && dVar2.f3359s >= 0 && (dVar2.f3338d0 == 8 || (dVar2.f3355n == 0 && dVar2.T == 0.0f))) {
                    if (!dVar2.r() && !dVar2.B) {
                        if (((next == cVar7 && (cVar6 = cVar8.f3322f) != null && cVar6.c) || (next == cVar8 && (cVar5 = cVar7.f3322f) != null && cVar5.c)) && !dVar2.r()) {
                            f(dVar, interfaceC0062b, dVar2);
                        }
                    }
                }
            }
        }
        if (dVar instanceof q.f) {
            return;
        }
        HashSet<q.c> hashSet2 = g4.f3318a;
        if (hashSet2 != null && g4.c) {
            Iterator<q.c> it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                q.c next2 = it2.next();
                q.d dVar3 = next2.f3320d;
                boolean a5 = a(dVar3);
                if (dVar3.s() && a5) {
                    q.e.K(dVar3, interfaceC0062b, new b.a());
                }
                q.c cVar9 = dVar3.F;
                q.c cVar10 = dVar3.H;
                boolean z3 = (next2 == cVar9 && (cVar3 = cVar10.f3322f) != null && cVar3.c) || (next2 == cVar10 && (cVar2 = cVar9.f3322f) != null && cVar2.c);
                int i5 = dVar3.P[1];
                if (i5 != 3 || a5) {
                    if (!dVar3.s()) {
                        if (next2 == cVar9 && cVar10.f3322f == null) {
                            int d6 = cVar9.d() + c4;
                            dVar3.y(d6, dVar3.i() + d6);
                        } else if (next2 == cVar10 && cVar9.f3322f == null) {
                            int d7 = c4 - cVar10.d();
                            dVar3.y(d7 - dVar3.i(), d7);
                        } else if (z3 && !dVar3.r()) {
                            e(dVar3, interfaceC0062b);
                        }
                        g(dVar3, interfaceC0062b);
                    }
                } else if (i5 == 3 && dVar3.t >= 0 && dVar3.f3359s >= 0 && (dVar3.f3338d0 == 8 || (dVar3.f3355n == 0 && dVar3.T == 0.0f))) {
                    if (!dVar3.r() && !dVar3.B && z3 && !dVar3.r()) {
                        f(dVar, interfaceC0062b, dVar3);
                    }
                }
            }
        }
        q.c g5 = dVar.g(c.a.BASELINE);
        if (g5.f3318a == null || !g5.c) {
            return;
        }
        int c5 = g5.c();
        Iterator<q.c> it3 = g5.f3318a.iterator();
        while (it3.hasNext()) {
            q.c next3 = it3.next();
            q.d dVar4 = next3.f3320d;
            boolean a6 = a(dVar4);
            if (dVar4.s() && a6) {
                q.e.K(dVar4, interfaceC0062b, new b.a());
            }
            if (dVar4.P[1] != 3 || a6) {
                if (!dVar4.s() && next3 == (cVar = dVar4.I)) {
                    if (dVar4.f3364z) {
                        int i6 = c5 - dVar4.X;
                        int i7 = dVar4.S + i6;
                        dVar4.W = i6;
                        dVar4.F.i(i6);
                        dVar4.H.i(i7);
                        cVar.i(c5);
                        dVar4.f3348j = true;
                    }
                    g(dVar4, interfaceC0062b);
                }
            }
        }
    }
}
