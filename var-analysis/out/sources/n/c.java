package n;

import java.util.Map;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class c extends g<Object, Object> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f3043d;

    public c(d dVar) {
        this.f3043d = dVar;
    }

    @Override // n.g
    public final void a() {
        this.f3043d.clear();
    }

    @Override // n.g
    public final Object b(int i4, int i5) {
        return this.f3043d.f3049d[i4];
    }

    @Override // n.g
    public final Map<Object, Object> c() {
        throw new UnsupportedOperationException("not a map");
    }

    @Override // n.g
    public final int d() {
        return this.f3043d.f3050e;
    }

    @Override // n.g
    public final int e(Object obj) {
        return this.f3043d.indexOf(obj);
    }

    @Override // n.g
    public final int f(Object obj) {
        return this.f3043d.indexOf(obj);
    }

    @Override // n.g
    public final void g(Object obj, Object obj2) {
        this.f3043d.add(obj);
    }

    @Override // n.g
    public final void h(int i4) {
        this.f3043d.e(i4);
    }

    @Override // n.g
    public final Object i(int i4, Object obj) {
        throw new UnsupportedOperationException("not a map");
    }
}
