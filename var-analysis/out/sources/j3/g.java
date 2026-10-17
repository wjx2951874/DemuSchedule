package j3;

import androidx.navigation.s;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public abstract class g extends h {

    /* renamed from: e, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f2826e = AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "_queue");
    private volatile Object _queue = null;
    private volatile Object _delayed = null;
    private volatile int _isCompleted = 0;

    public static abstract class a implements Runnable, Comparable<a>, l3.f {
        public Object c;

        @Override // l3.f
        public final void a(b bVar) {
            if (!(this.c != s.O)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            this.c = bVar;
        }

        @Override // java.lang.Comparable
        public final int compareTo(a aVar) {
            aVar.getClass();
            long j4 = 0 - 0;
            if (j4 > 0) {
                return 1;
            }
            return j4 < 0 ? -1 : 0;
        }

        @Override // l3.f
        public final void setIndex(int i4) {
        }

        public final String toString() {
            return "Delayed[nanos=0]";
        }
    }

    public static final class b extends l3.e<a> {
    }

    static {
        AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "_delayed");
    }

    public final void c(kotlinx.coroutines.scheduling.g gVar) {
        if (!d(gVar)) {
            d.g.c(gVar);
            return;
        }
        Thread a4 = a();
        if (Thread.currentThread() != a4) {
            LockSupport.unpark(a4);
        }
    }

    public final boolean d(Runnable runnable) {
        while (true) {
            Object obj = this._queue;
            boolean z3 = false;
            if (f()) {
                return false;
            }
            if (obj == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2826e;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, null, runnable)) {
                        z3 = true;
                        break;
                    }
                    if (atomicReferenceFieldUpdater.get(this) != null) {
                        break;
                    }
                }
                if (z3) {
                    return true;
                }
            } else if (obj instanceof l3.b) {
                l3.b bVar = (l3.b) obj;
                int a4 = bVar.a(runnable);
                if (a4 == 0) {
                    return true;
                }
                if (a4 == 1) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f2826e;
                    l3.b e4 = bVar.e();
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, obj, e4) && atomicReferenceFieldUpdater2.get(this) == obj) {
                    }
                } else if (a4 == 2) {
                    return false;
                }
            } else {
                if (obj == s.P) {
                    return false;
                }
                l3.b bVar2 = new l3.b(8, true);
                bVar2.a((Runnable) obj);
                bVar2.a(runnable);
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = f2826e;
                while (true) {
                    if (atomicReferenceFieldUpdater3.compareAndSet(this, obj, bVar2)) {
                        z3 = true;
                        break;
                    }
                    if (atomicReferenceFieldUpdater3.get(this) != obj) {
                        break;
                    }
                }
                if (z3) {
                    return true;
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean f() {
        return this._isCompleted;
    }

    public final boolean g() {
        b bVar = (b) this._delayed;
        if (bVar != null && !bVar.a()) {
            return false;
        }
        Object obj = this._queue;
        if (obj != null) {
            if (obj instanceof l3.b) {
                return ((l3.b) obj).d();
            }
            if (obj != s.P) {
                return false;
            }
        }
        return true;
    }

    public final long h() {
        a b4;
        boolean z3;
        b bVar = (b) this._delayed;
        Runnable runnable = null;
        if (bVar != null && !bVar.a()) {
            System.nanoTime();
            synchronized (bVar) {
                bVar.getClass();
            }
        }
        while (true) {
            Object obj = this._queue;
            if (obj == null) {
                break;
            }
            if (obj instanceof l3.b) {
                l3.b bVar2 = (l3.b) obj;
                Object f4 = bVar2.f();
                if (f4 != l3.b.g) {
                    runnable = (Runnable) f4;
                    break;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2826e;
                l3.b e4 = bVar2.e();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, e4) && atomicReferenceFieldUpdater.get(this) == obj) {
                }
            } else {
                if (obj == s.P) {
                    break;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f2826e;
                while (true) {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, obj, null)) {
                        z3 = true;
                        break;
                    }
                    if (atomicReferenceFieldUpdater2.get(this) != obj) {
                        z3 = false;
                        break;
                    }
                }
                if (z3) {
                    runnable = (Runnable) obj;
                    break;
                }
            }
        }
        if (runnable != null) {
            runnable.run();
            return 0L;
        }
        Object obj2 = this._queue;
        if (obj2 != null) {
            if (!(obj2 instanceof l3.b)) {
                if (obj2 != s.P) {
                    return 0L;
                }
                return Long.MAX_VALUE;
            }
            if (!((l3.b) obj2).d()) {
                return 0L;
            }
        }
        b bVar3 = (b) this._delayed;
        if (bVar3 != null && (b4 = bVar3.b()) != null) {
            b4.getClass();
            long nanoTime = 0 - System.nanoTime();
            if (nanoTime < 0) {
                return 0L;
            }
            return nanoTime;
        }
        return Long.MAX_VALUE;
    }

    public final void i() {
        this._queue = null;
        this._delayed = null;
    }
}
