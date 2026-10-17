package androidx.fragment.app;

import android.content.Context;
import android.transition.Transition;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.r;
import androidx.fragment.app.s0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import n.g;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class l extends s0 {

    public static class a extends b {
        public final boolean c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f939d;

        /* renamed from: e, reason: collision with root package name */
        public r.a f940e;

        public a(s0.b bVar, c0.a aVar, boolean z3) {
            super(bVar, aVar);
            this.f939d = false;
            this.c = z3;
        }

        public final r.a c(Context context) {
            if (this.f939d) {
                return this.f940e;
            }
            s0.b bVar = this.f941a;
            r.a a4 = r.a(context, bVar.c, bVar.f1012a == 2, this.c);
            this.f940e = a4;
            this.f939d = true;
            return a4;
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final s0.b f941a;

        /* renamed from: b, reason: collision with root package name */
        public final c0.a f942b;

        public b(s0.b bVar, c0.a aVar) {
            this.f941a = bVar;
            this.f942b = aVar;
        }

        public final void a() {
            s0.b bVar = this.f941a;
            HashSet<c0.a> hashSet = bVar.f1015e;
            if (hashSet.remove(this.f942b) && hashSet.isEmpty()) {
                bVar.b();
            }
        }

        public final boolean b() {
            s0.b bVar = this.f941a;
            int c = u0.c(bVar.c.G);
            int i4 = bVar.f1012a;
            return c == i4 || !(c == 2 || i4 == 2);
        }
    }

    public static class c extends b {
        public final Object c;

        /* renamed from: d, reason: collision with root package name */
        public final boolean f943d;

        /* renamed from: e, reason: collision with root package name */
        public final Object f944e;

        public c(s0.b bVar, c0.a aVar, boolean z3, boolean z4) {
            super(bVar, aVar);
            Object obj;
            Object obj2;
            int i4 = bVar.f1012a;
            n nVar = bVar.c;
            if (i4 == 2) {
                if (z3) {
                    obj2 = nVar.n();
                } else {
                    nVar.getClass();
                    obj2 = null;
                }
                this.c = obj2;
                nVar.getClass();
            } else {
                if (z3) {
                    obj = nVar.o();
                } else {
                    nVar.getClass();
                    obj = null;
                }
                this.c = obj;
            }
            this.f943d = true;
            if (z4) {
                if (z3) {
                    this.f944e = nVar.p();
                    return;
                }
                nVar.getClass();
            }
            this.f944e = null;
        }

        public final n0 c(Object obj) {
            if (obj == null) {
                return null;
            }
            k0 k0Var = i0.f928a;
            if (k0Var != null && (obj instanceof Transition)) {
                return k0Var;
            }
            n0 n0Var = i0.f929b;
            if (n0Var != null && n0Var.e(obj)) {
                return n0Var;
            }
            throw new IllegalArgumentException("Transition " + obj + " for fragment " + this.f941a.c + " is not a valid framework Transition or AndroidX Transition");
        }
    }

    public l(ViewGroup viewGroup) {
        super(viewGroup);
    }

    public static void i(ArrayList arrayList, View view) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        if (!arrayList.contains(view) && g0.s.h(view) != null) {
            arrayList.add(view);
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = viewGroup.getChildAt(i4);
            if (childAt.getVisibility() == 0) {
                i(arrayList, childAt);
            }
        }
    }

    public static void j(n.b bVar, View view) {
        String h4 = g0.s.h(view);
        if (h4 != null) {
            bVar.put(h4, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = viewGroup.getChildAt(i4);
                if (childAt.getVisibility() == 0) {
                    j(bVar, childAt);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void k(n.b bVar, Collection collection) {
        Iterator it = ((g.b) bVar.entrySet()).iterator();
        while (true) {
            g.d dVar = (g.d) it;
            if (!dVar.hasNext()) {
                return;
            }
            dVar.next();
            if (!collection.contains(g0.s.h((View) dVar.getValue()))) {
                dVar.remove();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x05a0  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0623 A[LOOP:6: B:144:0x061d->B:146:0x0623, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0503  */
    @Override // androidx.fragment.app.s0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(java.util.ArrayList r34, boolean r35) {
        /*
            Method dump skipped, instructions count: 1591
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.l.b(java.util.ArrayList, boolean):void");
    }
}
