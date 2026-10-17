package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class v extends q {

    /* renamed from: d, reason: collision with root package name */
    public final SeekBar f613d;

    /* renamed from: e, reason: collision with root package name */
    public Drawable f614e;

    /* renamed from: f, reason: collision with root package name */
    public ColorStateList f615f;
    public PorterDuff.Mode g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f616h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f617i;

    public v(SeekBar seekBar) {
        super(seekBar);
        this.f615f = null;
        this.g = null;
        this.f616h = false;
        this.f617i = false;
        this.f613d = seekBar;
    }

    @Override // androidx.appcompat.widget.q
    public final void a(AttributeSet attributeSet, int i4) {
        super.a(attributeSet, 2130903732);
        SeekBar seekBar = this.f613d;
        Context context = seekBar.getContext();
        int[] iArr = androidx.navigation.s.o;
        a1 m4 = a1.m(context, attributeSet, iArr, 2130903732);
        g0.s.q(seekBar, seekBar.getContext(), iArr, attributeSet, m4.f428b, 2130903732);
        Drawable f4 = m4.f(0);
        if (f4 != null) {
            seekBar.setThumb(f4);
        }
        Drawable e4 = m4.e(1);
        Drawable drawable = this.f614e;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.f614e = e4;
        if (e4 != null) {
            e4.setCallback(seekBar);
            a0.c.f(e4, seekBar.getLayoutDirection());
            if (e4.isStateful()) {
                e4.setState(seekBar.getDrawableState());
            }
            c();
        }
        seekBar.invalidate();
        if (m4.l(3)) {
            this.g = i0.d(m4.h(3, -1), this.g);
            this.f617i = true;
        }
        if (m4.l(2)) {
            this.f615f = m4.b(2);
            this.f616h = true;
        }
        m4.n();
        c();
    }

    public final void c() {
        Drawable drawable = this.f614e;
        if (drawable != null) {
            if (this.f616h || this.f617i) {
                Drawable j4 = a0.c.j(drawable.mutate());
                this.f614e = j4;
                if (this.f616h) {
                    a0.c.h(j4, this.f615f);
                }
                if (this.f617i) {
                    a0.c.i(this.f614e, this.g);
                }
                if (this.f614e.isStateful()) {
                    this.f614e.setState(this.f613d.getDrawableState());
                }
            }
        }
    }

    public final void d(Canvas canvas) {
        if (this.f614e != null) {
            int max = this.f613d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f614e.getIntrinsicWidth();
                int intrinsicHeight = this.f614e.getIntrinsicHeight();
                int i4 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i5 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f614e.setBounds(-i4, -i5, i4, i5);
                float width = ((r0.getWidth() - r0.getPaddingLeft()) - r0.getPaddingRight()) / max;
                int save = canvas.save();
                canvas.translate(r0.getPaddingLeft(), r0.getHeight() / 2);
                for (int i6 = 0; i6 <= max; i6++) {
                    this.f614e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(save);
            }
        }
    }
}
