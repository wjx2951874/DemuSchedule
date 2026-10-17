package f3;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class c extends a {

    /* renamed from: f, reason: collision with root package name */
    public static final c f2473f = new c(1, 0);

    public c(int i4, int i5) {
        super(i4, i5, 1);
    }

    @Override // f3.a
    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            if (!isEmpty() || !((c) obj).isEmpty()) {
                c cVar = (c) obj;
                if (this.c == cVar.c) {
                    if (this.f2468d == cVar.f2468d) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // f3.a
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.c * 31) + this.f2468d;
    }

    @Override // f3.a
    public final boolean isEmpty() {
        return this.c > this.f2468d;
    }

    @Override // f3.a
    public final String toString() {
        return this.c + ".." + this.f2468d;
    }
}
