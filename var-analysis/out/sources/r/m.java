package r;

import java.util.ArrayList;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final p f3479a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList<p> f3480b = new ArrayList<>();

    public m(p pVar) {
        this.f3479a = null;
        this.f3479a = pVar;
    }

    public static long a(f fVar, long j4) {
        p pVar = fVar.f3468d;
        if (pVar instanceof k) {
            return j4;
        }
        ArrayList arrayList = fVar.f3474k;
        int size = arrayList.size();
        long j5 = j4;
        for (int i4 = 0; i4 < size; i4++) {
            d dVar = (d) arrayList.get(i4);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f3468d != pVar) {
                    j5 = Math.min(j5, a(fVar2, fVar2.f3470f + j4));
                }
            }
        }
        if (fVar != pVar.f3494i) {
            return j5;
        }
        long j6 = pVar.j();
        long j7 = j4 - j6;
        return Math.min(Math.min(j5, a(pVar.f3493h, j7)), j7 - r9.f3470f);
    }

    public static long b(f fVar, long j4) {
        p pVar = fVar.f3468d;
        if (pVar instanceof k) {
            return j4;
        }
        ArrayList arrayList = fVar.f3474k;
        int size = arrayList.size();
        long j5 = j4;
        for (int i4 = 0; i4 < size; i4++) {
            d dVar = (d) arrayList.get(i4);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f3468d != pVar) {
                    j5 = Math.max(j5, b(fVar2, fVar2.f3470f + j4));
                }
            }
        }
        if (fVar != pVar.f3493h) {
            return j5;
        }
        long j6 = pVar.j();
        long j7 = j4 + j6;
        return Math.max(Math.max(j5, b(pVar.f3494i, j7)), j7 - r9.f3470f);
    }
}
