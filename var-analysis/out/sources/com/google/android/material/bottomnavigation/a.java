package com.google.android.material.bottomnavigation;

import android.view.MenuItem;
import androidx.appcompat.view.menu.f;
import androidx.navigation.NavController;
import androidx.navigation.a;
import androidx.navigation.i;
import androidx.navigation.j;
import androidx.navigation.n;
import com.google.android.material.bottomnavigation.BottomNavigationView;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a implements f.a {
    public final /* synthetic */ BottomNavigationView c;

    public a(BottomNavigationView bottomNavigationView) {
        this.c = bottomNavigationView;
    }

    @Override // androidx.appcompat.view.menu.f.a
    public final boolean a(f fVar, MenuItem menuItem) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9 = BottomNavigationView.f1773i;
        BottomNavigationView bottomNavigationView = this.c;
        bottomNavigationView.getClass();
        BottomNavigationView.b bVar = bottomNavigationView.f1777h;
        if (bVar != null) {
            boolean z3 = false;
            NavController navController = ((r0.a) bVar).f3496a;
            if (navController.c().f1153d.g(menuItem.getItemId(), true) instanceof a.C0008a) {
                i4 = 2130772000;
                i5 = 2130772001;
                i6 = 2130772002;
                i7 = 2130772003;
            } else {
                i4 = 2130837530;
                i5 = 2130837531;
                i6 = 2130837532;
                i7 = 2130837533;
            }
            if ((menuItem.getOrder() & 196608) == 0) {
                i iVar = navController.f1104d;
                if (iVar == null) {
                    throw new IllegalStateException("You must call setGraph() before calling getGraph()");
                }
                while (iVar instanceof j) {
                    j jVar = (j) iVar;
                    iVar = jVar.g(jVar.f1163l, true);
                }
                i8 = iVar.f1154e;
            } else {
                i8 = -1;
            }
            try {
                navController.d(menuItem.getItemId(), new n(true, i8, false, i4, i5, i6, i7));
                z3 = true;
            } catch (IllegalArgumentException unused) {
            }
            if (!z3) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.f.a
    public final void b(f fVar) {
    }
}
