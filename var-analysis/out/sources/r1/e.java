package r1;

import android.view.View;
import g0.s;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final View f3512a;

    /* renamed from: b, reason: collision with root package name */
    public int f3513b;
    public int c;

    /* renamed from: d, reason: collision with root package name */
    public int f3514d;

    public e(View view) {
        this.f3512a = view;
    }

    public final void a() {
        int i4 = this.f3514d;
        View view = this.f3512a;
        s.k(view, i4 - (view.getTop() - this.f3513b));
        s.j(view, 0 - (view.getLeft() - this.c));
    }
}
