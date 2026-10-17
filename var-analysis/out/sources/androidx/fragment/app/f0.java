package androidx.fragment.app;

import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.n;
import androidx.lifecycle.d;
import com.xiaomi.xms.wearable.node.DataSubscribeResult;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class f0 {

    /* renamed from: a, reason: collision with root package name */
    public final y f896a;

    /* renamed from: b, reason: collision with root package name */
    public final g0 f897b;
    public final n c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f898d = false;

    /* renamed from: e, reason: collision with root package name */
    public int f899e = -1;

    public class a implements View.OnAttachStateChangeListener {
        public final /* synthetic */ View c;

        public a(View view) {
            this.c = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            View view2 = this.c;
            view2.removeOnAttachStateChangeListener(this);
            g0.s.p(view2);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }
    }

    public f0(y yVar, g0 g0Var, n nVar) {
        this.f896a = yVar;
        this.f897b = g0Var;
        this.c = nVar;
    }

    public f0(y yVar, g0 g0Var, n nVar, e0 e0Var) {
        this.f896a = yVar;
        this.f897b = g0Var;
        this.c = nVar;
        nVar.f962e = null;
        nVar.f963f = null;
        nVar.f974s = 0;
        nVar.f971p = false;
        nVar.f969m = false;
        n nVar2 = nVar.f965i;
        nVar.f966j = nVar2 != null ? nVar2.g : null;
        nVar.f965i = null;
        Bundle bundle = e0Var.o;
        nVar.f961d = bundle == null ? new Bundle() : bundle;
    }

    public f0(y yVar, g0 g0Var, ClassLoader classLoader, v vVar, e0 e0Var) {
        this.f896a = yVar;
        this.f897b = g0Var;
        n a4 = vVar.a(e0Var.c);
        this.c = a4;
        Bundle bundle = e0Var.f891l;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        a4.R(bundle);
        a4.g = e0Var.f884d;
        a4.o = e0Var.f885e;
        a4.f972q = true;
        a4.f977x = e0Var.f886f;
        a4.f978y = e0Var.g;
        a4.f979z = e0Var.f887h;
        a4.C = e0Var.f888i;
        a4.f970n = e0Var.f889j;
        a4.B = e0Var.f890k;
        a4.A = e0Var.f892m;
        a4.M = d.c.values()[e0Var.f893n];
        Bundle bundle2 = e0Var.o;
        a4.f961d = bundle2 == null ? new Bundle() : bundle2;
        if (z.J(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + a4);
        }
    }

    public final void a() {
        boolean J = z.J(3);
        n nVar = this.c;
        if (J) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + nVar);
        }
        Bundle bundle = nVar.f961d;
        nVar.v.P();
        nVar.c = 3;
        nVar.E = true;
        if (z.J(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + nVar);
        }
        View view = nVar.G;
        if (view != null) {
            Bundle bundle2 = nVar.f961d;
            SparseArray<Parcelable> sparseArray = nVar.f962e;
            if (sparseArray != null) {
                view.restoreHierarchyState(sparseArray);
                nVar.f962e = null;
            }
            if (nVar.G != null) {
                nVar.O.f993e.a(nVar.f963f);
                nVar.f963f = null;
            }
            nVar.E = false;
            nVar.G(bundle2);
            if (!nVar.E) {
                throw new w0("Fragment " + nVar + " did not call through to super.onViewStateRestored()");
            }
            if (nVar.G != null) {
                nVar.O.c(d.b.ON_CREATE);
            }
        }
        nVar.f961d = null;
        a0 a0Var = nVar.v;
        a0Var.f1048y = false;
        a0Var.f1049z = false;
        a0Var.F.g = false;
        a0Var.t(4);
        this.f896a.a(false);
    }

    public final void b() {
        View view;
        View view2;
        g0 g0Var = this.f897b;
        g0Var.getClass();
        n nVar = this.c;
        ViewGroup viewGroup = nVar.F;
        int i4 = -1;
        if (viewGroup != null) {
            ArrayList arrayList = (ArrayList) g0Var.f903b;
            int indexOf = arrayList.indexOf(nVar);
            int i5 = indexOf - 1;
            while (true) {
                if (i5 < 0) {
                    while (true) {
                        indexOf++;
                        if (indexOf >= arrayList.size()) {
                            break;
                        }
                        n nVar2 = (n) arrayList.get(indexOf);
                        if (nVar2.F == viewGroup && (view = nVar2.G) != null) {
                            i4 = viewGroup.indexOfChild(view);
                            break;
                        }
                    }
                } else {
                    n nVar3 = (n) arrayList.get(i5);
                    if (nVar3.F == viewGroup && (view2 = nVar3.G) != null) {
                        i4 = viewGroup.indexOfChild(view2) + 1;
                        break;
                    }
                    i5--;
                }
            }
        }
        nVar.F.addView(nVar.G, i4);
    }

    public final void c() {
        boolean J = z.J(3);
        n nVar = this.c;
        if (J) {
            Log.d("FragmentManager", "moveto ATTACHED: " + nVar);
        }
        n nVar2 = nVar.f965i;
        f0 f0Var = null;
        g0 g0Var = this.f897b;
        if (nVar2 != null) {
            f0 f0Var2 = (f0) ((HashMap) g0Var.c).get(nVar2.g);
            if (f0Var2 == null) {
                throw new IllegalStateException("Fragment " + nVar + " declared target fragment " + nVar.f965i + " that does not belong to this FragmentManager!");
            }
            nVar.f966j = nVar.f965i.g;
            nVar.f965i = null;
            f0Var = f0Var2;
        } else {
            String str = nVar.f966j;
            if (str != null && (f0Var = (f0) ((HashMap) g0Var.c).get(str)) == null) {
                throw new IllegalStateException("Fragment " + nVar + " declared target fragment " + nVar.f966j + " that does not belong to this FragmentManager!");
            }
        }
        if (f0Var != null) {
            f0Var.k();
        }
        z zVar = nVar.t;
        nVar.f975u = zVar.f1040n;
        nVar.f976w = zVar.f1041p;
        y yVar = this.f896a;
        yVar.g(false);
        ArrayList<n.d> arrayList = nVar.S;
        Iterator<n.d> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        arrayList.clear();
        nVar.v.c(nVar.f975u, nVar.c(), nVar);
        nVar.c = 0;
        nVar.E = false;
        nVar.s(nVar.f975u.f1023d);
        if (!nVar.E) {
            throw new w0("Fragment " + nVar + " did not call through to super.onAttach()");
        }
        Iterator<d0> it2 = nVar.t.f1038l.iterator();
        while (it2.hasNext()) {
            it2.next().c(nVar);
        }
        a0 a0Var = nVar.v;
        a0Var.f1048y = false;
        a0Var.f1049z = false;
        a0Var.F.g = false;
        a0Var.t(0);
        yVar.b(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a2, code lost:
    
        if (r10 != null) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int d() {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.f0.d():int");
    }

    public final void e() {
        Parcelable parcelable;
        boolean J = z.J(3);
        final n nVar = this.c;
        if (J) {
            Log.d("FragmentManager", "moveto CREATED: " + nVar);
        }
        if (nVar.L) {
            Bundle bundle = nVar.f961d;
            if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
                nVar.v.U(parcelable);
                a0 a0Var = nVar.v;
                a0Var.f1048y = false;
                a0Var.f1049z = false;
                a0Var.F.g = false;
                a0Var.t(1);
            }
            nVar.c = 1;
            return;
        }
        y yVar = this.f896a;
        yVar.h(false);
        Bundle bundle2 = nVar.f961d;
        nVar.v.P();
        nVar.c = 1;
        nVar.E = false;
        nVar.N.a(new androidx.lifecycle.f() { // from class: androidx.fragment.app.Fragment$5
            @Override // androidx.lifecycle.f
            public final void c(androidx.lifecycle.h hVar, d.b bVar) {
                View view;
                if (bVar != d.b.ON_STOP || (view = n.this.G) == null) {
                    return;
                }
                view.cancelPendingInputEvents();
            }
        });
        nVar.Q.a(bundle2);
        nVar.u(bundle2);
        nVar.L = true;
        if (nVar.E) {
            nVar.N.e(d.b.ON_CREATE);
            yVar.c(false);
        } else {
            throw new w0("Fragment " + nVar + " did not call through to super.onCreate()");
        }
    }

    public final void f() {
        String str;
        n nVar = this.c;
        if (nVar.o) {
            return;
        }
        if (z.J(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + nVar);
        }
        LayoutInflater y3 = nVar.y(nVar.f961d);
        ViewGroup viewGroup = nVar.F;
        if (viewGroup == null) {
            int i4 = nVar.f978y;
            if (i4 == 0) {
                viewGroup = null;
            } else {
                if (i4 == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + nVar + " for a container view with no id");
                }
                viewGroup = (ViewGroup) nVar.t.o.h(i4);
                if (viewGroup == null && !nVar.f972q) {
                    try {
                        str = nVar.O().getResources().getResourceName(nVar.f978y);
                    } catch (Resources.NotFoundException unused) {
                        str = "unknown";
                    }
                    throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(nVar.f978y) + " (" + str + ") for fragment " + nVar);
                }
            }
        }
        nVar.F = viewGroup;
        nVar.H(y3, viewGroup, nVar.f961d);
        View view = nVar.G;
        if (view != null) {
            view.setSaveFromParentEnabled(false);
            nVar.G.setTag(2131230937, nVar);
            if (viewGroup != null) {
                b();
            }
            if (nVar.A) {
                nVar.G.setVisibility(8);
            }
            View view2 = nVar.G;
            WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
            if (view2.isAttachedToWindow()) {
                g0.s.p(nVar.G);
            } else {
                View view3 = nVar.G;
                view3.addOnAttachStateChangeListener(new a(view3));
            }
            nVar.F(nVar.G);
            nVar.v.t(2);
            this.f896a.m(false);
            int visibility = nVar.G.getVisibility();
            nVar.f().f989l = nVar.G.getAlpha();
            if (nVar.F != null && visibility == 0) {
                View findFocus = nVar.G.findFocus();
                if (findFocus != null) {
                    nVar.f().f990m = findFocus;
                    if (z.J(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + nVar);
                    }
                }
                nVar.G.setAlpha(0.0f);
            }
        }
        nVar.c = 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0103  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g() {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.f0.g():void");
    }

    public final void h() {
        View view;
        boolean J = z.J(3);
        n nVar = this.c;
        if (J) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + nVar);
        }
        ViewGroup viewGroup = nVar.F;
        if (viewGroup != null && (view = nVar.G) != null) {
            viewGroup.removeView(view);
        }
        nVar.I();
        this.f896a.n(false);
        nVar.F = null;
        nVar.G = null;
        nVar.O = null;
        nVar.P.h(null);
        nVar.f971p = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i() {
        /*
            Method dump skipped, instructions count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.f0.i():void");
    }

    public final void j() {
        n nVar = this.c;
        if (nVar.o && nVar.f971p && !nVar.f973r) {
            if (z.J(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + nVar);
            }
            nVar.H(nVar.y(nVar.f961d), null, nVar.f961d);
            View view = nVar.G;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                nVar.G.setTag(2131230937, nVar);
                if (nVar.A) {
                    nVar.G.setVisibility(8);
                }
                nVar.F(nVar.G);
                nVar.v.t(2);
                this.f896a.m(false);
                nVar.c = 2;
            }
        }
    }

    public final void k() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        boolean z3 = this.f898d;
        n nVar = this.c;
        if (z3) {
            if (z.J(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + nVar);
                return;
            }
            return;
        }
        try {
            this.f898d = true;
            while (true) {
                int d4 = d();
                int i4 = nVar.c;
                if (d4 == i4) {
                    if (nVar.K) {
                        if (nVar.G != null && (viewGroup = nVar.F) != null) {
                            s0 f4 = s0.f(viewGroup, nVar.m().H());
                            if (nVar.A) {
                                f4.getClass();
                                if (z.J(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + nVar);
                                }
                                f4.a(3, 1, this);
                            } else {
                                f4.getClass();
                                if (z.J(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + nVar);
                                }
                                f4.a(2, 1, this);
                            }
                        }
                        z zVar = nVar.t;
                        if (zVar != null && nVar.f969m && z.K(nVar)) {
                            zVar.f1047x = true;
                        }
                        nVar.K = false;
                    }
                    return;
                }
                if (d4 <= i4) {
                    switch (i4 - 1) {
                        case -1:
                            i();
                            break;
                        case 0:
                            g();
                            break;
                        case 1:
                            h();
                            nVar.c = 1;
                            break;
                        case 2:
                            nVar.f971p = false;
                            nVar.c = 2;
                            break;
                        case 3:
                            if (z.J(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + nVar);
                            }
                            if (nVar.G != null && nVar.f962e == null) {
                                o();
                            }
                            if (nVar.G != null && (viewGroup3 = nVar.F) != null) {
                                s0 f5 = s0.f(viewGroup3, nVar.m().H());
                                f5.getClass();
                                if (z.J(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + nVar);
                                }
                                f5.a(1, 3, this);
                            }
                            nVar.c = 3;
                            break;
                        case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                            q();
                            break;
                        case 5:
                            nVar.c = 5;
                            break;
                        case 6:
                            l();
                            break;
                    }
                } else {
                    switch (i4 + 1) {
                        case 0:
                            c();
                            break;
                        case 1:
                            e();
                            break;
                        case 2:
                            j();
                            f();
                            break;
                        case 3:
                            a();
                            break;
                        case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                            if (nVar.G != null && (viewGroup2 = nVar.F) != null) {
                                s0 f6 = s0.f(viewGroup2, nVar.m().H());
                                int b4 = u0.b(nVar.G.getVisibility());
                                f6.getClass();
                                if (z.J(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + nVar);
                                }
                                f6.a(b4, 2, this);
                            }
                            nVar.c = 4;
                            break;
                        case 5:
                            p();
                            break;
                        case 6:
                            nVar.c = 6;
                            break;
                        case 7:
                            n();
                            break;
                    }
                }
            }
        } finally {
            this.f898d = false;
        }
    }

    public final void l() {
        boolean J = z.J(3);
        n nVar = this.c;
        if (J) {
            Log.d("FragmentManager", "movefrom RESUMED: " + nVar);
        }
        nVar.v.t(5);
        if (nVar.G != null) {
            nVar.O.c(d.b.ON_PAUSE);
        }
        nVar.N.e(d.b.ON_PAUSE);
        nVar.c = 6;
        nVar.E = true;
        this.f896a.f(false);
    }

    public final void m(ClassLoader classLoader) {
        n nVar = this.c;
        Bundle bundle = nVar.f961d;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        nVar.f962e = nVar.f961d.getSparseParcelableArray("android:view_state");
        nVar.f963f = nVar.f961d.getBundle("android:view_registry_state");
        String string = nVar.f961d.getString("android:target_state");
        nVar.f966j = string;
        if (string != null) {
            nVar.f967k = nVar.f961d.getInt("android:target_req_state", 0);
        }
        boolean z3 = nVar.f961d.getBoolean("android:user_visible_hint", true);
        nVar.I = z3;
        if (z3) {
            return;
        }
        nVar.H = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void n() {
        /*
            Method dump skipped, instructions count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.f0.n():void");
    }

    public final void o() {
        n nVar = this.c;
        if (nVar.G == null) {
            return;
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        nVar.G.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            nVar.f962e = sparseArray;
        }
        Bundle bundle = new Bundle();
        nVar.O.f993e.b(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        nVar.f963f = bundle;
    }

    public final void p() {
        boolean J = z.J(3);
        n nVar = this.c;
        if (J) {
            Log.d("FragmentManager", "moveto STARTED: " + nVar);
        }
        nVar.v.P();
        nVar.v.y(true);
        nVar.c = 5;
        nVar.E = false;
        nVar.D();
        if (!nVar.E) {
            throw new w0("Fragment " + nVar + " did not call through to super.onStart()");
        }
        androidx.lifecycle.i iVar = nVar.N;
        d.b bVar = d.b.ON_START;
        iVar.e(bVar);
        if (nVar.G != null) {
            nVar.O.c(bVar);
        }
        a0 a0Var = nVar.v;
        a0Var.f1048y = false;
        a0Var.f1049z = false;
        a0Var.F.g = false;
        a0Var.t(5);
        this.f896a.k(false);
    }

    public final void q() {
        boolean J = z.J(3);
        n nVar = this.c;
        if (J) {
            Log.d("FragmentManager", "movefrom STARTED: " + nVar);
        }
        a0 a0Var = nVar.v;
        a0Var.f1049z = true;
        a0Var.F.g = true;
        a0Var.t(4);
        if (nVar.G != null) {
            nVar.O.c(d.b.ON_STOP);
        }
        nVar.N.e(d.b.ON_STOP);
        nVar.c = 4;
        nVar.E = false;
        nVar.E();
        if (nVar.E) {
            this.f896a.l(false);
            return;
        }
        throw new w0("Fragment " + nVar + " did not call through to super.onStop()");
    }
}
