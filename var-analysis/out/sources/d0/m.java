package d0;

import android.os.Process;
import java.util.concurrent.ThreadFactory;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class m implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    public final String f2342a = "fonts-androidx";

    /* renamed from: b, reason: collision with root package name */
    public final int f2343b = 10;

    public static class a extends Thread {
        public final int c;

        public a(Runnable runnable, String str, int i4) {
            super(runnable, str);
            this.c = i4;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            Process.setThreadPriority(this.c);
            super.run();
        }
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new a(runnable, this.f2342a, this.f2343b);
    }
}
