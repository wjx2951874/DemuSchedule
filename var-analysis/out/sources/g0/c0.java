package g0;

import android.annotation.SuppressLint;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import g0.s;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class c0 {

    /* renamed from: b, reason: collision with root package name */
    public static final c0 f2486b;

    /* renamed from: a, reason: collision with root package name */
    public final k f2487a;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public static final Field f2488a;

        /* renamed from: b, reason: collision with root package name */
        public static final Field f2489b;
        public static final Field c;

        /* renamed from: d, reason: collision with root package name */
        public static final boolean f2490d;

        static {
            try {
                Field declaredField = View.class.getDeclaredField("mAttachInfo");
                f2488a = declaredField;
                declaredField.setAccessible(true);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                Field declaredField2 = cls.getDeclaredField("mStableInsets");
                f2489b = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = cls.getDeclaredField("mContentInsets");
                c = declaredField3;
                declaredField3.setAccessible(true);
                f2490d = true;
            } catch (ReflectiveOperationException e4) {
                Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e4.getMessage(), e4);
            }
        }
    }

    public static class b extends e {

        /* renamed from: d, reason: collision with root package name */
        public static Field f2491d = null;

        /* renamed from: e, reason: collision with root package name */
        public static boolean f2492e = false;

        /* renamed from: f, reason: collision with root package name */
        public static Constructor<WindowInsets> f2493f = null;
        public static boolean g = false;

        /* renamed from: b, reason: collision with root package name */
        public WindowInsets f2494b;
        public z.b c;

        public b() {
            this.f2494b = e();
        }

        public b(c0 c0Var) {
            this.f2494b = c0Var.f();
        }

        private static WindowInsets e() {
            if (!f2492e) {
                try {
                    f2491d = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e4) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e4);
                }
                f2492e = true;
            }
            Field field = f2491d;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException e5) {
                    Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e5);
                }
            }
            if (!g) {
                try {
                    f2493f = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e6) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e6);
                }
                g = true;
            }
            Constructor<WindowInsets> constructor = f2493f;
            if (constructor != null) {
                try {
                    return constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException e7) {
                    Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e7);
                }
            }
            return null;
        }

        @Override // g0.c0.e
        public c0 b() {
            a();
            c0 g4 = c0.g(null, this.f2494b);
            k kVar = g4.f2487a;
            kVar.o(null);
            kVar.q(this.c);
            return g4;
        }

        @Override // g0.c0.e
        public void c(z.b bVar) {
            this.c = bVar;
        }

        @Override // g0.c0.e
        public void d(z.b bVar) {
            WindowInsets replaceSystemWindowInsets;
            WindowInsets windowInsets = this.f2494b;
            if (windowInsets != null) {
                replaceSystemWindowInsets = windowInsets.replaceSystemWindowInsets(bVar.f3924a, bVar.f3925b, bVar.c, bVar.f3926d);
                this.f2494b = replaceSystemWindowInsets;
            }
        }
    }

    public static class c extends e {

        /* renamed from: b, reason: collision with root package name */
        public final WindowInsets.Builder f2495b;

        public c() {
            this.f2495b = new WindowInsets.Builder();
        }

        public c(c0 c0Var) {
            WindowInsets f4 = c0Var.f();
            this.f2495b = f4 != null ? new WindowInsets.Builder(f4) : new WindowInsets.Builder();
        }

        @Override // g0.c0.e
        public c0 b() {
            WindowInsets build;
            a();
            build = this.f2495b.build();
            c0 g = c0.g(null, build);
            g.f2487a.o(null);
            return g;
        }

        @Override // g0.c0.e
        public void c(z.b bVar) {
            this.f2495b.setStableInsets(bVar.c());
        }

        @Override // g0.c0.e
        public void d(z.b bVar) {
            this.f2495b.setSystemWindowInsets(bVar.c());
        }
    }

    public static class d extends c {
        public d() {
        }

        public d(c0 c0Var) {
            super(c0Var);
        }
    }

    public static class e {

        /* renamed from: a, reason: collision with root package name */
        public final c0 f2496a;

        public e() {
            this(new c0());
        }

        public e(c0 c0Var) {
            this.f2496a = c0Var;
        }

        public final void a() {
        }

        public c0 b() {
            a();
            return this.f2496a;
        }

        public void c(z.b bVar) {
        }

        public void d(z.b bVar) {
        }
    }

    public static class f extends k {

        /* renamed from: h, reason: collision with root package name */
        public static boolean f2497h = false;

        /* renamed from: i, reason: collision with root package name */
        public static Method f2498i;

        /* renamed from: j, reason: collision with root package name */
        public static Class<?> f2499j;

        /* renamed from: k, reason: collision with root package name */
        public static Class<?> f2500k;

        /* renamed from: l, reason: collision with root package name */
        public static Field f2501l;

        /* renamed from: m, reason: collision with root package name */
        public static Field f2502m;
        public final WindowInsets c;

        /* renamed from: d, reason: collision with root package name */
        public z.b[] f2503d;

        /* renamed from: e, reason: collision with root package name */
        public z.b f2504e;

        /* renamed from: f, reason: collision with root package name */
        public c0 f2505f;
        public z.b g;

        public f(c0 c0Var, WindowInsets windowInsets) {
            super(c0Var);
            this.f2504e = null;
            this.c = windowInsets;
        }

        @SuppressLint({"WrongConstant"})
        private z.b r(int i4, boolean z3) {
            z.b bVar = z.b.f3923e;
            for (int i5 = 1; i5 <= 256; i5 <<= 1) {
                if ((i4 & i5) != 0) {
                    z.b s3 = s(i5, z3);
                    bVar = z.b.a(Math.max(bVar.f3924a, s3.f3924a), Math.max(bVar.f3925b, s3.f3925b), Math.max(bVar.c, s3.c), Math.max(bVar.f3926d, s3.f3926d));
                }
            }
            return bVar;
        }

        private z.b t() {
            c0 c0Var = this.f2505f;
            return c0Var != null ? c0Var.f2487a.h() : z.b.f3923e;
        }

        private z.b u(View view) {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!f2497h) {
                v();
            }
            Method method = f2498i;
            if (method != null && f2500k != null && f2501l != null) {
                try {
                    Object invoke = method.invoke(view, new Object[0]);
                    if (invoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) f2501l.get(f2502m.get(invoke));
                    if (rect != null) {
                        return z.b.a(rect.left, rect.top, rect.right, rect.bottom);
                    }
                    return null;
                } catch (ReflectiveOperationException e4) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e4.getMessage(), e4);
                }
            }
            return null;
        }

        @SuppressLint({"PrivateApi"})
        private static void v() {
            try {
                f2498i = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
                f2499j = Class.forName("android.view.ViewRootImpl");
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                f2500k = cls;
                f2501l = cls.getDeclaredField("mVisibleInsets");
                f2502m = f2499j.getDeclaredField("mAttachInfo");
                f2501l.setAccessible(true);
                f2502m.setAccessible(true);
            } catch (ReflectiveOperationException e4) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e4.getMessage(), e4);
            }
            f2497h = true;
        }

        @Override // g0.c0.k
        public void d(View view) {
            z.b u3 = u(view);
            if (u3 == null) {
                u3 = z.b.f3923e;
            }
            w(u3);
        }

        @Override // g0.c0.k
        public boolean equals(Object obj) {
            if (super.equals(obj)) {
                return Objects.equals(this.g, ((f) obj).g);
            }
            return false;
        }

        @Override // g0.c0.k
        public z.b f(int i4) {
            return r(i4, false);
        }

        @Override // g0.c0.k
        public final z.b j() {
            int systemWindowInsetLeft;
            int systemWindowInsetTop;
            int systemWindowInsetRight;
            int systemWindowInsetBottom;
            if (this.f2504e == null) {
                WindowInsets windowInsets = this.c;
                systemWindowInsetLeft = windowInsets.getSystemWindowInsetLeft();
                systemWindowInsetTop = windowInsets.getSystemWindowInsetTop();
                systemWindowInsetRight = windowInsets.getSystemWindowInsetRight();
                systemWindowInsetBottom = windowInsets.getSystemWindowInsetBottom();
                this.f2504e = z.b.a(systemWindowInsetLeft, systemWindowInsetTop, systemWindowInsetRight, systemWindowInsetBottom);
            }
            return this.f2504e;
        }

        @Override // g0.c0.k
        public c0 l(int i4, int i5, int i6, int i7) {
            c0 g = c0.g(null, this.c);
            int i8 = Build.VERSION.SDK_INT;
            e dVar = i8 >= 30 ? new d(g) : i8 >= 29 ? new c(g) : i8 >= 20 ? new b(g) : new e(g);
            dVar.d(c0.e(j(), i4, i5, i6, i7));
            dVar.c(c0.e(h(), i4, i5, i6, i7));
            return dVar.b();
        }

        @Override // g0.c0.k
        public boolean n() {
            boolean isRound;
            isRound = this.c.isRound();
            return isRound;
        }

        @Override // g0.c0.k
        public void o(z.b[] bVarArr) {
            this.f2503d = bVarArr;
        }

        @Override // g0.c0.k
        public void p(c0 c0Var) {
            this.f2505f = c0Var;
        }

        public z.b s(int i4, boolean z3) {
            z.b h4;
            int i5;
            if (i4 == 1) {
                return z3 ? z.b.a(0, Math.max(t().f3925b, j().f3925b), 0, 0) : z.b.a(0, j().f3925b, 0, 0);
            }
            if (i4 == 2) {
                if (z3) {
                    z.b t = t();
                    z.b h5 = h();
                    return z.b.a(Math.max(t.f3924a, h5.f3924a), 0, Math.max(t.c, h5.c), Math.max(t.f3926d, h5.f3926d));
                }
                z.b j4 = j();
                c0 c0Var = this.f2505f;
                h4 = c0Var != null ? c0Var.f2487a.h() : null;
                int i6 = j4.f3926d;
                if (h4 != null) {
                    i6 = Math.min(i6, h4.f3926d);
                }
                return z.b.a(j4.f3924a, 0, j4.c, i6);
            }
            z.b bVar = z.b.f3923e;
            if (i4 == 8) {
                z.b[] bVarArr = this.f2503d;
                h4 = bVarArr != null ? bVarArr[3] : null;
                if (h4 != null) {
                    return h4;
                }
                z.b j5 = j();
                z.b t3 = t();
                int i7 = j5.f3926d;
                if (i7 > t3.f3926d) {
                    return z.b.a(0, 0, 0, i7);
                }
                z.b bVar2 = this.g;
                return (bVar2 == null || bVar2.equals(bVar) || (i5 = this.g.f3926d) <= t3.f3926d) ? bVar : z.b.a(0, 0, 0, i5);
            }
            if (i4 == 16) {
                return i();
            }
            if (i4 == 32) {
                return g();
            }
            if (i4 == 64) {
                return k();
            }
            if (i4 != 128) {
                return bVar;
            }
            c0 c0Var2 = this.f2505f;
            g0.d e4 = c0Var2 != null ? c0Var2.f2487a.e() : e();
            if (e4 == null) {
                return bVar;
            }
            int i8 = Build.VERSION.SDK_INT;
            Object obj = e4.f2512a;
            return z.b.a(i8 >= 28 ? ((DisplayCutout) obj).getSafeInsetLeft() : 0, i8 >= 28 ? ((DisplayCutout) obj).getSafeInsetTop() : 0, i8 >= 28 ? ((DisplayCutout) obj).getSafeInsetRight() : 0, i8 >= 28 ? ((DisplayCutout) obj).getSafeInsetBottom() : 0);
        }

        public void w(z.b bVar) {
            this.g = bVar;
        }
    }

    public static class g extends f {

        /* renamed from: n, reason: collision with root package name */
        public z.b f2506n;

        public g(c0 c0Var, WindowInsets windowInsets) {
            super(c0Var, windowInsets);
            this.f2506n = null;
        }

        @Override // g0.c0.k
        public c0 b() {
            WindowInsets consumeStableInsets;
            consumeStableInsets = this.c.consumeStableInsets();
            return c0.g(null, consumeStableInsets);
        }

        @Override // g0.c0.k
        public c0 c() {
            WindowInsets consumeSystemWindowInsets;
            consumeSystemWindowInsets = this.c.consumeSystemWindowInsets();
            return c0.g(null, consumeSystemWindowInsets);
        }

        @Override // g0.c0.k
        public final z.b h() {
            int stableInsetLeft;
            int stableInsetTop;
            int stableInsetRight;
            int stableInsetBottom;
            if (this.f2506n == null) {
                WindowInsets windowInsets = this.c;
                stableInsetLeft = windowInsets.getStableInsetLeft();
                stableInsetTop = windowInsets.getStableInsetTop();
                stableInsetRight = windowInsets.getStableInsetRight();
                stableInsetBottom = windowInsets.getStableInsetBottom();
                this.f2506n = z.b.a(stableInsetLeft, stableInsetTop, stableInsetRight, stableInsetBottom);
            }
            return this.f2506n;
        }

        @Override // g0.c0.k
        public boolean m() {
            boolean isConsumed;
            isConsumed = this.c.isConsumed();
            return isConsumed;
        }

        @Override // g0.c0.k
        public void q(z.b bVar) {
            this.f2506n = bVar;
        }
    }

    public static class h extends g {
        public h(c0 c0Var, WindowInsets windowInsets) {
            super(c0Var, windowInsets);
        }

        @Override // g0.c0.k
        public c0 a() {
            WindowInsets consumeDisplayCutout;
            consumeDisplayCutout = this.c.consumeDisplayCutout();
            return c0.g(null, consumeDisplayCutout);
        }

        @Override // g0.c0.k
        public g0.d e() {
            DisplayCutout displayCutout;
            displayCutout = this.c.getDisplayCutout();
            if (displayCutout == null) {
                return null;
            }
            return new g0.d(displayCutout);
        }

        @Override // g0.c0.f, g0.c0.k
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return Objects.equals(this.c, hVar.c) && Objects.equals(this.g, hVar.g);
        }

        @Override // g0.c0.k
        public int hashCode() {
            int hashCode;
            hashCode = this.c.hashCode();
            return hashCode;
        }
    }

    public static class i extends h {
        public z.b o;

        /* renamed from: p, reason: collision with root package name */
        public z.b f2507p;

        /* renamed from: q, reason: collision with root package name */
        public z.b f2508q;

        public i(c0 c0Var, WindowInsets windowInsets) {
            super(c0Var, windowInsets);
            this.o = null;
            this.f2507p = null;
            this.f2508q = null;
        }

        @Override // g0.c0.k
        public z.b g() {
            Insets mandatorySystemGestureInsets;
            if (this.f2507p == null) {
                mandatorySystemGestureInsets = this.c.getMandatorySystemGestureInsets();
                this.f2507p = z.b.b(mandatorySystemGestureInsets);
            }
            return this.f2507p;
        }

        @Override // g0.c0.k
        public z.b i() {
            Insets systemGestureInsets;
            if (this.o == null) {
                systemGestureInsets = this.c.getSystemGestureInsets();
                this.o = z.b.b(systemGestureInsets);
            }
            return this.o;
        }

        @Override // g0.c0.k
        public z.b k() {
            Insets tappableElementInsets;
            if (this.f2508q == null) {
                tappableElementInsets = this.c.getTappableElementInsets();
                this.f2508q = z.b.b(tappableElementInsets);
            }
            return this.f2508q;
        }

        @Override // g0.c0.f, g0.c0.k
        public c0 l(int i4, int i5, int i6, int i7) {
            WindowInsets inset;
            inset = this.c.inset(i4, i5, i6, i7);
            return c0.g(null, inset);
        }

        @Override // g0.c0.g, g0.c0.k
        public void q(z.b bVar) {
        }
    }

    public static class j extends i {

        /* renamed from: r, reason: collision with root package name */
        public static final c0 f2509r;

        static {
            WindowInsets windowInsets;
            windowInsets = WindowInsets.CONSUMED;
            f2509r = c0.g(null, windowInsets);
        }

        public j(c0 c0Var, WindowInsets windowInsets) {
            super(c0Var, windowInsets);
        }

        @Override // g0.c0.f, g0.c0.k
        public final void d(View view) {
        }

        @Override // g0.c0.f, g0.c0.k
        public z.b f(int i4) {
            Insets insets;
            insets = this.c.getInsets(l.a(i4));
            return z.b.b(insets);
        }
    }

    public static class k {

        /* renamed from: b, reason: collision with root package name */
        public static final c0 f2510b;

        /* renamed from: a, reason: collision with root package name */
        public final c0 f2511a;

        static {
            int i4 = Build.VERSION.SDK_INT;
            f2510b = (i4 >= 30 ? new d() : i4 >= 29 ? new c() : i4 >= 20 ? new b() : new e()).b().f2487a.a().f2487a.b().f2487a.c();
        }

        public k(c0 c0Var) {
            this.f2511a = c0Var;
        }

        public c0 a() {
            return this.f2511a;
        }

        public c0 b() {
            return this.f2511a;
        }

        public c0 c() {
            return this.f2511a;
        }

        public void d(View view) {
        }

        public g0.d e() {
            return null;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            return n() == kVar.n() && m() == kVar.m() && Objects.equals(j(), kVar.j()) && Objects.equals(h(), kVar.h()) && Objects.equals(e(), kVar.e());
        }

        public z.b f(int i4) {
            return z.b.f3923e;
        }

        public z.b g() {
            return j();
        }

        public z.b h() {
            return z.b.f3923e;
        }

        public int hashCode() {
            return Objects.hash(Boolean.valueOf(n()), Boolean.valueOf(m()), j(), h(), e());
        }

        public z.b i() {
            return j();
        }

        public z.b j() {
            return z.b.f3923e;
        }

        public z.b k() {
            return j();
        }

        public c0 l(int i4, int i5, int i6, int i7) {
            return f2510b;
        }

        public boolean m() {
            return false;
        }

        public boolean n() {
            return false;
        }

        public void o(z.b[] bVarArr) {
        }

        public void p(c0 c0Var) {
        }

        public void q(z.b bVar) {
        }
    }

    public static final class l {
        public static int a(int i4) {
            int statusBars;
            int i5 = 0;
            for (int i6 = 1; i6 <= 256; i6 <<= 1) {
                if ((i4 & i6) != 0) {
                    if (i6 == 1) {
                        statusBars = WindowInsets.Type.statusBars();
                    } else if (i6 == 2) {
                        statusBars = WindowInsets.Type.navigationBars();
                    } else if (i6 == 4) {
                        statusBars = WindowInsets.Type.captionBar();
                    } else if (i6 == 8) {
                        statusBars = WindowInsets.Type.ime();
                    } else if (i6 == 16) {
                        statusBars = WindowInsets.Type.systemGestures();
                    } else if (i6 == 32) {
                        statusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i6 == 64) {
                        statusBars = WindowInsets.Type.tappableElement();
                    } else if (i6 == 128) {
                        statusBars = WindowInsets.Type.displayCutout();
                    }
                    i5 |= statusBars;
                }
            }
            return i5;
        }
    }

    static {
        f2486b = Build.VERSION.SDK_INT >= 30 ? j.f2509r : k.f2510b;
    }

    public c0() {
        this.f2487a = new k(this);
    }

    public c0(WindowInsets windowInsets) {
        k fVar;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 30) {
            fVar = new j(this, windowInsets);
        } else if (i4 >= 29) {
            fVar = new i(this, windowInsets);
        } else if (i4 >= 28) {
            fVar = new h(this, windowInsets);
        } else if (i4 >= 21) {
            fVar = new g(this, windowInsets);
        } else {
            if (i4 < 20) {
                this.f2487a = new k(this);
                return;
            }
            fVar = new f(this, windowInsets);
        }
        this.f2487a = fVar;
    }

    public static z.b e(z.b bVar, int i4, int i5, int i6, int i7) {
        int max = Math.max(0, bVar.f3924a - i4);
        int max2 = Math.max(0, bVar.f3925b - i5);
        int max3 = Math.max(0, bVar.c - i6);
        int max4 = Math.max(0, bVar.f3926d - i7);
        return (max == i4 && max2 == i5 && max3 == i6 && max4 == i7) ? bVar : z.b.a(max, max2, max3, max4);
    }

    public static c0 g(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        c0 c0Var = new c0(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap<View, String> weakHashMap = s.f2530a;
            int i4 = Build.VERSION.SDK_INT;
            c0 a4 = i4 >= 23 ? s.d.a(view) : i4 >= 21 ? s.c.c(view) : null;
            k kVar = c0Var.f2487a;
            kVar.p(a4);
            kVar.d(view.getRootView());
        }
        return c0Var;
    }

    @Deprecated
    public final int a() {
        return this.f2487a.j().f3926d;
    }

    @Deprecated
    public final int b() {
        return this.f2487a.j().f3924a;
    }

    @Deprecated
    public final int c() {
        return this.f2487a.j().c;
    }

    @Deprecated
    public final int d() {
        return this.f2487a.j().f3925b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        return Objects.equals(this.f2487a, ((c0) obj).f2487a);
    }

    public final WindowInsets f() {
        k kVar = this.f2487a;
        if (kVar instanceof f) {
            return ((f) kVar).c;
        }
        return null;
    }

    public final int hashCode() {
        k kVar = this.f2487a;
        if (kVar == null) {
            return 0;
        }
        return kVar.hashCode();
    }
}
