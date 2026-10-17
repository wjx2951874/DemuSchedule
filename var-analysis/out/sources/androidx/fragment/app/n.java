package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.d;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import p0.a;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class n implements ComponentCallbacks, View.OnCreateContextMenuListener, androidx.lifecycle.h, androidx.lifecycle.s, androidx.savedstate.c {
    public static final Object T = new Object();
    public boolean A;
    public boolean B;
    public boolean C;
    public final boolean D;
    public boolean E;
    public ViewGroup F;
    public View G;
    public boolean H;
    public boolean I;
    public b J;
    public boolean K;
    public boolean L;
    public d.c M;
    public androidx.lifecycle.i N;
    public o0 O;
    public final androidx.lifecycle.l<androidx.lifecycle.h> P;
    public androidx.savedstate.b Q;
    public final int R;
    public final ArrayList<d> S;
    public int c;

    /* renamed from: d, reason: collision with root package name */
    public Bundle f961d;

    /* renamed from: e, reason: collision with root package name */
    public SparseArray<Parcelable> f962e;

    /* renamed from: f, reason: collision with root package name */
    public Bundle f963f;
    public String g;

    /* renamed from: h, reason: collision with root package name */
    public Bundle f964h;

    /* renamed from: i, reason: collision with root package name */
    public n f965i;

    /* renamed from: j, reason: collision with root package name */
    public String f966j;

    /* renamed from: k, reason: collision with root package name */
    public int f967k;

    /* renamed from: l, reason: collision with root package name */
    public Boolean f968l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f969m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f970n;
    public boolean o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f971p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f972q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f973r;

    /* renamed from: s, reason: collision with root package name */
    public int f974s;
    public z t;

    /* renamed from: u, reason: collision with root package name */
    public w<?> f975u;
    public a0 v;

    /* renamed from: w, reason: collision with root package name */
    public n f976w;

    /* renamed from: x, reason: collision with root package name */
    public int f977x;

    /* renamed from: y, reason: collision with root package name */
    public int f978y;

    /* renamed from: z, reason: collision with root package name */
    public String f979z;

    public class a extends androidx.activity.result.c {
        public a() {
        }

        @Override // androidx.activity.result.c
        public final View h(int i4) {
            n nVar = n.this;
            View view = nVar.G;
            if (view != null) {
                return view.findViewById(i4);
            }
            throw new IllegalStateException("Fragment " + nVar + " does not have a view");
        }

        @Override // androidx.activity.result.c
        public final boolean l() {
            return n.this.G != null;
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public boolean f980a;

        /* renamed from: b, reason: collision with root package name */
        public int f981b;
        public int c;

        /* renamed from: d, reason: collision with root package name */
        public int f982d;

        /* renamed from: e, reason: collision with root package name */
        public int f983e;

        /* renamed from: f, reason: collision with root package name */
        public int f984f;
        public ArrayList<String> g;

        /* renamed from: h, reason: collision with root package name */
        public ArrayList<String> f985h;

        /* renamed from: i, reason: collision with root package name */
        public final Object f986i;

        /* renamed from: j, reason: collision with root package name */
        public final Object f987j;

        /* renamed from: k, reason: collision with root package name */
        public final Object f988k;

        /* renamed from: l, reason: collision with root package name */
        public float f989l;

        /* renamed from: m, reason: collision with root package name */
        public View f990m;

        public b() {
            Object obj = n.T;
            this.f986i = obj;
            this.f987j = obj;
            this.f988k = obj;
            this.f989l = 1.0f;
            this.f990m = null;
        }
    }

    public static class c extends RuntimeException {
        public c(String str, Exception exc) {
            super(str, exc);
        }
    }

    public static abstract class d {
        public abstract void a();
    }

    public n() {
        this.c = -1;
        this.g = UUID.randomUUID().toString();
        this.f966j = null;
        this.f968l = null;
        this.v = new a0();
        this.D = true;
        this.I = true;
        this.M = d.c.RESUMED;
        this.P = new androidx.lifecycle.l<>();
        new AtomicInteger();
        this.S = new ArrayList<>();
        this.N = new androidx.lifecycle.i(this);
        this.Q = new androidx.savedstate.b(this);
    }

    public n(int i4) {
        this();
        this.R = i4;
    }

    public void A(boolean z3) {
    }

    public void B() {
        this.E = true;
    }

    public void C(Bundle bundle) {
    }

    public void D() {
        this.E = true;
    }

    public void E() {
        this.E = true;
    }

    public void F(View view) {
    }

    public void G(Bundle bundle) {
        this.E = true;
    }

    public void H(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.v.P();
        this.f973r = true;
        this.O = new o0(g());
        View v = v(layoutInflater, viewGroup, bundle);
        this.G = v;
        if (v == null) {
            if (this.O.f992d != null) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.O = null;
        } else {
            this.O.e();
            this.G.setTag(2131231268, this.O);
            this.G.setTag(2131231270, this.O);
            this.G.setTag(2131231269, this.O);
            this.P.h(this.O);
        }
    }

    public final void I() {
        this.v.t(1);
        if (this.G != null) {
            o0 o0Var = this.O;
            o0Var.e();
            if (o0Var.f992d.f1089b.a(d.c.CREATED)) {
                this.O.c(d.b.ON_DESTROY);
            }
        }
        this.c = 1;
        this.E = false;
        w();
        if (!this.E) {
            throw new w0("Fragment " + this + " did not call through to super.onDestroyView()");
        }
        n.i<a.C0059a> iVar = ((a.b) new androidx.lifecycle.q(g(), a.b.c).a(a.b.class)).f3290b;
        int f4 = iVar.f();
        for (int i4 = 0; i4 < f4; i4++) {
            iVar.g(i4).getClass();
        }
        this.f973r = false;
    }

    public final void J() {
        onLowMemory();
        this.v.m();
    }

    public final void K(boolean z3) {
        this.v.n(z3);
    }

    public final void L(boolean z3) {
        this.v.r(z3);
    }

    public final boolean M() {
        if (this.A) {
            return false;
        }
        return false | this.v.s();
    }

    public final q N() {
        q h4 = h();
        if (h4 != null) {
            return h4;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    public final Context O() {
        Context k4 = k();
        if (k4 != null) {
            return k4;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    public final View P() {
        View view = this.G;
        if (view != null) {
            return view;
        }
        throw new IllegalStateException("Fragment " + this + " did not return a View from onCreateView() or this was called before onCreateView().");
    }

    public final void Q(int i4, int i5, int i6, int i7) {
        if (this.J == null && i4 == 0 && i5 == 0 && i6 == 0 && i7 == 0) {
            return;
        }
        f().f981b = i4;
        f().c = i5;
        f().f982d = i6;
        f().f983e = i7;
    }

    public final void R(Bundle bundle) {
        z zVar = this.t;
        if (zVar != null) {
            if (zVar == null ? false : zVar.N()) {
                throw new IllegalStateException("Fragment already added and state has been saved");
            }
        }
        this.f964h = bundle;
    }

    public final void S(@SuppressLint({"UnknownNullness"}) Intent intent) {
        w<?> wVar = this.f975u;
        if (wVar != null) {
            Object obj = x.a.f3868a;
            wVar.f1023d.startActivity(intent, null);
        } else {
            throw new IllegalStateException("Fragment " + this + " not attached to Activity");
        }
    }

    @Override // androidx.savedstate.c
    public final androidx.savedstate.a b() {
        return this.Q.f1561b;
    }

    public androidx.activity.result.c c() {
        return new a();
    }

    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2;
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.f977x));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.f978y));
        printWriter.print(" mTag=");
        printWriter.println(this.f979z);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.c);
        printWriter.print(" mWho=");
        printWriter.print(this.g);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.f974s);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.f969m);
        printWriter.print(" mRemoving=");
        printWriter.print(this.f970n);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.o);
        printWriter.print(" mInLayout=");
        printWriter.println(this.f971p);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.A);
        printWriter.print(" mDetached=");
        printWriter.print(this.B);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.D);
        printWriter.print(" mHasMenu=");
        printWriter.println(false);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.C);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.I);
        if (this.t != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.t);
        }
        if (this.f975u != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.f975u);
        }
        if (this.f976w != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.f976w);
        }
        if (this.f964h != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.f964h);
        }
        if (this.f961d != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.f961d);
        }
        if (this.f962e != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.f962e);
        }
        if (this.f963f != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.f963f);
        }
        n nVar = this.f965i;
        if (nVar == null) {
            z zVar = this.t;
            nVar = (zVar == null || (str2 = this.f966j) == null) ? null : zVar.C(str2);
        }
        if (nVar != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(nVar);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.f967k);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        b bVar = this.J;
        printWriter.println(bVar == null ? false : bVar.f980a);
        b bVar2 = this.J;
        if ((bVar2 == null ? 0 : bVar2.f981b) != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            b bVar3 = this.J;
            printWriter.println(bVar3 == null ? 0 : bVar3.f981b);
        }
        b bVar4 = this.J;
        if ((bVar4 == null ? 0 : bVar4.c) != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            b bVar5 = this.J;
            printWriter.println(bVar5 == null ? 0 : bVar5.c);
        }
        b bVar6 = this.J;
        if ((bVar6 == null ? 0 : bVar6.f982d) != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            b bVar7 = this.J;
            printWriter.println(bVar7 == null ? 0 : bVar7.f982d);
        }
        b bVar8 = this.J;
        if ((bVar8 == null ? 0 : bVar8.f983e) != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            b bVar9 = this.J;
            printWriter.println(bVar9 != null ? bVar9.f983e : 0);
        }
        if (this.F != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.F);
        }
        if (this.G != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.G);
        }
        b bVar10 = this.J;
        if (bVar10 != null) {
            bVar10.getClass();
        }
        if (k() != null) {
            new p0.a(this, g()).m(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.v + ":");
        this.v.v(p.g.a(str, "  "), fileDescriptor, printWriter, strArr);
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    public final b f() {
        if (this.J == null) {
            this.J = new b();
        }
        return this.J;
    }

    @Override // androidx.lifecycle.s
    public final androidx.lifecycle.r g() {
        if (this.t == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (l() == 1) {
            throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        }
        HashMap<String, androidx.lifecycle.r> hashMap = this.t.F.f876d;
        androidx.lifecycle.r rVar = hashMap.get(this.g);
        if (rVar != null) {
            return rVar;
        }
        androidx.lifecycle.r rVar2 = new androidx.lifecycle.r();
        hashMap.put(this.g, rVar2);
        return rVar2;
    }

    public final q h() {
        w<?> wVar = this.f975u;
        if (wVar == null) {
            return null;
        }
        return (q) wVar.c;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public final z i() {
        if (this.f975u != null) {
            return this.v;
        }
        throw new IllegalStateException("Fragment " + this + " has not been attached yet.");
    }

    @Override // androidx.lifecycle.h
    public final androidx.lifecycle.i j() {
        return this.N;
    }

    public final Context k() {
        w<?> wVar = this.f975u;
        if (wVar == null) {
            return null;
        }
        return wVar.f1023d;
    }

    public final int l() {
        d.c cVar = this.M;
        return (cVar == d.c.INITIALIZED || this.f976w == null) ? cVar.ordinal() : Math.min(cVar.ordinal(), this.f976w.l());
    }

    public final z m() {
        z zVar = this.t;
        if (zVar != null) {
            return zVar;
        }
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    public final Object n() {
        Object obj;
        b bVar = this.J;
        if (bVar == null || (obj = bVar.f987j) == T) {
            return null;
        }
        return obj;
    }

    public final Object o() {
        Object obj;
        b bVar = this.J;
        if (bVar == null || (obj = bVar.f986i) == T) {
            return null;
        }
        return obj;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.E = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        N().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.E = true;
    }

    public final Object p() {
        Object obj;
        b bVar = this.J;
        if (bVar == null || (obj = bVar.f988k) == T) {
            return null;
        }
        return obj;
    }

    public final String q(int i4) {
        return O().getResources().getString(i4);
    }

    @Deprecated
    public final void r(int i4, int i5, Intent intent) {
        if (z.J(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i4 + " resultCode: " + i5 + " data: " + intent);
        }
    }

    public void s(Context context) {
        this.E = true;
        w<?> wVar = this.f975u;
        if ((wVar == null ? null : wVar.c) != null) {
            this.E = true;
        }
    }

    @Deprecated
    public void t(n nVar) {
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.g);
        if (this.f977x != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f977x));
        }
        if (this.f979z != null) {
            sb.append(" tag=");
            sb.append(this.f979z);
        }
        sb.append(")");
        return sb.toString();
    }

    public void u(Bundle bundle) {
        Parcelable parcelable;
        this.E = true;
        if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
            this.v.U(parcelable);
            a0 a0Var = this.v;
            a0Var.f1048y = false;
            a0Var.f1049z = false;
            a0Var.F.g = false;
            a0Var.t(1);
        }
        a0 a0Var2 = this.v;
        if (a0Var2.f1039m >= 1) {
            return;
        }
        a0Var2.f1048y = false;
        a0Var2.f1049z = false;
        a0Var2.F.g = false;
        a0Var2.t(1);
    }

    public View v(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i4 = this.R;
        if (i4 != 0) {
            return layoutInflater.inflate(i4, viewGroup, false);
        }
        return null;
    }

    public void w() {
        this.E = true;
    }

    public void x() {
        this.E = true;
    }

    public LayoutInflater y(Bundle bundle) {
        w<?> wVar = this.f975u;
        if (wVar == null) {
            throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        }
        LayoutInflater n4 = wVar.n();
        x xVar = this.v.f1033f;
        n4.setFactory2(xVar);
        if (Build.VERSION.SDK_INT < 21) {
            LayoutInflater.Factory factory = n4.getFactory();
            if (factory instanceof LayoutInflater.Factory2) {
                g0.f.a(n4, (LayoutInflater.Factory2) factory);
            } else {
                g0.f.a(n4, xVar);
            }
        }
        return n4;
    }

    public void z(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.E = true;
        w<?> wVar = this.f975u;
        if ((wVar == null ? null : wVar.c) != null) {
            this.E = true;
        }
    }
}
