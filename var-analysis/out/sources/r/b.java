package r;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList<q.d> f3448a = new ArrayList<>();

    /* renamed from: b, reason: collision with root package name */
    public final a f3449b = new a();
    public final q.e c;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public int f3450a;

        /* renamed from: b, reason: collision with root package name */
        public int f3451b;
        public int c;

        /* renamed from: d, reason: collision with root package name */
        public int f3452d;

        /* renamed from: e, reason: collision with root package name */
        public int f3453e;

        /* renamed from: f, reason: collision with root package name */
        public int f3454f;
        public int g;

        /* renamed from: h, reason: collision with root package name */
        public boolean f3455h;

        /* renamed from: i, reason: collision with root package name */
        public boolean f3456i;

        /* renamed from: j, reason: collision with root package name */
        public int f3457j;
    }

    /* renamed from: r.b$b, reason: collision with other inner class name */
    public interface InterfaceC0062b {
    }

    public b(q.e eVar) {
        this.c = eVar;
    }

    public final boolean a(InterfaceC0062b interfaceC0062b, q.d dVar, int i4) {
        int[] iArr = dVar.P;
        int i5 = iArr[0];
        a aVar = this.f3449b;
        aVar.f3450a = i5;
        aVar.f3451b = iArr[1];
        aVar.c = dVar.k();
        aVar.f3452d = dVar.i();
        aVar.f3456i = false;
        aVar.f3457j = i4;
        boolean z3 = aVar.f3450a == 3;
        boolean z4 = aVar.f3451b == 3;
        boolean z5 = z3 && dVar.T > 0.0f;
        boolean z6 = z4 && dVar.T > 0.0f;
        int[] iArr2 = dVar.o;
        if (z5 && iArr2[0] == 4) {
            aVar.f3450a = 1;
        }
        if (z6 && iArr2[1] == 4) {
            aVar.f3451b = 1;
        }
        ((ConstraintLayout.b) interfaceC0062b).b(dVar, aVar);
        dVar.C(aVar.f3453e);
        dVar.z(aVar.f3454f);
        dVar.f3364z = aVar.f3455h;
        int i6 = aVar.g;
        dVar.X = i6;
        dVar.f3364z = i6 > 0;
        aVar.f3457j = 0;
        return aVar.f3456i;
    }

    public final void b(q.e eVar, int i4, int i5) {
        int i6 = eVar.Y;
        int i7 = eVar.Z;
        eVar.Y = 0;
        eVar.Z = 0;
        eVar.C(i4);
        eVar.z(i5);
        if (i6 < 0) {
            i6 = 0;
        }
        eVar.Y = i6;
        if (i7 < 0) {
            i7 = 0;
        }
        eVar.Z = i7;
        this.c.F();
    }

    public final void c(q.e eVar) {
        ArrayList<q.d> arrayList = this.f3448a;
        arrayList.clear();
        int size = eVar.f3379m0.size();
        for (int i4 = 0; i4 < size; i4++) {
            q.d dVar = eVar.f3379m0.get(i4);
            int[] iArr = dVar.P;
            if (iArr[0] == 3 || iArr[1] == 3) {
                arrayList.add(dVar);
            }
        }
        eVar.f3365o0.f3461b = true;
    }
}
