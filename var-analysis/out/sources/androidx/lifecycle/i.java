package androidx.lifecycle;

import android.annotation.SuppressLint;
import android.os.Looper;
import androidx.fragment.app.u0;
import androidx.lifecycle.d;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import l.b;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class i extends d {
    public final WeakReference<h> c;

    /* renamed from: a, reason: collision with root package name */
    public final l.a<g, a> f1088a = new l.a<>();

    /* renamed from: d, reason: collision with root package name */
    public int f1090d = 0;

    /* renamed from: e, reason: collision with root package name */
    public boolean f1091e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f1092f = false;
    public final ArrayList<d.c> g = new ArrayList<>();

    /* renamed from: b, reason: collision with root package name */
    public d.c f1089b = d.c.INITIALIZED;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f1093h = true;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public d.c f1094a;

        /* renamed from: b, reason: collision with root package name */
        public final f f1095b;

        public a(g gVar, d.c cVar) {
            f reflectiveGenericLifecycleObserver;
            HashMap hashMap = k.f1096a;
            boolean z3 = gVar instanceof f;
            boolean z4 = gVar instanceof b;
            if (z3 && z4) {
                reflectiveGenericLifecycleObserver = new FullLifecycleObserverAdapter((b) gVar, (f) gVar);
            } else if (z4) {
                reflectiveGenericLifecycleObserver = new FullLifecycleObserverAdapter((b) gVar, null);
            } else if (z3) {
                reflectiveGenericLifecycleObserver = (f) gVar;
            } else {
                Class<?> cls = gVar.getClass();
                if (k.c(cls) == 2) {
                    List list = (List) k.f1097b.get(cls);
                    if (list.size() == 1) {
                        reflectiveGenericLifecycleObserver = new SingleGeneratedAdapterObserver(k.a((Constructor) list.get(0), gVar));
                    } else {
                        c[] cVarArr = new c[list.size()];
                        for (int i4 = 0; i4 < list.size(); i4++) {
                            cVarArr[i4] = k.a((Constructor) list.get(i4), gVar);
                        }
                        reflectiveGenericLifecycleObserver = new CompositeGeneratedAdaptersObserver(cVarArr);
                    }
                } else {
                    reflectiveGenericLifecycleObserver = new ReflectiveGenericLifecycleObserver(gVar);
                }
            }
            this.f1095b = reflectiveGenericLifecycleObserver;
            this.f1094a = cVar;
        }

        public final void a(h hVar, d.b bVar) {
            d.c a4 = bVar.a();
            d.c cVar = this.f1094a;
            if (a4.compareTo(cVar) < 0) {
                cVar = a4;
            }
            this.f1094a = cVar;
            this.f1095b.c(hVar, bVar);
            this.f1094a = a4;
        }
    }

    public i(h hVar) {
        this.c = new WeakReference<>(hVar);
    }

    @Override // androidx.lifecycle.d
    public final void a(g gVar) {
        h hVar;
        d("addObserver");
        d.c cVar = this.f1089b;
        d.c cVar2 = d.c.DESTROYED;
        if (cVar != cVar2) {
            cVar2 = d.c.INITIALIZED;
        }
        a aVar = new a(gVar, cVar2);
        l.a<g, a> aVar2 = this.f1088a;
        if (aVar2.c(gVar, aVar) == null && (hVar = this.c.get()) != null) {
            boolean z3 = this.f1090d != 0 || this.f1091e;
            d.c c = c(gVar);
            this.f1090d++;
            while (aVar.f1094a.compareTo(c) < 0 && aVar2.g.containsKey(gVar)) {
                d.c cVar3 = aVar.f1094a;
                ArrayList<d.c> arrayList = this.g;
                arrayList.add(cVar3);
                int ordinal = aVar.f1094a.ordinal();
                d.b bVar = ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? null : d.b.ON_RESUME : d.b.ON_START : d.b.ON_CREATE;
                if (bVar == null) {
                    throw new IllegalStateException("no event up from " + aVar.f1094a);
                }
                aVar.a(hVar, bVar);
                arrayList.remove(arrayList.size() - 1);
                c = c(gVar);
            }
            if (!z3) {
                h();
            }
            this.f1090d--;
        }
    }

    @Override // androidx.lifecycle.d
    public final void b(g gVar) {
        d("removeObserver");
        this.f1088a.b(gVar);
    }

    public final d.c c(g gVar) {
        l.a<g, a> aVar = this.f1088a;
        b.c<g, a> cVar = aVar.g.containsKey(gVar) ? aVar.g.get(gVar).f2906f : null;
        d.c cVar2 = cVar != null ? cVar.f2904d.f1094a : null;
        ArrayList<d.c> arrayList = this.g;
        d.c cVar3 = arrayList.isEmpty() ? null : arrayList.get(arrayList.size() - 1);
        d.c cVar4 = this.f1089b;
        if (cVar2 == null || cVar2.compareTo(cVar4) >= 0) {
            cVar2 = cVar4;
        }
        return (cVar3 == null || cVar3.compareTo(cVar2) >= 0) ? cVar2 : cVar3;
    }

    @SuppressLint({"RestrictedApi"})
    public final void d(String str) {
        if (this.f1093h) {
            k.a.m().c.getClass();
            if (!(Looper.getMainLooper().getThread() == Thread.currentThread())) {
                throw new IllegalStateException(u0.g("Method ", str, " must be called on the main thread"));
            }
        }
    }

    public final void e(d.b bVar) {
        d("handleLifecycleEvent");
        f(bVar.a());
    }

    public final void f(d.c cVar) {
        if (this.f1089b == cVar) {
            return;
        }
        this.f1089b = cVar;
        if (this.f1091e || this.f1090d != 0) {
            this.f1092f = true;
            return;
        }
        this.f1091e = true;
        h();
        this.f1091e = false;
    }

    public final void g(d.c cVar) {
        d("setCurrentState");
        f(cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0156 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h() {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.i.h():void");
    }
}
