package d;

import android.view.View;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class o extends androidx.navigation.s {

    /* renamed from: c1, reason: collision with root package name */
    public final /* synthetic */ j f2261c1;

    public o(j jVar) {
        this.f2261c1 = jVar;
    }

    @Override // g0.a0
    public final void a() {
        j jVar = this.f2261c1;
        jVar.f2225q.setAlpha(1.0f);
        jVar.t.d(null);
        jVar.t = null;
    }

    @Override // androidx.navigation.s, g0.a0
    public final void d() {
        j jVar = this.f2261c1;
        jVar.f2225q.setVisibility(0);
        jVar.f2225q.sendAccessibilityEvent(32);
        if (jVar.f2225q.getParent() instanceof View) {
            g0.s.p((View) jVar.f2225q.getParent());
        }
    }
}
