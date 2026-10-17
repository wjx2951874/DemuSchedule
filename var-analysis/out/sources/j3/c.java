package j3;

import x2.e;
import x2.f;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public abstract class c extends x2.a implements x2.e {
    public static final a c = new a();

    public static final class a extends x2.b<x2.e, c> {

        /* renamed from: j3.c$a$a, reason: collision with other inner class name */
        public static final class C0045a extends c3.c implements b3.b<f.a, c> {
            public static final C0045a c = new C0045a();

            public C0045a() {
                super(1);
            }

            @Override // b3.b
            public final c c(f.a aVar) {
                f.a aVar2 = aVar;
                if (!(aVar2 instanceof c)) {
                    aVar2 = null;
                }
                return (c) aVar2;
            }
        }

        public a() {
            super(e.a.c, C0045a.c);
        }
    }

    public c() {
        super(e.a.c);
    }

    @Override // x2.a, x2.f.a, x2.f
    public final <E extends f.a> E get(f.b<E> bVar) {
        c3.b.e(bVar, "key");
        if (bVar instanceof x2.b) {
            x2.b bVar2 = (x2.b) bVar;
            f.b<?> key = getKey();
            c3.b.e(key, "key");
            if (key == bVar2 || bVar2.f3889d == key) {
                E e4 = (E) bVar2.c.c(this);
                if (e4 instanceof f.a) {
                    return e4;
                }
            }
        } else if (e.a.c == bVar) {
            return this;
        }
        return null;
    }

    @Override // x2.a, x2.f
    public final x2.f minusKey(f.b<?> bVar) {
        c3.b.e(bVar, "key");
        boolean z3 = bVar instanceof x2.b;
        x2.h hVar = x2.h.c;
        if (z3) {
            x2.b bVar2 = (x2.b) bVar;
            f.b<?> key = getKey();
            c3.b.e(key, "key");
            if ((key == bVar2 || bVar2.f3889d == key) && ((f.a) bVar2.c.c(this)) != null) {
                return hVar;
            }
        } else if (e.a.c == bVar) {
            return hVar;
        }
        return this;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + v2.e.h(this);
    }
}
