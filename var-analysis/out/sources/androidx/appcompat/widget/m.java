package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ImageView;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final ImageView f546a;

    /* renamed from: b, reason: collision with root package name */
    public y0 f547b;
    public y0 c;

    public m(ImageView imageView) {
        this.f546a = imageView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        PorterDuff.Mode supportImageTintMode;
        ImageView imageView = this.f546a;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            i0.b(drawable);
        }
        if (drawable != null) {
            int i4 = Build.VERSION.SDK_INT;
            boolean z3 = true;
            if (i4 <= 21 && i4 == 21) {
                if (this.c == null) {
                    this.c = new y0();
                }
                y0 y0Var = this.c;
                y0Var.f639a = null;
                y0Var.f641d = false;
                y0Var.f640b = null;
                y0Var.c = false;
                ColorStateList imageTintList = i4 >= 21 ? imageView.getImageTintList() : imageView instanceof j0.k ? ((j0.k) imageView).getSupportImageTintList() : null;
                if (imageTintList != null) {
                    y0Var.f641d = true;
                    y0Var.f639a = imageTintList;
                }
                if (i4 >= 21) {
                    supportImageTintMode = imageView.getImageTintMode();
                } else {
                    supportImageTintMode = imageView instanceof j0.k ? ((j0.k) imageView).getSupportImageTintMode() : null;
                }
                if (supportImageTintMode != null) {
                    y0Var.c = true;
                    y0Var.f640b = supportImageTintMode;
                }
                if (y0Var.f641d || y0Var.c) {
                    j.e(drawable, y0Var, imageView.getDrawableState());
                } else {
                    z3 = false;
                }
                if (z3) {
                    return;
                }
            }
            y0 y0Var2 = this.f547b;
            if (y0Var2 != null) {
                j.e(drawable, y0Var2, imageView.getDrawableState());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(AttributeSet attributeSet, int i4) {
        Drawable drawable;
        ColorStateList imageTintList;
        Drawable drawable2;
        ColorStateList imageTintList2;
        int i5;
        ImageView imageView = this.f546a;
        Context context = imageView.getContext();
        int[] iArr = androidx.navigation.s.f1216n;
        a1 m4 = a1.m(context, attributeSet, iArr, i4);
        g0.s.q(imageView, imageView.getContext(), iArr, attributeSet, m4.f428b, i4);
        try {
            Drawable drawable3 = imageView.getDrawable();
            if (drawable3 == null && (i5 = m4.i(1, -1)) != -1 && (drawable3 = e.a.c(imageView.getContext(), i5)) != null) {
                imageView.setImageDrawable(drawable3);
            }
            if (drawable3 != null) {
                i0.b(drawable3);
            }
            if (m4.l(2)) {
                ColorStateList b4 = m4.b(2);
                int i6 = Build.VERSION.SDK_INT;
                if (i6 >= 21) {
                    imageView.setImageTintList(b4);
                    if (i6 == 21 && (drawable2 = imageView.getDrawable()) != null) {
                        imageTintList2 = imageView.getImageTintList();
                        if (imageTintList2 != null) {
                            if (drawable2.isStateful()) {
                                drawable2.setState(imageView.getDrawableState());
                            }
                            imageView.setImageDrawable(drawable2);
                        }
                    }
                } else if (imageView instanceof j0.k) {
                    ((j0.k) imageView).setSupportImageTintList(b4);
                }
            }
            if (m4.l(3)) {
                PorterDuff.Mode d4 = i0.d(m4.h(3, -1), null);
                int i7 = Build.VERSION.SDK_INT;
                if (i7 >= 21) {
                    imageView.setImageTintMode(d4);
                    if (i7 == 21 && (drawable = imageView.getDrawable()) != null) {
                        imageTintList = imageView.getImageTintList();
                        if (imageTintList != null) {
                            if (drawable.isStateful()) {
                                drawable.setState(imageView.getDrawableState());
                            }
                            imageView.setImageDrawable(drawable);
                        }
                    }
                } else if (imageView instanceof j0.k) {
                    ((j0.k) imageView).setSupportImageTintMode(d4);
                }
            }
        } finally {
            m4.n();
        }
    }
}
