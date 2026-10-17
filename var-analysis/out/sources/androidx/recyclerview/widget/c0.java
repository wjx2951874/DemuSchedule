package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    public final n.h<RecyclerView.z, a> f1451a = new n.h<>();

    /* renamed from: b, reason: collision with root package name */
    public final n.e<RecyclerView.z> f1452b = new n.e<>();

    public static class a {

        /* renamed from: d, reason: collision with root package name */
        public static final p.e f1453d = new p.e(20, 1);

        /* renamed from: a, reason: collision with root package name */
        public int f1454a;

        /* renamed from: b, reason: collision with root package name */
        public RecyclerView.i.c f1455b;
        public RecyclerView.i.c c;

        public static a a() {
            a aVar = (a) f1453d.a();
            return aVar == null ? new a() : aVar;
        }
    }

    public final RecyclerView.i.c a(RecyclerView.z zVar, int i4) {
        a j4;
        RecyclerView.i.c cVar;
        n.h<RecyclerView.z, a> hVar = this.f1451a;
        int e4 = hVar.e(zVar);
        if (e4 >= 0 && (j4 = hVar.j(e4)) != null) {
            int i5 = j4.f1454a;
            if ((i5 & i4) != 0) {
                int i6 = i5 & (i4 ^ (-1));
                j4.f1454a = i6;
                if (i4 == 4) {
                    cVar = j4.f1455b;
                } else {
                    if (i4 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    cVar = j4.c;
                }
                if ((i6 & 12) == 0) {
                    hVar.i(e4);
                    j4.f1454a = 0;
                    j4.f1455b = null;
                    j4.c = null;
                    a.f1453d.b(j4);
                }
                return cVar;
            }
        }
        return null;
    }

    public final void b(RecyclerView.z zVar) {
        a orDefault = this.f1451a.getOrDefault(zVar, null);
        if (orDefault == null) {
            return;
        }
        orDefault.f1454a &= -2;
    }

    public final void c(RecyclerView.z zVar) {
        n.e<RecyclerView.z> eVar = this.f1452b;
        if (eVar.c) {
            eVar.d();
        }
        int i4 = eVar.f3054f - 1;
        while (true) {
            if (i4 < 0) {
                break;
            }
            if (zVar == eVar.g(i4)) {
                Object[] objArr = eVar.f3053e;
                Object obj = objArr[i4];
                Object obj2 = n.e.g;
                if (obj != obj2) {
                    objArr[i4] = obj2;
                    eVar.c = true;
                }
            } else {
                i4--;
            }
        }
        a remove = this.f1451a.remove(zVar);
        if (remove != null) {
            remove.f1454a = 0;
            remove.f1455b = null;
            remove.c = null;
            a.f1453d.b(remove);
        }
    }
}
