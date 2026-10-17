package androidx.appcompat.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import d.j;
import g0.c0;
import g0.s;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

@SuppressLint({"UnknownNullness"})
/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements g0, g0.k, g0.i, g0.j {
    public static final int[] H = {2130903044, R.attr.windowContentOverlay};
    public d A;
    public OverScroller B;
    public ViewPropertyAnimator C;
    public final a D;
    public final b E;
    public final c F;
    public final g0.l G;
    public int c;

    /* renamed from: d, reason: collision with root package name */
    public int f277d;

    /* renamed from: e, reason: collision with root package name */
    public ContentFrameLayout f278e;

    /* renamed from: f, reason: collision with root package name */
    public ActionBarContainer f279f;
    public h0 g;

    /* renamed from: h, reason: collision with root package name */
    public Drawable f280h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f281i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f282j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f283k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f284l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f285m;

    /* renamed from: n, reason: collision with root package name */
    public int f286n;
    public int o;

    /* renamed from: p, reason: collision with root package name */
    public final Rect f287p;

    /* renamed from: q, reason: collision with root package name */
    public final Rect f288q;

    /* renamed from: r, reason: collision with root package name */
    public final Rect f289r;

    /* renamed from: s, reason: collision with root package name */
    public final Rect f290s;
    public final Rect t;

    /* renamed from: u, reason: collision with root package name */
    public final Rect f291u;
    public final Rect v;

    /* renamed from: w, reason: collision with root package name */
    public g0.c0 f292w;

    /* renamed from: x, reason: collision with root package name */
    public g0.c0 f293x;

    /* renamed from: y, reason: collision with root package name */
    public g0.c0 f294y;

    /* renamed from: z, reason: collision with root package name */
    public g0.c0 f295z;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.C = null;
            actionBarOverlayLayout.f285m = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.C = null;
            actionBarOverlayLayout.f285m = false;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.q();
            actionBarOverlayLayout.C = actionBarOverlayLayout.f279f.animate().translationY(0.0f).setListener(actionBarOverlayLayout.D);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.q();
            actionBarOverlayLayout.C = actionBarOverlayLayout.f279f.animate().translationY(-actionBarOverlayLayout.f279f.getHeight()).setListener(actionBarOverlayLayout.D);
        }
    }

    public interface d {
    }

    public static class e extends ViewGroup.MarginLayoutParams {
        public e() {
            super(-1, -1);
        }

        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f277d = 0;
        this.f287p = new Rect();
        this.f288q = new Rect();
        this.f289r = new Rect();
        this.f290s = new Rect();
        this.t = new Rect();
        this.f291u = new Rect();
        this.v = new Rect();
        g0.c0 c0Var = g0.c0.f2486b;
        this.f292w = c0Var;
        this.f293x = c0Var;
        this.f294y = c0Var;
        this.f295z = c0Var;
        this.D = new a();
        this.E = new b();
        this.F = new c();
        r(context);
        this.G = new g0.l();
    }

    public static boolean p(FrameLayout frameLayout, Rect rect, boolean z3) {
        boolean z4;
        e eVar = (e) frameLayout.getLayoutParams();
        int i4 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin;
        int i5 = rect.left;
        if (i4 != i5) {
            ((ViewGroup.MarginLayoutParams) eVar).leftMargin = i5;
            z4 = true;
        } else {
            z4 = false;
        }
        int i6 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
        int i7 = rect.top;
        if (i6 != i7) {
            ((ViewGroup.MarginLayoutParams) eVar).topMargin = i7;
            z4 = true;
        }
        int i8 = ((ViewGroup.MarginLayoutParams) eVar).rightMargin;
        int i9 = rect.right;
        if (i8 != i9) {
            ((ViewGroup.MarginLayoutParams) eVar).rightMargin = i9;
            z4 = true;
        }
        if (z3) {
            int i10 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
            int i11 = rect.bottom;
            if (i10 != i11) {
                ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = i11;
                return true;
            }
        }
        return z4;
    }

    @Override // androidx.appcompat.widget.g0
    public final boolean a() {
        s();
        return this.g.a();
    }

    @Override // androidx.appcompat.widget.g0
    public final boolean b() {
        s();
        return this.g.b();
    }

    @Override // g0.i
    public final void c(View view, View view2, int i4, int i5) {
        if (i5 == 0) {
            onNestedScrollAccepted(view, view2, i4);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e;
    }

    @Override // androidx.appcompat.widget.g0
    public final boolean d() {
        s();
        return this.g.d();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i4;
        super.draw(canvas);
        if (this.f280h == null || this.f281i) {
            return;
        }
        if (this.f279f.getVisibility() == 0) {
            i4 = (int) (this.f279f.getTranslationY() + this.f279f.getBottom() + 0.5f);
        } else {
            i4 = 0;
        }
        this.f280h.setBounds(0, i4, getWidth(), this.f280h.getIntrinsicHeight() + i4);
        this.f280h.draw(canvas);
    }

    @Override // androidx.appcompat.widget.g0
    public final boolean e() {
        s();
        return this.g.e();
    }

    @Override // androidx.appcompat.widget.g0
    public final void f(androidx.appcompat.view.menu.f fVar, j.c cVar) {
        s();
        this.g.f(fVar, cVar);
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        if (Build.VERSION.SDK_INT >= 21) {
            return super.fitSystemWindows(rect);
        }
        s();
        boolean p4 = p(this.f279f, rect, false);
        Rect rect2 = this.f290s;
        rect2.set(rect);
        Method method = i1.f516a;
        Rect rect3 = this.f287p;
        if (method != null) {
            try {
                method.invoke(this, rect2, rect3);
            } catch (Exception e4) {
                Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e4);
            }
        }
        Rect rect4 = this.t;
        if (!rect4.equals(rect2)) {
            rect4.set(rect2);
            p4 = true;
        }
        Rect rect5 = this.f288q;
        if (!rect5.equals(rect3)) {
            rect5.set(rect3);
            p4 = true;
        }
        if (p4) {
            requestLayout();
        }
        return true;
    }

    @Override // androidx.appcompat.widget.g0
    public final void g() {
        s();
        this.g.g();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new e();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new e(layoutParams);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f279f;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        g0.l lVar = this.G;
        return lVar.f2526b | lVar.f2525a;
    }

    public CharSequence getTitle() {
        s();
        return this.g.getTitle();
    }

    @Override // androidx.appcompat.widget.g0
    public final boolean h() {
        s();
        return this.g.h();
    }

    @Override // g0.i
    public final void i(View view, int i4) {
        if (i4 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // g0.i
    public final void j(View view, int i4, int i5, int[] iArr, int i6) {
        if (i6 == 0) {
            onNestedPreScroll(view, i4, i5, iArr);
        }
    }

    @Override // androidx.appcompat.widget.g0
    public final void k(int i4) {
        s();
        if (i4 == 2) {
            this.g.r();
        } else if (i4 == 5) {
            this.g.t();
        } else {
            if (i4 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // androidx.appcompat.widget.g0
    public final void l() {
        s();
        this.g.i();
    }

    @Override // g0.j
    public final void m(View view, int i4, int i5, int i6, int i7, int i8, int[] iArr) {
        n(view, i4, i5, i6, i7, i8);
    }

    @Override // g0.i
    public final void n(View view, int i4, int i5, int i6, int i7, int i8) {
        if (i8 == 0) {
            onNestedScroll(view, i4, i5, i6, i7);
        }
    }

    @Override // g0.i
    public final boolean o(View view, View view2, int i4, int i5) {
        return i5 == 0 && onStartNestedScroll(view, view2, i4);
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        s();
        g0.c0 g = g0.c0.g(this, windowInsets);
        boolean p4 = p(this.f279f, new Rect(g.b(), g.d(), g.c(), g.a()), false);
        WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
        int i4 = Build.VERSION.SDK_INT;
        Rect rect = this.f287p;
        if (i4 >= 21) {
            s.c.b(this, g, rect);
        }
        int i5 = rect.left;
        int i6 = rect.top;
        int i7 = rect.right;
        int i8 = rect.bottom;
        c0.k kVar = g.f2487a;
        g0.c0 l4 = kVar.l(i5, i6, i7, i8);
        this.f292w = l4;
        boolean z3 = true;
        if (!this.f293x.equals(l4)) {
            this.f293x = this.f292w;
            p4 = true;
        }
        Rect rect2 = this.f288q;
        if (rect2.equals(rect)) {
            z3 = p4;
        } else {
            rect2.set(rect);
        }
        if (z3) {
            requestLayout();
        }
        return kVar.a().f2487a.c().f2487a.b().f();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        r(getContext());
        g0.s.p(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i4, int i5, int i6, int i7) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i9 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin + paddingLeft;
                int i10 = ((ViewGroup.MarginLayoutParams) eVar).topMargin + paddingTop;
                childAt.layout(i9, i10, measuredWidth + i9, measuredHeight + i10);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i4, int i5) {
        int measuredHeight;
        g0.c0 b4;
        WindowInsets f4;
        WindowInsets dispatchApplyWindowInsets;
        boolean equals;
        s();
        measureChildWithMargins(this.f279f, i4, 0, i5, 0);
        e eVar = (e) this.f279f.getLayoutParams();
        int max = Math.max(0, this.f279f.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
        int max2 = Math.max(0, this.f279f.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
        int combineMeasuredStates = View.combineMeasuredStates(0, this.f279f.getMeasuredState());
        WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
        boolean z3 = (getWindowSystemUiVisibility() & 256) != 0;
        if (z3) {
            measuredHeight = this.c;
            if (this.f283k && this.f279f.getTabContainer() != null) {
                measuredHeight += this.c;
            }
        } else {
            measuredHeight = this.f279f.getVisibility() != 8 ? this.f279f.getMeasuredHeight() : 0;
        }
        Rect rect = this.f287p;
        Rect rect2 = this.f289r;
        rect2.set(rect);
        int i6 = Build.VERSION.SDK_INT;
        Rect rect3 = this.f291u;
        if (i6 >= 21) {
            this.f294y = this.f292w;
        } else {
            rect3.set(this.f290s);
        }
        if (!this.f282j && !z3) {
            rect2.top += measuredHeight;
            rect2.bottom += 0;
            if (i6 >= 21) {
                b4 = this.f294y.f2487a.l(0, measuredHeight, 0, 0);
                this.f294y = b4;
            }
        } else if (i6 >= 21) {
            z.b a4 = z.b.a(this.f294y.b(), this.f294y.d() + measuredHeight, this.f294y.c(), this.f294y.a() + 0);
            g0.c0 c0Var = this.f294y;
            c0.e dVar = i6 >= 30 ? new c0.d(c0Var) : i6 >= 29 ? new c0.c(c0Var) : i6 >= 20 ? new c0.b(c0Var) : new c0.e(c0Var);
            dVar.d(a4);
            b4 = dVar.b();
            this.f294y = b4;
        } else {
            rect3.top += measuredHeight;
            rect3.bottom += 0;
        }
        p(this.f278e, rect2, true);
        if (i6 >= 21 && !this.f295z.equals(this.f294y)) {
            g0.c0 c0Var2 = this.f294y;
            this.f295z = c0Var2;
            ContentFrameLayout contentFrameLayout = this.f278e;
            if (i6 >= 21 && (f4 = c0Var2.f()) != null) {
                dispatchApplyWindowInsets = contentFrameLayout.dispatchApplyWindowInsets(f4);
                equals = dispatchApplyWindowInsets.equals(f4);
                if (!equals) {
                    g0.c0.g(contentFrameLayout, dispatchApplyWindowInsets);
                }
            }
        } else if (i6 < 21) {
            Rect rect4 = this.v;
            if (!rect4.equals(rect3)) {
                rect4.set(rect3);
                this.f278e.a(rect3);
            }
        }
        measureChildWithMargins(this.f278e, i4, 0, i5, 0);
        e eVar2 = (e) this.f278e.getLayoutParams();
        int max3 = Math.max(max, this.f278e.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar2).leftMargin + ((ViewGroup.MarginLayoutParams) eVar2).rightMargin);
        int max4 = Math.max(max2, this.f278e.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar2).topMargin + ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin);
        int combineMeasuredStates2 = View.combineMeasuredStates(combineMeasuredStates, this.f278e.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + max3, getSuggestedMinimumWidth()), i4, combineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + max4, getSuggestedMinimumHeight()), i5, combineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, g0.k
    public final boolean onNestedFling(View view, float f4, float f5, boolean z3) {
        if (!this.f284l || !z3) {
            return false;
        }
        this.B.fling(0, 0, 0, (int) f5, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.B.getFinalY() > this.f279f.getHeight()) {
            q();
            this.F.run();
        } else {
            q();
            this.E.run();
        }
        this.f285m = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, g0.k
    public final boolean onNestedPreFling(View view, float f4, float f5) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, g0.k
    public final void onNestedPreScroll(View view, int i4, int i5, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, g0.k
    public final void onNestedScroll(View view, int i4, int i5, int i6, int i7) {
        int i8 = this.f286n + i5;
        this.f286n = i8;
        setActionBarHideOffset(i8);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, g0.k
    public final void onNestedScrollAccepted(View view, View view2, int i4) {
        d.v vVar;
        i.g gVar;
        this.G.f2525a = i4;
        this.f286n = getActionBarHideOffset();
        q();
        d dVar = this.A;
        if (dVar == null || (gVar = (vVar = (d.v) dVar).t) == null) {
            return;
        }
        gVar.a();
        vVar.t = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, g0.k
    public final boolean onStartNestedScroll(View view, View view2, int i4) {
        if ((i4 & 2) == 0 || this.f279f.getVisibility() != 0) {
            return false;
        }
        return this.f284l;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, g0.k
    public final void onStopNestedScroll(View view) {
        if (!this.f284l || this.f285m) {
            return;
        }
        if (this.f286n <= this.f279f.getHeight()) {
            q();
            postDelayed(this.E, 600L);
        } else {
            q();
            postDelayed(this.F, 600L);
        }
    }

    @Override // android.view.View
    @Deprecated
    public final void onWindowSystemUiVisibilityChanged(int i4) {
        super.onWindowSystemUiVisibilityChanged(i4);
        s();
        int i5 = this.o ^ i4;
        this.o = i4;
        boolean z3 = (i4 & 4) == 0;
        boolean z4 = (i4 & 256) != 0;
        d dVar = this.A;
        if (dVar != null) {
            ((d.v) dVar).f2299p = !z4;
            if (z3 || !z4) {
                d.v vVar = (d.v) dVar;
                if (vVar.f2300q) {
                    vVar.f2300q = false;
                    vVar.g(true);
                }
            } else {
                d.v vVar2 = (d.v) dVar;
                if (!vVar2.f2300q) {
                    vVar2.f2300q = true;
                    vVar2.g(true);
                }
            }
        }
        if ((i5 & 256) == 0 || this.A == null) {
            return;
        }
        g0.s.p(this);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i4) {
        super.onWindowVisibilityChanged(i4);
        this.f277d = i4;
        d dVar = this.A;
        if (dVar != null) {
            ((d.v) dVar).o = i4;
        }
    }

    public final void q() {
        removeCallbacks(this.E);
        removeCallbacks(this.F);
        ViewPropertyAnimator viewPropertyAnimator = this.C;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void r(Context context) {
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(H);
        this.c = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = obtainStyledAttributes.getDrawable(1);
        this.f280h = drawable;
        setWillNotDraw(drawable == null);
        obtainStyledAttributes.recycle();
        this.f281i = context.getApplicationInfo().targetSdkVersion < 19;
        this.B = new OverScroller(context);
    }

    public final void s() {
        h0 wrapper;
        if (this.f278e == null) {
            this.f278e = (ContentFrameLayout) findViewById(2131230769);
            this.f279f = (ActionBarContainer) findViewById(2131230770);
            KeyEvent.Callback findViewById = findViewById(2131230768);
            if (findViewById instanceof h0) {
                wrapper = (h0) findViewById;
            } else {
                if (!(findViewById instanceof Toolbar)) {
                    throw new IllegalStateException("Can't make a decor toolbar out of ".concat(findViewById.getClass().getSimpleName()));
                }
                wrapper = ((Toolbar) findViewById).getWrapper();
            }
            this.g = wrapper;
        }
    }

    public void setActionBarHideOffset(int i4) {
        q();
        this.f279f.setTranslationY(-Math.max(0, Math.min(i4, this.f279f.getHeight())));
    }

    public void setActionBarVisibilityCallback(d dVar) {
        this.A = dVar;
        if (getWindowToken() != null) {
            ((d.v) this.A).o = this.f277d;
            int i4 = this.o;
            if (i4 != 0) {
                onWindowSystemUiVisibilityChanged(i4);
                g0.s.p(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z3) {
        this.f283k = z3;
    }

    public void setHideOnContentScrollEnabled(boolean z3) {
        if (z3 != this.f284l) {
            this.f284l = z3;
            if (z3) {
                return;
            }
            q();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i4) {
        s();
        this.g.setIcon(i4);
    }

    public void setIcon(Drawable drawable) {
        s();
        this.g.setIcon(drawable);
    }

    public void setLogo(int i4) {
        s();
        this.g.n(i4);
    }

    public void setOverlayMode(boolean z3) {
        this.f282j = z3;
        this.f281i = z3 && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    public void setShowingForActionMode(boolean z3) {
    }

    public void setUiOptions(int i4) {
    }

    @Override // androidx.appcompat.widget.g0
    public void setWindowCallback(Window.Callback callback) {
        s();
        this.g.setWindowCallback(callback);
    }

    @Override // androidx.appcompat.widget.g0
    public void setWindowTitle(CharSequence charSequence) {
        s();
        this.g.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
