package t2;

import com.xiaomi.xms.wearable.tasks.OnSuccessListener;
import com.xiaomi.xms.wearable.tasks.Task;
import java.util.concurrent.Executor;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class e<TResult> implements t2.a<TResult> {

    /* renamed from: a, reason: collision with root package name */
    public final OnSuccessListener<? super TResult> f3599a;

    /* renamed from: b, reason: collision with root package name */
    public final Executor f3600b;
    public final Object c = new Object();

    public class a implements Runnable {
        public final /* synthetic */ Task c;

        public a(Task task) {
            this.c = task;
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (e.this.c) {
                OnSuccessListener<? super TResult> onSuccessListener = e.this.f3599a;
                if (onSuccessListener != null) {
                    onSuccessListener.onSuccess((Object) this.c.getResult());
                }
            }
        }
    }

    public e(Executor executor, OnSuccessListener<? super TResult> onSuccessListener) {
        this.f3599a = onSuccessListener;
        this.f3600b = executor;
    }

    @Override // t2.a
    public final void a(Task<TResult> task) {
        if (task.isSuccessful()) {
            this.f3600b.execute(new a(task));
        }
    }
}
