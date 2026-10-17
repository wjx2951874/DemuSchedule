package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.j0;
import androidx.appcompat.widget.p;
import androidx.appcompat.widget.p0;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class l extends j.d implements PopupWindow.OnDismissListener, View.OnKeyListener {

    /* renamed from: d, reason: collision with root package name */
    public final Context f243d;

    /* renamed from: e, reason: collision with root package name */
    public final f f244e;

    /* renamed from: f, reason: collision with root package name */
    public final e f245f;
    public final boolean g;

    /* renamed from: h, reason: collision with root package name */
    public final int f246h;

    /* renamed from: i, reason: collision with root package name */
    public final int f247i;

    /* renamed from: j, reason: collision with root package name */
    public final int f248j;

    /* renamed from: k, reason: collision with root package name */
    public final p0 f249k;

    /* renamed from: n, reason: collision with root package name */
    public PopupWindow.OnDismissListener f252n;
    public View o;

    /* renamed from: p, reason: collision with root package name */
    public View f253p;

    /* renamed from: q, reason: collision with root package name */
    public j.a f254q;

    /* renamed from: r, reason: collision with root package name */
    public ViewTreeObserver f255r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f256s;
    public boolean t;

    /* renamed from: u, reason: collision with root package name */
    public int f257u;

    /* renamed from: w, reason: collision with root package name */
    public boolean f258w;

    /* renamed from: l, reason: collision with root package name */
    public final a f250l = new a();

    /* renamed from: m, reason: collision with root package name */
    public final b f251m = new b();
    public int v = 0;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            l lVar = l.this;
            if (!lVar.b() || lVar.f249k.f567z) {
                return;
            }
            View view = lVar.f253p;
            if (view == null || !view.isShown()) {
                lVar.dismiss();
            } else {
                lVar.f249k.f();
            }
        }
    }

    public class b implements View.OnAttachStateChangeListener {
        public b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            l lVar = l.this;
            ViewTreeObserver viewTreeObserver = lVar.f255r;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    lVar.f255r = view.getViewTreeObserver();
                }
                lVar.f255r.removeGlobalOnLayoutListener(lVar.f250l);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public l(int i4, int i5, Context context, View view, f fVar, boolean z3) {
        this.f243d = context;
        this.f244e = fVar;
        this.g = z3;
        this.f245f = new e(fVar, LayoutInflater.from(context), z3, 2131427347);
        this.f247i = i4;
        this.f248j = i5;
        Resources resources = context.getResources();
        this.f246h = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(2131099671));
        this.o = view;
        this.f249k = new p0(context, i4, i5);
        fVar.b(this, context);
    }

    @Override // androidx.appcompat.view.menu.j
    public final void a(f fVar, boolean z3) {
        if (fVar != this.f244e) {
            return;
        }
        dismiss();
        j.a aVar = this.f254q;
        if (aVar != null) {
            aVar.a(fVar, z3);
        }
    }

    @Override // j.f
    public final boolean b() {
        return !this.f256s && this.f249k.b();
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean d() {
        return false;
    }

    @Override // j.f
    public final void dismiss() {
        if (b()) {
            this.f249k.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final Parcelable e() {
        return null;
    }

    @Override // j.f
    public final void f() {
        View view;
        boolean z3 = true;
        if (!b()) {
            if (this.f256s || (view = this.o) == null) {
                z3 = false;
            } else {
                this.f253p = view;
                p0 p0Var = this.f249k;
                p0Var.A.setOnDismissListener(this);
                p0Var.f561r = this;
                p0Var.f567z = true;
                p pVar = p0Var.A;
                pVar.setFocusable(true);
                View view2 = this.f253p;
                boolean z4 = this.f255r == null;
                ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
                this.f255r = viewTreeObserver;
                if (z4) {
                    viewTreeObserver.addOnGlobalLayoutListener(this.f250l);
                }
                view2.addOnAttachStateChangeListener(this.f251m);
                p0Var.f560q = view2;
                p0Var.f558n = this.v;
                boolean z5 = this.t;
                Context context = this.f243d;
                e eVar = this.f245f;
                if (!z5) {
                    this.f257u = j.d.o(eVar, context, this.f246h);
                    this.t = true;
                }
                p0Var.r(this.f257u);
                pVar.setInputMethodMode(2);
                Rect rect = this.c;
                p0Var.f566y = rect != null ? new Rect(rect) : null;
                p0Var.f();
                j0 j0Var = p0Var.f550e;
                j0Var.setOnKeyListener(this);
                if (this.f258w) {
                    f fVar = this.f244e;
                    if (fVar.f200m != null) {
                        FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(2131427346, (ViewGroup) j0Var, false);
                        TextView textView = (TextView) frameLayout.findViewById(R.id.title);
                        if (textView != null) {
                            textView.setText(fVar.f200m);
                        }
                        frameLayout.setEnabled(false);
                        j0Var.addHeaderView(frameLayout, null, false);
                    }
                }
                p0Var.o(eVar);
                p0Var.f();
            }
        }
        if (!z3) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final void h(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.j
    public final void i(j.a aVar) {
        this.f254q = aVar;
    }

    @Override // j.f
    public final j0 k() {
        return this.f249k.f550e;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0072  */
    @Override // androidx.appcompat.view.menu.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean l(androidx.appcompat.view.menu.m r10) {
        /*
            r9 = this;
            boolean r0 = r10.hasVisibleItems()
            r1 = 0
            if (r0 == 0) goto L7a
            androidx.appcompat.view.menu.i r0 = new androidx.appcompat.view.menu.i
            android.content.Context r5 = r9.f243d
            android.view.View r6 = r9.f253p
            boolean r8 = r9.g
            int r3 = r9.f247i
            int r4 = r9.f248j
            r2 = r0
            r7 = r10
            r2.<init>(r3, r4, r5, r6, r7, r8)
            androidx.appcompat.view.menu.j$a r2 = r9.f254q
            r0.f239i = r2
            j.d r3 = r0.f240j
            if (r3 == 0) goto L23
            r3.i(r2)
        L23:
            boolean r2 = j.d.w(r10)
            r0.f238h = r2
            j.d r3 = r0.f240j
            if (r3 == 0) goto L30
            r3.q(r2)
        L30:
            android.widget.PopupWindow$OnDismissListener r2 = r9.f252n
            r0.f241k = r2
            r2 = 0
            r9.f252n = r2
            androidx.appcompat.view.menu.f r2 = r9.f244e
            r2.c(r1)
            androidx.appcompat.widget.p0 r2 = r9.f249k
            int r3 = r2.f552h
            int r2 = r2.g()
            int r4 = r9.v
            android.view.View r5 = r9.o
            java.util.WeakHashMap<android.view.View, java.lang.String> r6 = g0.s.f2530a
            int r5 = r5.getLayoutDirection()
            int r4 = android.view.Gravity.getAbsoluteGravity(r4, r5)
            r4 = r4 & 7
            r5 = 5
            if (r4 != r5) goto L5e
            android.view.View r4 = r9.o
            int r4 = r4.getWidth()
            int r3 = r3 + r4
        L5e:
            boolean r4 = r0.b()
            r5 = 1
            if (r4 == 0) goto L66
            goto L6f
        L66:
            android.view.View r4 = r0.f237f
            if (r4 != 0) goto L6c
            r0 = 0
            goto L70
        L6c:
            r0.d(r3, r2, r5, r5)
        L6f:
            r0 = 1
        L70:
            if (r0 == 0) goto L7a
            androidx.appcompat.view.menu.j$a r0 = r9.f254q
            if (r0 == 0) goto L79
            r0.b(r10)
        L79:
            return r5
        L7a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.l.l(androidx.appcompat.view.menu.m):boolean");
    }

    @Override // androidx.appcompat.view.menu.j
    public final void m(boolean z3) {
        this.t = false;
        e eVar = this.f245f;
        if (eVar != null) {
            eVar.notifyDataSetChanged();
        }
    }

    @Override // j.d
    public final void n(f fVar) {
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f256s = true;
        this.f244e.c(true);
        ViewTreeObserver viewTreeObserver = this.f255r;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f255r = this.f253p.getViewTreeObserver();
            }
            this.f255r.removeGlobalOnLayoutListener(this.f250l);
            this.f255r = null;
        }
        this.f253p.removeOnAttachStateChangeListener(this.f251m);
        PopupWindow.OnDismissListener onDismissListener = this.f252n;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i4, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i4 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // j.d
    public final void p(View view) {
        this.o = view;
    }

    @Override // j.d
    public final void q(boolean z3) {
        this.f245f.f186e = z3;
    }

    @Override // j.d
    public final void r(int i4) {
        this.v = i4;
    }

    @Override // j.d
    public final void s(int i4) {
        this.f249k.f552h = i4;
    }

    @Override // j.d
    public final void t(PopupWindow.OnDismissListener onDismissListener) {
        this.f252n = onDismissListener;
    }

    @Override // j.d
    public final void u(boolean z3) {
        this.f258w = z3;
    }

    @Override // j.d
    public final void v(int i4) {
        this.f249k.n(i4);
    }
}
