package kotlinx.coroutines.scheduling;

import androidx.navigation.s;
import d.r;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.LockSupport;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a implements Executor, Closeable {
    private volatile int _isTerminated;
    public final d c;
    volatile long controlState;

    /* renamed from: d, reason: collision with root package name */
    public final d f2873d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicReferenceArray<C0048a> f2874e;

    /* renamed from: f, reason: collision with root package name */
    public final int f2875f;
    public final int g;

    /* renamed from: h, reason: collision with root package name */
    public final long f2876h;

    /* renamed from: i, reason: collision with root package name */
    public final String f2877i;
    private volatile long parkedWorkersStack;

    /* renamed from: m, reason: collision with root package name */
    public static final r f2872m = new r("NOT_IN_STACK");

    /* renamed from: j, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f2869j = AtomicLongFieldUpdater.newUpdater(a.class, "parkedWorkersStack");

    /* renamed from: k, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f2870k = AtomicLongFieldUpdater.newUpdater(a.class, "controlState");

    /* renamed from: l, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f2871l = AtomicIntegerFieldUpdater.newUpdater(a.class, "_isTerminated");

    /* renamed from: kotlinx.coroutines.scheduling.a$a, reason: collision with other inner class name */
    public final class C0048a extends Thread {

        /* renamed from: j, reason: collision with root package name */
        public static final AtomicIntegerFieldUpdater f2878j = AtomicIntegerFieldUpdater.newUpdater(C0048a.class, "workerCtl");
        public final k c;

        /* renamed from: d, reason: collision with root package name */
        public int f2879d;

        /* renamed from: e, reason: collision with root package name */
        public long f2880e;

        /* renamed from: f, reason: collision with root package name */
        public long f2881f;
        public int g;

        /* renamed from: h, reason: collision with root package name */
        public boolean f2882h;
        private volatile int indexInArray;
        private volatile Object nextParkedWorker;
        volatile int workerCtl;

        public C0048a() {
            throw null;
        }

        public C0048a(int i4) {
            setDaemon(true);
            this.c = new k();
            this.f2879d = 4;
            this.workerCtl = 0;
            this.nextParkedWorker = a.f2872m;
            e3.c.c.getClass();
            Random random = e3.c.f2385d.f2384e.get();
            c3.b.d(random, "implStorage.get()");
            this.g = random.nextInt();
            f(i4);
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x006a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final kotlinx.coroutines.scheduling.g a(boolean r10) {
            /*
                r9 = this;
                int r0 = r9.f2879d
                r1 = 1
                r2 = 0
                if (r0 != r1) goto L7
                goto L2e
            L7:
                kotlinx.coroutines.scheduling.a r0 = kotlinx.coroutines.scheduling.a.this
            L9:
                long r5 = r0.controlState
                r3 = 9223367638808264704(0x7ffffc0000000000, double:NaN)
                long r3 = r3 & r5
                r7 = 42
                long r3 = r3 >> r7
                int r4 = (int) r3
                if (r4 != 0) goto L19
                r0 = 0
                goto L2a
            L19:
                r3 = 4398046511104(0x40000000000, double:2.1729236899484E-311)
                long r7 = r5 - r3
                java.util.concurrent.atomic.AtomicLongFieldUpdater r3 = kotlinx.coroutines.scheduling.a.f2870k
                r4 = r0
                boolean r3 = r3.compareAndSet(r4, r5, r7)
                if (r3 == 0) goto L9
                r0 = 1
            L2a:
                if (r0 == 0) goto L30
                r9.f2879d = r1
            L2e:
                r0 = 1
                goto L31
            L30:
                r0 = 0
            L31:
                if (r0 == 0) goto L6a
                if (r10 == 0) goto L5e
                kotlinx.coroutines.scheduling.a r10 = kotlinx.coroutines.scheduling.a.this
                int r10 = r10.f2875f
                int r10 = r10 * 2
                int r10 = r9.d(r10)
                if (r10 != 0) goto L42
                goto L43
            L42:
                r1 = 0
            L43:
                if (r1 == 0) goto L4c
                kotlinx.coroutines.scheduling.g r10 = r9.e()
                if (r10 == 0) goto L4c
                goto L69
            L4c:
                kotlinx.coroutines.scheduling.k r10 = r9.c
                kotlinx.coroutines.scheduling.g r10 = r10.d()
                if (r10 == 0) goto L55
                goto L69
            L55:
                if (r1 != 0) goto L65
                kotlinx.coroutines.scheduling.g r10 = r9.e()
                if (r10 == 0) goto L65
                goto L69
            L5e:
                kotlinx.coroutines.scheduling.g r10 = r9.e()
                if (r10 == 0) goto L65
                goto L69
            L65:
                kotlinx.coroutines.scheduling.g r10 = r9.i(r2)
            L69:
                return r10
            L6a:
                if (r10 == 0) goto L75
                kotlinx.coroutines.scheduling.k r10 = r9.c
                kotlinx.coroutines.scheduling.g r10 = r10.d()
                if (r10 == 0) goto L75
                goto L7f
            L75:
                kotlinx.coroutines.scheduling.a r10 = kotlinx.coroutines.scheduling.a.this
                kotlinx.coroutines.scheduling.d r10 = r10.f2873d
                java.lang.Object r10 = r10.d()
                kotlinx.coroutines.scheduling.g r10 = (kotlinx.coroutines.scheduling.g) r10
            L7f:
                if (r10 == 0) goto L82
                goto L86
            L82:
                kotlinx.coroutines.scheduling.g r10 = r9.i(r1)
            L86:
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.scheduling.a.C0048a.a(boolean):kotlinx.coroutines.scheduling.g");
        }

        public final int b() {
            return this.indexInArray;
        }

        public final Object c() {
            return this.nextParkedWorker;
        }

        public final int d(int i4) {
            int i5 = this.g;
            int i6 = i5 ^ (i5 << 13);
            int i7 = i6 ^ (i6 >> 17);
            int i8 = i7 ^ (i7 << 5);
            this.g = i8;
            int i9 = i4 - 1;
            return (i9 & i4) == 0 ? i8 & i9 : (i8 & Integer.MAX_VALUE) % i4;
        }

        public final g e() {
            d dVar;
            int d4 = d(2);
            a aVar = a.this;
            if (d4 == 0) {
                g d5 = aVar.c.d();
                if (d5 != null) {
                    return d5;
                }
                dVar = aVar.f2873d;
            } else {
                g d6 = aVar.f2873d.d();
                if (d6 != null) {
                    return d6;
                }
                dVar = aVar.c;
            }
            return dVar.d();
        }

        public final void f(int i4) {
            StringBuilder sb = new StringBuilder();
            sb.append(a.this.f2877i);
            sb.append("-worker-");
            sb.append(i4 == 0 ? "TERMINATED" : String.valueOf(i4));
            setName(sb.toString());
            this.indexInArray = i4;
        }

        public final void g(Object obj) {
            this.nextParkedWorker = obj;
        }

        public final boolean h(int i4) {
            int i5 = this.f2879d;
            boolean z3 = i5 == 1;
            if (z3) {
                a.f2870k.addAndGet(a.this, 4398046511104L);
            }
            if (i5 != i4) {
                this.f2879d = i4;
            }
            return z3;
        }

        public final g i(boolean z3) {
            long g;
            a aVar = a.this;
            int i4 = (int) (aVar.controlState & 2097151);
            if (i4 < 2) {
                return null;
            }
            int d4 = d(i4);
            long j4 = Long.MAX_VALUE;
            for (int i5 = 0; i5 < i4; i5++) {
                d4++;
                if (d4 > i4) {
                    d4 = 1;
                }
                C0048a c0048a = aVar.f2874e.get(d4);
                if (c0048a != null && c0048a != this) {
                    k kVar = this.c;
                    k kVar2 = c0048a.c;
                    if (z3) {
                        g = kVar.f(kVar2);
                    } else {
                        kVar.getClass();
                        g e4 = kVar2.e();
                        if (e4 != null) {
                            kVar.a(e4, false);
                            g = -1;
                        } else {
                            g = kVar.g(kVar2, false);
                        }
                    }
                    if (g == -1) {
                        return kVar.d();
                    }
                    if (g > 0) {
                        j4 = Math.min(j4, g);
                    }
                }
            }
            if (j4 == Long.MAX_VALUE) {
                j4 = 0;
            }
            this.f2881f = j4;
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:102:0x0000 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:95:0x005f A[SYNTHETIC] */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void run() {
            /*
                Method dump skipped, instructions count: 342
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.scheduling.a.C0048a.run():void");
        }
    }

    public a(int i4, int i5, long j4, String str) {
        this.f2875f = i4;
        this.g = i5;
        this.f2876h = j4;
        this.f2877i = str;
        if (!(i4 >= 1)) {
            throw new IllegalArgumentException(("Core pool size " + i4 + " should be at least 1").toString());
        }
        if (!(i5 >= i4)) {
            throw new IllegalArgumentException(("Max pool size " + i5 + " should be greater than or equals to core pool size " + i4).toString());
        }
        if (!(i5 <= 2097150)) {
            throw new IllegalArgumentException(("Max pool size " + i5 + " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (!(j4 > 0)) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j4 + " must be positive").toString());
        }
        this.c = new d();
        this.f2873d = new d();
        this.parkedWorkersStack = 0L;
        this.f2874e = new AtomicReferenceArray<>(i5 + 1);
        this.controlState = i4 << 42;
        this._isTerminated = 0;
    }

    public final int a() {
        synchronized (this.f2874e) {
            if (isTerminated()) {
                return -1;
            }
            long j4 = this.controlState;
            int i4 = (int) (j4 & 2097151);
            int i5 = i4 - ((int) ((j4 & 4398044413952L) >> 21));
            if (i5 < 0) {
                i5 = 0;
            }
            if (i5 >= this.f2875f) {
                return 0;
            }
            if (i4 >= this.g) {
                return 0;
            }
            int i6 = ((int) (this.controlState & 2097151)) + 1;
            if (!(i6 > 0 && this.f2874e.get(i6) == null)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            C0048a c0048a = new C0048a(i6);
            this.f2874e.set(i6, c0048a);
            if (!(i6 == ((int) (2097151 & f2870k.incrementAndGet(this))))) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            c0048a.start();
            return i5 + 1;
        }
    }

    public final void b(Runnable runnable, h hVar, boolean z3) {
        g iVar;
        g gVar;
        j.f2896e.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof g) {
            iVar = (g) runnable;
            iVar.c = nanoTime;
            iVar.f2891d = hVar;
        } else {
            iVar = new i(runnable, nanoTime, hVar);
        }
        Thread currentThread = Thread.currentThread();
        C0048a c0048a = null;
        if (!(currentThread instanceof C0048a)) {
            currentThread = null;
        }
        C0048a c0048a2 = (C0048a) currentThread;
        if (c0048a2 != null && c3.b.a(a.this, this)) {
            c0048a = c0048a2;
        }
        if (c0048a == null || c0048a.f2879d == 5 || (iVar.f2891d.b() == 0 && c0048a.f2879d == 2)) {
            gVar = iVar;
        } else {
            c0048a.f2882h = true;
            gVar = c0048a.c.a(iVar, z3);
        }
        if (gVar != null) {
            if (!(gVar.f2891d.b() == 1 ? this.f2873d : this.c).a(gVar)) {
                throw new RejectedExecutionException(this.f2877i + " was terminated");
            }
        }
        boolean z4 = z3 && c0048a != null;
        if (iVar.f2891d.b() == 0) {
            if (z4 || f() || e(this.controlState)) {
                return;
            }
            f();
            return;
        }
        long addAndGet = f2870k.addAndGet(this, 2097152L);
        if (z4 || f() || e(addAndGet)) {
            return;
        }
        f();
    }

    public final void c(C0048a c0048a) {
        long j4;
        int b4;
        if (c0048a.c() != f2872m) {
            return;
        }
        do {
            j4 = this.parkedWorkersStack;
            b4 = c0048a.b();
            c0048a.g(this.f2874e.get((int) (2097151 & j4)));
        } while (!f2869j.compareAndSet(this, j4, b4 | ((2097152 + j4) & (-2097152))));
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0086, code lost:
    
        if (r1 != null) goto L43;
     */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void close() {
        /*
            r9 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = kotlinx.coroutines.scheduling.a.f2871l
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r9, r1, r2)
            if (r0 != 0) goto Lc
            goto Lbd
        Lc:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            boolean r3 = r0 instanceof kotlinx.coroutines.scheduling.a.C0048a
            r4 = 0
            if (r3 != 0) goto L16
            r0 = r4
        L16:
            kotlinx.coroutines.scheduling.a$a r0 = (kotlinx.coroutines.scheduling.a.C0048a) r0
            if (r0 == 0) goto L23
            kotlinx.coroutines.scheduling.a r3 = kotlinx.coroutines.scheduling.a.this
            boolean r3 = c3.b.a(r3, r9)
            if (r3 == 0) goto L23
            goto L24
        L23:
            r0 = r4
        L24:
            java.util.concurrent.atomic.AtomicReferenceArray<kotlinx.coroutines.scheduling.a$a> r3 = r9.f2874e
            monitor-enter(r3)
            long r5 = r9.controlState     // Catch: java.lang.Throwable -> Lbe
            r7 = 2097151(0x1fffff, double:1.0361303E-317)
            long r5 = r5 & r7
            int r6 = (int) r5
            monitor-exit(r3)
            if (r2 > r6) goto L76
            r3 = 1
        L32:
            java.util.concurrent.atomic.AtomicReferenceArray<kotlinx.coroutines.scheduling.a$a> r5 = r9.f2874e
            java.lang.Object r5 = r5.get(r3)
            c3.b.c(r5)
            kotlinx.coroutines.scheduling.a$a r5 = (kotlinx.coroutines.scheduling.a.C0048a) r5
            if (r5 == r0) goto L71
        L3f:
            boolean r7 = r5.isAlive()
            if (r7 == 0) goto L4e
            java.util.concurrent.locks.LockSupport.unpark(r5)
            r7 = 10000(0x2710, double:4.9407E-320)
            r5.join(r7)
            goto L3f
        L4e:
            kotlinx.coroutines.scheduling.k r5 = r5.c
            kotlinx.coroutines.scheduling.d r7 = r9.f2873d
            r5.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r8 = kotlinx.coroutines.scheduling.k.f2897b
            java.lang.Object r8 = r8.getAndSet(r5, r4)
            kotlinx.coroutines.scheduling.g r8 = (kotlinx.coroutines.scheduling.g) r8
            if (r8 == 0) goto L62
            r7.a(r8)
        L62:
            kotlinx.coroutines.scheduling.g r8 = r5.e()
            if (r8 == 0) goto L6d
            r7.a(r8)
            r8 = 1
            goto L6e
        L6d:
            r8 = 0
        L6e:
            if (r8 == 0) goto L71
            goto L62
        L71:
            if (r3 == r6) goto L76
            int r3 = r3 + 1
            goto L32
        L76:
            kotlinx.coroutines.scheduling.d r1 = r9.f2873d
            r1.b()
            kotlinx.coroutines.scheduling.d r1 = r9.c
            r1.b()
        L80:
            if (r0 == 0) goto L89
            kotlinx.coroutines.scheduling.g r1 = r0.a(r2)
            if (r1 == 0) goto L89
            goto L91
        L89:
            kotlinx.coroutines.scheduling.d r1 = r9.c
            java.lang.Object r1 = r1.d()
            kotlinx.coroutines.scheduling.g r1 = (kotlinx.coroutines.scheduling.g) r1
        L91:
            if (r1 == 0) goto L94
            goto L9c
        L94:
            kotlinx.coroutines.scheduling.d r1 = r9.f2873d
            java.lang.Object r1 = r1.d()
            kotlinx.coroutines.scheduling.g r1 = (kotlinx.coroutines.scheduling.g) r1
        L9c:
            if (r1 == 0) goto Lb1
            r1.run()     // Catch: java.lang.Throwable -> La2
            goto L80
        La2:
            r1 = move-exception
            java.lang.Thread r3 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> Laf
            java.lang.Thread$UncaughtExceptionHandler r4 = r3.getUncaughtExceptionHandler()     // Catch: java.lang.Throwable -> Laf
            r4.uncaughtException(r3, r1)     // Catch: java.lang.Throwable -> Laf
            goto L80
        Laf:
            r0 = move-exception
            throw r0
        Lb1:
            if (r0 == 0) goto Lb7
            r1 = 5
            r0.h(r1)
        Lb7:
            r0 = 0
            r9.parkedWorkersStack = r0
            r9.controlState = r0
        Lbd:
            return
        Lbe:
            r0 = move-exception
            monitor-exit(r3)
            goto Lc2
        Lc1:
            throw r0
        Lc2:
            goto Lc1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.scheduling.a.close():void");
    }

    public final void d(C0048a c0048a, int i4, int i5) {
        while (true) {
            long j4 = this.parkedWorkersStack;
            int i6 = (int) (2097151 & j4);
            long j5 = (2097152 + j4) & (-2097152);
            if (i6 == i4) {
                if (i5 == 0) {
                    C0048a c0048a2 = c0048a;
                    while (true) {
                        Object c = c0048a2.c();
                        if (c == f2872m) {
                            i6 = -1;
                            break;
                        } else {
                            if (c == null) {
                                i6 = 0;
                                break;
                            }
                            c0048a2 = (C0048a) c;
                            i6 = c0048a2.b();
                            if (i6 != 0) {
                                break;
                            }
                        }
                    }
                } else {
                    i6 = i5;
                }
            }
            if (i6 >= 0 && f2869j.compareAndSet(this, j4, j5 | i6)) {
                return;
            }
        }
    }

    public final boolean e(long j4) {
        int i4 = ((int) (2097151 & j4)) - ((int) ((j4 & 4398044413952L) >> 21));
        if (i4 < 0) {
            i4 = 0;
        }
        int i5 = this.f2875f;
        if (i4 < i5) {
            int a4 = a();
            if (a4 == 1 && i5 > 1) {
                a();
            }
            if (a4 > 0) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b(runnable, s.Q, false);
    }

    public final boolean f() {
        r rVar;
        int i4;
        while (true) {
            long j4 = this.parkedWorkersStack;
            C0048a c0048a = this.f2874e.get((int) (2097151 & j4));
            if (c0048a != null) {
                long j5 = (2097152 + j4) & (-2097152);
                C0048a c0048a2 = c0048a;
                while (true) {
                    Object c = c0048a2.c();
                    rVar = f2872m;
                    if (c == rVar) {
                        i4 = -1;
                        break;
                    }
                    if (c == null) {
                        i4 = 0;
                        break;
                    }
                    c0048a2 = (C0048a) c;
                    i4 = c0048a2.b();
                    if (i4 != 0) {
                        break;
                    }
                }
                if (i4 >= 0 && f2869j.compareAndSet(this, j4, i4 | j5)) {
                    c0048a.g(rVar);
                }
            } else {
                c0048a = null;
            }
            if (c0048a == null) {
                return false;
            }
            if (C0048a.f2878j.compareAndSet(c0048a, -1, 0)) {
                LockSupport.unpark(c0048a);
                return true;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean isTerminated() {
        return this._isTerminated;
    }

    public final String toString() {
        StringBuilder sb;
        String str;
        ArrayList arrayList = new ArrayList();
        int length = this.f2874e.length();
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 1; i9 < length; i9++) {
            C0048a c0048a = this.f2874e.get(i9);
            if (c0048a != null) {
                int c = c0048a.c.c();
                int b4 = p.g.b(c0048a.f2879d);
                if (b4 == 0) {
                    i4++;
                    sb = new StringBuilder();
                    sb.append(String.valueOf(c));
                    str = "c";
                } else if (b4 == 1) {
                    i5++;
                    sb = new StringBuilder();
                    sb.append(String.valueOf(c));
                    str = "b";
                } else if (b4 == 2) {
                    i6++;
                } else if (b4 == 3) {
                    i7++;
                    if (c > 0) {
                        sb = new StringBuilder();
                        sb.append(String.valueOf(c));
                        str = "d";
                    }
                } else if (b4 == 4) {
                    i8++;
                }
                sb.append(str);
                arrayList.add(sb.toString());
            }
        }
        long j4 = this.controlState;
        return this.f2877i + '@' + v2.e.h(this) + "[Pool Size {core = " + this.f2875f + ", max = " + this.g + "}, Worker States {CPU = " + i4 + ", blocking = " + i5 + ", parked = " + i6 + ", dormant = " + i7 + ", terminated = " + i8 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.c.c() + ", global blocking queue size = " + this.f2873d.c() + ", Control State {created workers= " + ((int) (2097151 & j4)) + ", blocking tasks = " + ((int) ((4398044413952L & j4) >> 21)) + ", CPUs acquired = " + (this.f2875f - ((int) ((9223367638808264704L & j4) >> 42))) + "}]";
    }
}
