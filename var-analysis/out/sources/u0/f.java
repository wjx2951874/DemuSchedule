package u0;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.n0;
import java.util.ArrayList;
import u0.l;

@SuppressLint({"RestrictedApi"})
/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class f extends n0 {

    public class a implements l.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f3634a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ArrayList f3635b;

        public a(View view, ArrayList arrayList) {
            this.f3634a = view;
            this.f3635b = arrayList;
        }

        @Override // u0.l.d
        public final void a() {
        }

        @Override // u0.l.d
        public final void b(l lVar) {
            lVar.w(this);
            lVar.a(this);
        }

        @Override // u0.l.d
        public final void c() {
        }

        @Override // u0.l.d
        public final void d() {
        }

        @Override // u0.l.d
        public final void e(l lVar) {
            lVar.w(this);
            this.f3634a.setVisibility(8);
            ArrayList arrayList = this.f3635b;
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                ((View) arrayList.get(i4)).setVisibility(0);
            }
        }
    }

    public class b extends o {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f3636a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ArrayList f3637b;
        public final /* synthetic */ Object c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ ArrayList f3638d;

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Object f3639e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ ArrayList f3640f;

        public b(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f3636a = obj;
            this.f3637b = arrayList;
            this.c = obj2;
            this.f3638d = arrayList2;
            this.f3639e = obj3;
            this.f3640f = arrayList3;
        }

        @Override // u0.o, u0.l.d
        public final void b(l lVar) {
            f fVar = f.this;
            Object obj = this.f3636a;
            if (obj != null) {
                fVar.u(obj, this.f3637b, null);
            }
            Object obj2 = this.c;
            if (obj2 != null) {
                fVar.u(obj2, this.f3638d, null);
            }
            Object obj3 = this.f3639e;
            if (obj3 != null) {
                fVar.u(obj3, this.f3640f, null);
            }
        }

        @Override // u0.l.d
        public final void e(l lVar) {
            lVar.w(this);
        }
    }

    public class c extends l.c {
    }

    @Override // androidx.fragment.app.n0
    public final void a(View view, Object obj) {
        if (obj != null) {
            ((l) obj).b(view);
        }
    }

    @Override // androidx.fragment.app.n0
    public final void b(Object obj, ArrayList<View> arrayList) {
        l lVar = (l) obj;
        if (lVar == null) {
            return;
        }
        int i4 = 0;
        if (lVar instanceof q) {
            q qVar = (q) lVar;
            int size = qVar.f3678z.size();
            while (i4 < size) {
                b((i4 < 0 || i4 >= qVar.f3678z.size()) ? null : qVar.f3678z.get(i4), arrayList);
                i4++;
            }
            return;
        }
        if (((n0.h(lVar.g) && n0.h(null) && n0.h(null)) ? false : true) || !n0.h(lVar.f3654h)) {
            return;
        }
        int size2 = arrayList.size();
        while (i4 < size2) {
            lVar.b(arrayList.get(i4));
            i4++;
        }
    }

    @Override // androidx.fragment.app.n0
    public final void c(ViewGroup viewGroup, Object obj) {
        p.a(viewGroup, (l) obj);
    }

    @Override // androidx.fragment.app.n0
    public final boolean e(Object obj) {
        return obj instanceof l;
    }

    @Override // androidx.fragment.app.n0
    public final Object f(Object obj) {
        if (obj != null) {
            return ((l) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.n0
    public final Object i(Object obj, Object obj2, Object obj3) {
        l lVar = (l) obj;
        l lVar2 = (l) obj2;
        l lVar3 = (l) obj3;
        if (lVar != null && lVar2 != null) {
            q qVar = new q();
            qVar.I(lVar);
            qVar.I(lVar2);
            qVar.L(1);
            lVar = qVar;
        } else if (lVar == null) {
            lVar = lVar2 != null ? lVar2 : null;
        }
        if (lVar3 == null) {
            return lVar;
        }
        q qVar2 = new q();
        if (lVar != null) {
            qVar2.I(lVar);
        }
        qVar2.I(lVar3);
        return qVar2;
    }

    @Override // androidx.fragment.app.n0
    public final Object j(Object obj, Object obj2, Object obj3) {
        q qVar = new q();
        if (obj != null) {
            qVar.I((l) obj);
        }
        if (obj2 != null) {
            qVar.I((l) obj2);
        }
        if (obj3 != null) {
            qVar.I((l) obj3);
        }
        return qVar;
    }

    @Override // androidx.fragment.app.n0
    public final void l(Object obj, View view, ArrayList<View> arrayList) {
        ((l) obj).a(new a(view, arrayList));
    }

    @Override // androidx.fragment.app.n0
    public final void m(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((l) obj).a(new b(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.n0
    public final void n(View view, Object obj) {
        if (view != null) {
            n0.g(view, new Rect());
            ((l) obj).B(new e());
        }
    }

    @Override // androidx.fragment.app.n0
    public final void o(Object obj, Rect rect) {
        if (obj != null) {
            ((l) obj).B(new c());
        }
    }

    @Override // androidx.fragment.app.n0
    public final void p(Object obj, c0.a aVar, Runnable runnable) {
        l lVar = (l) obj;
        aVar.b(new g(lVar));
        lVar.a(new h(runnable));
    }

    @Override // androidx.fragment.app.n0
    public final void r(Object obj, View view, ArrayList<View> arrayList) {
        q qVar = (q) obj;
        ArrayList<View> arrayList2 = qVar.f3654h;
        arrayList2.clear();
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            n0.d(arrayList2, arrayList.get(i4));
        }
        arrayList2.add(view);
        arrayList.add(view);
        b(qVar, arrayList);
    }

    @Override // androidx.fragment.app.n0
    public final void s(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        q qVar = (q) obj;
        if (qVar != null) {
            ArrayList<View> arrayList3 = qVar.f3654h;
            arrayList3.clear();
            arrayList3.addAll(arrayList2);
            u(qVar, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.n0
    public final Object t(Object obj) {
        if (obj == null) {
            return null;
        }
        q qVar = new q();
        qVar.I((l) obj);
        return qVar;
    }

    public final void u(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        l lVar = (l) obj;
        int i4 = 0;
        if (lVar instanceof q) {
            q qVar = (q) lVar;
            int size = qVar.f3678z.size();
            while (i4 < size) {
                u((i4 < 0 || i4 >= qVar.f3678z.size()) ? null : qVar.f3678z.get(i4), arrayList, arrayList2);
                i4++;
            }
            return;
        }
        if ((n0.h(lVar.g) && n0.h(null) && n0.h(null)) ? false : true) {
            return;
        }
        ArrayList<View> arrayList3 = lVar.f3654h;
        if (arrayList3.size() != arrayList.size() || !arrayList3.containsAll(arrayList)) {
            return;
        }
        int size2 = arrayList2 == null ? 0 : arrayList2.size();
        while (i4 < size2) {
            lVar.b(arrayList2.get(i4));
            i4++;
        }
        int size3 = arrayList.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                return;
            } else {
                lVar.x(arrayList.get(size3));
            }
        }
    }
}
