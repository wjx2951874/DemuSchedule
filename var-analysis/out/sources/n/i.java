package n;

import androidx.navigation.s;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class i<E> implements Cloneable {
    public static final Object g = new Object();
    public boolean c = false;

    /* renamed from: d, reason: collision with root package name */
    public int[] f3072d;

    /* renamed from: e, reason: collision with root package name */
    public Object[] f3073e;

    /* renamed from: f, reason: collision with root package name */
    public int f3074f;

    public i() {
        int i4;
        int i5 = 4;
        while (true) {
            i4 = 40;
            if (i5 >= 32) {
                break;
            }
            int i6 = (1 << i5) - 12;
            if (40 <= i6) {
                i4 = i6;
                break;
            }
            i5++;
        }
        int i7 = i4 / 4;
        this.f3072d = new int[i7];
        this.f3073e = new Object[i7];
    }

    public final void a(int i4, E e4) {
        int i5 = this.f3074f;
        if (i5 != 0 && i4 <= this.f3072d[i5 - 1]) {
            e(i4, e4);
            return;
        }
        if (this.c && i5 >= this.f3072d.length) {
            c();
        }
        int i6 = this.f3074f;
        if (i6 >= this.f3072d.length) {
            int i7 = (i6 + 1) * 4;
            int i8 = 4;
            while (true) {
                if (i8 >= 32) {
                    break;
                }
                int i9 = (1 << i8) - 12;
                if (i7 <= i9) {
                    i7 = i9;
                    break;
                }
                i8++;
            }
            int i10 = i7 / 4;
            int[] iArr = new int[i10];
            Object[] objArr = new Object[i10];
            int[] iArr2 = this.f3072d;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr2 = this.f3073e;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f3072d = iArr;
            this.f3073e = objArr;
        }
        this.f3072d[i6] = i4;
        this.f3073e[i6] = e4;
        this.f3074f = i6 + 1;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final i<E> clone() {
        try {
            i<E> iVar = (i) super.clone();
            iVar.f3072d = (int[]) this.f3072d.clone();
            iVar.f3073e = (Object[]) this.f3073e.clone();
            return iVar;
        } catch (CloneNotSupportedException e4) {
            throw new AssertionError(e4);
        }
    }

    public final void c() {
        int i4 = this.f3074f;
        int[] iArr = this.f3072d;
        Object[] objArr = this.f3073e;
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            Object obj = objArr[i6];
            if (obj != g) {
                if (i6 != i5) {
                    iArr[i5] = iArr[i6];
                    objArr[i5] = obj;
                    objArr[i6] = null;
                }
                i5++;
            }
        }
        this.c = false;
        this.f3074f = i5;
    }

    public final Object d(int i4, Integer num) {
        Object obj;
        int h4 = s.h(this.f3074f, i4, this.f3072d);
        return (h4 < 0 || (obj = this.f3073e[h4]) == g) ? num : obj;
    }

    public final void e(int i4, E e4) {
        int h4 = s.h(this.f3074f, i4, this.f3072d);
        if (h4 >= 0) {
            this.f3073e[h4] = e4;
            return;
        }
        int i5 = h4 ^ (-1);
        int i6 = this.f3074f;
        if (i5 < i6) {
            Object[] objArr = this.f3073e;
            if (objArr[i5] == g) {
                this.f3072d[i5] = i4;
                objArr[i5] = e4;
                return;
            }
        }
        if (this.c && i6 >= this.f3072d.length) {
            c();
            i5 = s.h(this.f3074f, i4, this.f3072d) ^ (-1);
        }
        int i7 = this.f3074f;
        if (i7 >= this.f3072d.length) {
            int i8 = (i7 + 1) * 4;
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
            int i11 = i8 / 4;
            int[] iArr = new int[i11];
            Object[] objArr2 = new Object[i11];
            int[] iArr2 = this.f3072d;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.f3073e;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f3072d = iArr;
            this.f3073e = objArr2;
        }
        int i12 = this.f3074f - i5;
        if (i12 != 0) {
            int[] iArr3 = this.f3072d;
            int i13 = i5 + 1;
            System.arraycopy(iArr3, i5, iArr3, i13, i12);
            Object[] objArr4 = this.f3073e;
            System.arraycopy(objArr4, i5, objArr4, i13, this.f3074f - i5);
        }
        this.f3072d[i5] = i4;
        this.f3073e[i5] = e4;
        this.f3074f++;
    }

    public final int f() {
        if (this.c) {
            c();
        }
        return this.f3074f;
    }

    public final E g(int i4) {
        if (this.c) {
            c();
        }
        return (E) this.f3073e[i4];
    }

    public final String toString() {
        if (f() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f3074f * 28);
        sb.append('{');
        for (int i4 = 0; i4 < this.f3074f; i4++) {
            if (i4 > 0) {
                sb.append(", ");
            }
            if (this.c) {
                c();
            }
            sb.append(this.f3072d[i4]);
            sb.append('=');
            E g4 = g(i4);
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
