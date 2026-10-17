package l;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class b<K, V> implements Iterable<Map.Entry<K, V>> {
    public c<K, V> c;

    /* renamed from: d, reason: collision with root package name */
    public c<K, V> f2901d;

    /* renamed from: e, reason: collision with root package name */
    public final WeakHashMap<f<K, V>, Boolean> f2902e = new WeakHashMap<>();

    /* renamed from: f, reason: collision with root package name */
    public int f2903f = 0;

    public static class a<K, V> extends e<K, V> {
        public a(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // l.b.e
        public final c<K, V> b(c<K, V> cVar) {
            return cVar.f2906f;
        }

        @Override // l.b.e
        public final c<K, V> c(c<K, V> cVar) {
            return cVar.f2905e;
        }
    }

    /* renamed from: l.b$b, reason: collision with other inner class name */
    public static class C0049b<K, V> extends e<K, V> {
        public C0049b(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // l.b.e
        public final c<K, V> b(c<K, V> cVar) {
            return cVar.f2905e;
        }

        @Override // l.b.e
        public final c<K, V> c(c<K, V> cVar) {
            return cVar.f2906f;
        }
    }

    public static class c<K, V> implements Map.Entry<K, V> {
        public final K c;

        /* renamed from: d, reason: collision with root package name */
        public final V f2904d;

        /* renamed from: e, reason: collision with root package name */
        public c<K, V> f2905e;

        /* renamed from: f, reason: collision with root package name */
        public c<K, V> f2906f;

        public c(K k4, V v) {
            this.c = k4;
            this.f2904d = v;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.c.equals(cVar.c) && this.f2904d.equals(cVar.f2904d);
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.c;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.f2904d;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            return this.c.hashCode() ^ this.f2904d.hashCode();
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public final String toString() {
            return this.c + "=" + this.f2904d;
        }
    }

    public class d implements Iterator<Map.Entry<K, V>>, f<K, V> {
        public c<K, V> c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f2907d = true;

        public d() {
        }

        @Override // l.b.f
        public final void a(c<K, V> cVar) {
            c<K, V> cVar2 = this.c;
            if (cVar == cVar2) {
                c<K, V> cVar3 = cVar2.f2906f;
                this.c = cVar3;
                this.f2907d = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f2907d) {
                return b.this.c != null;
            }
            c<K, V> cVar = this.c;
            return (cVar == null || cVar.f2905e == null) ? false : true;
        }

        @Override // java.util.Iterator
        public final Object next() {
            c<K, V> cVar;
            if (this.f2907d) {
                this.f2907d = false;
                cVar = b.this.c;
            } else {
                c<K, V> cVar2 = this.c;
                cVar = cVar2 != null ? cVar2.f2905e : null;
            }
            this.c = cVar;
            return cVar;
        }
    }

    public static abstract class e<K, V> implements Iterator<Map.Entry<K, V>>, f<K, V> {
        public c<K, V> c;

        /* renamed from: d, reason: collision with root package name */
        public c<K, V> f2909d;

        public e(c<K, V> cVar, c<K, V> cVar2) {
            this.c = cVar2;
            this.f2909d = cVar;
        }

        @Override // l.b.f
        public final void a(c<K, V> cVar) {
            c<K, V> cVar2 = null;
            if (this.c == cVar && cVar == this.f2909d) {
                this.f2909d = null;
                this.c = null;
            }
            c<K, V> cVar3 = this.c;
            if (cVar3 == cVar) {
                this.c = b(cVar3);
            }
            c<K, V> cVar4 = this.f2909d;
            if (cVar4 == cVar) {
                c<K, V> cVar5 = this.c;
                if (cVar4 != cVar5 && cVar5 != null) {
                    cVar2 = c(cVar4);
                }
                this.f2909d = cVar2;
            }
        }

        public abstract c<K, V> b(c<K, V> cVar);

        public abstract c<K, V> c(c<K, V> cVar);

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f2909d != null;
        }

        @Override // java.util.Iterator
        public final Object next() {
            c<K, V> cVar = this.f2909d;
            c<K, V> cVar2 = this.c;
            this.f2909d = (cVar == cVar2 || cVar2 == null) ? null : c(cVar);
            return cVar;
        }
    }

    public interface f<K, V> {
        void a(c<K, V> cVar);
    }

    public c<K, V> a(K k4) {
        c<K, V> cVar = this.c;
        while (cVar != null && !cVar.c.equals(k4)) {
            cVar = cVar.f2905e;
        }
        return cVar;
    }

    public V b(K k4) {
        c<K, V> a4 = a(k4);
        if (a4 == null) {
            return null;
        }
        this.f2903f--;
        WeakHashMap<f<K, V>, Boolean> weakHashMap = this.f2902e;
        if (!weakHashMap.isEmpty()) {
            Iterator<f<K, V>> it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                it.next().a(a4);
            }
        }
        c<K, V> cVar = a4.f2906f;
        c<K, V> cVar2 = a4.f2905e;
        if (cVar != null) {
            cVar.f2905e = cVar2;
        } else {
            this.c = cVar2;
        }
        c<K, V> cVar3 = a4.f2905e;
        if (cVar3 != null) {
            cVar3.f2906f = cVar;
        } else {
            this.f2901d = cVar;
        }
        a4.f2905e = null;
        a4.f2906f = null;
        return a4.f2904d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0048, code lost:
    
        if (r3.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0050, code lost:
    
        if (((l.b.e) r7).hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:?, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0053, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 1
            if (r7 != r6) goto L4
            return r0
        L4:
            boolean r1 = r7 instanceof l.b
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            l.b r7 = (l.b) r7
            int r1 = r6.f2903f
            int r3 = r7.f2903f
            if (r1 == r3) goto L13
            return r2
        L13:
            java.util.Iterator r1 = r6.iterator()
            java.util.Iterator r7 = r7.iterator()
        L1b:
            r3 = r1
            l.b$e r3 = (l.b.e) r3
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L44
            r4 = r7
            l.b$e r4 = (l.b.e) r4
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L44
            java.lang.Object r3 = r3.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r4.next()
            if (r3 != 0) goto L3b
            if (r4 != 0) goto L43
        L3b:
            if (r3 == 0) goto L1b
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L1b
        L43:
            return r2
        L44:
            boolean r1 = r3.hasNext()
            if (r1 != 0) goto L53
            l.b$e r7 = (l.b.e) r7
            boolean r7 = r7.hasNext()
            if (r7 != 0) goto L53
            goto L54
        L53:
            r0 = 0
        L54:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: l.b.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        Iterator<Map.Entry<K, V>> it = iterator();
        int i4 = 0;
        while (true) {
            e eVar = (e) it;
            if (!eVar.hasNext()) {
                return i4;
            }
            i4 += ((Map.Entry) eVar.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator<Map.Entry<K, V>> iterator() {
        a aVar = new a(this.c, this.f2901d);
        this.f2902e.put(aVar, Boolean.FALSE);
        return aVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator<Map.Entry<K, V>> it = iterator();
        while (true) {
            e eVar = (e) it;
            if (!eVar.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) eVar.next()).toString());
            if (eVar.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
