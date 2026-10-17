package com.google.android.material.appbar;

import android.view.View;
import h0.f;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class c implements f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBarLayout f1752a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f1753b;

    public c(AppBarLayout appBarLayout, boolean z3) {
        this.f1752a = appBarLayout;
        this.f1753b = z3;
    }

    @Override // h0.f
    public final boolean a(View view) {
        this.f1752a.setExpanded(this.f1753b);
        return true;
    }
}
