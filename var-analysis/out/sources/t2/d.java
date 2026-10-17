package t2;

import com.xiaomi.xms.wearable.tasks.OnFailureListener;
import com.xiaomi.xms.wearable.tasks.OnSuccessListener;
import com.xiaomi.xms.wearable.tasks.Task;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class d<TResult> extends Task<TResult> {

    /* renamed from: b, reason: collision with root package name */
    public boolean f3596b;
    public TResult c;

    /* renamed from: d, reason: collision with root package name */
    public Exception f3597d;

    /* renamed from: a, reason: collision with root package name */
    public final Object f3595a = new Object();

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f3598e = new ArrayList();

    public final void a() {
        synchronized (this.f3595a) {
            Iterator it = this.f3598e.iterator();
            while (it.hasNext()) {
                try {
                    ((a) it.next()).a(this);
                } catch (RuntimeException e4) {
                    throw e4;
                } catch (Exception e5) {
                    throw new RuntimeException(e5);
                }
            }
            this.f3598e = null;
        }
    }

    @Override // com.xiaomi.xms.wearable.tasks.Task
    public final Task<TResult> addOnFailureListener(OnFailureListener onFailureListener) {
        b(new c(g.c.f3604b, onFailureListener));
        return this;
    }

    @Override // com.xiaomi.xms.wearable.tasks.Task
    public final Task<TResult> addOnFailureListener(Executor executor, OnFailureListener onFailureListener) {
        b(new c(executor, onFailureListener));
        return this;
    }

    @Override // com.xiaomi.xms.wearable.tasks.Task
    public final Task<TResult> addOnSuccessListener(OnSuccessListener<? super TResult> onSuccessListener) {
        b(new e(g.c.f3604b, onSuccessListener));
        return this;
    }

    @Override // com.xiaomi.xms.wearable.tasks.Task
    public final Task<TResult> addOnSuccessListener(Executor executor, OnSuccessListener<? super TResult> onSuccessListener) {
        b(new e(executor, onSuccessListener));
        return this;
    }

    public final void b(a aVar) {
        boolean z3;
        synchronized (this.f3595a) {
            synchronized (this.f3595a) {
                z3 = this.f3596b;
            }
            if (!z3) {
                this.f3598e.add(aVar);
            }
        }
        if (z3) {
            aVar.a(this);
        }
    }

    @Override // com.xiaomi.xms.wearable.tasks.Task
    public final Exception getException() {
        Exception exc;
        synchronized (this.f3595a) {
            exc = this.f3597d;
        }
        return exc;
    }

    @Override // com.xiaomi.xms.wearable.tasks.Task
    public final TResult getResult() {
        TResult tresult;
        synchronized (this.f3595a) {
            if (this.f3597d != null) {
                throw new RuntimeException(this.f3597d);
            }
            tresult = this.c;
        }
        return tresult;
    }

    @Override // com.xiaomi.xms.wearable.tasks.Task
    public final <X extends Throwable> TResult getResult(Class<X> cls) {
        TResult tresult;
        synchronized (this.f3595a) {
            if (cls.isInstance(this.f3597d)) {
                throw cls.cast(this.f3597d);
            }
            if (this.f3597d != null) {
                throw new RuntimeException(this.f3597d);
            }
            tresult = this.c;
        }
        return tresult;
    }

    @Override // com.xiaomi.xms.wearable.tasks.Task
    public final boolean isCanceled() {
        return false;
    }

    @Override // com.xiaomi.xms.wearable.tasks.Task
    public final boolean isComplete() {
        boolean z3;
        synchronized (this.f3595a) {
            z3 = this.f3596b;
        }
        return z3;
    }

    @Override // com.xiaomi.xms.wearable.tasks.Task
    public final boolean isSuccessful() {
        boolean z3;
        synchronized (this.f3595a) {
            z3 = this.f3596b && this.f3597d == null;
        }
        return z3;
    }
}
