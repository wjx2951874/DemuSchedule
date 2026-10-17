package h3;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a<T> implements b<T> {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference<b<T>> f2604a;

    public a(f fVar) {
        this.f2604a = new AtomicReference<>(fVar);
    }

    @Override // h3.b
    public final Iterator<T> iterator() {
        b<T> andSet = this.f2604a.getAndSet(null);
        if (andSet != null) {
            return andSet.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
