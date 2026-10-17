package y;

import y.g;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class f implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g.a f3906d;

    public f(g.a aVar, int i4) {
        this.f3906d = aVar;
        this.c = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f3906d.c(this.c);
    }
}
