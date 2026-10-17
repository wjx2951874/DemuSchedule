package androidx.appcompat.widget;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.view.ActionMode;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class SwitchCompat extends CompoundButton {
    public static final a O = new a();
    public static final int[] P = {R.attr.state_checked};
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public final TextPaint H;
    public ColorStateList I;
    public StaticLayout J;
    public StaticLayout K;
    public h.a L;
    public ObjectAnimator M;
    public final Rect N;
    public Drawable c;

    /* renamed from: d, reason: collision with root package name */
    public ColorStateList f358d;

    /* renamed from: e, reason: collision with root package name */
    public PorterDuff.Mode f359e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f360f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public Drawable f361h;

    /* renamed from: i, reason: collision with root package name */
    public ColorStateList f362i;

    /* renamed from: j, reason: collision with root package name */
    public PorterDuff.Mode f363j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f364k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f365l;

    /* renamed from: m, reason: collision with root package name */
    public int f366m;

    /* renamed from: n, reason: collision with root package name */
    public int f367n;
    public int o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f368p;

    /* renamed from: q, reason: collision with root package name */
    public CharSequence f369q;

    /* renamed from: r, reason: collision with root package name */
    public CharSequence f370r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f371s;
    public int t;

    /* renamed from: u, reason: collision with root package name */
    public final int f372u;
    public float v;

    /* renamed from: w, reason: collision with root package name */
    public float f373w;

    /* renamed from: x, reason: collision with root package name */
    public final VelocityTracker f374x;

    /* renamed from: y, reason: collision with root package name */
    public final int f375y;

    /* renamed from: z, reason: collision with root package name */
    public float f376z;

    public class a extends Property<SwitchCompat, Float> {
        public a() {
            super(Float.class, "thumbPos");
        }

        @Override // android.util.Property
        public final Float get(SwitchCompat switchCompat) {
            return Float.valueOf(switchCompat.f376z);
        }

        @Override // android.util.Property
        public final void set(SwitchCompat switchCompat, Float f4) {
            switchCompat.setThumbPosition(f4.floatValue());
        }
    }

    public SwitchCompat(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130903796);
        int resourceId;
        this.f358d = null;
        this.f359e = null;
        this.f360f = false;
        this.g = false;
        this.f362i = null;
        this.f363j = null;
        this.f364k = false;
        this.f365l = false;
        this.f374x = VelocityTracker.obtain();
        this.N = new Rect();
        v0.a(this, getContext());
        TextPaint textPaint = new TextPaint(1);
        this.H = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        int[] iArr = androidx.navigation.s.D;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 2130903796, 0);
        a1 a1Var = new a1(context, obtainStyledAttributes);
        g0.s.q(this, context, iArr, attributeSet, obtainStyledAttributes, 2130903796);
        Drawable e4 = a1Var.e(2);
        this.c = e4;
        if (e4 != null) {
            e4.setCallback(this);
        }
        Drawable e5 = a1Var.e(11);
        this.f361h = e5;
        if (e5 != null) {
            e5.setCallback(this);
        }
        this.f369q = a1Var.k(0);
        this.f370r = a1Var.k(1);
        this.f371s = a1Var.a(3, true);
        this.f366m = a1Var.d(8, 0);
        this.f367n = a1Var.d(5, 0);
        this.o = a1Var.d(6, 0);
        this.f368p = a1Var.a(4, false);
        ColorStateList b4 = a1Var.b(9);
        if (b4 != null) {
            this.f358d = b4;
            this.f360f = true;
        }
        PorterDuff.Mode d4 = i0.d(a1Var.h(10, -1), null);
        if (this.f359e != d4) {
            this.f359e = d4;
            this.g = true;
        }
        if (this.f360f || this.g) {
            a();
        }
        ColorStateList b5 = a1Var.b(12);
        if (b5 != null) {
            this.f362i = b5;
            this.f364k = true;
        }
        PorterDuff.Mode d5 = i0.d(a1Var.h(13, -1), null);
        if (this.f363j != d5) {
            this.f363j = d5;
            this.f365l = true;
        }
        if (this.f364k || this.f365l) {
            b();
        }
        int i4 = a1Var.i(7, 0);
        if (i4 != 0) {
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(i4, androidx.navigation.s.E);
            ColorStateList colorStateList = (!obtainStyledAttributes2.hasValue(3) || (resourceId = obtainStyledAttributes2.getResourceId(3, 0)) == 0 || (colorStateList = e.a.b(context, resourceId)) == null) ? obtainStyledAttributes2.getColorStateList(3) : colorStateList;
            this.I = colorStateList == null ? getTextColors() : colorStateList;
            int dimensionPixelSize = obtainStyledAttributes2.getDimensionPixelSize(0, 0);
            if (dimensionPixelSize != 0) {
                float f4 = dimensionPixelSize;
                if (f4 != textPaint.getTextSize()) {
                    textPaint.setTextSize(f4);
                    requestLayout();
                }
            }
            int i5 = obtainStyledAttributes2.getInt(1, -1);
            int i6 = obtainStyledAttributes2.getInt(2, -1);
            Typeface typeface = i5 != 1 ? i5 != 2 ? i5 != 3 ? null : Typeface.MONOSPACE : Typeface.SERIF : Typeface.SANS_SERIF;
            if (i6 > 0) {
                Typeface defaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i6) : Typeface.create(typeface, i6);
                setSwitchTypeface(defaultFromStyle);
                int style = ((defaultFromStyle != null ? defaultFromStyle.getStyle() : 0) ^ (-1)) & i6;
                textPaint.setFakeBoldText((style & 1) != 0);
                textPaint.setTextSkewX((style & 2) != 0 ? -0.25f : 0.0f);
            } else {
                textPaint.setFakeBoldText(false);
                textPaint.setTextSkewX(0.0f);
                setSwitchTypeface(typeface);
            }
            this.L = obtainStyledAttributes2.getBoolean(14, false) ? new h.a(getContext()) : null;
            obtainStyledAttributes2.recycle();
        }
        new a0(this).d(attributeSet, 2130903796);
        a1Var.n();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f372u = viewConfiguration.getScaledTouchSlop();
        this.f375y = viewConfiguration.getScaledMinimumFlingVelocity();
        refreshDrawableState();
        setChecked(isChecked());
    }

    private boolean getTargetCheckedState() {
        return this.f376z > 0.5f;
    }

    private int getThumbOffset() {
        return (int) (((i1.a(this) ? 1.0f - this.f376z : this.f376z) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.f361h;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.N;
        drawable.getPadding(rect);
        Drawable drawable2 = this.c;
        Rect c = drawable2 != null ? i0.c(drawable2) : i0.c;
        return ((((this.A - this.C) - rect.left) - rect.right) - c.left) - c.right;
    }

    public final void a() {
        Drawable drawable = this.c;
        if (drawable != null) {
            if (this.f360f || this.g) {
                Drawable mutate = a0.c.j(drawable).mutate();
                this.c = mutate;
                if (this.f360f) {
                    a0.c.h(mutate, this.f358d);
                }
                if (this.g) {
                    a0.c.i(this.c, this.f359e);
                }
                if (this.c.isStateful()) {
                    this.c.setState(getDrawableState());
                }
            }
        }
    }

    public final void b() {
        Drawable drawable = this.f361h;
        if (drawable != null) {
            if (this.f364k || this.f365l) {
                Drawable mutate = a0.c.j(drawable).mutate();
                this.f361h = mutate;
                if (this.f364k) {
                    a0.c.h(mutate, this.f362i);
                }
                if (this.f365l) {
                    a0.c.i(this.f361h, this.f363j);
                }
                if (this.f361h.isStateful()) {
                    this.f361h.setState(getDrawableState());
                }
            }
        }
    }

    public final StaticLayout c(CharSequence charSequence) {
        h.a aVar = this.L;
        if (aVar != null) {
            charSequence = aVar.getTransformation(charSequence, this);
        }
        CharSequence charSequence2 = charSequence;
        return new StaticLayout(charSequence2, this.H, charSequence2 != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence2, r2)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i4;
        int i5;
        int i6 = this.D;
        int i7 = this.E;
        int i8 = this.F;
        int i9 = this.G;
        int thumbOffset = getThumbOffset() + i6;
        Drawable drawable = this.c;
        Rect c = drawable != null ? i0.c(drawable) : i0.c;
        Drawable drawable2 = this.f361h;
        Rect rect = this.N;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i10 = rect.left;
            thumbOffset += i10;
            if (c != null) {
                int i11 = c.left;
                if (i11 > i10) {
                    i6 += i11 - i10;
                }
                int i12 = c.top;
                int i13 = rect.top;
                i4 = i12 > i13 ? (i12 - i13) + i7 : i7;
                int i14 = c.right;
                int i15 = rect.right;
                if (i14 > i15) {
                    i8 -= i14 - i15;
                }
                int i16 = c.bottom;
                int i17 = rect.bottom;
                if (i16 > i17) {
                    i5 = i9 - (i16 - i17);
                    this.f361h.setBounds(i6, i4, i8, i5);
                }
            } else {
                i4 = i7;
            }
            i5 = i9;
            this.f361h.setBounds(i6, i4, i8, i5);
        }
        Drawable drawable3 = this.c;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i18 = thumbOffset - rect.left;
            int i19 = thumbOffset + this.C + rect.right;
            this.c.setBounds(i18, i7, i19, i9);
            Drawable background = getBackground();
            if (background != null) {
                a0.c.e(background, i18, i7, i19, i9);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableHotspotChanged(float f4, float f5) {
        if (Build.VERSION.SDK_INT >= 21) {
            super.drawableHotspotChanged(f4, f5);
        }
        Drawable drawable = this.c;
        if (drawable != null) {
            a0.c.d(drawable, f4, f5);
        }
        Drawable drawable2 = this.f361h;
        if (drawable2 != null) {
            a0.c.d(drawable2, f4, f5);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.c;
        boolean z3 = false;
        if (drawable != null && drawable.isStateful()) {
            z3 = false | drawable.setState(drawableState);
        }
        Drawable drawable2 = this.f361h;
        if (drawable2 != null && drawable2.isStateful()) {
            z3 |= drawable2.setState(drawableState);
        }
        if (z3) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (!i1.a(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.A;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.o : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (i1.a(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.A;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.o : compoundPaddingRight;
    }

    public boolean getShowText() {
        return this.f371s;
    }

    public boolean getSplitTrack() {
        return this.f368p;
    }

    public int getSwitchMinWidth() {
        return this.f367n;
    }

    public int getSwitchPadding() {
        return this.o;
    }

    public CharSequence getTextOff() {
        return this.f370r;
    }

    public CharSequence getTextOn() {
        return this.f369q;
    }

    public Drawable getThumbDrawable() {
        return this.c;
    }

    public int getThumbTextPadding() {
        return this.f366m;
    }

    public ColorStateList getThumbTintList() {
        return this.f358d;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f359e;
    }

    public Drawable getTrackDrawable() {
        return this.f361h;
    }

    public ColorStateList getTrackTintList() {
        return this.f362i;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.f363j;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.c;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f361h;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.M;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.M.end();
        this.M = null;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i4) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i4 + 1);
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, P);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Drawable drawable = this.f361h;
        Rect rect = this.N;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i4 = this.E;
        int i5 = this.G;
        int i6 = i4 + rect.top;
        int i7 = i5 - rect.bottom;
        Drawable drawable2 = this.c;
        if (drawable != null) {
            if (!this.f368p || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect c = i0.c(drawable2);
                drawable2.copyBounds(rect);
                rect.left += c.left;
                rect.right -= c.right;
                int save = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(save);
            }
        }
        int save2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        StaticLayout staticLayout = getTargetCheckedState() ? this.J : this.K;
        if (staticLayout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.I;
            TextPaint textPaint = this.H;
            if (colorStateList != null) {
                textPaint.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            textPaint.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (staticLayout.getWidth() / 2), ((i6 + i7) / 2) - (staticLayout.getHeight() / 2));
            staticLayout.draw(canvas);
        }
        canvas.restoreToCount(save2);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        if (Build.VERSION.SDK_INT < 30) {
            CharSequence charSequence = isChecked() ? this.f369q : this.f370r;
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            CharSequence text = accessibilityNodeInfo.getText();
            if (TextUtils.isEmpty(text)) {
                accessibilityNodeInfo.setText(charSequence);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(text);
            sb.append(' ');
            sb.append(charSequence);
            accessibilityNodeInfo.setText(sb);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z3, int i4, int i5, int i6, int i7) {
        int i8;
        int width;
        int i9;
        int i10;
        int i11;
        super.onLayout(z3, i4, i5, i6, i7);
        int i12 = 0;
        if (this.c != null) {
            Drawable drawable = this.f361h;
            Rect rect = this.N;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect c = i0.c(this.c);
            i8 = Math.max(0, c.left - rect.left);
            i12 = Math.max(0, c.right - rect.right);
        } else {
            i8 = 0;
        }
        if (i1.a(this)) {
            i9 = getPaddingLeft() + i8;
            width = ((this.A + i9) - i8) - i12;
        } else {
            width = (getWidth() - getPaddingRight()) - i12;
            i9 = (width - this.A) + i8 + i12;
        }
        int gravity = getGravity() & 112;
        if (gravity == 16) {
            int height = ((getHeight() + getPaddingTop()) - getPaddingBottom()) / 2;
            int i13 = this.B;
            int i14 = height - (i13 / 2);
            i10 = i13 + i14;
            i11 = i14;
        } else if (gravity != 80) {
            i11 = getPaddingTop();
            i10 = this.B + i11;
        } else {
            i10 = getHeight() - getPaddingBottom();
            i11 = i10 - this.B;
        }
        this.D = i9;
        this.E = i11;
        this.G = i10;
        this.F = width;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i4, int i5) {
        int i6;
        int i7;
        int i8;
        if (this.f371s) {
            if (this.J == null) {
                this.J = c(this.f369q);
            }
            if (this.K == null) {
                this.K = c(this.f370r);
            }
        }
        Drawable drawable = this.c;
        int i9 = 0;
        Rect rect = this.N;
        if (drawable != null) {
            drawable.getPadding(rect);
            i6 = (this.c.getIntrinsicWidth() - rect.left) - rect.right;
            i7 = this.c.getIntrinsicHeight();
        } else {
            i6 = 0;
            i7 = 0;
        }
        if (this.f371s) {
            i8 = (this.f366m * 2) + Math.max(this.J.getWidth(), this.K.getWidth());
        } else {
            i8 = 0;
        }
        this.C = Math.max(i8, i6);
        Drawable drawable2 = this.f361h;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            i9 = this.f361h.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int i10 = rect.left;
        int i11 = rect.right;
        Drawable drawable3 = this.c;
        if (drawable3 != null) {
            Rect c = i0.c(drawable3);
            i10 = Math.max(i10, c.left);
            i11 = Math.max(i11, c.right);
        }
        int max = Math.max(this.f367n, (this.C * 2) + i10 + i11);
        int max2 = Math.max(i9, i7);
        this.A = max;
        this.B = max2;
        super.onMeasure(i4, i5);
        if (getMeasuredHeight() < max2) {
            setMeasuredDimension(getMeasuredWidthAndState(), max2);
        }
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.f369q : this.f370r;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0016, code lost:
    
        if (r1 != 3) goto L84;
     */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SwitchCompat.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z3) {
        super.setChecked(z3);
        boolean isChecked = isChecked();
        if (isChecked) {
            if (Build.VERSION.SDK_INT >= 30) {
                Object obj = this.f369q;
                if (obj == null) {
                    obj = getResources().getString(2131755015);
                }
                WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
                new g0.u().d(this, obj);
            }
        } else if (Build.VERSION.SDK_INT >= 30) {
            Object obj2 = this.f370r;
            if (obj2 == null) {
                obj2 = getResources().getString(2131755014);
            }
            WeakHashMap<View, String> weakHashMap2 = g0.s.f2530a;
            new g0.u().d(this, obj2);
        }
        if (getWindowToken() != null) {
            WeakHashMap<View, String> weakHashMap3 = g0.s.f2530a;
            if (isLaidOut()) {
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, O, isChecked ? 1.0f : 0.0f);
                this.M = ofFloat;
                ofFloat.setDuration(250L);
                this.M.setAutoCancel(true);
                this.M.start();
                return;
            }
        }
        ObjectAnimator objectAnimator = this.M;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        setThumbPosition(isChecked ? 1.0f : 0.0f);
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(j0.g.f(callback, this));
    }

    public void setShowText(boolean z3) {
        if (this.f371s != z3) {
            this.f371s = z3;
            requestLayout();
        }
    }

    public void setSplitTrack(boolean z3) {
        this.f368p = z3;
        invalidate();
    }

    public void setSwitchMinWidth(int i4) {
        this.f367n = i4;
        requestLayout();
    }

    public void setSwitchPadding(int i4) {
        this.o = i4;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        TextPaint textPaint = this.H;
        if ((textPaint.getTypeface() == null || textPaint.getTypeface().equals(typeface)) && (textPaint.getTypeface() != null || typeface == null)) {
            return;
        }
        textPaint.setTypeface(typeface);
        requestLayout();
        invalidate();
    }

    public void setTextOff(CharSequence charSequence) {
        this.f370r = charSequence;
        requestLayout();
        if (isChecked() || Build.VERSION.SDK_INT < 30) {
            return;
        }
        Object obj = this.f370r;
        if (obj == null) {
            obj = getResources().getString(2131755014);
        }
        WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
        new g0.u().d(this, obj);
    }

    public void setTextOn(CharSequence charSequence) {
        this.f369q = charSequence;
        requestLayout();
        if (!isChecked() || Build.VERSION.SDK_INT < 30) {
            return;
        }
        Object obj = this.f369q;
        if (obj == null) {
            obj = getResources().getString(2131755015);
        }
        WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
        new g0.u().d(this, obj);
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.c;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.c = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbPosition(float f4) {
        this.f376z = f4;
        invalidate();
    }

    public void setThumbResource(int i4) {
        setThumbDrawable(e.a.c(getContext(), i4));
    }

    public void setThumbTextPadding(int i4) {
        this.f366m = i4;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f358d = colorStateList;
        this.f360f = true;
        a();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f359e = mode;
        this.g = true;
        a();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f361h;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f361h = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i4) {
        setTrackDrawable(e.a.c(getContext(), i4));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f362i = colorStateList;
        this.f364k = true;
        b();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.f363j = mode;
        this.f365l = true;
        b();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.c || drawable == this.f361h;
    }
}
