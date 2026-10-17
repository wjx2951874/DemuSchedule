package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class v implements b.InterfaceC0013b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f1550a;

    public v(RecyclerView recyclerView) {
        this.f1550a = recyclerView;
    }

    public final int a() {
        return this.f1550a.getChildCount();
    }

    public final void b(int i4) {
        RecyclerView recyclerView = this.f1550a;
        View childAt = recyclerView.getChildAt(i4);
        if (childAt != null) {
            RecyclerView.I(childAt);
            RecyclerView.d dVar = recyclerView.f1292m;
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i4);
    }
}
