package v2;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public abstract class c<E> extends v2.a<E> implements List<E> {

    public class a implements Iterator<E>, d3.a {
        public int c;

        public a() {
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.c < c.this.a();
        }

        @Override // java.util.Iterator
        public final E next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int i4 = this.c;
            this.c = i4 + 1;
            return c.this.get(i4);
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public class b extends c<E>.a implements ListIterator<E> {
        public b(int i4) {
            super();
            int a4 = c.this.a();
            if (i4 >= 0 && i4 <= a4) {
                this.c = i4;
                return;
            }
            throw new IndexOutOfBoundsException("index: " + i4 + ", size: " + a4);
        }

        @Override // java.util.ListIterator
        public final void add(E e4) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.c > 0;
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.c;
        }

        @Override // java.util.ListIterator
        public final E previous() {
            if (!hasPrevious()) {
                throw new NoSuchElementException();
            }
            int i4 = this.c - 1;
            this.c = i4;
            return c.this.get(i4);
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.c - 1;
        }

        @Override // java.util.ListIterator
        public final void set(E e4) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* renamed from: v2.c$c, reason: collision with other inner class name */
    public static final class C0071c<E> extends c<E> implements RandomAccess {
        public final c<E> c;

        /* renamed from: d, reason: collision with root package name */
        public final int f3822d;

        /* renamed from: e, reason: collision with root package name */
        public final int f3823e;

        /* JADX WARN: Multi-variable type inference failed */
        public C0071c(c<? extends E> cVar, int i4, int i5) {
            c3.b.e(cVar, "list");
            this.c = cVar;
            this.f3822d = i4;
            int a4 = cVar.a();
            if (i4 < 0 || i5 > a4) {
                throw new IndexOutOfBoundsException("fromIndex: " + i4 + ", toIndex: " + i5 + ", size: " + a4);
            }
            if (i4 <= i5) {
                this.f3823e = i5 - i4;
                return;
            }
            throw new IllegalArgumentException("fromIndex: " + i4 + " > toIndex: " + i5);
        }

        @Override // v2.a
        public final int a() {
            return this.f3823e;
        }

        @Override // v2.c, java.util.List
        public final E get(int i4) {
            int i5 = this.f3823e;
            if (i4 >= 0 && i4 < i5) {
                return this.c.get(this.f3822d + i4);
            }
            throw new IndexOutOfBoundsException("index: " + i4 + ", size: " + i5);
        }
    }

    @Override // java.util.List
    public final void add(int i4, E e4) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int i4, Collection<? extends E> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        Collection collection = (Collection) obj;
        c3.b.e(collection, "other");
        if (size() == collection.size()) {
            Iterator<E> it = collection.iterator();
            Iterator<E> it2 = iterator();
            while (it2.hasNext()) {
                if (!c3.b.a(it2.next(), it.next())) {
                }
            }
            return true;
        }
        return false;
    }

    public abstract E get(int i4);

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        Iterator<E> it = iterator();
        int i4 = 1;
        while (it.hasNext()) {
            E next = it.next();
            i4 = (i4 * 31) + (next != null ? next.hashCode() : 0);
        }
        return i4;
    }

    public int indexOf(E e4) {
        Iterator<E> it = iterator();
        int i4 = 0;
        while (it.hasNext()) {
            if (c3.b.a(it.next(), e4)) {
                return i4;
            }
            i4++;
        }
        return -1;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<E> iterator() {
        return new a();
    }

    public int lastIndexOf(E e4) {
        ListIterator<E> listIterator = listIterator(size());
        while (listIterator.hasPrevious()) {
            if (c3.b.a(listIterator.previous(), e4)) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator<E> listIterator() {
        return new b(0);
    }

    @Override // java.util.List
    public final ListIterator<E> listIterator(int i4) {
        return new b(i4);
    }

    @Override // java.util.List
    public final E remove(int i4) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final E set(int i4, E e4) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final List<E> subList(int i4, int i5) {
        return new C0071c(this, i4, i5);
    }
}
