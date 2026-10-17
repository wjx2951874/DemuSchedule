package kotlinx.coroutines.scheduling;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b extends c {

    /* renamed from: e, reason: collision with root package name */
    public static final b f2884e;

    static {
        b bVar = new b();
        f2884e = bVar;
        int i4 = l3.d.f2951a;
        if (64 >= i4) {
            i4 = 64;
        }
        new e(bVar, v2.e.o("kotlinx.coroutines.io.parallelism", i4, 0, 0, 12));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // j3.c
    public final String toString() {
        return "Dispatchers.Default";
    }
}
