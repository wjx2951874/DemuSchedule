package androidx.fragment.app;

import androidx.fragment.app.s0;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class h implements Runnable {
    public final /* synthetic */ s0.b c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0.b f905d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f906e;

    public h(s0.b bVar, s0.b bVar2, boolean z3, n.b bVar3) {
        this.c = bVar;
        this.f905d = bVar2;
        this.f906e = z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i0.a(this.c.c, this.f905d.c, this.f906e);
    }
}
