package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a;
import java.util.ArrayList;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class w implements a.InterfaceC0012a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f1551a;

    public w(RecyclerView recyclerView) {
        this.f1551a = recyclerView;
    }

    public final void a(a.b bVar) {
        int i4 = bVar.f1433a;
        RecyclerView recyclerView = this.f1551a;
        if (i4 == 1) {
            recyclerView.f1294n.R(bVar.f1434b, bVar.f1435d);
            return;
        }
        if (i4 == 2) {
            recyclerView.f1294n.U(bVar.f1434b, bVar.f1435d);
        } else if (i4 == 4) {
            recyclerView.f1294n.V(bVar.f1434b, bVar.f1435d);
        } else {
            if (i4 != 8) {
                return;
            }
            recyclerView.f1294n.T(bVar.f1434b, bVar.f1435d);
        }
    }

    public final RecyclerView.z b(int i4) {
        RecyclerView recyclerView = this.f1551a;
        int h4 = recyclerView.g.h();
        int i5 = 0;
        RecyclerView.z zVar = null;
        while (true) {
            if (i5 >= h4) {
                break;
            }
            RecyclerView.z I = RecyclerView.I(recyclerView.g.g(i5));
            if (I != null && !I.i() && I.c == i4) {
                if (!recyclerView.g.j(I.f1381a)) {
                    zVar = I;
                    break;
                }
                zVar = I;
            }
            i5++;
        }
        if (zVar == null || recyclerView.g.j(zVar.f1381a)) {
            return null;
        }
        return zVar;
    }

    public final void c(int i4, int i5, Object obj) {
        int i6;
        int i7;
        RecyclerView recyclerView = this.f1551a;
        int h4 = recyclerView.g.h();
        int i8 = i5 + i4;
        for (int i9 = 0; i9 < h4; i9++) {
            View g = recyclerView.g.g(i9);
            RecyclerView.z I = RecyclerView.I(g);
            if (I != null && !I.o() && (i7 = I.c) >= i4 && i7 < i8) {
                I.b(2);
                I.a(obj);
                ((RecyclerView.m) g.getLayoutParams()).c = true;
            }
        }
        RecyclerView.r rVar = recyclerView.f1275d;
        ArrayList<RecyclerView.z> arrayList = rVar.c;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                recyclerView.f1285i0 = true;
                return;
            }
            RecyclerView.z zVar = arrayList.get(size);
            if (zVar != null && (i6 = zVar.c) >= i4 && i6 < i8) {
                zVar.b(2);
                rVar.f(size);
            }
        }
    }

    public final void d(int i4, int i5) {
        RecyclerView recyclerView = this.f1551a;
        int h4 = recyclerView.g.h();
        for (int i6 = 0; i6 < h4; i6++) {
            RecyclerView.z I = RecyclerView.I(recyclerView.g.g(i6));
            if (I != null && !I.o() && I.c >= i4) {
                I.l(i5, false);
                recyclerView.f1278e0.f1367f = true;
            }
        }
        ArrayList<RecyclerView.z> arrayList = recyclerView.f1275d.c;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            RecyclerView.z zVar = arrayList.get(i7);
            if (zVar != null && zVar.c >= i4) {
                zVar.l(i5, true);
            }
        }
        recyclerView.requestLayout();
        recyclerView.f1283h0 = true;
    }

    public final void e(int i4, int i5) {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        RecyclerView recyclerView = this.f1551a;
        int h4 = recyclerView.g.h();
        int i13 = -1;
        if (i4 < i5) {
            i7 = i4;
            i6 = i5;
            i8 = -1;
        } else {
            i6 = i4;
            i7 = i5;
            i8 = 1;
        }
        for (int i14 = 0; i14 < h4; i14++) {
            RecyclerView.z I = RecyclerView.I(recyclerView.g.g(i14));
            if (I != null && (i12 = I.c) >= i7 && i12 <= i6) {
                if (i12 == i4) {
                    I.l(i5 - i4, false);
                } else {
                    I.l(i8, false);
                }
                recyclerView.f1278e0.f1367f = true;
            }
        }
        RecyclerView.r rVar = recyclerView.f1275d;
        rVar.getClass();
        if (i4 < i5) {
            i10 = i4;
            i9 = i5;
        } else {
            i9 = i4;
            i10 = i5;
            i13 = 1;
        }
        ArrayList<RecyclerView.z> arrayList = rVar.c;
        int size = arrayList.size();
        for (int i15 = 0; i15 < size; i15++) {
            RecyclerView.z zVar = arrayList.get(i15);
            if (zVar != null && (i11 = zVar.c) >= i10 && i11 <= i9) {
                if (i11 == i4) {
                    zVar.l(i5 - i4, false);
                } else {
                    zVar.l(i13, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.f1283h0 = true;
    }
}
