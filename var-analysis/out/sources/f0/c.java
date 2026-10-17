package f0;

import p.e;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class c<T> extends e {

    /* renamed from: d, reason: collision with root package name */
    public final Object f2428d;

    public c(int i4) {
        super(i4, 1);
        this.f2428d = new Object();
    }

    @Override // p.e
    public final T a() {
        T t;
        synchronized (this.f2428d) {
            t = (T) super.a();
        }
        return t;
    }

    @Override // p.e
    public final boolean b(T t) {
        boolean b4;
        synchronized (this.f2428d) {
            b4 = super.b(t);
        }
        return b4;
    }
}
