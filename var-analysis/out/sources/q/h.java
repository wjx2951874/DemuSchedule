package q;

import java.util.ArrayList;
import r.o;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class h extends d implements g {

    /* renamed from: m0, reason: collision with root package name */
    public d[] f3378m0 = new d[4];
    public int n0 = 0;

    public final void F(int i4, o oVar, ArrayList arrayList) {
        for (int i5 = 0; i5 < this.n0; i5++) {
            d dVar = this.f3378m0[i5];
            ArrayList<d> arrayList2 = oVar.f3484a;
            if (!arrayList2.contains(dVar)) {
                arrayList2.add(dVar);
            }
        }
        for (int i6 = 0; i6 < this.n0; i6++) {
            r.i.a(this.f3378m0[i6], i4, arrayList, oVar);
        }
    }
}
