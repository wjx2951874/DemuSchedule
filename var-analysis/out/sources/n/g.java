package n;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public abstract class g<K, V> {

    /* renamed from: a, reason: collision with root package name */
    public g<K, V>.b f3059a;

    /* renamed from: b, reason: collision with root package name */
    public g<K, V>.c f3060b;
    public g<K, V>.e c;

    public final class a<T> implements Iterator<T> {
        public final int c;

        /* renamed from: d, reason: collision with root package name */
        public int f3061d;

        /* renamed from: e, reason: collision with root package name */
        public int f3062e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f3063f = false;

        public a(int i4) {
            this.c = i4;
            this.f3061d = g.this.d();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f3062e < this.f3061d;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T t = (T) g.this.b(this.f3062e, this.c);
            this.f3062e++;
            this.f3063f = true;
            return t;
        }

        @Override // java.util.Iterator
        public final void remove() {
            if (!this.f3063f) {
                throw new IllegalStateException();
            }
            int i4 = this.f3062e - 1;
            this.f3062e = i4;
            this.f3061d--;
            this.f3063f = false;
            g.this.h(i4);
        }
    }

    public final class b implements Set<Map.Entry<K, V>> {
        public b() {
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean addAll(Collection<? extends Map.Entry<K, V>> collection) {
            g gVar = g.this;
            int d4 = gVar.d();
            for (Map.Entry<K, V> entry : collection) {
                gVar.g(entry.getKey(), entry.getValue());
            }
            return d4 != gVar.d();
        }

        @Override // java.util.Set, java.util.Collection
        public final void clear() {
            g.this.a();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            g gVar = g.this;
            int e4 = gVar.e(key);
            if (e4 < 0) {
                return false;
            }
            Object b4 = gVar.b(e4, 1);
            Object value = entry.getValue();
            return b4 == value || (b4 != null && b4.equals(value));
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean containsAll(Collection<?> collection) {
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean equals(Object obj) {
            return g.j(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public final int hashCode() {
            g gVar = g.this;
            int i4 = 0;
            for (int d4 = gVar.d() - 1; d4 >= 0; d4--) {
                Object b4 = gVar.b(d4, 0);
                Object b5 = gVar.b(d4, 1);
                i4 += (b4 == null ? 0 : b4.hashCode()) ^ (b5 == null ? 0 : b5.hashCode());
            }
            return i4;
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean isEmpty() {
            return g.this.d() == 0;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new d();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean removeAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean retainAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public final int size() {
            return g.this.d();
        }

        @Override // java.util.Set, java.util.Collection
        public final Object[] toArray() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public final <T> T[] toArray(T[] tArr) {
            throw new UnsupportedOperationException();
        }
    }

    public final class c implements Set<K> {
        public c() {
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean add(K k4) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean addAll(Collection<? extends K> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public final void clear() {
            g.this.a();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean contains(Object obj) {
            return g.this.e(obj) >= 0;
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean containsAll(Collection<?> collection) {
            Map<K, V> c = g.this.c();
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                if (!c.containsKey(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean equals(Object obj) {
            return g.j(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public final int hashCode() {
            g gVar = g.this;
            int i4 = 0;
            for (int d4 = gVar.d() - 1; d4 >= 0; d4--) {
                Object b4 = gVar.b(d4, 0);
                i4 += b4 == null ? 0 : b4.hashCode();
            }
            return i4;
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean isEmpty() {
            return g.this.d() == 0;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public final Iterator<K> iterator() {
            return new a(0);
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean remove(Object obj) {
            g gVar = g.this;
            int e4 = gVar.e(obj);
            if (e4 < 0) {
                return false;
            }
            gVar.h(e4);
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean removeAll(Collection<?> collection) {
            Map<K, V> c = g.this.c();
            int size = c.size();
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                c.remove(it.next());
            }
            return size != c.size();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean retainAll(Collection<?> collection) {
            return g.k(g.this.c(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public final int size() {
            return g.this.d();
        }

        @Override // java.util.Set, java.util.Collection
        public final Object[] toArray() {
            g gVar = g.this;
            int d4 = gVar.d();
            Object[] objArr = new Object[d4];
            for (int i4 = 0; i4 < d4; i4++) {
                objArr[i4] = gVar.b(i4, 0);
            }
            return objArr;
        }

        @Override // java.util.Set, java.util.Collection
        public final <T> T[] toArray(T[] tArr) {
            return (T[]) g.this.l(0, tArr);
        }
    }

    public final class d implements Iterator<Map.Entry<K, V>>, Map.Entry<K, V> {
        public int c;

        /* renamed from: e, reason: collision with root package name */
        public boolean f3065e = false;

        /* renamed from: d, reason: collision with root package name */
        public int f3064d = -1;

        public d() {
            this.c = g.this.d() - 1;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (!this.f3065e) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            int i4 = this.f3064d;
            g gVar = g.this;
            Object b4 = gVar.b(i4, 0);
            if (!(key == b4 || (key != null && key.equals(b4)))) {
                return false;
            }
            Object value = entry.getValue();
            Object b5 = gVar.b(this.f3064d, 1);
            return value == b5 || (value != null && value.equals(b5));
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            if (!this.f3065e) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            return (K) g.this.b(this.f3064d, 0);
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            if (!this.f3065e) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            return (V) g.this.b(this.f3064d, 1);
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f3064d < this.c;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            if (!this.f3065e) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            int i4 = this.f3064d;
            g gVar = g.this;
            Object b4 = gVar.b(i4, 0);
            Object b5 = gVar.b(this.f3064d, 1);
            return (b4 == null ? 0 : b4.hashCode()) ^ (b5 != null ? b5.hashCode() : 0);
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.f3064d++;
            this.f3065e = true;
            return this;
        }

        @Override // java.util.Iterator
        public final void remove() {
            if (!this.f3065e) {
                throw new IllegalStateException();
            }
            g.this.h(this.f3064d);
            this.f3064d--;
            this.c--;
            this.f3065e = false;
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v) {
            if (this.f3065e) {
                return (V) g.this.i(this.f3064d, v);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        public final String toString() {
            return getKey() + "=" + getValue();
        }
    }

    public final class e implements Collection<V> {
        public e() {
        }

        @Override // java.util.Collection
        public final boolean add(V v) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public final boolean addAll(Collection<? extends V> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public final void clear() {
            g.this.a();
        }

        @Override // java.util.Collection
        public final boolean contains(Object obj) {
            return g.this.f(obj) >= 0;
        }

        @Override // java.util.Collection
        public final boolean containsAll(Collection<?> collection) {
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Collection
        public final boolean isEmpty() {
            return g.this.d() == 0;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public final Iterator<V> iterator() {
            return new a(1);
        }

        @Override // java.util.Collection
        public final boolean remove(Object obj) {
            g gVar = g.this;
            int f4 = gVar.f(obj);
            if (f4 < 0) {
                return false;
            }
            gVar.h(f4);
            return true;
        }

        @Override // java.util.Collection
        public final boolean removeAll(Collection<?> collection) {
            g gVar = g.this;
            int d4 = gVar.d();
            int i4 = 0;
            boolean z3 = false;
            while (i4 < d4) {
                if (collection.contains(gVar.b(i4, 1))) {
                    gVar.h(i4);
                    i4--;
                    d4--;
                    z3 = true;
                }
                i4++;
            }
            return z3;
        }

        @Override // java.util.Collection
        public final boolean retainAll(Collection<?> collection) {
            g gVar = g.this;
            int d4 = gVar.d();
            int i4 = 0;
            boolean z3 = false;
            while (i4 < d4) {
                if (!collection.contains(gVar.b(i4, 1))) {
                    gVar.h(i4);
                    i4--;
                    d4--;
                    z3 = true;
                }
                i4++;
            }
            return z3;
        }

        @Override // java.util.Collection
        public final int size() {
            return g.this.d();
        }

        @Override // java.util.Collection
        public final Object[] toArray() {
            g gVar = g.this;
            int d4 = gVar.d();
            Object[] objArr = new Object[d4];
            for (int i4 = 0; i4 < d4; i4++) {
                objArr[i4] = gVar.b(i4, 1);
            }
            return objArr;
        }

        @Override // java.util.Collection
        public final <T> T[] toArray(T[] tArr) {
            return (T[]) g.this.l(1, tArr);
        }
    }

    public static <T> boolean j(Set<T> set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
                return false;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public static <K, V> boolean k(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator<K> it = map.keySet().iterator();
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                it.remove();
            }
        }
        return size != map.size();
    }

    public abstract void a();

    public abstract Object b(int i4, int i5);

    public abstract Map<K, V> c();

    public abstract int d();

    public abstract int e(Object obj);

    public abstract int f(Object obj);

    public abstract void g(K k4, V v);

    public abstract void h(int i4);

    public abstract V i(int i4, V v);

    public final Object[] l(int i4, Object[] objArr) {
        int d4 = d();
        if (objArr.length < d4) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), d4);
        }
        for (int i5 = 0; i5 < d4; i5++) {
            objArr[i5] = b(i5, i4);
        }
        if (objArr.length > d4) {
            objArr[d4] = null;
        }
        return objArr;
    }
}
