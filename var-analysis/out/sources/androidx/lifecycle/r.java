package androidx.lifecycle;

import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap<String, p> f1101a = new HashMap<>();

    public final void a() {
        for (p pVar : this.f1101a.values()) {
            HashMap hashMap = pVar.f1098a;
            if (hashMap != null) {
                synchronized (hashMap) {
                    for (Object obj : pVar.f1098a.values()) {
                        if (obj instanceof Closeable) {
                            try {
                                ((Closeable) obj).close();
                            } catch (IOException e4) {
                                throw new RuntimeException(e4);
                            }
                        }
                    }
                }
            }
            pVar.a();
        }
        this.f1101a.clear();
    }
}
