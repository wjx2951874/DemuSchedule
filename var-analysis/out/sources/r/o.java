package r;

import androidx.navigation.s;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class o {

    /* renamed from: f, reason: collision with root package name */
    public static int f3483f;

    /* renamed from: b, reason: collision with root package name */
    public final int f3485b;
    public int c;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList<q.d> f3484a = new ArrayList<>();

    /* renamed from: d, reason: collision with root package name */
    public ArrayList<a> f3486d = null;

    /* renamed from: e, reason: collision with root package name */
    public int f3487e = -1;

    public class a {
        public a(q.d dVar, p.d dVar2) {
            new WeakReference(dVar);
            q.c cVar = dVar.E;
            dVar2.getClass();
            p.d.o(cVar);
            p.d.o(dVar.F);
            p.d.o(dVar.G);
            p.d.o(dVar.H);
            p.d.o(dVar.I);
        }
    }

    public o(int i4) {
        this.f3485b = -1;
        int i5 = f3483f;
        f3483f = i5 + 1;
        this.f3485b = i5;
        this.c = i4;
    }

    public final void a(ArrayList<o> arrayList) {
        int size = this.f3484a.size();
        if (this.f3487e != -1 && size > 0) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                o oVar = arrayList.get(i4);
                if (this.f3487e == oVar.f3485b) {
                    c(this.c, oVar);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public final int b(p.d dVar, int i4) {
        int o;
        q.c cVar;
        ArrayList<q.d> arrayList = this.f3484a;
        if (arrayList.size() == 0) {
            return 0;
        }
        q.e eVar = (q.e) arrayList.get(0).Q;
        dVar.u();
        eVar.b(dVar, false);
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            arrayList.get(i5).b(dVar, false);
        }
        if (i4 == 0 && eVar.f3369u0 > 0) {
            s.g(eVar, dVar, arrayList, 0);
        }
        if (i4 == 1 && eVar.f3370v0 > 0) {
            s.g(eVar, dVar, arrayList, 1);
        }
        try {
            dVar.q();
        } catch (Exception e4) {
            e4.printStackTrace();
        }
        this.f3486d = new ArrayList<>();
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            this.f3486d.add(new a(arrayList.get(i6), dVar));
        }
        if (i4 == 0) {
            o = p.d.o(eVar.E);
            cVar = eVar.G;
        } else {
            o = p.d.o(eVar.F);
            cVar = eVar.H;
        }
        int o4 = p.d.o(cVar);
        dVar.u();
        return o4 - o;
    }

    public final void c(int i4, o oVar) {
        Iterator<q.d> it = this.f3484a.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            int i5 = oVar.f3485b;
            if (!hasNext) {
                this.f3487e = i5;
                return;
            }
            q.d next = it.next();
            ArrayList<q.d> arrayList = oVar.f3484a;
            if (!arrayList.contains(next)) {
                arrayList.add(next);
            }
            if (i4 == 0) {
                next.f3351k0 = i5;
            } else {
                next.f3353l0 = i5;
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int i4 = this.c;
        sb.append(i4 == 0 ? "Horizontal" : i4 == 1 ? "Vertical" : i4 == 2 ? "Both" : "Unknown");
        sb.append(" [");
        sb.append(this.f3485b);
        sb.append("] <");
        String sb2 = sb.toString();
        Iterator<q.d> it = this.f3484a.iterator();
        while (it.hasNext()) {
            sb2 = sb2 + " " + it.next().f3340e0;
        }
        return p.g.a(sb2, " >");
    }
}
