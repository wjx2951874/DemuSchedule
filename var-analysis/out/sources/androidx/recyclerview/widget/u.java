package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class u extends a0 {
    public r c;

    /* renamed from: d, reason: collision with root package name */
    public q f1549d;

    public static int c(View view, s sVar) {
        return ((sVar.c(view) / 2) + sVar.e(view)) - ((sVar.l() / 2) + sVar.k());
    }

    @Override // androidx.recyclerview.widget.a0
    public final int[] a(RecyclerView.l lVar, View view) {
        int[] iArr = new int[2];
        if (lVar.d()) {
            iArr[0] = c(view, d(lVar));
        } else {
            iArr[0] = 0;
        }
        if (lVar.e()) {
            iArr[1] = c(view, e(lVar));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    public final s d(RecyclerView.l lVar) {
        q qVar = this.f1549d;
        if (qVar == null || qVar.f1546a != lVar) {
            this.f1549d = new q(lVar);
        }
        return this.f1549d;
    }

    public final s e(RecyclerView.l lVar) {
        r rVar = this.c;
        if (rVar == null || rVar.f1546a != lVar) {
            this.c = new r(lVar);
        }
        return this.c;
    }
}
