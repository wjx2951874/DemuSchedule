package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import androidx.lifecycle.d;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import w.c;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class q extends ComponentActivity implements c.a, c.b {

    /* renamed from: m, reason: collision with root package name */
    public boolean f998m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f999n;

    /* renamed from: k, reason: collision with root package name */
    public final u f996k = new u(new a());

    /* renamed from: l, reason: collision with root package name */
    public final androidx.lifecycle.i f997l = new androidx.lifecycle.i(this);
    public boolean o = true;

    public class a extends w<q> implements androidx.lifecycle.s, androidx.activity.e, androidx.activity.result.g, d0 {
        public a() {
            super(q.this);
        }

        @Override // androidx.activity.e
        public final OnBackPressedDispatcher a() {
            return q.this.f44h;
        }

        @Override // androidx.fragment.app.d0
        public final void c(n nVar) {
            q.this.getClass();
        }

        @Override // androidx.activity.result.g
        public final androidx.activity.result.f e() {
            return q.this.f46j;
        }

        @Override // androidx.lifecycle.s
        public final androidx.lifecycle.r g() {
            return q.this.g();
        }

        @Override // androidx.activity.result.c
        public final View h(int i4) {
            return q.this.findViewById(i4);
        }

        @Override // androidx.lifecycle.h
        public final androidx.lifecycle.i j() {
            return q.this.f997l;
        }

        @Override // androidx.activity.result.c
        public final boolean l() {
            Window window = q.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // androidx.fragment.app.w
        public final q m() {
            return q.this;
        }

        @Override // androidx.fragment.app.w
        public final LayoutInflater n() {
            q qVar = q.this;
            return qVar.getLayoutInflater().cloneInContext(qVar);
        }

        @Override // androidx.fragment.app.w
        public final void o() {
            q.this.p();
        }
    }

    public q() {
        this.f43f.f1561b.b("android:support:fragments", new o(this));
        p pVar = new p(this);
        a.a aVar = this.f41d;
        if (aVar.f1b != null) {
            pVar.a();
        }
        aVar.f0a.add(pVar);
    }

    public static boolean o(z zVar) {
        d.c cVar = d.c.CREATED;
        boolean z3 = false;
        for (n nVar : zVar.c.g()) {
            if (nVar != null) {
                w<?> wVar = nVar.f975u;
                if ((wVar == null ? null : wVar.m()) != null) {
                    z3 |= o(nVar.i());
                }
                o0 o0Var = nVar.O;
                d.c cVar2 = d.c.STARTED;
                if (o0Var != null) {
                    o0Var.e();
                    if (o0Var.f992d.f1089b.a(cVar2)) {
                        nVar.O.f992d.g(cVar);
                        z3 = true;
                    }
                }
                if (nVar.N.f1089b.a(cVar2)) {
                    nVar.N.g(cVar);
                    z3 = true;
                }
            }
        }
        return z3;
    }

    @Override // android.app.Activity
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str2 = str + "  ";
        printWriter.print(str2);
        printWriter.print("mCreated=");
        printWriter.print(this.f998m);
        printWriter.print(" mResumed=");
        printWriter.print(this.f999n);
        printWriter.print(" mStopped=");
        printWriter.print(this.o);
        if (getApplication() != null) {
            new p0.a(this, g()).m(str2, printWriter);
        }
        this.f996k.f1021a.f1025f.v(str, fileDescriptor, printWriter, strArr);
    }

    @Override // w.c.b
    @Deprecated
    public final void k() {
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i4, int i5, Intent intent) {
        this.f996k.a();
        super.onActivityResult(i4, i5, intent);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        u uVar = this.f996k;
        uVar.a();
        uVar.f1021a.f1025f.i(configuration);
    }

    @Override // androidx.activity.ComponentActivity, w.f, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f997l.e(d.b.ON_CREATE);
        a0 a0Var = this.f996k.f1021a.f1025f;
        a0Var.f1048y = false;
        a0Var.f1049z = false;
        a0Var.F.g = false;
        a0Var.t(1);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i4, Menu menu) {
        if (i4 != 0) {
            return super.onCreatePanelMenu(i4, menu);
        }
        boolean onCreatePanelMenu = super.onCreatePanelMenu(i4, menu);
        getMenuInflater();
        return onCreatePanelMenu | this.f996k.f1021a.f1025f.k();
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View onCreateView = this.f996k.f1021a.f1025f.f1033f.onCreateView(view, str, context, attributeSet);
        return onCreateView == null ? super.onCreateView(view, str, context, attributeSet) : onCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f996k.f1021a.f1025f.l();
        this.f997l.e(d.b.ON_DESTROY);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onLowMemory() {
        super.onLowMemory();
        this.f996k.f1021a.f1025f.m();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i4, MenuItem menuItem) {
        if (super.onMenuItemSelected(i4, menuItem)) {
            return true;
        }
        u uVar = this.f996k;
        if (i4 == 0) {
            return uVar.f1021a.f1025f.o();
        }
        if (i4 != 6) {
            return false;
        }
        return uVar.f1021a.f1025f.j();
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z3) {
        this.f996k.f1021a.f1025f.n(z3);
    }

    @Override // android.app.Activity
    public final void onNewIntent(@SuppressLint({"UnknownNullness"}) Intent intent) {
        super.onNewIntent(intent);
        this.f996k.a();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i4, Menu menu) {
        if (i4 == 0) {
            this.f996k.f1021a.f1025f.p();
        }
        super.onPanelClosed(i4, menu);
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        this.f999n = false;
        this.f996k.f1021a.f1025f.t(5);
        this.f997l.e(d.b.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z3) {
        this.f996k.f1021a.f1025f.r(z3);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        this.f997l.e(d.b.ON_RESUME);
        a0 a0Var = this.f996k.f1021a.f1025f;
        a0Var.f1048y = false;
        a0Var.f1049z = false;
        a0Var.F.g = false;
        a0Var.t(7);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i4, View view, Menu menu) {
        return i4 == 0 ? super.onPreparePanel(0, view, menu) | this.f996k.f1021a.f1025f.s() : super.onPreparePanel(i4, view, menu);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onRequestPermissionsResult(int i4, String[] strArr, int[] iArr) {
        this.f996k.a();
        super.onRequestPermissionsResult(i4, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        this.f999n = true;
        u uVar = this.f996k;
        uVar.a();
        uVar.f1021a.f1025f.y(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        this.o = false;
        boolean z3 = this.f998m;
        u uVar = this.f996k;
        if (!z3) {
            this.f998m = true;
            a0 a0Var = uVar.f1021a.f1025f;
            a0Var.f1048y = false;
            a0Var.f1049z = false;
            a0Var.F.g = false;
            a0Var.t(4);
        }
        uVar.a();
        w<?> wVar = uVar.f1021a;
        wVar.f1025f.y(true);
        this.f997l.e(d.b.ON_START);
        a0 a0Var2 = wVar.f1025f;
        a0Var2.f1048y = false;
        a0Var2.f1049z = false;
        a0Var2.F.g = false;
        a0Var2.t(5);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.f996k.a();
    }

    @Override // android.app.Activity
    public void onStop() {
        u uVar;
        super.onStop();
        this.o = true;
        do {
            uVar = this.f996k;
        } while (o(uVar.f1021a.f1025f));
        a0 a0Var = uVar.f1021a.f1025f;
        a0Var.f1049z = true;
        a0Var.F.g = true;
        a0Var.t(4);
        this.f997l.e(d.b.ON_STOP);
    }

    @Deprecated
    public void p() {
        invalidateOptionsMenu();
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View onCreateView = this.f996k.f1021a.f1025f.f1033f.onCreateView(null, str, context, attributeSet);
        return onCreateView == null ? super.onCreateView(str, context, attributeSet) : onCreateView;
    }
}
