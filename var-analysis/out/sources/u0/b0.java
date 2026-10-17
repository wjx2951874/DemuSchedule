package u0;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b0 extends o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f3616a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f3617b;
    public final /* synthetic */ View c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f3618d;

    public b0(c0 c0Var, ViewGroup viewGroup, View view, View view2) {
        this.f3618d = c0Var;
        this.f3616a = viewGroup;
        this.f3617b = view;
        this.c = view2;
    }

    @Override // u0.o, u0.l.d
    public final void c() {
        this.f3616a.getOverlay().remove(this.f3617b);
    }

    @Override // u0.o, u0.l.d
    public final void d() {
        View view = this.f3617b;
        if (view.getParent() == null) {
            this.f3616a.getOverlay().add(view);
        } else {
            this.f3618d.d();
        }
    }

    @Override // u0.l.d
    public final void e(l lVar) {
        this.c.setTag(2131231110, null);
        this.f3616a.getOverlay().remove(this.f3617b);
        lVar.w(this);
    }
}
