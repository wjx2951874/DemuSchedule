package q;

import com.xiaomi.xms.wearable.node.DataSubscribeResult;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import r.o;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class c {

    /* renamed from: b, reason: collision with root package name */
    public int f3319b;
    public boolean c;

    /* renamed from: d, reason: collision with root package name */
    public final d f3320d;

    /* renamed from: e, reason: collision with root package name */
    public final a f3321e;

    /* renamed from: f, reason: collision with root package name */
    public c f3322f;

    /* renamed from: i, reason: collision with root package name */
    public p.h f3324i;

    /* renamed from: a, reason: collision with root package name */
    public HashSet<c> f3318a = null;
    public int g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f3323h = -1;

    public enum a {
        /* JADX INFO: Fake field, exist only in values array */
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public c(d dVar, a aVar) {
        this.f3320d = dVar;
        this.f3321e = aVar;
    }

    public final void a(c cVar, int i4, int i5) {
        if (cVar == null) {
            g();
            return;
        }
        this.f3322f = cVar;
        if (cVar.f3318a == null) {
            cVar.f3318a = new HashSet<>();
        }
        HashSet<c> hashSet = this.f3322f.f3318a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        if (i4 > 0) {
            this.g = i4;
        } else {
            this.g = 0;
        }
        this.f3323h = i5;
    }

    public final void b(int i4, o oVar, ArrayList arrayList) {
        HashSet<c> hashSet = this.f3318a;
        if (hashSet != null) {
            Iterator<c> it = hashSet.iterator();
            while (it.hasNext()) {
                r.i.a(it.next().f3320d, i4, arrayList, oVar);
            }
        }
    }

    public final int c() {
        if (this.c) {
            return this.f3319b;
        }
        return 0;
    }

    public final int d() {
        c cVar;
        if (this.f3320d.f3338d0 == 8) {
            return 0;
        }
        int i4 = this.f3323h;
        return (i4 <= -1 || (cVar = this.f3322f) == null || cVar.f3320d.f3338d0 != 8) ? this.g : i4;
    }

    public final boolean e() {
        c cVar;
        HashSet<c> hashSet = this.f3318a;
        if (hashSet == null) {
            return false;
        }
        Iterator<c> it = hashSet.iterator();
        while (it.hasNext()) {
            c next = it.next();
            a aVar = next.f3321e;
            int ordinal = aVar.ordinal();
            d dVar = next.f3320d;
            switch (ordinal) {
                case 0:
                case 5:
                case 6:
                case 7:
                case 8:
                    cVar = null;
                    break;
                case 1:
                    cVar = dVar.G;
                    break;
                case 2:
                    cVar = dVar.H;
                    break;
                case 3:
                    cVar = dVar.E;
                    break;
                case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                    cVar = dVar.F;
                    break;
                default:
                    throw new AssertionError(aVar.name());
            }
            if (cVar.f()) {
                return true;
            }
        }
        return false;
    }

    public final boolean f() {
        return this.f3322f != null;
    }

    public final void g() {
        HashSet<c> hashSet;
        c cVar = this.f3322f;
        if (cVar != null && (hashSet = cVar.f3318a) != null) {
            hashSet.remove(this);
            if (this.f3322f.f3318a.size() == 0) {
                this.f3322f.f3318a = null;
            }
        }
        this.f3318a = null;
        this.f3322f = null;
        this.g = 0;
        this.f3323h = -1;
        this.c = false;
        this.f3319b = 0;
    }

    public final void h() {
        p.h hVar = this.f3324i;
        if (hVar == null) {
            this.f3324i = new p.h(1);
        } else {
            hVar.c();
        }
    }

    public final void i(int i4) {
        this.f3319b = i4;
        this.c = true;
    }

    public final String toString() {
        return this.f3320d.f3340e0 + ":" + this.f3321e.toString();
    }
}
