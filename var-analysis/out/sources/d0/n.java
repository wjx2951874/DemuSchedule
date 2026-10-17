package d0;

import android.os.Handler;
import java.util.concurrent.Callable;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class n<T> implements Runnable {
    public final Callable<T> c;

    /* renamed from: d, reason: collision with root package name */
    public final f0.a<T> f2344d;

    /* renamed from: e, reason: collision with root package name */
    public final Handler f2345e;

    public class a implements Runnable {
        public final /* synthetic */ f0.a c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Object f2346d;

        public a(f0.a aVar, Object obj) {
            this.c = aVar;
            this.f2346d = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            this.c.accept(this.f2346d);
        }
    }

    public n(Handler handler, h hVar, i iVar) {
        this.c = hVar;
        this.f2344d = iVar;
        this.f2345e = handler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        T t;
        try {
            t = this.c.call();
        } catch (Exception unused) {
            t = null;
        }
        this.f2345e.post(new a(this.f2344d, t));
    }
}
