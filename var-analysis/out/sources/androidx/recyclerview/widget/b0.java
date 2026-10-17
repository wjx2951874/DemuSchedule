package androidx.recyclerview.widget;

import android.view.View;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    public final b f1444a;

    /* renamed from: b, reason: collision with root package name */
    public final a f1445b = new a();

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public int f1446a = 0;

        /* renamed from: b, reason: collision with root package name */
        public int f1447b;
        public int c;

        /* renamed from: d, reason: collision with root package name */
        public int f1448d;

        /* renamed from: e, reason: collision with root package name */
        public int f1449e;

        public final boolean a() {
            int i4 = this.f1446a;
            int i5 = 2;
            if ((i4 & 7) != 0) {
                int i6 = this.f1448d;
                int i7 = this.f1447b;
                if ((((i6 > i7 ? 1 : i6 == i7 ? 2 : 4) << 0) & i4) == 0) {
                    return false;
                }
            }
            if ((i4 & 112) != 0) {
                int i8 = this.f1448d;
                int i9 = this.c;
                if ((((i8 > i9 ? 1 : i8 == i9 ? 2 : 4) << 4) & i4) == 0) {
                    return false;
                }
            }
            if ((i4 & 1792) != 0) {
                int i10 = this.f1449e;
                int i11 = this.f1447b;
                if ((((i10 > i11 ? 1 : i10 == i11 ? 2 : 4) << 8) & i4) == 0) {
                    return false;
                }
            }
            if ((i4 & 28672) != 0) {
                int i12 = this.f1449e;
                int i13 = this.c;
                if (i12 > i13) {
                    i5 = 1;
                } else if (i12 != i13) {
                    i5 = 4;
                }
                if ((i4 & (i5 << 12)) == 0) {
                    return false;
                }
            }
            return true;
        }
    }

    public interface b {
        View a(int i4);

        int b();

        int c();

        int d(View view);

        int e(View view);
    }

    public b0(b bVar) {
        this.f1444a = bVar;
    }

    public final View a(int i4, int i5, int i6, int i7) {
        b bVar = this.f1444a;
        int c = bVar.c();
        int b4 = bVar.b();
        int i8 = i5 > i4 ? 1 : -1;
        View view = null;
        while (i4 != i5) {
            View a4 = bVar.a(i4);
            int e4 = bVar.e(a4);
            int d4 = bVar.d(a4);
            a aVar = this.f1445b;
            aVar.f1447b = c;
            aVar.c = b4;
            aVar.f1448d = e4;
            aVar.f1449e = d4;
            if (i6 != 0) {
                aVar.f1446a = i6 | 0;
                if (aVar.a()) {
                    return a4;
                }
            }
            if (i7 != 0) {
                aVar.f1446a = i7 | 0;
                if (aVar.a()) {
                    view = a4;
                }
            }
            i4 += i8;
        }
        return view;
    }

    public final boolean b(View view) {
        b bVar = this.f1444a;
        int c = bVar.c();
        int b4 = bVar.b();
        int e4 = bVar.e(view);
        int d4 = bVar.d(view);
        a aVar = this.f1445b;
        aVar.f1447b = c;
        aVar.c = b4;
        aVar.f1448d = e4;
        aVar.f1449e = d4;
        aVar.f1446a = 24579 | 0;
        return aVar.a();
    }
}
