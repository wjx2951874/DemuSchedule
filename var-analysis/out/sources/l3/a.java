package l3;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.scheduling.g;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class a<E> {

    /* renamed from: a, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f2942a = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "_cur");
    private volatile Object _cur = new b(8, false);

    public final boolean a(g gVar) {
        while (true) {
            b bVar = (b) this._cur;
            int a4 = bVar.a(gVar);
            if (a4 == 0) {
                return true;
            }
            if (a4 == 1) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2942a;
                b<E> e4 = bVar.e();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, bVar, e4) && atomicReferenceFieldUpdater.get(this) == bVar) {
                }
            } else if (a4 == 2) {
                return false;
            }
        }
    }

    public final void b() {
        while (true) {
            b bVar = (b) this._cur;
            if (bVar.b()) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2942a;
            b<E> e4 = bVar.e();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, bVar, e4) && atomicReferenceFieldUpdater.get(this) == bVar) {
            }
        }
    }

    public final int c() {
        return ((b) this._cur).c();
    }

    public final E d() {
        while (true) {
            b bVar = (b) this._cur;
            E e4 = (E) bVar.f();
            if (e4 != b.g) {
                return e4;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2942a;
            b<E> e5 = bVar.e();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, bVar, e5) && atomicReferenceFieldUpdater.get(this) == bVar) {
            }
        }
    }
}
