package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.m;
import h0.d;
import java.util.Arrays;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class GridLayoutManager extends LinearLayoutManager {
    public boolean E;
    public int F;
    public int[] G;
    public View[] H;
    public final SparseIntArray I;
    public final SparseIntArray J;
    public final a K;
    public final Rect L;

    public static final class a extends c {
    }

    public static class b extends RecyclerView.m {

        /* renamed from: e, reason: collision with root package name */
        public int f1235e;

        /* renamed from: f, reason: collision with root package name */
        public int f1236f;

        public b(int i4, int i5) {
            super(i4, i5);
            this.f1235e = -1;
            this.f1236f = 0;
        }

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1235e = -1;
            this.f1236f = 0;
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1235e = -1;
            this.f1236f = 0;
        }

        public b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f1235e = -1;
            this.f1236f = 0;
        }
    }

    public static abstract class c {

        /* renamed from: a, reason: collision with root package name */
        public final SparseIntArray f1237a = new SparseIntArray();

        /* renamed from: b, reason: collision with root package name */
        public final SparseIntArray f1238b = new SparseIntArray();

        public static int a(int i4, int i5) {
            int i6 = 0;
            int i7 = 0;
            for (int i8 = 0; i8 < i4; i8++) {
                i6++;
                if (i6 == i5) {
                    i7++;
                    i6 = 0;
                } else if (i6 > i5) {
                    i7++;
                    i6 = 1;
                }
            }
            return i6 + 1 > i5 ? i7 + 1 : i7;
        }

        public final void b() {
            this.f1237a.clear();
        }
    }

    public GridLayoutManager(int i4) {
        super(1);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new a();
        this.L = new Rect();
        g1(i4);
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i4, int i5) {
        super(context, attributeSet, i4, i5);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new a();
        this.L = new Rect();
        g1(RecyclerView.l.E(context, attributeSet, i4, i5).f1334b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final int F(RecyclerView.r rVar, RecyclerView.w wVar) {
        if (this.f1239p == 0) {
            return this.F;
        }
        if (wVar.b() < 1) {
            return 0;
        }
        return c1(wVar.b() - 1, rVar, wVar) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final View J0(RecyclerView.r rVar, RecyclerView.w wVar, int i4, int i5, int i6) {
        B0();
        int k4 = this.f1241r.k();
        int g = this.f1241r.g();
        int i7 = i5 > i4 ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i4 != i5) {
            View u3 = u(i4);
            int D = RecyclerView.l.D(u3);
            if (D >= 0 && D < i6 && d1(D, rVar, wVar) == 0) {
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

    /* JADX WARN: Code restructure failed: missing block: B:69:0x00df, code lost:
    
        if (r13 == (r2 > r15)) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x010e, code lost:
    
        if (r13 == (r2 > r8)) goto L83;
     */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0119  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View N(android.view.View r23, int r24, androidx.recyclerview.widget.RecyclerView.r r25, androidx.recyclerview.widget.RecyclerView.w r26) {
        /*
            Method dump skipped, instructions count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.N(android.view.View, int, androidx.recyclerview.widget.RecyclerView$r, androidx.recyclerview.widget.RecyclerView$w):android.view.View");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v26, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v42 */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void P0(RecyclerView.r rVar, RecyclerView.w wVar, LinearLayoutManager.c cVar, LinearLayoutManager.b bVar) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int w3;
        int i15;
        ?? r12;
        View b4;
        int j4 = this.f1241r.j();
        boolean z3 = j4 != 1073741824;
        int i16 = v() > 0 ? this.G[this.F] : 0;
        if (z3) {
            h1();
        }
        boolean z4 = cVar.f1258e == 1;
        int i17 = this.F;
        if (!z4) {
            i17 = d1(cVar.f1257d, rVar, wVar) + e1(cVar.f1257d, rVar, wVar);
        }
        int i18 = 0;
        while (i18 < this.F) {
            int i19 = cVar.f1257d;
            if (!(i19 >= 0 && i19 < wVar.b()) || i17 <= 0) {
                break;
            }
            int i20 = cVar.f1257d;
            int e12 = e1(i20, rVar, wVar);
            if (e12 > this.F) {
                throw new IllegalArgumentException("Item at position " + i20 + " requires " + e12 + " spans but GridLayoutManager has only " + this.F + " spans.");
            }
            i17 -= e12;
            if (i17 < 0 || (b4 = cVar.b(rVar)) == null) {
                break;
            }
            this.H[i18] = b4;
            i18++;
        }
        if (i18 == 0) {
            bVar.f1253b = true;
            return;
        }
        if (z4) {
            i5 = i18;
            i4 = 0;
            i6 = 0;
            i7 = 1;
        } else {
            i4 = i18 - 1;
            i5 = -1;
            i6 = 0;
            i7 = -1;
        }
        while (i4 != i5) {
            View view = this.H[i4];
            b bVar2 = (b) view.getLayoutParams();
            int e13 = e1(RecyclerView.l.D(view), rVar, wVar);
            bVar2.f1236f = e13;
            bVar2.f1235e = i6;
            i6 += e13;
            i4 += i7;
        }
        float f4 = 0.0f;
        int i21 = 0;
        for (int i22 = 0; i22 < i18; i22++) {
            View view2 = this.H[i22];
            if (cVar.f1263k != null) {
                r12 = 0;
                r12 = 0;
                if (z4) {
                    b(view2, -1, true);
                } else {
                    b(view2, 0, true);
                }
            } else if (z4) {
                r12 = 0;
                b(view2, -1, false);
            } else {
                r12 = 0;
                b(view2, 0, false);
            }
            RecyclerView recyclerView = this.f1320b;
            Rect rect = this.L;
            if (recyclerView == null) {
                rect.set(r12, r12, r12, r12);
            } else {
                rect.set(recyclerView.J(view2));
            }
            f1(view2, j4, r12);
            int c4 = this.f1241r.c(view2);
            if (c4 > i21) {
                i21 = c4;
            }
            float d4 = (this.f1241r.d(view2) * 1.0f) / ((b) view2.getLayoutParams()).f1236f;
            if (d4 > f4) {
                f4 = d4;
            }
        }
        if (z3) {
            a1(Math.max(Math.round(f4 * this.F), i16));
            i21 = 0;
            for (int i23 = 0; i23 < i18; i23++) {
                View view3 = this.H[i23];
                f1(view3, 1073741824, true);
                int c5 = this.f1241r.c(view3);
                if (c5 > i21) {
                    i21 = c5;
                }
            }
        }
        for (int i24 = 0; i24 < i18; i24++) {
            View view4 = this.H[i24];
            if (this.f1241r.c(view4) != i21) {
                b bVar3 = (b) view4.getLayoutParams();
                Rect rect2 = bVar3.f1337b;
                int i25 = rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) bVar3).topMargin + ((ViewGroup.MarginLayoutParams) bVar3).bottomMargin;
                int i26 = rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) bVar3).leftMargin + ((ViewGroup.MarginLayoutParams) bVar3).rightMargin;
                int b12 = b1(bVar3.f1235e, bVar3.f1236f);
                if (this.f1239p == 1) {
                    i15 = RecyclerView.l.w(false, b12, 1073741824, i26, ((ViewGroup.MarginLayoutParams) bVar3).width);
                    w3 = View.MeasureSpec.makeMeasureSpec(i21 - i25, 1073741824);
                } else {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i21 - i26, 1073741824);
                    w3 = RecyclerView.l.w(false, b12, 1073741824, i25, ((ViewGroup.MarginLayoutParams) bVar3).height);
                    i15 = makeMeasureSpec;
                }
                if (r0(view4, i15, w3, (RecyclerView.m) view4.getLayoutParams())) {
                    view4.measure(i15, w3);
                }
            }
        }
        bVar.f1252a = i21;
        if (this.f1239p == 1) {
            if (cVar.f1259f == -1) {
                i14 = cVar.f1256b;
                i13 = i14 - i21;
            } else {
                int i27 = cVar.f1256b;
                i13 = i27;
                i14 = i21 + i27;
            }
            i11 = i13;
            i10 = 0;
            i12 = i14;
            i9 = 0;
        } else {
            if (cVar.f1259f == -1) {
                i9 = cVar.f1256b;
                i8 = i9 - i21;
            } else {
                int i28 = cVar.f1256b;
                i8 = i28;
                i9 = i21 + i28;
            }
            i10 = i8;
            i11 = 0;
            i12 = 0;
        }
        for (int i29 = 0; i29 < i18; i29++) {
            View view5 = this.H[i29];
            b bVar4 = (b) view5.getLayoutParams();
            if (this.f1239p != 1) {
                i11 = C() + this.G[bVar4.f1235e];
                i12 = this.f1241r.d(view5) + i11;
            } else if (O0()) {
                i9 = A() + this.G[this.F - bVar4.f1235e];
                i10 = i9 - this.f1241r.d(view5);
            } else {
                int A = A() + this.G[bVar4.f1235e];
                i10 = A;
                i9 = this.f1241r.d(view5) + A;
            }
            RecyclerView.l.J(view5, i10, i11, i9, i12);
            if (bVar4.c() || bVar4.b()) {
                bVar.c = true;
            }
            bVar.f1254d = view5.hasFocusable() | bVar.f1254d;
        }
        Arrays.fill(this.H, (Object) null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void Q(RecyclerView.r rVar, RecyclerView.w wVar, View view, h0.d dVar) {
        int i4;
        int i5;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof b)) {
            P(view, dVar);
            return;
        }
        b bVar = (b) layoutParams;
        int c12 = c1(bVar.a(), rVar, wVar);
        int i6 = 1;
        if (this.f1239p == 0) {
            int i7 = bVar.f1235e;
            i6 = bVar.f1236f;
            i5 = 1;
            i4 = c12;
            c12 = i7;
        } else {
            i4 = bVar.f1235e;
            i5 = bVar.f1236f;
        }
        dVar.i(d.c.a(c12, i6, i4, i5, false));
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void Q0(RecyclerView.r rVar, RecyclerView.w wVar, LinearLayoutManager.a aVar, int i4) {
        h1();
        if (wVar.b() > 0 && !wVar.g) {
            boolean z3 = i4 == 1;
            int d12 = d1(aVar.f1249b, rVar, wVar);
            if (z3) {
                while (d12 > 0) {
                    int i5 = aVar.f1249b;
                    if (i5 <= 0) {
                        break;
                    }
                    int i6 = i5 - 1;
                    aVar.f1249b = i6;
                    d12 = d1(i6, rVar, wVar);
                }
            } else {
                int b4 = wVar.b() - 1;
                int i7 = aVar.f1249b;
                while (i7 < b4) {
                    int i8 = i7 + 1;
                    int d13 = d1(i8, rVar, wVar);
                    if (d13 <= d12) {
                        break;
                    }
                    i7 = i8;
                    d12 = d13;
                }
                aVar.f1249b = i7;
            }
        }
        View[] viewArr = this.H;
        if (viewArr == null || viewArr.length != this.F) {
            this.H = new View[this.F];
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void R(int i4, int i5) {
        a aVar = this.K;
        aVar.b();
        aVar.f1238b.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void S() {
        a aVar = this.K;
        aVar.b();
        aVar.f1238b.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void T(int i4, int i5) {
        a aVar = this.K;
        aVar.b();
        aVar.f1238b.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void U(int i4, int i5) {
        a aVar = this.K;
        aVar.b();
        aVar.f1238b.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void V(int i4, int i5) {
        a aVar = this.K;
        aVar.b();
        aVar.f1238b.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.l
    public final void W(RecyclerView.r rVar, RecyclerView.w wVar) {
        boolean z3 = wVar.g;
        SparseIntArray sparseIntArray = this.J;
        SparseIntArray sparseIntArray2 = this.I;
        if (z3) {
            int v = v();
            for (int i4 = 0; i4 < v; i4++) {
                b bVar = (b) u(i4).getLayoutParams();
                int a4 = bVar.a();
                sparseIntArray2.put(a4, bVar.f1236f);
                sparseIntArray.put(a4, bVar.f1235e);
            }
        }
        super.W(rVar, wVar);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void W0(boolean z3) {
        if (z3) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.W0(false);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.l
    public final void X(RecyclerView.w wVar) {
        super.X(wVar);
        this.E = false;
    }

    public final void a1(int i4) {
        int i5;
        int[] iArr = this.G;
        int i6 = this.F;
        if (iArr == null || iArr.length != i6 + 1 || iArr[iArr.length - 1] != i4) {
            iArr = new int[i6 + 1];
        }
        int i7 = 0;
        iArr[0] = 0;
        int i8 = i4 / i6;
        int i9 = i4 % i6;
        int i10 = 0;
        for (int i11 = 1; i11 <= i6; i11++) {
            i7 += i9;
            if (i7 <= 0 || i6 - i7 >= i9) {
                i5 = i8;
            } else {
                i5 = i8 + 1;
                i7 -= i6;
            }
            i10 += i5;
            iArr[i11] = i10;
        }
        this.G = iArr;
    }

    public final int b1(int i4, int i5) {
        if (this.f1239p != 1 || !O0()) {
            int[] iArr = this.G;
            return iArr[i5 + i4] - iArr[i4];
        }
        int[] iArr2 = this.G;
        int i6 = this.F;
        return iArr2[i6 - i4] - iArr2[(i6 - i4) - i5];
    }

    public final int c1(int i4, RecyclerView.r rVar, RecyclerView.w wVar) {
        boolean z3 = wVar.g;
        a aVar = this.K;
        if (!z3) {
            int i5 = this.F;
            aVar.getClass();
            return c.a(i4, i5);
        }
        int b4 = rVar.b(i4);
        if (b4 != -1) {
            int i6 = this.F;
            aVar.getClass();
            return c.a(b4, i6);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i4);
        return 0;
    }

    public final int d1(int i4, RecyclerView.r rVar, RecyclerView.w wVar) {
        boolean z3 = wVar.g;
        a aVar = this.K;
        if (!z3) {
            int i5 = this.F;
            aVar.getClass();
            return i4 % i5;
        }
        int i6 = this.J.get(i4, -1);
        if (i6 != -1) {
            return i6;
        }
        int b4 = rVar.b(i4);
        if (b4 != -1) {
            int i7 = this.F;
            aVar.getClass();
            return b4 % i7;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i4);
        return 0;
    }

    public final int e1(int i4, RecyclerView.r rVar, RecyclerView.w wVar) {
        boolean z3 = wVar.g;
        a aVar = this.K;
        if (!z3) {
            aVar.getClass();
            return 1;
        }
        int i5 = this.I.get(i4, -1);
        if (i5 != -1) {
            return i5;
        }
        if (rVar.b(i4) != -1) {
            aVar.getClass();
            return 1;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i4);
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final boolean f(RecyclerView.m mVar) {
        return mVar instanceof b;
    }

    public final void f1(View view, int i4, boolean z3) {
        int i5;
        int i6;
        b bVar = (b) view.getLayoutParams();
        Rect rect = bVar.f1337b;
        int i7 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) bVar).topMargin + ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
        int i8 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) bVar).leftMargin + ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
        int b12 = b1(bVar.f1235e, bVar.f1236f);
        if (this.f1239p == 1) {
            i6 = RecyclerView.l.w(false, b12, i4, i8, ((ViewGroup.MarginLayoutParams) bVar).width);
            i5 = RecyclerView.l.w(true, this.f1241r.l(), this.f1329m, i7, ((ViewGroup.MarginLayoutParams) bVar).height);
        } else {
            int w3 = RecyclerView.l.w(false, b12, i4, i7, ((ViewGroup.MarginLayoutParams) bVar).height);
            int w4 = RecyclerView.l.w(true, this.f1241r.l(), this.f1328l, i8, ((ViewGroup.MarginLayoutParams) bVar).width);
            i5 = w3;
            i6 = w4;
        }
        RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
        if (z3 ? r0(view, i6, i5, mVar) : p0(view, i6, i5, mVar)) {
            view.measure(i6, i5);
        }
    }

    public final void g1(int i4) {
        if (i4 == this.F) {
            return;
        }
        this.E = true;
        if (i4 < 1) {
            throw new IllegalArgumentException("Span count should be at least 1. Provided " + i4);
        }
        this.F = i4;
        this.K.b();
        g0();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.l
    public final int h0(int i4, RecyclerView.r rVar, RecyclerView.w wVar) {
        h1();
        View[] viewArr = this.H;
        if (viewArr == null || viewArr.length != this.F) {
            this.H = new View[this.F];
        }
        return super.h0(i4, rVar, wVar);
    }

    public final void h1() {
        int z3;
        int C;
        if (this.f1239p == 1) {
            z3 = this.f1330n - B();
            C = A();
        } else {
            z3 = this.o - z();
            C = C();
        }
        a1(z3 - C);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.l
    public final int j0(int i4, RecyclerView.r rVar, RecyclerView.w wVar) {
        h1();
        View[] viewArr = this.H;
        if (viewArr == null || viewArr.length != this.F) {
            this.H = new View[this.F];
        }
        return super.j0(i4, rVar, wVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.l
    public final int k(RecyclerView.w wVar) {
        return y0(wVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.l
    public final int l(RecyclerView.w wVar) {
        return z0(wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void m0(Rect rect, int i4, int i5) {
        int g;
        int g4;
        if (this.G == null) {
            super.m0(rect, i4, i5);
        }
        int B = B() + A();
        int z3 = z() + C();
        if (this.f1239p == 1) {
            int height = rect.height() + z3;
            RecyclerView recyclerView = this.f1320b;
            WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
            g4 = RecyclerView.l.g(i5, height, recyclerView.getMinimumHeight());
            int[] iArr = this.G;
            g = RecyclerView.l.g(i4, iArr[iArr.length - 1] + B, this.f1320b.getMinimumWidth());
        } else {
            int width = rect.width() + B;
            RecyclerView recyclerView2 = this.f1320b;
            WeakHashMap<View, String> weakHashMap2 = g0.s.f2530a;
            g = RecyclerView.l.g(i4, width, recyclerView2.getMinimumWidth());
            int[] iArr2 = this.G;
            g4 = RecyclerView.l.g(i5, iArr2[iArr2.length - 1] + z3, this.f1320b.getMinimumHeight());
        }
        this.f1320b.setMeasuredDimension(g, g4);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.l
    public final int n(RecyclerView.w wVar) {
        return y0(wVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.l
    public final int o(RecyclerView.w wVar) {
        return z0(wVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.l
    public final RecyclerView.m r() {
        return this.f1239p == 0 ? new b(-2, -1) : new b(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final RecyclerView.m s(Context context, AttributeSet attributeSet) {
        return new b(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final RecyclerView.m t(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new b((ViewGroup.MarginLayoutParams) layoutParams) : new b(layoutParams);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.l
    public final boolean u0() {
        return this.f1247z == null && !this.E;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void w0(RecyclerView.w wVar, LinearLayoutManager.c cVar, RecyclerView.l.c cVar2) {
        int i4 = this.F;
        for (int i5 = 0; i5 < this.F; i5++) {
            int i6 = cVar.f1257d;
            if (!(i6 >= 0 && i6 < wVar.b()) || i4 <= 0) {
                return;
            }
            ((m.b) cVar2).a(cVar.f1257d, Math.max(0, cVar.g));
            this.K.getClass();
            i4--;
            cVar.f1257d += cVar.f1258e;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final int x(RecyclerView.r rVar, RecyclerView.w wVar) {
        if (this.f1239p == 1) {
            return this.F;
        }
        if (wVar.b() < 1) {
            return 0;
        }
        return c1(wVar.b() - 1, rVar, wVar) + 1;
    }
}
