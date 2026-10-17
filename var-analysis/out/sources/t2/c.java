package t2;

import com.xiaomi.xms.wearable.tasks.OnFailureListener;
import com.xiaomi.xms.wearable.tasks.Task;
import java.util.concurrent.Executor;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class c<TResult> implements t2.a<TResult> {

    /* renamed from: a, reason: collision with root package name */
    public final OnFailureListener f3592a;

    /* renamed from: b, reason: collision with root package name */
    public final Executor f3593b;
    public final Object c = new Object();

    public class a implements Runnable {
        public final /* synthetic */ Task c;

        public a(Task task) {
            this.c = task;
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (c.this.c) {
                OnFailureListener onFailureListener = c.this.f3592a;
                if (onFailureListener != null) {
                    onFailureListener.onFailure(this.c.getException());
                }
            }
        }
    }

    public c(Executor executor, OnFailureListener onFailureListener) {
        this.f3592a = onFailureListener;
        this.f3593b = executor;
    }

    @Override // t2.a
    public final void a(Task<TResult> task) {
        if (task.isSuccessful()) {
            return;
        }
        this.f3593b.execute(new a(task));
    }
}
