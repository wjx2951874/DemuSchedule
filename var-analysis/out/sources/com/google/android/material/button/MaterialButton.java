package com.google.android.material.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.appcompat.widget.f;
import androidx.navigation.s;
import i2.n;
import i2.o;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import n2.i;
import n2.m;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class MaterialButton extends f implements Checkable, m {

    /* renamed from: r, reason: collision with root package name */
    public static final int[] f1810r = {R.attr.state_checkable};

    /* renamed from: s, reason: collision with root package name */
    public static final int[] f1811s = {R.attr.state_checked};

    /* renamed from: e, reason: collision with root package name */
    public final x1.a f1812e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedHashSet<a> f1813f;
    public b g;

    /* renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f1814h;

    /* renamed from: i, reason: collision with root package name */
    public ColorStateList f1815i;

    /* renamed from: j, reason: collision with root package name */
    public Drawable f1816j;

    /* renamed from: k, reason: collision with root package name */
    public int f1817k;

    /* renamed from: l, reason: collision with root package name */
    public int f1818l;

    /* renamed from: m, reason: collision with root package name */
    public int f1819m;

    /* renamed from: n, reason: collision with root package name */
    public int f1820n;
    public boolean o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f1821p;

    /* renamed from: q, reason: collision with root package name */
    public int f1822q;

    public interface a {
        void a(MaterialButton materialButton, boolean z3);
    }

    public interface b {
    }

    public static class c extends l0.a {
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* renamed from: e, reason: collision with root package name */
        public boolean f1823e;

        public static class a implements Parcelable.ClassLoaderCreator<c> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new c(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i4) {
                return new c[i4];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final c createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new c(parcel, classLoader);
            }
        }

        public c(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                c.class.getClassLoader();
            }
            this.f1823e = parcel.readInt() == 1;
        }

        public c(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // l0.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i4) {
            parcel.writeParcelable(this.c, i4);
            parcel.writeInt(this.f1823e ? 1 : 0);
        }
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        super(r2.a.a(context, attributeSet, 2130903593, 2131821165), attributeSet, 2130903593);
        this.f1813f = new LinkedHashSet<>();
        this.o = false;
        this.f1821p = false;
        Context context2 = getContext();
        TypedArray d4 = n.d(context2, attributeSet, s.f1207i0, 2130903593, 2131821165, new int[0]);
        this.f1820n = d4.getDimensionPixelSize(12, 0);
        this.f1814h = o.b(d4.getInt(15, -1), PorterDuff.Mode.SRC_IN);
        this.f1815i = k2.c.a(getContext(), d4, 14);
        this.f1816j = k2.c.c(getContext(), d4, 10);
        this.f1822q = d4.getInteger(11, 1);
        this.f1817k = d4.getDimensionPixelSize(13, 0);
        x1.a aVar = new x1.a(this, new i(i.b(context2, attributeSet, 2130903593, 2131821165)));
        this.f1812e = aVar;
        aVar.c = d4.getDimensionPixelOffset(1, 0);
        aVar.f3875d = d4.getDimensionPixelOffset(2, 0);
        aVar.f3876e = d4.getDimensionPixelOffset(3, 0);
        aVar.f3877f = d4.getDimensionPixelOffset(4, 0);
        if (d4.hasValue(8)) {
            int dimensionPixelSize = d4.getDimensionPixelSize(8, -1);
            aVar.g = dimensionPixelSize;
            aVar.c(aVar.f3874b.e(dimensionPixelSize));
            aVar.f3885p = true;
        }
        aVar.f3878h = d4.getDimensionPixelSize(20, 0);
        aVar.f3879i = o.b(d4.getInt(7, -1), PorterDuff.Mode.SRC_IN);
        aVar.f3880j = k2.c.a(getContext(), d4, 6);
        aVar.f3881k = k2.c.a(getContext(), d4, 19);
        aVar.f3882l = k2.c.a(getContext(), d4, 16);
        aVar.f3886q = d4.getBoolean(5, false);
        aVar.f3888s = d4.getDimensionPixelSize(9, 0);
        WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
        int paddingStart = getPaddingStart();
        int paddingTop = getPaddingTop();
        int paddingEnd = getPaddingEnd();
        int paddingBottom = getPaddingBottom();
        if (d4.hasValue(0)) {
            aVar.o = true;
            setSupportBackgroundTintList(aVar.f3880j);
            setSupportBackgroundTintMode(aVar.f3879i);
        } else {
            aVar.e();
        }
        setPaddingRelative(paddingStart + aVar.c, paddingTop + aVar.f3876e, paddingEnd + aVar.f3875d, paddingBottom + aVar.f3877f);
        d4.recycle();
        setCompoundDrawablePadding(this.f1820n);
        c(this.f1816j != null);
    }

    private String getA11yClassName() {
        x1.a aVar = this.f1812e;
        return (aVar != null && aVar.f3886q ? CompoundButton.class : Button.class).getName();
    }

    private int getTextHeight() {
        TextPaint paint = getPaint();
        String charSequence = getText().toString();
        if (getTransformationMethod() != null) {
            charSequence = getTransformationMethod().getTransformation(charSequence, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(charSequence, 0, charSequence.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextWidth() {
        TextPaint paint = getPaint();
        String charSequence = getText().toString();
        if (getTransformationMethod() != null) {
            charSequence = getTransformationMethod().getTransformation(charSequence, this).toString();
        }
        return Math.min((int) paint.measureText(charSequence), getLayout().getEllipsizedWidth());
    }

    public final boolean a() {
        x1.a aVar = this.f1812e;
        return (aVar == null || aVar.o) ? false : true;
    }

    public final void b() {
        int i4 = this.f1822q;
        if (i4 == 1 || i4 == 2) {
            setCompoundDrawablesRelative(this.f1816j, null, null, null);
            return;
        }
        if (i4 == 3 || i4 == 4) {
            setCompoundDrawablesRelative(null, null, this.f1816j, null);
            return;
        }
        if (i4 == 16 || i4 == 32) {
            setCompoundDrawablesRelative(null, this.f1816j, null, null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0080, code lost:
    
        if (r3 != r6.f1816j) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(boolean r7) {
        /*
            r6 = this;
            android.graphics.drawable.Drawable r0 = r6.f1816j
            if (r0 == 0) goto L3d
            android.graphics.drawable.Drawable r0 = a0.c.j(r0)
            android.graphics.drawable.Drawable r0 = r0.mutate()
            r6.f1816j = r0
            android.content.res.ColorStateList r1 = r6.f1815i
            a0.c.h(r0, r1)
            android.graphics.PorterDuff$Mode r0 = r6.f1814h
            if (r0 == 0) goto L1c
            android.graphics.drawable.Drawable r1 = r6.f1816j
            a0.c.i(r1, r0)
        L1c:
            int r0 = r6.f1817k
            if (r0 == 0) goto L21
            goto L27
        L21:
            android.graphics.drawable.Drawable r0 = r6.f1816j
            int r0 = r0.getIntrinsicWidth()
        L27:
            int r1 = r6.f1817k
            if (r1 == 0) goto L2c
            goto L32
        L2c:
            android.graphics.drawable.Drawable r1 = r6.f1816j
            int r1 = r1.getIntrinsicHeight()
        L32:
            android.graphics.drawable.Drawable r2 = r6.f1816j
            int r3 = r6.f1818l
            int r4 = r6.f1819m
            int r0 = r0 + r3
            int r1 = r1 + r4
            r2.setBounds(r3, r4, r0, r1)
        L3d:
            if (r7 == 0) goto L43
            r6.b()
            return
        L43:
            android.graphics.drawable.Drawable[] r7 = r6.getCompoundDrawablesRelative()
            r0 = 0
            r1 = r7[r0]
            r2 = 1
            r3 = r7[r2]
            r4 = 2
            r7 = r7[r4]
            int r5 = r6.f1822q
            if (r5 == r2) goto L59
            if (r5 != r4) goto L57
            goto L59
        L57:
            r4 = 0
            goto L5a
        L59:
            r4 = 1
        L5a:
            if (r4 == 0) goto L60
            android.graphics.drawable.Drawable r4 = r6.f1816j
            if (r1 != r4) goto L82
        L60:
            r1 = 3
            if (r5 == r1) goto L69
            r1 = 4
            if (r5 != r1) goto L67
            goto L69
        L67:
            r1 = 0
            goto L6a
        L69:
            r1 = 1
        L6a:
            if (r1 == 0) goto L70
            android.graphics.drawable.Drawable r1 = r6.f1816j
            if (r7 != r1) goto L82
        L70:
            r7 = 16
            if (r5 == r7) goto L7b
            r7 = 32
            if (r5 != r7) goto L79
            goto L7b
        L79:
            r7 = 0
            goto L7c
        L7b:
            r7 = 1
        L7c:
            if (r7 == 0) goto L83
            android.graphics.drawable.Drawable r7 = r6.f1816j
            if (r3 == r7) goto L83
        L82:
            r0 = 1
        L83:
            if (r0 == 0) goto L88
            r6.b()
        L88:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.button.MaterialButton.c(boolean):void");
    }

    public final void d(int i4, int i5) {
        if (this.f1816j == null || getLayout() == null) {
            return;
        }
        int i6 = this.f1822q;
        if (!(i6 == 1 || i6 == 2)) {
            if (!(i6 == 3 || i6 == 4)) {
                if (i6 != 16 && i6 != 32) {
                    r2 = false;
                }
                if (r2) {
                    this.f1818l = 0;
                    if (i6 == 16) {
                        this.f1819m = 0;
                        c(false);
                        return;
                    }
                    int i7 = this.f1817k;
                    if (i7 == 0) {
                        i7 = this.f1816j.getIntrinsicHeight();
                    }
                    int textHeight = (((((i5 - getTextHeight()) - getPaddingTop()) - i7) - this.f1820n) - getPaddingBottom()) / 2;
                    if (this.f1819m != textHeight) {
                        this.f1819m = textHeight;
                        c(false);
                    }
                    return;
                }
                return;
            }
        }
        this.f1819m = 0;
        if (i6 == 1 || i6 == 3) {
            this.f1818l = 0;
            c(false);
            return;
        }
        int i8 = this.f1817k;
        if (i8 == 0) {
            i8 = this.f1816j.getIntrinsicWidth();
        }
        int textWidth = i4 - getTextWidth();
        WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
        int paddingEnd = ((((textWidth - getPaddingEnd()) - i8) - this.f1820n) - getPaddingStart()) / 2;
        if ((getLayoutDirection() == 1) != (this.f1822q == 4)) {
            paddingEnd = -paddingEnd;
        }
        if (this.f1818l != paddingEnd) {
            this.f1818l = paddingEnd;
            c(false);
        }
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (a()) {
            return this.f1812e.g;
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f1816j;
    }

    public int getIconGravity() {
        return this.f1822q;
    }

    public int getIconPadding() {
        return this.f1820n;
    }

    public int getIconSize() {
        return this.f1817k;
    }

    public ColorStateList getIconTint() {
        return this.f1815i;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f1814h;
    }

    public int getInsetBottom() {
        return this.f1812e.f3877f;
    }

    public int getInsetTop() {
        return this.f1812e.f3876e;
    }

    public ColorStateList getRippleColor() {
        if (a()) {
            return this.f1812e.f3882l;
        }
        return null;
    }

    public i getShapeAppearanceModel() {
        if (a()) {
            return this.f1812e.f3874b;
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (a()) {
            return this.f1812e.f3881k;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (a()) {
            return this.f1812e.f3878h;
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.f, g0.r
    public ColorStateList getSupportBackgroundTintList() {
        return a() ? this.f1812e.f3880j : super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.f, g0.r
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return a() ? this.f1812e.f3879i : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.o;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (a()) {
            s.A(this, this.f1812e.b(false));
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i4) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i4 + 2);
        x1.a aVar = this.f1812e;
        if (aVar != null && aVar.f3886q) {
            View.mergeDrawableStates(onCreateDrawableState, f1810r);
        }
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f1811s);
        }
        return onCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.f, android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // androidx.appcompat.widget.f, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        x1.a aVar = this.f1812e;
        accessibilityNodeInfo.setCheckable(aVar != null && aVar.f3886q);
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.f, android.widget.TextView, android.view.View
    public final void onLayout(boolean z3, int i4, int i5, int i6, int i7) {
        x1.a aVar;
        super.onLayout(z3, i4, i5, i6, i7);
        if (Build.VERSION.SDK_INT != 21 || (aVar = this.f1812e) == null) {
            return;
        }
        int i8 = i7 - i5;
        int i9 = i6 - i4;
        Drawable drawable = aVar.f3883m;
        if (drawable != null) {
            drawable.setBounds(aVar.c, aVar.f3876e, i9 - aVar.f3875d, i8 - aVar.f3877f);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        c cVar = (c) parcelable;
        super.onRestoreInstanceState(cVar.c);
        setChecked(cVar.f1823e);
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        c cVar = new c(super.onSaveInstanceState());
        cVar.f1823e = this.o;
        return cVar;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i4, int i5, int i6, int i7) {
        super.onSizeChanged(i4, i5, i6, i7);
        d(i4, i5);
    }

    @Override // androidx.appcompat.widget.f, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
        super.onTextChanged(charSequence, i4, i5, i6);
        d(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public final boolean performClick() {
        toggle();
        return super.performClick();
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i4) {
        if (!a()) {
            super.setBackgroundColor(i4);
            return;
        }
        x1.a aVar = this.f1812e;
        if (aVar.b(false) != null) {
            aVar.b(false).setTint(i4);
        }
    }

    @Override // androidx.appcompat.widget.f, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (a()) {
            if (drawable == getBackground()) {
                getBackground().setState(drawable.getState());
                return;
            }
            Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
            x1.a aVar = this.f1812e;
            aVar.o = true;
            ColorStateList colorStateList = aVar.f3880j;
            MaterialButton materialButton = aVar.f3873a;
            materialButton.setSupportBackgroundTintList(colorStateList);
            materialButton.setSupportBackgroundTintMode(aVar.f3879i);
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.f, android.view.View
    public void setBackgroundResource(int i4) {
        setBackgroundDrawable(i4 != 0 ? e.a.c(getContext(), i4) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z3) {
        if (a()) {
            this.f1812e.f3886q = z3;
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z3) {
        x1.a aVar = this.f1812e;
        if ((aVar != null && aVar.f3886q) && isEnabled() && this.o != z3) {
            this.o = z3;
            refreshDrawableState();
            if (this.f1821p) {
                return;
            }
            this.f1821p = true;
            Iterator<a> it = this.f1813f.iterator();
            while (it.hasNext()) {
                it.next().a(this, this.o);
            }
            this.f1821p = false;
        }
    }

    public void setCornerRadius(int i4) {
        if (a()) {
            x1.a aVar = this.f1812e;
            if (aVar.f3885p && aVar.g == i4) {
                return;
            }
            aVar.g = i4;
            aVar.f3885p = true;
            aVar.c(aVar.f3874b.e(i4));
        }
    }

    public void setCornerRadiusResource(int i4) {
        if (a()) {
            setCornerRadius(getResources().getDimensionPixelSize(i4));
        }
    }

    @Override // android.view.View
    public void setElevation(float f4) {
        super.setElevation(f4);
        if (a()) {
            this.f1812e.b(false).i(f4);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f1816j != drawable) {
            this.f1816j = drawable;
            c(true);
            d(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i4) {
        if (this.f1822q != i4) {
            this.f1822q = i4;
            d(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i4) {
        if (this.f1820n != i4) {
            this.f1820n = i4;
            setCompoundDrawablePadding(i4);
        }
    }

    public void setIconResource(int i4) {
        setIcon(i4 != 0 ? e.a.c(getContext(), i4) : null);
    }

    public void setIconSize(int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.f1817k != i4) {
            this.f1817k = i4;
            c(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f1815i != colorStateList) {
            this.f1815i = colorStateList;
            c(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f1814h != mode) {
            this.f1814h = mode;
            c(false);
        }
    }

    public void setIconTintResource(int i4) {
        setIconTint(e.a.b(getContext(), i4));
    }

    public void setInsetBottom(int i4) {
        x1.a aVar = this.f1812e;
        aVar.d(aVar.f3876e, i4);
    }

    public void setInsetTop(int i4) {
        x1.a aVar = this.f1812e;
        aVar.d(i4, aVar.f3877f);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(b bVar) {
        this.g = bVar;
    }

    @Override // android.view.View
    public void setPressed(boolean z3) {
        b bVar = this.g;
        if (bVar != null) {
            MaterialButtonToggleGroup.this.invalidate();
        }
        super.setPressed(z3);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (a()) {
            x1.a aVar = this.f1812e;
            if (aVar.f3882l != colorStateList) {
                aVar.f3882l = colorStateList;
                boolean z3 = x1.a.t;
                MaterialButton materialButton = aVar.f3873a;
                if (z3 && (materialButton.getBackground() instanceof RippleDrawable)) {
                    ((RippleDrawable) materialButton.getBackground()).setColor(l2.b.b(colorStateList));
                } else {
                    if (z3 || !(materialButton.getBackground() instanceof l2.a)) {
                        return;
                    }
                    ((l2.a) materialButton.getBackground()).setTintList(l2.b.b(colorStateList));
                }
            }
        }
    }

    public void setRippleColorResource(int i4) {
        if (a()) {
            setRippleColor(e.a.b(getContext(), i4));
        }
    }

    @Override // n2.m
    public void setShapeAppearanceModel(i iVar) {
        if (!a()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.f1812e.c(iVar);
    }

    public void setShouldDrawSurfaceColorStroke(boolean z3) {
        if (a()) {
            x1.a aVar = this.f1812e;
            aVar.f3884n = z3;
            aVar.f();
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (a()) {
            x1.a aVar = this.f1812e;
            if (aVar.f3881k != colorStateList) {
                aVar.f3881k = colorStateList;
                aVar.f();
            }
        }
    }

    public void setStrokeColorResource(int i4) {
        if (a()) {
            setStrokeColor(e.a.b(getContext(), i4));
        }
    }

    public void setStrokeWidth(int i4) {
        if (a()) {
            x1.a aVar = this.f1812e;
            if (aVar.f3878h != i4) {
                aVar.f3878h = i4;
                aVar.f();
            }
        }
    }

    public void setStrokeWidthResource(int i4) {
        if (a()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i4));
        }
    }

    @Override // androidx.appcompat.widget.f, g0.r
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (!a()) {
            super.setSupportBackgroundTintList(colorStateList);
            return;
        }
        x1.a aVar = this.f1812e;
        if (aVar.f3880j != colorStateList) {
            aVar.f3880j = colorStateList;
            if (aVar.b(false) != null) {
                a0.c.h(aVar.b(false), aVar.f3880j);
            }
        }
    }

    @Override // androidx.appcompat.widget.f, g0.r
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (!a()) {
            super.setSupportBackgroundTintMode(mode);
            return;
        }
        x1.a aVar = this.f1812e;
        if (aVar.f3879i != mode) {
            aVar.f3879i = mode;
            if (aVar.b(false) == null || aVar.f3879i == null) {
                return;
            }
            a0.c.i(aVar.b(false), aVar.f3879i);
        }
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.o);
    }
}
