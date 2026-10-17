package v2;

import java.util.Iterator;
import java.util.NoSuchElementException;
import v2.n;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public abstract class b<T> implements Iterator<T>, d3.a {
    public int c = 2;

    /* renamed from: d, reason: collision with root package name */
    public T f3819d;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i4 = this.c;
        if (!(i4 != 4)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        int b4 = p.g.b(i4);
        if (b4 != 0) {
            if (b4 == 2) {
                return false;
            }
            this.c = 4;
            n.a aVar = (n.a) this;
            int i5 = aVar.f3827e;
            if (i5 == 0) {
                aVar.c = 3;
            } else {
                n<T> nVar = aVar.g;
                Object[] objArr = nVar.c;
                int i6 = aVar.f3828f;
                aVar.f3819d = (T) objArr[i6];
                aVar.c = 1;
                aVar.f3828f = (i6 + 1) % nVar.f3824d;
                aVar.f3827e = i5 - 1;
            }
            if (this.c != 1) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.c = 2;
        return this.f3819d;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
