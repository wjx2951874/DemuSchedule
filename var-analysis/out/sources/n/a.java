package n;

import java.util.Map;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a extends g<Object, Object> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f3041d;

    public a(b bVar) {
        this.f3041d = bVar;
    }

    @Override // n.g
    public final void a() {
        this.f3041d.clear();
    }

    @Override // n.g
    public final Object b(int i4, int i5) {
        return this.f3041d.f3070d[(i4 << 1) + i5];
    }

    @Override // n.g
    public final Map<Object, Object> c() {
        return this.f3041d;
    }

    @Override // n.g
    public final int d() {
        return this.f3041d.f3071e;
    }

    @Override // n.g
    public final int e(Object obj) {
        return this.f3041d.e(obj);
    }

    @Override // n.g
    public final int f(Object obj) {
        return this.f3041d.g(obj);
    }

    @Override // n.g
    public final void g(Object obj, Object obj2) {
        this.f3041d.put(obj, obj2);
    }

    @Override // n.g
    public final void h(int i4) {
        this.f3041d.i(i4);
    }

    @Override // n.g
    public final Object i(int i4, Object obj) {
        int i5 = (i4 << 1) + 1;
        Object[] objArr = this.f3041d.f3070d;
        Object obj2 = objArr[i5];
        objArr[i5] = obj;
        return obj2;
    }
}
