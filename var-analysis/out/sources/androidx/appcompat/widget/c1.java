package androidx.appcompat.widget;

import android.view.View;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class c1 extends androidx.navigation.s {

    /* renamed from: c1, reason: collision with root package name */
    public boolean f454c1 = false;

    /* renamed from: d1, reason: collision with root package name */
    public final /* synthetic */ int f455d1;

    /* renamed from: e1, reason: collision with root package name */
    public final /* synthetic */ d1 f456e1;

    public c1(d1 d1Var, int i4) {
        this.f456e1 = d1Var;
        this.f455d1 = i4;
    }

    @Override // g0.a0
    public final void a() {
        if (this.f454c1) {
            return;
        }
        this.f456e1.f470a.setVisibility(this.f455d1);
    }

    @Override // androidx.navigation.s, g0.a0
    public final void c(View view) {
        this.f454c1 = true;
    }

    @Override // androidx.navigation.s, g0.a0
    public final void d() {
        this.f456e1.f470a.setVisibility(0);
    }
}
