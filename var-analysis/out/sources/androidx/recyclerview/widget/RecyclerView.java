package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.recyclerview.widget.a;
import androidx.recyclerview.widget.b;
import androidx.recyclerview.widget.b0;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.k;
import androidx.recyclerview.widget.m;
import androidx.recyclerview.widget.x;
import h0.d;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class RecyclerView extends ViewGroup implements g0.g {

    /* renamed from: u0, reason: collision with root package name */
    public static final int[] f1267u0 = {R.attr.nestedScrollingEnabled};

    /* renamed from: v0, reason: collision with root package name */
    public static final boolean f1268v0;

    /* renamed from: w0, reason: collision with root package name */
    public static final boolean f1269w0;

    /* renamed from: x0, reason: collision with root package name */
    public static final boolean f1270x0;

    /* renamed from: y0, reason: collision with root package name */
    public static final Class<?>[] f1271y0;
    public static final b z0;
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public h E;
    public EdgeEffect F;
    public EdgeEffect G;
    public EdgeEffect H;
    public EdgeEffect I;
    public i J;
    public int K;
    public int L;
    public VelocityTracker M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public n S;
    public final int T;
    public final int U;
    public final float V;
    public final float W;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f1272a0;

    /* renamed from: b0, reason: collision with root package name */
    public final y f1273b0;
    public final t c;

    /* renamed from: c0, reason: collision with root package name */
    public androidx.recyclerview.widget.m f1274c0;

    /* renamed from: d, reason: collision with root package name */
    public final r f1275d;

    /* renamed from: d0, reason: collision with root package name */
    public final m.b f1276d0;

    /* renamed from: e, reason: collision with root package name */
    public u f1277e;

    /* renamed from: e0, reason: collision with root package name */
    public final w f1278e0;

    /* renamed from: f, reason: collision with root package name */
    public androidx.recyclerview.widget.a f1279f;

    /* renamed from: f0, reason: collision with root package name */
    public p f1280f0;
    public androidx.recyclerview.widget.b g;

    /* renamed from: g0, reason: collision with root package name */
    public ArrayList f1281g0;

    /* renamed from: h, reason: collision with root package name */
    public final c0 f1282h;

    /* renamed from: h0, reason: collision with root package name */
    public boolean f1283h0;

    /* renamed from: i, reason: collision with root package name */
    public boolean f1284i;

    /* renamed from: i0, reason: collision with root package name */
    public boolean f1285i0;

    /* renamed from: j, reason: collision with root package name */
    public final Rect f1286j;

    /* renamed from: j0, reason: collision with root package name */
    public final j f1287j0;

    /* renamed from: k, reason: collision with root package name */
    public final Rect f1288k;

    /* renamed from: k0, reason: collision with root package name */
    public boolean f1289k0;

    /* renamed from: l, reason: collision with root package name */
    public final RectF f1290l;

    /* renamed from: l0, reason: collision with root package name */
    public androidx.recyclerview.widget.x f1291l0;

    /* renamed from: m, reason: collision with root package name */
    public d f1292m;

    /* renamed from: m0, reason: collision with root package name */
    public final int[] f1293m0;

    /* renamed from: n, reason: collision with root package name */
    public l f1294n;
    public g0.h n0;
    public final ArrayList<k> o;

    /* renamed from: o0, reason: collision with root package name */
    public final int[] f1295o0;

    /* renamed from: p, reason: collision with root package name */
    public final ArrayList<o> f1296p;

    /* renamed from: p0, reason: collision with root package name */
    public final int[] f1297p0;

    /* renamed from: q, reason: collision with root package name */
    public o f1298q;
    public final int[] q0;

    /* renamed from: r, reason: collision with root package name */
    public boolean f1299r;

    /* renamed from: r0, reason: collision with root package name */
    public final ArrayList f1300r0;

    /* renamed from: s, reason: collision with root package name */
    public boolean f1301s;
    public final a s0;
    public boolean t;

    /* renamed from: t0, reason: collision with root package name */
    public final c f1302t0;

    /* renamed from: u, reason: collision with root package name */
    public int f1303u;
    public boolean v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f1304w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f1305x;

    /* renamed from: y, reason: collision with root package name */
    public int f1306y;

    /* renamed from: z, reason: collision with root package name */
    public final AccessibilityManager f1307z;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            long j4;
            RecyclerView recyclerView = RecyclerView.this;
            i iVar = recyclerView.J;
            if (iVar != null) {
                androidx.recyclerview.widget.k kVar = (androidx.recyclerview.widget.k) iVar;
                ArrayList<z> arrayList = kVar.f1476h;
                boolean z3 = !arrayList.isEmpty();
                ArrayList<k.b> arrayList2 = kVar.f1478j;
                boolean z4 = !arrayList2.isEmpty();
                ArrayList<k.a> arrayList3 = kVar.f1479k;
                boolean z5 = !arrayList3.isEmpty();
                ArrayList<z> arrayList4 = kVar.f1477i;
                boolean z6 = !arrayList4.isEmpty();
                if (z3 || z4 || z6 || z5) {
                    Iterator<z> it = arrayList.iterator();
                    while (true) {
                        boolean hasNext = it.hasNext();
                        j4 = kVar.f1313d;
                        if (!hasNext) {
                            break;
                        }
                        z next = it.next();
                        View view = next.f1381a;
                        ViewPropertyAnimator animate = view.animate();
                        kVar.f1484q.add(next);
                        animate.setDuration(j4).alpha(0.0f).setListener(new androidx.recyclerview.widget.f(view, animate, kVar, next)).start();
                        it = it;
                    }
                    arrayList.clear();
                    if (z4) {
                        ArrayList<k.b> arrayList5 = new ArrayList<>();
                        arrayList5.addAll(arrayList2);
                        kVar.f1481m.add(arrayList5);
                        arrayList2.clear();
                        androidx.recyclerview.widget.c cVar = new androidx.recyclerview.widget.c(kVar, arrayList5);
                        if (z3) {
                            View view2 = arrayList5.get(0).f1491a.f1381a;
                            WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
                            view2.postOnAnimationDelayed(cVar, j4);
                        } else {
                            cVar.run();
                        }
                    }
                    if (z5) {
                        ArrayList<k.a> arrayList6 = new ArrayList<>();
                        arrayList6.addAll(arrayList3);
                        kVar.f1482n.add(arrayList6);
                        arrayList3.clear();
                        androidx.recyclerview.widget.d dVar = new androidx.recyclerview.widget.d(kVar, arrayList6);
                        if (z3) {
                            View view3 = arrayList6.get(0).f1486a.f1381a;
                            WeakHashMap<View, String> weakHashMap2 = g0.s.f2530a;
                            view3.postOnAnimationDelayed(dVar, j4);
                        } else {
                            dVar.run();
                        }
                    }
                    if (z6) {
                        ArrayList<z> arrayList7 = new ArrayList<>();
                        arrayList7.addAll(arrayList4);
                        kVar.f1480l.add(arrayList7);
                        arrayList4.clear();
                        androidx.recyclerview.widget.e eVar = new androidx.recyclerview.widget.e(kVar, arrayList7);
                        if (z3 || z4 || z5) {
                            if (!z3) {
                                j4 = 0;
                            }
                            long max = Math.max(z4 ? kVar.f1314e : 0L, z5 ? kVar.f1315f : 0L) + j4;
                            View view4 = arrayList7.get(0).f1381a;
                            WeakHashMap<View, String> weakHashMap3 = g0.s.f2530a;
                            view4.postOnAnimationDelayed(eVar, max);
                        } else {
                            eVar.run();
                        }
                    }
                }
            }
            recyclerView.f1289k0 = false;
        }
    }

    public static class b implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f4) {
            float f5 = f4 - 1.0f;
            return (f5 * f5 * f5 * f5 * f5) + 1.0f;
        }
    }

    public class c {
        public c() {
        }
    }

    public static abstract class d<VH extends z> {

        /* renamed from: a, reason: collision with root package name */
        public final e f1309a = new e();

        /* renamed from: b, reason: collision with root package name */
        public boolean f1310b = false;

        public abstract int a();

        public long b(int i4) {
            return -1L;
        }

        public abstract void c(VH vh, int i4);

        public abstract z d(RecyclerView recyclerView);
    }

    public static class e extends Observable<f> {
        public final boolean a() {
            return !((Observable) this).mObservers.isEmpty();
        }

        public final void b() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((f) ((Observable) this).mObservers.get(size)).a();
            }
        }
    }

    public static abstract class f {
        public void a() {
        }
    }

    public interface g {
    }

    public static class h {
    }

    public static abstract class i {

        /* renamed from: a, reason: collision with root package name */
        public b f1311a = null;

        /* renamed from: b, reason: collision with root package name */
        public final ArrayList<a> f1312b = new ArrayList<>();
        public final long c = 120;

        /* renamed from: d, reason: collision with root package name */
        public final long f1313d = 120;

        /* renamed from: e, reason: collision with root package name */
        public final long f1314e = 250;

        /* renamed from: f, reason: collision with root package name */
        public final long f1315f = 250;

        public interface a {
            void a();
        }

        public interface b {
        }

        public static class c {

            /* renamed from: a, reason: collision with root package name */
            public int f1316a;

            /* renamed from: b, reason: collision with root package name */
            public int f1317b;

            public final void a(z zVar) {
                View view = zVar.f1381a;
                this.f1316a = view.getLeft();
                this.f1317b = view.getTop();
                view.getRight();
                view.getBottom();
            }
        }

        public static void b(z zVar) {
            RecyclerView recyclerView;
            int i4 = zVar.f1388j & 14;
            if (zVar.g() || (i4 & 4) != 0 || (recyclerView = zVar.f1395r) == null) {
                return;
            }
            recyclerView.F(zVar);
        }

        public abstract boolean a(z zVar, z zVar2, c cVar, c cVar2);

        public final void c(z zVar) {
            b bVar = this.f1311a;
            if (bVar != null) {
                j jVar = (j) bVar;
                boolean z3 = true;
                zVar.n(true);
                if (zVar.f1386h != null && zVar.f1387i == null) {
                    zVar.f1386h = null;
                }
                zVar.f1387i = null;
                if ((zVar.f1388j & 16) != 0) {
                    return;
                }
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.b0();
                androidx.recyclerview.widget.b bVar2 = recyclerView.g;
                androidx.recyclerview.widget.v vVar = (androidx.recyclerview.widget.v) bVar2.f1440a;
                RecyclerView recyclerView2 = vVar.f1550a;
                View view = zVar.f1381a;
                int indexOfChild = recyclerView2.indexOfChild(view);
                if (indexOfChild == -1) {
                    bVar2.k(view);
                } else {
                    b.a aVar = bVar2.f1441b;
                    if (aVar.d(indexOfChild)) {
                        aVar.f(indexOfChild);
                        bVar2.k(view);
                        vVar.b(indexOfChild);
                    } else {
                        z3 = false;
                    }
                }
                if (z3) {
                    z I = RecyclerView.I(view);
                    r rVar = recyclerView.f1275d;
                    rVar.k(I);
                    rVar.h(I);
                }
                recyclerView.c0(!z3);
                if (z3 || !zVar.k()) {
                    return;
                }
                recyclerView.removeDetachedView(view, false);
            }
        }

        public abstract void d(z zVar);

        public abstract void e();

        public abstract boolean f();
    }

    public class j implements i.b {
        public j() {
        }
    }

    public static abstract class k {
        public void d(RecyclerView recyclerView) {
        }

        public void e(Canvas canvas) {
        }
    }

    public static abstract class l {

        /* renamed from: a, reason: collision with root package name */
        public androidx.recyclerview.widget.b f1319a;

        /* renamed from: b, reason: collision with root package name */
        public RecyclerView f1320b;
        public final b0 c;

        /* renamed from: d, reason: collision with root package name */
        public final b0 f1321d;

        /* renamed from: e, reason: collision with root package name */
        public v f1322e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f1323f;
        public boolean g;

        /* renamed from: h, reason: collision with root package name */
        public final boolean f1324h;

        /* renamed from: i, reason: collision with root package name */
        public final boolean f1325i;

        /* renamed from: j, reason: collision with root package name */
        public int f1326j;

        /* renamed from: k, reason: collision with root package name */
        public boolean f1327k;

        /* renamed from: l, reason: collision with root package name */
        public int f1328l;

        /* renamed from: m, reason: collision with root package name */
        public int f1329m;

        /* renamed from: n, reason: collision with root package name */
        public int f1330n;
        public int o;

        public class a implements b0.b {
            public a() {
            }

            @Override // androidx.recyclerview.widget.b0.b
            public final View a(int i4) {
                return l.this.u(i4);
            }

            @Override // androidx.recyclerview.widget.b0.b
            public final int b() {
                l lVar = l.this;
                return lVar.f1330n - lVar.B();
            }

            @Override // androidx.recyclerview.widget.b0.b
            public final int c() {
                return l.this.A();
            }

            @Override // androidx.recyclerview.widget.b0.b
            public final int d(View view) {
                m mVar = (m) view.getLayoutParams();
                l.this.getClass();
                return view.getRight() + ((m) view.getLayoutParams()).f1337b.right + ((ViewGroup.MarginLayoutParams) mVar).rightMargin;
            }

            @Override // androidx.recyclerview.widget.b0.b
            public final int e(View view) {
                m mVar = (m) view.getLayoutParams();
                l.this.getClass();
                return (view.getLeft() - ((m) view.getLayoutParams()).f1337b.left) - ((ViewGroup.MarginLayoutParams) mVar).leftMargin;
            }
        }

        public class b implements b0.b {
            public b() {
            }

            @Override // androidx.recyclerview.widget.b0.b
            public final View a(int i4) {
                return l.this.u(i4);
            }

            @Override // androidx.recyclerview.widget.b0.b
            public final int b() {
                l lVar = l.this;
                return lVar.o - lVar.z();
            }

            @Override // androidx.recyclerview.widget.b0.b
            public final int c() {
                return l.this.C();
            }

            @Override // androidx.recyclerview.widget.b0.b
            public final int d(View view) {
                m mVar = (m) view.getLayoutParams();
                l.this.getClass();
                return view.getBottom() + ((m) view.getLayoutParams()).f1337b.bottom + ((ViewGroup.MarginLayoutParams) mVar).bottomMargin;
            }

            @Override // androidx.recyclerview.widget.b0.b
            public final int e(View view) {
                m mVar = (m) view.getLayoutParams();
                l.this.getClass();
                return (view.getTop() - ((m) view.getLayoutParams()).f1337b.top) - ((ViewGroup.MarginLayoutParams) mVar).topMargin;
            }
        }

        public interface c {
        }

        public static class d {

            /* renamed from: a, reason: collision with root package name */
            public int f1333a;

            /* renamed from: b, reason: collision with root package name */
            public int f1334b;
            public boolean c;

            /* renamed from: d, reason: collision with root package name */
            public boolean f1335d;
        }

        public l() {
            a aVar = new a();
            b bVar = new b();
            this.c = new b0(aVar);
            this.f1321d = new b0(bVar);
            this.f1323f = false;
            this.g = false;
            this.f1324h = true;
            this.f1325i = true;
        }

        public static int D(View view) {
            return ((m) view.getLayoutParams()).a();
        }

        public static d E(Context context, AttributeSet attributeSet, int i4, int i5) {
            d dVar = new d();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.navigation.s.Q0, i4, i5);
            dVar.f1333a = obtainStyledAttributes.getInt(0, 1);
            dVar.f1334b = obtainStyledAttributes.getInt(10, 1);
            dVar.c = obtainStyledAttributes.getBoolean(9, false);
            dVar.f1335d = obtainStyledAttributes.getBoolean(11, false);
            obtainStyledAttributes.recycle();
            return dVar;
        }

        public static boolean I(int i4, int i5, int i6) {
            int mode = View.MeasureSpec.getMode(i5);
            int size = View.MeasureSpec.getSize(i5);
            if (i6 > 0 && i4 != i6) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i4;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i4;
            }
            return true;
        }

        public static void J(View view, int i4, int i5, int i6, int i7) {
            m mVar = (m) view.getLayoutParams();
            Rect rect = mVar.f1337b;
            view.layout(i4 + rect.left + ((ViewGroup.MarginLayoutParams) mVar).leftMargin, i5 + rect.top + ((ViewGroup.MarginLayoutParams) mVar).topMargin, (i6 - rect.right) - ((ViewGroup.MarginLayoutParams) mVar).rightMargin, (i7 - rect.bottom) - ((ViewGroup.MarginLayoutParams) mVar).bottomMargin);
        }

        public static int g(int i4, int i5, int i6) {
            int mode = View.MeasureSpec.getMode(i4);
            int size = View.MeasureSpec.getSize(i4);
            return mode != Integer.MIN_VALUE ? mode != 1073741824 ? Math.max(i5, i6) : size : Math.min(size, Math.max(i5, i6));
        }

        /* JADX WARN: Code restructure failed: missing block: B:7:0x0017, code lost:
        
            if (r6 == 1073741824) goto L14;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static int w(boolean r4, int r5, int r6, int r7, int r8) {
            /*
                int r5 = r5 - r7
                r7 = 0
                int r5 = java.lang.Math.max(r7, r5)
                r0 = -2
                r1 = -1
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = 1073741824(0x40000000, float:2.0)
                if (r4 == 0) goto L1a
                if (r8 < 0) goto L11
                goto L1c
            L11:
                if (r8 != r1) goto L31
                if (r6 == r2) goto L21
                if (r6 == 0) goto L31
                if (r6 == r3) goto L21
                goto L31
            L1a:
                if (r8 < 0) goto L1f
            L1c:
                r6 = 1073741824(0x40000000, float:2.0)
                goto L33
            L1f:
                if (r8 != r1) goto L23
            L21:
                r8 = r5
                goto L33
            L23:
                if (r8 != r0) goto L31
                if (r6 == r2) goto L2d
                if (r6 != r3) goto L2a
                goto L2d
            L2a:
                r8 = r5
                r6 = 0
                goto L33
            L2d:
                r8 = r5
                r6 = -2147483648(0xffffffff80000000, float:-0.0)
                goto L33
            L31:
                r6 = 0
                r8 = 0
            L33:
                int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r8, r6)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.l.w(boolean, int, int, int, int):int");
        }

        public static void y(View view, Rect rect) {
            int[] iArr = RecyclerView.f1267u0;
            m mVar = (m) view.getLayoutParams();
            Rect rect2 = mVar.f1337b;
            rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) mVar).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) mVar).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) mVar).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) mVar).bottomMargin);
        }

        public final int A() {
            RecyclerView recyclerView = this.f1320b;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        public final int B() {
            RecyclerView recyclerView = this.f1320b;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        public final int C() {
            RecyclerView recyclerView = this.f1320b;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        public int F(r rVar, w wVar) {
            RecyclerView recyclerView = this.f1320b;
            if (recyclerView == null || recyclerView.f1292m == null || !e()) {
                return 1;
            }
            return this.f1320b.f1292m.a();
        }

        public final void G(View view, Rect rect) {
            Matrix matrix;
            Rect rect2 = ((m) view.getLayoutParams()).f1337b;
            rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            if (this.f1320b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.f1320b.f1290l;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        public boolean H() {
            return false;
        }

        public void K(int i4) {
            RecyclerView recyclerView = this.f1320b;
            if (recyclerView != null) {
                int e4 = recyclerView.g.e();
                for (int i5 = 0; i5 < e4; i5++) {
                    recyclerView.g.d(i5).offsetLeftAndRight(i4);
                }
            }
        }

        public void L(int i4) {
            RecyclerView recyclerView = this.f1320b;
            if (recyclerView != null) {
                int e4 = recyclerView.g.e();
                for (int i5 = 0; i5 < e4; i5++) {
                    recyclerView.g.d(i5).offsetTopAndBottom(i4);
                }
            }
        }

        public void M(RecyclerView recyclerView) {
        }

        public View N(View view, int i4, r rVar, w wVar) {
            return null;
        }

        public void O(AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f1320b;
            r rVar = recyclerView.f1275d;
            w wVar = recyclerView.f1278e0;
            if (recyclerView == null || accessibilityEvent == null) {
                return;
            }
            boolean z3 = true;
            if (!recyclerView.canScrollVertically(1) && !this.f1320b.canScrollVertically(-1) && !this.f1320b.canScrollHorizontally(-1) && !this.f1320b.canScrollHorizontally(1)) {
                z3 = false;
            }
            accessibilityEvent.setScrollable(z3);
            d dVar = this.f1320b.f1292m;
            if (dVar != null) {
                accessibilityEvent.setItemCount(dVar.a());
            }
        }

        public final void P(View view, h0.d dVar) {
            z I = RecyclerView.I(view);
            if (I == null || I.i() || this.f1319a.j(I.f1381a)) {
                return;
            }
            RecyclerView recyclerView = this.f1320b;
            Q(recyclerView.f1275d, recyclerView.f1278e0, view, dVar);
        }

        public void Q(r rVar, w wVar, View view, h0.d dVar) {
            dVar.i(d.c.a(e() ? D(view) : 0, 1, d() ? D(view) : 0, 1, false));
        }

        public void R(int i4, int i5) {
        }

        public void S() {
        }

        public void T(int i4, int i5) {
        }

        public void U(int i4, int i5) {
        }

        public void V(int i4, int i5) {
        }

        public void W(r rVar, w wVar) {
            Log.e("RecyclerView", "You must override onLayoutChildren(Recycler recycler, State state) ");
        }

        public void X(w wVar) {
        }

        public void Y(Parcelable parcelable) {
        }

        public Parcelable Z() {
            return null;
        }

        public void a0(int i4) {
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0070  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0078  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00e6  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void b(android.view.View r9, int r10, boolean r11) {
            /*
                Method dump skipped, instructions count: 341
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.l.b(android.view.View, int, boolean):void");
        }

        public final void b0(r rVar) {
            int v = v();
            while (true) {
                v--;
                if (v < 0) {
                    return;
                }
                if (!RecyclerView.I(u(v)).o()) {
                    View u3 = u(v);
                    e0(v);
                    rVar.g(u3);
                }
            }
        }

        public void c(String str) {
            RecyclerView recyclerView = this.f1320b;
            if (recyclerView != null) {
                recyclerView.i(str);
            }
        }

        public final void c0(r rVar) {
            ArrayList<z> arrayList;
            int size = rVar.f1344a.size();
            int i4 = size - 1;
            while (true) {
                arrayList = rVar.f1344a;
                if (i4 < 0) {
                    break;
                }
                View view = arrayList.get(i4).f1381a;
                z I = RecyclerView.I(view);
                if (!I.o()) {
                    I.n(false);
                    if (I.k()) {
                        this.f1320b.removeDetachedView(view, false);
                    }
                    i iVar = this.f1320b.J;
                    if (iVar != null) {
                        iVar.d(I);
                    }
                    I.n(true);
                    z I2 = RecyclerView.I(view);
                    I2.f1392n = null;
                    I2.o = false;
                    I2.f1388j &= -33;
                    rVar.h(I2);
                }
                i4--;
            }
            arrayList.clear();
            ArrayList<z> arrayList2 = rVar.f1345b;
            if (arrayList2 != null) {
                arrayList2.clear();
            }
            if (size > 0) {
                this.f1320b.invalidate();
            }
        }

        public boolean d() {
            return false;
        }

        public final void d0(View view, r rVar) {
            androidx.recyclerview.widget.b bVar = this.f1319a;
            androidx.recyclerview.widget.v vVar = (androidx.recyclerview.widget.v) bVar.f1440a;
            int indexOfChild = vVar.f1550a.indexOfChild(view);
            if (indexOfChild >= 0) {
                if (bVar.f1441b.f(indexOfChild)) {
                    bVar.k(view);
                }
                vVar.b(indexOfChild);
            }
            rVar.g(view);
        }

        public boolean e() {
            return false;
        }

        public final void e0(int i4) {
            if (u(i4) != null) {
                androidx.recyclerview.widget.b bVar = this.f1319a;
                int f4 = bVar.f(i4);
                androidx.recyclerview.widget.v vVar = (androidx.recyclerview.widget.v) bVar.f1440a;
                View childAt = vVar.f1550a.getChildAt(f4);
                if (childAt == null) {
                    return;
                }
                if (bVar.f1441b.f(f4)) {
                    bVar.k(childAt);
                }
                vVar.b(f4);
            }
        }

        public boolean f(m mVar) {
            return mVar != null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x00ad, code lost:
        
            if (r10 == false) goto L33;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean f0(androidx.recyclerview.widget.RecyclerView r9, android.view.View r10, android.graphics.Rect r11, boolean r12, boolean r13) {
            /*
                r8 = this;
                int r0 = r8.A()
                int r1 = r8.C()
                int r2 = r8.f1330n
                int r3 = r8.B()
                int r2 = r2 - r3
                int r3 = r8.o
                int r4 = r8.z()
                int r3 = r3 - r4
                int r4 = r10.getLeft()
                int r5 = r11.left
                int r4 = r4 + r5
                int r5 = r10.getScrollX()
                int r4 = r4 - r5
                int r5 = r10.getTop()
                int r6 = r11.top
                int r5 = r5 + r6
                int r10 = r10.getScrollY()
                int r5 = r5 - r10
                int r10 = r11.width()
                int r10 = r10 + r4
                int r11 = r11.height()
                int r11 = r11 + r5
                int r4 = r4 - r0
                r0 = 0
                int r6 = java.lang.Math.min(r0, r4)
                int r5 = r5 - r1
                int r1 = java.lang.Math.min(r0, r5)
                int r10 = r10 - r2
                int r2 = java.lang.Math.max(r0, r10)
                int r11 = r11 - r3
                int r11 = java.lang.Math.max(r0, r11)
                androidx.recyclerview.widget.RecyclerView r3 = r8.f1320b
                java.util.WeakHashMap<android.view.View, java.lang.String> r7 = g0.s.f2530a
                int r3 = r3.getLayoutDirection()
                r7 = 1
                if (r3 != r7) goto L60
                if (r2 == 0) goto L5b
                goto L68
            L5b:
                int r2 = java.lang.Math.max(r6, r10)
                goto L68
            L60:
                if (r6 == 0) goto L63
                goto L67
            L63:
                int r6 = java.lang.Math.min(r4, r2)
            L67:
                r2 = r6
            L68:
                if (r1 == 0) goto L6b
                goto L6f
            L6b:
                int r1 = java.lang.Math.min(r5, r11)
            L6f:
                if (r13 == 0) goto Laf
                android.view.View r10 = r9.getFocusedChild()
                if (r10 != 0) goto L78
                goto Lac
            L78:
                int r11 = r8.A()
                int r13 = r8.C()
                int r3 = r8.f1330n
                int r4 = r8.B()
                int r3 = r3 - r4
                int r4 = r8.o
                int r5 = r8.z()
                int r4 = r4 - r5
                androidx.recyclerview.widget.RecyclerView r5 = r8.f1320b
                android.graphics.Rect r5 = r5.f1286j
                y(r10, r5)
                int r10 = r5.left
                int r10 = r10 - r2
                if (r10 >= r3) goto Lac
                int r10 = r5.right
                int r10 = r10 - r2
                if (r10 <= r11) goto Lac
                int r10 = r5.top
                int r10 = r10 - r1
                if (r10 >= r4) goto Lac
                int r10 = r5.bottom
                int r10 = r10 - r1
                if (r10 > r13) goto Laa
                goto Lac
            Laa:
                r10 = 1
                goto Lad
            Lac:
                r10 = 0
            Lad:
                if (r10 == 0) goto Lb4
            Laf:
                if (r2 != 0) goto Lb5
                if (r1 == 0) goto Lb4
                goto Lb5
            Lb4:
                return r0
            Lb5:
                if (r12 == 0) goto Lbb
                r9.scrollBy(r2, r1)
                goto Lbe
            Lbb:
                r9.a0(r2, r1, r0)
            Lbe:
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.l.f0(androidx.recyclerview.widget.RecyclerView, android.view.View, android.graphics.Rect, boolean, boolean):boolean");
        }

        public final void g0() {
            RecyclerView recyclerView = this.f1320b;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        public void h(int i4, int i5, w wVar, c cVar) {
        }

        public int h0(int i4, r rVar, w wVar) {
            return 0;
        }

        public void i(int i4, c cVar) {
        }

        public void i0(int i4) {
        }

        public int j(w wVar) {
            return 0;
        }

        public int j0(int i4, r rVar, w wVar) {
            return 0;
        }

        public int k(w wVar) {
            return 0;
        }

        public final void k0(RecyclerView recyclerView) {
            l0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }

        public int l(w wVar) {
            return 0;
        }

        public final void l0(int i4, int i5) {
            this.f1330n = View.MeasureSpec.getSize(i4);
            int mode = View.MeasureSpec.getMode(i4);
            this.f1328l = mode;
            if (mode == 0 && !RecyclerView.f1269w0) {
                this.f1330n = 0;
            }
            this.o = View.MeasureSpec.getSize(i5);
            int mode2 = View.MeasureSpec.getMode(i5);
            this.f1329m = mode2;
            if (mode2 != 0 || RecyclerView.f1269w0) {
                return;
            }
            this.o = 0;
        }

        public int m(w wVar) {
            return 0;
        }

        public void m0(Rect rect, int i4, int i5) {
            int B = B() + A() + rect.width();
            int z3 = z() + C() + rect.height();
            RecyclerView recyclerView = this.f1320b;
            WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
            this.f1320b.setMeasuredDimension(g(i4, B, recyclerView.getMinimumWidth()), g(i5, z3, this.f1320b.getMinimumHeight()));
        }

        public int n(w wVar) {
            return 0;
        }

        public final void n0(int i4, int i5) {
            int v = v();
            if (v == 0) {
                this.f1320b.n(i4, i5);
                return;
            }
            int i6 = Integer.MAX_VALUE;
            int i7 = Integer.MAX_VALUE;
            int i8 = Integer.MIN_VALUE;
            int i9 = Integer.MIN_VALUE;
            for (int i10 = 0; i10 < v; i10++) {
                View u3 = u(i10);
                Rect rect = this.f1320b.f1286j;
                y(u3, rect);
                int i11 = rect.left;
                if (i11 < i6) {
                    i6 = i11;
                }
                int i12 = rect.right;
                if (i12 > i8) {
                    i8 = i12;
                }
                int i13 = rect.top;
                if (i13 < i7) {
                    i7 = i13;
                }
                int i14 = rect.bottom;
                if (i14 > i9) {
                    i9 = i14;
                }
            }
            this.f1320b.f1286j.set(i6, i7, i8, i9);
            m0(this.f1320b.f1286j, i4, i5);
        }

        public int o(w wVar) {
            return 0;
        }

        public final void o0(RecyclerView recyclerView) {
            int height;
            if (recyclerView == null) {
                this.f1320b = null;
                this.f1319a = null;
                height = 0;
                this.f1330n = 0;
            } else {
                this.f1320b = recyclerView;
                this.f1319a = recyclerView.g;
                this.f1330n = recyclerView.getWidth();
                height = recyclerView.getHeight();
            }
            this.o = height;
            this.f1328l = 1073741824;
            this.f1329m = 1073741824;
        }

        public final void p(r rVar) {
            int v = v();
            while (true) {
                v--;
                if (v < 0) {
                    return;
                }
                View u3 = u(v);
                z I = RecyclerView.I(u3);
                if (!I.o()) {
                    if (!I.g() || I.i() || this.f1320b.f1292m.f1310b) {
                        u(v);
                        this.f1319a.c(v);
                        rVar.i(u3);
                        this.f1320b.f1282h.b(I);
                    } else {
                        e0(v);
                        rVar.h(I);
                    }
                }
            }
        }

        public final boolean p0(View view, int i4, int i5, m mVar) {
            return (!view.isLayoutRequested() && this.f1324h && I(view.getWidth(), i4, ((ViewGroup.MarginLayoutParams) mVar).width) && I(view.getHeight(), i5, ((ViewGroup.MarginLayoutParams) mVar).height)) ? false : true;
        }

        public View q(int i4) {
            int v = v();
            for (int i5 = 0; i5 < v; i5++) {
                View u3 = u(i5);
                z I = RecyclerView.I(u3);
                if (I != null && I.c() == i4 && !I.o() && (this.f1320b.f1278e0.g || !I.i())) {
                    return u3;
                }
            }
            return null;
        }

        public boolean q0() {
            return false;
        }

        public abstract m r();

        public final boolean r0(View view, int i4, int i5, m mVar) {
            return (this.f1324h && I(view.getMeasuredWidth(), i4, ((ViewGroup.MarginLayoutParams) mVar).width) && I(view.getMeasuredHeight(), i5, ((ViewGroup.MarginLayoutParams) mVar).height)) ? false : true;
        }

        public m s(Context context, AttributeSet attributeSet) {
            return new m(context, attributeSet);
        }

        public void s0(RecyclerView recyclerView, int i4) {
            Log.e("RecyclerView", "You must override smoothScrollToPosition to support smooth scrolling");
        }

        public m t(ViewGroup.LayoutParams layoutParams) {
            return layoutParams instanceof m ? new m((m) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new m((ViewGroup.MarginLayoutParams) layoutParams) : new m(layoutParams);
        }

        public final void t0(androidx.recyclerview.widget.o oVar) {
            v vVar = this.f1322e;
            if (vVar != null && oVar != vVar && vVar.f1355e) {
                vVar.d();
            }
            this.f1322e = oVar;
            RecyclerView recyclerView = this.f1320b;
            y yVar = recyclerView.f1273b0;
            RecyclerView.this.removeCallbacks(yVar);
            yVar.f1376e.abortAnimation();
            if (oVar.f1357h) {
                Log.w("RecyclerView", "An instance of " + oVar.getClass().getSimpleName() + " was started more than once. Each instance of" + oVar.getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            oVar.f1353b = recyclerView;
            oVar.c = this;
            int i4 = oVar.f1352a;
            if (i4 == -1) {
                throw new IllegalArgumentException("Invalid target position");
            }
            recyclerView.f1278e0.f1363a = i4;
            oVar.f1355e = true;
            oVar.f1354d = true;
            oVar.f1356f = recyclerView.f1294n.q(i4);
            oVar.f1353b.f1273b0.a();
            oVar.f1357h = true;
        }

        public final View u(int i4) {
            androidx.recyclerview.widget.b bVar = this.f1319a;
            if (bVar != null) {
                return bVar.d(i4);
            }
            return null;
        }

        public boolean u0() {
            return false;
        }

        public final int v() {
            androidx.recyclerview.widget.b bVar = this.f1319a;
            if (bVar != null) {
                return bVar.e();
            }
            return 0;
        }

        public int x(r rVar, w wVar) {
            RecyclerView recyclerView = this.f1320b;
            if (recyclerView == null || recyclerView.f1292m == null || !d()) {
                return 1;
            }
            return this.f1320b.f1292m.a();
        }

        public final int z() {
            RecyclerView recyclerView = this.f1320b;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }
    }

    public static class m extends ViewGroup.MarginLayoutParams {

        /* renamed from: a, reason: collision with root package name */
        public z f1336a;

        /* renamed from: b, reason: collision with root package name */
        public final Rect f1337b;
        public boolean c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f1338d;

        public m(int i4, int i5) {
            super(i4, i5);
            this.f1337b = new Rect();
            this.c = true;
            this.f1338d = false;
        }

        public m(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1337b = new Rect();
            this.c = true;
            this.f1338d = false;
        }

        public m(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1337b = new Rect();
            this.c = true;
            this.f1338d = false;
        }

        public m(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f1337b = new Rect();
            this.c = true;
            this.f1338d = false;
        }

        public m(m mVar) {
            super((ViewGroup.LayoutParams) mVar);
            this.f1337b = new Rect();
            this.c = true;
            this.f1338d = false;
        }

        public final int a() {
            return this.f1336a.c();
        }

        public final boolean b() {
            return (this.f1336a.f1388j & 2) != 0;
        }

        public final boolean c() {
            return this.f1336a.i();
        }
    }

    public static abstract class n {
    }

    public interface o {
        boolean a(MotionEvent motionEvent);

        void b();

        void c(MotionEvent motionEvent);
    }

    public static abstract class p {
        public void a(RecyclerView recyclerView, int i4) {
        }

        public void b(RecyclerView recyclerView, int i4, int i5) {
        }
    }

    public static class q {

        /* renamed from: a, reason: collision with root package name */
        public final SparseArray<a> f1339a = new SparseArray<>();

        /* renamed from: b, reason: collision with root package name */
        public int f1340b = 0;

        public static class a {

            /* renamed from: a, reason: collision with root package name */
            public final ArrayList<z> f1341a = new ArrayList<>();

            /* renamed from: b, reason: collision with root package name */
            public final int f1342b = 5;
            public long c = 0;

            /* renamed from: d, reason: collision with root package name */
            public long f1343d = 0;
        }

        public final a a(int i4) {
            SparseArray<a> sparseArray = this.f1339a;
            a aVar = sparseArray.get(i4);
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a();
            sparseArray.put(i4, aVar2);
            return aVar2;
        }
    }

    public final class r {

        /* renamed from: a, reason: collision with root package name */
        public final ArrayList<z> f1344a;

        /* renamed from: b, reason: collision with root package name */
        public ArrayList<z> f1345b;
        public final ArrayList<z> c;

        /* renamed from: d, reason: collision with root package name */
        public final List<z> f1346d;

        /* renamed from: e, reason: collision with root package name */
        public int f1347e;

        /* renamed from: f, reason: collision with root package name */
        public int f1348f;
        public q g;

        public r() {
            ArrayList<z> arrayList = new ArrayList<>();
            this.f1344a = arrayList;
            this.f1345b = null;
            this.c = new ArrayList<>();
            this.f1346d = Collections.unmodifiableList(arrayList);
            this.f1347e = 2;
            this.f1348f = 2;
        }

        public static void d(ViewGroup viewGroup, boolean z3) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof ViewGroup) {
                    d((ViewGroup) childAt, true);
                }
            }
            if (z3) {
                if (viewGroup.getVisibility() == 4) {
                    viewGroup.setVisibility(0);
                    viewGroup.setVisibility(4);
                } else {
                    int visibility = viewGroup.getVisibility();
                    viewGroup.setVisibility(4);
                    viewGroup.setVisibility(visibility);
                }
            }
        }

        public final void a(z zVar, boolean z3) {
            RecyclerView.j(zVar);
            RecyclerView recyclerView = RecyclerView.this;
            androidx.recyclerview.widget.x xVar = recyclerView.f1291l0;
            if (xVar != null) {
                x.a aVar = xVar.f1553e;
                boolean z4 = aVar instanceof x.a;
                View view = zVar.f1381a;
                g0.s.r(view, z4 ? (g0.a) aVar.f1555e.remove(view) : null);
            }
            if (z3 && recyclerView.f1278e0 != null) {
                recyclerView.f1282h.c(zVar);
            }
            zVar.f1395r = null;
            q c = c();
            c.getClass();
            int i4 = zVar.f1385f;
            ArrayList<z> arrayList = c.a(i4).f1341a;
            if (c.f1339a.get(i4).f1342b <= arrayList.size()) {
                return;
            }
            zVar.m();
            arrayList.add(zVar);
        }

        public final int b(int i4) {
            RecyclerView recyclerView = RecyclerView.this;
            if (i4 >= 0 && i4 < recyclerView.f1278e0.b()) {
                return !recyclerView.f1278e0.g ? i4 : recyclerView.f1279f.f(i4, 0);
            }
            throw new IndexOutOfBoundsException("invalid position " + i4 + ". State item count is " + recyclerView.f1278e0.b() + recyclerView.y());
        }

        public final q c() {
            if (this.g == null) {
                this.g = new q();
            }
            return this.g;
        }

        public final void e() {
            ArrayList<z> arrayList = this.c;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                f(size);
            }
            arrayList.clear();
            if (RecyclerView.f1270x0) {
                m.b bVar = RecyclerView.this.f1276d0;
                int[] iArr = bVar.c;
                if (iArr != null) {
                    Arrays.fill(iArr, -1);
                }
                bVar.f1526d = 0;
            }
        }

        public final void f(int i4) {
            ArrayList<z> arrayList = this.c;
            a(arrayList.get(i4), true);
            arrayList.remove(i4);
        }

        public final void g(View view) {
            z I = RecyclerView.I(view);
            boolean k4 = I.k();
            RecyclerView recyclerView = RecyclerView.this;
            if (k4) {
                recyclerView.removeDetachedView(view, false);
            }
            if (I.j()) {
                I.f1392n.k(I);
            } else if (I.p()) {
                I.f1388j &= -33;
            }
            h(I);
            if (recyclerView.J == null || I.h()) {
                return;
            }
            recyclerView.J.d(I);
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x00aa  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x00af  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void h(androidx.recyclerview.widget.RecyclerView.z r12) {
            /*
                Method dump skipped, instructions count: 290
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.r.h(androidx.recyclerview.widget.RecyclerView$z):void");
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0043  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0049  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void i(android.view.View r6) {
            /*
                r5 = this;
                androidx.recyclerview.widget.RecyclerView$z r6 = androidx.recyclerview.widget.RecyclerView.I(r6)
                int r0 = r6.f1388j
                r1 = r0 & 12
                r2 = 1
                r3 = 0
                if (r1 == 0) goto Le
                r1 = 1
                goto Lf
            Le:
                r1 = 0
            Lf:
                androidx.recyclerview.widget.RecyclerView r4 = androidx.recyclerview.widget.RecyclerView.this
                if (r1 != 0) goto L5b
                r0 = r0 & 2
                if (r0 == 0) goto L19
                r0 = 1
                goto L1a
            L19:
                r0 = 0
            L1a:
                if (r0 == 0) goto L5b
                androidx.recyclerview.widget.RecyclerView$i r0 = r4.J
                if (r0 == 0) goto L45
                java.util.List r1 = r6.d()
                androidx.recyclerview.widget.k r0 = (androidx.recyclerview.widget.k) r0
                boolean r1 = r1.isEmpty()
                if (r1 == 0) goto L3f
                boolean r0 = r0.g
                if (r0 == 0) goto L39
                boolean r0 = r6.g()
                if (r0 == 0) goto L37
                goto L39
            L37:
                r0 = 0
                goto L3a
            L39:
                r0 = 1
            L3a:
                if (r0 == 0) goto L3d
                goto L3f
            L3d:
                r0 = 0
                goto L40
            L3f:
                r0 = 1
            L40:
                if (r0 == 0) goto L43
                goto L45
            L43:
                r0 = 0
                goto L46
            L45:
                r0 = 1
            L46:
                if (r0 == 0) goto L49
                goto L5b
            L49:
                java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$z> r0 = r5.f1345b
                if (r0 != 0) goto L54
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r5.f1345b = r0
            L54:
                r6.f1392n = r5
                r6.o = r2
                java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$z> r0 = r5.f1345b
                goto L8c
            L5b:
                boolean r0 = r6.g()
                if (r0 == 0) goto L86
                boolean r0 = r6.i()
                if (r0 != 0) goto L86
                androidx.recyclerview.widget.RecyclerView$d r0 = r4.f1292m
                boolean r0 = r0.f1310b
                if (r0 == 0) goto L6e
                goto L86
            L6e:
                java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool."
                r0.<init>(r1)
                java.lang.String r1 = r4.y()
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                r6.<init>(r0)
                throw r6
            L86:
                r6.f1392n = r5
                r6.o = r3
                java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$z> r0 = r5.f1344a
            L8c:
                r0.add(r6)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.r.i(android.view.View):void");
        }

        /* JADX WARN: Code restructure failed: missing block: B:256:0x0435, code lost:
        
            if (r9.g() == false) goto L257;
         */
        /* JADX WARN: Code restructure failed: missing block: B:265:0x0466, code lost:
        
            if ((r7 == 0 || r7 + r10 < r21) == false) goto L257;
         */
        /* JADX WARN: Code restructure failed: missing block: B:57:0x01d3, code lost:
        
            if (r8.f1385f != 0) goto L117;
         */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0080  */
        /* JADX WARN: Removed duplicated region for block: B:223:0x03ef  */
        /* JADX WARN: Removed duplicated region for block: B:225:0x03f4  */
        /* JADX WARN: Removed duplicated region for block: B:228:0x03f1  */
        /* JADX WARN: Removed duplicated region for block: B:237:0x0531  */
        /* JADX WARN: Removed duplicated region for block: B:241:0x054f A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:245:0x0536  */
        /* JADX WARN: Removed duplicated region for block: B:251:0x0427  */
        /* JADX WARN: Removed duplicated region for block: B:260:0x044f  */
        /* JADX WARN: Removed duplicated region for block: B:269:0x0477  */
        /* JADX WARN: Removed duplicated region for block: B:272:0x0496  */
        /* JADX WARN: Removed duplicated region for block: B:275:0x04a9  */
        /* JADX WARN: Removed duplicated region for block: B:278:0x04c7  */
        /* JADX WARN: Removed duplicated region for block: B:285:0x04e1  */
        /* JADX WARN: Removed duplicated region for block: B:305:0x0525  */
        /* JADX WARN: Removed duplicated region for block: B:308:0x0520  */
        /* JADX WARN: Removed duplicated region for block: B:318:0x0082  */
        /* JADX WARN: Removed duplicated region for block: B:94:0x0137  */
        /* JADX WARN: Removed duplicated region for block: B:96:0x0145  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final androidx.recyclerview.widget.RecyclerView.z j(int r20, long r21) {
            /*
                Method dump skipped, instructions count: 1417
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.r.j(int, long):androidx.recyclerview.widget.RecyclerView$z");
        }

        public final void k(z zVar) {
            (zVar.o ? this.f1345b : this.f1344a).remove(zVar);
            zVar.f1392n = null;
            zVar.o = false;
            zVar.f1388j &= -33;
        }

        public final void l() {
            l lVar = RecyclerView.this.f1294n;
            this.f1348f = this.f1347e + (lVar != null ? lVar.f1326j : 0);
            ArrayList<z> arrayList = this.c;
            for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.f1348f; size--) {
                f(size);
            }
        }
    }

    public interface s {
    }

    public class t extends f {
        public t() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final void a() {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.i(null);
            recyclerView.f1278e0.f1367f = true;
            recyclerView.T(true);
            if (recyclerView.f1279f.g()) {
                return;
            }
            recyclerView.requestLayout();
        }
    }

    public static class u extends l0.a {
        public static final Parcelable.Creator<u> CREATOR = new a();

        /* renamed from: e, reason: collision with root package name */
        public Parcelable f1351e;

        public static class a implements Parcelable.ClassLoaderCreator<u> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new u(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i4) {
                return new u[i4];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final u createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new u(parcel, classLoader);
            }
        }

        public u(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1351e = parcel.readParcelable(classLoader == null ? l.class.getClassLoader() : classLoader);
        }

        public u(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // l0.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i4) {
            parcel.writeParcelable(this.c, i4);
            parcel.writeParcelable(this.f1351e, 0);
        }
    }

    public static abstract class v {

        /* renamed from: b, reason: collision with root package name */
        public RecyclerView f1353b;
        public l c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f1354d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f1355e;

        /* renamed from: f, reason: collision with root package name */
        public View f1356f;

        /* renamed from: h, reason: collision with root package name */
        public boolean f1357h;

        /* renamed from: a, reason: collision with root package name */
        public int f1352a = -1;
        public final a g = new a();

        public static class a {

            /* renamed from: d, reason: collision with root package name */
            public int f1360d = -1;

            /* renamed from: f, reason: collision with root package name */
            public boolean f1362f = false;
            public int g = 0;

            /* renamed from: a, reason: collision with root package name */
            public int f1358a = 0;

            /* renamed from: b, reason: collision with root package name */
            public int f1359b = 0;
            public int c = Integer.MIN_VALUE;

            /* renamed from: e, reason: collision with root package name */
            public Interpolator f1361e = null;

            public final void a(RecyclerView recyclerView) {
                int i4 = this.f1360d;
                if (i4 >= 0) {
                    this.f1360d = -1;
                    recyclerView.L(i4);
                    this.f1362f = false;
                    return;
                }
                if (!this.f1362f) {
                    this.g = 0;
                    return;
                }
                Interpolator interpolator = this.f1361e;
                if (interpolator != null && this.c < 1) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                }
                int i5 = this.c;
                if (i5 < 1) {
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
                recyclerView.f1273b0.b(this.f1358a, this.f1359b, i5, interpolator);
                int i6 = this.g + 1;
                this.g = i6;
                if (i6 > 10) {
                    Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                }
                this.f1362f = false;
            }
        }

        public interface b {
            PointF a(int i4);
        }

        public final PointF a(int i4) {
            Object obj = this.c;
            if (obj instanceof b) {
                return ((b) obj).a(i4);
            }
            Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + b.class.getCanonicalName());
            return null;
        }

        public final void b(int i4, int i5) {
            PointF a4;
            RecyclerView recyclerView = this.f1353b;
            if (this.f1352a == -1 || recyclerView == null) {
                d();
            }
            if (this.f1354d && this.f1356f == null && this.c != null && (a4 = a(this.f1352a)) != null) {
                float f4 = a4.x;
                if (f4 != 0.0f || a4.y != 0.0f) {
                    recyclerView.Y((int) Math.signum(f4), (int) Math.signum(a4.y), null);
                }
            }
            this.f1354d = false;
            View view = this.f1356f;
            a aVar = this.g;
            if (view != null) {
                this.f1353b.getClass();
                z I = RecyclerView.I(view);
                if ((I != null ? I.c() : -1) == this.f1352a) {
                    View view2 = this.f1356f;
                    w wVar = recyclerView.f1278e0;
                    c(view2, aVar);
                    aVar.a(recyclerView);
                    d();
                } else {
                    Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                    this.f1356f = null;
                }
            }
            if (this.f1355e) {
                w wVar2 = recyclerView.f1278e0;
                androidx.recyclerview.widget.o oVar = (androidx.recyclerview.widget.o) this;
                if (oVar.f1353b.f1294n.v() == 0) {
                    oVar.d();
                } else {
                    int i6 = oVar.o;
                    int i7 = i6 - i4;
                    if (i6 * i7 <= 0) {
                        i7 = 0;
                    }
                    oVar.o = i7;
                    int i8 = oVar.f1544p;
                    int i9 = i8 - i5;
                    if (i8 * i9 <= 0) {
                        i9 = 0;
                    }
                    oVar.f1544p = i9;
                    if (i7 == 0 && i9 == 0) {
                        PointF a5 = oVar.a(oVar.f1352a);
                        if (a5 != null) {
                            if (a5.x != 0.0f || a5.y != 0.0f) {
                                float f5 = a5.y;
                                float sqrt = (float) Math.sqrt((f5 * f5) + (r10 * r10));
                                float f6 = a5.x / sqrt;
                                a5.x = f6;
                                float f7 = a5.y / sqrt;
                                a5.y = f7;
                                oVar.f1540k = a5;
                                oVar.o = (int) (f6 * 10000.0f);
                                oVar.f1544p = (int) (f7 * 10000.0f);
                                int g = oVar.g(10000);
                                int i10 = (int) (oVar.o * 1.2f);
                                int i11 = (int) (oVar.f1544p * 1.2f);
                                LinearInterpolator linearInterpolator = oVar.f1538i;
                                aVar.f1358a = i10;
                                aVar.f1359b = i11;
                                aVar.c = (int) (g * 1.2f);
                                aVar.f1361e = linearInterpolator;
                                aVar.f1362f = true;
                            }
                        }
                        aVar.f1360d = oVar.f1352a;
                        oVar.d();
                    }
                }
                boolean z3 = aVar.f1360d >= 0;
                aVar.a(recyclerView);
                if (z3 && this.f1355e) {
                    this.f1354d = true;
                    recyclerView.f1273b0.a();
                }
            }
        }

        public abstract void c(View view, a aVar);

        public final void d() {
            if (this.f1355e) {
                this.f1355e = false;
                androidx.recyclerview.widget.o oVar = (androidx.recyclerview.widget.o) this;
                oVar.f1544p = 0;
                oVar.o = 0;
                oVar.f1540k = null;
                this.f1353b.f1278e0.f1363a = -1;
                this.f1356f = null;
                this.f1352a = -1;
                this.f1354d = false;
                l lVar = this.c;
                if (lVar.f1322e == this) {
                    lVar.f1322e = null;
                }
                this.c = null;
                this.f1353b = null;
            }
        }
    }

    public static class w {

        /* renamed from: a, reason: collision with root package name */
        public int f1363a = -1;

        /* renamed from: b, reason: collision with root package name */
        public int f1364b = 0;
        public int c = 0;

        /* renamed from: d, reason: collision with root package name */
        public int f1365d = 1;

        /* renamed from: e, reason: collision with root package name */
        public int f1366e = 0;

        /* renamed from: f, reason: collision with root package name */
        public boolean f1367f = false;
        public boolean g = false;

        /* renamed from: h, reason: collision with root package name */
        public boolean f1368h = false;

        /* renamed from: i, reason: collision with root package name */
        public boolean f1369i = false;

        /* renamed from: j, reason: collision with root package name */
        public boolean f1370j = false;

        /* renamed from: k, reason: collision with root package name */
        public boolean f1371k = false;

        /* renamed from: l, reason: collision with root package name */
        public int f1372l;

        /* renamed from: m, reason: collision with root package name */
        public long f1373m;

        /* renamed from: n, reason: collision with root package name */
        public int f1374n;

        public final void a(int i4) {
            if ((this.f1365d & i4) != 0) {
                return;
            }
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i4) + " but it is " + Integer.toBinaryString(this.f1365d));
        }

        public final int b() {
            return this.g ? this.f1364b - this.c : this.f1366e;
        }

        public final String toString() {
            return "State{mTargetPosition=" + this.f1363a + ", mData=null, mItemCount=" + this.f1366e + ", mIsMeasuring=" + this.f1369i + ", mPreviousLayoutItemCount=" + this.f1364b + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.c + ", mStructureChanged=" + this.f1367f + ", mInPreLayout=" + this.g + ", mRunSimpleAnimations=" + this.f1370j + ", mRunPredictiveAnimations=" + this.f1371k + '}';
        }
    }

    public static abstract class x {
    }

    public class y implements Runnable {
        public int c;

        /* renamed from: d, reason: collision with root package name */
        public int f1375d;

        /* renamed from: e, reason: collision with root package name */
        public OverScroller f1376e;

        /* renamed from: f, reason: collision with root package name */
        public Interpolator f1377f;
        public boolean g;

        /* renamed from: h, reason: collision with root package name */
        public boolean f1378h;

        public y() {
            b bVar = RecyclerView.z0;
            this.f1377f = bVar;
            this.g = false;
            this.f1378h = false;
            this.f1376e = new OverScroller(RecyclerView.this.getContext(), bVar);
        }

        public final void a() {
            if (this.g) {
                this.f1378h = true;
                return;
            }
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.removeCallbacks(this);
            WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
            recyclerView.postOnAnimation(this);
        }

        public final void b(int i4, int i5, int i6, Interpolator interpolator) {
            int i7;
            RecyclerView recyclerView = RecyclerView.this;
            if (i6 == Integer.MIN_VALUE) {
                int abs = Math.abs(i4);
                int abs2 = Math.abs(i5);
                boolean z3 = abs > abs2;
                int sqrt = (int) Math.sqrt(0);
                int sqrt2 = (int) Math.sqrt((i5 * i5) + (i4 * i4));
                int width = z3 ? recyclerView.getWidth() : recyclerView.getHeight();
                int i8 = width / 2;
                float f4 = width;
                float f5 = i8;
                float sin = (((float) Math.sin((Math.min(1.0f, (sqrt2 * 1.0f) / f4) - 0.5f) * 0.47123894f)) * f5) + f5;
                if (sqrt > 0) {
                    i7 = Math.round(Math.abs(sin / sqrt) * 1000.0f) * 4;
                } else {
                    if (!z3) {
                        abs = abs2;
                    }
                    i7 = (int) (((abs / f4) + 1.0f) * 300.0f);
                }
                i6 = Math.min(i7, 2000);
            }
            int i9 = i6;
            if (interpolator == null) {
                interpolator = RecyclerView.z0;
            }
            if (this.f1377f != interpolator) {
                this.f1377f = interpolator;
                this.f1376e = new OverScroller(recyclerView.getContext(), interpolator);
            }
            this.f1375d = 0;
            this.c = 0;
            recyclerView.setScrollState(2);
            this.f1376e.startScroll(0, 0, i4, i5, i9);
            if (Build.VERSION.SDK_INT < 23) {
                this.f1376e.computeScrollOffset();
            }
            a();
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i4;
            int i5;
            int i6;
            int i7;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f1294n == null) {
                recyclerView.removeCallbacks(this);
                this.f1376e.abortAnimation();
                return;
            }
            this.f1378h = false;
            this.g = true;
            recyclerView.m();
            OverScroller overScroller = this.f1376e;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i8 = currX - this.c;
                int i9 = currY - this.f1375d;
                this.c = currX;
                this.f1375d = currY;
                int[] iArr = recyclerView.q0;
                iArr[0] = 0;
                iArr[1] = 0;
                boolean r4 = recyclerView.r(i8, i9, iArr, null, 1);
                int[] iArr2 = recyclerView.q0;
                if (r4) {
                    i8 -= iArr2[0];
                    i9 -= iArr2[1];
                }
                if (recyclerView.getOverScrollMode() != 2) {
                    recyclerView.l(i8, i9);
                }
                if (recyclerView.f1292m != null) {
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    recyclerView.Y(i8, i9, iArr2);
                    int i10 = iArr2[0];
                    int i11 = iArr2[1];
                    int i12 = i8 - i10;
                    int i13 = i9 - i11;
                    v vVar = recyclerView.f1294n.f1322e;
                    if (vVar != null && !vVar.f1354d && vVar.f1355e) {
                        int b4 = recyclerView.f1278e0.b();
                        if (b4 == 0) {
                            vVar.d();
                        } else {
                            if (vVar.f1352a >= b4) {
                                vVar.f1352a = b4 - 1;
                            }
                            vVar.b(i10, i11);
                        }
                    }
                    i7 = i10;
                    i4 = i12;
                    i5 = i13;
                    i6 = i11;
                } else {
                    i4 = i8;
                    i5 = i9;
                    i6 = 0;
                    i7 = 0;
                }
                if (!recyclerView.o.isEmpty()) {
                    recyclerView.invalidate();
                }
                int[] iArr3 = recyclerView.q0;
                iArr3[0] = 0;
                iArr3[1] = 0;
                int i14 = i6;
                recyclerView.s(i7, i6, i4, i5, null, 1, iArr3);
                int i15 = i4 - iArr2[0];
                int i16 = i5 - iArr2[1];
                if (i7 != 0 || i14 != 0) {
                    recyclerView.t(i7, i14);
                }
                if (!recyclerView.awakenScrollBars()) {
                    recyclerView.invalidate();
                }
                boolean z3 = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i15 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i16 != 0));
                v vVar2 = recyclerView.f1294n.f1322e;
                if ((vVar2 != null && vVar2.f1354d) || !z3) {
                    a();
                    androidx.recyclerview.widget.m mVar = recyclerView.f1274c0;
                    if (mVar != null) {
                        mVar.a(recyclerView, i7, i14);
                    }
                } else {
                    if (recyclerView.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        int i17 = i15 < 0 ? -currVelocity : i15 > 0 ? currVelocity : 0;
                        if (i16 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i16 <= 0) {
                            currVelocity = 0;
                        }
                        if (i17 < 0) {
                            recyclerView.v();
                            if (recyclerView.F.isFinished()) {
                                recyclerView.F.onAbsorb(-i17);
                            }
                        } else if (i17 > 0) {
                            recyclerView.w();
                            if (recyclerView.H.isFinished()) {
                                recyclerView.H.onAbsorb(i17);
                            }
                        }
                        if (currVelocity < 0) {
                            recyclerView.x();
                            if (recyclerView.G.isFinished()) {
                                recyclerView.G.onAbsorb(-currVelocity);
                            }
                        } else if (currVelocity > 0) {
                            recyclerView.u();
                            if (recyclerView.I.isFinished()) {
                                recyclerView.I.onAbsorb(currVelocity);
                            }
                        }
                        if (i17 != 0 || currVelocity != 0) {
                            WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
                            recyclerView.postInvalidateOnAnimation();
                        }
                    }
                    if (RecyclerView.f1270x0) {
                        m.b bVar = recyclerView.f1276d0;
                        int[] iArr4 = bVar.c;
                        if (iArr4 != null) {
                            Arrays.fill(iArr4, -1);
                        }
                        bVar.f1526d = 0;
                    }
                }
            }
            v vVar3 = recyclerView.f1294n.f1322e;
            if (vVar3 != null && vVar3.f1354d) {
                vVar3.b(0, 0);
            }
            this.g = false;
            if (!this.f1378h) {
                recyclerView.setScrollState(0);
                recyclerView.d0(1);
            } else {
                recyclerView.removeCallbacks(this);
                WeakHashMap<View, String> weakHashMap2 = g0.s.f2530a;
                recyclerView.postOnAnimation(this);
            }
        }
    }

    public static abstract class z {

        /* renamed from: s, reason: collision with root package name */
        public static final List<Object> f1380s = Collections.emptyList();

        /* renamed from: a, reason: collision with root package name */
        public final View f1381a;

        /* renamed from: b, reason: collision with root package name */
        public WeakReference<RecyclerView> f1382b;

        /* renamed from: j, reason: collision with root package name */
        public int f1388j;

        /* renamed from: r, reason: collision with root package name */
        public RecyclerView f1395r;
        public int c = -1;

        /* renamed from: d, reason: collision with root package name */
        public int f1383d = -1;

        /* renamed from: e, reason: collision with root package name */
        public long f1384e = -1;

        /* renamed from: f, reason: collision with root package name */
        public int f1385f = -1;
        public int g = -1;

        /* renamed from: h, reason: collision with root package name */
        public z f1386h = null;

        /* renamed from: i, reason: collision with root package name */
        public z f1387i = null;

        /* renamed from: k, reason: collision with root package name */
        public ArrayList f1389k = null;

        /* renamed from: l, reason: collision with root package name */
        public List<Object> f1390l = null;

        /* renamed from: m, reason: collision with root package name */
        public int f1391m = 0;

        /* renamed from: n, reason: collision with root package name */
        public r f1392n = null;
        public boolean o = false;

        /* renamed from: p, reason: collision with root package name */
        public int f1393p = 0;

        /* renamed from: q, reason: collision with root package name */
        public int f1394q = -1;

        public z(View view) {
            if (view == null) {
                throw new IllegalArgumentException("itemView may not be null");
            }
            this.f1381a = view;
        }

        public final void a(Object obj) {
            if (obj == null) {
                b(1024);
                return;
            }
            if ((1024 & this.f1388j) == 0) {
                if (this.f1389k == null) {
                    ArrayList arrayList = new ArrayList();
                    this.f1389k = arrayList;
                    this.f1390l = Collections.unmodifiableList(arrayList);
                }
                this.f1389k.add(obj);
            }
        }

        public final void b(int i4) {
            this.f1388j = i4 | this.f1388j;
        }

        public final int c() {
            int i4 = this.g;
            return i4 == -1 ? this.c : i4;
        }

        public final List<Object> d() {
            ArrayList arrayList;
            return ((this.f1388j & 1024) != 0 || (arrayList = this.f1389k) == null || arrayList.size() == 0) ? f1380s : this.f1390l;
        }

        public final boolean e() {
            View view = this.f1381a;
            return (view.getParent() == null || view.getParent() == this.f1395r) ? false : true;
        }

        public final boolean f() {
            return (this.f1388j & 1) != 0;
        }

        public final boolean g() {
            return (this.f1388j & 4) != 0;
        }

        public final boolean h() {
            if ((this.f1388j & 16) == 0) {
                WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
                if (!this.f1381a.hasTransientState()) {
                    return true;
                }
            }
            return false;
        }

        public final boolean i() {
            return (this.f1388j & 8) != 0;
        }

        public final boolean j() {
            return this.f1392n != null;
        }

        public final boolean k() {
            return (this.f1388j & 256) != 0;
        }

        public final void l(int i4, boolean z3) {
            if (this.f1383d == -1) {
                this.f1383d = this.c;
            }
            if (this.g == -1) {
                this.g = this.c;
            }
            if (z3) {
                this.g += i4;
            }
            this.c += i4;
            View view = this.f1381a;
            if (view.getLayoutParams() != null) {
                ((m) view.getLayoutParams()).c = true;
            }
        }

        public final void m() {
            this.f1388j = 0;
            this.c = -1;
            this.f1383d = -1;
            this.f1384e = -1L;
            this.g = -1;
            this.f1391m = 0;
            this.f1386h = null;
            this.f1387i = null;
            ArrayList arrayList = this.f1389k;
            if (arrayList != null) {
                arrayList.clear();
            }
            this.f1388j &= -1025;
            this.f1393p = 0;
            this.f1394q = -1;
            RecyclerView.j(this);
        }

        public final void n(boolean z3) {
            int i4;
            int i5 = this.f1391m;
            int i6 = z3 ? i5 - 1 : i5 + 1;
            this.f1391m = i6;
            if (i6 < 0) {
                this.f1391m = 0;
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                return;
            }
            if (!z3 && i6 == 1) {
                i4 = this.f1388j | 16;
            } else if (!z3 || i6 != 0) {
                return;
            } else {
                i4 = this.f1388j & (-17);
            }
            this.f1388j = i4;
        }

        public final boolean o() {
            return (this.f1388j & 128) != 0;
        }

        public final boolean p() {
            return (this.f1388j & 32) != 0;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder((getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName()) + "{" + Integer.toHexString(hashCode()) + " position=" + this.c + " id=" + this.f1384e + ", oldPos=" + this.f1383d + ", pLpos:" + this.g);
            if (j()) {
                sb.append(" scrap ");
                sb.append(this.o ? "[changeScrap]" : "[attachedScrap]");
            }
            if (g()) {
                sb.append(" invalid");
            }
            if (!f()) {
                sb.append(" unbound");
            }
            boolean z3 = true;
            if ((this.f1388j & 2) != 0) {
                sb.append(" update");
            }
            if (i()) {
                sb.append(" removed");
            }
            if (o()) {
                sb.append(" ignored");
            }
            if (k()) {
                sb.append(" tmpDetached");
            }
            if (!h()) {
                sb.append(" not recyclable(" + this.f1391m + ")");
            }
            if ((this.f1388j & 512) == 0 && !g()) {
                z3 = false;
            }
            if (z3) {
                sb.append(" undefined adapter position");
            }
            if (this.f1381a.getParent() == null) {
                sb.append(" no parent");
            }
            sb.append("}");
            return sb.toString();
        }
    }

    static {
        int i4 = Build.VERSION.SDK_INT;
        f1268v0 = i4 == 19 || i4 == 20;
        f1269w0 = i4 >= 23;
        f1270x0 = i4 >= 21;
        Class<?> cls = Integer.TYPE;
        f1271y0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        z0 = new b();
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 2130903716);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:(1:43)(11:82|(1:84)|45|46|47|(1:49)(1:66)|50|51|52|53|54)|46|47|(0)(0)|50|51|52|53|54) */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x027b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x027e, code lost:
    
        r0 = r4.getConstructor(new java.lang.Class[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0284, code lost:
    
        r15 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0293, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0294, code lost:
    
        r0.initCause(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x02b4, code lost:
    
        throw new java.lang.IllegalStateException(r20.getPositionDescription() + ": Error creating LayoutManager " + r3, r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0247 A[Catch: ClassCastException -> 0x02b5, IllegalAccessException -> 0x02d4, InstantiationException -> 0x02f3, InvocationTargetException -> 0x0310, ClassNotFoundException -> 0x032d, TryCatch #4 {ClassCastException -> 0x02b5, ClassNotFoundException -> 0x032d, IllegalAccessException -> 0x02d4, InstantiationException -> 0x02f3, InvocationTargetException -> 0x0310, blocks: (B:47:0x0241, B:49:0x0247, B:50:0x0254, B:52:0x025f, B:54:0x0285, B:59:0x027e, B:63:0x0294, B:64:0x02b4, B:66:0x0250), top: B:46:0x0241 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0250 A[Catch: ClassCastException -> 0x02b5, IllegalAccessException -> 0x02d4, InstantiationException -> 0x02f3, InvocationTargetException -> 0x0310, ClassNotFoundException -> 0x032d, TryCatch #4 {ClassCastException -> 0x02b5, ClassNotFoundException -> 0x032d, IllegalAccessException -> 0x02d4, InstantiationException -> 0x02f3, InvocationTargetException -> 0x0310, blocks: (B:47:0x0241, B:49:0x0247, B:50:0x0254, B:52:0x025f, B:54:0x0285, B:59:0x027e, B:63:0x0294, B:64:0x02b4, B:66:0x0250), top: B:46:0x0241 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public RecyclerView(android.content.Context r19, android.util.AttributeSet r20, int r21) {
        /*
            Method dump skipped, instructions count: 886
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public static RecyclerView D(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            RecyclerView D = D(viewGroup.getChildAt(i4));
            if (D != null) {
                return D;
            }
        }
        return null;
    }

    public static z I(View view) {
        if (view == null) {
            return null;
        }
        return ((m) view.getLayoutParams()).f1336a;
    }

    private g0.h getScrollingChildHelper() {
        if (this.n0 == null) {
            this.n0 = new g0.h(this);
        }
        return this.n0;
    }

    public static void j(z zVar) {
        WeakReference<RecyclerView> weakReference = zVar.f1382b;
        if (weakReference != null) {
            Object obj = weakReference.get();
            while (true) {
                for (View view = (View) obj; view != null; view = null) {
                    if (view == zVar.f1381a) {
                        return;
                    }
                    obj = view.getParent();
                    if (obj instanceof View) {
                        break;
                    }
                }
                zVar.f1382b = null;
                return;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:?, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View A(android.view.View r3) {
        /*
            r2 = this;
        L0:
            android.view.ViewParent r0 = r3.getParent()
            if (r0 == 0) goto L10
            if (r0 == r2) goto L10
            boolean r1 = r0 instanceof android.view.View
            if (r1 == 0) goto L10
            r3 = r0
            android.view.View r3 = (android.view.View) r3
            goto L0
        L10:
            if (r0 != r2) goto L13
            goto L14
        L13:
            r3 = 0
        L14:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.A(android.view.View):android.view.View");
    }

    public final boolean B(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ArrayList<o> arrayList = this.f1296p;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            o oVar = arrayList.get(i4);
            if (oVar.a(motionEvent) && action != 3) {
                this.f1298q = oVar;
                return true;
            }
        }
        return false;
    }

    public final void C(int[] iArr) {
        int e4 = this.g.e();
        if (e4 == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i4 = Integer.MAX_VALUE;
        int i5 = Integer.MIN_VALUE;
        for (int i6 = 0; i6 < e4; i6++) {
            z I = I(this.g.d(i6));
            if (!I.o()) {
                int c4 = I.c();
                if (c4 < i4) {
                    i4 = c4;
                }
                if (c4 > i5) {
                    i5 = c4;
                }
            }
        }
        iArr[0] = i4;
        iArr[1] = i5;
    }

    public final z E(int i4) {
        z zVar = null;
        if (this.A) {
            return null;
        }
        int h4 = this.g.h();
        for (int i5 = 0; i5 < h4; i5++) {
            z I = I(this.g.g(i5));
            if (I != null && !I.i() && F(I) == i4) {
                if (!this.g.j(I.f1381a)) {
                    return I;
                }
                zVar = I;
            }
        }
        return zVar;
    }

    public final int F(z zVar) {
        if (!((zVar.f1388j & 524) != 0) && zVar.f()) {
            androidx.recyclerview.widget.a aVar = this.f1279f;
            int i4 = zVar.c;
            ArrayList<a.b> arrayList = aVar.f1430b;
            int size = arrayList.size();
            for (int i5 = 0; i5 < size; i5++) {
                a.b bVar = arrayList.get(i5);
                int i6 = bVar.f1433a;
                if (i6 != 1) {
                    if (i6 == 2) {
                        int i7 = bVar.f1434b;
                        if (i7 <= i4) {
                            int i8 = bVar.f1435d;
                            if (i7 + i8 <= i4) {
                                i4 -= i8;
                            }
                        } else {
                            continue;
                        }
                    } else if (i6 == 8) {
                        int i9 = bVar.f1434b;
                        if (i9 == i4) {
                            i4 = bVar.f1435d;
                        } else {
                            if (i9 < i4) {
                                i4--;
                            }
                            if (bVar.f1435d <= i4) {
                                i4++;
                            }
                        }
                    }
                } else if (bVar.f1434b <= i4) {
                    i4 += bVar.f1435d;
                }
            }
            return i4;
        }
        return -1;
    }

    public final long G(z zVar) {
        return this.f1292m.f1310b ? zVar.f1384e : zVar.c;
    }

    public final z H(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return I(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    public final Rect J(View view) {
        m mVar = (m) view.getLayoutParams();
        boolean z3 = mVar.c;
        Rect rect = mVar.f1337b;
        if (!z3) {
            return rect;
        }
        if (this.f1278e0.g && (mVar.b() || mVar.f1336a.g())) {
            return rect;
        }
        rect.set(0, 0, 0, 0);
        ArrayList<k> arrayList = this.o;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            Rect rect2 = this.f1286j;
            rect2.set(0, 0, 0, 0);
            arrayList.get(i4).getClass();
            ((m) view.getLayoutParams()).a();
            rect2.set(0, 0, 0, 0);
            rect.left += rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        mVar.c = false;
        return rect;
    }

    public final boolean K() {
        return this.C > 0;
    }

    public final void L(int i4) {
        if (this.f1294n == null) {
            return;
        }
        setScrollState(2);
        this.f1294n.i0(i4);
        awakenScrollBars();
    }

    public final void M() {
        int h4 = this.g.h();
        for (int i4 = 0; i4 < h4; i4++) {
            ((m) this.g.g(i4).getLayoutParams()).c = true;
        }
        ArrayList<z> arrayList = this.f1275d.c;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            m mVar = (m) arrayList.get(i5).f1381a.getLayoutParams();
            if (mVar != null) {
                mVar.c = true;
            }
        }
    }

    public final void N(int i4, int i5, boolean z3) {
        int i6 = i4 + i5;
        int h4 = this.g.h();
        for (int i7 = 0; i7 < h4; i7++) {
            z I = I(this.g.g(i7));
            if (I != null && !I.o()) {
                int i8 = I.c;
                if (i8 >= i6) {
                    I.l(-i5, z3);
                } else if (i8 >= i4) {
                    I.b(8);
                    I.l(-i5, z3);
                    I.c = i4 - 1;
                }
                this.f1278e0.f1367f = true;
            }
        }
        r rVar = this.f1275d;
        ArrayList<z> arrayList = rVar.c;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                requestLayout();
                return;
            }
            z zVar = arrayList.get(size);
            if (zVar != null) {
                int i9 = zVar.c;
                if (i9 >= i6) {
                    zVar.l(-i5, z3);
                } else if (i9 >= i4) {
                    zVar.b(8);
                    rVar.f(size);
                }
            }
        }
    }

    public final void O() {
        this.C++;
    }

    public final void P(boolean z3) {
        int i4;
        int i5 = this.C - 1;
        this.C = i5;
        if (i5 < 1) {
            this.C = 0;
            if (z3) {
                int i6 = this.f1306y;
                this.f1306y = 0;
                if (i6 != 0) {
                    AccessibilityManager accessibilityManager = this.f1307z;
                    if (accessibilityManager != null && accessibilityManager.isEnabled()) {
                        AccessibilityEvent obtain = AccessibilityEvent.obtain();
                        obtain.setEventType(2048);
                        obtain.setContentChangeTypes(i6);
                        sendAccessibilityEventUnchecked(obtain);
                    }
                }
                ArrayList arrayList = this.f1300r0;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    z zVar = (z) arrayList.get(size);
                    if (zVar.f1381a.getParent() == this && !zVar.o() && (i4 = zVar.f1394q) != -1) {
                        WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
                        zVar.f1381a.setImportantForAccessibility(i4);
                        zVar.f1394q = -1;
                    }
                }
                arrayList.clear();
            }
        }
    }

    public final void Q(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.L) {
            int i4 = actionIndex == 0 ? 1 : 0;
            this.L = motionEvent.getPointerId(i4);
            int x3 = (int) (motionEvent.getX(i4) + 0.5f);
            this.P = x3;
            this.N = x3;
            int y3 = (int) (motionEvent.getY(i4) + 0.5f);
            this.Q = y3;
            this.O = y3;
        }
    }

    public final void R() {
        if (this.f1289k0 || !this.f1299r) {
            return;
        }
        WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
        postOnAnimation(this.s0);
        this.f1289k0 = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x007d, code lost:
    
        if ((r5.J != null && r5.f1294n.u0()) != false) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void S() {
        /*
            r5 = this;
            boolean r0 = r5.A
            if (r0 == 0) goto L19
            androidx.recyclerview.widget.a r0 = r5.f1279f
            java.util.ArrayList<androidx.recyclerview.widget.a$b> r1 = r0.f1430b
            r0.l(r1)
            java.util.ArrayList<androidx.recyclerview.widget.a$b> r1 = r0.c
            r0.l(r1)
            boolean r0 = r5.B
            if (r0 == 0) goto L19
            androidx.recyclerview.widget.RecyclerView$l r0 = r5.f1294n
            r0.S()
        L19:
            androidx.recyclerview.widget.RecyclerView$i r0 = r5.J
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L29
            androidx.recyclerview.widget.RecyclerView$l r0 = r5.f1294n
            boolean r0 = r0.u0()
            if (r0 == 0) goto L29
            r0 = 1
            goto L2a
        L29:
            r0 = 0
        L2a:
            if (r0 == 0) goto L32
            androidx.recyclerview.widget.a r0 = r5.f1279f
            r0.j()
            goto L37
        L32:
            androidx.recyclerview.widget.a r0 = r5.f1279f
            r0.c()
        L37:
            boolean r0 = r5.f1283h0
            if (r0 != 0) goto L42
            boolean r0 = r5.f1285i0
            if (r0 == 0) goto L40
            goto L42
        L40:
            r0 = 0
            goto L43
        L42:
            r0 = 1
        L43:
            boolean r3 = r5.t
            if (r3 == 0) goto L61
            androidx.recyclerview.widget.RecyclerView$i r3 = r5.J
            if (r3 == 0) goto L61
            boolean r3 = r5.A
            if (r3 != 0) goto L57
            if (r0 != 0) goto L57
            androidx.recyclerview.widget.RecyclerView$l r4 = r5.f1294n
            boolean r4 = r4.f1323f
            if (r4 == 0) goto L61
        L57:
            if (r3 == 0) goto L5f
            androidx.recyclerview.widget.RecyclerView$d r3 = r5.f1292m
            boolean r3 = r3.f1310b
            if (r3 == 0) goto L61
        L5f:
            r3 = 1
            goto L62
        L61:
            r3 = 0
        L62:
            androidx.recyclerview.widget.RecyclerView$w r4 = r5.f1278e0
            r4.f1370j = r3
            if (r3 == 0) goto L80
            if (r0 == 0) goto L80
            boolean r0 = r5.A
            if (r0 != 0) goto L80
            androidx.recyclerview.widget.RecyclerView$i r0 = r5.J
            if (r0 == 0) goto L7c
            androidx.recyclerview.widget.RecyclerView$l r0 = r5.f1294n
            boolean r0 = r0.u0()
            if (r0 == 0) goto L7c
            r0 = 1
            goto L7d
        L7c:
            r0 = 0
        L7d:
            if (r0 == 0) goto L80
            goto L81
        L80:
            r1 = 0
        L81:
            r4.f1371k = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.S():void");
    }

    public final void T(boolean z3) {
        this.B = z3 | this.B;
        this.A = true;
        int h4 = this.g.h();
        for (int i4 = 0; i4 < h4; i4++) {
            z I = I(this.g.g(i4));
            if (I != null && !I.o()) {
                I.b(6);
            }
        }
        M();
        r rVar = this.f1275d;
        ArrayList<z> arrayList = rVar.c;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            z zVar = arrayList.get(i5);
            if (zVar != null) {
                zVar.b(6);
                zVar.a(null);
            }
        }
        d dVar = RecyclerView.this.f1292m;
        if (dVar == null || !dVar.f1310b) {
            rVar.e();
        }
    }

    public final void U(z zVar, i.c cVar) {
        int i4 = (zVar.f1388j & (-8193)) | 0;
        zVar.f1388j = i4;
        boolean z3 = this.f1278e0.f1368h;
        c0 c0Var = this.f1282h;
        if (z3) {
            if (((i4 & 2) != 0) && !zVar.i() && !zVar.o()) {
                c0Var.f1452b.f(G(zVar), zVar);
            }
        }
        n.h<z, c0.a> hVar = c0Var.f1451a;
        c0.a orDefault = hVar.getOrDefault(zVar, null);
        if (orDefault == null) {
            orDefault = c0.a.a();
            hVar.put(zVar, orDefault);
        }
        orDefault.f1455b = cVar;
        orDefault.f1454a |= 4;
    }

    public final void V(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.f1286j;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof m) {
            m mVar = (m) layoutParams;
            if (!mVar.c) {
                int i4 = rect.left;
                Rect rect2 = mVar.f1337b;
                rect.left = i4 - rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, rect);
            offsetRectIntoDescendantCoords(view, rect);
        }
        this.f1294n.f0(this, view, this.f1286j, !this.t, view2 == null);
    }

    public final void W() {
        VelocityTracker velocityTracker = this.M;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean z3 = false;
        d0(0);
        EdgeEffect edgeEffect = this.F;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z3 = this.F.isFinished();
        }
        EdgeEffect edgeEffect2 = this.G;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z3 |= this.G.isFinished();
        }
        EdgeEffect edgeEffect3 = this.H;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z3 |= this.H.isFinished();
        }
        EdgeEffect edgeEffect4 = this.I;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            z3 |= this.I.isFinished();
        }
        if (z3) {
            WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
            postInvalidateOnAnimation();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean X(int r19, int r20, android.view.MotionEvent r21) {
        /*
            Method dump skipped, instructions count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.X(int, int, android.view.MotionEvent):boolean");
    }

    public final void Y(int i4, int i5, int[] iArr) {
        z zVar;
        b0();
        O();
        int i6 = c0.b.f1577a;
        Trace.beginSection("RV Scroll");
        w wVar = this.f1278e0;
        z(wVar);
        r rVar = this.f1275d;
        int h02 = i4 != 0 ? this.f1294n.h0(i4, rVar, wVar) : 0;
        int j02 = i5 != 0 ? this.f1294n.j0(i5, rVar, wVar) : 0;
        Trace.endSection();
        int e4 = this.g.e();
        for (int i7 = 0; i7 < e4; i7++) {
            View d4 = this.g.d(i7);
            z H = H(d4);
            if (H != null && (zVar = H.f1387i) != null) {
                int left = d4.getLeft();
                int top = d4.getTop();
                View view = zVar.f1381a;
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
        P(true);
        c0(false);
        if (iArr != null) {
            iArr[0] = h02;
            iArr[1] = j02;
        }
    }

    public final void Z(int i4) {
        v vVar;
        if (this.f1304w) {
            return;
        }
        setScrollState(0);
        y yVar = this.f1273b0;
        RecyclerView.this.removeCallbacks(yVar);
        yVar.f1376e.abortAnimation();
        l lVar = this.f1294n;
        if (lVar != null && (vVar = lVar.f1322e) != null) {
            vVar.d();
        }
        l lVar2 = this.f1294n;
        if (lVar2 == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            lVar2.i0(i4);
            awakenScrollBars();
        }
    }

    public final void a0(int i4, int i5, boolean z3) {
        l lVar = this.f1294n;
        if (lVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f1304w) {
            return;
        }
        if (!lVar.d()) {
            i4 = 0;
        }
        if (!this.f1294n.e()) {
            i5 = 0;
        }
        if (i4 == 0 && i5 == 0) {
            return;
        }
        if (z3) {
            int i6 = i4 != 0 ? 1 : 0;
            if (i5 != 0) {
                i6 |= 2;
            }
            getScrollingChildHelper().h(i6, 1);
        }
        this.f1273b0.b(i4, i5, Integer.MIN_VALUE, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList<View> arrayList, int i4, int i5) {
        l lVar = this.f1294n;
        if (lVar != null) {
            lVar.getClass();
        }
        super.addFocusables(arrayList, i4, i5);
    }

    public final void b0() {
        int i4 = this.f1303u + 1;
        this.f1303u = i4;
        if (i4 != 1 || this.f1304w) {
            return;
        }
        this.v = false;
    }

    public final void c0(boolean z3) {
        if (this.f1303u < 1) {
            this.f1303u = 1;
        }
        if (!z3 && !this.f1304w) {
            this.v = false;
        }
        if (this.f1303u == 1) {
            if (z3 && this.v && !this.f1304w && this.f1294n != null && this.f1292m != null) {
                o();
            }
            if (!this.f1304w) {
                this.v = false;
            }
        }
        this.f1303u--;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof m) && this.f1294n.f((m) layoutParams);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        l lVar = this.f1294n;
        if (lVar != null && lVar.d()) {
            return this.f1294n.j(this.f1278e0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        l lVar = this.f1294n;
        if (lVar != null && lVar.d()) {
            return this.f1294n.k(this.f1278e0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        l lVar = this.f1294n;
        if (lVar != null && lVar.d()) {
            return this.f1294n.l(this.f1278e0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        l lVar = this.f1294n;
        if (lVar != null && lVar.e()) {
            return this.f1294n.m(this.f1278e0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        l lVar = this.f1294n;
        if (lVar != null && lVar.e()) {
            return this.f1294n.n(this.f1278e0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        l lVar = this.f1294n;
        if (lVar != null && lVar.e()) {
            return this.f1294n.o(this.f1278e0);
        }
        return 0;
    }

    public final void d0(int i4) {
        getScrollingChildHelper().i(i4);
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f4, float f5, boolean z3) {
        return getScrollingChildHelper().a(f4, f5, z3);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f4, float f5) {
        return getScrollingChildHelper().b(f4, f5);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i4, int i5, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i4, i5, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i4, int i5, int i6, int i7, int[] iArr) {
        return getScrollingChildHelper().e(i4, i5, i6, i7, iArr, 0, null);
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean z3;
        float f4;
        float f5;
        super.draw(canvas);
        ArrayList<k> arrayList = this.o;
        int size = arrayList.size();
        boolean z4 = false;
        for (int i4 = 0; i4 < size; i4++) {
            arrayList.get(i4).e(canvas);
        }
        EdgeEffect edgeEffect = this.F;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z3 = false;
        } else {
            int save = canvas.save();
            int paddingBottom = this.f1284i ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.F;
            z3 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(save);
        }
        EdgeEffect edgeEffect3 = this.G;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int save2 = canvas.save();
            if (this.f1284i) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.G;
            z3 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(save2);
        }
        EdgeEffect edgeEffect5 = this.H;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int save3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f1284i ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(-paddingTop, -width);
            EdgeEffect edgeEffect6 = this.H;
            z3 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(save3);
        }
        EdgeEffect edgeEffect7 = this.I;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int save4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f1284i) {
                f4 = getPaddingRight() + (-getWidth());
                f5 = getPaddingBottom() + (-getHeight());
            } else {
                f4 = -getWidth();
                f5 = -getHeight();
            }
            canvas.translate(f4, f5);
            EdgeEffect edgeEffect8 = this.I;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z4 = true;
            }
            z3 |= z4;
            canvas.restoreToCount(save4);
        }
        if ((z3 || this.J == null || arrayList.size() <= 0 || !this.J.f()) ? z3 : true) {
            WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j4) {
        return super.drawChild(canvas, view, j4);
    }

    public final void f(z zVar) {
        View view = zVar.f1381a;
        boolean z3 = view.getParent() == this;
        this.f1275d.k(H(view));
        if (zVar.k()) {
            this.g.b(view, -1, view.getLayoutParams(), true);
            return;
        }
        androidx.recyclerview.widget.b bVar = this.g;
        if (!z3) {
            bVar.a(view, -1, true);
            return;
        }
        int indexOfChild = ((androidx.recyclerview.widget.v) bVar.f1440a).f1550a.indexOfChild(view);
        if (indexOfChild >= 0) {
            bVar.f1441b.h(indexOfChild);
            bVar.i(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0197, code lost:
    
        if ((r3 * r1) > 0) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0161, code lost:
    
        if (r6 > 0) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x017f, code lost:
    
        if (r3 > 0) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0182, code lost:
    
        if (r6 < 0) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0185, code lost:
    
        if (r3 < 0) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x018e, code lost:
    
        if ((r3 * r1) < 0) goto L135;
     */
    /* JADX WARN: Removed duplicated region for block: B:116:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0079  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View focusSearch(android.view.View r14, int r15) {
        /*
            Method dump skipped, instructions count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.focusSearch(android.view.View, int):android.view.View");
    }

    public final void g(k kVar) {
        l lVar = this.f1294n;
        if (lVar != null) {
            lVar.c("Cannot add item decoration during a scroll  or layout");
        }
        ArrayList<k> arrayList = this.o;
        if (arrayList.isEmpty()) {
            setWillNotDraw(false);
        }
        arrayList.add(kVar);
        M();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        l lVar = this.f1294n;
        if (lVar != null) {
            return lVar.r();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + y());
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        l lVar = this.f1294n;
        if (lVar != null) {
            return lVar.s(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + y());
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        l lVar = this.f1294n;
        if (lVar != null) {
            return lVar.t(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + y());
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public d getAdapter() {
        return this.f1292m;
    }

    @Override // android.view.View
    public int getBaseline() {
        l lVar = this.f1294n;
        if (lVar == null) {
            return super.getBaseline();
        }
        lVar.getClass();
        return -1;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i4, int i5) {
        return super.getChildDrawingOrder(i4, i5);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f1284i;
    }

    public androidx.recyclerview.widget.x getCompatAccessibilityDelegate() {
        return this.f1291l0;
    }

    public h getEdgeEffectFactory() {
        return this.E;
    }

    public i getItemAnimator() {
        return this.J;
    }

    public int getItemDecorationCount() {
        return this.o.size();
    }

    public l getLayoutManager() {
        return this.f1294n;
    }

    public int getMaxFlingVelocity() {
        return this.U;
    }

    public int getMinFlingVelocity() {
        return this.T;
    }

    public long getNanoTime() {
        if (f1270x0) {
            return System.nanoTime();
        }
        return 0L;
    }

    public n getOnFlingListener() {
        return this.S;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f1272a0;
    }

    public q getRecycledViewPool() {
        return this.f1275d.c();
    }

    public int getScrollState() {
        return this.K;
    }

    public final void h(p pVar) {
        if (this.f1281g0 == null) {
            this.f1281g0 = new ArrayList();
        }
        this.f1281g0.add(pVar);
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().f(0) != null;
    }

    public final void i(String str) {
        if (K()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + y());
        }
        if (this.D > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + y()));
        }
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return this.f1299r;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.f1304w;
    }

    @Override // android.view.View, g0.g
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().f2523d;
    }

    public final void k() {
        int h4 = this.g.h();
        for (int i4 = 0; i4 < h4; i4++) {
            z I = I(this.g.g(i4));
            if (!I.o()) {
                I.f1383d = -1;
                I.g = -1;
            }
        }
        r rVar = this.f1275d;
        ArrayList<z> arrayList = rVar.c;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            z zVar = arrayList.get(i5);
            zVar.f1383d = -1;
            zVar.g = -1;
        }
        ArrayList<z> arrayList2 = rVar.f1344a;
        int size2 = arrayList2.size();
        for (int i6 = 0; i6 < size2; i6++) {
            z zVar2 = arrayList2.get(i6);
            zVar2.f1383d = -1;
            zVar2.g = -1;
        }
        ArrayList<z> arrayList3 = rVar.f1345b;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i7 = 0; i7 < size3; i7++) {
                z zVar3 = rVar.f1345b.get(i7);
                zVar3.f1383d = -1;
                zVar3.g = -1;
            }
        }
    }

    public final void l(int i4, int i5) {
        boolean z3;
        EdgeEffect edgeEffect = this.F;
        if (edgeEffect == null || edgeEffect.isFinished() || i4 <= 0) {
            z3 = false;
        } else {
            this.F.onRelease();
            z3 = this.F.isFinished();
        }
        EdgeEffect edgeEffect2 = this.H;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i4 < 0) {
            this.H.onRelease();
            z3 |= this.H.isFinished();
        }
        EdgeEffect edgeEffect3 = this.G;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i5 > 0) {
            this.G.onRelease();
            z3 |= this.G.isFinished();
        }
        EdgeEffect edgeEffect4 = this.I;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i5 < 0) {
            this.I.onRelease();
            z3 |= this.I.isFinished();
        }
        if (z3) {
            WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
            postInvalidateOnAnimation();
        }
    }

    public final void m() {
        if (!this.t || this.A) {
            int i4 = c0.b.f1577a;
            Trace.beginSection("RV FullInvalidate");
            o();
            Trace.endSection();
            return;
        }
        if (this.f1279f.g()) {
            this.f1279f.getClass();
            if (this.f1279f.g()) {
                int i5 = c0.b.f1577a;
                Trace.beginSection("RV FullInvalidate");
                o();
                Trace.endSection();
            }
        }
    }

    public final void n(int i4, int i5) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
        setMeasuredDimension(l.g(i4, paddingRight, getMinimumWidth()), l.g(i5, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x0230, code lost:
    
        if (r15.J.a(r10, r10, r5, r6) != false) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0256, code lost:
    
        r15.R();
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0254, code lost:
    
        if (r5 != false) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x03ae, code lost:
    
        if (r18.g.j(getFocusedChild()) == false) goto L246;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x0405, code lost:
    
        if (r5.hasFocusable() != false) goto L212;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0412  */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [androidx.recyclerview.widget.RecyclerView$z] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o() {
        /*
            Method dump skipped, instructions count: 1133
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.o():void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x004d, code lost:
    
        if (r1 >= 30.0f) goto L22;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onAttachedToWindow() {
        /*
            r5 = this;
            super.onAttachedToWindow()
            r0 = 0
            r5.C = r0
            r1 = 1
            r5.f1299r = r1
            boolean r2 = r5.t
            if (r2 == 0) goto L15
            boolean r2 = r5.isLayoutRequested()
            if (r2 != 0) goto L15
            r2 = 1
            goto L16
        L15:
            r2 = 0
        L16:
            r5.t = r2
            androidx.recyclerview.widget.RecyclerView$l r2 = r5.f1294n
            if (r2 == 0) goto L1e
            r2.g = r1
        L1e:
            r5.f1289k0 = r0
            boolean r0 = androidx.recyclerview.widget.RecyclerView.f1270x0
            if (r0 == 0) goto L65
            java.lang.ThreadLocal<androidx.recyclerview.widget.m> r0 = androidx.recyclerview.widget.m.g
            java.lang.Object r1 = r0.get()
            androidx.recyclerview.widget.m r1 = (androidx.recyclerview.widget.m) r1
            r5.f1274c0 = r1
            if (r1 != 0) goto L5e
            androidx.recyclerview.widget.m r1 = new androidx.recyclerview.widget.m
            r1.<init>()
            r5.f1274c0 = r1
            java.util.WeakHashMap<android.view.View, java.lang.String> r1 = g0.s.f2530a
            android.view.Display r1 = r5.getDisplay()
            boolean r2 = r5.isInEditMode()
            if (r2 != 0) goto L50
            if (r1 == 0) goto L50
            float r1 = r1.getRefreshRate()
            r2 = 1106247680(0x41f00000, float:30.0)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 < 0) goto L50
            goto L52
        L50:
            r1 = 1114636288(0x42700000, float:60.0)
        L52:
            androidx.recyclerview.widget.m r2 = r5.f1274c0
            r3 = 1315859240(0x4e6e6b28, float:1.0E9)
            float r3 = r3 / r1
            long r3 = (long) r3
            r2.f1522e = r3
            r0.set(r2)
        L5e:
            androidx.recyclerview.widget.m r0 = r5.f1274c0
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView> r0 = r0.c
            r0.add(r5)
        L65:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onAttachedToWindow():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        androidx.recyclerview.widget.m mVar;
        v vVar;
        super.onDetachedFromWindow();
        i iVar = this.J;
        if (iVar != null) {
            iVar.e();
        }
        setScrollState(0);
        y yVar = this.f1273b0;
        RecyclerView.this.removeCallbacks(yVar);
        yVar.f1376e.abortAnimation();
        l lVar = this.f1294n;
        if (lVar != null && (vVar = lVar.f1322e) != null) {
            vVar.d();
        }
        this.f1299r = false;
        l lVar2 = this.f1294n;
        if (lVar2 != null) {
            lVar2.g = false;
            lVar2.M(this);
        }
        this.f1300r0.clear();
        removeCallbacks(this.s0);
        this.f1282h.getClass();
        while (c0.a.f1453d.a() != null) {
        }
        if (!f1270x0 || (mVar = this.f1274c0) == null) {
            return;
        }
        mVar.c.remove(this);
        this.f1274c0 = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList<k> arrayList = this.o;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            arrayList.get(i4).d(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0066  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onGenericMotionEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            androidx.recyclerview.widget.RecyclerView$l r0 = r5.f1294n
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            boolean r0 = r5.f1304w
            if (r0 == 0) goto Lb
            return r1
        Lb:
            int r0 = r6.getAction()
            r2 = 8
            if (r0 != r2) goto L77
            int r0 = r6.getSource()
            r0 = r0 & 2
            r2 = 0
            if (r0 == 0) goto L3c
            androidx.recyclerview.widget.RecyclerView$l r0 = r5.f1294n
            boolean r0 = r0.e()
            if (r0 == 0) goto L2c
            r0 = 9
            float r0 = r6.getAxisValue(r0)
            float r0 = -r0
            goto L2d
        L2c:
            r0 = 0
        L2d:
            androidx.recyclerview.widget.RecyclerView$l r3 = r5.f1294n
            boolean r3 = r3.d()
            if (r3 == 0) goto L61
            r3 = 10
            float r3 = r6.getAxisValue(r3)
            goto L62
        L3c:
            int r0 = r6.getSource()
            r3 = 4194304(0x400000, float:5.877472E-39)
            r0 = r0 & r3
            if (r0 == 0) goto L60
            r0 = 26
            float r0 = r6.getAxisValue(r0)
            androidx.recyclerview.widget.RecyclerView$l r3 = r5.f1294n
            boolean r3 = r3.e()
            if (r3 == 0) goto L55
            float r0 = -r0
            goto L61
        L55:
            androidx.recyclerview.widget.RecyclerView$l r3 = r5.f1294n
            boolean r3 = r3.d()
            if (r3 == 0) goto L60
            r3 = r0
            r0 = 0
            goto L62
        L60:
            r0 = 0
        L61:
            r3 = 0
        L62:
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L6a
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 == 0) goto L77
        L6a:
            float r2 = r5.V
            float r3 = r3 * r2
            int r2 = (int) r3
            float r3 = r5.W
            float r0 = r0 * r3
            int r0 = (int) r0
            r5.X(r2, r0, r6)
        L77:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z3;
        if (this.f1304w) {
            return false;
        }
        this.f1298q = null;
        if (B(motionEvent)) {
            W();
            setScrollState(0);
            return true;
        }
        l lVar = this.f1294n;
        if (lVar == null) {
            return false;
        }
        boolean d4 = lVar.d();
        boolean e4 = this.f1294n.e();
        if (this.M == null) {
            this.M = VelocityTracker.obtain();
        }
        this.M.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.f1305x) {
                this.f1305x = false;
            }
            this.L = motionEvent.getPointerId(0);
            int x3 = (int) (motionEvent.getX() + 0.5f);
            this.P = x3;
            this.N = x3;
            int y3 = (int) (motionEvent.getY() + 0.5f);
            this.Q = y3;
            this.O = y3;
            if (this.K == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                d0(1);
            }
            int[] iArr = this.f1297p0;
            iArr[1] = 0;
            iArr[0] = 0;
            int i4 = d4;
            if (e4) {
                i4 = (d4 ? 1 : 0) | 2;
            }
            getScrollingChildHelper().h(i4, 0);
        } else if (actionMasked == 1) {
            this.M.clear();
            d0(0);
        } else if (actionMasked == 2) {
            int findPointerIndex = motionEvent.findPointerIndex(this.L);
            if (findPointerIndex < 0) {
                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.L + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x4 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
            int y4 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
            if (this.K != 1) {
                int i5 = x4 - this.N;
                int i6 = y4 - this.O;
                if (d4 == 0 || Math.abs(i5) <= this.R) {
                    z3 = false;
                } else {
                    this.P = x4;
                    z3 = true;
                }
                if (e4 && Math.abs(i6) > this.R) {
                    this.Q = y4;
                    z3 = true;
                }
                if (z3) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            W();
            setScrollState(0);
        } else if (actionMasked == 5) {
            this.L = motionEvent.getPointerId(actionIndex);
            int x5 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.P = x5;
            this.N = x5;
            int y5 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.Q = y5;
            this.O = y5;
        } else if (actionMasked == 6) {
            Q(motionEvent);
        }
        return this.K == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i4, int i5, int i6, int i7) {
        int i8 = c0.b.f1577a;
        Trace.beginSection("RV OnLayout");
        o();
        Trace.endSection();
        this.t = true;
    }

    @Override // android.view.View
    public final void onMeasure(int i4, int i5) {
        l lVar = this.f1294n;
        if (lVar == null) {
            n(i4, i5);
            return;
        }
        boolean H = lVar.H();
        boolean z3 = false;
        w wVar = this.f1278e0;
        if (!H) {
            if (this.f1301s) {
                this.f1294n.f1320b.n(i4, i5);
                return;
            }
            if (wVar.f1371k) {
                setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
                return;
            }
            d dVar = this.f1292m;
            if (dVar != null) {
                wVar.f1366e = dVar.a();
            } else {
                wVar.f1366e = 0;
            }
            b0();
            this.f1294n.f1320b.n(i4, i5);
            c0(false);
            wVar.g = false;
            return;
        }
        int mode = View.MeasureSpec.getMode(i4);
        int mode2 = View.MeasureSpec.getMode(i5);
        this.f1294n.f1320b.n(i4, i5);
        if (mode == 1073741824 && mode2 == 1073741824) {
            z3 = true;
        }
        if (z3 || this.f1292m == null) {
            return;
        }
        if (wVar.f1365d == 1) {
            p();
        }
        this.f1294n.l0(i4, i5);
        wVar.f1369i = true;
        q();
        this.f1294n.n0(i4, i5);
        if (this.f1294n.q0()) {
            this.f1294n.l0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
            wVar.f1369i = true;
            q();
            this.f1294n.n0(i4, i5);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i4, Rect rect) {
        if (K()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i4, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof u)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        u uVar = (u) parcelable;
        this.f1277e = uVar;
        super.onRestoreInstanceState(uVar.c);
        l lVar = this.f1294n;
        if (lVar == null || (parcelable2 = this.f1277e.f1351e) == null) {
            return;
        }
        lVar.Y(parcelable2);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        u uVar = new u(super.onSaveInstanceState());
        u uVar2 = this.f1277e;
        if (uVar2 != null) {
            uVar.f1351e = uVar2.f1351e;
        } else {
            l lVar = this.f1294n;
            uVar.f1351e = lVar != null ? lVar.Z() : null;
        }
        return uVar;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i4, int i5, int i6, int i7) {
        super.onSizeChanged(i4, i5, i6, i7);
        if (i4 == i6 && i5 == i7) {
            return;
        }
        this.I = null;
        this.G = null;
        this.H = null;
        this.F = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x03ab, code lost:
    
        if (r8 != false) goto L251;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x0332, code lost:
    
        if (r0 < r8) goto L228;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0111  */
    /* JADX WARN: Type inference failed for: r7v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v6 */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r25) {
        /*
            Method dump skipped, instructions count: 1014
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:121:? A[LOOP:4: B:112:0x007b->B:121:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p() {
        /*
            Method dump skipped, instructions count: 489
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.p():void");
    }

    public final void q() {
        b0();
        O();
        w wVar = this.f1278e0;
        wVar.a(6);
        this.f1279f.c();
        wVar.f1366e = this.f1292m.a();
        wVar.c = 0;
        wVar.g = false;
        this.f1294n.W(this.f1275d, wVar);
        wVar.f1367f = false;
        this.f1277e = null;
        wVar.f1370j = wVar.f1370j && this.J != null;
        wVar.f1365d = 4;
        P(true);
        c0(false);
    }

    public final boolean r(int i4, int i5, int[] iArr, int[] iArr2, int i6) {
        return getScrollingChildHelper().c(i4, i5, iArr, iArr2, i6);
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z3) {
        z I = I(view);
        if (I != null) {
            if (I.k()) {
                I.f1388j &= -257;
            } else if (!I.o()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + I + y());
            }
        }
        view.clearAnimation();
        I(view);
        super.removeDetachedView(view, z3);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        v vVar = this.f1294n.f1322e;
        boolean z3 = true;
        if (!(vVar != null && vVar.f1355e) && !K()) {
            z3 = false;
        }
        if (!z3 && view2 != null) {
            V(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z3) {
        return this.f1294n.f0(this, view, rect, z3, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z3) {
        ArrayList<o> arrayList = this.f1296p;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            arrayList.get(i4).b();
        }
        super.requestDisallowInterceptTouchEvent(z3);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f1303u != 0 || this.f1304w) {
            this.v = true;
        } else {
            super.requestLayout();
        }
    }

    public final void s(int i4, int i5, int i6, int i7, int[] iArr, int i8, int[] iArr2) {
        getScrollingChildHelper().e(i4, i5, i6, i7, iArr, i8, iArr2);
    }

    @Override // android.view.View
    public final void scrollBy(int i4, int i5) {
        l lVar = this.f1294n;
        if (lVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f1304w) {
            return;
        }
        boolean d4 = lVar.d();
        boolean e4 = this.f1294n.e();
        if (d4 || e4) {
            if (!d4) {
                i4 = 0;
            }
            if (!e4) {
                i5 = 0;
            }
            X(i4, i5, null);
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i4, int i5) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (K()) {
            int contentChangeTypes = accessibilityEvent != null ? accessibilityEvent.getContentChangeTypes() : 0;
            this.f1306y |= contentChangeTypes != 0 ? contentChangeTypes : 0;
            r1 = 1;
        }
        if (r1 != 0) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(androidx.recyclerview.widget.x xVar) {
        this.f1291l0 = xVar;
        g0.s.r(this, xVar);
    }

    public void setAdapter(d dVar) {
        setLayoutFrozen(false);
        d dVar2 = this.f1292m;
        t tVar = this.c;
        if (dVar2 != null) {
            dVar2.f1309a.unregisterObserver(tVar);
            this.f1292m.getClass();
        }
        i iVar = this.J;
        if (iVar != null) {
            iVar.e();
        }
        l lVar = this.f1294n;
        r rVar = this.f1275d;
        if (lVar != null) {
            lVar.b0(rVar);
            this.f1294n.c0(rVar);
        }
        rVar.f1344a.clear();
        rVar.e();
        androidx.recyclerview.widget.a aVar = this.f1279f;
        aVar.l(aVar.f1430b);
        aVar.l(aVar.c);
        d dVar3 = this.f1292m;
        this.f1292m = dVar;
        if (dVar != null) {
            dVar.f1309a.registerObserver(tVar);
        }
        d dVar4 = this.f1292m;
        rVar.f1344a.clear();
        rVar.e();
        q c4 = rVar.c();
        if (dVar3 != null) {
            c4.f1340b--;
        }
        if (c4.f1340b == 0) {
            int i4 = 0;
            while (true) {
                SparseArray<q.a> sparseArray = c4.f1339a;
                if (i4 >= sparseArray.size()) {
                    break;
                }
                sparseArray.valueAt(i4).f1341a.clear();
                i4++;
            }
        }
        if (dVar4 != null) {
            c4.f1340b++;
        }
        this.f1278e0.f1367f = true;
        T(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(g gVar) {
        if (gVar == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z3) {
        if (z3 != this.f1284i) {
            this.I = null;
            this.G = null;
            this.H = null;
            this.F = null;
        }
        this.f1284i = z3;
        super.setClipToPadding(z3);
        if (this.t) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(h hVar) {
        hVar.getClass();
        this.E = hVar;
        this.I = null;
        this.G = null;
        this.H = null;
        this.F = null;
    }

    public void setHasFixedSize(boolean z3) {
        this.f1301s = z3;
    }

    public void setItemAnimator(i iVar) {
        i iVar2 = this.J;
        if (iVar2 != null) {
            iVar2.e();
            this.J.f1311a = null;
        }
        this.J = iVar;
        if (iVar != null) {
            iVar.f1311a = this.f1287j0;
        }
    }

    public void setItemViewCacheSize(int i4) {
        r rVar = this.f1275d;
        rVar.f1347e = i4;
        rVar.l();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z3) {
        suppressLayout(z3);
    }

    public void setLayoutManager(l lVar) {
        b.InterfaceC0013b interfaceC0013b;
        RecyclerView recyclerView;
        v vVar;
        if (lVar == this.f1294n) {
            return;
        }
        int i4 = 0;
        setScrollState(0);
        y yVar = this.f1273b0;
        RecyclerView.this.removeCallbacks(yVar);
        yVar.f1376e.abortAnimation();
        l lVar2 = this.f1294n;
        if (lVar2 != null && (vVar = lVar2.f1322e) != null) {
            vVar.d();
        }
        l lVar3 = this.f1294n;
        r rVar = this.f1275d;
        if (lVar3 != null) {
            i iVar = this.J;
            if (iVar != null) {
                iVar.e();
            }
            this.f1294n.b0(rVar);
            this.f1294n.c0(rVar);
            rVar.f1344a.clear();
            rVar.e();
            if (this.f1299r) {
                l lVar4 = this.f1294n;
                lVar4.g = false;
                lVar4.M(this);
            }
            this.f1294n.o0(null);
            this.f1294n = null;
        } else {
            rVar.f1344a.clear();
            rVar.e();
        }
        androidx.recyclerview.widget.b bVar = this.g;
        bVar.f1441b.g();
        ArrayList arrayList = bVar.c;
        int size = arrayList.size();
        while (true) {
            size--;
            interfaceC0013b = bVar.f1440a;
            if (size < 0) {
                break;
            }
            View view = (View) arrayList.get(size);
            androidx.recyclerview.widget.v vVar2 = (androidx.recyclerview.widget.v) interfaceC0013b;
            vVar2.getClass();
            z I = I(view);
            if (I != null) {
                int i5 = I.f1393p;
                RecyclerView recyclerView2 = vVar2.f1550a;
                if (recyclerView2.K()) {
                    I.f1394q = i5;
                    recyclerView2.f1300r0.add(I);
                } else {
                    WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
                    I.f1381a.setImportantForAccessibility(i5);
                }
                I.f1393p = 0;
            }
            arrayList.remove(size);
        }
        androidx.recyclerview.widget.v vVar3 = (androidx.recyclerview.widget.v) interfaceC0013b;
        int a4 = vVar3.a();
        while (true) {
            recyclerView = vVar3.f1550a;
            if (i4 >= a4) {
                break;
            }
            View childAt = recyclerView.getChildAt(i4);
            recyclerView.getClass();
            I(childAt);
            d dVar = recyclerView.f1292m;
            childAt.clearAnimation();
            i4++;
        }
        recyclerView.removeAllViews();
        this.f1294n = lVar;
        if (lVar != null) {
            if (lVar.f1320b != null) {
                throw new IllegalArgumentException("LayoutManager " + lVar + " is already attached to a RecyclerView:" + lVar.f1320b.y());
            }
            lVar.o0(this);
            if (this.f1299r) {
                this.f1294n.g = true;
            }
        }
        rVar.l();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z3) {
        getScrollingChildHelper().g(z3);
    }

    public void setOnFlingListener(n nVar) {
        this.S = nVar;
    }

    @Deprecated
    public void setOnScrollListener(p pVar) {
        this.f1280f0 = pVar;
    }

    public void setPreserveFocusAfterLayout(boolean z3) {
        this.f1272a0 = z3;
    }

    public void setRecycledViewPool(q qVar) {
        r rVar = this.f1275d;
        if (rVar.g != null) {
            r1.f1340b--;
        }
        rVar.g = qVar;
        if (qVar == null || RecyclerView.this.getAdapter() == null) {
            return;
        }
        rVar.g.f1340b++;
    }

    public void setRecyclerListener(s sVar) {
    }

    public void setScrollState(int i4) {
        v vVar;
        if (i4 == this.K) {
            return;
        }
        this.K = i4;
        if (i4 != 2) {
            y yVar = this.f1273b0;
            RecyclerView.this.removeCallbacks(yVar);
            yVar.f1376e.abortAnimation();
            l lVar = this.f1294n;
            if (lVar != null && (vVar = lVar.f1322e) != null) {
                vVar.d();
            }
        }
        l lVar2 = this.f1294n;
        if (lVar2 != null) {
            lVar2.a0(i4);
        }
        p pVar = this.f1280f0;
        if (pVar != null) {
            pVar.a(this, i4);
        }
        ArrayList arrayList = this.f1281g0;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            } else {
                ((p) this.f1281g0.get(size)).a(this, i4);
            }
        }
    }

    public void setScrollingTouchSlop(int i4) {
        int scaledTouchSlop;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i4 != 0) {
            if (i4 == 1) {
                scaledTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
                this.R = scaledTouchSlop;
            } else {
                Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i4 + "; using default value");
            }
        }
        scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.R = scaledTouchSlop;
    }

    public void setViewCacheExtension(x xVar) {
        this.f1275d.getClass();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i4) {
        return getScrollingChildHelper().h(i4, 0);
    }

    @Override // android.view.View, g0.g
    public final void stopNestedScroll() {
        getScrollingChildHelper().i(0);
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z3) {
        v vVar;
        if (z3 != this.f1304w) {
            i("Do not suppressLayout in layout or scroll");
            if (!z3) {
                this.f1304w = false;
                if (this.v && this.f1294n != null && this.f1292m != null) {
                    requestLayout();
                }
                this.v = false;
                return;
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
            this.f1304w = true;
            this.f1305x = true;
            setScrollState(0);
            y yVar = this.f1273b0;
            RecyclerView.this.removeCallbacks(yVar);
            yVar.f1376e.abortAnimation();
            l lVar = this.f1294n;
            if (lVar == null || (vVar = lVar.f1322e) == null) {
                return;
            }
            vVar.d();
        }
    }

    public final void t(int i4, int i5) {
        this.D++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i4, scrollY - i5);
        p pVar = this.f1280f0;
        if (pVar != null) {
            pVar.b(this, i4, i5);
        }
        ArrayList arrayList = this.f1281g0;
        if (arrayList != null) {
            int size = arrayList.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                } else {
                    ((p) this.f1281g0.get(size)).b(this, i4, i5);
                }
            }
        }
        this.D--;
    }

    public final void u() {
        int measuredWidth;
        int measuredHeight;
        if (this.I != null) {
            return;
        }
        this.E.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.I = edgeEffect;
        if (this.f1284i) {
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        } else {
            measuredWidth = getMeasuredWidth();
            measuredHeight = getMeasuredHeight();
        }
        edgeEffect.setSize(measuredWidth, measuredHeight);
    }

    public final void v() {
        int measuredHeight;
        int measuredWidth;
        if (this.F != null) {
            return;
        }
        this.E.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.F = edgeEffect;
        if (this.f1284i) {
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        } else {
            measuredHeight = getMeasuredHeight();
            measuredWidth = getMeasuredWidth();
        }
        edgeEffect.setSize(measuredHeight, measuredWidth);
    }

    public final void w() {
        int measuredHeight;
        int measuredWidth;
        if (this.H != null) {
            return;
        }
        this.E.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.H = edgeEffect;
        if (this.f1284i) {
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        } else {
            measuredHeight = getMeasuredHeight();
            measuredWidth = getMeasuredWidth();
        }
        edgeEffect.setSize(measuredHeight, measuredWidth);
    }

    public final void x() {
        int measuredWidth;
        int measuredHeight;
        if (this.G != null) {
            return;
        }
        this.E.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.G = edgeEffect;
        if (this.f1284i) {
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        } else {
            measuredWidth = getMeasuredWidth();
            measuredHeight = getMeasuredHeight();
        }
        edgeEffect.setSize(measuredWidth, measuredHeight);
    }

    public final String y() {
        return " " + super.toString() + ", adapter:" + this.f1292m + ", layout:" + this.f1294n + ", context:" + getContext();
    }

    public final void z(w wVar) {
        if (getScrollState() != 2) {
            wVar.getClass();
            return;
        }
        OverScroller overScroller = this.f1273b0.f1376e;
        overScroller.getFinalX();
        overScroller.getCurrX();
        wVar.getClass();
        overScroller.getFinalY();
        overScroller.getCurrY();
    }
}
