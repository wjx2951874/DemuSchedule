package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import h0.d;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class x extends g0.a {

    /* renamed from: d, reason: collision with root package name */
    public final RecyclerView f1552d;

    /* renamed from: e, reason: collision with root package name */
    public final a f1553e;

    public static class a extends g0.a {

        /* renamed from: d, reason: collision with root package name */
        public final x f1554d;

        /* renamed from: e, reason: collision with root package name */
        public final WeakHashMap f1555e = new WeakHashMap();

        public a(x xVar) {
            this.f1554d = xVar;
        }

        @Override // g0.a
        public final boolean a(View view, AccessibilityEvent accessibilityEvent) {
            g0.a aVar = (g0.a) this.f1555e.get(view);
            return aVar != null ? aVar.a(view, accessibilityEvent) : super.a(view, accessibilityEvent);
        }

        @Override // g0.a
        public final h0.e b(View view) {
            g0.a aVar = (g0.a) this.f1555e.get(view);
            return aVar != null ? aVar.b(view) : super.b(view);
        }

        @Override // g0.a
        public final void c(View view, AccessibilityEvent accessibilityEvent) {
            g0.a aVar = (g0.a) this.f1555e.get(view);
            if (aVar != null) {
                aVar.c(view, accessibilityEvent);
            } else {
                super.c(view, accessibilityEvent);
            }
        }

        @Override // g0.a
        public final void d(View view, h0.d dVar) {
            x xVar = this.f1554d;
            RecyclerView recyclerView = xVar.f1552d;
            if (!(!recyclerView.t || recyclerView.A || recyclerView.f1279f.g())) {
                RecyclerView recyclerView2 = xVar.f1552d;
                if (recyclerView2.getLayoutManager() != null) {
                    recyclerView2.getLayoutManager().P(view, dVar);
                    g0.a aVar = (g0.a) this.f1555e.get(view);
                    if (aVar != null) {
                        aVar.d(view, dVar);
                        return;
                    }
                }
            }
            this.f2474a.onInitializeAccessibilityNodeInfo(view, dVar.f2572a);
        }

        @Override // g0.a
        public final void e(View view, AccessibilityEvent accessibilityEvent) {
            g0.a aVar = (g0.a) this.f1555e.get(view);
            if (aVar != null) {
                aVar.e(view, accessibilityEvent);
            } else {
                super.e(view, accessibilityEvent);
            }
        }

        @Override // g0.a
        public final boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            g0.a aVar = (g0.a) this.f1555e.get(viewGroup);
            return aVar != null ? aVar.f(viewGroup, view, accessibilityEvent) : super.f(viewGroup, view, accessibilityEvent);
        }

        @Override // g0.a
        public final boolean g(View view, int i4, Bundle bundle) {
            x xVar = this.f1554d;
            RecyclerView recyclerView = xVar.f1552d;
            if (!(!recyclerView.t || recyclerView.A || recyclerView.f1279f.g())) {
                RecyclerView recyclerView2 = xVar.f1552d;
                if (recyclerView2.getLayoutManager() != null) {
                    g0.a aVar = (g0.a) this.f1555e.get(view);
                    if (aVar != null) {
                        if (aVar.g(view, i4, bundle)) {
                            return true;
                        }
                    } else if (super.g(view, i4, bundle)) {
                        return true;
                    }
                    RecyclerView.r rVar = recyclerView2.getLayoutManager().f1320b.f1275d;
                    return false;
                }
            }
            return super.g(view, i4, bundle);
        }

        @Override // g0.a
        public final void h(View view, int i4) {
            g0.a aVar = (g0.a) this.f1555e.get(view);
            if (aVar != null) {
                aVar.h(view, i4);
            } else {
                super.h(view, i4);
            }
        }

        @Override // g0.a
        public final void i(View view, AccessibilityEvent accessibilityEvent) {
            g0.a aVar = (g0.a) this.f1555e.get(view);
            if (aVar != null) {
                aVar.i(view, accessibilityEvent);
            } else {
                super.i(view, accessibilityEvent);
            }
        }
    }

    public x(RecyclerView recyclerView) {
        this.f1552d = recyclerView;
        a aVar = this.f1553e;
        this.f1553e = aVar == null ? new a(this) : aVar;
    }

    @Override // g0.a
    public final void c(View view, AccessibilityEvent accessibilityEvent) {
        super.c(view, accessibilityEvent);
        if (view instanceof RecyclerView) {
            RecyclerView recyclerView = this.f1552d;
            if (!recyclerView.t || recyclerView.A || recyclerView.f1279f.g()) {
                return;
            }
            RecyclerView recyclerView2 = (RecyclerView) view;
            if (recyclerView2.getLayoutManager() != null) {
                recyclerView2.getLayoutManager().O(accessibilityEvent);
            }
        }
    }

    @Override // g0.a
    public final void d(View view, h0.d dVar) {
        View.AccessibilityDelegate accessibilityDelegate = this.f2474a;
        AccessibilityNodeInfo accessibilityNodeInfo = dVar.f2572a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        RecyclerView recyclerView = this.f1552d;
        if ((!recyclerView.t || recyclerView.A || recyclerView.f1279f.g()) || recyclerView.getLayoutManager() == null) {
            return;
        }
        RecyclerView.l layoutManager = recyclerView.getLayoutManager();
        RecyclerView recyclerView2 = layoutManager.f1320b;
        RecyclerView.r rVar = recyclerView2.f1275d;
        if (recyclerView2.canScrollVertically(-1) || layoutManager.f1320b.canScrollHorizontally(-1)) {
            dVar.a(8192);
            accessibilityNodeInfo.setScrollable(true);
        }
        if (layoutManager.f1320b.canScrollVertically(1) || layoutManager.f1320b.canScrollHorizontally(1)) {
            dVar.a(4096);
            accessibilityNodeInfo.setScrollable(true);
        }
        RecyclerView.w wVar = recyclerView2.f1278e0;
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) d.b.a(layoutManager.F(rVar, wVar), layoutManager.x(rVar, wVar), 0).f2584a);
    }

    @Override // g0.a
    public final boolean g(View view, int i4, Bundle bundle) {
        int C;
        int A;
        if (super.g(view, i4, bundle)) {
            return true;
        }
        RecyclerView recyclerView = this.f1552d;
        if ((!recyclerView.t || recyclerView.A || recyclerView.f1279f.g()) || recyclerView.getLayoutManager() == null) {
            return false;
        }
        RecyclerView.l layoutManager = recyclerView.getLayoutManager();
        RecyclerView recyclerView2 = layoutManager.f1320b;
        RecyclerView.r rVar = recyclerView2.f1275d;
        if (i4 == 4096) {
            C = recyclerView2.canScrollVertically(1) ? (layoutManager.o - layoutManager.C()) - layoutManager.z() : 0;
            if (layoutManager.f1320b.canScrollHorizontally(1)) {
                A = (layoutManager.f1330n - layoutManager.A()) - layoutManager.B();
            }
            A = 0;
        } else if (i4 != 8192) {
            A = 0;
            C = 0;
        } else {
            C = recyclerView2.canScrollVertically(-1) ? -((layoutManager.o - layoutManager.C()) - layoutManager.z()) : 0;
            if (layoutManager.f1320b.canScrollHorizontally(-1)) {
                A = -((layoutManager.f1330n - layoutManager.A()) - layoutManager.B());
            }
            A = 0;
        }
        if (C == 0 && A == 0) {
            return false;
        }
        layoutManager.f1320b.a0(A, C, true);
        return true;
    }
}
