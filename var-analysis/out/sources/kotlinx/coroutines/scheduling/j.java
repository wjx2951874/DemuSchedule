package kotlinx.coroutines.scheduling;

import java.util.concurrent.TimeUnit;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public static final long f2893a = v2.e.n("kotlinx.coroutines.scheduler.resolution.ns", 100000, 1, Long.MAX_VALUE);

    /* renamed from: b, reason: collision with root package name */
    public static final int f2894b;
    public static final int c;

    /* renamed from: d, reason: collision with root package name */
    public static final long f2895d;

    /* renamed from: e, reason: collision with root package name */
    public static final f f2896e;

    static {
        v2.e.o("kotlinx.coroutines.scheduler.blocking.parallelism", 16, 0, 0, 12);
        int i4 = l3.d.f2951a;
        int o = v2.e.o("kotlinx.coroutines.scheduler.core.pool.size", i4 >= 2 ? i4 : 2, 1, 0, 8);
        f2894b = o;
        c = v2.e.o("kotlinx.coroutines.scheduler.max.pool.size", v2.e.c(i4 * 128, o, 2097150), 0, 2097150, 4);
        f2895d = TimeUnit.SECONDS.toNanos(v2.e.n("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f2896e = f.c;
    }
}
