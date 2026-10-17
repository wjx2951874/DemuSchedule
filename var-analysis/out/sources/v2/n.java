package v2;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class n<T> extends c<T> implements RandomAccess {
    public final Object[] c;

    /* renamed from: d, reason: collision with root package name */
    public final int f3824d;

    /* renamed from: e, reason: collision with root package name */
    public int f3825e;

    /* renamed from: f, reason: collision with root package name */
    public int f3826f;

    public static final class a extends b<T> {

        /* renamed from: e, reason: collision with root package name */
        public int f3827e;

        /* renamed from: f, reason: collision with root package name */
        public int f3828f;
        public final /* synthetic */ n<T> g;

        public a(n<T> nVar) {
            this.g = nVar;
            this.f3827e = nVar.a();
            this.f3828f = nVar.f3825e;
        }
    }

    public n(int i4, Object[] objArr) {
        this.c = objArr;
        if (!(i4 >= 0)) {
            throw new IllegalArgumentException(("ring buffer filled size should not be negative but it is " + i4).toString());
        }
        if (i4 <= objArr.length) {
            this.f3824d = objArr.length;
            this.f3826f = i4;
        } else {
            throw new IllegalArgumentException(("ring buffer filled size: " + i4 + " cannot be larger than the buffer size: " + objArr.length).toString());
        }
    }

    @Override // v2.a
    public final int a() {
        return this.f3826f;
    }

    public final void b(int i4) {
        if (!(i4 >= 0)) {
            throw new IllegalArgumentException(("n shouldn't be negative but it is " + i4).toString());
        }
        if (!(i4 <= this.f3826f)) {
            throw new IllegalArgumentException(("n shouldn't be greater than the buffer size: n = " + i4 + ", size = " + this.f3826f).toString());
        }
        if (i4 > 0) {
            int i5 = this.f3825e;
            int i6 = this.f3824d;
            int i7 = (i5 + i4) % i6;
            Object[] objArr = this.c;
            if (i5 > i7) {
                c3.b.e(objArr, "<this>");
                Arrays.fill(objArr, i5, i6, (Object) null);
                Arrays.fill(objArr, 0, i7, (Object) null);
            } else {
                c3.b.e(objArr, "<this>");
                Arrays.fill(objArr, i5, i7, (Object) null);
            }
            this.f3825e = i7;
            this.f3826f -= i4;
        }
    }

    @Override // v2.c, java.util.List
    public final T get(int i4) {
        int a4 = a();
        if (i4 >= 0 && i4 < a4) {
            return (T) this.c[(this.f3825e + i4) % this.f3824d];
        }
        throw new IndexOutOfBoundsException("index: " + i4 + ", size: " + a4);
    }

    @Override // v2.c, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<T> iterator() {
        return new a(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // v2.a, java.util.Collection
    public final Object[] toArray() {
        return toArray(new Object[a()]);
    }

    @Override // v2.a, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        Object[] objArr;
        c3.b.e(tArr, "array");
        if (tArr.length < a()) {
            tArr = (T[]) Arrays.copyOf(tArr, a());
            c3.b.d(tArr, "copyOf(this, newSize)");
        }
        int a4 = a();
        int i4 = this.f3825e;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            objArr = this.c;
            if (i6 >= a4 || i4 >= this.f3824d) {
                break;
            }
            tArr[i6] = objArr[i4];
            i6++;
            i4++;
        }
        while (i6 < a4) {
            tArr[i6] = objArr[i5];
            i6++;
            i5++;
        }
        if (tArr.length > a()) {
            tArr[a()] = null;
        }
        return tArr;
    }
}
