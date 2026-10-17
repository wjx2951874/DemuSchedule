package r;

import java.util.ArrayList;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class i {
    public static o a(q.d dVar, int i4, ArrayList<o> arrayList, o oVar) {
        boolean z3;
        q.c cVar;
        int i5;
        int i6 = i4 == 0 ? dVar.f3351k0 : dVar.f3353l0;
        if (i6 != -1 && (oVar == null || i6 != oVar.f3485b)) {
            int i7 = 0;
            while (true) {
                if (i7 >= arrayList.size()) {
                    break;
                }
                o oVar2 = arrayList.get(i7);
                if (oVar2.f3485b == i6) {
                    if (oVar != null) {
                        oVar.c(i4, oVar2);
                        arrayList.remove(oVar);
                    }
                    oVar = oVar2;
                } else {
                    i7++;
                }
            }
        } else if (i6 != -1) {
            return oVar;
        }
        if (oVar == null) {
            if (dVar instanceof q.h) {
                q.h hVar = (q.h) dVar;
                int i8 = 0;
                while (true) {
                    if (i8 >= hVar.n0) {
                        i5 = -1;
                        break;
                    }
                    q.d dVar2 = hVar.f3378m0[i8];
                    if ((i4 == 0 && (i5 = dVar2.f3351k0) != -1) || (i4 == 1 && (i5 = dVar2.f3353l0) != -1)) {
                        break;
                    }
                    i8++;
                }
                if (i5 != -1) {
                    int i9 = 0;
                    while (true) {
                        if (i9 >= arrayList.size()) {
                            break;
                        }
                        o oVar3 = arrayList.get(i9);
                        if (oVar3.f3485b == i5) {
                            oVar = oVar3;
                            break;
                        }
                        i9++;
                    }
                }
            }
            if (oVar == null) {
                oVar = new o(i4);
            }
            arrayList.add(oVar);
        }
        ArrayList<q.d> arrayList2 = oVar.f3484a;
        if (arrayList2.contains(dVar)) {
            z3 = false;
        } else {
            arrayList2.add(dVar);
            z3 = true;
        }
        if (z3) {
            if (dVar instanceof q.f) {
                q.f fVar = (q.f) dVar;
                fVar.f3376p0.b(fVar.q0 == 0 ? 1 : 0, oVar, arrayList);
            }
            int i10 = oVar.f3485b;
            if (i4 == 0) {
                dVar.f3351k0 = i10;
                dVar.E.b(i4, oVar, arrayList);
                cVar = dVar.G;
            } else {
                dVar.f3353l0 = i10;
                dVar.F.b(i4, oVar, arrayList);
                dVar.I.b(i4, oVar, arrayList);
                cVar = dVar.H;
            }
            cVar.b(i4, oVar, arrayList);
            dVar.L.b(i4, oVar, arrayList);
        }
        return oVar;
    }

    public static boolean b(int i4, int i5, int i6, int i7) {
        return (i6 == 1 || i6 == 2 || (i6 == 4 && i4 != 2)) || (i7 == 1 || i7 == 2 || (i7 == 4 && i5 != 2));
    }
}
