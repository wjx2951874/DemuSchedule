package o2;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class d {

    /* renamed from: b, reason: collision with root package name */
    public static d f3237b;

    /* renamed from: a, reason: collision with root package name */
    public final Object f3238a = new Object();

    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            d dVar = d.this;
            b bVar = (b) message.obj;
            synchronized (dVar.f3238a) {
                if (bVar == null) {
                    bVar.getClass();
                    throw null;
                }
            }
            return true;
        }
    }

    public static class b {
    }

    public d() {
        new Handler(Looper.getMainLooper(), new a());
    }

    public final void a() {
        synchronized (this.f3238a) {
        }
    }
}
