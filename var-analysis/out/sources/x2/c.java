package x2;

import java.io.Serializable;
import x2.f;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class c implements f, Serializable {
    public final f c;

    /* renamed from: d, reason: collision with root package name */
    public final f.a f3890d;

    public static final class a extends c3.c implements b3.c<String, f.a, String> {
        public static final a c = new a();

        public a() {
            super(2);
        }

        @Override // b3.c
        public final String b(String str, f.a aVar) {
            String str2 = str;
            f.a aVar2 = aVar;
            c3.b.e(str2, "acc");
            c3.b.e(aVar2, "element");
            if (str2.length() == 0) {
                return aVar2.toString();
            }
            return str2 + ", " + aVar2;
        }
    }

    public c(f.a aVar, f fVar) {
        c3.b.e(fVar, "left");
        c3.b.e(aVar, "element");
        this.c = fVar;
        this.f3890d = aVar;
    }

    public final boolean equals(Object obj) {
        boolean z3;
        if (this != obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            cVar.getClass();
            int i4 = 2;
            c cVar2 = cVar;
            int i5 = 2;
            while (true) {
                f fVar = cVar2.c;
                cVar2 = fVar instanceof c ? (c) fVar : null;
                if (cVar2 == null) {
                    break;
                }
                i5++;
            }
            c cVar3 = this;
            while (true) {
                f fVar2 = cVar3.c;
                cVar3 = fVar2 instanceof c ? (c) fVar2 : null;
                if (cVar3 == null) {
                    break;
                }
                i4++;
            }
            if (i5 != i4) {
                return false;
            }
            c cVar4 = this;
            while (true) {
                f.a aVar = cVar4.f3890d;
                if (!c3.b.a(cVar.get(aVar.getKey()), aVar)) {
                    z3 = false;
                    break;
                }
                f fVar3 = cVar4.c;
                if (!(fVar3 instanceof c)) {
                    f.a aVar2 = (f.a) fVar3;
                    z3 = c3.b.a(cVar.get(aVar2.getKey()), aVar2);
                    break;
                }
                cVar4 = (c) fVar3;
            }
            if (!z3) {
                return false;
            }
        }
        return true;
    }

    @Override // x2.f
    public final <R> R fold(R r4, b3.c<? super R, ? super f.a, ? extends R> cVar) {
        return cVar.b((Object) this.c.fold(r4, cVar), this.f3890d);
    }

    @Override // x2.f
    public final <E extends f.a> E get(f.b<E> bVar) {
        c3.b.e(bVar, "key");
        c cVar = this;
        while (true) {
            E e4 = (E) cVar.f3890d.get(bVar);
            if (e4 != null) {
                return e4;
            }
            f fVar = cVar.c;
            if (!(fVar instanceof c)) {
                return (E) fVar.get(bVar);
            }
            cVar = (c) fVar;
        }
    }

    public final int hashCode() {
        return this.f3890d.hashCode() + this.c.hashCode();
    }

    @Override // x2.f
    public final f minusKey(f.b<?> bVar) {
        c3.b.e(bVar, "key");
        f.a aVar = this.f3890d;
        f.a aVar2 = aVar.get(bVar);
        f fVar = this.c;
        if (aVar2 != null) {
            return fVar;
        }
        f minusKey = fVar.minusKey(bVar);
        return minusKey == fVar ? this : minusKey == h.c ? aVar : new c(aVar, minusKey);
    }

    public final String toString() {
        return "[" + ((String) fold("", a.c)) + ']';
    }
}
