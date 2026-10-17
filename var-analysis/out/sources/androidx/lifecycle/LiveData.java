package androidx.lifecycle;

import android.os.Looper;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.m;
import androidx.fragment.app.u0;
import androidx.fragment.app.z;
import androidx.lifecycle.d;
import java.util.Map;
import l.b;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public abstract class LiveData<T> {

    /* renamed from: j, reason: collision with root package name */
    public static final Object f1062j = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final Object f1063a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final l.b<m<? super T>, LiveData<T>.b> f1064b = new l.b<>();
    public int c = 0;

    /* renamed from: d, reason: collision with root package name */
    public boolean f1065d;

    /* renamed from: e, reason: collision with root package name */
    public volatile Object f1066e;

    /* renamed from: f, reason: collision with root package name */
    public volatile Object f1067f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f1068h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f1069i;

    public class LifecycleBoundObserver extends LiveData<T>.b implements f {
        public LifecycleBoundObserver() {
            throw null;
        }

        @Override // androidx.lifecycle.f
        public final void c(h hVar, d.b bVar) {
            throw null;
        }

        @Override // androidx.lifecycle.LiveData.b
        public final void i() {
            throw null;
        }

        @Override // androidx.lifecycle.LiveData.b
        public final boolean j() {
            throw null;
        }
    }

    public class a extends LiveData<T>.b {
        public a(LiveData liveData, m.d dVar) {
            super(dVar);
        }

        @Override // androidx.lifecycle.LiveData.b
        public final boolean j() {
            return true;
        }
    }

    public abstract class b {

        /* renamed from: a, reason: collision with root package name */
        public final m<? super T> f1070a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f1071b;
        public int c = -1;

        public b(m.d dVar) {
            this.f1070a = dVar;
        }

        public final void h(boolean z3) {
            if (z3 == this.f1071b) {
                return;
            }
            this.f1071b = z3;
            int i4 = z3 ? 1 : -1;
            LiveData liveData = LiveData.this;
            int i5 = liveData.c;
            liveData.c = i4 + i5;
            if (!liveData.f1065d) {
                liveData.f1065d = true;
                while (true) {
                    try {
                        int i6 = liveData.c;
                        if (i5 == i6) {
                            break;
                        }
                        boolean z4 = i5 == 0 && i6 > 0;
                        boolean z5 = i5 > 0 && i6 == 0;
                        if (z4) {
                            liveData.e();
                        } else if (z5) {
                            liveData.f();
                        }
                        i5 = i6;
                    } finally {
                        liveData.f1065d = false;
                    }
                }
            }
            if (this.f1071b) {
                liveData.c(this);
            }
        }

        public void i() {
        }

        public abstract boolean j();
    }

    public LiveData() {
        Object obj = f1062j;
        this.f1067f = obj;
        this.f1066e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        k.a.m().c.getClass();
        if (!(Looper.getMainLooper().getThread() == Thread.currentThread())) {
            throw new IllegalStateException(u0.g("Cannot invoke ", str, " on a background thread"));
        }
    }

    public final void b(LiveData<T>.b bVar) {
        if (bVar.f1071b) {
            if (!bVar.j()) {
                bVar.h(false);
                return;
            }
            int i4 = bVar.c;
            int i5 = this.g;
            if (i4 >= i5) {
                return;
            }
            bVar.c = i5;
            m<? super T> mVar = bVar.f1070a;
            Object obj = this.f1066e;
            m.d dVar = (m.d) mVar;
            dVar.getClass();
            if (((h) obj) != null) {
                androidx.fragment.app.m mVar2 = androidx.fragment.app.m.this;
                if (mVar2.f947b0) {
                    View P = mVar2.P();
                    if (P.getParent() != null) {
                        throw new IllegalStateException("DialogFragment can not be attached to a container view");
                    }
                    if (mVar2.f951f0 != null) {
                        if (z.J(3)) {
                            Log.d("FragmentManager", "DialogFragment " + dVar + " setting the content view on " + mVar2.f951f0);
                        }
                        mVar2.f951f0.setContentView(P);
                    }
                }
            }
        }
    }

    public final void c(LiveData<T>.b bVar) {
        if (this.f1068h) {
            this.f1069i = true;
            return;
        }
        this.f1068h = true;
        do {
            this.f1069i = false;
            if (bVar != null) {
                b(bVar);
                bVar = null;
            } else {
                l.b<m<? super T>, LiveData<T>.b> bVar2 = this.f1064b;
                bVar2.getClass();
                b.d dVar = new b.d();
                bVar2.f2902e.put(dVar, Boolean.FALSE);
                while (dVar.hasNext()) {
                    b((b) ((Map.Entry) dVar.next()).getValue());
                    if (this.f1069i) {
                        break;
                    }
                }
            }
        } while (this.f1069i);
        this.f1068h = false;
    }

    public final void d(m.d dVar) {
        LiveData<T>.b bVar;
        a("observeForever");
        a aVar = new a(this, dVar);
        l.b<m<? super T>, LiveData<T>.b> bVar2 = this.f1064b;
        b.c<m<? super T>, LiveData<T>.b> a4 = bVar2.a(dVar);
        if (a4 != null) {
            bVar = a4.f2904d;
        } else {
            b.c<K, V> cVar = new b.c<>(dVar, aVar);
            bVar2.f2903f++;
            b.c<m<? super T>, LiveData<T>.b> cVar2 = bVar2.f2901d;
            if (cVar2 == 0) {
                bVar2.c = cVar;
            } else {
                cVar2.f2905e = cVar;
                cVar.f2906f = cVar2;
            }
            bVar2.f2901d = cVar;
            bVar = null;
        }
        LiveData<T>.b bVar3 = bVar;
        if (bVar3 instanceof LifecycleBoundObserver) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (bVar3 != null) {
            return;
        }
        aVar.h(true);
    }

    public void e() {
    }

    public void f() {
    }

    public void g(m<? super T> mVar) {
        a("removeObserver");
        LiveData<T>.b b4 = this.f1064b.b(mVar);
        if (b4 == null) {
            return;
        }
        b4.i();
        b4.h(false);
    }
}
