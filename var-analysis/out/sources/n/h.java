package n;

import androidx.navigation.s;
import java.util.ConcurrentModificationException;
import java.util.Map;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class h<K, V> {

    /* renamed from: f, reason: collision with root package name */
    public static Object[] f3067f;
    public static int g;

    /* renamed from: h, reason: collision with root package name */
    public static Object[] f3068h;

    /* renamed from: i, reason: collision with root package name */
    public static int f3069i;
    public int[] c;

    /* renamed from: d, reason: collision with root package name */
    public Object[] f3070d;

    /* renamed from: e, reason: collision with root package name */
    public int f3071e;

    public h() {
        this.c = s.R;
        this.f3070d = s.S;
        this.f3071e = 0;
    }

    public h(int i4) {
        if (i4 == 0) {
            this.c = s.R;
            this.f3070d = s.S;
        } else {
            a(i4);
        }
        this.f3071e = 0;
    }

    private void a(int i4) {
        if (i4 == 8) {
            synchronized (h.class) {
                Object[] objArr = f3068h;
                if (objArr != null) {
                    this.f3070d = objArr;
                    f3068h = (Object[]) objArr[0];
                    this.c = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f3069i--;
                    return;
                }
            }
        } else if (i4 == 4) {
            synchronized (h.class) {
                Object[] objArr2 = f3067f;
                if (objArr2 != null) {
                    this.f3070d = objArr2;
                    f3067f = (Object[]) objArr2[0];
                    this.c = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    g--;
                    return;
                }
            }
        }
        this.c = new int[i4];
        this.f3070d = new Object[i4 << 1];
    }

    public static void c(int[] iArr, Object[] objArr, int i4) {
        if (iArr.length == 8) {
            synchronized (h.class) {
                if (f3069i < 10) {
                    objArr[0] = f3068h;
                    objArr[1] = iArr;
                    for (int i5 = (i4 << 1) - 1; i5 >= 2; i5--) {
                        objArr[i5] = null;
                    }
                    f3068h = objArr;
                    f3069i++;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (h.class) {
                if (g < 10) {
                    objArr[0] = f3067f;
                    objArr[1] = iArr;
                    for (int i6 = (i4 << 1) - 1; i6 >= 2; i6--) {
                        objArr[i6] = null;
                    }
                    f3067f = objArr;
                    g++;
                }
            }
        }
    }

    public final void b(int i4) {
        int i5 = this.f3071e;
        int[] iArr = this.c;
        if (iArr.length < i4) {
            Object[] objArr = this.f3070d;
            a(i4);
            if (this.f3071e > 0) {
                System.arraycopy(iArr, 0, this.c, 0, i5);
                System.arraycopy(objArr, 0, this.f3070d, 0, i5 << 1);
            }
            c(iArr, objArr, i5);
        }
        if (this.f3071e != i5) {
            throw new ConcurrentModificationException();
        }
    }

    public final void clear() {
        int i4 = this.f3071e;
        if (i4 > 0) {
            int[] iArr = this.c;
            Object[] objArr = this.f3070d;
            this.c = s.R;
            this.f3070d = s.S;
            this.f3071e = 0;
            c(iArr, objArr, i4);
        }
        if (this.f3071e > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public final boolean containsKey(Object obj) {
        return e(obj) >= 0;
    }

    public final boolean containsValue(Object obj) {
        return g(obj) >= 0;
    }

    public final int d(int i4, Object obj) {
        int i5 = this.f3071e;
        if (i5 == 0) {
            return -1;
        }
        try {
            int h4 = s.h(i5, i4, this.c);
            if (h4 < 0) {
                return h4;
            }
            if (obj.equals(this.f3070d[h4 << 1])) {
                return h4;
            }
            int i6 = h4 + 1;
            while (i6 < i5 && this.c[i6] == i4) {
                if (obj.equals(this.f3070d[i6 << 1])) {
                    return i6;
                }
                i6++;
            }
            for (int i7 = h4 - 1; i7 >= 0 && this.c[i7] == i4; i7--) {
                if (obj.equals(this.f3070d[i7 << 1])) {
                    return i7;
                }
            }
            return i6 ^ (-1);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public final int e(Object obj) {
        return obj == null ? f() : d(obj.hashCode(), obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (this.f3071e != hVar.f3071e) {
                return false;
            }
            for (int i4 = 0; i4 < this.f3071e; i4++) {
                try {
                    K h4 = h(i4);
                    V j4 = j(i4);
                    Object orDefault = hVar.getOrDefault(h4, null);
                    if (j4 == null) {
                        if (orDefault != null || !hVar.containsKey(h4)) {
                            return false;
                        }
                    } else if (!j4.equals(orDefault)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }
            return true;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (this.f3071e != map.size()) {
                return false;
            }
            for (int i5 = 0; i5 < this.f3071e; i5++) {
                try {
                    K h5 = h(i5);
                    V j5 = j(i5);
                    Object obj2 = map.get(h5);
                    if (j5 == null) {
                        if (obj2 != null || !map.containsKey(h5)) {
                            return false;
                        }
                    } else if (!j5.equals(obj2)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused2) {
                }
            }
            return true;
        }
        return false;
    }

    public final int f() {
        int i4 = this.f3071e;
        if (i4 == 0) {
            return -1;
        }
        try {
            int h4 = s.h(i4, 0, this.c);
            if (h4 < 0) {
                return h4;
            }
            if (this.f3070d[h4 << 1] == null) {
                return h4;
            }
            int i5 = h4 + 1;
            while (i5 < i4 && this.c[i5] == 0) {
                if (this.f3070d[i5 << 1] == null) {
                    return i5;
                }
                i5++;
            }
            for (int i6 = h4 - 1; i6 >= 0 && this.c[i6] == 0; i6--) {
                if (this.f3070d[i6 << 1] == null) {
                    return i6;
                }
            }
            return i5 ^ (-1);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    final int g(Object obj) {
        int i4 = this.f3071e * 2;
        Object[] objArr = this.f3070d;
        if (obj == null) {
            for (int i5 = 1; i5 < i4; i5 += 2) {
                if (objArr[i5] == null) {
                    return i5 >> 1;
                }
            }
            return -1;
        }
        for (int i6 = 1; i6 < i4; i6 += 2) {
            if (obj.equals(objArr[i6])) {
                return i6 >> 1;
            }
        }
        return -1;
    }

    public final V get(Object obj) {
        return getOrDefault(obj, null);
    }

    public final V getOrDefault(Object obj, V v) {
        int e4 = e(obj);
        return e4 >= 0 ? (V) this.f3070d[(e4 << 1) + 1] : v;
    }

    public final K h(int i4) {
        return (K) this.f3070d[i4 << 1];
    }

    public final int hashCode() {
        int[] iArr = this.c;
        Object[] objArr = this.f3070d;
        int i4 = this.f3071e;
        int i5 = 1;
        int i6 = 0;
        int i7 = 0;
        while (i6 < i4) {
            Object obj = objArr[i5];
            i7 += (obj == null ? 0 : obj.hashCode()) ^ iArr[i6];
            i6++;
            i5 += 2;
        }
        return i7;
    }

    public final V i(int i4) {
        Object[] objArr = this.f3070d;
        int i5 = i4 << 1;
        V v = (V) objArr[i5 + 1];
        int i6 = this.f3071e;
        int i7 = 0;
        if (i6 <= 1) {
            c(this.c, objArr, i6);
            this.c = s.R;
            this.f3070d = s.S;
        } else {
            int i8 = i6 - 1;
            int[] iArr = this.c;
            if (iArr.length <= 8 || i6 >= iArr.length / 3) {
                if (i4 < i8) {
                    int i9 = i4 + 1;
                    int i10 = i8 - i4;
                    System.arraycopy(iArr, i9, iArr, i4, i10);
                    Object[] objArr2 = this.f3070d;
                    System.arraycopy(objArr2, i9 << 1, objArr2, i5, i10 << 1);
                }
                Object[] objArr3 = this.f3070d;
                int i11 = i8 << 1;
                objArr3[i11] = null;
                objArr3[i11 + 1] = null;
            } else {
                a(i6 > 8 ? i6 + (i6 >> 1) : 8);
                if (i6 != this.f3071e) {
                    throw new ConcurrentModificationException();
                }
                if (i4 > 0) {
                    System.arraycopy(iArr, 0, this.c, 0, i4);
                    System.arraycopy(objArr, 0, this.f3070d, 0, i5);
                }
                if (i4 < i8) {
                    int i12 = i4 + 1;
                    int i13 = i8 - i4;
                    System.arraycopy(iArr, i12, this.c, i4, i13);
                    System.arraycopy(objArr, i12 << 1, this.f3070d, i5, i13 << 1);
                }
            }
            i7 = i8;
        }
        if (i6 != this.f3071e) {
            throw new ConcurrentModificationException();
        }
        this.f3071e = i7;
        return v;
    }

    public final boolean isEmpty() {
        return this.f3071e <= 0;
    }

    public final V j(int i4) {
        return (V) this.f3070d[(i4 << 1) + 1];
    }

    public final V put(K k4, V v) {
        int i4;
        int d4;
        int i5 = this.f3071e;
        if (k4 == null) {
            d4 = f();
            i4 = 0;
        } else {
            int hashCode = k4.hashCode();
            i4 = hashCode;
            d4 = d(hashCode, k4);
        }
        if (d4 >= 0) {
            int i6 = (d4 << 1) + 1;
            Object[] objArr = this.f3070d;
            V v3 = (V) objArr[i6];
            objArr[i6] = v;
            return v3;
        }
        int i7 = d4 ^ (-1);
        int[] iArr = this.c;
        if (i5 >= iArr.length) {
            int i8 = 8;
            if (i5 >= 8) {
                i8 = (i5 >> 1) + i5;
            } else if (i5 < 4) {
                i8 = 4;
            }
            Object[] objArr2 = this.f3070d;
            a(i8);
            if (i5 != this.f3071e) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.c;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr2, 0, this.f3070d, 0, objArr2.length);
            }
            c(iArr, objArr2, i5);
        }
        if (i7 < i5) {
            int[] iArr3 = this.c;
            int i9 = i7 + 1;
            System.arraycopy(iArr3, i7, iArr3, i9, i5 - i7);
            Object[] objArr3 = this.f3070d;
            System.arraycopy(objArr3, i7 << 1, objArr3, i9 << 1, (this.f3071e - i7) << 1);
        }
        int i10 = this.f3071e;
        if (i5 == i10) {
            int[] iArr4 = this.c;
            if (i7 < iArr4.length) {
                iArr4[i7] = i4;
                Object[] objArr4 = this.f3070d;
                int i11 = i7 << 1;
                objArr4[i11] = k4;
                objArr4[i11 + 1] = v;
                this.f3071e = i10 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final V putIfAbsent(K k4, V v) {
        V orDefault = getOrDefault(k4, null);
        return orDefault == null ? put(k4, v) : orDefault;
    }

    public final V remove(Object obj) {
        int e4 = e(obj);
        if (e4 >= 0) {
            return i(e4);
        }
        return null;
    }

    public final boolean remove(Object obj, Object obj2) {
        int e4 = e(obj);
        if (e4 < 0) {
            return false;
        }
        V j4 = j(e4);
        if (obj2 != j4 && (obj2 == null || !obj2.equals(j4))) {
            return false;
        }
        i(e4);
        return true;
    }

    public final V replace(K k4, V v) {
        int e4 = e(k4);
        if (e4 < 0) {
            return null;
        }
        int i4 = (e4 << 1) + 1;
        Object[] objArr = this.f3070d;
        V v3 = (V) objArr[i4];
        objArr[i4] = v;
        return v3;
    }

    public final int size() {
        return this.f3071e;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f3071e * 28);
        sb.append('{');
        for (int i4 = 0; i4 < this.f3071e; i4++) {
            if (i4 > 0) {
                sb.append(", ");
            }
            K h4 = h(i4);
            if (h4 != this) {
                sb.append(h4);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            V j4 = j(i4);
            if (j4 != this) {
                sb.append(j4);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public final boolean replace(K k4, V v, V v3) {
        int e4 = e(k4);
        if (e4 < 0) {
            return false;
        }
        V j4 = j(e4);
        if (j4 != v && (v == null || !v.equals(j4))) {
            return false;
        }
        int i4 = (e4 << 1) + 1;
        Object[] objArr = this.f3070d;
        Object obj = objArr[i4];
        objArr[i4] = v3;
        return true;
    }
}
