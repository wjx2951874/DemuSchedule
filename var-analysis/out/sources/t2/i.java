package t2;

import androidx.navigation.s;
import d.r;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class i {
    static {
        new s();
    }

    public static d a(h hVar) {
        ThreadPoolExecutor threadPoolExecutor = g.c.f3603a;
        r rVar = new r(5);
        hVar.c = rVar;
        try {
            threadPoolExecutor.execute(new f(hVar, rVar));
        } catch (Exception e4) {
            rVar.a(e4);
        }
        return (d) rVar.f2271b;
    }
}
