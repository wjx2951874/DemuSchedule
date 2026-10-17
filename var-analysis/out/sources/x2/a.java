package x2;

import x2.f;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public abstract class a implements f.a {
    private final f.b<?> key;

    public a(f.b<?> bVar) {
        c3.b.e(bVar, "key");
        this.key = bVar;
    }

    @Override // x2.f
    public <R> R fold(R r4, b3.c<? super R, ? super f.a, ? extends R> cVar) {
        c3.b.e(cVar, "operation");
        return cVar.b(r4, this);
    }

    @Override // x2.f.a, x2.f
    public <E extends f.a> E get(f.b<E> bVar) {
        c3.b.e(bVar, "key");
        if (c3.b.a(getKey(), bVar)) {
            return this;
        }
        return null;
    }

    @Override // x2.f.a
    public f.b<?> getKey() {
        return this.key;
    }

    @Override // x2.f
    public f minusKey(f.b<?> bVar) {
        c3.b.e(bVar, "key");
        return c3.b.a(getKey(), bVar) ? h.c : this;
    }

    public f plus(f fVar) {
        c3.b.e(fVar, "context");
        return fVar == h.c ? this : (f) fVar.fold(this, g.c);
    }
}
