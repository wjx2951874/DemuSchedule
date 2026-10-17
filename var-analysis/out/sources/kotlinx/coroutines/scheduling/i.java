package kotlinx.coroutines.scheduling;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class i extends g {

    /* renamed from: e, reason: collision with root package name */
    public final Runnable f2892e;

    public i(Runnable runnable, long j4, h hVar) {
        super(j4, hVar);
        this.f2892e = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f2892e.run();
        } finally {
            this.f2891d.e();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.f2892e;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(v2.e.h(runnable));
        sb.append(", ");
        sb.append(this.c);
        sb.append(", ");
        sb.append(this.f2891d);
        sb.append(']');
        return sb.toString();
    }
}
