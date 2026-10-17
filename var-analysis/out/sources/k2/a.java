package k2;

import android.graphics.Typeface;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a extends androidx.activity.result.c {
    public final Typeface c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC0047a f2848d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f2849e;

    /* renamed from: k2.a$a, reason: collision with other inner class name */
    public interface InterfaceC0047a {
    }

    public a(i2.b bVar, Typeface typeface) {
        this.c = typeface;
        this.f2848d = bVar;
    }

    @Override // androidx.activity.result.c
    public final void i(int i4) {
        if (this.f2849e) {
            return;
        }
        i2.c cVar = ((i2.b) this.f2848d).f2684a;
        a aVar = cVar.v;
        boolean z3 = true;
        if (aVar != null) {
            aVar.f2849e = true;
        }
        Typeface typeface = cVar.f2700s;
        Typeface typeface2 = this.c;
        if (typeface != typeface2) {
            cVar.f2700s = typeface2;
        } else {
            z3 = false;
        }
        if (z3) {
            cVar.h();
        }
    }

    @Override // androidx.activity.result.c
    public final void k(Typeface typeface, boolean z3) {
        if (this.f2849e) {
            return;
        }
        i2.c cVar = ((i2.b) this.f2848d).f2684a;
        a aVar = cVar.v;
        boolean z4 = true;
        if (aVar != null) {
            aVar.f2849e = true;
        }
        if (cVar.f2700s != typeface) {
            cVar.f2700s = typeface;
        } else {
            z4 = false;
        }
        if (z4) {
            cVar.h();
        }
    }
}
