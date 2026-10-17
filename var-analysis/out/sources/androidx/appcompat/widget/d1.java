package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.Toolbar.d;
import androidx.appcompat.widget.c;
import d.j;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class d1 implements h0 {

    /* renamed from: a, reason: collision with root package name */
    public final Toolbar f470a;

    /* renamed from: b, reason: collision with root package name */
    public int f471b;
    public t0 c;

    /* renamed from: d, reason: collision with root package name */
    public View f472d;

    /* renamed from: e, reason: collision with root package name */
    public Drawable f473e;

    /* renamed from: f, reason: collision with root package name */
    public Drawable f474f;
    public Drawable g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f475h;

    /* renamed from: i, reason: collision with root package name */
    public CharSequence f476i;

    /* renamed from: j, reason: collision with root package name */
    public CharSequence f477j;

    /* renamed from: k, reason: collision with root package name */
    public CharSequence f478k;

    /* renamed from: l, reason: collision with root package name */
    public Window.Callback f479l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f480m;

    /* renamed from: n, reason: collision with root package name */
    public c f481n;
    public int o;

    /* renamed from: p, reason: collision with root package name */
    public Drawable f482p;

    public d1(Toolbar toolbar) {
        Drawable drawable;
        this.o = 0;
        this.f470a = toolbar;
        this.f476i = toolbar.getTitle();
        this.f477j = toolbar.getSubtitle();
        this.f475h = this.f476i != null;
        this.g = toolbar.getNavigationIcon();
        a1 m4 = a1.m(toolbar.getContext(), null, androidx.navigation.s.f1206i, 2130903046);
        this.f482p = m4.e(15);
        CharSequence k4 = m4.k(27);
        if (!TextUtils.isEmpty(k4)) {
            this.f475h = true;
            this.f476i = k4;
            if ((this.f471b & 8) != 0) {
                toolbar.setTitle(k4);
            }
        }
        CharSequence k5 = m4.k(25);
        if (!TextUtils.isEmpty(k5)) {
            this.f477j = k5;
            if ((this.f471b & 8) != 0) {
                toolbar.setSubtitle(k5);
            }
        }
        Drawable e4 = m4.e(20);
        if (e4 != null) {
            this.f474f = e4;
            w();
        }
        Drawable e5 = m4.e(17);
        if (e5 != null) {
            setIcon(e5);
        }
        if (this.g == null && (drawable = this.f482p) != null) {
            this.g = drawable;
            toolbar.setNavigationIcon((this.f471b & 4) == 0 ? null : drawable);
        }
        v(m4.h(10, 0));
        int i4 = m4.i(9, 0);
        if (i4 != 0) {
            View inflate = LayoutInflater.from(toolbar.getContext()).inflate(i4, (ViewGroup) toolbar, false);
            View view = this.f472d;
            if (view != null && (this.f471b & 16) != 0) {
                toolbar.removeView(view);
            }
            this.f472d = inflate;
            if (inflate != null && (this.f471b & 16) != 0) {
                toolbar.addView(inflate);
            }
            v(this.f471b | 16);
        }
        int layoutDimension = m4.f428b.getLayoutDimension(13, 0);
        if (layoutDimension > 0) {
            ViewGroup.LayoutParams layoutParams = toolbar.getLayoutParams();
            layoutParams.height = layoutDimension;
            toolbar.setLayoutParams(layoutParams);
        }
        int c = m4.c(7, -1);
        int c4 = m4.c(3, -1);
        if (c >= 0 || c4 >= 0) {
            int max = Math.max(c, 0);
            int max2 = Math.max(c4, 0);
            if (toolbar.v == null) {
                toolbar.v = new s0();
            }
            toolbar.v.a(max, max2);
        }
        int i5 = m4.i(28, 0);
        if (i5 != 0) {
            Context context = toolbar.getContext();
            toolbar.f386n = i5;
            c0 c0Var = toolbar.f377d;
            if (c0Var != null) {
                c0Var.setTextAppearance(context, i5);
            }
        }
        int i6 = m4.i(26, 0);
        if (i6 != 0) {
            Context context2 = toolbar.getContext();
            toolbar.o = i6;
            c0 c0Var2 = toolbar.f378e;
            if (c0Var2 != null) {
                c0Var2.setTextAppearance(context2, i6);
            }
        }
        int i7 = m4.i(22, 0);
        if (i7 != 0) {
            toolbar.setPopupTheme(i7);
        }
        m4.n();
        if (2131755009 != this.o) {
            this.o = 2131755009;
            if (TextUtils.isEmpty(toolbar.getNavigationContentDescription())) {
                int i8 = this.o;
                String string = i8 != 0 ? c().getString(i8) : null;
                this.f478k = string;
                if ((this.f471b & 4) != 0) {
                    if (TextUtils.isEmpty(string)) {
                        toolbar.setNavigationContentDescription(this.o);
                    } else {
                        toolbar.setNavigationContentDescription(this.f478k);
                    }
                }
            }
        }
        this.f478k = toolbar.getNavigationContentDescription();
        toolbar.setNavigationOnClickListener(new b1(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    @Override // androidx.appcompat.widget.h0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a() {
        /*
            r4 = this;
            androidx.appcompat.widget.Toolbar r0 = r4.f470a
            androidx.appcompat.widget.ActionMenuView r0 = r0.c
            r1 = 0
            if (r0 == 0) goto L22
            androidx.appcompat.widget.c r0 = r0.v
            r2 = 1
            if (r0 == 0) goto L1e
            androidx.appcompat.widget.c$c r3 = r0.f442x
            if (r3 != 0) goto L19
            boolean r0 = r0.k()
            if (r0 == 0) goto L17
            goto L19
        L17:
            r0 = 0
            goto L1a
        L19:
            r0 = 1
        L1a:
            if (r0 == 0) goto L1e
            r0 = 1
            goto L1f
        L1e:
            r0 = 0
        L1f:
            if (r0 == 0) goto L22
            r1 = 1
        L22:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.d1.a():boolean");
    }

    @Override // androidx.appcompat.widget.h0
    public final boolean b() {
        ActionMenuView actionMenuView = this.f470a.c;
        if (actionMenuView == null) {
            return false;
        }
        c cVar = actionMenuView.v;
        return cVar != null && cVar.k();
    }

    @Override // androidx.appcompat.widget.h0
    public final Context c() {
        return this.f470a.getContext();
    }

    @Override // androidx.appcompat.widget.h0
    public final void collapseActionView() {
        Toolbar.d dVar = this.f470a.L;
        androidx.appcompat.view.menu.h hVar = dVar == null ? null : dVar.f397d;
        if (hVar != null) {
            hVar.collapseActionView();
        }
    }

    @Override // androidx.appcompat.widget.h0
    public final boolean d() {
        ActionMenuView actionMenuView = this.f470a.c;
        if (actionMenuView == null) {
            return false;
        }
        c cVar = actionMenuView.v;
        return cVar != null && cVar.f();
    }

    @Override // androidx.appcompat.widget.h0
    public final boolean e() {
        ActionMenuView actionMenuView = this.f470a.c;
        if (actionMenuView == null) {
            return false;
        }
        c cVar = actionMenuView.v;
        return cVar != null && cVar.n();
    }

    @Override // androidx.appcompat.widget.h0
    public final void f(androidx.appcompat.view.menu.f fVar, j.c cVar) {
        c cVar2 = this.f481n;
        Toolbar toolbar = this.f470a;
        if (cVar2 == null) {
            c cVar3 = new c(toolbar.getContext());
            this.f481n = cVar3;
            cVar3.f155k = 2131230780;
        }
        c cVar4 = this.f481n;
        cVar4.g = cVar;
        if (fVar == null && toolbar.c == null) {
            return;
        }
        toolbar.e();
        androidx.appcompat.view.menu.f fVar2 = toolbar.c.f297r;
        if (fVar2 == fVar) {
            return;
        }
        if (fVar2 != null) {
            fVar2.r(toolbar.K);
            fVar2.r(toolbar.L);
        }
        if (toolbar.L == null) {
            toolbar.L = toolbar.new d();
        }
        cVar4.t = true;
        if (fVar != null) {
            fVar.b(cVar4, toolbar.f384l);
            fVar.b(toolbar.L, toolbar.f384l);
        } else {
            cVar4.g(toolbar.f384l, null);
            toolbar.L.g(toolbar.f384l, null);
            cVar4.m(true);
            toolbar.L.m(true);
        }
        toolbar.c.setPopupTheme(toolbar.f385m);
        toolbar.c.setPresenter(cVar4);
        toolbar.K = cVar4;
    }

    @Override // androidx.appcompat.widget.h0
    public final void g() {
        this.f480m = true;
    }

    @Override // androidx.appcompat.widget.h0
    public final CharSequence getTitle() {
        return this.f470a.getTitle();
    }

    @Override // androidx.appcompat.widget.h0
    public final boolean h() {
        ActionMenuView actionMenuView;
        Toolbar toolbar = this.f470a;
        return toolbar.getVisibility() == 0 && (actionMenuView = toolbar.c) != null && actionMenuView.f299u;
    }

    @Override // androidx.appcompat.widget.h0
    public final void i() {
        c cVar;
        ActionMenuView actionMenuView = this.f470a.c;
        if (actionMenuView == null || (cVar = actionMenuView.v) == null) {
            return;
        }
        cVar.f();
        c.a aVar = cVar.f441w;
        if (aVar == null || !aVar.b()) {
            return;
        }
        aVar.f240j.dismiss();
    }

    @Override // androidx.appcompat.widget.h0
    public final void j() {
        t0 t0Var = this.c;
        if (t0Var != null) {
            ViewParent parent = t0Var.getParent();
            Toolbar toolbar = this.f470a;
            if (parent == toolbar) {
                toolbar.removeView(this.c);
            }
        }
        this.c = null;
    }

    @Override // androidx.appcompat.widget.h0
    public final g0.z k(long j4, int i4) {
        g0.z a4 = g0.s.a(this.f470a);
        a4.a(i4 == 0 ? 1.0f : 0.0f);
        a4.c(j4);
        a4.d(new c1(this, i4));
        return a4;
    }

    @Override // androidx.appcompat.widget.h0
    public final int l() {
        return this.f471b;
    }

    @Override // androidx.appcompat.widget.h0
    public final void m(int i4) {
        this.f470a.setVisibility(i4);
    }

    @Override // androidx.appcompat.widget.h0
    public final void n(int i4) {
        this.f474f = i4 != 0 ? e.a.c(c(), i4) : null;
        w();
    }

    @Override // androidx.appcompat.widget.h0
    public final void o() {
    }

    @Override // androidx.appcompat.widget.h0
    public final Toolbar p() {
        return this.f470a;
    }

    @Override // androidx.appcompat.widget.h0
    public final void q() {
    }

    @Override // androidx.appcompat.widget.h0
    public final void r() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.h0
    public final boolean s() {
        Toolbar.d dVar = this.f470a.L;
        return (dVar == null || dVar.f397d == null) ? false : true;
    }

    @Override // androidx.appcompat.widget.h0
    public final void setIcon(int i4) {
        setIcon(i4 != 0 ? e.a.c(c(), i4) : null);
    }

    @Override // androidx.appcompat.widget.h0
    public final void setIcon(Drawable drawable) {
        this.f473e = drawable;
        w();
    }

    @Override // androidx.appcompat.widget.h0
    public final void setWindowCallback(Window.Callback callback) {
        this.f479l = callback;
    }

    @Override // androidx.appcompat.widget.h0
    public final void setWindowTitle(CharSequence charSequence) {
        if (this.f475h) {
            return;
        }
        this.f476i = charSequence;
        if ((this.f471b & 8) != 0) {
            this.f470a.setTitle(charSequence);
        }
    }

    @Override // androidx.appcompat.widget.h0
    public final void t() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.h0
    public final void u(boolean z3) {
        this.f470a.setCollapsible(z3);
    }

    @Override // androidx.appcompat.widget.h0
    public final void v(int i4) {
        View view;
        Drawable drawable;
        int i5 = this.f471b ^ i4;
        this.f471b = i4;
        if (i5 != 0) {
            int i6 = i5 & 4;
            CharSequence charSequence = null;
            Toolbar toolbar = this.f470a;
            if (i6 != 0) {
                if ((i4 & 4) != 0 && (i4 & 4) != 0) {
                    if (TextUtils.isEmpty(this.f478k)) {
                        toolbar.setNavigationContentDescription(this.o);
                    } else {
                        toolbar.setNavigationContentDescription(this.f478k);
                    }
                }
                if ((this.f471b & 4) != 0) {
                    drawable = this.g;
                    if (drawable == null) {
                        drawable = this.f482p;
                    }
                } else {
                    drawable = null;
                }
                toolbar.setNavigationIcon(drawable);
            }
            if ((i5 & 3) != 0) {
                w();
            }
            if ((i5 & 8) != 0) {
                if ((i4 & 8) != 0) {
                    toolbar.setTitle(this.f476i);
                    charSequence = this.f477j;
                } else {
                    toolbar.setTitle((CharSequence) null);
                }
                toolbar.setSubtitle(charSequence);
            }
            if ((i5 & 16) == 0 || (view = this.f472d) == null) {
                return;
            }
            if ((i4 & 16) != 0) {
                toolbar.addView(view);
            } else {
                toolbar.removeView(view);
            }
        }
    }

    public final void w() {
        Drawable drawable;
        int i4 = this.f471b;
        if ((i4 & 2) == 0) {
            drawable = null;
        } else if ((i4 & 1) == 0 || (drawable = this.f474f) == null) {
            drawable = this.f473e;
        }
        this.f470a.setLogo(drawable);
    }
}
