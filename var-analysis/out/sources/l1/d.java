package l1;

import android.util.Log;
import l1.b;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class d extends c3.c implements b3.a<u2.d> {
    public static final d c = new d();

    public d() {
        super(0);
    }

    @Override // b3.a
    public final u2.d a() {
        while (true) {
            try {
                b.a poll = b.f2914d.poll();
                if (poll != null) {
                    b.a(poll);
                } else {
                    Thread.sleep(100L);
                }
            } catch (Exception e4) {
                Log.e("Logger", "处理日志失败", e4);
            }
        }
    }
}
