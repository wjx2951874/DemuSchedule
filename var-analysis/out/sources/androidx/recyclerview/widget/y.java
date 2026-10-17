package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class y {
    public static int a(RecyclerView.w wVar, s sVar, View view, View view2, RecyclerView.l lVar, boolean z3) {
        if (lVar.v() == 0 || wVar.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z3) {
            return Math.abs(RecyclerView.l.D(view) - RecyclerView.l.D(view2)) + 1;
        }
        return Math.min(sVar.l(), sVar.b(view2) - sVar.e(view));
    }

    public static int b(RecyclerView.w wVar, s sVar, View view, View view2, RecyclerView.l lVar, boolean z3, boolean z4) {
        if (lVar.v() == 0 || wVar.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int max = z4 ? Math.max(0, (wVar.b() - Math.max(RecyclerView.l.D(view), RecyclerView.l.D(view2))) - 1) : Math.max(0, Math.min(RecyclerView.l.D(view), RecyclerView.l.D(view2)));
        if (z3) {
            return Math.round((max * (Math.abs(sVar.b(view2) - sVar.e(view)) / (Math.abs(RecyclerView.l.D(view) - RecyclerView.l.D(view2)) + 1))) + (sVar.k() - sVar.e(view)));
        }
        return max;
    }

    public static int c(RecyclerView.w wVar, s sVar, View view, View view2, RecyclerView.l lVar, boolean z3) {
        if (lVar.v() == 0 || wVar.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z3) {
            return wVar.b();
        }
        return (int) (((sVar.b(view2) - sVar.e(view)) / (Math.abs(RecyclerView.l.D(view) - RecyclerView.l.D(view2)) + 1)) * wVar.b());
    }
}
