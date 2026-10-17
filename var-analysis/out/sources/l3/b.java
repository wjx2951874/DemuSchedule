package l3;

import d.r;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b<E> {
    private volatile Object _next = null;
    private volatile long _state = 0;

    /* renamed from: a, reason: collision with root package name */
    public final int f2946a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicReferenceArray f2947b;
    public final int c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f2948d;

    /* renamed from: h, reason: collision with root package name */
    public static final a f2945h = new a();
    public static final r g = new r("REMOVE_FROZEN");

    /* renamed from: e, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f2943e = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "_next");

    /* renamed from: f, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f2944f = AtomicLongFieldUpdater.newUpdater(b.class, "_state");

    public static final class a {
    }

    /* renamed from: l3.b$b, reason: collision with other inner class name */
    public static final class C0053b {

        /* renamed from: a, reason: collision with root package name */
        public final int f2949a;

        public C0053b(int i4) {
            this.f2949a = i4;
        }
    }

    public b(int i4, boolean z3) {
        this.c = i4;
        this.f2948d = z3;
        int i5 = i4 - 1;
        this.f2946a = i5;
        this.f2947b = new AtomicReferenceArray(i4);
        if (!(i5 <= 1073741823)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (!((i4 & i5) == 0)) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0056, code lost:
    
        return 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int a(E r16) {
        /*
            r15 = this;
            r6 = r15
            r7 = r16
        L3:
            long r2 = r6._state
            r0 = 3458764513820540928(0x3000000000000000, double:1.727233711018889E-77)
            long r0 = r0 & r2
            r8 = 0
            r4 = 1
            int r5 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r5 == 0) goto L1d
            l3.b$a r0 = l3.b.f2945h
            r0.getClass()
            r0 = 2305843009213693952(0x2000000000000000, double:1.4916681462400413E-154)
            long r0 = r0 & r2
            int r2 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r2 == 0) goto L1c
            r4 = 2
        L1c:
            return r4
        L1d:
            r0 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r0 = r0 & r2
            r10 = 0
            long r0 = r0 >> r10
            int r1 = (int) r0
            r11 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r11 = r11 & r2
            r0 = 30
            long r11 = r11 >> r0
            int r12 = (int) r11
            int r11 = r6.f2946a
            int r5 = r12 + 2
            r5 = r5 & r11
            r13 = r1 & r11
            if (r5 != r13) goto L38
            return r4
        L38:
            boolean r5 = r6.f2948d
            r13 = 1073741823(0x3fffffff, float:1.9999999)
            if (r5 != 0) goto L57
            java.util.concurrent.atomic.AtomicReferenceArray r5 = r6.f2947b
            r14 = r12 & r11
            java.lang.Object r5 = r5.get(r14)
            if (r5 == 0) goto L57
            int r0 = r6.c
            r2 = 1024(0x400, float:1.435E-42)
            if (r0 < r2) goto L56
            int r12 = r12 - r1
            r1 = r12 & r13
            int r0 = r0 >> 1
            if (r1 <= r0) goto L3
        L56:
            return r4
        L57:
            int r1 = r12 + 1
            r1 = r1 & r13
            java.util.concurrent.atomic.AtomicLongFieldUpdater r4 = l3.b.f2944f
            l3.b$a r5 = l3.b.f2945h
            r5.getClass()
            r13 = -1152921503533105153(0xf00000003fffffff, double:-3.1050369248997324E231)
            long r13 = r13 & r2
            long r8 = (long) r1
            long r0 = r8 << r0
            long r8 = r13 | r0
            r0 = r4
            r1 = r15
            r4 = r8
            boolean r0 = r0.compareAndSet(r1, r2, r4)
            if (r0 == 0) goto L3
            java.util.concurrent.atomic.AtomicReferenceArray r0 = r6.f2947b
            r1 = r12 & r11
            r0.set(r1, r7)
            r0 = r6
        L7d:
            long r1 = r0._state
            r3 = 1152921504606846976(0x1000000000000000, double:1.2882297539194267E-231)
            long r1 = r1 & r3
            r3 = 0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 != 0) goto L89
            goto La8
        L89:
            l3.b r0 = r0.e()
            java.util.concurrent.atomic.AtomicReferenceArray r1 = r0.f2947b
            int r2 = r0.f2946a
            r2 = r2 & r12
            java.lang.Object r5 = r1.get(r2)
            boolean r8 = r5 instanceof l3.b.C0053b
            if (r8 == 0) goto La4
            l3.b$b r5 = (l3.b.C0053b) r5
            int r5 = r5.f2949a
            if (r5 != r12) goto La4
            r1.set(r2, r7)
            goto La5
        La4:
            r0 = 0
        La5:
            if (r0 == 0) goto La8
            goto L7d
        La8:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: l3.b.a(java.lang.Object):int");
    }

    public final boolean b() {
        long j4;
        do {
            j4 = this._state;
            if ((j4 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j4) != 0) {
                return false;
            }
        } while (!f2944f.compareAndSet(this, j4, j4 | 2305843009213693952L));
        return true;
    }

    public final int c() {
        long j4 = this._state;
        return 1073741823 & (((int) ((j4 & 1152921503533105152L) >> 30)) - ((int) ((1073741823 & j4) >> 0)));
    }

    public final boolean d() {
        long j4 = this._state;
        return ((int) ((1073741823 & j4) >> 0)) == ((int) ((j4 & 1152921503533105152L) >> 30));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final b<E> e() {
        long j4;
        while (true) {
            j4 = this._state;
            if ((j4 & 1152921504606846976L) != 0) {
                break;
            }
            long j5 = j4 | 1152921504606846976L;
            if (f2944f.compareAndSet(this, j4, j5)) {
                j4 = j5;
                break;
            }
        }
        while (true) {
            b<E> bVar = (b) this._next;
            if (bVar != null) {
                return bVar;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2943e;
            b bVar2 = new b(this.c * 2, this.f2948d);
            int i4 = (int) ((1073741823 & j4) >> 0);
            int i5 = (int) ((1152921503533105152L & j4) >> 30);
            while (true) {
                int i6 = this.f2946a;
                int i7 = i4 & i6;
                if (i7 == (i6 & i5)) {
                    break;
                }
                Object obj = this.f2947b.get(i7);
                if (obj == null) {
                    obj = new C0053b(i4);
                }
                bVar2.f2947b.set(bVar2.f2946a & i4, obj);
                i4++;
            }
            f2945h.getClass();
            bVar2._state = (-1152921504606846977L) & j4;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, bVar2) && atomicReferenceFieldUpdater.get(this) == null) {
            }
        }
    }

    public final Object f() {
        while (true) {
            long j4 = this._state;
            if ((j4 & 1152921504606846976L) != 0) {
                return g;
            }
            int i4 = (int) ((j4 & 1073741823) >> 0);
            int i5 = this.f2946a;
            int i6 = ((int) ((1152921503533105152L & j4) >> 30)) & i5;
            int i7 = i5 & i4;
            if (i6 == i7) {
                return null;
            }
            Object obj = this.f2947b.get(i7);
            if (obj == null) {
                if (this.f2948d) {
                    return null;
                }
            } else {
                if (obj instanceof C0053b) {
                    return null;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = f2944f;
                f2945h.getClass();
                long j5 = ((i4 + 1) & 1073741823) << 0;
                if (atomicLongFieldUpdater.compareAndSet(this, j4, (j4 & (-1073741824)) | j5)) {
                    this.f2947b.set(this.f2946a & i4, null);
                    return obj;
                }
                if (this.f2948d) {
                    b<E> bVar = this;
                    while (true) {
                        long j6 = bVar._state;
                        int i8 = (int) ((j6 & 1073741823) >> 0);
                        if ((j6 & 1152921504606846976L) != 0) {
                            bVar = bVar.e();
                        } else {
                            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f2944f;
                            f2945h.getClass();
                            if (atomicLongFieldUpdater2.compareAndSet(bVar, j6, (j6 & (-1073741824)) | j5)) {
                                bVar.f2947b.set(bVar.f2946a & i8, null);
                                bVar = null;
                            } else {
                                continue;
                            }
                        }
                        if (bVar == null) {
                            return obj;
                        }
                    }
                }
            }
        }
    }
}
