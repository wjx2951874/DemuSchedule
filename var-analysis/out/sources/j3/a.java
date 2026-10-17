package j3;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a extends i {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f2821d = 0;

    static {
        String str;
        new a();
        try {
            str = System.getProperty("kotlinx.coroutines.default.parallelism");
        } catch (Throwable unused) {
            str = null;
        }
        if (str != null) {
            Integer t = i3.f.t(str);
            if (t == null || t.intValue() < 1) {
                throw new IllegalStateException("Expected positive number in kotlinx.coroutines.default.parallelism, but has ".concat(str).toString());
            }
            t.intValue();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Close cannot be invoked on CommonPool".toString());
    }

    @Override // j3.c
    public final String toString() {
        return "CommonPool";
    }
}
