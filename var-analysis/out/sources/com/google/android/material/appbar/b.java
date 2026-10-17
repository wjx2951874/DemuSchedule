package com.google.android.material.appbar;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import h0.f;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b implements f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CoordinatorLayout f1748a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppBarLayout f1749b;
    public final /* synthetic */ View c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1750d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBarLayout.BaseBehavior f1751e;

    public b(AppBarLayout.BaseBehavior baseBehavior, CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i4) {
        this.f1751e = baseBehavior;
        this.f1748a = coordinatorLayout;
        this.f1749b = appBarLayout;
        this.c = view;
        this.f1750d = i4;
    }

    @Override // h0.f
    public final boolean a(View view) {
        this.f1751e.D(this.f1748a, this.f1749b, this.c, this.f1750d, new int[]{0, 0});
        return true;
    }
}
