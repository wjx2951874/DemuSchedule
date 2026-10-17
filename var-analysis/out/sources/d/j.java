package d;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.g0;
import androidx.appcompat.widget.i1;
import androidx.appcompat.widget.k0;
import d.u;
import g0.c0;
import g0.s;
import g0.z;
import i.a;
import i.e;
import java.lang.Thread;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Calendar;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class j extends d.i implements f.a, LayoutInflater.Factory2 {

    /* renamed from: c0, reason: collision with root package name */
    public static final n.h<String, Integer> f2207c0 = new n.h<>();

    /* renamed from: d0, reason: collision with root package name */
    public static final boolean f2208d0;

    /* renamed from: e0, reason: collision with root package name */
    public static final int[] f2209e0;

    /* renamed from: f0, reason: collision with root package name */
    public static final boolean f2210f0;

    /* renamed from: g0, reason: collision with root package name */
    public static final boolean f2211g0;

    /* renamed from: h0, reason: collision with root package name */
    public static final boolean f2212h0;
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public C0033j[] H;
    public C0033j I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public final int O;
    public int P;
    public boolean Q;
    public boolean R;
    public h S;
    public f T;
    public boolean U;
    public int V;
    public boolean X;
    public Rect Y;
    public Rect Z;

    /* renamed from: a0, reason: collision with root package name */
    public q f2213a0;

    /* renamed from: b0, reason: collision with root package name */
    public r f2214b0;

    /* renamed from: e, reason: collision with root package name */
    public final Object f2215e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f2216f;
    public Window g;

    /* renamed from: h, reason: collision with root package name */
    public e f2217h;

    /* renamed from: i, reason: collision with root package name */
    public final d.h f2218i;

    /* renamed from: j, reason: collision with root package name */
    public v f2219j;

    /* renamed from: k, reason: collision with root package name */
    public i.f f2220k;

    /* renamed from: l, reason: collision with root package name */
    public CharSequence f2221l;

    /* renamed from: m, reason: collision with root package name */
    public g0 f2222m;

    /* renamed from: n, reason: collision with root package name */
    public c f2223n;
    public k o;

    /* renamed from: p, reason: collision with root package name */
    public i.a f2224p;

    /* renamed from: q, reason: collision with root package name */
    public ActionBarContextView f2225q;

    /* renamed from: r, reason: collision with root package name */
    public PopupWindow f2226r;

    /* renamed from: s, reason: collision with root package name */
    public n f2227s;
    public boolean v;

    /* renamed from: w, reason: collision with root package name */
    public ViewGroup f2229w;

    /* renamed from: x, reason: collision with root package name */
    public TextView f2230x;

    /* renamed from: y, reason: collision with root package name */
    public View f2231y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f2232z;
    public z t = null;

    /* renamed from: u, reason: collision with root package name */
    public final boolean f2228u = true;
    public final b W = new b();

    public class a implements Thread.UncaughtExceptionHandler {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Thread.UncaughtExceptionHandler f2233a;

        public a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            this.f2233a = uncaughtExceptionHandler;
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public final void uncaughtException(Thread thread, Throwable th) {
            String message;
            boolean z3 = (th instanceof Resources.NotFoundException) && (message = th.getMessage()) != null && (message.contains("drawable") || message.contains("Drawable"));
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f2233a;
            if (!z3) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
                return;
            }
            Resources.NotFoundException notFoundException = new Resources.NotFoundException(th.getMessage() + ". If the resource you are trying to use is a vector resource, you may be referencing it in an unsupported way. See AppCompatDelegate.setCompatVectorFromResourcesEnabled() for more info.");
            notFoundException.initCause(th.getCause());
            notFoundException.setStackTrace(th.getStackTrace());
            uncaughtExceptionHandler.uncaughtException(thread, notFoundException);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            j jVar = j.this;
            if ((jVar.V & 1) != 0) {
                jVar.D(0);
            }
            if ((jVar.V & 4096) != 0) {
                jVar.D(108);
            }
            jVar.U = false;
            jVar.V = 0;
        }
    }

    public final class c implements j.a {
        public c() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final void a(androidx.appcompat.view.menu.f fVar, boolean z3) {
            j.this.z(fVar);
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final boolean b(androidx.appcompat.view.menu.f fVar) {
            Window.Callback I = j.this.I();
            if (I == null) {
                return true;
            }
            I.onMenuOpened(108, fVar);
            return true;
        }
    }

    public class d implements a.InterfaceC0042a {

        /* renamed from: a, reason: collision with root package name */
        public final a.InterfaceC0042a f2234a;

        public class a extends androidx.navigation.s {
            public a() {
            }

            @Override // g0.a0
            public final void a() {
                d dVar = d.this;
                j.this.f2225q.setVisibility(8);
                j jVar = j.this;
                PopupWindow popupWindow = jVar.f2226r;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (jVar.f2225q.getParent() instanceof View) {
                    g0.s.p((View) jVar.f2225q.getParent());
                }
                jVar.f2225q.h();
                jVar.t.d(null);
                jVar.t = null;
                g0.s.p(jVar.f2229w);
            }
        }

        public d(e.a aVar) {
            this.f2234a = aVar;
        }

        @Override // i.a.InterfaceC0042a
        public final boolean a(i.a aVar, MenuItem menuItem) {
            return this.f2234a.a(aVar, menuItem);
        }

        @Override // i.a.InterfaceC0042a
        public final boolean b(i.a aVar, androidx.appcompat.view.menu.f fVar) {
            return this.f2234a.b(aVar, fVar);
        }

        @Override // i.a.InterfaceC0042a
        public final void c(i.a aVar) {
            this.f2234a.c(aVar);
            j jVar = j.this;
            if (jVar.f2226r != null) {
                jVar.g.getDecorView().removeCallbacks(jVar.f2227s);
            }
            if (jVar.f2225q != null) {
                z zVar = jVar.t;
                if (zVar != null) {
                    zVar.b();
                }
                z a4 = g0.s.a(jVar.f2225q);
                a4.a(0.0f);
                jVar.t = a4;
                a4.d(new a());
            }
            d.h hVar = jVar.f2218i;
            if (hVar != null) {
                hVar.i();
            }
            jVar.f2224p = null;
            g0.s.p(jVar.f2229w);
        }

        @Override // i.a.InterfaceC0042a
        public final boolean d(i.a aVar, androidx.appcompat.view.menu.f fVar) {
            g0.s.p(j.this.f2229w);
            return this.f2234a.d(aVar, fVar);
        }
    }

    public class f extends g {
        public final PowerManager c;

        public f(Context context) {
            super();
            this.c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // d.j.g
        public final IntentFilter b() {
            if (Build.VERSION.SDK_INT < 21) {
                return null;
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // d.j.g
        public final int c() {
            boolean isPowerSaveMode;
            if (Build.VERSION.SDK_INT < 21) {
                return 1;
            }
            isPowerSaveMode = this.c.isPowerSaveMode();
            return isPowerSaveMode ? 2 : 1;
        }

        @Override // d.j.g
        public final void d() {
            j.this.w(true);
        }
    }

    public abstract class g {

        /* renamed from: a, reason: collision with root package name */
        public a f2239a;

        public class a extends BroadcastReceiver {
            public a() {
            }

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                g.this.d();
            }
        }

        public g() {
        }

        public final void a() {
            a aVar = this.f2239a;
            if (aVar != null) {
                try {
                    j.this.f2216f.unregisterReceiver(aVar);
                } catch (IllegalArgumentException unused) {
                }
                this.f2239a = null;
            }
        }

        public abstract IntentFilter b();

        public abstract int c();

        public abstract void d();

        public final void e() {
            a();
            IntentFilter b4 = b();
            if (b4 == null || b4.countActions() == 0) {
                return;
            }
            if (this.f2239a == null) {
                this.f2239a = new a();
            }
            j.this.f2216f.registerReceiver(this.f2239a, b4);
        }
    }

    public class h extends g {
        public final u c;

        public h(u uVar) {
            super();
            this.c = uVar;
        }

        @Override // d.j.g
        public final IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // d.j.g
        public final int c() {
            Location location;
            boolean z3;
            long j4;
            Location location2;
            u uVar = this.c;
            u.a aVar = uVar.c;
            if (aVar.f2285b > System.currentTimeMillis()) {
                z3 = aVar.f2284a;
            } else {
                Context context = uVar.f2282a;
                int n4 = androidx.navigation.s.n(context, "android.permission.ACCESS_COARSE_LOCATION");
                Location location3 = null;
                LocationManager locationManager = uVar.f2283b;
                if (n4 == 0) {
                    try {
                    } catch (Exception e4) {
                        Log.d("TwilightManager", "Failed to get last known location", e4);
                    }
                    if (locationManager.isProviderEnabled("network")) {
                        location2 = locationManager.getLastKnownLocation("network");
                        location = location2;
                    }
                    location2 = null;
                    location = location2;
                } else {
                    location = null;
                }
                if (androidx.navigation.s.n(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                    try {
                        if (locationManager.isProviderEnabled("gps")) {
                            location3 = locationManager.getLastKnownLocation("gps");
                        }
                    } catch (Exception e5) {
                        Log.d("TwilightManager", "Failed to get last known location", e5);
                    }
                }
                if (location3 == null || location == null ? location3 != null : location3.getTime() > location.getTime()) {
                    location = location3;
                }
                if (location != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    if (t.f2278d == null) {
                        t.f2278d = new t();
                    }
                    t tVar = t.f2278d;
                    tVar.a(currentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
                    tVar.a(currentTimeMillis, location.getLatitude(), location.getLongitude());
                    r7 = tVar.c == 1;
                    long j5 = tVar.f2280b;
                    long j6 = tVar.f2279a;
                    tVar.a(currentTimeMillis + 86400000, location.getLatitude(), location.getLongitude());
                    long j7 = tVar.f2280b;
                    if (j5 == -1 || j6 == -1) {
                        j4 = 43200000 + currentTimeMillis;
                    } else {
                        j4 = (currentTimeMillis > j6 ? j7 + 0 : currentTimeMillis > j5 ? j6 + 0 : j5 + 0) + 60000;
                    }
                    aVar.f2284a = r7;
                    aVar.f2285b = j4;
                } else {
                    Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                    int i4 = Calendar.getInstance().get(11);
                    if (i4 < 6 || i4 >= 22) {
                        r7 = true;
                    }
                }
                z3 = r7;
            }
            return z3 ? 2 : 1;
        }

        @Override // d.j.g
        public final void d() {
            j.this.w(true);
        }
    }

    public class i extends ContentFrameLayout {
        public i(i.c cVar) {
            super(cVar, null);
        }

        @Override // android.view.ViewGroup, android.view.View
        public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return j.this.C(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                int x3 = (int) motionEvent.getX();
                int y3 = (int) motionEvent.getY();
                if (x3 < -5 || y3 < -5 || x3 > getWidth() + 5 || y3 > getHeight() + 5) {
                    j jVar = j.this;
                    jVar.A(jVar.H(0), true);
                    return true;
                }
            }
            return super.onInterceptTouchEvent(motionEvent);
        }

        @Override // android.view.View
        public final void setBackgroundResource(int i4) {
            setBackgroundDrawable(e.a.c(getContext(), i4));
        }
    }

    /* renamed from: d.j$j, reason: collision with other inner class name */
    public static final class C0033j {

        /* renamed from: a, reason: collision with root package name */
        public final int f2244a;

        /* renamed from: b, reason: collision with root package name */
        public int f2245b;
        public int c;

        /* renamed from: d, reason: collision with root package name */
        public int f2246d;

        /* renamed from: e, reason: collision with root package name */
        public i f2247e;

        /* renamed from: f, reason: collision with root package name */
        public View f2248f;
        public View g;

        /* renamed from: h, reason: collision with root package name */
        public androidx.appcompat.view.menu.f f2249h;

        /* renamed from: i, reason: collision with root package name */
        public androidx.appcompat.view.menu.d f2250i;

        /* renamed from: j, reason: collision with root package name */
        public i.c f2251j;

        /* renamed from: k, reason: collision with root package name */
        public boolean f2252k;

        /* renamed from: l, reason: collision with root package name */
        public boolean f2253l;

        /* renamed from: m, reason: collision with root package name */
        public boolean f2254m;

        /* renamed from: n, reason: collision with root package name */
        public boolean f2255n = false;
        public boolean o;

        /* renamed from: p, reason: collision with root package name */
        public Bundle f2256p;

        public C0033j(int i4) {
            this.f2244a = i4;
        }
    }

    public final class k implements j.a {
        public k() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final void a(androidx.appcompat.view.menu.f fVar, boolean z3) {
            C0033j c0033j;
            androidx.appcompat.view.menu.f k4 = fVar.k();
            int i4 = 0;
            boolean z4 = k4 != fVar;
            if (z4) {
                fVar = k4;
            }
            j jVar = j.this;
            C0033j[] c0033jArr = jVar.H;
            int length = c0033jArr != null ? c0033jArr.length : 0;
            while (true) {
                if (i4 < length) {
                    c0033j = c0033jArr[i4];
                    if (c0033j != null && c0033j.f2249h == fVar) {
                        break;
                    } else {
                        i4++;
                    }
                } else {
                    c0033j = null;
                    break;
                }
            }
            if (c0033j != null) {
                if (!z4) {
                    jVar.A(c0033j, z3);
                } else {
                    jVar.y(c0033j.f2244a, c0033j, k4);
                    jVar.A(c0033j, true);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final boolean b(androidx.appcompat.view.menu.f fVar) {
            Window.Callback I;
            if (fVar != fVar.k()) {
                return true;
            }
            j jVar = j.this;
            if (!jVar.B || (I = jVar.I()) == null || jVar.N) {
                return true;
            }
            I.onMenuOpened(108, fVar);
            return true;
        }
    }

    static {
        boolean z3 = Build.VERSION.SDK_INT < 21;
        f2208d0 = z3;
        f2209e0 = new int[]{R.attr.windowBackground};
        f2210f0 = !"robolectric".equals(Build.FINGERPRINT);
        f2211g0 = true;
        if (!z3 || f2212h0) {
            return;
        }
        Thread.setDefaultUncaughtExceptionHandler(new a(Thread.getDefaultUncaughtExceptionHandler()));
        f2212h0 = true;
    }

    public j(Context context, Window window, d.h hVar, Object obj) {
        n.h<String, Integer> hVar2;
        Integer orDefault;
        d.g gVar;
        this.O = -100;
        this.f2216f = context;
        this.f2218i = hVar;
        this.f2215e = obj;
        if (obj instanceof Dialog) {
            while (context != null) {
                if (!(context instanceof d.g)) {
                    if (!(context instanceof ContextWrapper)) {
                        break;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                } else {
                    gVar = (d.g) context;
                    break;
                }
            }
            gVar = null;
            if (gVar != null) {
                this.O = gVar.q().f();
            }
        }
        if (this.O == -100 && (orDefault = (hVar2 = f2207c0).getOrDefault(this.f2215e.getClass().getName(), null)) != null) {
            this.O = orDefault.intValue();
            hVar2.remove(this.f2215e.getClass().getName());
        }
        if (window != null) {
            x(window);
        }
        androidx.appcompat.widget.j.d();
    }

    public static Configuration B(Context context, int i4, Configuration configuration) {
        int i5 = i4 != 1 ? i4 != 2 ? context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i5 | (configuration2.uiMode & (-49));
        return configuration2;
    }

    public final void A(C0033j c0033j, boolean z3) {
        i iVar;
        g0 g0Var;
        if (z3 && c0033j.f2244a == 0 && (g0Var = this.f2222m) != null && g0Var.b()) {
            z(c0033j.f2249h);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f2216f.getSystemService("window");
        if (windowManager != null && c0033j.f2254m && (iVar = c0033j.f2247e) != null) {
            windowManager.removeView(iVar);
            if (z3) {
                y(c0033j.f2244a, c0033j, null);
            }
        }
        c0033j.f2252k = false;
        c0033j.f2253l = false;
        c0033j.f2254m = false;
        c0033j.f2248f = null;
        c0033j.f2255n = true;
        if (this.I == c0033j) {
            this.I = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:91:0x0120, code lost:
    
        if (r7 != false) goto L91;
     */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean C(android.view.KeyEvent r7) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d.j.C(android.view.KeyEvent):boolean");
    }

    public final void D(int i4) {
        C0033j H = H(i4);
        if (H.f2249h != null) {
            Bundle bundle = new Bundle();
            H.f2249h.t(bundle);
            if (bundle.size() > 0) {
                H.f2256p = bundle;
            }
            H.f2249h.w();
            H.f2249h.clear();
        }
        H.o = true;
        H.f2255n = true;
        if ((i4 == 108 || i4 == 0) && this.f2222m != null) {
            C0033j H2 = H(0);
            H2.f2252k = false;
            N(H2, null);
        }
    }

    public final void E() {
        ViewGroup viewGroup;
        if (this.v) {
            return;
        }
        int[] iArr = androidx.navigation.s.f1221r;
        Context context = this.f2216f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!obtainStyledAttributes.hasValue(117)) {
            obtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (obtainStyledAttributes.getBoolean(126, false)) {
            q(1);
        } else if (obtainStyledAttributes.getBoolean(117, false)) {
            q(108);
        }
        if (obtainStyledAttributes.getBoolean(118, false)) {
            q(109);
        }
        if (obtainStyledAttributes.getBoolean(119, false)) {
            q(10);
        }
        this.E = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        F();
        this.g.getDecorView();
        LayoutInflater from = LayoutInflater.from(context);
        if (this.F) {
            viewGroup = (ViewGroup) from.inflate(this.D ? 2131427350 : 2131427349, (ViewGroup) null);
        } else if (this.E) {
            viewGroup = (ViewGroup) from.inflate(2131427340, (ViewGroup) null);
            this.C = false;
            this.B = false;
        } else if (this.B) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(2130903050, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new i.c(context, typedValue.resourceId) : context).inflate(2131427351, (ViewGroup) null);
            g0 g0Var = (g0) viewGroup.findViewById(2131230882);
            this.f2222m = g0Var;
            g0Var.setWindowCallback(I());
            if (this.C) {
                this.f2222m.k(109);
            }
            if (this.f2232z) {
                this.f2222m.k(2);
            }
            if (this.A) {
                this.f2222m.k(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.B + ", windowActionBarOverlay: " + this.C + ", android:windowIsFloating: " + this.E + ", windowActionModeOverlay: " + this.D + ", windowNoTitle: " + this.F + " }");
        }
        if (Build.VERSION.SDK_INT >= 21) {
            g0.s.t(viewGroup, new d.k(this));
        } else if (viewGroup instanceof k0) {
            ((k0) viewGroup).setOnFitSystemWindowsListener(new l(this));
        }
        if (this.f2222m == null) {
            this.f2230x = (TextView) viewGroup.findViewById(2131231205);
        }
        Method method = i1.f516a;
        try {
            Method method2 = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", new Class[0]);
            if (!method2.isAccessible()) {
                method2.setAccessible(true);
            }
            method2.invoke(viewGroup, new Object[0]);
        } catch (IllegalAccessException e4) {
            e = e4;
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (InvocationTargetException e5) {
            e = e5;
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e);
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(2131230769);
        ViewGroup viewGroup2 = (ViewGroup) this.g.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.g.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new m(this));
        this.f2229w = viewGroup;
        Object obj = this.f2215e;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.f2221l;
        if (!TextUtils.isEmpty(title)) {
            g0 g0Var2 = this.f2222m;
            if (g0Var2 != null) {
                g0Var2.setWindowTitle(title);
            } else {
                v vVar = this.f2219j;
                if (vVar != null) {
                    vVar.f2290e.setWindowTitle(title);
                } else {
                    TextView textView = this.f2230x;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.f2229w.findViewById(R.id.content);
        View decorView = this.g.getDecorView();
        contentFrameLayout2.f314i.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        obtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
        obtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
        if (obtainStyledAttributes2.hasValue(122)) {
            obtainStyledAttributes2.getValue(122, contentFrameLayout2.getFixedWidthMajor());
        }
        if (obtainStyledAttributes2.hasValue(123)) {
            obtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (obtainStyledAttributes2.hasValue(120)) {
            obtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
        }
        if (obtainStyledAttributes2.hasValue(121)) {
            obtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
        }
        obtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.v = true;
        C0033j H = H(0);
        if (this.N || H.f2249h != null) {
            return;
        }
        this.V |= 4096;
        if (this.U) {
            return;
        }
        this.g.getDecorView().postOnAnimation(this.W);
        this.U = true;
    }

    public final void F() {
        if (this.g == null) {
            Object obj = this.f2215e;
            if (obj instanceof Activity) {
                x(((Activity) obj).getWindow());
            }
        }
        if (this.g == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    public final g G(Context context) {
        if (this.S == null) {
            if (u.f2281d == null) {
                Context applicationContext = context.getApplicationContext();
                u.f2281d = new u(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
            }
            this.S = new h(u.f2281d);
        }
        return this.S;
    }

    public final C0033j H(int i4) {
        C0033j[] c0033jArr = this.H;
        if (c0033jArr == null || c0033jArr.length <= i4) {
            C0033j[] c0033jArr2 = new C0033j[i4 + 1];
            if (c0033jArr != null) {
                System.arraycopy(c0033jArr, 0, c0033jArr2, 0, c0033jArr.length);
            }
            this.H = c0033jArr2;
            c0033jArr = c0033jArr2;
        }
        C0033j c0033j = c0033jArr[i4];
        if (c0033j != null) {
            return c0033j;
        }
        C0033j c0033j2 = new C0033j(i4);
        c0033jArr[i4] = c0033j2;
        return c0033j2;
    }

    public final Window.Callback I() {
        return this.g.getCallback();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void J() {
        /*
            r3 = this;
            r3.E()
            boolean r0 = r3.B
            if (r0 == 0) goto L32
            d.v r0 = r3.f2219j
            if (r0 == 0) goto Lc
            goto L32
        Lc:
            java.lang.Object r0 = r3.f2215e
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L1c
            d.v r1 = new d.v
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r2 = r3.C
            r1.<init>(r0, r2)
            goto L27
        L1c:
            boolean r1 = r0 instanceof android.app.Dialog
            if (r1 == 0) goto L29
            d.v r1 = new d.v
            android.app.Dialog r0 = (android.app.Dialog) r0
            r1.<init>(r0)
        L27:
            r3.f2219j = r1
        L29:
            d.v r0 = r3.f2219j
            if (r0 == 0) goto L32
            boolean r1 = r3.X
            r0.e(r1)
        L32:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: d.j.J():void");
    }

    public final int K(Context context, int i4) {
        g G;
        if (i4 == -100) {
            return -1;
        }
        if (i4 != -1) {
            if (i4 != 0) {
                if (i4 != 1 && i4 != 2) {
                    if (i4 != 3) {
                        throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                    }
                    if (this.T == null) {
                        this.T = new f(context);
                    }
                    G = this.T;
                }
            } else {
                if (Build.VERSION.SDK_INT >= 23 && ((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                G = G(context);
            }
            return G.c();
        }
        return i4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x0171, code lost:
    
        if (r15.f183h.getCount() > 0) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x014d, code lost:
    
        if (r15 != null) goto L80;
     */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0179  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void L(d.j.C0033j r14, android.view.KeyEvent r15) {
        /*
            Method dump skipped, instructions count: 470
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d.j.L(d.j$j, android.view.KeyEvent):void");
    }

    public final boolean M(C0033j c0033j, int i4, KeyEvent keyEvent) {
        androidx.appcompat.view.menu.f fVar;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((c0033j.f2252k || N(c0033j, keyEvent)) && (fVar = c0033j.f2249h) != null) {
            return fVar.performShortcut(i4, keyEvent, 1);
        }
        return false;
    }

    public final boolean N(C0033j c0033j, KeyEvent keyEvent) {
        g0 g0Var;
        g0 g0Var2;
        Resources.Theme theme;
        g0 g0Var3;
        g0 g0Var4;
        if (this.N) {
            return false;
        }
        if (c0033j.f2252k) {
            return true;
        }
        C0033j c0033j2 = this.I;
        if (c0033j2 != null && c0033j2 != c0033j) {
            A(c0033j2, false);
        }
        Window.Callback I = I();
        int i4 = c0033j.f2244a;
        if (I != null) {
            c0033j.g = I.onCreatePanelView(i4);
        }
        boolean z3 = i4 == 0 || i4 == 108;
        if (z3 && (g0Var4 = this.f2222m) != null) {
            g0Var4.g();
        }
        if (c0033j.g == null) {
            androidx.appcompat.view.menu.f fVar = c0033j.f2249h;
            if (fVar == null || c0033j.o) {
                if (fVar == null) {
                    Context context = this.f2216f;
                    if ((i4 == 0 || i4 == 108) && this.f2222m != null) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme2 = context.getTheme();
                        theme2.resolveAttribute(2130903050, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            theme = context.getResources().newTheme();
                            theme.setTo(theme2);
                            theme.applyStyle(typedValue.resourceId, true);
                            theme.resolveAttribute(2130903051, typedValue, true);
                        } else {
                            theme2.resolveAttribute(2130903051, typedValue, true);
                            theme = null;
                        }
                        if (typedValue.resourceId != 0) {
                            if (theme == null) {
                                theme = context.getResources().newTheme();
                                theme.setTo(theme2);
                            }
                            theme.applyStyle(typedValue.resourceId, true);
                        }
                        if (theme != null) {
                            i.c cVar = new i.c(context, 0);
                            cVar.getTheme().setTo(theme);
                            context = cVar;
                        }
                    }
                    androidx.appcompat.view.menu.f fVar2 = new androidx.appcompat.view.menu.f(context);
                    fVar2.f193e = this;
                    androidx.appcompat.view.menu.f fVar3 = c0033j.f2249h;
                    if (fVar2 != fVar3) {
                        if (fVar3 != null) {
                            fVar3.r(c0033j.f2250i);
                        }
                        c0033j.f2249h = fVar2;
                        androidx.appcompat.view.menu.d dVar = c0033j.f2250i;
                        if (dVar != null) {
                            fVar2.b(dVar, fVar2.f190a);
                        }
                    }
                    if (c0033j.f2249h == null) {
                        return false;
                    }
                }
                if (z3 && (g0Var2 = this.f2222m) != null) {
                    if (this.f2223n == null) {
                        this.f2223n = new c();
                    }
                    g0Var2.f(c0033j.f2249h, this.f2223n);
                }
                c0033j.f2249h.w();
                if (!I.onCreatePanelMenu(i4, c0033j.f2249h)) {
                    androidx.appcompat.view.menu.f fVar4 = c0033j.f2249h;
                    if (fVar4 != null) {
                        if (fVar4 != null) {
                            fVar4.r(c0033j.f2250i);
                        }
                        c0033j.f2249h = null;
                    }
                    if (z3 && (g0Var = this.f2222m) != null) {
                        g0Var.f(null, this.f2223n);
                    }
                    return false;
                }
                c0033j.o = false;
            }
            c0033j.f2249h.w();
            Bundle bundle = c0033j.f2256p;
            if (bundle != null) {
                c0033j.f2249h.s(bundle);
                c0033j.f2256p = null;
            }
            if (!I.onPreparePanel(0, c0033j.g, c0033j.f2249h)) {
                if (z3 && (g0Var3 = this.f2222m) != null) {
                    g0Var3.f(null, this.f2223n);
                }
                c0033j.f2249h.v();
                return false;
            }
            c0033j.f2249h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
            c0033j.f2249h.v();
        }
        c0033j.f2252k = true;
        c0033j.f2253l = false;
        this.I = c0033j;
        return true;
    }

    public final void O() {
        if (this.v) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final int P(c0 c0Var, Rect rect) {
        boolean z3;
        boolean z4;
        int d4 = c0Var != null ? c0Var.d() : rect != null ? rect.top : 0;
        ActionBarContextView actionBarContextView = this.f2225q;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z3 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f2225q.getLayoutParams();
            if (this.f2225q.isShown()) {
                if (this.Y == null) {
                    this.Y = new Rect();
                    this.Z = new Rect();
                }
                Rect rect2 = this.Y;
                Rect rect3 = this.Z;
                if (c0Var == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(c0Var.b(), c0Var.d(), c0Var.c(), c0Var.a());
                }
                ViewGroup viewGroup = this.f2229w;
                Method method = i1.f516a;
                if (method != null) {
                    try {
                        method.invoke(viewGroup, rect2, rect3);
                    } catch (Exception e4) {
                        Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e4);
                    }
                }
                int i4 = rect2.top;
                int i5 = rect2.left;
                int i6 = rect2.right;
                ViewGroup viewGroup2 = this.f2229w;
                WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
                int i7 = Build.VERSION.SDK_INT;
                c0 a4 = i7 >= 23 ? s.d.a(viewGroup2) : i7 >= 21 ? s.c.c(viewGroup2) : null;
                int b4 = a4 == null ? 0 : a4.b();
                int c4 = a4 == null ? 0 : a4.c();
                if (marginLayoutParams.topMargin == i4 && marginLayoutParams.leftMargin == i5 && marginLayoutParams.rightMargin == i6) {
                    z4 = false;
                } else {
                    marginLayoutParams.topMargin = i4;
                    marginLayoutParams.leftMargin = i5;
                    marginLayoutParams.rightMargin = i6;
                    z4 = true;
                }
                Context context = this.f2216f;
                if (i4 <= 0 || this.f2231y != null) {
                    View view = this.f2231y;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i8 = marginLayoutParams2.height;
                        int i9 = marginLayoutParams.topMargin;
                        if (i8 != i9 || marginLayoutParams2.leftMargin != b4 || marginLayoutParams2.rightMargin != c4) {
                            marginLayoutParams2.height = i9;
                            marginLayoutParams2.leftMargin = b4;
                            marginLayoutParams2.rightMargin = c4;
                            this.f2231y.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(context);
                    this.f2231y = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = b4;
                    layoutParams.rightMargin = c4;
                    this.f2229w.addView(this.f2231y, -1, layoutParams);
                }
                View view3 = this.f2231y;
                z3 = view3 != null;
                if (z3 && view3.getVisibility() != 0) {
                    View view4 = this.f2231y;
                    view4.setBackgroundColor(x.a.a(context, (view4.getWindowSystemUiVisibility() & 8192) != 0 ? 2131034118 : 2131034117));
                }
                if (!this.D && z3) {
                    d4 = 0;
                }
            } else {
                if (marginLayoutParams.topMargin != 0) {
                    marginLayoutParams.topMargin = 0;
                } else {
                    r5 = false;
                }
                z4 = r5;
                z3 = false;
            }
            if (z4) {
                this.f2225q.setLayoutParams(marginLayoutParams);
            }
        }
        View view5 = this.f2231y;
        if (view5 != null) {
            view5.setVisibility(z3 ? 0 : 8);
        }
        return d4;
    }

    @Override // androidx.appcompat.view.menu.f.a
    public final boolean a(androidx.appcompat.view.menu.f fVar, MenuItem menuItem) {
        C0033j c0033j;
        Window.Callback I = I();
        if (I != null && !this.N) {
            androidx.appcompat.view.menu.f k4 = fVar.k();
            C0033j[] c0033jArr = this.H;
            int length = c0033jArr != null ? c0033jArr.length : 0;
            int i4 = 0;
            while (true) {
                if (i4 < length) {
                    c0033j = c0033jArr[i4];
                    if (c0033j != null && c0033j.f2249h == k4) {
                        break;
                    }
                    i4++;
                } else {
                    c0033j = null;
                    break;
                }
            }
            if (c0033j != null) {
                return I.onMenuItemSelected(c0033j.f2244a, menuItem);
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.f.a
    public final void b(androidx.appcompat.view.menu.f fVar) {
        g0 g0Var = this.f2222m;
        if (g0Var == null || !g0Var.h() || (ViewConfiguration.get(this.f2216f).hasPermanentMenuKey() && !this.f2222m.a())) {
            C0033j H = H(0);
            H.f2255n = true;
            A(H, false);
            L(H, null);
            return;
        }
        Window.Callback I = I();
        if (this.f2222m.b()) {
            this.f2222m.d();
            if (this.N) {
                return;
            }
            I.onPanelClosed(108, H(0).f2249h);
            return;
        }
        if (I == null || this.N) {
            return;
        }
        if (this.U && (1 & this.V) != 0) {
            View decorView = this.g.getDecorView();
            b bVar = this.W;
            decorView.removeCallbacks(bVar);
            bVar.run();
        }
        C0033j H2 = H(0);
        androidx.appcompat.view.menu.f fVar2 = H2.f2249h;
        if (fVar2 == null || H2.o || !I.onPreparePanel(0, H2.g, fVar2)) {
            return;
        }
        I.onMenuOpened(108, H2.f2249h);
        this.f2222m.e();
    }

    @Override // d.i
    public final void c(View view, ViewGroup.LayoutParams layoutParams) {
        E();
        ((ViewGroup) this.f2229w.findViewById(R.id.content)).addView(view, layoutParams);
        this.f2217h.c.onContentChanged();
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x01ba  */
    @Override // d.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.content.Context d(android.content.Context r10) {
        /*
            Method dump skipped, instructions count: 521
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d.j.d(android.content.Context):android.content.Context");
    }

    @Override // d.i
    public final <T extends View> T e(int i4) {
        E();
        return (T) this.g.findViewById(i4);
    }

    @Override // d.i
    public final int f() {
        return this.O;
    }

    @Override // d.i
    public final MenuInflater g() {
        if (this.f2220k == null) {
            J();
            v vVar = this.f2219j;
            this.f2220k = new i.f(vVar != null ? vVar.c() : this.f2216f);
        }
        return this.f2220k;
    }

    @Override // d.i
    public final void h() {
        LayoutInflater from = LayoutInflater.from(this.f2216f);
        if (from.getFactory() != null) {
            if (from.getFactory2() instanceof j) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
            return;
        }
        from.setFactory2(this);
        if (Build.VERSION.SDK_INT < 21) {
            LayoutInflater.Factory factory = from.getFactory();
            if (factory instanceof LayoutInflater.Factory2) {
                g0.f.a(from, (LayoutInflater.Factory2) factory);
            } else {
                g0.f.a(from, this);
            }
        }
    }

    @Override // d.i
    public final void i() {
        J();
        this.V |= 1;
        if (this.U) {
            return;
        }
        View decorView = this.g.getDecorView();
        WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
        decorView.postOnAnimation(this.W);
        this.U = true;
    }

    @Override // d.i
    public final void j() {
        if (this.B && this.v) {
            J();
            v vVar = this.f2219j;
            if (vVar != null) {
                vVar.f(vVar.f2287a.getResources().getBoolean(2130968576));
            }
        }
        androidx.appcompat.widget.j a4 = androidx.appcompat.widget.j.a();
        Context context = this.f2216f;
        synchronized (a4) {
            a4.f518a.k(context);
        }
        w(false);
    }

    @Override // d.i
    public final void k() {
        String str;
        this.K = true;
        w(false);
        F();
        Object obj = this.f2215e;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    str = w.g.c(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e4) {
                    throw new IllegalArgumentException(e4);
                }
            } catch (IllegalArgumentException unused) {
                str = null;
            }
            if (str != null) {
                v vVar = this.f2219j;
                if (vVar == null) {
                    this.X = true;
                } else {
                    vVar.e(true);
                }
            }
            synchronized (d.i.f2206d) {
                d.i.p(this);
                d.i.c.add(new WeakReference<>(this));
            }
        }
        this.L = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    @Override // d.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f2215e
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 == 0) goto L11
            java.lang.Object r0 = d.i.f2206d
            monitor-enter(r0)
            d.i.p(r3)     // Catch: java.lang.Throwable -> Le
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            goto L11
        Le:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            throw r1
        L11:
            boolean r0 = r3.U
            if (r0 == 0) goto L20
            android.view.Window r0 = r3.g
            android.view.View r0 = r0.getDecorView()
            d.j$b r1 = r3.W
            r0.removeCallbacks(r1)
        L20:
            r0 = 0
            r3.M = r0
            r0 = 1
            r3.N = r0
            int r0 = r3.O
            r1 = -100
            if (r0 == r1) goto L50
            java.lang.Object r0 = r3.f2215e
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L50
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r0 = r0.isChangingConfigurations()
            if (r0 == 0) goto L50
            n.h<java.lang.String, java.lang.Integer> r0 = d.j.f2207c0
            java.lang.Object r1 = r3.f2215e
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            int r2 = r3.O
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            goto L5f
        L50:
            n.h<java.lang.String, java.lang.Integer> r0 = d.j.f2207c0
            java.lang.Object r1 = r3.f2215e
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            r0.remove(r1)
        L5f:
            d.j$h r0 = r3.S
            if (r0 == 0) goto L66
            r0.a()
        L66:
            d.j$f r0 = r3.T
            if (r0 == 0) goto L6d
            r0.a()
        L6d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: d.j.l():void");
    }

    @Override // d.i
    public final void m() {
        J();
        v vVar = this.f2219j;
        if (vVar != null) {
            vVar.f2303u = true;
        }
    }

    @Override // d.i
    public final void n() {
        this.M = true;
        w(true);
    }

    @Override // d.i
    public final void o() {
        this.M = false;
        J();
        v vVar = this.f2219j;
        if (vVar != null) {
            vVar.f2303u = false;
            i.g gVar = vVar.t;
            if (gVar != null) {
                gVar.a();
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x01e3, code lost:
    
        if (r13.equals("MultiAutoCompleteTextView") == false) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d5, code lost:
    
        if (((org.xmlpull.v1.XmlPullParser) r15).getDepth() > 1) goto L60;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02b9 A[Catch: all -> 0x02c3, Exception -> 0x02c9, TRY_ENTER, TRY_LEAVE, TryCatch #5 {Exception -> 0x02c9, all -> 0x02c3, blocks: (B:90:0x0292, B:93:0x029f, B:95:0x02a3, B:103:0x02b9), top: B:89:0x0292 }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a0 A[LOOP:0: B:22:0x0079->B:28:0x00a0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a5 A[EDGE_INSN: B:29:0x00a5->B:30:0x00a5 BREAK  A[LOOP:0: B:22:0x0079->B:28:0x00a0], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0109 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0280 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x029e  */
    @Override // android.view.LayoutInflater.Factory2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onCreateView(android.view.View r12, java.lang.String r13, android.content.Context r14, android.util.AttributeSet r15) {
        /*
            Method dump skipped, instructions count: 852
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d.j.onCreateView(android.view.View, java.lang.String, android.content.Context, android.util.AttributeSet):android.view.View");
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // d.i
    public final boolean q(int i4) {
        if (i4 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i4 = 108;
        } else if (i4 == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i4 = 109;
        }
        if (this.F && i4 == 108) {
            return false;
        }
        if (this.B && i4 == 1) {
            this.B = false;
        }
        if (i4 == 1) {
            O();
            this.F = true;
            return true;
        }
        if (i4 == 2) {
            O();
            this.f2232z = true;
            return true;
        }
        if (i4 == 5) {
            O();
            this.A = true;
            return true;
        }
        if (i4 == 10) {
            O();
            this.D = true;
            return true;
        }
        if (i4 == 108) {
            O();
            this.B = true;
            return true;
        }
        if (i4 != 109) {
            return this.g.requestFeature(i4);
        }
        O();
        this.C = true;
        return true;
    }

    @Override // d.i
    public final void r(int i4) {
        E();
        ViewGroup viewGroup = (ViewGroup) this.f2229w.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f2216f).inflate(i4, viewGroup);
        this.f2217h.c.onContentChanged();
    }

    @Override // d.i
    public final void s(View view) {
        E();
        ViewGroup viewGroup = (ViewGroup) this.f2229w.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f2217h.c.onContentChanged();
    }

    @Override // d.i
    public final void t(View view, ViewGroup.LayoutParams layoutParams) {
        E();
        ViewGroup viewGroup = (ViewGroup) this.f2229w.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f2217h.c.onContentChanged();
    }

    @Override // d.i
    public final void u(int i4) {
        this.P = i4;
    }

    @Override // d.i
    public final void v(CharSequence charSequence) {
        this.f2221l = charSequence;
        g0 g0Var = this.f2222m;
        if (g0Var != null) {
            g0Var.setWindowTitle(charSequence);
            return;
        }
        v vVar = this.f2219j;
        if (vVar != null) {
            vVar.f2290e.setWindowTitle(charSequence);
            return;
        }
        TextView textView = this.f2230x;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00bc, code lost:
    
        if (w.d.a(r13) == false) goto L54;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean w(boolean r17) {
        /*
            Method dump skipped, instructions count: 548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d.j.w(boolean):boolean");
    }

    public final void x(Window window) {
        int resourceId;
        Drawable g4;
        if (this.g != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof e) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        e eVar = new e(callback);
        this.f2217h = eVar;
        window.setCallback(eVar);
        int[] iArr = f2209e0;
        Context context = this.f2216f;
        Drawable drawable = null;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        if (obtainStyledAttributes.hasValue(0) && (resourceId = obtainStyledAttributes.getResourceId(0, 0)) != 0) {
            androidx.appcompat.widget.j a4 = androidx.appcompat.widget.j.a();
            synchronized (a4) {
                g4 = a4.f518a.g(context, resourceId, true);
            }
            drawable = g4;
        }
        if (drawable != null) {
            window.setBackgroundDrawable(drawable);
        }
        obtainStyledAttributes.recycle();
        this.g = window;
    }

    public final void y(int i4, C0033j c0033j, androidx.appcompat.view.menu.f fVar) {
        if (fVar == null) {
            if (c0033j == null && i4 >= 0) {
                C0033j[] c0033jArr = this.H;
                if (i4 < c0033jArr.length) {
                    c0033j = c0033jArr[i4];
                }
            }
            if (c0033j != null) {
                fVar = c0033j.f2249h;
            }
        }
        if ((c0033j == null || c0033j.f2254m) && !this.N) {
            this.f2217h.c.onPanelClosed(i4, fVar);
        }
    }

    public final void z(androidx.appcompat.view.menu.f fVar) {
        if (this.G) {
            return;
        }
        this.G = true;
        this.f2222m.l();
        Window.Callback I = I();
        if (I != null && !this.N) {
            I.onPanelClosed(108, fVar);
        }
        this.G = false;
    }

    public class e extends i.h {
        public e(Window.Callback callback) {
            super(callback);
        }

        /* JADX WARN: Code restructure failed: missing block: B:69:0x017e, code lost:
        
            if (r12.isLaidOut() != false) goto L68;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final i.e a(android.view.ActionMode.Callback r12) {
            /*
                Method dump skipped, instructions count: 491
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: d.j.e.a(android.view.ActionMode$Callback):i.e");
        }

        @Override // i.h, android.view.Window.Callback
        public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return j.this.C(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0038, code lost:
        
            if (r0 != false) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0065, code lost:
        
            if (r7 != false) goto L30;
         */
        /* JADX WARN: Removed duplicated region for block: B:16:0x006d A[ORIG_RETURN, RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
        @Override // i.h, android.view.Window.Callback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean dispatchKeyShortcutEvent(android.view.KeyEvent r7) {
            /*
                r6 = this;
                boolean r0 = super.dispatchKeyShortcutEvent(r7)
                r1 = 1
                if (r0 != 0) goto L6e
                int r0 = r7.getKeyCode()
                d.j r2 = d.j.this
                r2.J()
                d.v r3 = r2.f2219j
                r4 = 0
                if (r3 == 0) goto L3b
                d.v$d r3 = r3.f2293i
                if (r3 != 0) goto L1a
                goto L37
            L1a:
                androidx.appcompat.view.menu.f r3 = r3.f2311f
                if (r3 == 0) goto L37
                int r5 = r7.getDeviceId()
                android.view.KeyCharacterMap r5 = android.view.KeyCharacterMap.load(r5)
                int r5 = r5.getKeyboardType()
                if (r5 == r1) goto L2e
                r5 = 1
                goto L2f
            L2e:
                r5 = 0
            L2f:
                r3.setQwertyMode(r5)
                boolean r0 = r3.performShortcut(r0, r7, r4)
                goto L38
            L37:
                r0 = 0
            L38:
                if (r0 == 0) goto L3b
                goto L67
            L3b:
                d.j$j r0 = r2.I
                if (r0 == 0) goto L50
                int r3 = r7.getKeyCode()
                boolean r0 = r2.M(r0, r3, r7)
                if (r0 == 0) goto L50
                d.j$j r7 = r2.I
                if (r7 == 0) goto L67
                r7.f2253l = r1
                goto L67
            L50:
                d.j$j r0 = r2.I
                if (r0 != 0) goto L69
                d.j$j r0 = r2.H(r4)
                r2.N(r0, r7)
                int r3 = r7.getKeyCode()
                boolean r7 = r2.M(r0, r3, r7)
                r0.f2252k = r4
                if (r7 == 0) goto L69
            L67:
                r7 = 1
                goto L6a
            L69:
                r7 = 0
            L6a:
                if (r7 == 0) goto L6d
                goto L6e
            L6d:
                r1 = 0
            L6e:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: d.j.e.dispatchKeyShortcutEvent(android.view.KeyEvent):boolean");
        }

        @Override // android.view.Window.Callback
        public final void onContentChanged() {
        }

        @Override // i.h, android.view.Window.Callback
        public final boolean onCreatePanelMenu(int i4, Menu menu) {
            if (i4 != 0 || (menu instanceof androidx.appcompat.view.menu.f)) {
                return super.onCreatePanelMenu(i4, menu);
            }
            return false;
        }

        @Override // i.h, android.view.Window.Callback
        public final boolean onMenuOpened(int i4, Menu menu) {
            super.onMenuOpened(i4, menu);
            j jVar = j.this;
            if (i4 == 108) {
                jVar.J();
                v vVar = jVar.f2219j;
                if (vVar != null) {
                    vVar.b(true);
                }
            } else {
                jVar.getClass();
            }
            return true;
        }

        @Override // i.h, android.view.Window.Callback
        public final void onPanelClosed(int i4, Menu menu) {
            super.onPanelClosed(i4, menu);
            j jVar = j.this;
            if (i4 == 108) {
                jVar.J();
                v vVar = jVar.f2219j;
                if (vVar != null) {
                    vVar.b(false);
                    return;
                }
                return;
            }
            if (i4 != 0) {
                jVar.getClass();
                return;
            }
            C0033j H = jVar.H(i4);
            if (H.f2254m) {
                jVar.A(H, false);
            }
        }

        @Override // i.h, android.view.Window.Callback
        public final boolean onPreparePanel(int i4, View view, Menu menu) {
            androidx.appcompat.view.menu.f fVar = menu instanceof androidx.appcompat.view.menu.f ? (androidx.appcompat.view.menu.f) menu : null;
            if (i4 == 0 && fVar == null) {
                return false;
            }
            if (fVar != null) {
                fVar.f208x = true;
            }
            boolean onPreparePanel = super.onPreparePanel(i4, view, menu);
            if (fVar != null) {
                fVar.f208x = false;
            }
            return onPreparePanel;
        }

        @Override // i.h, android.view.Window.Callback
        public final void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i4) {
            androidx.appcompat.view.menu.f fVar = j.this.H(0).f2249h;
            if (fVar != null) {
                super.onProvideKeyboardShortcuts(list, fVar, i4);
            } else {
                super.onProvideKeyboardShortcuts(list, menu, i4);
            }
        }

        @Override // i.h, android.view.Window.Callback
        public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            if (Build.VERSION.SDK_INT >= 23) {
                return null;
            }
            return j.this.f2228u ? a(callback) : super.onWindowStartingActionMode(callback);
        }

        @Override // i.h, android.view.Window.Callback
        public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i4) {
            return (j.this.f2228u && i4 == 0) ? a(callback) : super.onWindowStartingActionMode(callback, i4);
        }
    }
}
