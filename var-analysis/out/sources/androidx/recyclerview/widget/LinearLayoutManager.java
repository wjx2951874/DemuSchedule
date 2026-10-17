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
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class LinearLayoutManager extends RecyclerView.l implements RecyclerView.v.b {
    public final a A;
    public final b B;
    public final int C;
    public final int[] D;

    /* renamed from: p, reason: collision with root package name */
    public int f1239p;

    /* renamed from: q, reason: collision with root package name */
    public c f1240q;

    /* renamed from: r, reason: collision with root package name */
    public s f1241r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f1242s;
    public boolean t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f1243u;
    public boolean v;

    /* renamed from: w, reason: collision with root package name */
    public final boolean f1244w;

    /* renamed from: x, reason: collision with root package name */
    public int f1245x;

    /* renamed from: y, reason: collision with root package name */
    public int f1246y;

    /* renamed from: z, reason: collision with root package name */
    public d f1247z;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public s f1248a;

        /* renamed from: b, reason: collision with root package name */
        public int f1249b;
        public int c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f1250d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f1251e;

        public a() {
            c();
        }

        public final void a(View view, int i4) {
            if (this.f1250d) {
                int b4 = this.f1248a.b(view);
                s sVar = this.f1248a;
                this.c = (Integer.MIN_VALUE == sVar.f1547b ? 0 : sVar.l() - sVar.f1547b) + b4;
            } else {
                this.c = this.f1248a.e(view);
            }
            this.f1249b = i4;
        }

        public final void b(View view, int i4) {
            int min;
            s sVar = this.f1248a;
            int l4 = Integer.MIN_VALUE == sVar.f1547b ? 0 : sVar.l() - sVar.f1547b;
            if (l4 >= 0) {
                a(view, i4);
                return;
            }
            this.f1249b = i4;
            if (this.f1250d) {
                int g = (this.f1248a.g() - l4) - this.f1248a.b(view);
                this.c = this.f1248a.g() - g;
                if (g <= 0) {
                    return;
                }
                int c = this.c - this.f1248a.c(view);
                int k4 = this.f1248a.k();
                int min2 = c - (Math.min(this.f1248a.e(view) - k4, 0) + k4);
                if (min2 >= 0) {
                    return;
                } else {
                    min = Math.min(g, -min2) + this.c;
                }
            } else {
                int e4 = this.f1248a.e(view);
                int k5 = e4 - this.f1248a.k();
                this.c = e4;
                if (k5 <= 0) {
                    return;
                }
                int g4 = (this.f1248a.g() - Math.min(0, (this.f1248a.g() - l4) - this.f1248a.b(view))) - (this.f1248a.c(view) + e4);
                if (g4 >= 0) {
                    return;
                } else {
                    min = this.c - Math.min(k5, -g4);
                }
            }
            this.c = min;
        }

        public final void c() {
            this.f1249b = -1;
            this.c = Integer.MIN_VALUE;
            this.f1250d = false;
            this.f1251e = false;
        }

        public final String toString() {
            return "AnchorInfo{mPosition=" + this.f1249b + ", mCoordinate=" + this.c + ", mLayoutFromEnd=" + this.f1250d + ", mValid=" + this.f1251e + '}';
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public int f1252a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f1253b;
        public boolean c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f1254d;
    }

    public static class c {

        /* renamed from: b, reason: collision with root package name */
        public int f1256b;
        public int c;

        /* renamed from: d, reason: collision with root package name */
        public int f1257d;

        /* renamed from: e, reason: collision with root package name */
        public int f1258e;

        /* renamed from: f, reason: collision with root package name */
        public int f1259f;
        public int g;

        /* renamed from: j, reason: collision with root package name */
        public int f1262j;

        /* renamed from: l, reason: collision with root package name */
        public boolean f1264l;

        /* renamed from: a, reason: collision with root package name */
        public boolean f1255a = true;

        /* renamed from: h, reason: collision with root package name */
        public int f1260h = 0;

        /* renamed from: i, reason: collision with root package name */
        public int f1261i = 0;

        /* renamed from: k, reason: collision with root package name */
        public List<RecyclerView.z> f1263k = null;

        public final void a(View view) {
            int a4;
            int size = this.f1263k.size();
            View view2 = null;
            int i4 = Integer.MAX_VALUE;
            for (int i5 = 0; i5 < size; i5++) {
                View view3 = this.f1263k.get(i5).f1381a;
                RecyclerView.m mVar = (RecyclerView.m) view3.getLayoutParams();
                if (view3 != view && !mVar.c() && (a4 = (mVar.a() - this.f1257d) * this.f1258e) >= 0 && a4 < i4) {
                    view2 = view3;
                    if (a4 == 0) {
                        break;
                    } else {
                        i4 = a4;
                    }
                }
            }
            this.f1257d = view2 == null ? -1 : ((RecyclerView.m) view2.getLayoutParams()).a();
        }

        public final View b(RecyclerView.r rVar) {
            List<RecyclerView.z> list = this.f1263k;
            if (list == null) {
                View view = rVar.j(this.f1257d, Long.MAX_VALUE).f1381a;
                this.f1257d += this.f1258e;
                return view;
            }
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view2 = this.f1263k.get(i4).f1381a;
                RecyclerView.m mVar = (RecyclerView.m) view2.getLayoutParams();
                if (!mVar.c() && this.f1257d == mVar.a()) {
                    a(view2);
                    return view2;
                }
            }
            return null;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class d implements Parcelable {
        public static final Parcelable.Creator<d> CREATOR = new a();
        public int c;

        /* renamed from: d, reason: collision with root package name */
        public int f1265d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f1266e;

        public static class a implements Parcelable.Creator<d> {
            @Override // android.os.Parcelable.Creator
            public final d createFromParcel(Parcel parcel) {
                return new d(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final d[] newArray(int i4) {
                return new d[i4];
            }
        }

        public d() {
        }

        public d(Parcel parcel) {
            this.c = parcel.readInt();
            this.f1265d = parcel.readInt();
            this.f1266e = parcel.readInt() == 1;
        }

        public d(d dVar) {
            this.c = dVar.c;
            this.f1265d = dVar.f1265d;
            this.f1266e = dVar.f1266e;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i4) {
            parcel.writeInt(this.c);
            parcel.writeInt(this.f1265d);
            parcel.writeInt(this.f1266e ? 1 : 0);
        }
    }

    public LinearLayoutManager(int i4) {
        this.f1239p = 1;
        this.t = false;
        this.f1243u = false;
        this.v = false;
        this.f1244w = true;
        this.f1245x = -1;
        this.f1246y = Integer.MIN_VALUE;
        this.f1247z = null;
        this.A = new a();
        this.B = new b();
        this.C = 2;
        this.D = new int[2];
        V0(i4);
        c(null);
        if (this.t) {
            this.t = false;
            g0();
        }
    }

    public final int A0(int i4) {
        return i4 != 1 ? i4 != 2 ? i4 != 17 ? i4 != 33 ? i4 != 66 ? (i4 == 130 && this.f1239p == 1) ? 1 : Integer.MIN_VALUE : this.f1239p == 0 ? 1 : Integer.MIN_VALUE : this.f1239p == 1 ? -1 : Integer.MIN_VALUE : this.f1239p == 0 ? -1 : Integer.MIN_VALUE : (this.f1239p != 1 && O0()) ? -1 : 1 : (this.f1239p != 1 && O0()) ? 1 : -1;
    }

    public final void B0() {
        if (this.f1240q == null) {
            this.f1240q = new c();
        }
    }

    public final int C0(RecyclerView.r rVar, c cVar, RecyclerView.w wVar, boolean z3) {
        int i4 = cVar.c;
        int i5 = cVar.g;
        if (i5 != Integer.MIN_VALUE) {
            if (i4 < 0) {
                cVar.g = i5 + i4;
            }
            R0(rVar, cVar);
        }
        int i6 = cVar.c + cVar.f1260h;
        while (true) {
            if (!cVar.f1264l && i6 <= 0) {
                break;
            }
            int i7 = cVar.f1257d;
            if (!(i7 >= 0 && i7 < wVar.b())) {
                break;
            }
            b bVar = this.B;
            bVar.f1252a = 0;
            bVar.f1253b = false;
            bVar.c = false;
            bVar.f1254d = false;
            P0(rVar, wVar, cVar, bVar);
            if (!bVar.f1253b) {
                int i8 = cVar.f1256b;
                int i9 = bVar.f1252a;
                cVar.f1256b = (cVar.f1259f * i9) + i8;
                if (!bVar.c || cVar.f1263k != null || !wVar.g) {
                    cVar.c -= i9;
                    i6 -= i9;
                }
                int i10 = cVar.g;
                if (i10 != Integer.MIN_VALUE) {
                    int i11 = i10 + i9;
                    cVar.g = i11;
                    int i12 = cVar.c;
                    if (i12 < 0) {
                        cVar.g = i11 + i12;
                    }
                    R0(rVar, cVar);
                }
                if (z3 && bVar.f1254d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i4 - cVar.c;
    }

    public final View D0(boolean z3) {
        int v;
        int i4;
        if (this.f1243u) {
            i4 = v();
            v = 0;
        } else {
            v = v() - 1;
            i4 = -1;
        }
        return I0(v, i4, z3);
    }

    public final View E0(boolean z3) {
        int v;
        int i4;
        if (this.f1243u) {
            v = -1;
            i4 = v() - 1;
        } else {
            v = v();
            i4 = 0;
        }
        return I0(i4, v, z3);
    }

    public final int F0() {
        View I0 = I0(0, v(), false);
        if (I0 == null) {
            return -1;
        }
        return RecyclerView.l.D(I0);
    }

    public final int G0() {
        View I0 = I0(v() - 1, -1, false);
        if (I0 == null) {
            return -1;
        }
        return RecyclerView.l.D(I0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final boolean H() {
        return true;
    }

    public final View H0(int i4, int i5) {
        int i6;
        int i7;
        B0();
        if ((i5 > i4 ? (char) 1 : i5 < i4 ? (char) 65535 : (char) 0) == 0) {
            return u(i4);
        }
        if (this.f1241r.e(u(i4)) < this.f1241r.k()) {
            i6 = 16644;
            i7 = 16388;
        } else {
            i6 = 4161;
            i7 = 4097;
        }
        return (this.f1239p == 0 ? this.c : this.f1321d).a(i4, i5, i6, i7);
    }

    public final View I0(int i4, int i5, boolean z3) {
        B0();
        return (this.f1239p == 0 ? this.c : this.f1321d).a(i4, i5, z3 ? 24579 : 320, 320);
    }

    public View J0(RecyclerView.r rVar, RecyclerView.w wVar, int i4, int i5, int i6) {
        B0();
        int k4 = this.f1241r.k();
        int g = this.f1241r.g();
        int i7 = i5 > i4 ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i4 != i5) {
            View u3 = u(i4);
            int D = RecyclerView.l.D(u3);
            if (D >= 0 && D < i6) {
                if (((RecyclerView.m) u3.getLayoutParams()).c()) {
                    if (view2 == null) {
                        view2 = u3;
                    }
                } else {
                    if (this.f1241r.e(u3) < g && this.f1241r.b(u3) >= k4) {
                        return u3;
                    }
                    if (view == null) {
                        view = u3;
                    }
                }
            }
            i4 += i7;
        }
        return view != null ? view : view2;
    }

    public final int K0(int i4, RecyclerView.r rVar, RecyclerView.w wVar, boolean z3) {
        int g;
        int g4 = this.f1241r.g() - i4;
        if (g4 <= 0) {
            return 0;
        }
        int i5 = -U0(-g4, rVar, wVar);
        int i6 = i4 + i5;
        if (!z3 || (g = this.f1241r.g() - i6) <= 0) {
            return i5;
        }
        this.f1241r.o(g);
        return g + i5;
    }

    public final int L0(int i4, RecyclerView.r rVar, RecyclerView.w wVar, boolean z3) {
        int k4;
        int k5 = i4 - this.f1241r.k();
        if (k5 <= 0) {
            return 0;
        }
        int i5 = -U0(k5, rVar, wVar);
        int i6 = i4 + i5;
        if (!z3 || (k4 = i6 - this.f1241r.k()) <= 0) {
            return i5;
        }
        this.f1241r.o(-k4);
        return i5 - k4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void M(RecyclerView recyclerView) {
    }

    public final View M0() {
        return u(this.f1243u ? 0 : v() - 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public View N(View view, int i4, RecyclerView.r rVar, RecyclerView.w wVar) {
        int A0;
        T0();
        if (v() == 0 || (A0 = A0(i4)) == Integer.MIN_VALUE) {
            return null;
        }
        B0();
        X0(A0, (int) (this.f1241r.l() * 0.33333334f), false, wVar);
        c cVar = this.f1240q;
        cVar.g = Integer.MIN_VALUE;
        cVar.f1255a = false;
        C0(rVar, cVar, wVar, true);
        View H0 = A0 == -1 ? this.f1243u ? H0(v() - 1, -1) : H0(0, v()) : this.f1243u ? H0(0, v()) : H0(v() - 1, -1);
        View N0 = A0 == -1 ? N0() : M0();
        if (!N0.hasFocusable()) {
            return H0;
        }
        if (H0 == null) {
            return null;
        }
        return N0;
    }

    public final View N0() {
        return u(this.f1243u ? v() - 1 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void O(AccessibilityEvent accessibilityEvent) {
        super.O(accessibilityEvent);
        if (v() > 0) {
            accessibilityEvent.setFromIndex(F0());
            accessibilityEvent.setToIndex(G0());
        }
    }

    public final boolean O0() {
        RecyclerView recyclerView = this.f1320b;
        WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
        return recyclerView.getLayoutDirection() == 1;
    }

    public void P0(RecyclerView.r rVar, RecyclerView.w wVar, c cVar, b bVar) {
        int d4;
        int i4;
        int i5;
        int i6;
        int A;
        int i7;
        View b4 = cVar.b(rVar);
        if (b4 == null) {
            bVar.f1253b = true;
            return;
        }
        RecyclerView.m mVar = (RecyclerView.m) b4.getLayoutParams();
        if (cVar.f1263k == null) {
            if (this.f1243u == (cVar.f1259f == -1)) {
                b(b4, -1, false);
            } else {
                b(b4, 0, false);
            }
        } else {
            if (this.f1243u == (cVar.f1259f == -1)) {
                b(b4, -1, true);
            } else {
                b(b4, 0, true);
            }
        }
        RecyclerView.m mVar2 = (RecyclerView.m) b4.getLayoutParams();
        Rect J = this.f1320b.J(b4);
        int i8 = J.left + J.right + 0;
        int i9 = J.top + J.bottom + 0;
        int w3 = RecyclerView.l.w(d(), this.f1330n, this.f1328l, B() + A() + ((ViewGroup.MarginLayoutParams) mVar2).leftMargin + ((ViewGroup.MarginLayoutParams) mVar2).rightMargin + i8, ((ViewGroup.MarginLayoutParams) mVar2).width);
        int w4 = RecyclerView.l.w(e(), this.o, this.f1329m, z() + C() + ((ViewGroup.MarginLayoutParams) mVar2).topMargin + ((ViewGroup.MarginLayoutParams) mVar2).bottomMargin + i9, ((ViewGroup.MarginLayoutParams) mVar2).height);
        if (p0(b4, w3, w4, mVar2)) {
            b4.measure(w3, w4);
        }
        bVar.f1252a = this.f1241r.c(b4);
        if (this.f1239p == 1) {
            if (O0()) {
                i6 = this.f1330n - B();
                A = i6 - this.f1241r.d(b4);
            } else {
                A = A();
                i6 = this.f1241r.d(b4) + A;
            }
            int i10 = cVar.f1259f;
            i5 = cVar.f1256b;
            if (i10 == -1) {
                i7 = A;
                d4 = i5;
                i5 -= bVar.f1252a;
            } else {
                i7 = A;
                d4 = bVar.f1252a + i5;
            }
            i4 = i7;
        } else {
            int C = C();
            d4 = this.f1241r.d(b4) + C;
            int i11 = cVar.f1259f;
            int i12 = cVar.f1256b;
            if (i11 == -1) {
                i4 = i12 - bVar.f1252a;
                i6 = i12;
                i5 = C;
            } else {
                int i13 = bVar.f1252a + i12;
                i4 = i12;
                i5 = C;
                i6 = i13;
            }
        }
        RecyclerView.l.J(b4, i4, i5, i6, d4);
        if (mVar.c() || mVar.b()) {
            bVar.c = true;
        }
        bVar.f1254d = b4.hasFocusable();
    }

    public void Q0(RecyclerView.r rVar, RecyclerView.w wVar, a aVar, int i4) {
    }

    public final void R0(RecyclerView.r rVar, c cVar) {
        if (!cVar.f1255a || cVar.f1264l) {
            return;
        }
        int i4 = cVar.g;
        int i5 = cVar.f1261i;
        if (cVar.f1259f == -1) {
            int v = v();
            if (i4 < 0) {
                return;
            }
            int f4 = (this.f1241r.f() - i4) + i5;
            if (this.f1243u) {
                for (int i6 = 0; i6 < v; i6++) {
                    View u3 = u(i6);
                    if (this.f1241r.e(u3) < f4 || this.f1241r.n(u3) < f4) {
                        S0(rVar, 0, i6);
                        return;
                    }
                }
                return;
            }
            int i7 = v - 1;
            for (int i8 = i7; i8 >= 0; i8--) {
                View u4 = u(i8);
                if (this.f1241r.e(u4) < f4 || this.f1241r.n(u4) < f4) {
                    S0(rVar, i7, i8);
                    return;
                }
            }
            return;
        }
        if (i4 < 0) {
            return;
        }
        int i9 = i4 - i5;
        int v3 = v();
        if (!this.f1243u) {
            for (int i10 = 0; i10 < v3; i10++) {
                View u5 = u(i10);
                if (this.f1241r.b(u5) > i9 || this.f1241r.m(u5) > i9) {
                    S0(rVar, 0, i10);
                    return;
                }
            }
            return;
        }
        int i11 = v3 - 1;
        for (int i12 = i11; i12 >= 0; i12--) {
            View u6 = u(i12);
            if (this.f1241r.b(u6) > i9 || this.f1241r.m(u6) > i9) {
                S0(rVar, i11, i12);
                return;
            }
        }
    }

    public final void S0(RecyclerView.r rVar, int i4, int i5) {
        if (i4 == i5) {
            return;
        }
        if (i5 <= i4) {
            while (i4 > i5) {
                View u3 = u(i4);
                e0(i4);
                rVar.g(u3);
                i4--;
            }
            return;
        }
        while (true) {
            i5--;
            if (i5 < i4) {
                return;
            }
            View u4 = u(i5);
            e0(i5);
            rVar.g(u4);
        }
    }

    public final void T0() {
        this.f1243u = (this.f1239p == 1 || !O0()) ? this.t : !this.t;
    }

    public final int U0(int i4, RecyclerView.r rVar, RecyclerView.w wVar) {
        if (v() == 0 || i4 == 0) {
            return 0;
        }
        B0();
        this.f1240q.f1255a = true;
        int i5 = i4 > 0 ? 1 : -1;
        int abs = Math.abs(i4);
        X0(i5, abs, true, wVar);
        c cVar = this.f1240q;
        int C0 = C0(rVar, cVar, wVar, false) + cVar.g;
        if (C0 < 0) {
            return 0;
        }
        if (abs > C0) {
            i4 = i5 * C0;
        }
        this.f1241r.o(-i4);
        this.f1240q.f1262j = i4;
        return i4;
    }

    public final void V0(int i4) {
        if (i4 != 0 && i4 != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i4);
        }
        c(null);
        if (i4 != this.f1239p || this.f1241r == null) {
            s a4 = s.a(this, i4);
            this.f1241r = a4;
            this.A.f1248a = a4;
            this.f1239p = i4;
            g0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:147:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0298  */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v40 */
    @Override // androidx.recyclerview.widget.RecyclerView.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void W(androidx.recyclerview.widget.RecyclerView.r r18, androidx.recyclerview.widget.RecyclerView.w r19) {
        /*
            Method dump skipped, instructions count: 1215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.LinearLayoutManager.W(androidx.recyclerview.widget.RecyclerView$r, androidx.recyclerview.widget.RecyclerView$w):void");
    }

    public void W0(boolean z3) {
        c(null);
        if (this.v == z3) {
            return;
        }
        this.v = z3;
        g0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void X(RecyclerView.w wVar) {
        this.f1247z = null;
        this.f1245x = -1;
        this.f1246y = Integer.MIN_VALUE;
        this.A.c();
    }

    public final void X0(int i4, int i5, boolean z3, RecyclerView.w wVar) {
        int k4;
        this.f1240q.f1264l = this.f1241r.i() == 0 && this.f1241r.f() == 0;
        this.f1240q.f1259f = i4;
        int[] iArr = this.D;
        iArr[0] = 0;
        iArr[1] = 0;
        v0(wVar, iArr);
        int max = Math.max(0, iArr[0]);
        int max2 = Math.max(0, iArr[1]);
        boolean z4 = i4 == 1;
        c cVar = this.f1240q;
        int i6 = z4 ? max2 : max;
        cVar.f1260h = i6;
        if (!z4) {
            max = max2;
        }
        cVar.f1261i = max;
        if (z4) {
            cVar.f1260h = this.f1241r.h() + i6;
            View M0 = M0();
            c cVar2 = this.f1240q;
            cVar2.f1258e = this.f1243u ? -1 : 1;
            int D = RecyclerView.l.D(M0);
            c cVar3 = this.f1240q;
            cVar2.f1257d = D + cVar3.f1258e;
            cVar3.f1256b = this.f1241r.b(M0);
            k4 = this.f1241r.b(M0) - this.f1241r.g();
        } else {
            View N0 = N0();
            c cVar4 = this.f1240q;
            cVar4.f1260h = this.f1241r.k() + cVar4.f1260h;
            c cVar5 = this.f1240q;
            cVar5.f1258e = this.f1243u ? 1 : -1;
            int D2 = RecyclerView.l.D(N0);
            c cVar6 = this.f1240q;
            cVar5.f1257d = D2 + cVar6.f1258e;
            cVar6.f1256b = this.f1241r.e(N0);
            k4 = (-this.f1241r.e(N0)) + this.f1241r.k();
        }
        c cVar7 = this.f1240q;
        cVar7.c = i5;
        if (z3) {
            cVar7.c = i5 - k4;
        }
        cVar7.g = k4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void Y(Parcelable parcelable) {
        if (parcelable instanceof d) {
            this.f1247z = (d) parcelable;
            g0();
        }
    }

    public final void Y0(int i4, int i5) {
        this.f1240q.c = this.f1241r.g() - i5;
        c cVar = this.f1240q;
        cVar.f1258e = this.f1243u ? -1 : 1;
        cVar.f1257d = i4;
        cVar.f1259f = 1;
        cVar.f1256b = i5;
        cVar.g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final Parcelable Z() {
        d dVar = this.f1247z;
        if (dVar != null) {
            return new d(dVar);
        }
        d dVar2 = new d();
        if (v() > 0) {
            B0();
            boolean z3 = this.f1242s ^ this.f1243u;
            dVar2.f1266e = z3;
            if (z3) {
                View M0 = M0();
                dVar2.f1265d = this.f1241r.g() - this.f1241r.b(M0);
                dVar2.c = RecyclerView.l.D(M0);
            } else {
                View N0 = N0();
                dVar2.c = RecyclerView.l.D(N0);
                dVar2.f1265d = this.f1241r.e(N0) - this.f1241r.k();
            }
        } else {
            dVar2.c = -1;
        }
        return dVar2;
    }

    public final void Z0(int i4, int i5) {
        this.f1240q.c = i5 - this.f1241r.k();
        c cVar = this.f1240q;
        cVar.f1257d = i4;
        cVar.f1258e = this.f1243u ? 1 : -1;
        cVar.f1259f = -1;
        cVar.f1256b = i5;
        cVar.g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.v.b
    public final PointF a(int i4) {
        if (v() == 0) {
            return null;
        }
        int i5 = (i4 < RecyclerView.l.D(u(0))) != this.f1243u ? -1 : 1;
        return this.f1239p == 0 ? new PointF(i5, 0.0f) : new PointF(0.0f, i5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void c(String str) {
        if (this.f1247z == null) {
            super.c(str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final boolean d() {
        return this.f1239p == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final boolean e() {
        return this.f1239p == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void h(int i4, int i5, RecyclerView.w wVar, RecyclerView.l.c cVar) {
        if (this.f1239p != 0) {
            i4 = i5;
        }
        if (v() == 0 || i4 == 0) {
            return;
        }
        B0();
        X0(i4 > 0 ? 1 : -1, Math.abs(i4), true, wVar);
        w0(wVar, this.f1240q, cVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int h0(int i4, RecyclerView.r rVar, RecyclerView.w wVar) {
        if (this.f1239p == 1) {
            return 0;
        }
        return U0(i4, rVar, wVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // androidx.recyclerview.widget.RecyclerView.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i(int r7, androidx.recyclerview.widget.RecyclerView.l.c r8) {
        /*
            r6 = this;
            androidx.recyclerview.widget.LinearLayoutManager$d r0 = r6.f1247z
            r1 = 1
            r2 = -1
            r3 = 0
            if (r0 == 0) goto L13
            int r4 = r0.c
            if (r4 < 0) goto Ld
            r5 = 1
            goto Le
        Ld:
            r5 = 0
        Le:
            if (r5 == 0) goto L13
            boolean r0 = r0.f1266e
            goto L22
        L13:
            r6.T0()
            boolean r0 = r6.f1243u
            int r4 = r6.f1245x
            if (r4 != r2) goto L22
            if (r0 == 0) goto L21
            int r4 = r7 + (-1)
            goto L22
        L21:
            r4 = 0
        L22:
            if (r0 == 0) goto L25
            r1 = -1
        L25:
            r0 = 0
        L26:
            int r2 = r6.C
            if (r0 >= r2) goto L38
            if (r4 < 0) goto L38
            if (r4 >= r7) goto L38
            r2 = r8
            androidx.recyclerview.widget.m$b r2 = (androidx.recyclerview.widget.m.b) r2
            r2.a(r4, r3)
            int r4 = r4 + r1
            int r0 = r0 + 1
            goto L26
        L38:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.LinearLayoutManager.i(int, androidx.recyclerview.widget.RecyclerView$l$c):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void i0(int i4) {
        this.f1245x = i4;
        this.f1246y = Integer.MIN_VALUE;
        d dVar = this.f1247z;
        if (dVar != null) {
            dVar.c = -1;
        }
        g0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final int j(RecyclerView.w wVar) {
        return x0(wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int j0(int i4, RecyclerView.r rVar, RecyclerView.w wVar) {
        if (this.f1239p == 0) {
            return 0;
        }
        return U0(i4, rVar, wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int k(RecyclerView.w wVar) {
        return y0(wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int l(RecyclerView.w wVar) {
        return z0(wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final int m(RecyclerView.w wVar) {
        return x0(wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int n(RecyclerView.w wVar) {
        return y0(wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int o(RecyclerView.w wVar) {
        return z0(wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final View q(int i4) {
        int v = v();
        if (v == 0) {
            return null;
        }
        int D = i4 - RecyclerView.l.D(u(0));
        if (D >= 0 && D < v) {
            View u3 = u(D);
            if (RecyclerView.l.D(u3) == i4) {
                return u3;
            }
        }
        return super.q(i4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final boolean q0() {
        boolean z3;
        if (this.f1329m == 1073741824 || this.f1328l == 1073741824) {
            return false;
        }
        int v = v();
        int i4 = 0;
        while (true) {
            if (i4 >= v) {
                z3 = false;
                break;
            }
            ViewGroup.LayoutParams layoutParams = u(i4).getLayoutParams();
            if (layoutParams.width < 0 && layoutParams.height < 0) {
                z3 = true;
                break;
            }
            i4++;
        }
        return z3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public RecyclerView.m r() {
        return new RecyclerView.m(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void s0(RecyclerView recyclerView, int i4) {
        o oVar = new o(recyclerView.getContext());
        oVar.f1352a = i4;
        t0(oVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean u0() {
        return this.f1247z == null && this.f1242s == this.v;
    }

    public void v0(RecyclerView.w wVar, int[] iArr) {
        int i4;
        int l4 = wVar.f1363a != -1 ? this.f1241r.l() : 0;
        if (this.f1240q.f1259f == -1) {
            i4 = 0;
        } else {
            i4 = l4;
            l4 = 0;
        }
        iArr[0] = l4;
        iArr[1] = i4;
    }

    public void w0(RecyclerView.w wVar, c cVar, RecyclerView.l.c cVar2) {
        int i4 = cVar.f1257d;
        if (i4 < 0 || i4 >= wVar.b()) {
            return;
        }
        ((m.b) cVar2).a(i4, Math.max(0, cVar.g));
    }

    public final int x0(RecyclerView.w wVar) {
        if (v() == 0) {
            return 0;
        }
        B0();
        s sVar = this.f1241r;
        boolean z3 = !this.f1244w;
        return y.a(wVar, sVar, E0(z3), D0(z3), this, this.f1244w);
    }

    public final int y0(RecyclerView.w wVar) {
        if (v() == 0) {
            return 0;
        }
        B0();
        s sVar = this.f1241r;
        boolean z3 = !this.f1244w;
        return y.b(wVar, sVar, E0(z3), D0(z3), this, this.f1244w, this.f1243u);
    }

    public final int z0(RecyclerView.w wVar) {
        if (v() == 0) {
            return 0;
        }
        B0();
        s sVar = this.f1241r;
        boolean z3 = !this.f1244w;
        return y.c(wVar, sVar, E0(z3), D0(z3), this, this.f1244w);
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i4, int i5) {
        this.f1239p = 1;
        this.t = false;
        this.f1243u = false;
        this.v = false;
        this.f1244w = true;
        this.f1245x = -1;
        this.f1246y = Integer.MIN_VALUE;
        this.f1247z = null;
        this.A = new a();
        this.B = new b();
        this.C = 2;
        this.D = new int[2];
        RecyclerView.l.d E = RecyclerView.l.E(context, attributeSet, i4, i5);
        V0(E.f1333a);
        boolean z3 = E.c;
        c(null);
        if (z3 != this.t) {
            this.t = z3;
            g0();
        }
        W0(E.f1335d);
    }
}
