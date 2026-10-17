package androidx.recyclerview.widget;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class k extends z {

    /* renamed from: s, reason: collision with root package name */
    public static TimeInterpolator f1475s;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList<RecyclerView.z> f1476h = new ArrayList<>();

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList<RecyclerView.z> f1477i = new ArrayList<>();

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList<b> f1478j = new ArrayList<>();

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList<a> f1479k = new ArrayList<>();

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList<ArrayList<RecyclerView.z>> f1480l = new ArrayList<>();

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList<ArrayList<b>> f1481m = new ArrayList<>();

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList<ArrayList<a>> f1482n = new ArrayList<>();
    public final ArrayList<RecyclerView.z> o = new ArrayList<>();

    /* renamed from: p, reason: collision with root package name */
    public final ArrayList<RecyclerView.z> f1483p = new ArrayList<>();

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList<RecyclerView.z> f1484q = new ArrayList<>();

    /* renamed from: r, reason: collision with root package name */
    public final ArrayList<RecyclerView.z> f1485r = new ArrayList<>();

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public RecyclerView.z f1486a;

        /* renamed from: b, reason: collision with root package name */
        public RecyclerView.z f1487b;
        public final int c;

        /* renamed from: d, reason: collision with root package name */
        public final int f1488d;

        /* renamed from: e, reason: collision with root package name */
        public final int f1489e;

        /* renamed from: f, reason: collision with root package name */
        public final int f1490f;

        public a(RecyclerView.z zVar, RecyclerView.z zVar2, int i4, int i5, int i6, int i7) {
            this.f1486a = zVar;
            this.f1487b = zVar2;
            this.c = i4;
            this.f1488d = i5;
            this.f1489e = i6;
            this.f1490f = i7;
        }

        public final String toString() {
            return "ChangeInfo{oldHolder=" + this.f1486a + ", newHolder=" + this.f1487b + ", fromX=" + this.c + ", fromY=" + this.f1488d + ", toX=" + this.f1489e + ", toY=" + this.f1490f + '}';
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final RecyclerView.z f1491a;

        /* renamed from: b, reason: collision with root package name */
        public final int f1492b;
        public final int c;

        /* renamed from: d, reason: collision with root package name */
        public final int f1493d;

        /* renamed from: e, reason: collision with root package name */
        public final int f1494e;

        public b(RecyclerView.z zVar, int i4, int i5, int i6, int i7) {
            this.f1491a = zVar;
            this.f1492b = i4;
            this.c = i5;
            this.f1493d = i6;
            this.f1494e = i7;
        }
    }

    public static void h(ArrayList arrayList) {
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            } else {
                ((RecyclerView.z) arrayList.get(size)).f1381a.animate().cancel();
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public final void d(RecyclerView.z zVar) {
        View view = zVar.f1381a;
        view.animate().cancel();
        ArrayList<b> arrayList = this.f1478j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (arrayList.get(size).f1491a == zVar) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                c(zVar);
                arrayList.remove(size);
            }
        }
        j(zVar, this.f1479k);
        if (this.f1476h.remove(zVar)) {
            view.setAlpha(1.0f);
            c(zVar);
        }
        if (this.f1477i.remove(zVar)) {
            view.setAlpha(1.0f);
            c(zVar);
        }
        ArrayList<ArrayList<a>> arrayList2 = this.f1482n;
        int size2 = arrayList2.size();
        while (true) {
            size2--;
            if (size2 < 0) {
                break;
            }
            ArrayList<a> arrayList3 = arrayList2.get(size2);
            j(zVar, arrayList3);
            if (arrayList3.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
        ArrayList<ArrayList<b>> arrayList4 = this.f1481m;
        int size3 = arrayList4.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            ArrayList<b> arrayList5 = arrayList4.get(size3);
            int size4 = arrayList5.size();
            while (true) {
                size4--;
                if (size4 < 0) {
                    break;
                }
                if (arrayList5.get(size4).f1491a == zVar) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    c(zVar);
                    arrayList5.remove(size4);
                    if (arrayList5.isEmpty()) {
                        arrayList4.remove(size3);
                    }
                }
            }
        }
        ArrayList<ArrayList<RecyclerView.z>> arrayList6 = this.f1480l;
        int size5 = arrayList6.size();
        while (true) {
            size5--;
            if (size5 < 0) {
                this.f1484q.remove(zVar);
                this.o.remove(zVar);
                this.f1485r.remove(zVar);
                this.f1483p.remove(zVar);
                i();
                return;
            }
            ArrayList<RecyclerView.z> arrayList7 = arrayList6.get(size5);
            if (arrayList7.remove(zVar)) {
                view.setAlpha(1.0f);
                c(zVar);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public final void e() {
        ArrayList<b> arrayList = this.f1478j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            b bVar = arrayList.get(size);
            View view = bVar.f1491a.f1381a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            c(bVar.f1491a);
            arrayList.remove(size);
        }
        ArrayList<RecyclerView.z> arrayList2 = this.f1476h;
        int size2 = arrayList2.size();
        while (true) {
            size2--;
            if (size2 < 0) {
                break;
            }
            c(arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList<RecyclerView.z> arrayList3 = this.f1477i;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.z zVar = arrayList3.get(size3);
            zVar.f1381a.setAlpha(1.0f);
            c(zVar);
            arrayList3.remove(size3);
        }
        ArrayList<a> arrayList4 = this.f1479k;
        int size4 = arrayList4.size();
        while (true) {
            size4--;
            if (size4 < 0) {
                break;
            }
            a aVar = arrayList4.get(size4);
            RecyclerView.z zVar2 = aVar.f1486a;
            if (zVar2 != null) {
                k(aVar, zVar2);
            }
            RecyclerView.z zVar3 = aVar.f1487b;
            if (zVar3 != null) {
                k(aVar, zVar3);
            }
        }
        arrayList4.clear();
        if (f()) {
            ArrayList<ArrayList<b>> arrayList5 = this.f1481m;
            int size5 = arrayList5.size();
            while (true) {
                size5--;
                if (size5 < 0) {
                    break;
                }
                ArrayList<b> arrayList6 = arrayList5.get(size5);
                int size6 = arrayList6.size();
                while (true) {
                    size6--;
                    if (size6 >= 0) {
                        b bVar2 = arrayList6.get(size6);
                        View view2 = bVar2.f1491a.f1381a;
                        view2.setTranslationY(0.0f);
                        view2.setTranslationX(0.0f);
                        c(bVar2.f1491a);
                        arrayList6.remove(size6);
                        if (arrayList6.isEmpty()) {
                            arrayList5.remove(arrayList6);
                        }
                    }
                }
            }
            ArrayList<ArrayList<RecyclerView.z>> arrayList7 = this.f1480l;
            int size7 = arrayList7.size();
            while (true) {
                size7--;
                if (size7 < 0) {
                    break;
                }
                ArrayList<RecyclerView.z> arrayList8 = arrayList7.get(size7);
                int size8 = arrayList8.size();
                while (true) {
                    size8--;
                    if (size8 >= 0) {
                        RecyclerView.z zVar4 = arrayList8.get(size8);
                        zVar4.f1381a.setAlpha(1.0f);
                        c(zVar4);
                        arrayList8.remove(size8);
                        if (arrayList8.isEmpty()) {
                            arrayList7.remove(arrayList8);
                        }
                    }
                }
            }
            ArrayList<ArrayList<a>> arrayList9 = this.f1482n;
            int size9 = arrayList9.size();
            while (true) {
                size9--;
                if (size9 < 0) {
                    break;
                }
                ArrayList<a> arrayList10 = arrayList9.get(size9);
                int size10 = arrayList10.size();
                while (true) {
                    size10--;
                    if (size10 >= 0) {
                        a aVar2 = arrayList10.get(size10);
                        RecyclerView.z zVar5 = aVar2.f1486a;
                        if (zVar5 != null) {
                            k(aVar2, zVar5);
                        }
                        RecyclerView.z zVar6 = aVar2.f1487b;
                        if (zVar6 != null) {
                            k(aVar2, zVar6);
                        }
                        if (arrayList10.isEmpty()) {
                            arrayList9.remove(arrayList10);
                        }
                    }
                }
            }
            h(this.f1484q);
            h(this.f1483p);
            h(this.o);
            h(this.f1485r);
            ArrayList<RecyclerView.i.a> arrayList11 = this.f1312b;
            int size11 = arrayList11.size();
            for (int i4 = 0; i4 < size11; i4++) {
                arrayList11.get(i4).a();
            }
            arrayList11.clear();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public final boolean f() {
        return (this.f1477i.isEmpty() && this.f1479k.isEmpty() && this.f1478j.isEmpty() && this.f1476h.isEmpty() && this.f1483p.isEmpty() && this.f1484q.isEmpty() && this.o.isEmpty() && this.f1485r.isEmpty() && this.f1481m.isEmpty() && this.f1480l.isEmpty() && this.f1482n.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.z
    public final boolean g(RecyclerView.z zVar, int i4, int i5, int i6, int i7) {
        View view = zVar.f1381a;
        int translationX = i4 + ((int) view.getTranslationX());
        int translationY = i5 + ((int) zVar.f1381a.getTranslationY());
        l(zVar);
        int i8 = i6 - translationX;
        int i9 = i7 - translationY;
        if (i8 == 0 && i9 == 0) {
            c(zVar);
            return false;
        }
        if (i8 != 0) {
            view.setTranslationX(-i8);
        }
        if (i9 != 0) {
            view.setTranslationY(-i9);
        }
        this.f1478j.add(new b(zVar, translationX, translationY, i6, i7));
        return true;
    }

    public final void i() {
        if (f()) {
            return;
        }
        ArrayList<RecyclerView.i.a> arrayList = this.f1312b;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            arrayList.get(i4).a();
        }
        arrayList.clear();
    }

    public final void j(RecyclerView.z zVar, ArrayList arrayList) {
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            }
            a aVar = (a) arrayList.get(size);
            if (k(aVar, zVar) && aVar.f1486a == null && aVar.f1487b == null) {
                arrayList.remove(aVar);
            }
        }
    }

    public final boolean k(a aVar, RecyclerView.z zVar) {
        if (aVar.f1487b == zVar) {
            aVar.f1487b = null;
        } else {
            if (aVar.f1486a != zVar) {
                return false;
            }
            aVar.f1486a = null;
        }
        zVar.f1381a.setAlpha(1.0f);
        View view = zVar.f1381a;
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        c(zVar);
        return true;
    }

    public final void l(RecyclerView.z zVar) {
        if (f1475s == null) {
            f1475s = new ValueAnimator().getInterpolator();
        }
        zVar.f1381a.animate().setInterpolator(f1475s);
        d(zVar);
    }
}
