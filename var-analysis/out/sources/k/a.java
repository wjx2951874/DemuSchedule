package k;

import androidx.activity.result.c;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a extends c {

    /* renamed from: d, reason: collision with root package name */
    public static volatile a f2829d;
    public final b c = new b();

    public static a m() {
        if (f2829d != null) {
            return f2829d;
        }
        synchronized (a.class) {
            if (f2829d == null) {
                f2829d = new a();
            }
        }
        return f2829d;
    }
}
