package t2;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import t2.b;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class g {
    public static final g c = new g();

    /* renamed from: a, reason: collision with root package name */
    public final ThreadPoolExecutor f3603a;

    /* renamed from: b, reason: collision with root package name */
    public final b.a f3604b;

    public g() {
        b bVar = b.f3589b;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(b.c, b.f3590d, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f3603a = threadPoolExecutor;
        this.f3604b = b.f3589b.f3591a;
    }
}
