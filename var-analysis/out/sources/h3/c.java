package h3;

import androidx.navigation.s;
import java.util.Iterator;
import java.util.NoSuchElementException;
import v2.o;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class c<T> extends d<T> implements Iterator<T>, x2.d<u2.d>, d3.a {
    public int c;

    /* renamed from: d, reason: collision with root package name */
    public T f2605d;

    /* renamed from: e, reason: collision with root package name */
    public x2.d<? super u2.d> f2606e;

    @Override // x2.d
    public final void a(Object obj) {
        s.C(obj);
        this.c = 4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // h3.d
    public final void b(Object obj, o oVar) {
        this.f2605d = obj;
        this.c = 3;
        this.f2606e = oVar;
    }

    @Override // x2.d
    public final x2.f c() {
        return x2.h.c;
    }

    public final RuntimeException d() {
        int i4 = this.c;
        if (i4 == 4) {
            return new NoSuchElementException();
        }
        if (i4 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.c);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i4;
        while (true) {
            i4 = this.c;
            if (i4 != 0) {
                break;
            }
            this.c = 5;
            x2.d<? super u2.d> dVar = this.f2606e;
            c3.b.c(dVar);
            this.f2606e = null;
            dVar.a(u2.d.f3706a);
        }
        if (i4 == 1) {
            c3.b.c(null);
            throw null;
        }
        if (i4 == 2 || i4 == 3) {
            return true;
        }
        if (i4 == 4) {
            return false;
        }
        throw d();
    }

    @Override // java.util.Iterator
    public final T next() {
        int i4 = this.c;
        if (i4 == 0 || i4 == 1) {
            if (hasNext()) {
                return next();
            }
            throw new NoSuchElementException();
        }
        if (i4 == 2) {
            this.c = 1;
            c3.b.c(null);
            throw null;
        }
        if (i4 != 3) {
            throw d();
        }
        this.c = 0;
        T t = this.f2605d;
        this.f2605d = null;
        return t;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
