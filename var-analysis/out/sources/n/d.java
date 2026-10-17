package n;

import androidx.navigation.s;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import n.g;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class d<E> implements Collection<E>, Set<E> {
    public static final int[] g = new int[0];

    /* renamed from: h, reason: collision with root package name */
    public static final Object[] f3044h = new Object[0];

    /* renamed from: i, reason: collision with root package name */
    public static Object[] f3045i;

    /* renamed from: j, reason: collision with root package name */
    public static int f3046j;

    /* renamed from: k, reason: collision with root package name */
    public static Object[] f3047k;

    /* renamed from: l, reason: collision with root package name */
    public static int f3048l;
    public int[] c = g;

    /* renamed from: d, reason: collision with root package name */
    public Object[] f3049d = f3044h;

    /* renamed from: e, reason: collision with root package name */
    public int f3050e = 0;

    /* renamed from: f, reason: collision with root package name */
    public c f3051f;

    public static void b(int[] iArr, Object[] objArr, int i4) {
        if (iArr.length == 8) {
            synchronized (d.class) {
                if (f3048l < 10) {
                    objArr[0] = f3047k;
                    objArr[1] = iArr;
                    for (int i5 = i4 - 1; i5 >= 2; i5--) {
                        objArr[i5] = null;
                    }
                    f3047k = objArr;
                    f3048l++;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (d.class) {
                if (f3046j < 10) {
                    objArr[0] = f3045i;
                    objArr[1] = iArr;
                    for (int i6 = i4 - 1; i6 >= 2; i6--) {
                        objArr[i6] = null;
                    }
                    f3045i = objArr;
                    f3046j++;
                }
            }
        }
    }

    public final void a(int i4) {
        if (i4 == 8) {
            synchronized (d.class) {
                Object[] objArr = f3047k;
                if (objArr != null) {
                    this.f3049d = objArr;
                    f3047k = (Object[]) objArr[0];
                    this.c = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f3048l--;
                    return;
                }
            }
        } else if (i4 == 4) {
            synchronized (d.class) {
                Object[] objArr2 = f3045i;
                if (objArr2 != null) {
                    this.f3049d = objArr2;
                    f3045i = (Object[]) objArr2[0];
                    this.c = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f3046j--;
                    return;
                }
            }
        }
        this.c = new int[i4];
        this.f3049d = new Object[i4];
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(E e4) {
        int i4;
        int c;
        if (e4 == null) {
            c = d();
            i4 = 0;
        } else {
            int hashCode = e4.hashCode();
            i4 = hashCode;
            c = c(hashCode, e4);
        }
        if (c >= 0) {
            return false;
        }
        int i5 = c ^ (-1);
        int i6 = this.f3050e;
        int[] iArr = this.c;
        if (i6 >= iArr.length) {
            int i7 = 8;
            if (i6 >= 8) {
                i7 = (i6 >> 1) + i6;
            } else if (i6 < 4) {
                i7 = 4;
            }
            Object[] objArr = this.f3049d;
            a(i7);
            int[] iArr2 = this.c;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f3049d, 0, objArr.length);
            }
            b(iArr, objArr, this.f3050e);
        }
        int i8 = this.f3050e;
        if (i5 < i8) {
            int[] iArr3 = this.c;
            int i9 = i5 + 1;
            System.arraycopy(iArr3, i5, iArr3, i9, i8 - i5);
            Object[] objArr2 = this.f3049d;
            System.arraycopy(objArr2, i5, objArr2, i9, this.f3050e - i5);
        }
        this.c[i5] = i4;
        this.f3049d[i5] = e4;
        this.f3050e++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection<? extends E> collection) {
        int size = collection.size() + this.f3050e;
        int[] iArr = this.c;
        boolean z3 = false;
        if (iArr.length < size) {
            Object[] objArr = this.f3049d;
            a(size);
            int i4 = this.f3050e;
            if (i4 > 0) {
                System.arraycopy(iArr, 0, this.c, 0, i4);
                System.arraycopy(objArr, 0, this.f3049d, 0, this.f3050e);
            }
            b(iArr, objArr, this.f3050e);
        }
        Iterator<? extends E> it = collection.iterator();
        while (it.hasNext()) {
            z3 |= add(it.next());
        }
        return z3;
    }

    public final int c(int i4, Object obj) {
        int i5 = this.f3050e;
        if (i5 == 0) {
            return -1;
        }
        int h4 = s.h(i5, i4, this.c);
        if (h4 < 0 || obj.equals(this.f3049d[h4])) {
            return h4;
        }
        int i6 = h4 + 1;
        while (i6 < i5 && this.c[i6] == i4) {
            if (obj.equals(this.f3049d[i6])) {
                return i6;
            }
            i6++;
        }
        for (int i7 = h4 - 1; i7 >= 0 && this.c[i7] == i4; i7--) {
            if (obj.equals(this.f3049d[i7])) {
                return i7;
            }
        }
        return i6 ^ (-1);
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        int i4 = this.f3050e;
        if (i4 != 0) {
            b(this.c, this.f3049d, i4);
            this.c = g;
            this.f3049d = f3044h;
            this.f3050e = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final int d() {
        int i4 = this.f3050e;
        if (i4 == 0) {
            return -1;
        }
        int h4 = s.h(i4, 0, this.c);
        if (h4 < 0 || this.f3049d[h4] == null) {
            return h4;
        }
        int i5 = h4 + 1;
        while (i5 < i4 && this.c[i5] == 0) {
            if (this.f3049d[i5] == null) {
                return i5;
            }
            i5++;
        }
        for (int i6 = h4 - 1; i6 >= 0 && this.c[i6] == 0; i6--) {
            if (this.f3049d[i6] == null) {
                return i6;
            }
        }
        return i5 ^ (-1);
    }

    public final void e(int i4) {
        Object[] objArr = this.f3049d;
        Object obj = objArr[i4];
        int i5 = this.f3050e;
        if (i5 <= 1) {
            b(this.c, objArr, i5);
            this.c = g;
            this.f3049d = f3044h;
            this.f3050e = 0;
            return;
        }
        int[] iArr = this.c;
        if (iArr.length <= 8 || i5 >= iArr.length / 3) {
            int i6 = i5 - 1;
            this.f3050e = i6;
            if (i4 < i6) {
                int i7 = i4 + 1;
                System.arraycopy(iArr, i7, iArr, i4, i6 - i4);
                Object[] objArr2 = this.f3049d;
                System.arraycopy(objArr2, i7, objArr2, i4, this.f3050e - i4);
            }
            this.f3049d[this.f3050e] = null;
            return;
        }
        a(i5 > 8 ? i5 + (i5 >> 1) : 8);
        this.f3050e--;
        if (i4 > 0) {
            System.arraycopy(iArr, 0, this.c, 0, i4);
            System.arraycopy(objArr, 0, this.f3049d, 0, i4);
        }
        int i8 = this.f3050e;
        if (i4 < i8) {
            int i9 = i4 + 1;
            System.arraycopy(iArr, i9, this.c, i4, i8 - i4);
            System.arraycopy(objArr, i9, this.f3049d, i4, this.f3050e - i4);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (this.f3050e != set.size()) {
                return false;
            }
            for (int i4 = 0; i4 < this.f3050e; i4++) {
                try {
                    if (!set.contains(this.f3049d[i4])) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.c;
        int i4 = this.f3050e;
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            i5 += iArr[i6];
        }
        return i5;
    }

    public final int indexOf(Object obj) {
        return obj == null ? d() : c(obj.hashCode(), obj);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f3050e <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<E> iterator() {
        if (this.f3051f == null) {
            this.f3051f = new c(this);
        }
        c cVar = this.f3051f;
        if (cVar.f3060b == null) {
            cVar.f3060b = new g.c();
        }
        return (Iterator<E>) cVar.f3060b.iterator();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf < 0) {
            return false;
        }
        e(indexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= remove(it.next());
        }
        return z3;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection<?> collection) {
        boolean z3 = false;
        for (int i4 = this.f3050e - 1; i4 >= 0; i4--) {
            if (!collection.contains(this.f3049d[i4])) {
                e(i4);
                z3 = true;
            }
        }
        return z3;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f3050e;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        int i4 = this.f3050e;
        Object[] objArr = new Object[i4];
        System.arraycopy(this.f3049d, 0, objArr, 0, i4);
        return objArr;
    }

    @Override // java.util.Collection, java.util.Set
    public final <T> T[] toArray(T[] tArr) {
        if (tArr.length < this.f3050e) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.f3050e));
        }
        System.arraycopy(this.f3049d, 0, tArr, 0, this.f3050e);
        int length = tArr.length;
        int i4 = this.f3050e;
        if (length > i4) {
            tArr[i4] = null;
        }
        return tArr;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f3050e * 14);
        sb.append('{');
        for (int i4 = 0; i4 < this.f3050e; i4++) {
            if (i4 > 0) {
                sb.append(", ");
            }
            Object obj = this.f3049d[i4];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
