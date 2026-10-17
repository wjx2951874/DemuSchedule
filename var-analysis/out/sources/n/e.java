package n;

import androidx.navigation.s;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class e<E> implements Cloneable {
    public static final Object g = new Object();
    public boolean c = false;

    /* renamed from: d, reason: collision with root package name */
    public long[] f3052d;

    /* renamed from: e, reason: collision with root package name */
    public Object[] f3053e;

    /* renamed from: f, reason: collision with root package name */
    public int f3054f;

    public e() {
        int i4;
        int i5 = 4;
        while (true) {
            i4 = 80;
            if (i5 >= 32) {
                break;
            }
            int i6 = (1 << i5) - 12;
            if (80 <= i6) {
                i4 = i6;
                break;
            }
            i5++;
        }
        int i7 = i4 / 8;
        this.f3052d = new long[i7];
        this.f3053e = new Object[i7];
    }

    public final void a(long j4, Long l4) {
        int i4 = this.f3054f;
        if (i4 != 0 && j4 <= this.f3052d[i4 - 1]) {
            f(j4, l4);
            return;
        }
        if (this.c && i4 >= this.f3052d.length) {
            d();
        }
        int i5 = this.f3054f;
        if (i5 >= this.f3052d.length) {
            int i6 = (i5 + 1) * 8;
            int i7 = 4;
            while (true) {
                if (i7 >= 32) {
                    break;
                }
                int i8 = (1 << i7) - 12;
                if (i6 <= i8) {
                    i6 = i8;
                    break;
                }
                i7++;
            }
            int i9 = i6 / 8;
            long[] jArr = new long[i9];
            Object[] objArr = new Object[i9];
            long[] jArr2 = this.f3052d;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr2 = this.f3053e;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f3052d = jArr;
            this.f3053e = objArr;
        }
        this.f3052d[i5] = j4;
        this.f3053e[i5] = l4;
        this.f3054f = i5 + 1;
    }

    public final void b() {
        int i4 = this.f3054f;
        Object[] objArr = this.f3053e;
        for (int i5 = 0; i5 < i4; i5++) {
            objArr[i5] = null;
        }
        this.f3054f = 0;
        this.c = false;
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final e<E> clone() {
        try {
            e<E> eVar = (e) super.clone();
            eVar.f3052d = (long[]) this.f3052d.clone();
            eVar.f3053e = (Object[]) this.f3053e.clone();
            return eVar;
        } catch (CloneNotSupportedException e4) {
            throw new AssertionError(e4);
        }
    }

    public final void d() {
        int i4 = this.f3054f;
        long[] jArr = this.f3052d;
        Object[] objArr = this.f3053e;
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            Object obj = objArr[i6];
            if (obj != g) {
                if (i6 != i5) {
                    jArr[i5] = jArr[i6];
                    objArr[i5] = obj;
                    objArr[i6] = null;
                }
                i5++;
            }
        }
        this.c = false;
        this.f3054f = i5;
    }

    public final Object e(long j4, Long l4) {
        Object obj;
        int i4 = s.i(this.f3052d, this.f3054f, j4);
        return (i4 < 0 || (obj = this.f3053e[i4]) == g) ? l4 : obj;
    }

    public final void f(long j4, E e4) {
        int i4 = s.i(this.f3052d, this.f3054f, j4);
        if (i4 >= 0) {
            this.f3053e[i4] = e4;
            return;
        }
        int i5 = i4 ^ (-1);
        int i6 = this.f3054f;
        if (i5 < i6) {
            Object[] objArr = this.f3053e;
            if (objArr[i5] == g) {
                this.f3052d[i5] = j4;
                objArr[i5] = e4;
                return;
            }
        }
        if (this.c && i6 >= this.f3052d.length) {
            d();
            i5 = s.i(this.f3052d, this.f3054f, j4) ^ (-1);
        }
        int i7 = this.f3054f;
        if (i7 >= this.f3052d.length) {
            int i8 = (i7 + 1) * 8;
            int i9 = 4;
            while (true) {
                if (i9 >= 32) {
                    break;
                }
                int i10 = (1 << i9) - 12;
                if (i8 <= i10) {
                    i8 = i10;
                    break;
                }
                i9++;
            }
            int i11 = i8 / 8;
            long[] jArr = new long[i11];
            Object[] objArr2 = new Object[i11];
            long[] jArr2 = this.f3052d;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f3053e;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f3052d = jArr;
            this.f3053e = objArr2;
        }
        int i12 = this.f3054f - i5;
        if (i12 != 0) {
            long[] jArr3 = this.f3052d;
            int i13 = i5 + 1;
            System.arraycopy(jArr3, i5, jArr3, i13, i12);
            Object[] objArr4 = this.f3053e;
            System.arraycopy(objArr4, i5, objArr4, i13, this.f3054f - i5);
        }
        this.f3052d[i5] = j4;
        this.f3053e[i5] = e4;
        this.f3054f++;
    }

    public final E g(int i4) {
        if (this.c) {
            d();
        }
        return (E) this.f3053e[i4];
    }

    public final String toString() {
        if (this.c) {
            d();
        }
        int i4 = this.f3054f;
        if (i4 <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i4 * 28);
        sb.append('{');
        for (int i5 = 0; i5 < this.f3054f; i5++) {
            if (i5 > 0) {
                sb.append(", ");
            }
            if (this.c) {
                d();
            }
            sb.append(this.f3052d[i5]);
            sb.append('=');
            E g4 = g(i5);
            if (g4 != this) {
                sb.append(g4);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
