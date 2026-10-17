package androidx.fragment.app;

import android.graphics.Rect;
import android.view.View;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class i implements Runnable {
    public final /* synthetic */ n0 c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f926d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Rect f927e;

    public i(n0 n0Var, View view, Rect rect) {
        this.c = n0Var;
        this.f926d = view;
        this.f927e = rect;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.getClass();
        n0.g(this.f926d, this.f927e);
    }
}
