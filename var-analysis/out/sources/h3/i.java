package h3;

import java.util.Iterator;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class i<T, R> implements b<R> {

    /* renamed from: a, reason: collision with root package name */
    public final b<T> f2608a;

    /* renamed from: b, reason: collision with root package name */
    public final b3.b<T, R> f2609b;

    public static final class a implements Iterator<R>, d3.a {
        public final Iterator<T> c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ i<T, R> f2610d;

        public a(i<T, R> iVar) {
            this.f2610d = iVar;
            this.c = iVar.f2608a.iterator();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.c.hasNext();
        }

        @Override // java.util.Iterator
        public final R next() {
            return (R) this.f2610d.f2609b.c(this.c.next());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public i(i3.b bVar, i3.i iVar) {
        this.f2608a = bVar;
        this.f2609b = iVar;
    }

    @Override // h3.b
    public final Iterator<R> iterator() {
        return new a(this);
    }
}
