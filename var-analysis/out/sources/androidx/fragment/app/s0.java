package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.n;
import androidx.fragment.app.z;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public abstract class s0 {

    /* renamed from: a, reason: collision with root package name */
    public final ViewGroup f1007a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList<b> f1008b = new ArrayList<>();
    public final ArrayList<b> c = new ArrayList<>();

    /* renamed from: d, reason: collision with root package name */
    public boolean f1009d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f1010e = false;

    public static class a extends b {

        /* renamed from: h, reason: collision with root package name */
        public final f0 f1011h;

        public a(int i4, int i5, f0 f0Var, c0.a aVar) {
            super(i4, i5, f0Var.c, aVar);
            this.f1011h = f0Var;
        }

        @Override // androidx.fragment.app.s0.b
        public final void b() {
            super.b();
            this.f1011h.k();
        }

        @Override // androidx.fragment.app.s0.b
        public final void d() {
            if (this.f1013b == 2) {
                f0 f0Var = this.f1011h;
                n nVar = f0Var.c;
                View findFocus = nVar.G.findFocus();
                if (findFocus != null) {
                    nVar.f().f990m = findFocus;
                    if (z.J(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + nVar);
                    }
                }
                View P = this.c.P();
                if (P.getParent() == null) {
                    f0Var.b();
                    P.setAlpha(0.0f);
                }
                if (P.getAlpha() == 0.0f && P.getVisibility() == 0) {
                    P.setVisibility(4);
                }
                n.b bVar = nVar.J;
                P.setAlpha(bVar == null ? 1.0f : bVar.f989l);
            }
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public int f1012a;

        /* renamed from: b, reason: collision with root package name */
        public int f1013b;
        public final n c;

        /* renamed from: d, reason: collision with root package name */
        public final ArrayList f1014d = new ArrayList();

        /* renamed from: e, reason: collision with root package name */
        public final HashSet<c0.a> f1015e = new HashSet<>();

        /* renamed from: f, reason: collision with root package name */
        public boolean f1016f = false;
        public boolean g = false;

        public b(int i4, int i5, n nVar, c0.a aVar) {
            this.f1012a = i4;
            this.f1013b = i5;
            this.c = nVar;
            aVar.b(new t0(this));
        }

        public final void a() {
            if (this.f1016f) {
                return;
            }
            this.f1016f = true;
            HashSet<c0.a> hashSet = this.f1015e;
            if (hashSet.isEmpty()) {
                b();
                return;
            }
            Iterator it = new ArrayList(hashSet).iterator();
            while (it.hasNext()) {
                ((c0.a) it.next()).a();
            }
        }

        public void b() {
            if (this.g) {
                return;
            }
            if (z.J(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.g = true;
            Iterator it = this.f1014d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }

        public final void c(int i4, int i5) {
            if (i5 == 0) {
                throw null;
            }
            int i6 = i5 - 1;
            n nVar = this.c;
            if (i6 == 0) {
                if (this.f1012a != 1) {
                    if (z.J(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: For fragment " + nVar + " mFinalState = " + u0.m(this.f1012a) + " -> " + u0.m(i4) + ". ");
                    }
                    this.f1012a = i4;
                    return;
                }
                return;
            }
            if (i6 == 1) {
                if (this.f1012a == 1) {
                    if (z.J(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: For fragment " + nVar + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + u0.l(this.f1013b) + " to ADDING.");
                    }
                    this.f1012a = 2;
                    this.f1013b = 2;
                    return;
                }
                return;
            }
            if (i6 != 2) {
                return;
            }
            if (z.J(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: For fragment " + nVar + " mFinalState = " + u0.m(this.f1012a) + " -> REMOVED. mLifecycleImpact  = " + u0.l(this.f1013b) + " to REMOVING.");
            }
            this.f1012a = 1;
            this.f1013b = 3;
        }

        public void d() {
        }

        public final String toString() {
            return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {mFinalState = " + u0.m(this.f1012a) + "} {mLifecycleImpact = " + u0.l(this.f1013b) + "} {mFragment = " + this.c + "}";
        }
    }

    public s0(ViewGroup viewGroup) {
        this.f1007a = viewGroup;
    }

    public static s0 f(ViewGroup viewGroup, v0 v0Var) {
        Object tag = viewGroup.getTag(2131231145);
        if (tag instanceof s0) {
            return (s0) tag;
        }
        ((z.f) v0Var).getClass();
        l lVar = new l(viewGroup);
        viewGroup.setTag(2131231145, lVar);
        return lVar;
    }

    public final void a(int i4, int i5, f0 f0Var) {
        synchronized (this.f1008b) {
            c0.a aVar = new c0.a();
            b d4 = d(f0Var.c);
            if (d4 != null) {
                d4.c(i4, i5);
                return;
            }
            a aVar2 = new a(i4, i5, f0Var, aVar);
            this.f1008b.add(aVar2);
            aVar2.f1014d.add(new q0(this, aVar2));
            aVar2.f1014d.add(new r0(this, aVar2));
        }
    }

    public abstract void b(ArrayList arrayList, boolean z3);

    public final void c() {
        if (this.f1010e) {
            return;
        }
        ViewGroup viewGroup = this.f1007a;
        WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
        if (!viewGroup.isAttachedToWindow()) {
            e();
            this.f1009d = false;
            return;
        }
        synchronized (this.f1008b) {
            if (!this.f1008b.isEmpty()) {
                ArrayList arrayList = new ArrayList(this.c);
                this.c.clear();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    b bVar = (b) it.next();
                    if (z.J(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + bVar);
                    }
                    bVar.a();
                    if (!bVar.g) {
                        this.c.add(bVar);
                    }
                }
                h();
                ArrayList arrayList2 = new ArrayList(this.f1008b);
                this.f1008b.clear();
                this.c.addAll(arrayList2);
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    ((b) it2.next()).d();
                }
                b(arrayList2, this.f1009d);
                this.f1009d = false;
            }
        }
    }

    public final b d(n nVar) {
        Iterator<b> it = this.f1008b.iterator();
        while (it.hasNext()) {
            b next = it.next();
            if (next.c.equals(nVar) && !next.f1016f) {
                return next;
            }
        }
        return null;
    }

    public final void e() {
        String str;
        String str2;
        ViewGroup viewGroup = this.f1007a;
        WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
        boolean isAttachedToWindow = viewGroup.isAttachedToWindow();
        synchronized (this.f1008b) {
            h();
            Iterator<b> it = this.f1008b.iterator();
            while (it.hasNext()) {
                it.next().d();
            }
            Iterator it2 = new ArrayList(this.c).iterator();
            while (it2.hasNext()) {
                b bVar = (b) it2.next();
                if (z.J(2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("SpecialEffectsController: ");
                    if (isAttachedToWindow) {
                        str2 = "";
                    } else {
                        str2 = "Container " + this.f1007a + " is not attached to window. ";
                    }
                    sb.append(str2);
                    sb.append("Cancelling running operation ");
                    sb.append(bVar);
                    Log.v("FragmentManager", sb.toString());
                }
                bVar.a();
            }
            Iterator it3 = new ArrayList(this.f1008b).iterator();
            while (it3.hasNext()) {
                b bVar2 = (b) it3.next();
                if (z.J(2)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("SpecialEffectsController: ");
                    if (isAttachedToWindow) {
                        str = "";
                    } else {
                        str = "Container " + this.f1007a + " is not attached to window. ";
                    }
                    sb2.append(str);
                    sb2.append("Cancelling pending operation ");
                    sb2.append(bVar2);
                    Log.v("FragmentManager", sb2.toString());
                }
                bVar2.a();
            }
        }
    }

    public final void g() {
        synchronized (this.f1008b) {
            h();
            this.f1010e = false;
            int size = this.f1008b.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                b bVar = this.f1008b.get(size);
                int c = u0.c(bVar.c.G);
                if (bVar.f1012a == 2 && c != 2) {
                    bVar.c.getClass();
                    this.f1010e = false;
                    break;
                }
            }
        }
    }

    public final void h() {
        Iterator<b> it = this.f1008b.iterator();
        while (it.hasNext()) {
            b next = it.next();
            if (next.f1013b == 2) {
                next.c(u0.b(next.c.P().getVisibility()), 1);
            }
        }
    }
}
