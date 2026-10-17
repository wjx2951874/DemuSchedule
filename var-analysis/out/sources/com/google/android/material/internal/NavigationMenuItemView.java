package com.google.android.material.internal;

import a0.c;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.h;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.appcompat.widget.e1;
import g0.s;
import h0.d;
import i2.f;
import j0.g;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class NavigationMenuItemView extends f implements k.a {
    public static final int[] H = {R.attr.state_checked};
    public final CheckedTextView A;
    public FrameLayout B;
    public h C;
    public ColorStateList D;
    public boolean E;
    public Drawable F;
    public final a G;

    /* renamed from: x, reason: collision with root package name */
    public int f2006x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f2007y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f2008z;

    public class a extends g0.a {
        public a() {
        }

        @Override // g0.a
        public final void d(View view, d dVar) {
            View.AccessibilityDelegate accessibilityDelegate = this.f2474a;
            AccessibilityNodeInfo accessibilityNodeInfo = dVar.f2572a;
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.setCheckable(NavigationMenuItemView.this.f2008z);
        }
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, 0);
        a aVar = new a();
        this.G = aVar;
        setOrientation(0);
        LayoutInflater.from(context).inflate(2131427377, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(2131099771));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(2131230889);
        this.A = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        s.r(checkedTextView, aVar);
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.B == null) {
                this.B = (FrameLayout) ((ViewStub) findViewById(2131230888)).inflate();
            }
            this.B.removeAllViews();
            this.B.addView(view);
        }
    }

    @Override // androidx.appcompat.view.menu.k.a
    public final void b(h hVar) {
        LinearLayoutCompat.a aVar;
        int i4;
        StateListDrawable stateListDrawable;
        this.C = hVar;
        int i5 = hVar.f211a;
        if (i5 > 0) {
            setId(i5);
        }
        setVisibility(hVar.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            TypedValue typedValue = new TypedValue();
            if (getContext().getTheme().resolveAttribute(2130903227, typedValue, true)) {
                stateListDrawable = new StateListDrawable();
                stateListDrawable.addState(H, new ColorDrawable(typedValue.data));
                stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
            } else {
                stateListDrawable = null;
            }
            WeakHashMap<View, String> weakHashMap = s.f2530a;
            setBackground(stateListDrawable);
        }
        setCheckable(hVar.isCheckable());
        setChecked(hVar.isChecked());
        setEnabled(hVar.isEnabled());
        setTitle(hVar.f214e);
        setIcon(hVar.getIcon());
        setActionView(hVar.getActionView());
        setContentDescription(hVar.f224q);
        e1.a(hVar.f225r, this);
        h hVar2 = this.C;
        boolean z3 = hVar2.f214e == null && hVar2.getIcon() == null && this.C.getActionView() != null;
        CheckedTextView checkedTextView = this.A;
        if (z3) {
            checkedTextView.setVisibility(8);
            FrameLayout frameLayout = this.B;
            if (frameLayout == null) {
                return;
            }
            aVar = (LinearLayoutCompat.a) frameLayout.getLayoutParams();
            i4 = -1;
        } else {
            checkedTextView.setVisibility(0);
            FrameLayout frameLayout2 = this.B;
            if (frameLayout2 == null) {
                return;
            }
            aVar = (LinearLayoutCompat.a) frameLayout2.getLayoutParams();
            i4 = -2;
        }
        ((LinearLayout.LayoutParams) aVar).width = i4;
        this.B.setLayoutParams(aVar);
    }

    @Override // androidx.appcompat.view.menu.k.a
    public h getItemData() {
        return this.C;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i4) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i4 + 1);
        h hVar = this.C;
        if (hVar != null && hVar.isCheckable() && this.C.isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, H);
        }
        return onCreateDrawableState;
    }

    public void setCheckable(boolean z3) {
        refreshDrawableState();
        if (this.f2008z != z3) {
            this.f2008z = z3;
            this.G.h(this.A, 2048);
        }
    }

    public void setChecked(boolean z3) {
        refreshDrawableState();
        this.A.setChecked(z3);
    }

    public void setHorizontalPadding(int i4) {
        setPadding(i4, 0, i4, 0);
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.E) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = c.j(drawable).mutate();
                c.h(drawable, this.D);
            }
            int i4 = this.f2006x;
            drawable.setBounds(0, 0, i4, i4);
        } else if (this.f2007y) {
            if (this.F == null) {
                Resources resources = getResources();
                Drawable drawable2 = Build.VERSION.SDK_INT >= 21 ? resources.getDrawable(2131165328, getContext().getTheme()) : resources.getDrawable(2131165328);
                this.F = drawable2;
                if (drawable2 != null) {
                    int i5 = this.f2006x;
                    drawable2.setBounds(0, 0, i5, i5);
                }
            }
            drawable = this.F;
        }
        this.A.setCompoundDrawablesRelative(drawable, null, null, null);
    }

    public void setIconPadding(int i4) {
        this.A.setCompoundDrawablePadding(i4);
    }

    public void setIconSize(int i4) {
        this.f2006x = i4;
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.D = colorStateList;
        this.E = colorStateList != null;
        h hVar = this.C;
        if (hVar != null) {
            setIcon(hVar.getIcon());
        }
    }

    public void setMaxLines(int i4) {
        this.A.setMaxLines(i4);
    }

    public void setNeedsEmptyIcon(boolean z3) {
        this.f2007y = z3;
    }

    public void setTextAppearance(int i4) {
        g.e(this.A, i4);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.A.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.A.setText(charSequence);
    }
}
