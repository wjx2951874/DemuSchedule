package com.azuma.syclass;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsetsController;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.g0;
import androidx.navigation.NavController;
import androidx.navigation.p;
import androidx.navigation.s;
import b3.b;
import c3.c;
import com.azuma.syclass.MainActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import d.g;
import g0.c0;
import g0.d0;
import g0.m;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.concurrent.Executors;
import m1.e;
import u2.d;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class MainActivity extends g {

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f1661r = 0;

    /* renamed from: q, reason: collision with root package name */
    public g0 f1662q;

    public static final class a extends c implements b<e.b, d> {
        public a() {
            super(1);
        }

        @Override // b3.b
        public final d c(e.b bVar) {
            e.b bVar2 = bVar;
            c3.b.e(bVar2, "result");
            if (bVar2.f2998a && bVar2.f3001e != null) {
                MainActivity mainActivity = MainActivity.this;
                mainActivity.runOnUiThread(new x0.b(0, mainActivity, bVar2));
            }
            return d.f3706a;
        }
    }

    @Override // androidx.fragment.app.q, androidx.activity.ComponentActivity, w.f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        d0 d0Var;
        View findViewById;
        WindowInsetsController insetsController;
        super.onCreate(bundle);
        File file = l1.b.f2912a;
        Context applicationContext = getApplicationContext();
        c3.b.d(applicationContext, "applicationContext");
        int i4 = 2;
        if (!l1.b.g) {
            l1.b.f2915e.execute(new a1.c(i4, applicationContext));
        }
        l1.b.e("MainActivity", "应用启动", null);
        final int i5 = 0;
        View inflate = getLayoutInflater().inflate(2131427358, (ViewGroup) null, false);
        ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
        BottomNavigationView bottomNavigationView = (BottomNavigationView) s.t(inflate, 2131231051);
        if (bottomNavigationView == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(2131231051)));
        }
        this.f1662q = new g0(constraintLayout, constraintLayout, bottomNavigationView, i4);
        setContentView(constraintLayout);
        Window window = getWindow();
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 30) {
            window.setDecorFitsSystemWindows(false);
        } else {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 1792);
        }
        if (i6 >= 21) {
            getWindow().setStatusBarColor(0);
            getWindow().setNavigationBarColor(0);
        }
        Window window2 = getWindow();
        getWindow().getDecorView();
        if (i6 >= 30) {
            insetsController = window2.getInsetsController();
            d0Var = insetsController != null ? new d0(insetsController) : null;
        } else {
            d0Var = new d0(window2);
        }
        if (d0Var != null) {
            d0.e eVar = d0Var.f2513a;
            eVar.b(false);
            eVar.a(false);
        }
        r();
        g0 g0Var = this.f1662q;
        if (g0Var == null) {
            c3.b.h("binding");
            throw null;
        }
        BottomNavigationView bottomNavigationView2 = (BottomNavigationView) g0Var.f904d;
        c3.b.d(bottomNavigationView2, "binding.navView");
        int i7 = w.c.f3840b;
        if (i6 >= 28) {
            findViewById = requireViewById(2131231049);
        } else {
            findViewById = findViewById(2131231049);
            if (findViewById == null) {
                throw new IllegalArgumentException("ID does not reference a View inside this Activity");
            }
        }
        NavController b4 = p.b(findViewById);
        if (b4 == null) {
            throw new IllegalStateException("Activity " + this + " does not have a NavController set on 2131231049");
        }
        bottomNavigationView2.setOnNavigationItemSelectedListener(new r0.a(b4));
        r0.b bVar = new r0.b(new WeakReference(bottomNavigationView2), b4);
        ArrayDeque arrayDeque = b4.f1107h;
        if (!arrayDeque.isEmpty()) {
            bVar.a(((androidx.navigation.e) arrayDeque.peekLast()).c);
        }
        b4.f1111l.add(bVar);
        s();
        g0 g0Var2 = this.f1662q;
        if (g0Var2 == null) {
            c3.b.h("binding");
            throw null;
        }
        final int paddingBottom = ((BottomNavigationView) g0Var2.f904d).getPaddingBottom();
        View findViewById2 = findViewById(2131231049);
        final int paddingTop = findViewById2.getPaddingTop();
        g0 g0Var3 = this.f1662q;
        if (g0Var3 == null) {
            c3.b.h("binding");
            throw null;
        }
        g0.s.t((BottomNavigationView) g0Var3.f904d, new m() { // from class: x0.a
            @Override // g0.m
            public final c0 a(View view, c0 c0Var) {
                c0.k kVar = c0Var.f2487a;
                int i8 = i5;
                int i9 = paddingBottom;
                switch (i8) {
                    case 0:
                        int i10 = MainActivity.f1661r;
                        z.b f4 = kVar.f(7);
                        c3.b.d(f4, "insets.getInsets(WindowI…Compat.Type.systemBars())");
                        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i9 + f4.f3926d);
                        break;
                    default:
                        int i11 = MainActivity.f1661r;
                        z.b f5 = kVar.f(7);
                        c3.b.d(f5, "insets.getInsets(WindowI…Compat.Type.systemBars())");
                        view.setPadding(view.getPaddingLeft(), i9 + f5.f3925b, view.getPaddingRight(), view.getPaddingBottom());
                        break;
                }
                return c0Var;
            }
        });
        final int i8 = 1;
        g0.s.t(findViewById2, new m() { // from class: x0.a
            @Override // g0.m
            public final c0 a(View view, c0 c0Var) {
                c0.k kVar = c0Var.f2487a;
                int i82 = i8;
                int i9 = paddingTop;
                switch (i82) {
                    case 0:
                        int i10 = MainActivity.f1661r;
                        z.b f4 = kVar.f(7);
                        c3.b.d(f4, "insets.getInsets(WindowI…Compat.Type.systemBars())");
                        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i9 + f4.f3926d);
                        break;
                    default:
                        int i11 = MainActivity.f1661r;
                        z.b f5 = kVar.f(7);
                        c3.b.d(f5, "insets.getInsets(WindowI…Compat.Type.systemBars())");
                        view.setPadding(view.getPaddingLeft(), i9 + f5.f3925b, view.getPaddingRight(), view.getPaddingBottom());
                        break;
                }
                return c0Var;
            }
        });
        Context applicationContext2 = getApplicationContext();
        c3.b.d(applicationContext2, "applicationContext");
        s.s(applicationContext2);
        Executors.newSingleThreadExecutor().execute(new m1.a(this, new a(), i5));
    }

    @Override // androidx.fragment.app.q, android.app.Activity
    public final void onResume() {
        super.onResume();
        r();
        s();
        s.H(this);
    }

    public final void r() {
        d0.e cVar;
        WindowInsetsController insetsController;
        boolean z3 = !((getResources().getConfiguration().uiMode & 48) == 32);
        Window window = getWindow();
        getWindow().getDecorView();
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 30) {
            insetsController = window.getInsetsController();
            cVar = new d0.d(insetsController);
        } else {
            cVar = i4 >= 26 ? new d0.c(window) : i4 >= 23 ? new d0.b(window) : i4 >= 20 ? new d0.a(window) : new d0.e();
        }
        cVar.b(z3);
        cVar.a(z3);
    }

    public final void s() {
        l1.e.f2921a.getClass();
        int c = l1.e.c(this);
        g0 g0Var = this.f1662q;
        if (g0Var == null) {
            c3.b.h("binding");
            throw null;
        }
        BottomNavigationView bottomNavigationView = (BottomNavigationView) g0Var.f904d;
        c3.b.d(bottomNavigationView, "binding.navView");
        ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{c, x.a.a(bottomNavigationView.getContext(), 2131034217)});
        bottomNavigationView.setItemIconTintList(colorStateList);
        bottomNavigationView.setItemTextColor(colorStateList);
    }
}
