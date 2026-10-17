package r;

import androidx.fragment.app.u0;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class f implements d {

    /* renamed from: d, reason: collision with root package name */
    public final p f3468d;

    /* renamed from: f, reason: collision with root package name */
    public int f3470f;
    public int g;

    /* renamed from: a, reason: collision with root package name */
    public p f3466a = null;

    /* renamed from: b, reason: collision with root package name */
    public boolean f3467b = false;
    public boolean c = false;

    /* renamed from: e, reason: collision with root package name */
    public int f3469e = 1;

    /* renamed from: h, reason: collision with root package name */
    public int f3471h = 1;

    /* renamed from: i, reason: collision with root package name */
    public g f3472i = null;

    /* renamed from: j, reason: collision with root package name */
    public boolean f3473j = false;

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f3474k = new ArrayList();

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f3475l = new ArrayList();

    public f(p pVar) {
        this.f3468d = pVar;
    }

    @Override // r.d
    public final void a(d dVar) {
        ArrayList arrayList = this.f3475l;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((f) it.next()).f3473j) {
                return;
            }
        }
        this.c = true;
        p pVar = this.f3466a;
        if (pVar != null) {
            pVar.a(this);
        }
        if (this.f3467b) {
            this.f3468d.a(this);
            return;
        }
        Iterator it2 = arrayList.iterator();
        f fVar = null;
        int i4 = 0;
        while (it2.hasNext()) {
            f fVar2 = (f) it2.next();
            if (!(fVar2 instanceof g)) {
                i4++;
                fVar = fVar2;
            }
        }
        if (fVar != null && i4 == 1 && fVar.f3473j) {
            g gVar = this.f3472i;
            if (gVar != null) {
                if (!gVar.f3473j) {
                    return;
                } else {
                    this.f3470f = this.f3471h * gVar.g;
                }
            }
            d(fVar.g + this.f3470f);
        }
        p pVar2 = this.f3466a;
        if (pVar2 != null) {
            pVar2.a(this);
        }
    }

    public final void b(d dVar) {
        this.f3474k.add(dVar);
        if (this.f3473j) {
            dVar.a(dVar);
        }
    }

    public final void c() {
        this.f3475l.clear();
        this.f3474k.clear();
        this.f3473j = false;
        this.g = 0;
        this.c = false;
        this.f3467b = false;
    }

    public void d(int i4) {
        if (this.f3473j) {
            return;
        }
        this.f3473j = true;
        this.g = i4;
        Iterator it = this.f3474k.iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            dVar.a(dVar);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f3468d.f3489b.f3340e0);
        sb.append(":");
        sb.append(u0.n(this.f3469e));
        sb.append("(");
        sb.append(this.f3473j ? Integer.valueOf(this.g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.f3475l.size());
        sb.append(":d=");
        sb.append(this.f3474k.size());
        sb.append(">");
        return sb.toString();
    }
}
