package t2;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b {

    /* renamed from: b, reason: collision with root package name */
    public static final b f3589b = new b();
    public static final int c;

    /* renamed from: d, reason: collision with root package name */
    public static final int f3590d;

    /* renamed from: a, reason: collision with root package name */
    public final a f3591a = new a();

    public static class a implements Executor {
        public final Handler c = new Handler(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            this.c.post(runnable);
        }
    }

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        c = availableProcessors + 1;
        f3590d = (availableProcessors * 2) + 1;
    }
}
