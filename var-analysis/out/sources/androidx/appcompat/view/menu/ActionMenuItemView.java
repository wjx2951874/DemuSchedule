package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.c;
import androidx.appcompat.widget.c0;
import androidx.appcompat.widget.e1;
import androidx.appcompat.widget.l0;
import androidx.navigation.s;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class ActionMenuItemView extends c0 implements k.a, View.OnClickListener, ActionMenuView.a {

    /* renamed from: h, reason: collision with root package name */
    public h f123h;

    /* renamed from: i, reason: collision with root package name */
    public CharSequence f124i;

    /* renamed from: j, reason: collision with root package name */
    public Drawable f125j;

    /* renamed from: k, reason: collision with root package name */
    public f.b f126k;

    /* renamed from: l, reason: collision with root package name */
    public a f127l;

    /* renamed from: m, reason: collision with root package name */
    public b f128m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f129n;
    public boolean o;

    /* renamed from: p, reason: collision with root package name */
    public final int f130p;

    /* renamed from: q, reason: collision with root package name */
    public int f131q;

    /* renamed from: r, reason: collision with root package name */
    public final int f132r;

    public class a extends l0 {
        public a() {
            super(ActionMenuItemView.this);
        }

        @Override // androidx.appcompat.widget.l0
        public final j.f b() {
            c.a aVar;
            b bVar = ActionMenuItemView.this.f128m;
            if (bVar == null || (aVar = androidx.appcompat.widget.c.this.f441w) == null) {
                return null;
            }
            return aVar.a();
        }

        @Override // androidx.appcompat.widget.l0
        public final boolean c() {
            j.f b4;
            ActionMenuItemView actionMenuItemView = ActionMenuItemView.this;
            f.b bVar = actionMenuItemView.f126k;
            return bVar != null && bVar.a(actionMenuItemView.f123h) && (b4 = b()) != null && b4.b();
        }
    }

    public static abstract class b {
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Resources resources = context.getResources();
        this.f129n = e();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.f1210k, 0, 0);
        this.f130p = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        obtainStyledAttributes.recycle();
        this.f132r = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f131q = -1;
        setSaveEnabled(false);
    }

    @Override // androidx.appcompat.widget.ActionMenuView.a
    public final boolean a() {
        return d();
    }

    @Override // androidx.appcompat.view.menu.k.a
    public final void b(h hVar) {
        this.f123h = hVar;
        setIcon(hVar.getIcon());
        setTitle(hVar.getTitleCondensed());
        setId(hVar.f211a);
        setVisibility(hVar.isVisible() ? 0 : 8);
        setEnabled(hVar.isEnabled());
        if (hVar.hasSubMenu() && this.f127l == null) {
            this.f127l = new a();
        }
    }

    @Override // androidx.appcompat.widget.ActionMenuView.a
    public final boolean c() {
        return d() && this.f123h.getIcon() == null;
    }

    public final boolean d() {
        return !TextUtils.isEmpty(getText());
    }

    public final boolean e() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i4 = configuration.screenWidthDp;
        return i4 >= 480 || (i4 >= 640 && configuration.screenHeightDp >= 480) || configuration.orientation == 2;
    }

    public final void f() {
        boolean z3 = true;
        boolean z4 = !TextUtils.isEmpty(this.f124i);
        if (this.f125j != null) {
            if (!((this.f123h.f230y & 4) == 4) || (!this.f129n && !this.o)) {
                z3 = false;
            }
        }
        boolean z5 = z4 & z3;
        setText(z5 ? this.f124i : null);
        CharSequence charSequence = this.f123h.f224q;
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = z5 ? null : this.f123h.f214e;
        }
        setContentDescription(charSequence);
        CharSequence charSequence2 = this.f123h.f225r;
        if (TextUtils.isEmpty(charSequence2)) {
            e1.a(z5 ? null : this.f123h.f214e, this);
        } else {
            e1.a(charSequence2, this);
        }
    }

    @Override // androidx.appcompat.view.menu.k.a
    public h getItemData() {
        return this.f123h;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        f.b bVar = this.f126k;
        if (bVar != null) {
            bVar.a(this.f123h);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f129n = e();
        f();
    }

    @Override // androidx.appcompat.widget.c0, android.widget.TextView, android.view.View
    public final void onMeasure(int i4, int i5) {
        int i6;
        boolean d4 = d();
        if (d4 && (i6 = this.f131q) >= 0) {
            super.setPadding(i6, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i4, i5);
        int mode = View.MeasureSpec.getMode(i4);
        int size = View.MeasureSpec.getSize(i4);
        int measuredWidth = getMeasuredWidth();
        int i7 = this.f130p;
        int min = mode == Integer.MIN_VALUE ? Math.min(size, i7) : i7;
        if (mode != 1073741824 && i7 > 0 && measuredWidth < min) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), i5);
        }
        if (d4 || this.f125j == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f125j.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (this.f123h.hasSubMenu() && (aVar = this.f127l) != null && aVar.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCheckable(boolean z3) {
    }

    public void setChecked(boolean z3) {
    }

    public void setExpandedFormat(boolean z3) {
        if (this.o != z3) {
            this.o = z3;
            h hVar = this.f123h;
            if (hVar != null) {
                f fVar = hVar.f222n;
                fVar.f198k = true;
                fVar.p(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f125j = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i4 = this.f132r;
            if (intrinsicWidth > i4) {
                intrinsicHeight = (int) (intrinsicHeight * (i4 / intrinsicWidth));
                intrinsicWidth = i4;
            }
            if (intrinsicHeight > i4) {
                intrinsicWidth = (int) (intrinsicWidth * (i4 / intrinsicHeight));
            } else {
                i4 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i4);
        }
        setCompoundDrawables(drawable, null, null, null);
        f();
    }

    public void setItemInvoker(f.b bVar) {
        this.f126k = bVar;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i4, int i5, int i6, int i7) {
        this.f131q = i4;
        super.setPadding(i4, i5, i6, i7);
    }

    public void setPopupCallback(b bVar) {
        this.f128m = bVar;
    }

    public void setTitle(CharSequence charSequence) {
        this.f124i = charSequence;
        f();
    }
}
