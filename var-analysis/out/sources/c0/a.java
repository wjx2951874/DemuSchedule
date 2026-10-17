package c0;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public boolean f1575a;

    /* renamed from: b, reason: collision with root package name */
    public InterfaceC0017a f1576b;
    public boolean c;

    /* renamed from: c0.a$a, reason: collision with other inner class name */
    public interface InterfaceC0017a {
        void onCancel();
    }

    public final void a() {
        synchronized (this) {
            if (this.f1575a) {
                return;
            }
            this.f1575a = true;
            this.c = true;
            InterfaceC0017a interfaceC0017a = this.f1576b;
            if (interfaceC0017a != null) {
                try {
                    interfaceC0017a.onCancel();
                } catch (Throwable th) {
                    synchronized (this) {
                        this.c = false;
                        notifyAll();
                        throw th;
                    }
                }
            }
            synchronized (this) {
                this.c = false;
                notifyAll();
            }
        }
    }

    public final void b(InterfaceC0017a interfaceC0017a) {
        synchronized (this) {
            while (this.c) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                }
            }
            if (this.f1576b == interfaceC0017a) {
                return;
            }
            this.f1576b = interfaceC0017a;
            if (this.f1575a) {
                interfaceC0017a.onCancel();
            }
        }
    }
}
