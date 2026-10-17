package y0;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f3918a;

    /* renamed from: b, reason: collision with root package name */
    public final String f3919b;
    public final String c;

    public c(String str, String str2, String str3) {
        c3.b.e(str, "apiUrl");
        c3.b.e(str2, "token");
        c3.b.e(str3, "model");
        this.f3918a = str;
        this.f3919b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return c3.b.a(this.f3918a, cVar.f3918a) && c3.b.a(this.f3919b, cVar.f3919b) && c3.b.a(this.c, cVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.f3919b.hashCode() + (this.f3918a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "AiVisionConfig(apiUrl=" + this.f3918a + ", token=" + this.f3919b + ", model=" + this.c + ')';
    }
}
