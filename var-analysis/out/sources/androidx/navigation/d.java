package androidx.navigation;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final o f1121a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f1122b;
    public final boolean c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f1123d;

    public d(o<?> oVar, boolean z3, Object obj, boolean z4) {
        if (!oVar.f1184a && z3) {
            throw new IllegalArgumentException(oVar.b() + " does not allow nullable values");
        }
        if (!z3 && z4 && obj == null) {
            throw new IllegalArgumentException("Argument with type " + oVar.b() + " has null value but is not nullable.");
        }
        this.f1121a = oVar;
        this.f1122b = z3;
        this.f1123d = obj;
        this.c = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f1122b != dVar.f1122b || this.c != dVar.c || !this.f1121a.equals(dVar.f1121a)) {
            return false;
        }
        Object obj2 = dVar.f1123d;
        Object obj3 = this.f1123d;
        return obj3 != null ? obj3.equals(obj2) : obj2 == null;
    }

    public final int hashCode() {
        int hashCode = ((((this.f1121a.hashCode() * 31) + (this.f1122b ? 1 : 0)) * 31) + (this.c ? 1 : 0)) * 31;
        Object obj = this.f1123d;
        return hashCode + (obj != null ? obj.hashCode() : 0);
    }
}
