package m;

import android.content.res.ColorStateList;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class a extends FrameLayout {

    /* renamed from: e, reason: collision with root package name */
    public static final e f2952e;
    public boolean c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f2953d;

    static {
        f2952e = Build.VERSION.SDK_INT >= 21 ? new c() : new b();
        f2952e.l();
    }

    public ColorStateList getCardBackgroundColor() {
        return f2952e.m();
    }

    public float getCardElevation() {
        return f2952e.j();
    }

    public int getContentPaddingBottom() {
        throw null;
    }

    public int getContentPaddingLeft() {
        throw null;
    }

    public int getContentPaddingRight() {
        throw null;
    }

    public int getContentPaddingTop() {
        throw null;
    }

    public float getMaxCardElevation() {
        return f2952e.b();
    }

    public boolean getPreventCornerOverlap() {
        return this.f2953d;
    }

    public float getRadius() {
        return f2952e.g();
    }

    public boolean getUseCompatPadding() {
        return this.c;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i4, int i5) {
        if (!(f2952e instanceof c)) {
            int mode = View.MeasureSpec.getMode(i4);
            if (mode == Integer.MIN_VALUE || mode == 1073741824) {
                i4 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(r0.c()), View.MeasureSpec.getSize(i4)), mode);
            }
            int mode2 = View.MeasureSpec.getMode(i5);
            if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
                i5 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(r0.a()), View.MeasureSpec.getSize(i5)), mode2);
            }
        }
        super.onMeasure(i4, i5);
    }

    public void setCardBackgroundColor(int i4) {
        f2952e.k(ColorStateList.valueOf(i4));
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        f2952e.k(colorStateList);
    }

    public void setCardElevation(float f4) {
        f2952e.e(f4);
    }

    public void setMaxCardElevation(float f4) {
        f2952e.i(f4);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i4) {
        super.setMinimumHeight(i4);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i4) {
        super.setMinimumWidth(i4);
    }

    @Override // android.view.View
    public final void setPadding(int i4, int i5, int i6, int i7) {
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i4, int i5, int i6, int i7) {
    }

    public void setPreventCornerOverlap(boolean z3) {
        if (z3 != this.f2953d) {
            this.f2953d = z3;
            f2952e.f();
        }
    }

    public void setRadius(float f4) {
        f2952e.h(f4);
    }

    public void setUseCompatPadding(boolean z3) {
        if (this.c != z3) {
            this.c = z3;
            f2952e.d();
        }
    }
}
