package androidx.fragment.app;

import android.util.Log;
import java.io.Writer;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class p0 extends Writer {

    /* renamed from: d, reason: collision with root package name */
    public final StringBuilder f995d = new StringBuilder(128);
    public final String c = "FragmentManager";

    public final void a() {
        StringBuilder sb = this.f995d;
        if (sb.length() > 0) {
            Log.d(this.c, sb.toString());
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
        a();
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i4, int i5) {
        for (int i6 = 0; i6 < i5; i6++) {
            char c = cArr[i4 + i6];
            if (c == '\n') {
                a();
            } else {
                this.f995d.append(c);
            }
        }
    }
}
