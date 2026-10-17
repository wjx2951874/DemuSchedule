package com.google.android.material.datepicker;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class h extends RecyclerView.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f1924a;

    public h(g gVar) {
        this.f1924a = gVar;
        b0.d(null);
        b0.d(null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.k
    public final void d(RecyclerView recyclerView) {
        if ((recyclerView.getAdapter() instanceof d0) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
            Iterator<f0.b<Long, Long>> it = this.f1924a.W.e().iterator();
            while (it.hasNext()) {
                it.next().getClass();
            }
        }
    }
}
