package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.l;
import c0.a;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class g implements a.InterfaceC0017a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f900a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f901b;
    public final /* synthetic */ l.a c;

    public g(View view, ViewGroup viewGroup, l.a aVar) {
        this.f900a = view;
        this.f901b = viewGroup;
        this.c = aVar;
    }

    @Override // c0.a.InterfaceC0017a
    public final void onCancel() {
        View view = this.f900a;
        view.clearAnimation();
        this.f901b.endViewTransition(view);
        this.c.a();
    }
}
