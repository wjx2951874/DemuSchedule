package kotlinx.coroutines.scheduling;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class k {

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f2897b = AtomicReferenceFieldUpdater.newUpdater(k.class, Object.class, "lastScheduledTask");
    public static final AtomicIntegerFieldUpdater c = AtomicIntegerFieldUpdater.newUpdater(k.class, "producerIndex");

    /* renamed from: d, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f2898d = AtomicIntegerFieldUpdater.newUpdater(k.class, "consumerIndex");

    /* renamed from: e, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f2899e = AtomicIntegerFieldUpdater.newUpdater(k.class, "blockingTasksInBuffer");

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReferenceArray<g> f2900a = new AtomicReferenceArray<>(128);
    private volatile Object lastScheduledTask = null;
    private volatile int producerIndex = 0;
    private volatile int consumerIndex = 0;
    private volatile int blockingTasksInBuffer = 0;

    public final g a(g gVar, boolean z3) {
        if (z3) {
            return b(gVar);
        }
        g gVar2 = (g) f2897b.getAndSet(this, gVar);
        if (gVar2 != null) {
            return b(gVar2);
        }
        return null;
    }

    public final g b(g gVar) {
        if (gVar.f2891d.b() == 1) {
            f2899e.incrementAndGet(this);
        }
        if (this.producerIndex - this.consumerIndex == 127) {
            return gVar;
        }
        int i4 = this.producerIndex & 127;
        while (this.f2900a.get(i4) != null) {
            Thread.yield();
        }
        this.f2900a.lazySet(i4, gVar);
        c.incrementAndGet(this);
        return null;
    }

    public final int c() {
        return this.lastScheduledTask != null ? (this.producerIndex - this.consumerIndex) + 1 : this.producerIndex - this.consumerIndex;
    }

    public final g d() {
        g gVar = (g) f2897b.getAndSet(this, null);
        return gVar != null ? gVar : e();
    }

    public final g e() {
        g andSet;
        while (true) {
            int i4 = this.consumerIndex;
            if (i4 - this.producerIndex == 0) {
                return null;
            }
            int i5 = i4 & 127;
            if (f2898d.compareAndSet(this, i4, i4 + 1) && (andSet = this.f2900a.getAndSet(i5, null)) != null) {
                if (andSet.f2891d.b() == 1) {
                    f2899e.decrementAndGet(this);
                }
                return andSet;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0049, code lost:
    
        return g(r9, true);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long f(kotlinx.coroutines.scheduling.k r9) {
        /*
            r8 = this;
            int r0 = r9.consumerIndex
            int r1 = r9.producerIndex
            java.util.concurrent.atomic.AtomicReferenceArray<kotlinx.coroutines.scheduling.g> r2 = r9.f2900a
        L6:
            r3 = 1
            if (r0 == r1) goto L45
            r4 = r0 & 127(0x7f, float:1.78E-43)
            int r5 = r9.blockingTasksInBuffer
            if (r5 != 0) goto L10
            goto L45
        L10:
            java.lang.Object r5 = r2.get(r4)
            kotlinx.coroutines.scheduling.g r5 = (kotlinx.coroutines.scheduling.g) r5
            if (r5 == 0) goto L42
            kotlinx.coroutines.scheduling.h r6 = r5.f2891d
            int r6 = r6.b()
            r7 = 0
            if (r6 != r3) goto L23
            r6 = 1
            goto L24
        L23:
            r6 = 0
        L24:
            if (r6 == 0) goto L42
        L26:
            r6 = 0
            boolean r6 = r2.compareAndSet(r4, r5, r6)
            if (r6 == 0) goto L2e
            goto L35
        L2e:
            java.lang.Object r6 = r2.get(r4)
            if (r6 == r5) goto L26
            r3 = 0
        L35:
            if (r3 == 0) goto L42
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = kotlinx.coroutines.scheduling.k.f2899e
            r0.decrementAndGet(r9)
            r8.a(r5, r7)
            r0 = -1
            return r0
        L42:
            int r0 = r0 + 1
            goto L6
        L45:
            long r0 = r8.g(r9, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.scheduling.k.f(kotlinx.coroutines.scheduling.k):long");
    }

    public final long g(k kVar, boolean z3) {
        g gVar;
        boolean z4;
        do {
            gVar = (g) kVar.lastScheduledTask;
            if (gVar == null) {
                return -2L;
            }
            z4 = true;
            if (z3) {
                if (!(gVar.f2891d.b() == 1)) {
                    return -2L;
                }
            }
            j.f2896e.getClass();
            long nanoTime = System.nanoTime() - gVar.c;
            long j4 = j.f2893a;
            if (nanoTime >= j4) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2897b;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(kVar, gVar, null)) {
                        break;
                    }
                    if (atomicReferenceFieldUpdater.get(kVar) != gVar) {
                        z4 = false;
                        break;
                    }
                }
            } else {
                return j4 - nanoTime;
            }
        } while (!z4);
        a(gVar, false);
        return -1L;
    }
}
