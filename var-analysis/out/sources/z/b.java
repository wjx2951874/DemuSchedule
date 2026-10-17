package z;

import android.graphics.Insets;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b {

    /* renamed from: e, reason: collision with root package name */
    public static final b f3923e = new b(0, 0, 0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final int f3924a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3925b;
    public final int c;

    /* renamed from: d, reason: collision with root package name */
    public final int f3926d;

    public b(int i4, int i5, int i6, int i7) {
        this.f3924a = i4;
        this.f3925b = i5;
        this.c = i6;
        this.f3926d = i7;
    }

    public static b a(int i4, int i5, int i6, int i7) {
        return (i4 == 0 && i5 == 0 && i6 == 0 && i7 == 0) ? f3923e : new b(i4, i5, i6, i7);
    }

    public static b b(Insets insets) {
        int i4;
        int i5;
        int i6;
        int i7;
        i4 = insets.left;
        i5 = insets.top;
        i6 = insets.right;
        i7 = insets.bottom;
        return a(i4, i5, i6, i7);
    }

    public final Insets c() {
        Insets of;
        of = Insets.of(this.f3924a, this.f3925b, this.c, this.f3926d);
        return of;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f3926d == bVar.f3926d && this.f3924a == bVar.f3924a && this.c == bVar.c && this.f3925b == bVar.f3925b;
    }

    public final int hashCode() {
        return (((((this.f3924a * 31) + this.f3925b) * 31) + this.c) * 31) + this.f3926d;
    }

    public final String toString() {
        return "Insets{left=" + this.f3924a + ", top=" + this.f3925b + ", right=" + this.c + ", bottom=" + this.f3926d + '}';
    }
}
