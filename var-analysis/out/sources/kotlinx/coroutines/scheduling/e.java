package kotlinx.coroutines.scheduling;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class e extends j3.i implements h, Executor {

    /* renamed from: i, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f2886i = AtomicIntegerFieldUpdater.newUpdater(e.class, "inFlightTasks");

    /* renamed from: e, reason: collision with root package name */
    public final c f2888e;

    /* renamed from: f, reason: collision with root package name */
    public final int f2889f;
    public final String g = "Dispatchers.IO";

    /* renamed from: h, reason: collision with root package name */
    public final int f2890h = 1;

    /* renamed from: d, reason: collision with root package name */
    public final ConcurrentLinkedQueue<Runnable> f2887d = new ConcurrentLinkedQueue<>();
    private volatile int inFlightTasks = 0;

    public e(b bVar, int i4) {
        this.f2888e = bVar;
        this.f2889f = i4;
    }

    public final void a(Runnable runnable, boolean z3) {
        g iVar;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f2886i;
            int incrementAndGet = atomicIntegerFieldUpdater.incrementAndGet(this);
            int i4 = this.f2889f;
            if (incrementAndGet <= i4) {
                a aVar = this.f2888e.f2885d;
                try {
                    aVar.b(runnable, this, z3);
                    return;
                } catch (RejectedExecutionException unused) {
                    j3.d dVar = j3.d.g;
                    aVar.getClass();
                    j.f2896e.getClass();
                    long nanoTime = System.nanoTime();
                    if (runnable instanceof g) {
                        iVar = (g) runnable;
                        iVar.c = nanoTime;
                        iVar.f2891d = this;
                    } else {
                        iVar = new i(runnable, nanoTime, this);
                    }
                    dVar.c(iVar);
                    return;
                }
            }
            ConcurrentLinkedQueue<Runnable> concurrentLinkedQueue = this.f2887d;
            concurrentLinkedQueue.add(runnable);
            if (atomicIntegerFieldUpdater.decrementAndGet(this) >= i4) {
                return;
            } else {
                runnable = concurrentLinkedQueue.poll();
            }
        } while (runnable != null);
    }

    @Override // kotlinx.coroutines.scheduling.h
    public final int b() {
        return this.f2890h;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Close cannot be invoked on LimitingBlockingDispatcher".toString());
    }

    @Override // kotlinx.coroutines.scheduling.h
    public final void e() {
        g iVar;
        ConcurrentLinkedQueue<Runnable> concurrentLinkedQueue = this.f2887d;
        Runnable poll = concurrentLinkedQueue.poll();
        if (poll == null) {
            f2886i.decrementAndGet(this);
            Runnable poll2 = concurrentLinkedQueue.poll();
            if (poll2 != null) {
                a(poll2, true);
                return;
            }
            return;
        }
        a aVar = this.f2888e.f2885d;
        try {
            aVar.b(poll, this, true);
        } catch (RejectedExecutionException unused) {
            j3.d dVar = j3.d.g;
            aVar.getClass();
            j.f2896e.getClass();
            long nanoTime = System.nanoTime();
            if (poll instanceof g) {
                iVar = (g) poll;
                iVar.c = nanoTime;
                iVar.f2891d = this;
            } else {
                iVar = new i(poll, nanoTime, this);
            }
            dVar.c(iVar);
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        a(runnable, false);
    }

    @Override // j3.c
    public final String toString() {
        String str = this.g;
        if (str != null) {
            return str;
        }
        return super.toString() + "[dispatcher = " + this.f2888e + ']';
    }
}
