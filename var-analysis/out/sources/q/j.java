package q;

import java.util.ArrayList;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class j extends d {

    /* renamed from: m0, reason: collision with root package name */
    public ArrayList<d> f3379m0 = new ArrayList<>();

    public void F() {
        ArrayList<d> arrayList = this.f3379m0;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            d dVar = this.f3379m0.get(i4);
            if (dVar instanceof j) {
                ((j) dVar).F();
            }
        }
    }

    @Override // q.d
    public void v() {
        this.f3379m0.clear();
        super.v();
    }

    @Override // q.d
    public final void w(p.c cVar) {
        super.w(cVar);
        int size = this.f3379m0.size();
        for (int i4 = 0; i4 < size; i4++) {
            this.f3379m0.get(i4).w(cVar);
        }
    }
}
