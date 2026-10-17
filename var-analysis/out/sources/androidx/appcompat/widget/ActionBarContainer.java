package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class ActionBarContainer extends FrameLayout {
    public boolean c;

    /* renamed from: d, reason: collision with root package name */
    public t0 f260d;

    /* renamed from: e, reason: collision with root package name */
    public View f261e;

    /* renamed from: f, reason: collision with root package name */
    public View f262f;
    public Drawable g;

    /* renamed from: h, reason: collision with root package name */
    public Drawable f263h;

    /* renamed from: i, reason: collision with root package name */
    public Drawable f264i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f265j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f266k;

    /* renamed from: l, reason: collision with root package name */
    public final int f267l;

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b bVar = new b(this);
        WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
        setBackground(bVar);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.navigation.s.f1206i);
        boolean z3 = false;
        this.g = obtainStyledAttributes.getDrawable(0);
        this.f263h = obtainStyledAttributes.getDrawable(2);
        this.f267l = obtainStyledAttributes.getDimensionPixelSize(13, -1);
        if (getId() == 2131231150) {
            this.f265j = true;
            this.f264i = obtainStyledAttributes.getDrawable(1);
        }
        obtainStyledAttributes.recycle();
        if (!this.f265j ? !(this.g != null || this.f263h != null) : this.f264i == null) {
            z3 = true;
        }
        setWillNotDraw(z3);
    }

    public static int a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.g;
        if (drawable != null && drawable.isStateful()) {
            this.g.setState(getDrawableState());
        }
        Drawable drawable2 = this.f263h;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f263h.setState(getDrawableState());
        }
        Drawable drawable3 = this.f264i;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f264i.setState(getDrawableState());
    }

    public View getTabContainer() {
        return this.f260d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.g;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f263h;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f264i;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f261e = findViewById(2131230768);
        this.f262f = findViewById(2131230776);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.c || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i4, int i5, int i6, int i7) {
        Drawable drawable;
        Drawable drawable2;
        int left;
        int top;
        int right;
        View view;
        super.onLayout(z3, i4, i5, i6, i7);
        t0 t0Var = this.f260d;
        boolean z4 = true;
        boolean z5 = false;
        boolean z6 = (t0Var == null || t0Var.getVisibility() == 8) ? false : true;
        if (t0Var != null && t0Var.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) t0Var.getLayoutParams();
            int measuredHeight2 = measuredHeight - t0Var.getMeasuredHeight();
            int i8 = layoutParams.bottomMargin;
            t0Var.layout(i4, measuredHeight2 - i8, i6, measuredHeight - i8);
        }
        if (this.f265j) {
            Drawable drawable3 = this.f264i;
            if (drawable3 != null) {
                drawable3.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z4 = false;
            }
        } else {
            if (this.g != null) {
                if (this.f261e.getVisibility() == 0) {
                    drawable2 = this.g;
                    left = this.f261e.getLeft();
                    top = this.f261e.getTop();
                    right = this.f261e.getRight();
                    view = this.f261e;
                } else {
                    View view2 = this.f262f;
                    if (view2 == null || view2.getVisibility() != 0) {
                        this.g.setBounds(0, 0, 0, 0);
                        z5 = true;
                    } else {
                        drawable2 = this.g;
                        left = this.f262f.getLeft();
                        top = this.f262f.getTop();
                        right = this.f262f.getRight();
                        view = this.f262f;
                    }
                }
                drawable2.setBounds(left, top, right, view.getBottom());
                z5 = true;
            }
            this.f266k = z6;
            if (!z6 || (drawable = this.f263h) == null) {
                z4 = z5;
            } else {
                drawable.setBounds(t0Var.getLeft(), t0Var.getTop(), t0Var.getRight(), t0Var.getBottom());
            }
        }
        if (z4) {
            invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0074  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r7, int r8) {
        /*
            r6 = this;
            android.view.View r0 = r6.f261e
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 != 0) goto L1c
            int r0 = android.view.View.MeasureSpec.getMode(r8)
            if (r0 != r1) goto L1c
            int r0 = r6.f267l
            if (r0 < 0) goto L1c
            int r8 = android.view.View.MeasureSpec.getSize(r8)
            int r8 = java.lang.Math.min(r0, r8)
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r8, r1)
        L1c:
            super.onMeasure(r7, r8)
            android.view.View r7 = r6.f261e
            if (r7 != 0) goto L24
            return
        L24:
            int r7 = android.view.View.MeasureSpec.getMode(r8)
            androidx.appcompat.widget.t0 r0 = r6.f260d
            if (r0 == 0) goto L89
            int r0 = r0.getVisibility()
            r2 = 8
            if (r0 == r2) goto L89
            r0 = 1073741824(0x40000000, float:2.0)
            if (r7 == r0) goto L89
            android.view.View r0 = r6.f261e
            r3 = 1
            r4 = 0
            if (r0 == 0) goto L4d
            int r5 = r0.getVisibility()
            if (r5 == r2) goto L4d
            int r0 = r0.getMeasuredHeight()
            if (r0 != 0) goto L4b
            goto L4d
        L4b:
            r0 = 0
            goto L4e
        L4d:
            r0 = 1
        L4e:
            if (r0 != 0) goto L53
            android.view.View r0 = r6.f261e
            goto L69
        L53:
            android.view.View r0 = r6.f262f
            if (r0 == 0) goto L65
            int r5 = r0.getVisibility()
            if (r5 == r2) goto L65
            int r0 = r0.getMeasuredHeight()
            if (r0 != 0) goto L64
            goto L65
        L64:
            r3 = 0
        L65:
            if (r3 != 0) goto L6d
            android.view.View r0 = r6.f262f
        L69:
            int r4 = a(r0)
        L6d:
            if (r7 != r1) goto L74
            int r7 = android.view.View.MeasureSpec.getSize(r8)
            goto L77
        L74:
            r7 = 2147483647(0x7fffffff, float:NaN)
        L77:
            int r8 = r6.getMeasuredWidth()
            androidx.appcompat.widget.t0 r0 = r6.f260d
            int r0 = a(r0)
            int r0 = r0 + r4
            int r7 = java.lang.Math.min(r0, r7)
            r6.setMeasuredDimension(r8, r7)
        L89:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarContainer.onMeasure(int, int):void");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.g;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.g);
        }
        this.g = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f261e;
            if (view != null) {
                this.g.setBounds(view.getLeft(), this.f261e.getTop(), this.f261e.getRight(), this.f261e.getBottom());
            }
        }
        boolean z3 = true;
        if (!this.f265j ? this.g != null || this.f263h != null : this.f264i != null) {
            z3 = false;
        }
        setWillNotDraw(z3);
        invalidate();
        if (Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f264i;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f264i);
        }
        this.f264i = drawable;
        boolean z3 = this.f265j;
        boolean z4 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (z3 && (drawable2 = this.f264i) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!z3 ? !(this.g != null || this.f263h != null) : this.f264i == null) {
            z4 = true;
        }
        setWillNotDraw(z4);
        invalidate();
        if (Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f263h;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f263h);
        }
        this.f263h = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f266k && (drawable2 = this.f263h) != null) {
                drawable2.setBounds(this.f260d.getLeft(), this.f260d.getTop(), this.f260d.getRight(), this.f260d.getBottom());
            }
        }
        setWillNotDraw(!this.f265j ? !(this.g == null && this.f263h == null) : this.f264i != null);
        invalidate();
        if (Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    public void setTabContainer(t0 t0Var) {
        t0 t0Var2 = this.f260d;
        if (t0Var2 != null) {
            removeView(t0Var2);
        }
        this.f260d = t0Var;
        if (t0Var != null) {
            addView(t0Var);
            ViewGroup.LayoutParams layoutParams = t0Var.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            t0Var.setAllowCollapse(false);
        }
    }

    public void setTransitioning(boolean z3) {
        this.c = z3;
        setDescendantFocusability(z3 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i4) {
        super.setVisibility(i4);
        boolean z3 = i4 == 0;
        Drawable drawable = this.g;
        if (drawable != null) {
            drawable.setVisible(z3, false);
        }
        Drawable drawable2 = this.f263h;
        if (drawable2 != null) {
            drawable2.setVisible(z3, false);
        }
        Drawable drawable3 = this.f264i;
        if (drawable3 != null) {
            drawable3.setVisible(z3, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i4) {
        if (i4 != 0) {
            return super.startActionModeForChild(view, callback, i4);
        }
        return null;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        Drawable drawable2 = this.g;
        boolean z3 = this.f265j;
        return (drawable == drawable2 && !z3) || (drawable == this.f263h && this.f266k) || ((drawable == this.f264i && z3) || super.verifyDrawable(drawable));
    }
}
