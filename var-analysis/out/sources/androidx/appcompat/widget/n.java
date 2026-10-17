package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ImageView;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class n extends ImageView implements g0.r, j0.k {
    public final e c;

    /* renamed from: d, reason: collision with root package name */
    public final m f548d;

    public n(Context context) {
        this(context, null, 0);
    }

    public n(Context context, AttributeSet attributeSet, int i4) {
        super(x0.a(context), attributeSet, i4);
        v0.a(this, getContext());
        e eVar = new e(this);
        this.c = eVar;
        eVar.d(attributeSet, i4);
        m mVar = new m(this);
        this.f548d = mVar;
        mVar.b(attributeSet, i4);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        e eVar = this.c;
        if (eVar != null) {
            eVar.a();
        }
        m mVar = this.f548d;
        if (mVar != null) {
            mVar.a();
        }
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

    @Override // j0.k
    public ColorStateList getSupportImageTintList() {
        y0 y0Var;
        m mVar = this.f548d;
        if (mVar == null || (y0Var = mVar.f547b) == null) {
            return null;
        }
        return y0Var.f639a;
    }

    @Override // j0.k
    public PorterDuff.Mode getSupportImageTintMode() {
        y0 y0Var;
        m mVar = this.f548d;
        if (mVar == null || (y0Var = mVar.f547b) == null) {
            return null;
        }
        return y0Var.f640b;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return (Build.VERSION.SDK_INT < 21 || !(this.f548d.f546a.getBackground() instanceof RippleDrawable)) && super.hasOverlappingRendering();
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

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        m mVar = this.f548d;
        if (mVar != null) {
            mVar.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        m mVar = this.f548d;
        if (mVar != null) {
            mVar.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i4) {
        Drawable drawable;
        m mVar = this.f548d;
        if (mVar != null) {
            ImageView imageView = mVar.f546a;
            if (i4 != 0) {
                drawable = e.a.c(imageView.getContext(), i4);
                if (drawable != null) {
                    i0.b(drawable);
                }
            } else {
                drawable = null;
            }
            imageView.setImageDrawable(drawable);
            mVar.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        m mVar = this.f548d;
        if (mVar != null) {
            mVar.a();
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

    @Override // j0.k
    public void setSupportImageTintList(ColorStateList colorStateList) {
        m mVar = this.f548d;
        if (mVar != null) {
            if (mVar.f547b == null) {
                mVar.f547b = new y0();
            }
            y0 y0Var = mVar.f547b;
            y0Var.f639a = colorStateList;
            y0Var.f641d = true;
            mVar.a();
        }
    }

    @Override // j0.k
    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        m mVar = this.f548d;
        if (mVar != null) {
            if (mVar.f547b == null) {
                mVar.f547b = new y0();
            }
            y0 y0Var = mVar.f547b;
            y0Var.f640b = mode;
            y0Var.c = true;
            mVar.a();
        }
    }
}
