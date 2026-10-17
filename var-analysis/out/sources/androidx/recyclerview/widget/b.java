package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0013b f1440a;

    /* renamed from: b, reason: collision with root package name */
    public final a f1441b = new a();
    public final ArrayList c = new ArrayList();

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public long f1442a = 0;

        /* renamed from: b, reason: collision with root package name */
        public a f1443b;

        public final void a(int i4) {
            if (i4 < 64) {
                this.f1442a &= (1 << i4) ^ (-1);
                return;
            }
            a aVar = this.f1443b;
            if (aVar != null) {
                aVar.a(i4 - 64);
            }
        }

        public final int b(int i4) {
            long j4;
            a aVar = this.f1443b;
            if (aVar == null) {
                if (i4 >= 64) {
                    j4 = this.f1442a;
                    return Long.bitCount(j4);
                }
            } else if (i4 >= 64) {
                return Long.bitCount(this.f1442a) + aVar.b(i4 - 64);
            }
            j4 = this.f1442a & ((1 << i4) - 1);
            return Long.bitCount(j4);
        }

        public final void c() {
            if (this.f1443b == null) {
                this.f1443b = new a();
            }
        }

        public final boolean d(int i4) {
            if (i4 < 64) {
                return (this.f1442a & (1 << i4)) != 0;
            }
            c();
            return this.f1443b.d(i4 - 64);
        }

        public final void e(int i4, boolean z3) {
            if (i4 >= 64) {
                c();
                this.f1443b.e(i4 - 64, z3);
                return;
            }
            long j4 = this.f1442a;
            boolean z4 = (Long.MIN_VALUE & j4) != 0;
            long j5 = (1 << i4) - 1;
            this.f1442a = ((j4 & (j5 ^ (-1))) << 1) | (j4 & j5);
            if (z3) {
                h(i4);
            } else {
                a(i4);
            }
            if (z4 || this.f1443b != null) {
                c();
                this.f1443b.e(0, z4);
            }
        }

        public final boolean f(int i4) {
            if (i4 >= 64) {
                c();
                return this.f1443b.f(i4 - 64);
            }
            long j4 = 1 << i4;
            long j5 = this.f1442a;
            boolean z3 = (j5 & j4) != 0;
            long j6 = j5 & (j4 ^ (-1));
            this.f1442a = j6;
            long j7 = j4 - 1;
            this.f1442a = (j6 & j7) | Long.rotateRight((j7 ^ (-1)) & j6, 1);
            a aVar = this.f1443b;
            if (aVar != null) {
                if (aVar.d(0)) {
                    h(63);
                }
                this.f1443b.f(0);
            }
            return z3;
        }

        public final void g() {
            this.f1442a = 0L;
            a aVar = this.f1443b;
            if (aVar != null) {
                aVar.g();
            }
        }

        public final void h(int i4) {
            if (i4 < 64) {
                this.f1442a |= 1 << i4;
            } else {
                c();
                this.f1443b.h(i4 - 64);
            }
        }

        public final String toString() {
            if (this.f1443b == null) {
                return Long.toBinaryString(this.f1442a);
            }
            return this.f1443b.toString() + "xx" + Long.toBinaryString(this.f1442a);
        }
    }

    /* renamed from: androidx.recyclerview.widget.b$b, reason: collision with other inner class name */
    public interface InterfaceC0013b {
    }

    public b(v vVar) {
        this.f1440a = vVar;
    }

    public final void a(View view, int i4, boolean z3) {
        InterfaceC0013b interfaceC0013b = this.f1440a;
        int a4 = i4 < 0 ? ((v) interfaceC0013b).a() : f(i4);
        this.f1441b.e(a4, z3);
        if (z3) {
            i(view);
        }
        ((v) interfaceC0013b).f1550a.addView(view, a4);
        RecyclerView.I(view);
    }

    public final void b(View view, int i4, ViewGroup.LayoutParams layoutParams, boolean z3) {
        InterfaceC0013b interfaceC0013b = this.f1440a;
        int a4 = i4 < 0 ? ((v) interfaceC0013b).a() : f(i4);
        this.f1441b.e(a4, z3);
        if (z3) {
            i(view);
        }
        v vVar = (v) interfaceC0013b;
        vVar.getClass();
        RecyclerView.z I = RecyclerView.I(view);
        RecyclerView recyclerView = vVar.f1550a;
        if (I != null) {
            if (!I.k() && !I.o()) {
                throw new IllegalArgumentException("Called attach on a child which is not detached: " + I + recyclerView.y());
            }
            I.f1388j &= -257;
        }
        recyclerView.attachViewToParent(view, a4, layoutParams);
    }

    public final void c(int i4) {
        RecyclerView.z I;
        int f4 = f(i4);
        this.f1441b.f(f4);
        v vVar = (v) this.f1440a;
        View childAt = vVar.f1550a.getChildAt(f4);
        RecyclerView recyclerView = vVar.f1550a;
        if (childAt != null && (I = RecyclerView.I(childAt)) != null) {
            if (I.k() && !I.o()) {
                throw new IllegalArgumentException("called detach on an already detached child " + I + recyclerView.y());
            }
            I.b(256);
        }
        recyclerView.detachViewFromParent(f4);
    }

    public final View d(int i4) {
        return ((v) this.f1440a).f1550a.getChildAt(f(i4));
    }

    public final int e() {
        return ((v) this.f1440a).a() - this.c.size();
    }

    public final int f(int i4) {
        if (i4 < 0) {
            return -1;
        }
        int a4 = ((v) this.f1440a).a();
        int i5 = i4;
        while (i5 < a4) {
            a aVar = this.f1441b;
            int b4 = i4 - (i5 - aVar.b(i5));
            if (b4 == 0) {
                while (aVar.d(i5)) {
                    i5++;
                }
                return i5;
            }
            i5 += b4;
        }
        return -1;
    }

    public final View g(int i4) {
        return ((v) this.f1440a).f1550a.getChildAt(i4);
    }

    public final int h() {
        return ((v) this.f1440a).a();
    }

    public final void i(View view) {
        this.c.add(view);
        v vVar = (v) this.f1440a;
        vVar.getClass();
        RecyclerView.z I = RecyclerView.I(view);
        if (I != null) {
            int i4 = I.f1394q;
            View view2 = I.f1381a;
            if (i4 == -1) {
                WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
                i4 = view2.getImportantForAccessibility();
            }
            I.f1393p = i4;
            RecyclerView recyclerView = vVar.f1550a;
            if (recyclerView.K()) {
                I.f1394q = 4;
                recyclerView.f1300r0.add(I);
            } else {
                WeakHashMap<View, String> weakHashMap2 = g0.s.f2530a;
                view2.setImportantForAccessibility(4);
            }
        }
    }

    public final boolean j(View view) {
        return this.c.contains(view);
    }

    public final void k(View view) {
        if (this.c.remove(view)) {
            v vVar = (v) this.f1440a;
            vVar.getClass();
            RecyclerView.z I = RecyclerView.I(view);
            if (I != null) {
                int i4 = I.f1393p;
                RecyclerView recyclerView = vVar.f1550a;
                if (recyclerView.K()) {
                    I.f1394q = i4;
                    recyclerView.f1300r0.add(I);
                } else {
                    WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
                    I.f1381a.setImportantForAccessibility(i4);
                }
                I.f1393p = 0;
            }
        }
    }

    public final String toString() {
        return this.f1441b.toString() + ", hidden list:" + this.c.size();
    }
}
