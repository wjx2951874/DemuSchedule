package com.google.android.material.bottomsheet;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.navigation.s;
import g0.a;
import g0.g;
import h0.d;
import i2.o;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import m0.c;
import n2.f;
import n2.i;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.c<V> {
    public boolean A;
    public int B;
    public boolean C;
    public int D;
    public int E;
    public int F;
    public WeakReference<V> G;
    public WeakReference<View> H;
    public final ArrayList<c> I;
    public VelocityTracker J;
    public int K;
    public int L;
    public boolean M;
    public HashMap N;
    public int O;
    public final b P;

    /* renamed from: a, reason: collision with root package name */
    public int f1779a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f1780b;
    public final float c;

    /* renamed from: d, reason: collision with root package name */
    public int f1781d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f1782e;

    /* renamed from: f, reason: collision with root package name */
    public int f1783f;
    public final int g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f1784h;

    /* renamed from: i, reason: collision with root package name */
    public f f1785i;

    /* renamed from: j, reason: collision with root package name */
    public int f1786j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f1787k;

    /* renamed from: l, reason: collision with root package name */
    public i f1788l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f1789m;

    /* renamed from: n, reason: collision with root package name */
    public BottomSheetBehavior<V>.e f1790n;
    public ValueAnimator o;

    /* renamed from: p, reason: collision with root package name */
    public int f1791p;

    /* renamed from: q, reason: collision with root package name */
    public int f1792q;

    /* renamed from: r, reason: collision with root package name */
    public int f1793r;

    /* renamed from: s, reason: collision with root package name */
    public float f1794s;
    public int t;

    /* renamed from: u, reason: collision with root package name */
    public final float f1795u;
    public boolean v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f1796w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f1797x;

    /* renamed from: y, reason: collision with root package name */
    public int f1798y;

    /* renamed from: z, reason: collision with root package name */
    public m0.c f1799z;

    public class a implements Runnable {
        public final /* synthetic */ View c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f1800d;

        public a(View view, int i4) {
            this.c = view;
            this.f1800d = i4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            BottomSheetBehavior.this.D(this.c, this.f1800d);
        }
    }

    public class b extends c.AbstractC0056c {
        public b() {
        }

        @Override // m0.c.AbstractC0056c
        public final int a(View view, int i4) {
            return view.getLeft();
        }

        @Override // m0.c.AbstractC0056c
        public final int b(View view, int i4) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return s.o(i4, bottomSheetBehavior.x(), bottomSheetBehavior.v ? bottomSheetBehavior.F : bottomSheetBehavior.t);
        }

        @Override // m0.c.AbstractC0056c
        public final int d() {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return bottomSheetBehavior.v ? bottomSheetBehavior.F : bottomSheetBehavior.t;
        }

        @Override // m0.c.AbstractC0056c
        public final void f(int i4) {
            if (i4 == 1) {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.f1797x) {
                    bottomSheetBehavior.C(1);
                }
            }
        }

        @Override // m0.c.AbstractC0056c
        public final void g(View view, int i4, int i5) {
            BottomSheetBehavior.this.v(i5);
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x0069, code lost:
        
            if (java.lang.Math.abs(r6.getTop() - r2.f1791p) < java.lang.Math.abs(r6.getTop() - r2.f1793r)) goto L51;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x0095, code lost:
        
            if (java.lang.Math.abs(r7 - r2.f1793r) < java.lang.Math.abs(r7 - r2.t)) goto L55;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00af, code lost:
        
            if (java.lang.Math.abs(r7 - r2.f1792q) < java.lang.Math.abs(r7 - r2.t)) goto L45;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x00c1, code lost:
        
            if (r7 < java.lang.Math.abs(r7 - r2.t)) goto L51;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x00d5, code lost:
        
            if (java.lang.Math.abs(r7 - r8) < java.lang.Math.abs(r7 - r2.t)) goto L55;
         */
        /* JADX WARN: Code restructure failed: missing block: B:6:0x0015, code lost:
        
            if (r7 > r8) goto L57;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x00c3, code lost:
        
            r7 = r2.f1791p;
         */
        @Override // m0.c.AbstractC0056c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void h(android.view.View r6, float r7, float r8) {
            /*
                Method dump skipped, instructions count: 225
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.b.h(android.view.View, float, float):void");
        }

        @Override // m0.c.AbstractC0056c
        public final boolean i(View view, int i4) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i5 = bottomSheetBehavior.f1798y;
            if (i5 == 1 || bottomSheetBehavior.M) {
                return false;
            }
            if (i5 == 3 && bottomSheetBehavior.K == i4) {
                WeakReference<View> weakReference = bottomSheetBehavior.H;
                View view2 = weakReference != null ? weakReference.get() : null;
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            WeakReference<V> weakReference2 = bottomSheetBehavior.G;
            return weakReference2 != null && weakReference2.get() == view;
        }
    }

    public static abstract class c {
        public abstract void a();

        public abstract void b();
    }

    public static class d extends l0.a {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* renamed from: e, reason: collision with root package name */
        public final int f1803e;

        /* renamed from: f, reason: collision with root package name */
        public final int f1804f;
        public final boolean g;

        /* renamed from: h, reason: collision with root package name */
        public final boolean f1805h;

        /* renamed from: i, reason: collision with root package name */
        public final boolean f1806i;

        public static class a implements Parcelable.ClassLoaderCreator<d> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new d(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i4) {
                return new d[i4];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final d createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new d(parcel, classLoader);
            }
        }

        public d(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1803e = parcel.readInt();
            this.f1804f = parcel.readInt();
            this.g = parcel.readInt() == 1;
            this.f1805h = parcel.readInt() == 1;
            this.f1806i = parcel.readInt() == 1;
        }

        public d(AbsSavedState absSavedState, BottomSheetBehavior bottomSheetBehavior) {
            super(absSavedState);
            this.f1803e = bottomSheetBehavior.f1798y;
            this.f1804f = bottomSheetBehavior.f1781d;
            this.g = bottomSheetBehavior.f1780b;
            this.f1805h = bottomSheetBehavior.v;
            this.f1806i = bottomSheetBehavior.f1796w;
        }

        @Override // l0.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i4) {
            parcel.writeParcelable(this.c, i4);
            parcel.writeInt(this.f1803e);
            parcel.writeInt(this.f1804f);
            parcel.writeInt(this.g ? 1 : 0);
            parcel.writeInt(this.f1805h ? 1 : 0);
            parcel.writeInt(this.f1806i ? 1 : 0);
        }
    }

    public class e implements Runnable {
        public final View c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f1807d;

        /* renamed from: e, reason: collision with root package name */
        public int f1808e;

        public e(View view, int i4) {
            this.c = view;
            this.f1808e = i4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            m0.c cVar = bottomSheetBehavior.f1799z;
            if (cVar == null || !cVar.g()) {
                bottomSheetBehavior.C(this.f1808e);
            } else {
                WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
                this.c.postOnAnimation(this);
            }
            this.f1807d = false;
        }
    }

    public BottomSheetBehavior() {
        this.f1779a = 0;
        this.f1780b = true;
        this.f1790n = null;
        this.f1794s = 0.5f;
        this.f1795u = -1.0f;
        this.f1797x = true;
        this.f1798y = 4;
        this.I = new ArrayList<>();
        this.O = -1;
        this.P = new b();
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int i4;
        this.f1779a = 0;
        this.f1780b = true;
        this.f1790n = null;
        this.f1794s = 0.5f;
        this.f1795u = -1.0f;
        this.f1797x = true;
        this.f1798y = 4;
        this.I = new ArrayList<>();
        this.O = -1;
        this.P = new b();
        this.g = context.getResources().getDimensionPixelSize(2131099963);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.Y);
        this.f1784h = obtainStyledAttributes.hasValue(11);
        boolean hasValue = obtainStyledAttributes.hasValue(1);
        if (hasValue) {
            u(context, attributeSet, hasValue, k2.c.a(context, obtainStyledAttributes, 1));
        } else {
            u(context, attributeSet, hasValue, null);
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.o = ofFloat;
        ofFloat.setDuration(500L);
        this.o.addUpdateListener(new w1.a(this));
        if (Build.VERSION.SDK_INT >= 21) {
            this.f1795u = obtainStyledAttributes.getDimension(0, -1.0f);
        }
        TypedValue peekValue = obtainStyledAttributes.peekValue(7);
        if (peekValue == null || (i4 = peekValue.data) != -1) {
            A(obtainStyledAttributes.getDimensionPixelSize(7, -1));
        } else {
            A(i4);
        }
        boolean z3 = obtainStyledAttributes.getBoolean(6, false);
        if (this.v != z3) {
            this.v = z3;
            if (!z3 && this.f1798y == 5) {
                B(4);
            }
            H();
        }
        this.f1787k = obtainStyledAttributes.getBoolean(10, false);
        boolean z4 = obtainStyledAttributes.getBoolean(4, true);
        if (this.f1780b != z4) {
            this.f1780b = z4;
            if (this.G != null) {
                s();
            }
            C((this.f1780b && this.f1798y == 6) ? 3 : this.f1798y);
            H();
        }
        this.f1796w = obtainStyledAttributes.getBoolean(9, false);
        this.f1797x = obtainStyledAttributes.getBoolean(2, true);
        this.f1779a = obtainStyledAttributes.getInt(8, 0);
        float f4 = obtainStyledAttributes.getFloat(5, 0.5f);
        if (f4 <= 0.0f || f4 >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.f1794s = f4;
        if (this.G != null) {
            this.f1793r = (int) ((1.0f - f4) * this.F);
        }
        TypedValue peekValue2 = obtainStyledAttributes.peekValue(3);
        z((peekValue2 == null || peekValue2.type != 16) ? obtainStyledAttributes.getDimensionPixelOffset(3, 0) : peekValue2.data);
        obtainStyledAttributes.recycle();
        this.c = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static View w(View view) {
        WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
        if (Build.VERSION.SDK_INT >= 21 ? view.isNestedScrollingEnabled() : view instanceof g ? ((g) view).isNestedScrollingEnabled() : false) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View w3 = w(viewGroup.getChildAt(i4));
            if (w3 != null) {
                return w3;
            }
        }
        return null;
    }

    public final void A(int i4) {
        boolean z3 = false;
        if (i4 == -1) {
            if (!this.f1782e) {
                this.f1782e = true;
                z3 = true;
            }
        } else if (this.f1782e || this.f1781d != i4) {
            this.f1782e = false;
            this.f1781d = Math.max(0, i4);
            z3 = true;
        }
        if (z3) {
            K();
        }
    }

    public final void B(int i4) {
        if (i4 == this.f1798y) {
            return;
        }
        if (this.G != null) {
            E(i4);
            return;
        }
        if (i4 == 4 || i4 == 3 || i4 == 6 || (this.v && i4 == 5)) {
            this.f1798y = i4;
        }
    }

    public final void C(int i4) {
        if (this.f1798y == i4) {
            return;
        }
        this.f1798y = i4;
        WeakReference<V> weakReference = this.G;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        int i5 = 0;
        if (i4 == 3) {
            J(true);
        } else if (i4 == 6 || i4 == 5 || i4 == 4) {
            J(false);
        }
        I(i4);
        while (true) {
            ArrayList<c> arrayList = this.I;
            if (i5 >= arrayList.size()) {
                H();
                return;
            } else {
                arrayList.get(i5).b();
                i5++;
            }
        }
    }

    public final void D(View view, int i4) {
        int i5;
        int i6;
        if (i4 == 4) {
            i5 = this.t;
        } else if (i4 == 6) {
            i5 = this.f1793r;
            if (this.f1780b && i5 <= (i6 = this.f1792q)) {
                i5 = i6;
                i4 = 3;
            }
        } else if (i4 == 3) {
            i5 = x();
        } else {
            if (!this.v || i4 != 5) {
                throw new IllegalArgumentException("Illegal state argument: " + i4);
            }
            i5 = this.F;
        }
        G(view, i4, i5, false);
    }

    public final void E(int i4) {
        V v = this.G.get();
        if (v == null) {
            return;
        }
        ViewParent parent = v.getParent();
        if (parent != null && parent.isLayoutRequested()) {
            WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
            if (v.isAttachedToWindow()) {
                v.post(new a(v, i4));
                return;
            }
        }
        D(v, i4);
    }

    public final boolean F(View view, float f4) {
        if (this.f1796w) {
            return true;
        }
        if (view.getTop() < this.t) {
            return false;
        }
        return Math.abs(((f4 * 0.1f) + ((float) view.getTop())) - ((float) this.t)) / ((float) t()) > 0.5f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        if (r7 != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0010, code lost:
    
        if (r0.q(r5.getLeft(), r7) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x002f, code lost:
    
        r2 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void G(android.view.View r5, int r6, int r7, boolean r8) {
        /*
            r4 = this;
            m0.c r0 = r4.f1799z
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L30
            if (r8 == 0) goto L13
            int r8 = r5.getLeft()
            boolean r7 = r0.q(r8, r7)
            if (r7 == 0) goto L30
            goto L2f
        L13:
            int r8 = r5.getLeft()
            r0.f2984r = r5
            r3 = -1
            r0.c = r3
            boolean r7 = r0.i(r8, r7, r2, r2)
            if (r7 != 0) goto L2d
            int r8 = r0.f2970a
            if (r8 != 0) goto L2d
            android.view.View r8 = r0.f2984r
            if (r8 == 0) goto L2d
            r8 = 0
            r0.f2984r = r8
        L2d:
            if (r7 == 0) goto L30
        L2f:
            r2 = 1
        L30:
            if (r2 == 0) goto L56
            r7 = 2
            r4.C(r7)
            r4.I(r6)
            com.google.android.material.bottomsheet.BottomSheetBehavior<V>$e r7 = r4.f1790n
            if (r7 != 0) goto L44
            com.google.android.material.bottomsheet.BottomSheetBehavior$e r7 = new com.google.android.material.bottomsheet.BottomSheetBehavior$e
            r7.<init>(r5, r6)
            r4.f1790n = r7
        L44:
            com.google.android.material.bottomsheet.BottomSheetBehavior<V>$e r7 = r4.f1790n
            boolean r8 = r7.f1807d
            r7.f1808e = r6
            if (r8 != 0) goto L59
            java.util.WeakHashMap<android.view.View, java.lang.String> r6 = g0.s.f2530a
            r5.postOnAnimation(r7)
            com.google.android.material.bottomsheet.BottomSheetBehavior<V>$e r5 = r4.f1790n
            r5.f1807d = r1
            goto L59
        L56:
            r4.C(r6)
        L59:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.G(android.view.View, int, int, boolean):void");
    }

    public final void H() {
        V v;
        int i4;
        d.a aVar;
        WeakReference<V> weakReference = this.G;
        if (weakReference == null || (v = weakReference.get()) == null) {
            return;
        }
        g0.s.m(v, 524288);
        g0.s.m(v, 262144);
        g0.s.m(v, 1048576);
        int i5 = this.O;
        if (i5 != -1) {
            g0.s.m(v, i5);
        }
        if (this.f1798y != 6) {
            String string = v.getResources().getString(2131755042);
            w1.c cVar = new w1.c(this, 6);
            ArrayList e4 = g0.s.e(v);
            int i6 = 0;
            int i7 = -1;
            while (true) {
                int[] iArr = g0.s.f2534f;
                if (i6 >= iArr.length || i7 != -1) {
                    break;
                }
                int i8 = iArr[i6];
                boolean z3 = true;
                for (int i9 = 0; i9 < e4.size(); i9++) {
                    z3 &= ((d.a) e4.get(i9)).a() != i8;
                }
                if (z3) {
                    i7 = i8;
                }
                i6++;
            }
            if (i7 != -1) {
                d.a aVar2 = new d.a(null, i7, string, cVar, null);
                if (Build.VERSION.SDK_INT >= 21) {
                    View.AccessibilityDelegate c4 = g0.s.c(v);
                    g0.a aVar3 = c4 == null ? null : c4 instanceof a.C0040a ? ((a.C0040a) c4).f2476a : new g0.a(c4);
                    if (aVar3 == null) {
                        aVar3 = new g0.a();
                    }
                    g0.s.r(v, aVar3);
                    g0.s.n(v, aVar2.a());
                    g0.s.e(v).add(aVar2);
                    g0.s.i(v, 0);
                }
            }
            this.O = i7;
        }
        if (this.v && this.f1798y != 5) {
            y(v, d.a.f2578j, 5);
        }
        int i10 = this.f1798y;
        if (i10 == 3) {
            i4 = this.f1780b ? 4 : 6;
            aVar = d.a.f2577i;
        } else {
            if (i10 != 4) {
                if (i10 != 6) {
                    return;
                }
                y(v, d.a.f2577i, 4);
                y(v, d.a.f2576h, 3);
                return;
            }
            i4 = this.f1780b ? 3 : 6;
            aVar = d.a.f2576h;
        }
        y(v, aVar, i4);
    }

    public final void I(int i4) {
        ValueAnimator valueAnimator;
        if (i4 == 2) {
            return;
        }
        boolean z3 = i4 == 3;
        if (this.f1789m != z3) {
            this.f1789m = z3;
            if (this.f1785i == null || (valueAnimator = this.o) == null) {
                return;
            }
            if (valueAnimator.isRunning()) {
                this.o.reverse();
                return;
            }
            float f4 = z3 ? 0.0f : 1.0f;
            this.o.setFloatValues(1.0f - f4, f4);
            this.o.start();
        }
    }

    public final void J(boolean z3) {
        WeakReference<V> weakReference = this.G;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = weakReference.get().getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z3) {
                if (this.N != null) {
                    return;
                } else {
                    this.N = new HashMap(childCount);
                }
            }
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = coordinatorLayout.getChildAt(i4);
                if (childAt != this.G.get() && z3) {
                    this.N.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                }
            }
            if (z3) {
                return;
            }
            this.N = null;
        }
    }

    public final void K() {
        V v;
        if (this.G != null) {
            s();
            if (this.f1798y != 4 || (v = this.G.get()) == null) {
                return;
            }
            v.requestLayout();
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void c(CoordinatorLayout.f fVar) {
        this.G = null;
        this.f1799z = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void f() {
        this.G = null;
        this.f1799z = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean g(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        m0.c cVar;
        if (!v.isShown() || !this.f1797x) {
            this.A = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.K = -1;
            VelocityTracker velocityTracker = this.J;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.J = null;
            }
        }
        if (this.J == null) {
            this.J = VelocityTracker.obtain();
        }
        this.J.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x3 = (int) motionEvent.getX();
            this.L = (int) motionEvent.getY();
            if (this.f1798y != 2) {
                WeakReference<View> weakReference = this.H;
                View view = weakReference != null ? weakReference.get() : null;
                if (view != null && coordinatorLayout.l(view, x3, this.L)) {
                    this.K = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.M = true;
                }
            }
            this.A = this.K == -1 && !coordinatorLayout.l(v, x3, this.L);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.M = false;
            this.K = -1;
            if (this.A) {
                this.A = false;
                return false;
            }
        }
        if (!this.A && (cVar = this.f1799z) != null && cVar.r(motionEvent)) {
            return true;
        }
        WeakReference<View> weakReference2 = this.H;
        View view2 = weakReference2 != null ? weakReference2.get() : null;
        return (actionMasked != 2 || view2 == null || this.A || this.f1798y == 1 || coordinatorLayout.l(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.f1799z == null || Math.abs(((float) this.L) - motionEvent.getY()) <= ((float) this.f1799z.f2971b)) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean h(CoordinatorLayout coordinatorLayout, V v, int i4) {
        int i5;
        f fVar;
        WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
        if (coordinatorLayout.getFitsSystemWindows() && !v.getFitsSystemWindows()) {
            v.setFitsSystemWindows(true);
        }
        if (this.G == null) {
            this.f1783f = coordinatorLayout.getResources().getDimensionPixelSize(2131099761);
            if (Build.VERSION.SDK_INT >= 29 && !this.f1787k && !this.f1782e) {
                o.a(v, new w1.b(this));
            }
            this.G = new WeakReference<>(v);
            if (this.f1784h && (fVar = this.f1785i) != null) {
                v.setBackground(fVar);
            }
            f fVar2 = this.f1785i;
            if (fVar2 != null) {
                float f4 = this.f1795u;
                if (f4 == -1.0f) {
                    f4 = g0.s.f(v);
                }
                fVar2.i(f4);
                boolean z3 = this.f1798y == 3;
                this.f1789m = z3;
                f fVar3 = this.f1785i;
                float f5 = z3 ? 0.0f : 1.0f;
                f.b bVar = fVar3.c;
                if (bVar.f3109j != f5) {
                    bVar.f3109j = f5;
                    fVar3.g = true;
                    fVar3.invalidateSelf();
                }
            }
            H();
            if (v.getImportantForAccessibility() == 0) {
                v.setImportantForAccessibility(1);
            }
        }
        if (this.f1799z == null) {
            this.f1799z = new m0.c(coordinatorLayout.getContext(), coordinatorLayout, this.P);
        }
        int top = v.getTop();
        coordinatorLayout.q(v, i4);
        this.E = coordinatorLayout.getWidth();
        this.F = coordinatorLayout.getHeight();
        int height = v.getHeight();
        this.D = height;
        this.f1792q = Math.max(0, this.F - height);
        this.f1793r = (int) ((1.0f - this.f1794s) * this.F);
        s();
        int i6 = this.f1798y;
        if (i6 == 3) {
            i5 = x();
        } else if (i6 == 6) {
            i5 = this.f1793r;
        } else if (this.v && i6 == 5) {
            i5 = this.F;
        } else {
            if (i6 != 4) {
                if (i6 == 1 || i6 == 2) {
                    g0.s.k(v, top - v.getTop());
                }
                this.H = new WeakReference<>(w(v));
                return true;
            }
            i5 = this.t;
        }
        g0.s.k(v, i5);
        this.H = new WeakReference<>(w(v));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean j(View view) {
        WeakReference<View> weakReference = this.H;
        return (weakReference == null || view != weakReference.get() || this.f1798y == 3) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void k(CoordinatorLayout coordinatorLayout, V v, View view, int i4, int i5, int[] iArr, int i6) {
        int i7;
        if (i6 == 1) {
            return;
        }
        WeakReference<View> weakReference = this.H;
        if (view != (weakReference != null ? weakReference.get() : null)) {
            return;
        }
        int top = v.getTop();
        int i8 = top - i5;
        if (i5 > 0) {
            if (i8 < x()) {
                int x3 = top - x();
                iArr[1] = x3;
                g0.s.k(v, -x3);
                i7 = 3;
                C(i7);
            } else {
                if (!this.f1797x) {
                    return;
                }
                iArr[1] = i5;
                g0.s.k(v, -i5);
                C(1);
            }
        } else if (i5 < 0 && !view.canScrollVertically(-1)) {
            int i9 = this.t;
            if (i8 > i9 && !this.v) {
                int i10 = top - i9;
                iArr[1] = i10;
                g0.s.k(v, -i10);
                i7 = 4;
                C(i7);
            } else {
                if (!this.f1797x) {
                    return;
                }
                iArr[1] = i5;
                g0.s.k(v, -i5);
                C(1);
            }
        }
        v(v.getTop());
        this.B = i5;
        this.C = true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void l(CoordinatorLayout coordinatorLayout, View view, int i4, int i5, int i6, int[] iArr) {
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void n(View view, Parcelable parcelable) {
        d dVar = (d) parcelable;
        int i4 = this.f1779a;
        if (i4 != 0) {
            if (i4 == -1 || (i4 & 1) == 1) {
                this.f1781d = dVar.f1804f;
            }
            if (i4 == -1 || (i4 & 2) == 2) {
                this.f1780b = dVar.g;
            }
            if (i4 == -1 || (i4 & 4) == 4) {
                this.v = dVar.f1805h;
            }
            if (i4 == -1 || (i4 & 8) == 8) {
                this.f1796w = dVar.f1806i;
            }
        }
        int i5 = dVar.f1803e;
        if (i5 == 1 || i5 == 2) {
            this.f1798y = 4;
        } else {
            this.f1798y = i5;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final Parcelable o(View view) {
        return new d(View.BaseSavedState.EMPTY_STATE, this);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean p(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i4, int i5) {
        this.B = 0;
        this.C = false;
        return (i4 & 2) != 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002e, code lost:
    
        if (r2 > r4) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0083, code lost:
    
        r2 = r1.f1791p;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0070, code lost:
    
        if (java.lang.Math.abs(r2 - r1.f1792q) < java.lang.Math.abs(r2 - r1.t)) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0081, code lost:
    
        if (r2 < java.lang.Math.abs(r2 - r1.t)) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0093, code lost:
    
        if (java.lang.Math.abs(r2 - r4) < java.lang.Math.abs(r2 - r1.t)) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ae, code lost:
    
        if (java.lang.Math.abs(r2 - r1.f1793r) < java.lang.Math.abs(r2 - r1.t)) goto L50;
     */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void q(androidx.coordinatorlayout.widget.CoordinatorLayout r2, V r3, android.view.View r4, int r5) {
        /*
            r1 = this;
            int r2 = r3.getTop()
            int r5 = r1.x()
            r0 = 3
            if (r2 != r5) goto Lf
            r1.C(r0)
            return
        Lf:
            java.lang.ref.WeakReference<android.view.View> r2 = r1.H
            if (r2 == 0) goto Lbe
            java.lang.Object r2 = r2.get()
            if (r4 != r2) goto Lbe
            boolean r2 = r1.C
            if (r2 != 0) goto L1f
            goto Lbe
        L1f:
            int r2 = r1.B
            if (r2 <= 0) goto L32
            boolean r2 = r1.f1780b
            if (r2 == 0) goto L28
            goto L72
        L28:
            int r2 = r3.getTop()
            int r4 = r1.f1793r
            if (r2 <= r4) goto L83
            goto Lb2
        L32:
            boolean r2 = r1.v
            if (r2 == 0) goto L55
            android.view.VelocityTracker r2 = r1.J
            if (r2 != 0) goto L3c
            r2 = 0
            goto L4b
        L3c:
            r4 = 1000(0x3e8, float:1.401E-42)
            float r5 = r1.c
            r2.computeCurrentVelocity(r4, r5)
            android.view.VelocityTracker r2 = r1.J
            int r4 = r1.K
            float r2 = r2.getYVelocity(r4)
        L4b:
            boolean r2 = r1.F(r3, r2)
            if (r2 == 0) goto L55
            int r2 = r1.F
            r0 = 5
            goto Lb8
        L55:
            int r2 = r1.B
            if (r2 != 0) goto L96
            int r2 = r3.getTop()
            boolean r4 = r1.f1780b
            if (r4 == 0) goto L75
            int r4 = r1.f1792q
            int r4 = r2 - r4
            int r4 = java.lang.Math.abs(r4)
            int r5 = r1.t
            int r2 = r2 - r5
            int r2 = java.lang.Math.abs(r2)
            if (r4 >= r2) goto Lb5
        L72:
            int r2 = r1.f1792q
            goto Lb8
        L75:
            int r4 = r1.f1793r
            if (r2 >= r4) goto L86
            int r4 = r1.t
            int r4 = r2 - r4
            int r4 = java.lang.Math.abs(r4)
            if (r2 >= r4) goto Lb0
        L83:
            int r2 = r1.f1791p
            goto Lb8
        L86:
            int r4 = r2 - r4
            int r4 = java.lang.Math.abs(r4)
            int r5 = r1.t
            int r2 = r2 - r5
            int r2 = java.lang.Math.abs(r2)
            if (r4 >= r2) goto Lb5
            goto Lb0
        L96:
            boolean r2 = r1.f1780b
            if (r2 == 0) goto L9b
            goto Lb5
        L9b:
            int r2 = r3.getTop()
            int r4 = r1.f1793r
            int r4 = r2 - r4
            int r4 = java.lang.Math.abs(r4)
            int r5 = r1.t
            int r2 = r2 - r5
            int r2 = java.lang.Math.abs(r2)
            if (r4 >= r2) goto Lb5
        Lb0:
            int r4 = r1.f1793r
        Lb2:
            r0 = 6
            r2 = r4
            goto Lb8
        Lb5:
            int r2 = r1.t
            r0 = 4
        Lb8:
            r4 = 0
            r1.G(r3, r0, r2, r4)
            r1.C = r4
        Lbe:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.q(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View, int):void");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean r(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        if (!v.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f1798y == 1 && actionMasked == 0) {
            return true;
        }
        m0.c cVar = this.f1799z;
        if (cVar != null) {
            cVar.k(motionEvent);
        }
        if (actionMasked == 0) {
            this.K = -1;
            VelocityTracker velocityTracker = this.J;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.J = null;
            }
        }
        if (this.J == null) {
            this.J = VelocityTracker.obtain();
        }
        this.J.addMovement(motionEvent);
        if (this.f1799z != null && actionMasked == 2 && !this.A) {
            float abs = Math.abs(this.L - motionEvent.getY());
            m0.c cVar2 = this.f1799z;
            if (abs > cVar2.f2971b) {
                cVar2.b(v, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.A;
    }

    public final void s() {
        int t = t();
        if (this.f1780b) {
            this.t = Math.max(this.F - t, this.f1792q);
        } else {
            this.t = this.F - t;
        }
    }

    public final int t() {
        int i4;
        return this.f1782e ? Math.min(Math.max(this.f1783f, this.F - ((this.E * 9) / 16)), this.D) : (this.f1787k || (i4 = this.f1786j) <= 0) ? this.f1781d : Math.max(this.f1781d, i4 + this.g);
    }

    public final void u(Context context, AttributeSet attributeSet, boolean z3, ColorStateList colorStateList) {
        if (this.f1784h) {
            this.f1788l = i.b(context, attributeSet, 2130903136, 2131821136).a();
            f fVar = new f(this.f1788l);
            this.f1785i = fVar;
            fVar.h(context);
            if (z3 && colorStateList != null) {
                this.f1785i.j(colorStateList);
                return;
            }
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
            this.f1785i.setTint(typedValue.data);
        }
    }

    public final void v(int i4) {
        if (this.G.get() != null) {
            ArrayList<c> arrayList = this.I;
            if (arrayList.isEmpty()) {
                return;
            }
            if (i4 <= this.t) {
                x();
            }
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                arrayList.get(i5).a();
            }
        }
    }

    public final int x() {
        return this.f1780b ? this.f1792q : this.f1791p;
    }

    public final void y(V v, d.a aVar, int i4) {
        g0.s.o(v, aVar, new w1.c(this, i4));
    }

    public final void z(int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException("offset must be greater than or equal to 0");
        }
        this.f1791p = i4;
    }
}
