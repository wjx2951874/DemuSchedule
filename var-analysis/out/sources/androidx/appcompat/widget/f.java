package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class f extends Button implements g0.r, j0.b, j0.j {
    public final e c;

    /* renamed from: d, reason: collision with root package name */
    public final a0 f488d;

    public f(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 2130903158);
    }

    public f(Context context, AttributeSet attributeSet, int i4) {
        super(x0.a(context), attributeSet, i4);
        v0.a(this, getContext());
        e eVar = new e(this);
        this.c = eVar;
        eVar.d(attributeSet, i4);
        a0 a0Var = new a0(this);
        this.f488d = a0Var;
        a0Var.d(attributeSet, i4);
        a0Var.b();
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        e eVar = this.c;
        if (eVar != null) {
            eVar.a();
        }
        a0 a0Var = this.f488d;
        if (a0Var != null) {
            a0Var.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (j0.b.f2801a) {
            return super.getAutoSizeMaxTextSize();
        }
        a0 a0Var = this.f488d;
        if (a0Var != null) {
            return Math.round(a0Var.f419i.f464e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (j0.b.f2801a) {
            return super.getAutoSizeMinTextSize();
        }
        a0 a0Var = this.f488d;
        if (a0Var != null) {
            return Math.round(a0Var.f419i.f463d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (j0.b.f2801a) {
            return super.getAutoSizeStepGranularity();
        }
        a0 a0Var = this.f488d;
        if (a0Var != null) {
            return Math.round(a0Var.f419i.c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (j0.b.f2801a) {
            return super.getAutoSizeTextAvailableSizes();
        }
        a0 a0Var = this.f488d;
        return a0Var != null ? a0Var.f419i.f465f : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (j0.b.f2801a) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        a0 a0Var = this.f488d;
        if (a0Var != null) {
            return a0Var.f419i.f461a;
        }
        return 0;
    }

    @Override // g0.r
    public ColorStateList getSupportBackgroundTintList() {
        e eVar = this.c;
        if (eVar != null) {
            return eVar.b();
        }
        return null;
    }

    @Override // g0.r
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        e eVar = this.c;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        y0 y0Var = this.f488d.f418h;
        if (y0Var != null) {
            return y0Var.f639a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        y0 y0Var = this.f488d.f418h;
        if (y0Var != null) {
            return y0Var.f640b;
        }
        return null;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z3, int i4, int i5, int i6, int i7) {
        super.onLayout(z3, i4, i5, i6, i7);
        a0 a0Var = this.f488d;
        if (a0Var == null || j0.b.f2801a) {
            return;
        }
        a0Var.f419i.a();
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
        super.onTextChanged(charSequence, i4, i5, i6);
        a0 a0Var = this.f488d;
        if (a0Var == null || j0.b.f2801a) {
            return;
        }
        d0 d0Var = a0Var.f419i;
        if (d0Var.i() && d0Var.f461a != 0) {
            d0Var.a();
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i4, int i5, int i6, int i7) {
        if (j0.b.f2801a) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i4, i5, i6, i7);
            return;
        }
        a0 a0Var = this.f488d;
        if (a0Var != null) {
            a0Var.g(i4, i5, i6, i7);
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i4) {
        if (j0.b.f2801a) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i4);
            return;
        }
        a0 a0Var = this.f488d;
        if (a0Var != null) {
            a0Var.h(iArr, i4);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i4) {
        if (j0.b.f2801a) {
            super.setAutoSizeTextTypeWithDefaults(i4);
            return;
        }
        a0 a0Var = this.f488d;
        if (a0Var != null) {
            a0Var.i(i4);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        e eVar = this.c;
        if (eVar != null) {
            eVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i4) {
        super.setBackgroundResource(i4);
        e eVar = this.c;
        if (eVar != null) {
            eVar.f(i4);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(j0.g.f(callback, this));
    }

    public void setSupportAllCaps(boolean z3) {
        a0 a0Var = this.f488d;
        if (a0Var != null) {
            a0Var.f413a.setAllCaps(z3);
        }
    }

    @Override // g0.r
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        e eVar = this.c;
        if (eVar != null) {
            eVar.h(colorStateList);
        }
    }

    @Override // g0.r
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        e eVar = this.c;
        if (eVar != null) {
            eVar.i(mode);
        }
    }

    @Override // j0.j
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        a0 a0Var = this.f488d;
        if (a0Var.f418h == null) {
            a0Var.f418h = new y0();
        }
        y0 y0Var = a0Var.f418h;
        y0Var.f639a = colorStateList;
        y0Var.f641d = colorStateList != null;
        a0Var.f414b = y0Var;
        a0Var.c = y0Var;
        a0Var.f415d = y0Var;
        a0Var.f416e = y0Var;
        a0Var.f417f = y0Var;
        a0Var.g = y0Var;
        a0Var.b();
    }

    @Override // j0.j
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        a0 a0Var = this.f488d;
        if (a0Var.f418h == null) {
            a0Var.f418h = new y0();
        }
        y0 y0Var = a0Var.f418h;
        y0Var.f640b = mode;
        y0Var.c = mode != null;
        a0Var.f414b = y0Var;
        a0Var.c = y0Var;
        a0Var.f415d = y0Var;
        a0Var.f416e = y0Var;
        a0Var.f417f = y0Var;
        a0Var.g = y0Var;
        a0Var.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i4) {
        super.setTextAppearance(context, i4);
        a0 a0Var = this.f488d;
        if (a0Var != null) {
            a0Var.e(context, i4);
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i4, float f4) {
        boolean z3 = j0.b.f2801a;
        if (z3) {
            super.setTextSize(i4, f4);
            return;
        }
        a0 a0Var = this.f488d;
        if (a0Var == null || z3) {
            return;
        }
        d0 d0Var = a0Var.f419i;
        if (d0Var.i() && d0Var.f461a != 0) {
            return;
        }
        d0Var.f(i4, f4);
    }
}
