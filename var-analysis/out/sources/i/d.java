package i;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.widget.ActionBarContextView;
import i.a;
import java.lang.ref.WeakReference;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class d extends a implements f.a {

    /* renamed from: e, reason: collision with root package name */
    public final Context f2616e;

    /* renamed from: f, reason: collision with root package name */
    public final ActionBarContextView f2617f;
    public final a.InterfaceC0042a g;

    /* renamed from: h, reason: collision with root package name */
    public WeakReference<View> f2618h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f2619i;

    /* renamed from: j, reason: collision with root package name */
    public final androidx.appcompat.view.menu.f f2620j;

    public d(Context context, ActionBarContextView actionBarContextView, a.InterfaceC0042a interfaceC0042a) {
        this.f2616e = context;
        this.f2617f = actionBarContextView;
        this.g = interfaceC0042a;
        androidx.appcompat.view.menu.f fVar = new androidx.appcompat.view.menu.f(actionBarContextView.getContext());
        fVar.f199l = 1;
        this.f2620j = fVar;
        fVar.f193e = this;
    }

    @Override // androidx.appcompat.view.menu.f.a
    public final boolean a(androidx.appcompat.view.menu.f fVar, MenuItem menuItem) {
        return this.g.a(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.f.a
    public final void b(androidx.appcompat.view.menu.f fVar) {
        i();
        androidx.appcompat.widget.c cVar = this.f2617f.f407f;
        if (cVar != null) {
            cVar.n();
        }
    }

    @Override // i.a
    public final void c() {
        if (this.f2619i) {
            return;
        }
        this.f2619i = true;
        this.f2617f.sendAccessibilityEvent(32);
        this.g.c(this);
    }

    @Override // i.a
    public final View d() {
        WeakReference<View> weakReference = this.f2618h;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // i.a
    public final androidx.appcompat.view.menu.f e() {
        return this.f2620j;
    }

    @Override // i.a
    public final MenuInflater f() {
        return new f(this.f2617f.getContext());
    }

    @Override // i.a
    public final CharSequence g() {
        return this.f2617f.getSubtitle();
    }

    @Override // i.a
    public final CharSequence h() {
        return this.f2617f.getTitle();
    }

    @Override // i.a
    public final void i() {
        this.g.d(this, this.f2620j);
    }

    @Override // i.a
    public final boolean j() {
        return this.f2617f.f276u;
    }

    @Override // i.a
    public final void k(View view) {
        this.f2617f.setCustomView(view);
        this.f2618h = view != null ? new WeakReference<>(view) : null;
    }

    @Override // i.a
    public final void l(int i4) {
        m(this.f2616e.getString(i4));
    }

    @Override // i.a
    public final void m(CharSequence charSequence) {
        this.f2617f.setSubtitle(charSequence);
    }

    @Override // i.a
    public final void n(int i4) {
        o(this.f2616e.getString(i4));
    }

    @Override // i.a
    public final void o(CharSequence charSequence) {
        this.f2617f.setTitle(charSequence);
    }

    @Override // i.a
    public final void p(boolean z3) {
        this.f2611d = z3;
        this.f2617f.setTitleOptional(z3);
    }
}
