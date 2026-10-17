package l2;

import a0.e;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import n2.f;
import n2.i;
import n2.m;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a extends Drawable implements m, e {
    public C0052a c;

    /* renamed from: l2.a$a, reason: collision with other inner class name */
    public static final class C0052a extends Drawable.ConstantState {

        /* renamed from: a, reason: collision with root package name */
        public final f f2930a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f2931b;

        public C0052a(C0052a c0052a) {
            this.f2930a = (f) c0052a.f2930a.c.newDrawable();
            this.f2931b = c0052a.f2931b;
        }

        public C0052a(f fVar) {
            this.f2930a = fVar;
            this.f2931b = false;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            return new a(new C0052a(this));
        }
    }

    public a(C0052a c0052a) {
        this.c = c0052a;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        C0052a c0052a = this.c;
        if (c0052a.f2931b) {
            c0052a.f2930a.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.c;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return this.c.f2930a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        this.c = new C0052a(this.c);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.c.f2930a.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean onStateChange = super.onStateChange(iArr);
        if (this.c.f2930a.setState(iArr)) {
            onStateChange = true;
        }
        boolean c = b.c(iArr);
        C0052a c0052a = this.c;
        if (c0052a.f2931b == c) {
            return onStateChange;
        }
        c0052a.f2931b = c;
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i4) {
        this.c.f2930a.setAlpha(i4);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.c.f2930a.setColorFilter(colorFilter);
    }

    @Override // n2.m
    public final void setShapeAppearanceModel(i iVar) {
        this.c.f2930a.setShapeAppearanceModel(iVar);
    }

    @Override // android.graphics.drawable.Drawable, a0.e
    public final void setTint(int i4) {
        this.c.f2930a.setTint(i4);
    }

    @Override // android.graphics.drawable.Drawable, a0.e
    public final void setTintList(ColorStateList colorStateList) {
        this.c.f2930a.setTintList(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable, a0.e
    public final void setTintMode(PorterDuff.Mode mode) {
        this.c.f2930a.setTintMode(mode);
    }
}
