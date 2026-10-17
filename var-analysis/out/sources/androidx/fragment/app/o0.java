package androidx.fragment.app;

import androidx.lifecycle.d;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class o0 implements androidx.savedstate.c, androidx.lifecycle.s {
    public final androidx.lifecycle.r c;

    /* renamed from: d, reason: collision with root package name */
    public androidx.lifecycle.i f992d = null;

    /* renamed from: e, reason: collision with root package name */
    public androidx.savedstate.b f993e = null;

    public o0(androidx.lifecycle.r rVar) {
        this.c = rVar;
    }

    @Override // androidx.savedstate.c
    public final androidx.savedstate.a b() {
        e();
        return this.f993e.f1561b;
    }

    public final void c(d.b bVar) {
        this.f992d.e(bVar);
    }

    public final void e() {
        if (this.f992d == null) {
            this.f992d = new androidx.lifecycle.i(this);
            this.f993e = new androidx.savedstate.b(this);
        }
    }

    @Override // androidx.lifecycle.s
    public final androidx.lifecycle.r g() {
        e();
        return this.c;
    }

    @Override // androidx.lifecycle.h
    public final androidx.lifecycle.i j() {
        e();
        return this.f992d;
    }
}
