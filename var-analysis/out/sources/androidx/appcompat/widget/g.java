package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckBox;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class g extends CheckBox implements j0.i, g0.r {
    public final i c;

    /* renamed from: d, reason: collision with root package name */
    public final e f499d;

    /* renamed from: e, reason: collision with root package name */
    public final a0 f500e;

    public g(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 2130903171);
    }

    public g(Context context, AttributeSet attributeSet, int i4) {
        super(x0.a(context), attributeSet, i4);
        v0.a(this, getContext());
        i iVar = new i(this);
        this.c = iVar;
        iVar.b(attributeSet, i4);
        e eVar = new e(this);
        this.f499d = eVar;
        eVar.d(attributeSet, i4);
        a0 a0Var = new a0(this);
        this.f500e = a0Var;
        a0Var.d(attributeSet, i4);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        e eVar = this.f499d;
        if (eVar != null) {
            eVar.a();
        }
        a0 a0Var = this.f500e;
        if (a0Var != null) {
            a0Var.b();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        i iVar = this.c;
        if (iVar != null) {
            iVar.getClass();
        }
        return compoundPaddingLeft;
    }

    @Override // g0.r
    public ColorStateList getSupportBackgroundTintList() {
        e eVar = this.f499d;
        if (eVar != null) {
            return eVar.b();
        }
        return null;
    }

    @Override // g0.r
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        e eVar = this.f499d;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    @Override // j0.i
    public ColorStateList getSupportButtonTintList() {
        i iVar = this.c;
        if (iVar != null) {
            return iVar.f509b;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        i iVar = this.c;
        if (iVar != null) {
            return iVar.c;
        }
        return null;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        e eVar = this.f499d;
        if (eVar != null) {
            eVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i4) {
        super.setBackgroundResource(i4);
        e eVar = this.f499d;
        if (eVar != null) {
            eVar.f(i4);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i4) {
        setButtonDrawable(e.a.c(getContext(), i4));
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        i iVar = this.c;
        if (iVar != null) {
            if (iVar.f512f) {
                iVar.f512f = false;
            } else {
                iVar.f512f = true;
                iVar.a();
            }
        }
    }

    @Override // g0.r
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        e eVar = this.f499d;
        if (eVar != null) {
            eVar.h(colorStateList);
        }
    }

    @Override // g0.r
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        e eVar = this.f499d;
        if (eVar != null) {
            eVar.i(mode);
        }
    }

    @Override // j0.i
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        i iVar = this.c;
        if (iVar != null) {
            iVar.f509b = colorStateList;
            iVar.f510d = true;
            iVar.a();
        }
    }

    @Override // j0.i
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        i iVar = this.c;
        if (iVar != null) {
            iVar.c = mode;
            iVar.f511e = true;
            iVar.a();
        }
    }
}
