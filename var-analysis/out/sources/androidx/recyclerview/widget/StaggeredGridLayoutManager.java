package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.m;
import h0.d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.l implements RecyclerView.v.b {
    public final d B;
    public final int C;
    public boolean D;
    public boolean E;
    public e F;
    public final Rect G;
    public final b H;
    public final boolean I;
    public int[] J;
    public final a K;

    /* renamed from: p, reason: collision with root package name */
    public int f1396p;

    /* renamed from: q, reason: collision with root package name */
    public f[] f1397q;

    /* renamed from: r, reason: collision with root package name */
    public s f1398r;

    /* renamed from: s, reason: collision with root package name */
    public s f1399s;
    public int t;

    /* renamed from: u, reason: collision with root package name */
    public int f1400u;
    public final n v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f1401w;

    /* renamed from: y, reason: collision with root package name */
    public BitSet f1403y;

    /* renamed from: x, reason: collision with root package name */
    public boolean f1402x = false;

    /* renamed from: z, reason: collision with root package name */
    public int f1404z = -1;
    public int A = Integer.MIN_VALUE;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            StaggeredGridLayoutManager.this.w0();
        }
    }

    public class b {

        /* renamed from: a, reason: collision with root package name */
        public int f1405a;

        /* renamed from: b, reason: collision with root package name */
        public int f1406b;
        public boolean c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f1407d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f1408e;

        /* renamed from: f, reason: collision with root package name */
        public int[] f1409f;

        public b() {
            a();
        }

        public final void a() {
            this.f1405a = -1;
            this.f1406b = Integer.MIN_VALUE;
            this.c = false;
            this.f1407d = false;
            this.f1408e = false;
            int[] iArr = this.f1409f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }
    }

    public static class c extends RecyclerView.m {

        /* renamed from: e, reason: collision with root package name */
        public f f1410e;

        public c(int i4, int i5) {
            super(i4, i5);
        }

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }
    }

    public static class d {

        /* renamed from: a, reason: collision with root package name */
        public int[] f1411a;

        /* renamed from: b, reason: collision with root package name */
        public List<a> f1412b;

        @SuppressLint({"BanParcelableUsage"})
        public static class a implements Parcelable {
            public static final Parcelable.Creator<a> CREATOR = new C0011a();
            public int c;

            /* renamed from: d, reason: collision with root package name */
            public int f1413d;

            /* renamed from: e, reason: collision with root package name */
            public int[] f1414e;

            /* renamed from: f, reason: collision with root package name */
            public boolean f1415f;

            /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a$a, reason: collision with other inner class name */
            public static class C0011a implements Parcelable.Creator<a> {
                @Override // android.os.Parcelable.Creator
                public final a createFromParcel(Parcel parcel) {
                    return new a(parcel);
                }

                @Override // android.os.Parcelable.Creator
                public final a[] newArray(int i4) {
                    return new a[i4];
                }
            }

            public a() {
            }

            public a(Parcel parcel) {
                this.c = parcel.readInt();
                this.f1413d = parcel.readInt();
                this.f1415f = parcel.readInt() == 1;
                int readInt = parcel.readInt();
                if (readInt > 0) {
                    int[] iArr = new int[readInt];
                    this.f1414e = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public final String toString() {
                return "FullSpanItem{mPosition=" + this.c + ", mGapDir=" + this.f1413d + ", mHasUnwantedGapAfter=" + this.f1415f + ", mGapPerSpan=" + Arrays.toString(this.f1414e) + '}';
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i4) {
                parcel.writeInt(this.c);
                parcel.writeInt(this.f1413d);
                parcel.writeInt(this.f1415f ? 1 : 0);
                int[] iArr = this.f1414e;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.f1414e);
                }
            }
        }

        public final void a(int i4) {
            int[] iArr = this.f1411a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i4, 10) + 1];
                this.f1411a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i4 >= iArr.length) {
                int length = iArr.length;
                while (length <= i4) {
                    length *= 2;
                }
                int[] iArr3 = new int[length];
                this.f1411a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f1411a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x0061  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x006b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final int b(int r6) {
            /*
                r5 = this;
                int[] r0 = r5.f1411a
                r1 = -1
                if (r0 != 0) goto L6
                return r1
            L6:
                int r0 = r0.length
                if (r6 < r0) goto La
                return r1
            La:
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a> r0 = r5.f1412b
                if (r0 != 0) goto Lf
                goto L5e
            Lf:
                r2 = 0
                if (r0 != 0) goto L13
                goto L2b
            L13:
                int r0 = r0.size()
                int r0 = r0 + r1
            L18:
                if (r0 < 0) goto L2b
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a> r3 = r5.f1412b
                java.lang.Object r3 = r3.get(r0)
                androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a r3 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.d.a) r3
                int r4 = r3.c
                if (r4 != r6) goto L28
                r2 = r3
                goto L2b
            L28:
                int r0 = r0 + (-1)
                goto L18
            L2b:
                if (r2 == 0) goto L32
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a> r0 = r5.f1412b
                r0.remove(r2)
            L32:
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a> r0 = r5.f1412b
                int r0 = r0.size()
                r2 = 0
            L39:
                if (r2 >= r0) goto L4b
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a> r3 = r5.f1412b
                java.lang.Object r3 = r3.get(r2)
                androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a r3 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.d.a) r3
                int r3 = r3.c
                if (r3 < r6) goto L48
                goto L4c
            L48:
                int r2 = r2 + 1
                goto L39
            L4b:
                r2 = -1
            L4c:
                if (r2 == r1) goto L5e
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a> r0 = r5.f1412b
                java.lang.Object r0 = r0.get(r2)
                androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a r0 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.d.a) r0
                java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a> r3 = r5.f1412b
                r3.remove(r2)
                int r0 = r0.c
                goto L5f
            L5e:
                r0 = -1
            L5f:
                if (r0 != r1) goto L6b
                int[] r0 = r5.f1411a
                int r2 = r0.length
                java.util.Arrays.fill(r0, r6, r2, r1)
                int[] r6 = r5.f1411a
                int r6 = r6.length
                return r6
            L6b:
                int[] r2 = r5.f1411a
                int r0 = r0 + 1
                java.util.Arrays.fill(r2, r6, r0, r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.d.b(int):int");
        }

        public final void c(int i4, int i5) {
            int[] iArr = this.f1411a;
            if (iArr == null || i4 >= iArr.length) {
                return;
            }
            int i6 = i4 + i5;
            a(i6);
            int[] iArr2 = this.f1411a;
            System.arraycopy(iArr2, i4, iArr2, i6, (iArr2.length - i4) - i5);
            Arrays.fill(this.f1411a, i4, i6, -1);
            List<a> list = this.f1412b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f1412b.get(size);
                int i7 = aVar.c;
                if (i7 >= i4) {
                    aVar.c = i7 + i5;
                }
            }
        }

        public final void d(int i4, int i5) {
            int[] iArr = this.f1411a;
            if (iArr == null || i4 >= iArr.length) {
                return;
            }
            int i6 = i4 + i5;
            a(i6);
            int[] iArr2 = this.f1411a;
            System.arraycopy(iArr2, i6, iArr2, i4, (iArr2.length - i4) - i5);
            int[] iArr3 = this.f1411a;
            Arrays.fill(iArr3, iArr3.length - i5, iArr3.length, -1);
            List<a> list = this.f1412b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f1412b.get(size);
                int i7 = aVar.c;
                if (i7 >= i4) {
                    if (i7 < i6) {
                        this.f1412b.remove(size);
                    } else {
                        aVar.c = i7 - i5;
                    }
                }
            }
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class e implements Parcelable {
        public static final Parcelable.Creator<e> CREATOR = new a();
        public int c;

        /* renamed from: d, reason: collision with root package name */
        public int f1416d;

        /* renamed from: e, reason: collision with root package name */
        public int f1417e;

        /* renamed from: f, reason: collision with root package name */
        public int[] f1418f;
        public int g;

        /* renamed from: h, reason: collision with root package name */
        public int[] f1419h;

        /* renamed from: i, reason: collision with root package name */
        public List<d.a> f1420i;

        /* renamed from: j, reason: collision with root package name */
        public boolean f1421j;

        /* renamed from: k, reason: collision with root package name */
        public boolean f1422k;

        /* renamed from: l, reason: collision with root package name */
        public boolean f1423l;

        public static class a implements Parcelable.Creator<e> {
            @Override // android.os.Parcelable.Creator
            public final e createFromParcel(Parcel parcel) {
                return new e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final e[] newArray(int i4) {
                return new e[i4];
            }
        }

        public e() {
        }

        public e(Parcel parcel) {
            this.c = parcel.readInt();
            this.f1416d = parcel.readInt();
            int readInt = parcel.readInt();
            this.f1417e = readInt;
            if (readInt > 0) {
                int[] iArr = new int[readInt];
                this.f1418f = iArr;
                parcel.readIntArray(iArr);
            }
            int readInt2 = parcel.readInt();
            this.g = readInt2;
            if (readInt2 > 0) {
                int[] iArr2 = new int[readInt2];
                this.f1419h = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.f1421j = parcel.readInt() == 1;
            this.f1422k = parcel.readInt() == 1;
            this.f1423l = parcel.readInt() == 1;
            this.f1420i = parcel.readArrayList(d.a.class.getClassLoader());
        }

        public e(e eVar) {
            this.f1417e = eVar.f1417e;
            this.c = eVar.c;
            this.f1416d = eVar.f1416d;
            this.f1418f = eVar.f1418f;
            this.g = eVar.g;
            this.f1419h = eVar.f1419h;
            this.f1421j = eVar.f1421j;
            this.f1422k = eVar.f1422k;
            this.f1423l = eVar.f1423l;
            this.f1420i = eVar.f1420i;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i4) {
            parcel.writeInt(this.c);
            parcel.writeInt(this.f1416d);
            parcel.writeInt(this.f1417e);
            if (this.f1417e > 0) {
                parcel.writeIntArray(this.f1418f);
            }
            parcel.writeInt(this.g);
            if (this.g > 0) {
                parcel.writeIntArray(this.f1419h);
            }
            parcel.writeInt(this.f1421j ? 1 : 0);
            parcel.writeInt(this.f1422k ? 1 : 0);
            parcel.writeInt(this.f1423l ? 1 : 0);
            parcel.writeList(this.f1420i);
        }
    }

    public class f {

        /* renamed from: a, reason: collision with root package name */
        public final ArrayList<View> f1424a = new ArrayList<>();

        /* renamed from: b, reason: collision with root package name */
        public int f1425b = Integer.MIN_VALUE;
        public int c = Integer.MIN_VALUE;

        /* renamed from: d, reason: collision with root package name */
        public int f1426d = 0;

        /* renamed from: e, reason: collision with root package name */
        public final int f1427e;

        public f(int i4) {
            this.f1427e = i4;
        }

        public static c h(View view) {
            return (c) view.getLayoutParams();
        }

        public final void a() {
            View view = this.f1424a.get(r0.size() - 1);
            c h4 = h(view);
            this.c = StaggeredGridLayoutManager.this.f1398r.b(view);
            h4.getClass();
        }

        public final void b() {
            this.f1424a.clear();
            this.f1425b = Integer.MIN_VALUE;
            this.c = Integer.MIN_VALUE;
            this.f1426d = 0;
        }

        public final int c() {
            return StaggeredGridLayoutManager.this.f1401w ? e(r1.size() - 1, -1) : e(0, this.f1424a.size());
        }

        public final int d() {
            return StaggeredGridLayoutManager.this.f1401w ? e(0, this.f1424a.size()) : e(r1.size() - 1, -1);
        }

        public final int e(int i4, int i5) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
            int k4 = staggeredGridLayoutManager.f1398r.k();
            int g = staggeredGridLayoutManager.f1398r.g();
            int i6 = i5 > i4 ? 1 : -1;
            while (i4 != i5) {
                View view = this.f1424a.get(i4);
                int e4 = staggeredGridLayoutManager.f1398r.e(view);
                int b4 = staggeredGridLayoutManager.f1398r.b(view);
                boolean z3 = e4 <= g;
                boolean z4 = b4 >= k4;
                if (z3 && z4 && (e4 < k4 || b4 > g)) {
                    return RecyclerView.l.D(view);
                }
                i4 += i6;
            }
            return -1;
        }

        public final int f(int i4) {
            int i5 = this.c;
            if (i5 != Integer.MIN_VALUE) {
                return i5;
            }
            if (this.f1424a.size() == 0) {
                return i4;
            }
            a();
            return this.c;
        }

        public final View g(int i4, int i5) {
            ArrayList<View> arrayList = this.f1424a;
            StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
            View view = null;
            if (i5 != -1) {
                int size = arrayList.size() - 1;
                while (size >= 0) {
                    View view2 = arrayList.get(size);
                    if ((staggeredGridLayoutManager.f1401w && RecyclerView.l.D(view2) >= i4) || ((!staggeredGridLayoutManager.f1401w && RecyclerView.l.D(view2) <= i4) || !view2.hasFocusable())) {
                        break;
                    }
                    size--;
                    view = view2;
                }
            } else {
                int size2 = arrayList.size();
                int i6 = 0;
                while (i6 < size2) {
                    View view3 = arrayList.get(i6);
                    if ((staggeredGridLayoutManager.f1401w && RecyclerView.l.D(view3) <= i4) || ((!staggeredGridLayoutManager.f1401w && RecyclerView.l.D(view3) >= i4) || !view3.hasFocusable())) {
                        break;
                    }
                    i6++;
                    view = view3;
                }
            }
            return view;
        }

        public final int i(int i4) {
            int i5 = this.f1425b;
            if (i5 != Integer.MIN_VALUE) {
                return i5;
            }
            ArrayList<View> arrayList = this.f1424a;
            if (arrayList.size() == 0) {
                return i4;
            }
            View view = arrayList.get(0);
            c h4 = h(view);
            this.f1425b = StaggeredGridLayoutManager.this.f1398r.e(view);
            h4.getClass();
            return this.f1425b;
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i4, int i5) {
        this.f1396p = -1;
        this.f1401w = false;
        d dVar = new d();
        this.B = dVar;
        this.C = 2;
        this.G = new Rect();
        this.H = new b();
        this.I = true;
        this.K = new a();
        RecyclerView.l.d E = RecyclerView.l.E(context, attributeSet, i4, i5);
        int i6 = E.f1333a;
        if (i6 != 0 && i6 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        c(null);
        if (i6 != this.t) {
            this.t = i6;
            s sVar = this.f1398r;
            this.f1398r = this.f1399s;
            this.f1399s = sVar;
            g0();
        }
        int i7 = E.f1334b;
        c(null);
        if (i7 != this.f1396p) {
            int[] iArr = dVar.f1411a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            dVar.f1412b = null;
            g0();
            this.f1396p = i7;
            this.f1403y = new BitSet(this.f1396p);
            this.f1397q = new f[this.f1396p];
            for (int i8 = 0; i8 < this.f1396p; i8++) {
                this.f1397q[i8] = new f(i8);
            }
            g0();
        }
        boolean z3 = E.c;
        c(null);
        e eVar = this.F;
        if (eVar != null && eVar.f1421j != z3) {
            eVar.f1421j = z3;
        }
        this.f1401w = z3;
        g0();
        this.v = new n();
        this.f1398r = s.a(this, this.t);
        this.f1399s = s.a(this, 1 - this.t);
    }

    public static int X0(int i4, int i5, int i6) {
        if (i5 == 0 && i6 == 0) {
            return i4;
        }
        int mode = View.MeasureSpec.getMode(i4);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i4) - i5) - i6), mode) : i4;
    }

    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v31 */
    public final int A0(RecyclerView.r rVar, n nVar, RecyclerView.w wVar) {
        f fVar;
        ?? r8;
        int w3;
        int i4;
        int w4;
        int i5;
        int c4;
        int k4;
        int c5;
        int i6;
        int i7;
        int i8;
        int i9 = 1;
        this.f1403y.set(0, this.f1396p, true);
        n nVar2 = this.v;
        int i10 = nVar2.f1537i ? nVar.f1534e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE : nVar.f1534e == 1 ? nVar.g + nVar.f1532b : nVar.f1535f - nVar.f1532b;
        int i11 = nVar.f1534e;
        for (int i12 = 0; i12 < this.f1396p; i12++) {
            if (!this.f1397q[i12].f1424a.isEmpty()) {
                W0(this.f1397q[i12], i11, i10);
            }
        }
        int g = this.f1402x ? this.f1398r.g() : this.f1398r.k();
        boolean z3 = false;
        while (true) {
            int i13 = nVar.c;
            if (!(i13 >= 0 && i13 < wVar.b()) || (!nVar2.f1537i && this.f1403y.isEmpty())) {
                break;
            }
            View view = rVar.j(nVar.c, Long.MAX_VALUE).f1381a;
            nVar.c += nVar.f1533d;
            c cVar = (c) view.getLayoutParams();
            int a4 = cVar.a();
            d dVar = this.B;
            int[] iArr = dVar.f1411a;
            int i14 = (iArr == null || a4 >= iArr.length) ? -1 : iArr[a4];
            if (i14 == -1) {
                if (N0(nVar.f1534e)) {
                    i7 = this.f1396p - i9;
                    i6 = -1;
                    i8 = -1;
                } else {
                    i6 = this.f1396p;
                    i7 = 0;
                    i8 = 1;
                }
                f fVar2 = null;
                if (nVar.f1534e == i9) {
                    int k5 = this.f1398r.k();
                    int i15 = Integer.MAX_VALUE;
                    while (i7 != i6) {
                        f fVar3 = this.f1397q[i7];
                        int f4 = fVar3.f(k5);
                        if (f4 < i15) {
                            i15 = f4;
                            fVar2 = fVar3;
                        }
                        i7 += i8;
                    }
                } else {
                    int g4 = this.f1398r.g();
                    int i16 = Integer.MIN_VALUE;
                    while (i7 != i6) {
                        f fVar4 = this.f1397q[i7];
                        int i17 = fVar4.i(g4);
                        if (i17 > i16) {
                            fVar2 = fVar4;
                            i16 = i17;
                        }
                        i7 += i8;
                    }
                }
                fVar = fVar2;
                dVar.a(a4);
                dVar.f1411a[a4] = fVar.f1427e;
            } else {
                fVar = this.f1397q[i14];
            }
            cVar.f1410e = fVar;
            if (nVar.f1534e == 1) {
                r8 = 0;
                b(view, -1, false);
            } else {
                r8 = 0;
                b(view, 0, false);
            }
            if (this.t == 1) {
                w3 = RecyclerView.l.w(r8, this.f1400u, this.f1328l, r8, ((ViewGroup.MarginLayoutParams) cVar).width);
                w4 = RecyclerView.l.w(true, this.o, this.f1329m, z() + C(), ((ViewGroup.MarginLayoutParams) cVar).height);
                i4 = 0;
            } else {
                w3 = RecyclerView.l.w(true, this.f1330n, this.f1328l, B() + A(), ((ViewGroup.MarginLayoutParams) cVar).width);
                i4 = 0;
                w4 = RecyclerView.l.w(false, this.f1400u, this.f1329m, 0, ((ViewGroup.MarginLayoutParams) cVar).height);
            }
            RecyclerView recyclerView = this.f1320b;
            Rect rect = this.G;
            if (recyclerView == null) {
                rect.set(i4, i4, i4, i4);
            } else {
                rect.set(recyclerView.J(view));
            }
            c cVar2 = (c) view.getLayoutParams();
            int X0 = X0(w3, ((ViewGroup.MarginLayoutParams) cVar2).leftMargin + rect.left, ((ViewGroup.MarginLayoutParams) cVar2).rightMargin + rect.right);
            int X02 = X0(w4, ((ViewGroup.MarginLayoutParams) cVar2).topMargin + rect.top, ((ViewGroup.MarginLayoutParams) cVar2).bottomMargin + rect.bottom);
            if (p0(view, X0, X02, cVar2)) {
                view.measure(X0, X02);
            }
            if (nVar.f1534e == 1) {
                c4 = fVar.f(g);
                i5 = this.f1398r.c(view) + c4;
            } else {
                i5 = fVar.i(g);
                c4 = i5 - this.f1398r.c(view);
            }
            int i18 = nVar.f1534e;
            f fVar5 = cVar.f1410e;
            fVar5.getClass();
            if (i18 == 1) {
                c cVar3 = (c) view.getLayoutParams();
                cVar3.f1410e = fVar5;
                ArrayList<View> arrayList = fVar5.f1424a;
                arrayList.add(view);
                fVar5.c = Integer.MIN_VALUE;
                if (arrayList.size() == 1) {
                    fVar5.f1425b = Integer.MIN_VALUE;
                }
                if (cVar3.c() || cVar3.b()) {
                    fVar5.f1426d = StaggeredGridLayoutManager.this.f1398r.c(view) + fVar5.f1426d;
                }
            } else {
                c cVar4 = (c) view.getLayoutParams();
                cVar4.f1410e = fVar5;
                ArrayList<View> arrayList2 = fVar5.f1424a;
                arrayList2.add(0, view);
                fVar5.f1425b = Integer.MIN_VALUE;
                if (arrayList2.size() == 1) {
                    fVar5.c = Integer.MIN_VALUE;
                }
                if (cVar4.c() || cVar4.b()) {
                    fVar5.f1426d = StaggeredGridLayoutManager.this.f1398r.c(view) + fVar5.f1426d;
                }
            }
            if (L0() && this.t == 1) {
                c5 = this.f1399s.g() - (((this.f1396p - 1) - fVar.f1427e) * this.f1400u);
                k4 = c5 - this.f1399s.c(view);
            } else {
                k4 = this.f1399s.k() + (fVar.f1427e * this.f1400u);
                c5 = this.f1399s.c(view) + k4;
            }
            if (this.t == 1) {
                int i19 = k4;
                k4 = c4;
                c4 = i19;
                int i20 = c5;
                c5 = i5;
                i5 = i20;
            }
            RecyclerView.l.J(view, c4, k4, i5, c5);
            W0(fVar, nVar2.f1534e, i10);
            P0(rVar, nVar2);
            if (nVar2.f1536h && view.hasFocusable()) {
                this.f1403y.set(fVar.f1427e, false);
            }
            i9 = 1;
            z3 = true;
        }
        if (!z3) {
            P0(rVar, nVar2);
        }
        int k6 = nVar2.f1534e == -1 ? this.f1398r.k() - I0(this.f1398r.k()) : H0(this.f1398r.g()) - this.f1398r.g();
        if (k6 > 0) {
            return Math.min(nVar.f1532b, k6);
        }
        return 0;
    }

    public final View B0(boolean z3) {
        int k4 = this.f1398r.k();
        int g = this.f1398r.g();
        View view = null;
        for (int v = v() - 1; v >= 0; v--) {
            View u3 = u(v);
            int e4 = this.f1398r.e(u3);
            int b4 = this.f1398r.b(u3);
            if (b4 > k4 && e4 < g) {
                if (b4 <= g || !z3) {
                    return u3;
                }
                if (view == null) {
                    view = u3;
                }
            }
        }
        return view;
    }

    public final View C0(boolean z3) {
        int k4 = this.f1398r.k();
        int g = this.f1398r.g();
        int v = v();
        View view = null;
        for (int i4 = 0; i4 < v; i4++) {
            View u3 = u(i4);
            int e4 = this.f1398r.e(u3);
            if (this.f1398r.b(u3) > k4 && e4 < g) {
                if (e4 >= k4 || !z3) {
                    return u3;
                }
                if (view == null) {
                    view = u3;
                }
            }
        }
        return view;
    }

    public final void D0(RecyclerView.r rVar, RecyclerView.w wVar, boolean z3) {
        int g;
        int H0 = H0(Integer.MIN_VALUE);
        if (H0 != Integer.MIN_VALUE && (g = this.f1398r.g() - H0) > 0) {
            int i4 = g - (-T0(-g, rVar, wVar));
            if (!z3 || i4 <= 0) {
                return;
            }
            this.f1398r.o(i4);
        }
    }

    public final void E0(RecyclerView.r rVar, RecyclerView.w wVar, boolean z3) {
        int k4;
        int I0 = I0(Integer.MAX_VALUE);
        if (I0 != Integer.MAX_VALUE && (k4 = I0 - this.f1398r.k()) > 0) {
            int T0 = k4 - T0(k4, rVar, wVar);
            if (!z3 || T0 <= 0) {
                return;
            }
            this.f1398r.o(-T0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final int F(RecyclerView.r rVar, RecyclerView.w wVar) {
        return this.t == 0 ? this.f1396p : super.F(rVar, wVar);
    }

    public final int F0() {
        if (v() == 0) {
            return 0;
        }
        return RecyclerView.l.D(u(0));
    }

    public final int G0() {
        int v = v();
        if (v == 0) {
            return 0;
        }
        return RecyclerView.l.D(u(v - 1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final boolean H() {
        return this.C != 0;
    }

    public final int H0(int i4) {
        int f4 = this.f1397q[0].f(i4);
        for (int i5 = 1; i5 < this.f1396p; i5++) {
            int f5 = this.f1397q[i5].f(i4);
            if (f5 > f4) {
                f4 = f5;
            }
        }
        return f4;
    }

    public final int I0(int i4) {
        int i5 = this.f1397q[0].i(i4);
        for (int i6 = 1; i6 < this.f1396p; i6++) {
            int i7 = this.f1397q[i6].i(i4);
            if (i7 < i5) {
                i5 = i7;
            }
        }
        return i5;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void J0(int r8, int r9, int r10) {
        /*
            r7 = this;
            boolean r0 = r7.f1402x
            if (r0 == 0) goto L9
            int r0 = r7.G0()
            goto Ld
        L9:
            int r0 = r7.F0()
        Ld:
            r1 = 8
            if (r10 != r1) goto L1a
            if (r8 >= r9) goto L16
            int r2 = r9 + 1
            goto L1c
        L16:
            int r2 = r8 + 1
            r3 = r9
            goto L1d
        L1a:
            int r2 = r8 + r9
        L1c:
            r3 = r8
        L1d:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r4 = r7.B
            r4.b(r3)
            r5 = 1
            if (r10 == r5) goto L36
            r6 = 2
            if (r10 == r6) goto L32
            if (r10 == r1) goto L2b
            goto L39
        L2b:
            r4.d(r8, r5)
            r4.c(r9, r5)
            goto L39
        L32:
            r4.d(r8, r9)
            goto L39
        L36:
            r4.c(r8, r9)
        L39:
            if (r2 > r0) goto L3c
            return
        L3c:
            boolean r8 = r7.f1402x
            if (r8 == 0) goto L45
            int r8 = r7.F0()
            goto L49
        L45:
            int r8 = r7.G0()
        L49:
            if (r3 > r8) goto L4e
            r7.g0()
        L4e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.J0(int, int, int):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void K(int i4) {
        super.K(i4);
        for (int i5 = 0; i5 < this.f1396p; i5++) {
            f fVar = this.f1397q[i5];
            int i6 = fVar.f1425b;
            if (i6 != Integer.MIN_VALUE) {
                fVar.f1425b = i6 + i4;
            }
            int i7 = fVar.c;
            if (i7 != Integer.MIN_VALUE) {
                fVar.c = i7 + i4;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00cb, code lost:
    
        if (r10 == r11) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00e1, code lost:
    
        r10 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00df, code lost:
    
        r10 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00dd, code lost:
    
        if (r10 == r11) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View K0() {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.K0():android.view.View");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void L(int i4) {
        super.L(i4);
        for (int i5 = 0; i5 < this.f1396p; i5++) {
            f fVar = this.f1397q[i5];
            int i6 = fVar.f1425b;
            if (i6 != Integer.MIN_VALUE) {
                fVar.f1425b = i6 + i4;
            }
            int i7 = fVar.c;
            if (i7 != Integer.MIN_VALUE) {
                fVar.c = i7 + i4;
            }
        }
    }

    public final boolean L0() {
        RecyclerView recyclerView = this.f1320b;
        WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
        return recyclerView.getLayoutDirection() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void M(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f1320b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.K);
        }
        for (int i4 = 0; i4 < this.f1396p; i4++) {
            this.f1397q[i4].b();
        }
        recyclerView.requestLayout();
    }

    /* JADX WARN: Code restructure failed: missing block: B:266:0x03f6, code lost:
    
        if (w0() != false) goto L259;
     */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void M0(androidx.recyclerview.widget.RecyclerView.r r17, androidx.recyclerview.widget.RecyclerView.w r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 1044
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.M0(androidx.recyclerview.widget.RecyclerView$r, androidx.recyclerview.widget.RecyclerView$w, boolean):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x004a, code lost:
    
        if (r8.t == 1) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x004f, code lost:
    
        if (r8.t == 0) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x005e, code lost:
    
        if (L0() == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x006a, code lost:
    
        if (L0() == false) goto L54;
     */
    @Override // androidx.recyclerview.widget.RecyclerView.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View N(android.view.View r9, int r10, androidx.recyclerview.widget.RecyclerView.r r11, androidx.recyclerview.widget.RecyclerView.w r12) {
        /*
            Method dump skipped, instructions count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.N(android.view.View, int, androidx.recyclerview.widget.RecyclerView$r, androidx.recyclerview.widget.RecyclerView$w):android.view.View");
    }

    public final boolean N0(int i4) {
        if (this.t == 0) {
            return (i4 == -1) != this.f1402x;
        }
        return ((i4 == -1) == this.f1402x) == L0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void O(AccessibilityEvent accessibilityEvent) {
        super.O(accessibilityEvent);
        if (v() > 0) {
            View C0 = C0(false);
            View B0 = B0(false);
            if (C0 == null || B0 == null) {
                return;
            }
            int D = RecyclerView.l.D(C0);
            int D2 = RecyclerView.l.D(B0);
            if (D < D2) {
                accessibilityEvent.setFromIndex(D);
                accessibilityEvent.setToIndex(D2);
            } else {
                accessibilityEvent.setFromIndex(D2);
                accessibilityEvent.setToIndex(D);
            }
        }
    }

    public final void O0(int i4, RecyclerView.w wVar) {
        int F0;
        int i5;
        if (i4 > 0) {
            F0 = G0();
            i5 = 1;
        } else {
            F0 = F0();
            i5 = -1;
        }
        n nVar = this.v;
        nVar.f1531a = true;
        V0(F0, wVar);
        U0(i5);
        nVar.c = F0 + nVar.f1533d;
        nVar.f1532b = Math.abs(i4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0011, code lost:
    
        if (r6.f1534e == (-1)) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void P0(androidx.recyclerview.widget.RecyclerView.r r5, androidx.recyclerview.widget.n r6) {
        /*
            r4 = this;
            boolean r0 = r6.f1531a
            if (r0 == 0) goto L7c
            boolean r0 = r6.f1537i
            if (r0 == 0) goto La
            goto L7c
        La:
            int r0 = r6.f1532b
            r1 = -1
            if (r0 != 0) goto L1f
            int r0 = r6.f1534e
            if (r0 != r1) goto L19
        L13:
            int r6 = r6.g
        L15:
            r4.Q0(r6, r5)
            goto L7c
        L19:
            int r6 = r6.f1535f
        L1b:
            r4.R0(r6, r5)
            goto L7c
        L1f:
            int r0 = r6.f1534e
            r2 = 0
            r3 = 1
            if (r0 != r1) goto L50
            int r0 = r6.f1535f
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f[] r1 = r4.f1397q
            r1 = r1[r2]
            int r1 = r1.i(r0)
        L2f:
            int r2 = r4.f1396p
            if (r3 >= r2) goto L41
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f[] r2 = r4.f1397q
            r2 = r2[r3]
            int r2 = r2.i(r0)
            if (r2 <= r1) goto L3e
            r1 = r2
        L3e:
            int r3 = r3 + 1
            goto L2f
        L41:
            int r0 = r0 - r1
            if (r0 >= 0) goto L45
            goto L13
        L45:
            int r1 = r6.g
            int r6 = r6.f1532b
            int r6 = java.lang.Math.min(r0, r6)
            int r6 = r1 - r6
            goto L15
        L50:
            int r0 = r6.g
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f[] r1 = r4.f1397q
            r1 = r1[r2]
            int r1 = r1.f(r0)
        L5a:
            int r2 = r4.f1396p
            if (r3 >= r2) goto L6c
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f[] r2 = r4.f1397q
            r2 = r2[r3]
            int r2 = r2.f(r0)
            if (r2 >= r1) goto L69
            r1 = r2
        L69:
            int r3 = r3 + 1
            goto L5a
        L6c:
            int r0 = r6.g
            int r1 = r1 - r0
            if (r1 >= 0) goto L72
            goto L19
        L72:
            int r0 = r6.f1535f
            int r6 = r6.f1532b
            int r6 = java.lang.Math.min(r1, r6)
            int r6 = r6 + r0
            goto L1b
        L7c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.P0(androidx.recyclerview.widget.RecyclerView$r, androidx.recyclerview.widget.n):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void Q(RecyclerView.r rVar, RecyclerView.w wVar, View view, h0.d dVar) {
        int i4;
        int i5;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof c)) {
            P(view, dVar);
            return;
        }
        c cVar = (c) layoutParams;
        int i6 = 1;
        int i7 = -1;
        if (this.t == 0) {
            f fVar = cVar.f1410e;
            i5 = fVar == null ? -1 : fVar.f1427e;
            i4 = -1;
        } else {
            f fVar2 = cVar.f1410e;
            i4 = fVar2 == null ? -1 : fVar2.f1427e;
            i5 = -1;
            i6 = -1;
            i7 = 1;
        }
        dVar.i(d.c.a(i5, i6, i4, i7, false));
    }

    public final void Q0(int i4, RecyclerView.r rVar) {
        for (int v = v() - 1; v >= 0; v--) {
            View u3 = u(v);
            if (this.f1398r.e(u3) < i4 || this.f1398r.n(u3) < i4) {
                return;
            }
            c cVar = (c) u3.getLayoutParams();
            cVar.getClass();
            if (cVar.f1410e.f1424a.size() == 1) {
                return;
            }
            f fVar = cVar.f1410e;
            ArrayList<View> arrayList = fVar.f1424a;
            int size = arrayList.size();
            View remove = arrayList.remove(size - 1);
            c h4 = f.h(remove);
            h4.f1410e = null;
            if (h4.c() || h4.b()) {
                fVar.f1426d -= StaggeredGridLayoutManager.this.f1398r.c(remove);
            }
            if (size == 1) {
                fVar.f1425b = Integer.MIN_VALUE;
            }
            fVar.c = Integer.MIN_VALUE;
            d0(u3, rVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void R(int i4, int i5) {
        J0(i4, i5, 1);
    }

    public final void R0(int i4, RecyclerView.r rVar) {
        while (v() > 0) {
            View u3 = u(0);
            if (this.f1398r.b(u3) > i4 || this.f1398r.m(u3) > i4) {
                return;
            }
            c cVar = (c) u3.getLayoutParams();
            cVar.getClass();
            if (cVar.f1410e.f1424a.size() == 1) {
                return;
            }
            f fVar = cVar.f1410e;
            ArrayList<View> arrayList = fVar.f1424a;
            View remove = arrayList.remove(0);
            c h4 = f.h(remove);
            h4.f1410e = null;
            if (arrayList.size() == 0) {
                fVar.c = Integer.MIN_VALUE;
            }
            if (h4.c() || h4.b()) {
                fVar.f1426d -= StaggeredGridLayoutManager.this.f1398r.c(remove);
            }
            fVar.f1425b = Integer.MIN_VALUE;
            d0(u3, rVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void S() {
        d dVar = this.B;
        int[] iArr = dVar.f1411a;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        dVar.f1412b = null;
        g0();
    }

    public final void S0() {
        this.f1402x = (this.t == 1 || !L0()) ? this.f1401w : !this.f1401w;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void T(int i4, int i5) {
        J0(i4, i5, 8);
    }

    public final int T0(int i4, RecyclerView.r rVar, RecyclerView.w wVar) {
        if (v() == 0 || i4 == 0) {
            return 0;
        }
        O0(i4, wVar);
        n nVar = this.v;
        int A0 = A0(rVar, nVar, wVar);
        if (nVar.f1532b >= A0) {
            i4 = i4 < 0 ? -A0 : A0;
        }
        this.f1398r.o(-i4);
        this.D = this.f1402x;
        nVar.f1532b = 0;
        P0(rVar, nVar);
        return i4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void U(int i4, int i5) {
        J0(i4, i5, 2);
    }

    public final void U0(int i4) {
        n nVar = this.v;
        nVar.f1534e = i4;
        nVar.f1533d = this.f1402x != (i4 == -1) ? -1 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void V(int i4, int i5) {
        J0(i4, i5, 4);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void V0(int r5, androidx.recyclerview.widget.RecyclerView.w r6) {
        /*
            r4 = this;
            androidx.recyclerview.widget.n r0 = r4.v
            r1 = 0
            r0.f1532b = r1
            r0.c = r5
            androidx.recyclerview.widget.RecyclerView$v r2 = r4.f1322e
            r3 = 1
            if (r2 == 0) goto L12
            boolean r2 = r2.f1355e
            if (r2 == 0) goto L12
            r2 = 1
            goto L13
        L12:
            r2 = 0
        L13:
            if (r2 == 0) goto L33
            int r6 = r6.f1363a
            r2 = -1
            if (r6 == r2) goto L33
            boolean r2 = r4.f1402x
            if (r6 >= r5) goto L20
            r5 = 1
            goto L21
        L20:
            r5 = 0
        L21:
            if (r2 != r5) goto L2a
            androidx.recyclerview.widget.s r5 = r4.f1398r
            int r5 = r5.l()
            goto L34
        L2a:
            androidx.recyclerview.widget.s r5 = r4.f1398r
            int r5 = r5.l()
            r6 = r5
            r5 = 0
            goto L35
        L33:
            r5 = 0
        L34:
            r6 = 0
        L35:
            androidx.recyclerview.widget.RecyclerView r2 = r4.f1320b
            if (r2 == 0) goto L3f
            boolean r2 = r2.f1284i
            if (r2 == 0) goto L3f
            r2 = 1
            goto L40
        L3f:
            r2 = 0
        L40:
            if (r2 == 0) goto L55
            androidx.recyclerview.widget.s r2 = r4.f1398r
            int r2 = r2.k()
            int r2 = r2 - r6
            r0.f1535f = r2
            androidx.recyclerview.widget.s r6 = r4.f1398r
            int r6 = r6.g()
            int r6 = r6 + r5
            r0.g = r6
            goto L61
        L55:
            androidx.recyclerview.widget.s r2 = r4.f1398r
            int r2 = r2.f()
            int r2 = r2 + r5
            r0.g = r2
            int r5 = -r6
            r0.f1535f = r5
        L61:
            r0.f1536h = r1
            r0.f1531a = r3
            androidx.recyclerview.widget.s r5 = r4.f1398r
            int r5 = r5.i()
            if (r5 != 0) goto L76
            androidx.recyclerview.widget.s r5 = r4.f1398r
            int r5 = r5.f()
            if (r5 != 0) goto L76
            r1 = 1
        L76:
            r0.f1537i = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.V0(int, androidx.recyclerview.widget.RecyclerView$w):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void W(RecyclerView.r rVar, RecyclerView.w wVar) {
        M0(rVar, wVar, true);
    }

    public final void W0(f fVar, int i4, int i5) {
        int i6 = fVar.f1426d;
        if (i4 == -1) {
            int i7 = fVar.f1425b;
            if (i7 == Integer.MIN_VALUE) {
                View view = fVar.f1424a.get(0);
                c h4 = f.h(view);
                fVar.f1425b = StaggeredGridLayoutManager.this.f1398r.e(view);
                h4.getClass();
                i7 = fVar.f1425b;
            }
            if (i7 + i6 > i5) {
                return;
            }
        } else {
            int i8 = fVar.c;
            if (i8 == Integer.MIN_VALUE) {
                fVar.a();
                i8 = fVar.c;
            }
            if (i8 - i6 < i5) {
                return;
            }
        }
        this.f1403y.set(fVar.f1427e, false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void X(RecyclerView.w wVar) {
        this.f1404z = -1;
        this.A = Integer.MIN_VALUE;
        this.F = null;
        this.H.a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void Y(Parcelable parcelable) {
        if (parcelable instanceof e) {
            this.F = (e) parcelable;
            g0();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final Parcelable Z() {
        int i4;
        int k4;
        int[] iArr;
        e eVar = this.F;
        if (eVar != null) {
            return new e(eVar);
        }
        e eVar2 = new e();
        eVar2.f1421j = this.f1401w;
        eVar2.f1422k = this.D;
        eVar2.f1423l = this.E;
        d dVar = this.B;
        if (dVar == null || (iArr = dVar.f1411a) == null) {
            eVar2.g = 0;
        } else {
            eVar2.f1419h = iArr;
            eVar2.g = iArr.length;
            eVar2.f1420i = dVar.f1412b;
        }
        if (v() > 0) {
            eVar2.c = this.D ? G0() : F0();
            View B0 = this.f1402x ? B0(true) : C0(true);
            eVar2.f1416d = B0 != null ? RecyclerView.l.D(B0) : -1;
            int i5 = this.f1396p;
            eVar2.f1417e = i5;
            eVar2.f1418f = new int[i5];
            for (int i6 = 0; i6 < this.f1396p; i6++) {
                if (this.D) {
                    i4 = this.f1397q[i6].f(Integer.MIN_VALUE);
                    if (i4 != Integer.MIN_VALUE) {
                        k4 = this.f1398r.g();
                        i4 -= k4;
                        eVar2.f1418f[i6] = i4;
                    } else {
                        eVar2.f1418f[i6] = i4;
                    }
                } else {
                    i4 = this.f1397q[i6].i(Integer.MIN_VALUE);
                    if (i4 != Integer.MIN_VALUE) {
                        k4 = this.f1398r.k();
                        i4 -= k4;
                        eVar2.f1418f[i6] = i4;
                    } else {
                        eVar2.f1418f[i6] = i4;
                    }
                }
            }
        } else {
            eVar2.c = -1;
            eVar2.f1416d = -1;
            eVar2.f1417e = 0;
        }
        return eVar2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.v.b
    public final PointF a(int i4) {
        int v02 = v0(i4);
        PointF pointF = new PointF();
        if (v02 == 0) {
            return null;
        }
        if (this.t == 0) {
            pointF.x = v02;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = v02;
        }
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void a0(int i4) {
        if (i4 == 0) {
            w0();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void c(String str) {
        if (this.F == null) {
            super.c(str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final boolean d() {
        return this.t == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final boolean e() {
        return this.t == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final boolean f(RecyclerView.m mVar) {
        return mVar instanceof c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void h(int i4, int i5, RecyclerView.w wVar, RecyclerView.l.c cVar) {
        n nVar;
        int f4;
        int i6;
        if (this.t != 0) {
            i4 = i5;
        }
        if (v() == 0 || i4 == 0) {
            return;
        }
        O0(i4, wVar);
        int[] iArr = this.J;
        if (iArr == null || iArr.length < this.f1396p) {
            this.J = new int[this.f1396p];
        }
        int i7 = 0;
        int i8 = 0;
        while (true) {
            int i9 = this.f1396p;
            nVar = this.v;
            if (i7 >= i9) {
                break;
            }
            if (nVar.f1533d == -1) {
                f4 = nVar.f1535f;
                i6 = this.f1397q[i7].i(f4);
            } else {
                f4 = this.f1397q[i7].f(nVar.g);
                i6 = nVar.g;
            }
            int i10 = f4 - i6;
            if (i10 >= 0) {
                this.J[i8] = i10;
                i8++;
            }
            i7++;
        }
        Arrays.sort(this.J, 0, i8);
        for (int i11 = 0; i11 < i8; i11++) {
            int i12 = nVar.c;
            if (!(i12 >= 0 && i12 < wVar.b())) {
                return;
            }
            ((m.b) cVar).a(nVar.c, this.J[i11]);
            nVar.c += nVar.f1533d;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final int h0(int i4, RecyclerView.r rVar, RecyclerView.w wVar) {
        return T0(i4, rVar, wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void i0(int i4) {
        e eVar = this.F;
        if (eVar != null && eVar.c != i4) {
            eVar.f1418f = null;
            eVar.f1417e = 0;
            eVar.c = -1;
            eVar.f1416d = -1;
        }
        this.f1404z = i4;
        this.A = Integer.MIN_VALUE;
        g0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final int j(RecyclerView.w wVar) {
        return x0(wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final int j0(int i4, RecyclerView.r rVar, RecyclerView.w wVar) {
        return T0(i4, rVar, wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final int k(RecyclerView.w wVar) {
        return y0(wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final int l(RecyclerView.w wVar) {
        return z0(wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final int m(RecyclerView.w wVar) {
        return x0(wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void m0(Rect rect, int i4, int i5) {
        int g;
        int g4;
        int B = B() + A();
        int z3 = z() + C();
        if (this.t == 1) {
            int height = rect.height() + z3;
            RecyclerView recyclerView = this.f1320b;
            WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
            g4 = RecyclerView.l.g(i5, height, recyclerView.getMinimumHeight());
            g = RecyclerView.l.g(i4, (this.f1400u * this.f1396p) + B, this.f1320b.getMinimumWidth());
        } else {
            int width = rect.width() + B;
            RecyclerView recyclerView2 = this.f1320b;
            WeakHashMap<View, String> weakHashMap2 = g0.s.f2530a;
            g = RecyclerView.l.g(i4, width, recyclerView2.getMinimumWidth());
            g4 = RecyclerView.l.g(i5, (this.f1400u * this.f1396p) + z3, this.f1320b.getMinimumHeight());
        }
        this.f1320b.setMeasuredDimension(g, g4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final int n(RecyclerView.w wVar) {
        return y0(wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final int o(RecyclerView.w wVar) {
        return z0(wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final RecyclerView.m r() {
        return this.t == 0 ? new c(-2, -1) : new c(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final RecyclerView.m s(Context context, AttributeSet attributeSet) {
        return new c(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void s0(RecyclerView recyclerView, int i4) {
        o oVar = new o(recyclerView.getContext());
        oVar.f1352a = i4;
        t0(oVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final RecyclerView.m t(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new c((ViewGroup.MarginLayoutParams) layoutParams) : new c(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final boolean u0() {
        return this.F == null;
    }

    public final int v0(int i4) {
        if (v() == 0) {
            return this.f1402x ? 1 : -1;
        }
        return (i4 < F0()) != this.f1402x ? -1 : 1;
    }

    public final boolean w0() {
        int F0;
        if (v() != 0 && this.C != 0 && this.g) {
            if (this.f1402x) {
                F0 = G0();
                F0();
            } else {
                F0 = F0();
                G0();
            }
            if (F0 == 0 && K0() != null) {
                d dVar = this.B;
                int[] iArr = dVar.f1411a;
                if (iArr != null) {
                    Arrays.fill(iArr, -1);
                }
                dVar.f1412b = null;
                this.f1323f = true;
                g0();
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final int x(RecyclerView.r rVar, RecyclerView.w wVar) {
        return this.t == 1 ? this.f1396p : super.x(rVar, wVar);
    }

    public final int x0(RecyclerView.w wVar) {
        if (v() == 0) {
            return 0;
        }
        s sVar = this.f1398r;
        boolean z3 = this.I;
        return y.a(wVar, sVar, C0(!z3), B0(!z3), this, this.I);
    }

    public final int y0(RecyclerView.w wVar) {
        if (v() == 0) {
            return 0;
        }
        s sVar = this.f1398r;
        boolean z3 = this.I;
        return y.b(wVar, sVar, C0(!z3), B0(!z3), this, this.I, this.f1402x);
    }

    public final int z0(RecyclerView.w wVar) {
        if (v() == 0) {
            return 0;
        }
        s sVar = this.f1398r;
        boolean z3 = this.I;
        return y.c(wVar, sVar, C0(!z3), B0(!z3), this, this.I);
    }
}
