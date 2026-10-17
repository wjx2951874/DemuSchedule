package d;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.h0;
import d.a;
import d.j;
import g0.b0;
import g0.y;
import g0.z;
import i.a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class v extends d.a implements ActionBarOverlayLayout.d {

    /* renamed from: a, reason: collision with root package name */
    public Context f2287a;

    /* renamed from: b, reason: collision with root package name */
    public Context f2288b;
    public ActionBarOverlayLayout c;

    /* renamed from: d, reason: collision with root package name */
    public ActionBarContainer f2289d;

    /* renamed from: e, reason: collision with root package name */
    public h0 f2290e;

    /* renamed from: f, reason: collision with root package name */
    public ActionBarContextView f2291f;
    public final View g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f2292h;

    /* renamed from: i, reason: collision with root package name */
    public d f2293i;

    /* renamed from: j, reason: collision with root package name */
    public d f2294j;

    /* renamed from: k, reason: collision with root package name */
    public a.InterfaceC0042a f2295k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f2296l;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList<a.b> f2297m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f2298n;
    public int o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f2299p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f2300q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f2301r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f2302s;
    public i.g t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f2303u;
    public boolean v;

    /* renamed from: w, reason: collision with root package name */
    public final a f2304w;

    /* renamed from: x, reason: collision with root package name */
    public final b f2305x;

    /* renamed from: y, reason: collision with root package name */
    public final c f2306y;

    /* renamed from: z, reason: collision with root package name */
    public static final AccelerateInterpolator f2286z = new AccelerateInterpolator();
    public static final DecelerateInterpolator A = new DecelerateInterpolator();

    public class a extends androidx.navigation.s {
        public a() {
        }

        @Override // g0.a0
        public final void a() {
            View view;
            v vVar = v.this;
            if (vVar.f2299p && (view = vVar.g) != null) {
                view.setTranslationY(0.0f);
                vVar.f2289d.setTranslationY(0.0f);
            }
            vVar.f2289d.setVisibility(8);
            vVar.f2289d.setTransitioning(false);
            vVar.t = null;
            a.InterfaceC0042a interfaceC0042a = vVar.f2295k;
            if (interfaceC0042a != null) {
                interfaceC0042a.c(vVar.f2294j);
                vVar.f2294j = null;
                vVar.f2295k = null;
            }
            ActionBarOverlayLayout actionBarOverlayLayout = vVar.c;
            if (actionBarOverlayLayout != null) {
                g0.s.p(actionBarOverlayLayout);
            }
        }
    }

    public class b extends androidx.navigation.s {
        public b() {
        }

        @Override // g0.a0
        public final void a() {
            v vVar = v.this;
            vVar.t = null;
            vVar.f2289d.requestLayout();
        }
    }

    public class c implements b0 {
        public c() {
        }
    }

    public class d extends i.a implements f.a {

        /* renamed from: e, reason: collision with root package name */
        public final Context f2310e;

        /* renamed from: f, reason: collision with root package name */
        public final androidx.appcompat.view.menu.f f2311f;
        public a.InterfaceC0042a g;

        /* renamed from: h, reason: collision with root package name */
        public WeakReference<View> f2312h;

        public d(Context context, j.d dVar) {
            this.f2310e = context;
            this.g = dVar;
            androidx.appcompat.view.menu.f fVar = new androidx.appcompat.view.menu.f(context);
            fVar.f199l = 1;
            this.f2311f = fVar;
            fVar.f193e = this;
        }

        @Override // androidx.appcompat.view.menu.f.a
        public final boolean a(androidx.appcompat.view.menu.f fVar, MenuItem menuItem) {
            a.InterfaceC0042a interfaceC0042a = this.g;
            if (interfaceC0042a != null) {
                return interfaceC0042a.a(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.f.a
        public final void b(androidx.appcompat.view.menu.f fVar) {
            if (this.g == null) {
                return;
            }
            i();
            androidx.appcompat.widget.c cVar = v.this.f2291f.f407f;
            if (cVar != null) {
                cVar.n();
            }
        }

        @Override // i.a
        public final void c() {
            v vVar = v.this;
            if (vVar.f2293i != this) {
                return;
            }
            if (!vVar.f2300q) {
                this.g.c(this);
            } else {
                vVar.f2294j = this;
                vVar.f2295k = this.g;
            }
            this.g = null;
            vVar.a(false);
            ActionBarContextView actionBarContextView = vVar.f2291f;
            if (actionBarContextView.f270m == null) {
                actionBarContextView.h();
            }
            vVar.f2290e.p().sendAccessibilityEvent(32);
            vVar.c.setHideOnContentScrollEnabled(vVar.v);
            vVar.f2293i = null;
        }

        @Override // i.a
        public final View d() {
            WeakReference<View> weakReference = this.f2312h;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // i.a
        public final androidx.appcompat.view.menu.f e() {
            return this.f2311f;
        }

        @Override // i.a
        public final MenuInflater f() {
            return new i.f(this.f2310e);
        }

        @Override // i.a
        public final CharSequence g() {
            return v.this.f2291f.getSubtitle();
        }

        @Override // i.a
        public final CharSequence h() {
            return v.this.f2291f.getTitle();
        }

        @Override // i.a
        public final void i() {
            if (v.this.f2293i != this) {
                return;
            }
            androidx.appcompat.view.menu.f fVar = this.f2311f;
            fVar.w();
            try {
                this.g.d(this, fVar);
            } finally {
                fVar.v();
            }
        }

        @Override // i.a
        public final boolean j() {
            return v.this.f2291f.f276u;
        }

        @Override // i.a
        public final void k(View view) {
            v.this.f2291f.setCustomView(view);
            this.f2312h = new WeakReference<>(view);
        }

        @Override // i.a
        public final void l(int i4) {
            m(v.this.f2287a.getResources().getString(i4));
        }

        @Override // i.a
        public final void m(CharSequence charSequence) {
            v.this.f2291f.setSubtitle(charSequence);
        }

        @Override // i.a
        public final void n(int i4) {
            o(v.this.f2287a.getResources().getString(i4));
        }

        @Override // i.a
        public final void o(CharSequence charSequence) {
            v.this.f2291f.setTitle(charSequence);
        }

        @Override // i.a
        public final void p(boolean z3) {
            this.f2611d = z3;
            v.this.f2291f.setTitleOptional(z3);
        }
    }

    public v(Activity activity, boolean z3) {
        new ArrayList();
        this.f2297m = new ArrayList<>();
        this.o = 0;
        this.f2299p = true;
        this.f2302s = true;
        this.f2304w = new a();
        this.f2305x = new b();
        this.f2306y = new c();
        View decorView = activity.getWindow().getDecorView();
        d(decorView);
        if (z3) {
            return;
        }
        this.g = decorView.findViewById(R.id.content);
    }

    public v(Dialog dialog) {
        new ArrayList();
        this.f2297m = new ArrayList<>();
        this.o = 0;
        this.f2299p = true;
        this.f2302s = true;
        this.f2304w = new a();
        this.f2305x = new b();
        this.f2306y = new c();
        d(dialog.getWindow().getDecorView());
    }

    public final void a(boolean z3) {
        z k4;
        z e4;
        if (z3) {
            if (!this.f2301r) {
                this.f2301r = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                g(false);
            }
        } else if (this.f2301r) {
            this.f2301r = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            g(false);
        }
        ActionBarContainer actionBarContainer = this.f2289d;
        WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
        if (!actionBarContainer.isLaidOut()) {
            if (z3) {
                this.f2290e.m(4);
                this.f2291f.setVisibility(0);
                return;
            } else {
                this.f2290e.m(0);
                this.f2291f.setVisibility(8);
                return;
            }
        }
        if (z3) {
            e4 = this.f2290e.k(100L, 4);
            k4 = this.f2291f.e(200L, 0);
        } else {
            k4 = this.f2290e.k(200L, 0);
            e4 = this.f2291f.e(100L, 8);
        }
        i.g gVar = new i.g();
        ArrayList<z> arrayList = gVar.f2654a;
        arrayList.add(e4);
        View view = e4.f2547a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = k4.f2547a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(k4);
        gVar.b();
    }

    public final void b(boolean z3) {
        if (z3 == this.f2296l) {
            return;
        }
        this.f2296l = z3;
        ArrayList<a.b> arrayList = this.f2297m;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            arrayList.get(i4).a();
        }
    }

    public final Context c() {
        if (this.f2288b == null) {
            TypedValue typedValue = new TypedValue();
            this.f2287a.getTheme().resolveAttribute(2130903051, typedValue, true);
            int i4 = typedValue.resourceId;
            if (i4 != 0) {
                this.f2288b = new ContextThemeWrapper(this.f2287a, i4);
            } else {
                this.f2288b = this.f2287a;
            }
        }
        return this.f2288b;
    }

    public final void d(View view) {
        h0 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(2131230882);
        this.c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback findViewById = view.findViewById(2131230768);
        if (findViewById instanceof h0) {
            wrapper = (h0) findViewById;
        } else {
            if (!(findViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(findViewById != null ? findViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) findViewById).getWrapper();
        }
        this.f2290e = wrapper;
        this.f2291f = (ActionBarContextView) view.findViewById(2131230776);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(2131230770);
        this.f2289d = actionBarContainer;
        h0 h0Var = this.f2290e;
        if (h0Var == null || this.f2291f == null || actionBarContainer == null) {
            throw new IllegalStateException(v.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
        }
        this.f2287a = h0Var.c();
        if ((this.f2290e.l() & 4) != 0) {
            this.f2292h = true;
        }
        Context context = this.f2287a;
        if (context.getApplicationInfo().targetSdkVersion < 14) {
        }
        this.f2290e.o();
        f(context.getResources().getBoolean(2130968576));
        TypedArray obtainStyledAttributes = this.f2287a.obtainStyledAttributes(null, androidx.navigation.s.f1206i, 2130903046, 0);
        if (obtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (!actionBarOverlayLayout2.f282j) {
                throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
            }
            this.v = true;
            actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            float f4 = dimensionPixelSize;
            ActionBarContainer actionBarContainer2 = this.f2289d;
            WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
            if (Build.VERSION.SDK_INT >= 21) {
                actionBarContainer2.setElevation(f4);
            }
        }
        obtainStyledAttributes.recycle();
    }

    public final void e(boolean z3) {
        if (this.f2292h) {
            return;
        }
        int i4 = z3 ? 4 : 0;
        int l4 = this.f2290e.l();
        this.f2292h = true;
        this.f2290e.v((i4 & 4) | (l4 & (-5)));
    }

    public final void f(boolean z3) {
        this.f2298n = z3;
        if (z3) {
            this.f2289d.setTabContainer(null);
            this.f2290e.j();
        } else {
            this.f2290e.j();
            this.f2289d.setTabContainer(null);
        }
        this.f2290e.q();
        h0 h0Var = this.f2290e;
        boolean z4 = this.f2298n;
        h0Var.u(false);
        ActionBarOverlayLayout actionBarOverlayLayout = this.c;
        boolean z5 = this.f2298n;
        actionBarOverlayLayout.setHasNonEmbeddedTabs(false);
    }

    public final void g(boolean z3) {
        boolean z4 = this.f2301r || !this.f2300q;
        View view = this.g;
        c cVar = this.f2306y;
        if (!z4) {
            if (this.f2302s) {
                this.f2302s = false;
                i.g gVar = this.t;
                if (gVar != null) {
                    gVar.a();
                }
                int i4 = this.o;
                a aVar = this.f2304w;
                if (i4 != 0 || (!this.f2303u && !z3)) {
                    aVar.a();
                    return;
                }
                this.f2289d.setAlpha(1.0f);
                this.f2289d.setTransitioning(true);
                i.g gVar2 = new i.g();
                float f4 = -this.f2289d.getHeight();
                if (z3) {
                    this.f2289d.getLocationInWindow(new int[]{0, 0});
                    f4 -= r12[1];
                }
                z a4 = g0.s.a(this.f2289d);
                a4.e(f4);
                View view2 = a4.f2547a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(cVar != null ? new y(cVar, view2) : null);
                }
                boolean z5 = gVar2.f2657e;
                ArrayList<z> arrayList = gVar2.f2654a;
                if (!z5) {
                    arrayList.add(a4);
                }
                if (this.f2299p && view != null) {
                    z a5 = g0.s.a(view);
                    a5.e(f4);
                    if (!gVar2.f2657e) {
                        arrayList.add(a5);
                    }
                }
                AccelerateInterpolator accelerateInterpolator = f2286z;
                boolean z6 = gVar2.f2657e;
                if (!z6) {
                    gVar2.c = accelerateInterpolator;
                }
                if (!z6) {
                    gVar2.f2655b = 250L;
                }
                if (!z6) {
                    gVar2.f2656d = aVar;
                }
                this.t = gVar2;
                gVar2.b();
                return;
            }
            return;
        }
        if (this.f2302s) {
            return;
        }
        this.f2302s = true;
        i.g gVar3 = this.t;
        if (gVar3 != null) {
            gVar3.a();
        }
        this.f2289d.setVisibility(0);
        int i5 = this.o;
        b bVar = this.f2305x;
        if (i5 == 0 && (this.f2303u || z3)) {
            this.f2289d.setTranslationY(0.0f);
            float f5 = -this.f2289d.getHeight();
            if (z3) {
                this.f2289d.getLocationInWindow(new int[]{0, 0});
                f5 -= r12[1];
            }
            this.f2289d.setTranslationY(f5);
            i.g gVar4 = new i.g();
            z a6 = g0.s.a(this.f2289d);
            a6.e(0.0f);
            View view3 = a6.f2547a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(cVar != null ? new y(cVar, view3) : null);
            }
            boolean z7 = gVar4.f2657e;
            ArrayList<z> arrayList2 = gVar4.f2654a;
            if (!z7) {
                arrayList2.add(a6);
            }
            if (this.f2299p && view != null) {
                view.setTranslationY(f5);
                z a7 = g0.s.a(view);
                a7.e(0.0f);
                if (!gVar4.f2657e) {
                    arrayList2.add(a7);
                }
            }
            DecelerateInterpolator decelerateInterpolator = A;
            boolean z8 = gVar4.f2657e;
            if (!z8) {
                gVar4.c = decelerateInterpolator;
            }
            if (!z8) {
                gVar4.f2655b = 250L;
            }
            if (!z8) {
                gVar4.f2656d = bVar;
            }
            this.t = gVar4;
            gVar4.b();
        } else {
            this.f2289d.setAlpha(1.0f);
            this.f2289d.setTranslationY(0.0f);
            if (this.f2299p && view != null) {
                view.setTranslationY(0.0f);
            }
            bVar.a();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.c;
        if (actionBarOverlayLayout != null) {
            g0.s.p(actionBarOverlayLayout);
        }
    }
}
