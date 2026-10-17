package androidx.fragment.app;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class t extends FrameLayout {
    public ArrayList<View> c;

    /* renamed from: d, reason: collision with root package name */
    public ArrayList<View> f1017d;

    /* renamed from: e, reason: collision with root package name */
    public View.OnApplyWindowInsetsListener f1018e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f1019f;

    public t(Context context) {
        super(context);
        this.f1019f = true;
    }

    public t(Context context, AttributeSet attributeSet, z zVar) {
        super(context, attributeSet);
        View view;
        this.f1019f = true;
        String classAttribute = attributeSet.getClassAttribute();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.navigation.s.U);
        classAttribute = classAttribute == null ? obtainStyledAttributes.getString(0) : classAttribute;
        String string = obtainStyledAttributes.getString(1);
        obtainStyledAttributes.recycle();
        int id = getId();
        n D = zVar.D(id);
        if (classAttribute != null && D == null) {
            if (id <= 0) {
                throw new IllegalStateException(u0.g("FragmentContainerView must have an android:id to add Fragment ", classAttribute, string != null ? " with tag ".concat(string) : ""));
            }
            v G = zVar.G();
            context.getClassLoader();
            n a4 = G.a(classAttribute);
            a4.z(context, attributeSet, null);
            a aVar = new a(zVar);
            aVar.f919p = true;
            a4.F = this;
            aVar.e(getId(), a4, string, 1);
            if (aVar.g) {
                throw new IllegalStateException("This transaction is already being added to the back stack");
            }
            aVar.f912h = false;
            aVar.f852q.z(aVar, true);
        }
        Iterator it = zVar.c.e().iterator();
        while (it.hasNext()) {
            f0 f0Var = (f0) it.next();
            n nVar = f0Var.c;
            if (nVar.f978y == getId() && (view = nVar.G) != null && view.getParent() == null) {
                nVar.F = this;
                f0Var.b();
            }
        }
    }

    public final void a(View view) {
        ArrayList<View> arrayList = this.f1017d;
        if (arrayList == null || !arrayList.contains(view)) {
            return;
        }
        if (this.c == null) {
            this.c = new ArrayList<>();
        }
        this.c.add(view);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i4, ViewGroup.LayoutParams layoutParams) {
        Object tag = view.getTag(2131230937);
        if ((tag instanceof n ? (n) tag : null) != null) {
            super.addView(view, i4, layoutParams);
            return;
        }
        throw new IllegalStateException("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.");
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i4, ViewGroup.LayoutParams layoutParams, boolean z3) {
        Object tag = view.getTag(2131230937);
        if ((tag instanceof n ? (n) tag : null) != null) {
            return super.addViewInLayout(view, i4, layoutParams, z3);
        }
        throw new IllegalStateException("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        g0.c0 c0Var;
        WindowInsets f4;
        WindowInsets onApplyWindowInsets;
        boolean equals;
        WindowInsets f5;
        WindowInsets dispatchApplyWindowInsets;
        boolean equals2;
        WindowInsets onApplyWindowInsets2;
        g0.c0 g = g0.c0.g(null, windowInsets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.f1018e;
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsets2 = onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets);
            c0Var = g0.c0.g(null, onApplyWindowInsets2);
        } else {
            WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
            if (Build.VERSION.SDK_INT >= 21 && (f4 = g.f()) != null) {
                onApplyWindowInsets = onApplyWindowInsets(f4);
                equals = onApplyWindowInsets.equals(f4);
                if (!equals) {
                    g = g0.c0.g(this, onApplyWindowInsets);
                }
            }
            c0Var = g;
        }
        if (!c0Var.f2487a.m()) {
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = getChildAt(i4);
                WeakHashMap<View, String> weakHashMap2 = g0.s.f2530a;
                if (Build.VERSION.SDK_INT >= 21 && (f5 = c0Var.f()) != null) {
                    dispatchApplyWindowInsets = childAt.dispatchApplyWindowInsets(f5);
                    equals2 = dispatchApplyWindowInsets.equals(f5);
                    if (!equals2) {
                        g0.c0.g(childAt, dispatchApplyWindowInsets);
                    }
                }
            }
        }
        return windowInsets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.f1019f && this.c != null) {
            for (int i4 = 0; i4 < this.c.size(); i4++) {
                super.drawChild(canvas, this.c.get(i4), getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j4) {
        ArrayList<View> arrayList;
        if (!this.f1019f || (arrayList = this.c) == null || arrayList.size() <= 0 || !this.c.contains(view)) {
            return super.drawChild(canvas, view, j4);
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final void endViewTransition(View view) {
        ArrayList<View> arrayList = this.f1017d;
        if (arrayList != null) {
            arrayList.remove(view);
            ArrayList<View> arrayList2 = this.c;
            if (arrayList2 != null && arrayList2.remove(view)) {
                this.f1019f = true;
            }
        }
        super.endViewTransition(view);
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        return windowInsets;
    }

    @Override // android.view.ViewGroup
    public final void removeAllViewsInLayout() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            a(getChildAt(childCount));
        }
        super.removeAllViewsInLayout();
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z3) {
        if (z3) {
            a(view);
        }
        super.removeDetachedView(view, z3);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        a(view);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i4) {
        a(getChildAt(i4));
        super.removeViewAt(i4);
    }

    @Override // android.view.ViewGroup
    public final void removeViewInLayout(View view) {
        a(view);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViews(int i4, int i5) {
        for (int i6 = i4; i6 < i4 + i5; i6++) {
            a(getChildAt(i6));
        }
        super.removeViews(i4, i5);
    }

    @Override // android.view.ViewGroup
    public final void removeViewsInLayout(int i4, int i5) {
        for (int i6 = i4; i6 < i4 + i5; i6++) {
            a(getChildAt(i6));
        }
        super.removeViewsInLayout(i4, i5);
    }

    public void setDrawDisappearingViewsLast(boolean z3) {
        this.f1019f = z3;
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    @Override // android.view.View
    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        this.f1018e = onApplyWindowInsetsListener;
    }

    @Override // android.view.ViewGroup
    public final void startViewTransition(View view) {
        if (view.getParent() == this) {
            if (this.f1017d == null) {
                this.f1017d = new ArrayList<>();
            }
            this.f1017d.add(view);
        }
        super.startViewTransition(view);
    }
}
