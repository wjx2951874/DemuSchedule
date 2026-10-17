package t2;

import d.r;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class f implements Runnable {
    public final /* synthetic */ h c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f3602d;

    public f(h hVar, r rVar) {
        this.c = hVar;
        this.f3602d = rVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.c.run();
        } catch (Exception e4) {
            this.f3602d.a(e4);
        }
    }
}
