package u0;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public abstract class l implements Cloneable {

    /* renamed from: w, reason: collision with root package name */
    public static final int[] f3648w = {2, 1, 3, 4};

    /* renamed from: x, reason: collision with root package name */
    public static final a f3649x = new a();

    /* renamed from: y, reason: collision with root package name */
    public static final ThreadLocal<n.b<Animator, b>> f3650y = new ThreadLocal<>();

    /* renamed from: m, reason: collision with root package name */
    public ArrayList<s> f3659m;

    /* renamed from: n, reason: collision with root package name */
    public ArrayList<s> f3660n;

    /* renamed from: u, reason: collision with root package name */
    public c f3665u;
    public final String c = getClass().getName();

    /* renamed from: d, reason: collision with root package name */
    public long f3651d = -1;

    /* renamed from: e, reason: collision with root package name */
    public long f3652e = -1;

    /* renamed from: f, reason: collision with root package name */
    public TimeInterpolator f3653f = null;
    public final ArrayList<Integer> g = new ArrayList<>();

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList<View> f3654h = new ArrayList<>();

    /* renamed from: i, reason: collision with root package name */
    public p.c f3655i = new p.c(2);

    /* renamed from: j, reason: collision with root package name */
    public p.c f3656j = new p.c(2);

    /* renamed from: k, reason: collision with root package name */
    public q f3657k = null;

    /* renamed from: l, reason: collision with root package name */
    public final int[] f3658l = f3648w;
    public final ArrayList<Animator> o = new ArrayList<>();

    /* renamed from: p, reason: collision with root package name */
    public int f3661p = 0;

    /* renamed from: q, reason: collision with root package name */
    public boolean f3662q = false;

    /* renamed from: r, reason: collision with root package name */
    public boolean f3663r = false;

    /* renamed from: s, reason: collision with root package name */
    public ArrayList<d> f3664s = null;
    public ArrayList<Animator> t = new ArrayList<>();
    public androidx.activity.result.c v = f3649x;

    public static class a extends androidx.activity.result.c {
        @Override // androidx.activity.result.c
        public final Path f(float f4, float f5, float f6, float f7) {
            Path path = new Path();
            path.moveTo(f4, f5);
            path.lineTo(f6, f7);
            return path;
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final View f3666a;

        /* renamed from: b, reason: collision with root package name */
        public final String f3667b;
        public final s c;

        /* renamed from: d, reason: collision with root package name */
        public final e0 f3668d;

        /* renamed from: e, reason: collision with root package name */
        public final l f3669e;

        public b(View view, String str, l lVar, d0 d0Var, s sVar) {
            this.f3666a = view;
            this.f3667b = str;
            this.c = sVar;
            this.f3668d = d0Var;
            this.f3669e = lVar;
        }
    }

    public static abstract class c {
    }

    public interface d {
        void a();

        void b(l lVar);

        void c();

        void d();

        void e(l lVar);
    }

    public static void c(p.c cVar, View view, s sVar) {
        ((n.b) cVar.f3256a).put(view, sVar);
        int id = view.getId();
        if (id >= 0) {
            SparseArray sparseArray = (SparseArray) cVar.f3257b;
            if (sparseArray.indexOfKey(id) >= 0) {
                sparseArray.put(id, null);
            } else {
                sparseArray.put(id, view);
            }
        }
        String h4 = g0.s.h(view);
        if (h4 != null) {
            if (((n.b) cVar.f3258d).containsKey(h4)) {
                ((n.b) cVar.f3258d).put(h4, null);
            } else {
                ((n.b) cVar.f3258d).put(h4, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                n.e eVar = (n.e) cVar.c;
                if (eVar.c) {
                    eVar.d();
                }
                if (androidx.navigation.s.i(eVar.f3052d, eVar.f3054f, itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    eVar.f(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) eVar.e(itemIdAtPosition, null);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    eVar.f(itemIdAtPosition, null);
                }
            }
        }
    }

    public static n.b<Animator, b> p() {
        ThreadLocal<n.b<Animator, b>> threadLocal = f3650y;
        n.b<Animator, b> bVar = threadLocal.get();
        if (bVar != null) {
            return bVar;
        }
        n.b<Animator, b> bVar2 = new n.b<>();
        threadLocal.set(bVar2);
        return bVar2;
    }

    public static boolean u(s sVar, s sVar2, String str) {
        Object obj = sVar.f3683a.get(str);
        Object obj2 = sVar2.f3683a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    public void A(long j4) {
        this.f3652e = j4;
    }

    public void B(c cVar) {
        this.f3665u = cVar;
    }

    public void C(TimeInterpolator timeInterpolator) {
        this.f3653f = timeInterpolator;
    }

    public void D(androidx.activity.result.c cVar) {
        if (cVar == null) {
            cVar = f3649x;
        }
        this.v = cVar;
    }

    public void E() {
    }

    public void F(long j4) {
        this.f3651d = j4;
    }

    public final void G() {
        if (this.f3661p == 0) {
            ArrayList<d> arrayList = this.f3664s;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f3664s.clone();
                int size = arrayList2.size();
                for (int i4 = 0; i4 < size; i4++) {
                    ((d) arrayList2.get(i4)).b(this);
                }
            }
            this.f3663r = false;
        }
        this.f3661p++;
    }

    public String H(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.f3652e != -1) {
            str2 = str2 + "dur(" + this.f3652e + ") ";
        }
        if (this.f3651d != -1) {
            str2 = str2 + "dly(" + this.f3651d + ") ";
        }
        if (this.f3653f != null) {
            str2 = str2 + "interp(" + this.f3653f + ") ";
        }
        ArrayList<Integer> arrayList = this.g;
        int size = arrayList.size();
        ArrayList<View> arrayList2 = this.f3654h;
        if (size <= 0 && arrayList2.size() <= 0) {
            return str2;
        }
        String a4 = p.g.a(str2, "tgts(");
        if (arrayList.size() > 0) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                if (i4 > 0) {
                    a4 = p.g.a(a4, ", ");
                }
                a4 = a4 + arrayList.get(i4);
            }
        }
        if (arrayList2.size() > 0) {
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                if (i5 > 0) {
                    a4 = p.g.a(a4, ", ");
                }
                a4 = a4 + arrayList2.get(i5);
            }
        }
        return p.g.a(a4, ")");
    }

    public void a(d dVar) {
        if (this.f3664s == null) {
            this.f3664s = new ArrayList<>();
        }
        this.f3664s.add(dVar);
    }

    public void b(View view) {
        this.f3654h.add(view);
    }

    public void d() {
        ArrayList<Animator> arrayList = this.o;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            } else {
                arrayList.get(size).cancel();
            }
        }
        ArrayList<d> arrayList2 = this.f3664s;
        if (arrayList2 == null || arrayList2.size() <= 0) {
            return;
        }
        ArrayList arrayList3 = (ArrayList) this.f3664s.clone();
        int size2 = arrayList3.size();
        for (int i4 = 0; i4 < size2; i4++) {
            ((d) arrayList3.get(i4)).a();
        }
    }

    public abstract void e(s sVar);

    public final void f(View view, boolean z3) {
        if (view == null) {
            return;
        }
        view.getId();
        if (view.getParent() instanceof ViewGroup) {
            s sVar = new s(view);
            if (z3) {
                h(sVar);
            } else {
                e(sVar);
            }
            sVar.c.add(this);
            g(sVar);
            c(z3 ? this.f3655i : this.f3656j, view, sVar);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i4 = 0; i4 < viewGroup.getChildCount(); i4++) {
                f(viewGroup.getChildAt(i4), z3);
            }
        }
    }

    public void g(s sVar) {
    }

    public abstract void h(s sVar);

    public final void i(ViewGroup viewGroup, boolean z3) {
        j(z3);
        ArrayList<Integer> arrayList = this.g;
        int size = arrayList.size();
        ArrayList<View> arrayList2 = this.f3654h;
        if (size <= 0 && arrayList2.size() <= 0) {
            f(viewGroup, z3);
            return;
        }
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            View findViewById = viewGroup.findViewById(arrayList.get(i4).intValue());
            if (findViewById != null) {
                s sVar = new s(findViewById);
                if (z3) {
                    h(sVar);
                } else {
                    e(sVar);
                }
                sVar.c.add(this);
                g(sVar);
                c(z3 ? this.f3655i : this.f3656j, findViewById, sVar);
            }
        }
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            View view = arrayList2.get(i5);
            s sVar2 = new s(view);
            if (z3) {
                h(sVar2);
            } else {
                e(sVar2);
            }
            sVar2.c.add(this);
            g(sVar2);
            c(z3 ? this.f3655i : this.f3656j, view, sVar2);
        }
    }

    public final void j(boolean z3) {
        p.c cVar;
        if (z3) {
            ((n.b) this.f3655i.f3256a).clear();
            ((SparseArray) this.f3655i.f3257b).clear();
            cVar = this.f3655i;
        } else {
            ((n.b) this.f3656j.f3256a).clear();
            ((SparseArray) this.f3656j.f3257b).clear();
            cVar = this.f3656j;
        }
        ((n.e) cVar.c).b();
    }

    @Override // 
    /* renamed from: k */
    public l clone() {
        try {
            l lVar = (l) super.clone();
            lVar.t = new ArrayList<>();
            lVar.f3655i = new p.c(2);
            lVar.f3656j = new p.c(2);
            lVar.f3659m = null;
            lVar.f3660n = null;
            return lVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public Animator l(ViewGroup viewGroup, s sVar, s sVar2) {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void m(ViewGroup viewGroup, p.c cVar, p.c cVar2, ArrayList<s> arrayList, ArrayList<s> arrayList2) {
        Animator l4;
        View view;
        Animator animator;
        s sVar;
        Animator animator2;
        s sVar2;
        ViewGroup viewGroup2 = viewGroup;
        n.b<Animator, b> p4 = p();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            s sVar3 = arrayList.get(i4);
            s sVar4 = arrayList2.get(i4);
            if (sVar3 != null && !sVar3.c.contains(this)) {
                sVar3 = null;
            }
            if (sVar4 != null && !sVar4.c.contains(this)) {
                sVar4 = null;
            }
            if (sVar3 != null || sVar4 != null) {
                if ((sVar3 == null || sVar4 == null || s(sVar3, sVar4)) && (l4 = l(viewGroup2, sVar3, sVar4)) != null) {
                    if (sVar4 != null) {
                        String[] q4 = q();
                        view = sVar4.f3684b;
                        if (q4 != null && q4.length > 0) {
                            sVar2 = new s(view);
                            s sVar5 = (s) ((n.b) cVar2.f3256a).getOrDefault(view, null);
                            if (sVar5 != null) {
                                int i5 = 0;
                                while (i5 < q4.length) {
                                    HashMap hashMap = sVar2.f3683a;
                                    Animator animator3 = l4;
                                    String str = q4[i5];
                                    hashMap.put(str, sVar5.f3683a.get(str));
                                    i5++;
                                    l4 = animator3;
                                    q4 = q4;
                                }
                            }
                            Animator animator4 = l4;
                            int i6 = p4.f3071e;
                            int i7 = 0;
                            while (true) {
                                if (i7 >= i6) {
                                    animator2 = animator4;
                                    break;
                                }
                                b orDefault = p4.getOrDefault(p4.h(i7), null);
                                if (orDefault.c != null && orDefault.f3666a == view && orDefault.f3667b.equals(this.c) && orDefault.c.equals(sVar2)) {
                                    animator2 = null;
                                    break;
                                }
                                i7++;
                            }
                        } else {
                            animator2 = l4;
                            sVar2 = null;
                        }
                        animator = animator2;
                        sVar = sVar2;
                    } else {
                        view = sVar3.f3684b;
                        animator = l4;
                        sVar = null;
                    }
                    if (animator != null) {
                        String str2 = this.c;
                        v vVar = u.f3686a;
                        p4.put(animator, new b(view, str2, this, new d0(viewGroup2), sVar));
                        this.t.add(animator);
                    }
                    i4++;
                    viewGroup2 = viewGroup;
                }
            }
            i4++;
            viewGroup2 = viewGroup;
        }
        if (sparseIntArray.size() != 0) {
            for (int i8 = 0; i8 < sparseIntArray.size(); i8++) {
                Animator animator5 = this.t.get(sparseIntArray.keyAt(i8));
                animator5.setStartDelay(animator5.getStartDelay() + (sparseIntArray.valueAt(i8) - Long.MAX_VALUE));
            }
        }
    }

    public final void n() {
        int i4 = this.f3661p - 1;
        this.f3661p = i4;
        if (i4 != 0) {
            return;
        }
        ArrayList<d> arrayList = this.f3664s;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.f3664s.clone();
            int size = arrayList2.size();
            for (int i5 = 0; i5 < size; i5++) {
                ((d) arrayList2.get(i5)).e(this);
            }
        }
        int i6 = 0;
        while (true) {
            n.e eVar = (n.e) this.f3655i.c;
            if (eVar.c) {
                eVar.d();
            }
            if (i6 >= eVar.f3054f) {
                break;
            }
            View view = (View) ((n.e) this.f3655i.c).g(i6);
            if (view != null) {
                WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
                view.setHasTransientState(false);
            }
            i6++;
        }
        int i7 = 0;
        while (true) {
            n.e eVar2 = (n.e) this.f3656j.c;
            if (eVar2.c) {
                eVar2.d();
            }
            if (i7 >= eVar2.f3054f) {
                this.f3663r = true;
                return;
            }
            View view2 = (View) ((n.e) this.f3656j.c).g(i7);
            if (view2 != null) {
                WeakHashMap<View, String> weakHashMap2 = g0.s.f2530a;
                view2.setHasTransientState(false);
            }
            i7++;
        }
    }

    public final s o(View view, boolean z3) {
        q qVar = this.f3657k;
        if (qVar != null) {
            return qVar.o(view, z3);
        }
        ArrayList<s> arrayList = z3 ? this.f3659m : this.f3660n;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                i4 = -1;
                break;
            }
            s sVar = arrayList.get(i4);
            if (sVar == null) {
                return null;
            }
            if (sVar.f3684b == view) {
                break;
            }
            i4++;
        }
        if (i4 >= 0) {
            return (z3 ? this.f3660n : this.f3659m).get(i4);
        }
        return null;
    }

    public String[] q() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final s r(View view, boolean z3) {
        q qVar = this.f3657k;
        if (qVar != null) {
            return qVar.r(view, z3);
        }
        return (s) ((n.b) (z3 ? this.f3655i : this.f3656j).f3256a).getOrDefault(view, null);
    }

    public boolean s(s sVar, s sVar2) {
        if (sVar == null || sVar2 == null) {
            return false;
        }
        String[] q4 = q();
        if (q4 == null) {
            Iterator it = sVar.f3683a.keySet().iterator();
            while (it.hasNext()) {
                if (u(sVar, sVar2, (String) it.next())) {
                }
            }
            return false;
        }
        for (String str : q4) {
            if (!u(sVar, sVar2, str)) {
            }
        }
        return false;
        return true;
    }

    public final boolean t(View view) {
        int id = view.getId();
        ArrayList<Integer> arrayList = this.g;
        int size = arrayList.size();
        ArrayList<View> arrayList2 = this.f3654h;
        return (size == 0 && arrayList2.size() == 0) || arrayList.contains(Integer.valueOf(id)) || arrayList2.contains(view);
    }

    public final String toString() {
        return H("");
    }

    public void v(View view) {
        int i4;
        if (this.f3663r) {
            return;
        }
        n.b<Animator, b> p4 = p();
        int i5 = p4.f3071e;
        v vVar = u.f3686a;
        WindowId windowId = view.getWindowId();
        int i6 = i5 - 1;
        while (true) {
            i4 = 0;
            if (i6 < 0) {
                break;
            }
            b j4 = p4.j(i6);
            if (j4.f3666a != null) {
                e0 e0Var = j4.f3668d;
                if ((e0Var instanceof d0) && ((d0) e0Var).f3633a.equals(windowId)) {
                    i4 = 1;
                }
                if (i4 != 0) {
                    p4.h(i6).pause();
                }
            }
            i6--;
        }
        ArrayList<d> arrayList = this.f3664s;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.f3664s.clone();
            int size = arrayList2.size();
            while (i4 < size) {
                ((d) arrayList2.get(i4)).c();
                i4++;
            }
        }
        this.f3662q = true;
    }

    public void w(d dVar) {
        ArrayList<d> arrayList = this.f3664s;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(dVar);
        if (this.f3664s.size() == 0) {
            this.f3664s = null;
        }
    }

    public void x(View view) {
        this.f3654h.remove(view);
    }

    public void y(ViewGroup viewGroup) {
        if (this.f3662q) {
            if (!this.f3663r) {
                n.b<Animator, b> p4 = p();
                int i4 = p4.f3071e;
                v vVar = u.f3686a;
                WindowId windowId = viewGroup.getWindowId();
                for (int i5 = i4 - 1; i5 >= 0; i5--) {
                    b j4 = p4.j(i5);
                    if (j4.f3666a != null) {
                        e0 e0Var = j4.f3668d;
                        if ((e0Var instanceof d0) && ((d0) e0Var).f3633a.equals(windowId)) {
                            p4.h(i5).resume();
                        }
                    }
                }
                ArrayList<d> arrayList = this.f3664s;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.f3664s.clone();
                    int size = arrayList2.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        ((d) arrayList2.get(i6)).d();
                    }
                }
            }
            this.f3662q = false;
        }
    }

    public void z() {
        G();
        n.b<Animator, b> p4 = p();
        Iterator<Animator> it = this.t.iterator();
        while (it.hasNext()) {
            Animator next = it.next();
            if (p4.containsKey(next)) {
                G();
                if (next != null) {
                    next.addListener(new m(this, p4));
                    long j4 = this.f3652e;
                    if (j4 >= 0) {
                        next.setDuration(j4);
                    }
                    long j5 = this.f3651d;
                    if (j5 >= 0) {
                        next.setStartDelay(next.getStartDelay() + j5);
                    }
                    TimeInterpolator timeInterpolator = this.f3653f;
                    if (timeInterpolator != null) {
                        next.setInterpolator(timeInterpolator);
                    }
                    next.addListener(new n(this));
                    next.start();
                }
            }
        }
        this.t.clear();
        n();
    }
}
