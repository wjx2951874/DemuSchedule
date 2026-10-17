package k3;

import android.os.Handler;
import j3.e;
import j3.j;
import p.g;
import u2.d;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a extends b {
    private volatile a _immediate;

    /* renamed from: d, reason: collision with root package name */
    public final a f2866d;

    /* renamed from: e, reason: collision with root package name */
    public final Handler f2867e;

    /* renamed from: f, reason: collision with root package name */
    public final String f2868f;
    public final boolean g;

    public a(Handler handler) {
        this(handler, null, false);
    }

    @Override // j3.j
    public final j a() {
        return this.f2866d;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof a) && ((a) obj).f2867e == this.f2867e;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f2867e);
    }

    @Override // j3.j, j3.c
    public final String toString() {
        j jVar;
        String str;
        int i4 = e.f2824a;
        j jVar2 = l3.c.f2950a;
        if (this == jVar2) {
            str = "Dispatchers.Main";
        } else {
            try {
                jVar = jVar2.a();
            } catch (UnsupportedOperationException unused) {
                jVar = null;
            }
            str = this == jVar ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String str2 = this.f2868f;
        if (str2 == null) {
            str2 = this.f2867e.toString();
        }
        return this.g ? g.a(str2, ".immediate") : str2;
    }

    public a(Handler handler, String str, boolean z3) {
        this.f2867e = handler;
        this.f2868f = str;
        this.g = z3;
        this._immediate = z3 ? this : null;
        a aVar = this._immediate;
        if (aVar == null) {
            aVar = new a(handler, str, true);
            this._immediate = aVar;
            d dVar = d.f3706a;
        }
        this.f2866d = aVar;
    }
}
