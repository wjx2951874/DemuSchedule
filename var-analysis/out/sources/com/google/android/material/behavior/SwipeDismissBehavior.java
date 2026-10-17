package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import g0.s;
import h0.d;
import java.util.WeakHashMap;
import m0.c;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* renamed from: a, reason: collision with root package name */
    public c f1757a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f1758b;
    public int c = 2;

    /* renamed from: d, reason: collision with root package name */
    public final float f1759d = 0.5f;

    /* renamed from: e, reason: collision with root package name */
    public float f1760e = 0.0f;

    /* renamed from: f, reason: collision with root package name */
    public float f1761f = 0.5f;
    public final a g = new a();

    public class a extends c.AbstractC0056c {

        /* renamed from: a, reason: collision with root package name */
        public int f1762a;

        /* renamed from: b, reason: collision with root package name */
        public int f1763b = -1;

        public a() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0021, code lost:
        
            r0 = r3.f1762a - r4.getWidth();
            r4 = r3.f1762a;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0017, code lost:
        
            if (r0 != false) goto L12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:6:0x0012, code lost:
        
            if (r0 != false) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0019, code lost:
        
            r0 = r3.f1762a;
            r4 = r4.getWidth() + r0;
         */
        @Override // m0.c.AbstractC0056c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final int a(android.view.View r4, int r5) {
            /*
                r3 = this;
                java.util.WeakHashMap<android.view.View, java.lang.String> r0 = g0.s.f2530a
                int r0 = r4.getLayoutDirection()
                r1 = 1
                if (r0 != r1) goto Lb
                r0 = 1
                goto Lc
            Lb:
                r0 = 0
            Lc:
                com.google.android.material.behavior.SwipeDismissBehavior r2 = com.google.android.material.behavior.SwipeDismissBehavior.this
                int r2 = r2.c
                if (r2 != 0) goto L15
                if (r0 == 0) goto L19
                goto L21
            L15:
                if (r2 != r1) goto L2b
                if (r0 == 0) goto L21
            L19:
                int r0 = r3.f1762a
                int r4 = r4.getWidth()
                int r4 = r4 + r0
                goto L39
            L21:
                int r0 = r3.f1762a
                int r4 = r4.getWidth()
                int r0 = r0 - r4
                int r4 = r3.f1762a
                goto L39
            L2b:
                int r0 = r3.f1762a
                int r1 = r4.getWidth()
                int r0 = r0 - r1
                int r1 = r3.f1762a
                int r4 = r4.getWidth()
                int r4 = r4 + r1
            L39:
                int r5 = java.lang.Math.max(r0, r5)
                int r4 = java.lang.Math.min(r5, r4)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.behavior.SwipeDismissBehavior.a.a(android.view.View, int):int");
        }

        @Override // m0.c.AbstractC0056c
        public final int b(View view, int i4) {
            return view.getTop();
        }

        @Override // m0.c.AbstractC0056c
        public final int c(View view) {
            return view.getWidth();
        }

        @Override // m0.c.AbstractC0056c
        public final void e(View view, int i4) {
            this.f1763b = i4;
            this.f1762a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }

        @Override // m0.c.AbstractC0056c
        public final void f(int i4) {
            SwipeDismissBehavior.this.getClass();
        }

        @Override // m0.c.AbstractC0056c
        public final void g(View view, int i4, int i5) {
            float f4 = this.f1762a;
            float width = view.getWidth();
            SwipeDismissBehavior swipeDismissBehavior = SwipeDismissBehavior.this;
            float f5 = (width * swipeDismissBehavior.f1760e) + f4;
            float width2 = (view.getWidth() * swipeDismissBehavior.f1761f) + this.f1762a;
            float f6 = i4;
            if (f6 <= f5) {
                view.setAlpha(1.0f);
            } else if (f6 >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(Math.min(Math.max(0.0f, 1.0f - ((f6 - f5) / (width2 - f5))), 1.0f));
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:36:0x0055, code lost:
        
            if (java.lang.Math.abs(r8.getLeft() - r7.f1762a) >= java.lang.Math.round(r8.getWidth() * r1.f1759d)) goto L29;
         */
        @Override // m0.c.AbstractC0056c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void h(android.view.View r8, float r9, float r10) {
            /*
                r7 = this;
                r10 = -1
                r7.f1763b = r10
                int r10 = r8.getWidth()
                r0 = 0
                com.google.android.material.behavior.SwipeDismissBehavior r1 = com.google.android.material.behavior.SwipeDismissBehavior.this
                r2 = 1
                r3 = 0
                int r4 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
                if (r4 == 0) goto L3d
                java.util.WeakHashMap<android.view.View, java.lang.String> r4 = g0.s.f2530a
                int r4 = r8.getLayoutDirection()
                if (r4 != r2) goto L1a
                r4 = 1
                goto L1b
            L1a:
                r4 = 0
            L1b:
                int r5 = r1.c
                r6 = 2
                if (r5 != r6) goto L21
                goto L57
            L21:
                if (r5 != 0) goto L2f
                if (r4 == 0) goto L2a
                int r9 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
                if (r9 >= 0) goto L59
                goto L57
            L2a:
                int r9 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
                if (r9 <= 0) goto L59
                goto L57
            L2f:
                if (r5 != r2) goto L59
                if (r4 == 0) goto L38
                int r9 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
                if (r9 <= 0) goto L59
                goto L57
            L38:
                int r9 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
                if (r9 >= 0) goto L59
                goto L57
            L3d:
                int r9 = r8.getLeft()
                int r3 = r7.f1762a
                int r9 = r9 - r3
                int r3 = r8.getWidth()
                float r3 = (float) r3
                float r4 = r1.f1759d
                float r3 = r3 * r4
                int r3 = java.lang.Math.round(r3)
                int r9 = java.lang.Math.abs(r9)
                if (r9 < r3) goto L59
            L57:
                r9 = 1
                goto L5a
            L59:
                r9 = 0
            L5a:
                if (r9 == 0) goto L68
                int r9 = r8.getLeft()
                int r0 = r7.f1762a
                if (r9 >= r0) goto L66
                int r0 = r0 - r10
                goto L6c
            L66:
                int r0 = r0 + r10
                goto L6c
            L68:
                int r9 = r7.f1762a
                r0 = r9
                r2 = 0
            L6c:
                m0.c r9 = r1.f1757a
                int r10 = r8.getTop()
                boolean r9 = r9.q(r0, r10)
                if (r9 == 0) goto L82
                com.google.android.material.behavior.SwipeDismissBehavior$b r9 = new com.google.android.material.behavior.SwipeDismissBehavior$b
                r9.<init>(r8, r2)
                java.util.WeakHashMap<android.view.View, java.lang.String> r10 = g0.s.f2530a
                r8.postOnAnimation(r9)
            L82:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.behavior.SwipeDismissBehavior.a.h(android.view.View, float, float):void");
        }

        @Override // m0.c.AbstractC0056c
        public final boolean i(View view, int i4) {
            int i5 = this.f1763b;
            return (i5 == -1 || i5 == i4) && SwipeDismissBehavior.this.s(view);
        }
    }

    public class b implements Runnable {
        public final View c;

        public b(View view, boolean z3) {
            this.c = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            c cVar = SwipeDismissBehavior.this.f1757a;
            if (cVar == null || !cVar.g()) {
                return;
            }
            WeakHashMap<View, String> weakHashMap = s.f2530a;
            this.c.postOnAnimation(this);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean g(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        boolean z3 = this.f1758b;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            z3 = coordinatorLayout.l(v, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f1758b = z3;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f1758b = false;
        }
        if (!z3) {
            return false;
        }
        if (this.f1757a == null) {
            this.f1757a = new c(coordinatorLayout.getContext(), coordinatorLayout, this.g);
        }
        return this.f1757a.r(motionEvent);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean h(CoordinatorLayout coordinatorLayout, V v, int i4) {
        WeakHashMap<View, String> weakHashMap = s.f2530a;
        if (v.getImportantForAccessibility() != 0) {
            return false;
        }
        v.setImportantForAccessibility(1);
        s.m(v, 1048576);
        if (!s(v)) {
            return false;
        }
        s.o(v, d.a.f2578j, new t1.b(this));
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean r(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        c cVar = this.f1757a;
        if (cVar == null) {
            return false;
        }
        cVar.k(motionEvent);
        return true;
    }

    public boolean s(View view) {
        return true;
    }
}
