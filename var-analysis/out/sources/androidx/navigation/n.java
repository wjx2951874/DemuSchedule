package androidx.navigation;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f1170a;

    /* renamed from: b, reason: collision with root package name */
    public final int f1171b;
    public final boolean c;

    /* renamed from: d, reason: collision with root package name */
    public final int f1172d;

    /* renamed from: e, reason: collision with root package name */
    public final int f1173e;

    /* renamed from: f, reason: collision with root package name */
    public final int f1174f;
    public final int g;

    public n(boolean z3, int i4, boolean z4, int i5, int i6, int i7, int i8) {
        this.f1170a = z3;
        this.f1171b = i4;
        this.c = z4;
        this.f1172d = i5;
        this.f1173e = i6;
        this.f1174f = i7;
        this.g = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n.class != obj.getClass()) {
            return false;
        }
        n nVar = (n) obj;
        return this.f1170a == nVar.f1170a && this.f1171b == nVar.f1171b && this.c == nVar.c && this.f1172d == nVar.f1172d && this.f1173e == nVar.f1173e && this.f1174f == nVar.f1174f && this.g == nVar.g;
    }

    public final int hashCode() {
        return ((((((((((((this.f1170a ? 1 : 0) * 31) + this.f1171b) * 31) + (this.c ? 1 : 0)) * 31) + this.f1172d) * 31) + this.f1173e) * 31) + this.f1174f) * 31) + this.g;
    }
}
