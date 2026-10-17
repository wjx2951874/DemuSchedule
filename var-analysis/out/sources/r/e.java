package r;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import r.b;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final q.e f3460a;

    /* renamed from: d, reason: collision with root package name */
    public final q.e f3462d;

    /* renamed from: f, reason: collision with root package name */
    public b.InterfaceC0062b f3464f;
    public final b.a g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList<m> f3465h;

    /* renamed from: b, reason: collision with root package name */
    public boolean f3461b = true;
    public boolean c = true;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList<p> f3463e = new ArrayList<>();

    public e(q.e eVar) {
        new ArrayList();
        this.f3464f = null;
        this.g = new b.a();
        this.f3465h = new ArrayList<>();
        this.f3460a = eVar;
        this.f3462d = eVar;
    }

    public final void a(f fVar, int i4, int i5, ArrayList arrayList, m mVar) {
        p pVar = fVar.f3468d;
        if (pVar.c == null) {
            q.e eVar = this.f3460a;
            if (pVar == eVar.f3337d || pVar == eVar.f3339e) {
                return;
            }
            if (mVar == null) {
                mVar = new m(pVar);
                arrayList.add(mVar);
            }
            pVar.c = mVar;
            mVar.f3480b.add(pVar);
            f fVar2 = pVar.f3493h;
            Iterator it = fVar2.f3474k.iterator();
            while (it.hasNext()) {
                d dVar = (d) it.next();
                if (dVar instanceof f) {
                    a((f) dVar, i4, 0, arrayList, mVar);
                }
            }
            f fVar3 = pVar.f3494i;
            Iterator it2 = fVar3.f3474k.iterator();
            while (it2.hasNext()) {
                d dVar2 = (d) it2.next();
                if (dVar2 instanceof f) {
                    a((f) dVar2, i4, 1, arrayList, mVar);
                }
            }
            if (i4 == 1 && (pVar instanceof n)) {
                Iterator it3 = ((n) pVar).f3481k.f3474k.iterator();
                while (it3.hasNext()) {
                    d dVar3 = (d) it3.next();
                    if (dVar3 instanceof f) {
                        a((f) dVar3, i4, 2, arrayList, mVar);
                    }
                }
            }
            Iterator it4 = fVar2.f3475l.iterator();
            while (it4.hasNext()) {
                a((f) it4.next(), i4, 0, arrayList, mVar);
            }
            Iterator it5 = fVar3.f3475l.iterator();
            while (it5.hasNext()) {
                a((f) it5.next(), i4, 1, arrayList, mVar);
            }
            if (i4 == 1 && (pVar instanceof n)) {
                Iterator it6 = ((n) pVar).f3481k.f3475l.iterator();
                while (it6.hasNext()) {
                    a((f) it6.next(), i4, 2, arrayList, mVar);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0060, code lost:
    
        if (r2.f3355n == 0) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(q.e r17) {
        /*
            Method dump skipped, instructions count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r.e.b(q.e):void");
    }

    public final void c() {
        p jVar;
        ArrayList<p> arrayList = this.f3463e;
        arrayList.clear();
        q.e eVar = this.f3462d;
        eVar.f3337d.f();
        eVar.f3339e.f();
        arrayList.add(eVar.f3337d);
        arrayList.add(eVar.f3339e);
        Iterator<q.d> it = eVar.f3379m0.iterator();
        HashSet hashSet = null;
        while (it.hasNext()) {
            q.d next = it.next();
            if (next instanceof q.f) {
                jVar = new j(next);
            } else {
                if (next.q()) {
                    if (next.f3334b == null) {
                        next.f3334b = new c(next, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(next.f3334b);
                } else {
                    arrayList.add(next.f3337d);
                }
                if (next.r()) {
                    if (next.c == null) {
                        next.c = new c(next, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(next.c);
                } else {
                    arrayList.add(next.f3339e);
                }
                if (next instanceof q.h) {
                    jVar = new k(next);
                }
            }
            arrayList.add(jVar);
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator<p> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            it2.next().f();
        }
        Iterator<p> it3 = arrayList.iterator();
        while (it3.hasNext()) {
            p next2 = it3.next();
            if (next2.f3489b != eVar) {
                next2.d();
            }
        }
        ArrayList<m> arrayList2 = this.f3465h;
        arrayList2.clear();
        q.e eVar2 = this.f3460a;
        e(eVar2.f3337d, 0, arrayList2);
        e(eVar2.f3339e, 1, arrayList2);
        this.f3461b = false;
    }

    public final int d(q.e eVar, int i4) {
        int i5;
        long j4;
        long j5;
        ArrayList<m> arrayList;
        long j6;
        long j7;
        long j8;
        float f4;
        q.e eVar2 = eVar;
        ArrayList<m> arrayList2 = this.f3465h;
        int size = arrayList2.size();
        int i6 = 0;
        long j9 = 0;
        while (i6 < size) {
            p pVar = arrayList2.get(i6).f3479a;
            if (!(pVar instanceof c) ? !(i4 != 0 ? (pVar instanceof n) : (pVar instanceof l)) : ((c) pVar).f3492f != i4) {
                f fVar = (i4 == 0 ? eVar2.f3337d : eVar2.f3339e).f3493h;
                f fVar2 = (i4 == 0 ? eVar2.f3337d : eVar2.f3339e).f3494i;
                boolean contains = pVar.f3493h.f3475l.contains(fVar);
                f fVar3 = pVar.f3494i;
                boolean contains2 = fVar3.f3475l.contains(fVar2);
                long j10 = pVar.j();
                f fVar4 = pVar.f3493h;
                if (contains && contains2) {
                    long b4 = m.b(fVar4, 0L);
                    ArrayList<m> arrayList3 = arrayList2;
                    i5 = size;
                    long a4 = m.a(fVar3, 0L);
                    long j11 = b4 - j10;
                    int i7 = fVar3.f3470f;
                    j6 = j9;
                    arrayList = arrayList3;
                    if (j11 >= (-i7)) {
                        j11 += i7;
                    }
                    long j12 = (-a4) - j10;
                    long j13 = fVar4.f3470f;
                    long j14 = j12 - j13;
                    if (j14 >= j13) {
                        j14 -= j13;
                    }
                    q.d dVar = pVar.f3489b;
                    if (i4 == 0) {
                        f4 = dVar.f3333a0;
                    } else if (i4 == 1) {
                        f4 = dVar.f3335b0;
                    } else {
                        dVar.getClass();
                        f4 = -1.0f;
                    }
                    float f5 = f4 > 0.0f ? (long) ((j11 / (1.0f - f4)) + (j14 / f4)) : 0L;
                    j5 = (fVar4.f3470f + ((((long) ((f5 * f4) + 0.5f)) + j10) + ((long) (((1.0f - f4) * f5) + 0.5f)))) - fVar3.f3470f;
                } else {
                    i5 = size;
                    j6 = j9;
                    arrayList = arrayList2;
                    if (contains) {
                        j8 = m.b(fVar4, fVar4.f3470f);
                        j7 = fVar4.f3470f + j10;
                    } else if (contains2) {
                        j7 = (-fVar3.f3470f) + j10;
                        j8 = -m.a(fVar3, fVar3.f3470f);
                    } else {
                        j5 = (pVar.j() + fVar4.f3470f) - fVar3.f3470f;
                    }
                    j5 = Math.max(j8, j7);
                }
                j4 = j6;
            } else {
                i5 = size;
                j4 = j9;
                j5 = 0;
                arrayList = arrayList2;
            }
            i6++;
            arrayList2 = arrayList;
            size = i5;
            j9 = Math.max(j4, j5);
            eVar2 = eVar;
        }
        return (int) j9;
    }

    public final void e(p pVar, int i4, ArrayList<m> arrayList) {
        f fVar;
        f fVar2;
        f fVar3;
        Iterator it = pVar.f3493h.f3474k.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            fVar = pVar.f3494i;
            if (!hasNext) {
                break;
            }
            d dVar = (d) it.next();
            if (dVar instanceof f) {
                fVar3 = (f) dVar;
            } else if (dVar instanceof p) {
                fVar3 = ((p) dVar).f3493h;
            }
            a(fVar3, i4, 0, arrayList, null);
        }
        Iterator it2 = fVar.f3474k.iterator();
        while (it2.hasNext()) {
            d dVar2 = (d) it2.next();
            if (dVar2 instanceof f) {
                fVar2 = (f) dVar2;
            } else if (dVar2 instanceof p) {
                fVar2 = ((p) dVar2).f3494i;
            }
            a(fVar2, i4, 1, arrayList, null);
        }
        if (i4 == 1) {
            Iterator it3 = ((n) pVar).f3481k.f3474k.iterator();
            while (it3.hasNext()) {
                d dVar3 = (d) it3.next();
                if (dVar3 instanceof f) {
                    a((f) dVar3, i4, 2, arrayList, null);
                }
            }
        }
    }

    public final void f(q.d dVar, int i4, int i5, int i6, int i7) {
        b.a aVar = this.g;
        aVar.f3450a = i4;
        aVar.f3451b = i6;
        aVar.c = i5;
        aVar.f3452d = i7;
        ((ConstraintLayout.b) this.f3464f).b(dVar, aVar);
        dVar.C(aVar.f3453e);
        dVar.z(aVar.f3454f);
        dVar.f3364z = aVar.f3455h;
        int i8 = aVar.g;
        dVar.X = i8;
        dVar.f3364z = i8 > 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x006c, code lost:
    
        if (r10 == 3) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008b, code lost:
    
        r2.d(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0088, code lost:
    
        r2.f3476m = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0086, code lost:
    
        if (r8 == 3) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g() {
        /*
            r13 = this;
            q.e r0 = r13.f3460a
            java.util.ArrayList<q.d> r0 = r0.f3379m0
            java.util.Iterator r0 = r0.iterator()
        L8:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto La1
            java.lang.Object r1 = r0.next()
            q.d r1 = (q.d) r1
            boolean r2 = r1.f3332a
            if (r2 == 0) goto L19
            goto L8
        L19:
            int[] r2 = r1.P
            r3 = 0
            r8 = r2[r3]
            r9 = 1
            r10 = r2[r9]
            int r2 = r1.f3354m
            int r4 = r1.f3355n
            r5 = 2
            r11 = 3
            if (r8 == r5) goto L30
            if (r8 != r11) goto L2e
            if (r2 != r9) goto L2e
            goto L30
        L2e:
            r2 = 0
            goto L31
        L30:
            r2 = 1
        L31:
            if (r10 == r5) goto L37
            if (r10 != r11) goto L38
            if (r4 != r9) goto L38
        L37:
            r3 = 1
        L38:
            r.l r4 = r1.f3337d
            r.g r4 = r4.f3491e
            boolean r5 = r4.f3473j
            r.n r6 = r1.f3339e
            r.g r6 = r6.f3491e
            boolean r7 = r6.f3473j
            r12 = 1
            if (r5 == 0) goto L55
            if (r7 == 0) goto L55
            int r5 = r4.g
            int r7 = r6.g
            r6 = 1
            r2 = r13
            r3 = r1
            r4 = r6
            r2.f(r3, r4, r5, r6, r7)
            goto L8e
        L55:
            if (r5 == 0) goto L6f
            if (r3 == 0) goto L6f
            int r5 = r4.g
            int r7 = r6.g
            r4 = 1
            r6 = 2
            r2 = r13
            r3 = r1
            r2.f(r3, r4, r5, r6, r7)
            r.n r2 = r1.f3339e
            r.g r2 = r2.f3491e
            int r3 = r1.i()
            if (r10 != r11) goto L8b
            goto L88
        L6f:
            if (r7 == 0) goto L90
            if (r2 == 0) goto L90
            int r5 = r4.g
            int r7 = r6.g
            r4 = 2
            r2 = r13
            r3 = r1
            r6 = r12
            r2.f(r3, r4, r5, r6, r7)
            r.l r2 = r1.f3337d
            r.g r2 = r2.f3491e
            int r3 = r1.k()
            if (r8 != r11) goto L8b
        L88:
            r2.f3476m = r3
            goto L90
        L8b:
            r2.d(r3)
        L8e:
            r1.f3332a = r9
        L90:
            boolean r2 = r1.f3332a
            if (r2 == 0) goto L8
            r.n r2 = r1.f3339e
            r.a r2 = r2.f3482l
            if (r2 == 0) goto L8
            int r1 = r1.X
            r2.d(r1)
            goto L8
        La1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: r.e.g():void");
    }
}
