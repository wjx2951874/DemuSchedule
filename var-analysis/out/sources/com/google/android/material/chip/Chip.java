package com.google.android.material.chip;

import a0.f;
import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.activity.result.c;
import androidx.appcompat.widget.g;
import com.google.android.material.chip.a;
import g0.s;
import h0.d;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.WeakHashMap;
import n2.i;
import n2.m;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class Chip extends g implements a.InterfaceC0019a, m {
    public static final Rect v = new Rect();

    /* renamed from: w, reason: collision with root package name */
    public static final int[] f1841w = {R.attr.state_selected};

    /* renamed from: x, reason: collision with root package name */
    public static final int[] f1842x = {R.attr.state_checkable};

    /* renamed from: f, reason: collision with root package name */
    public com.google.android.material.chip.a f1843f;
    public InsetDrawable g;

    /* renamed from: h, reason: collision with root package name */
    public RippleDrawable f1844h;

    /* renamed from: i, reason: collision with root package name */
    public View.OnClickListener f1845i;

    /* renamed from: j, reason: collision with root package name */
    public CompoundButton.OnCheckedChangeListener f1846j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f1847k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f1848l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f1849m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f1850n;
    public boolean o;

    /* renamed from: p, reason: collision with root package name */
    public int f1851p;

    /* renamed from: q, reason: collision with root package name */
    public int f1852q;

    /* renamed from: r, reason: collision with root package name */
    public final b f1853r;

    /* renamed from: s, reason: collision with root package name */
    public final Rect f1854s;
    public final RectF t;

    /* renamed from: u, reason: collision with root package name */
    public final a f1855u;

    public class a extends c {
        public a() {
        }

        @Override // androidx.activity.result.c
        public final void i(int i4) {
        }

        @Override // androidx.activity.result.c
        public final void k(Typeface typeface, boolean z3) {
            Chip chip = Chip.this;
            com.google.android.material.chip.a aVar = chip.f1843f;
            chip.setText(aVar.F0 ? aVar.G : chip.getText());
            chip.requestLayout();
            chip.invalidate();
        }
    }

    public class b extends m0.a {
        public b(Chip chip) {
            super(chip);
        }

        @Override // m0.a
        public final void l(ArrayList arrayList) {
            boolean z3 = false;
            arrayList.add(0);
            Rect rect = Chip.v;
            Chip chip = Chip.this;
            if (chip.e()) {
                com.google.android.material.chip.a aVar = chip.f1843f;
                if (aVar != null && aVar.M) {
                    z3 = true;
                }
                if (!z3 || chip.f1845i == null) {
                    return;
                }
                arrayList.add(1);
            }
        }

        @Override // m0.a
        public final boolean o(int i4, int i5) {
            boolean z3 = false;
            if (i5 == 16) {
                Chip chip = Chip.this;
                if (i4 == 0) {
                    return chip.performClick();
                }
                if (i4 == 1) {
                    chip.playSoundEffect(0);
                    View.OnClickListener onClickListener = chip.f1845i;
                    if (onClickListener != null) {
                        onClickListener.onClick(chip);
                        z3 = true;
                    }
                    chip.f1853r.t(1, 1);
                }
            }
            return z3;
        }

        @Override // m0.a
        public final void p(d dVar) {
            Chip chip = Chip.this;
            boolean f4 = chip.f();
            AccessibilityNodeInfo accessibilityNodeInfo = dVar.f2572a;
            accessibilityNodeInfo.setCheckable(f4);
            accessibilityNodeInfo.setClickable(chip.isClickable());
            dVar.h((chip.f() || chip.isClickable()) ? chip.f() ? "android.widget.CompoundButton" : "android.widget.Button" : "android.view.View");
            CharSequence text = chip.getText();
            if (Build.VERSION.SDK_INT >= 23) {
                dVar.k(text);
            } else {
                accessibilityNodeInfo.setContentDescription(text);
            }
        }

        @Override // m0.a
        public final void q(int i4, d dVar) {
            AccessibilityNodeInfo accessibilityNodeInfo = dVar.f2572a;
            if (i4 != 1) {
                accessibilityNodeInfo.setContentDescription("");
                accessibilityNodeInfo.setBoundsInParent(Chip.v);
                return;
            }
            Chip chip = Chip.this;
            CharSequence closeIconContentDescription = chip.getCloseIconContentDescription();
            if (closeIconContentDescription != null) {
                accessibilityNodeInfo.setContentDescription(closeIconContentDescription);
            } else {
                CharSequence text = chip.getText();
                Context context = chip.getContext();
                Object[] objArr = new Object[1];
                objArr[0] = TextUtils.isEmpty(text) ? "" : text;
                accessibilityNodeInfo.setContentDescription(context.getString(2131755071, objArr).trim());
            }
            accessibilityNodeInfo.setBoundsInParent(chip.getCloseIconTouchBoundsInt());
            dVar.b(d.a.f2574e);
            accessibilityNodeInfo.setEnabled(chip.isEnabled());
        }

        @Override // m0.a
        public final void r(int i4, boolean z3) {
            if (i4 == 1) {
                Chip chip = Chip.this;
                chip.f1850n = z3;
                chip.refreshDrawableState();
            }
        }

        public final int v(float f4, float f5) {
            Rect rect = Chip.v;
            Chip chip = Chip.this;
            return (chip.e() && chip.getCloseIconTouchBounds().contains(f4, f5)) ? 1 : 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0231  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public Chip(android.content.Context r21, android.util.AttributeSet r22) {
        /*
            Method dump skipped, instructions count: 975
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RectF getCloseIconTouchBounds() {
        RectF rectF = this.t;
        rectF.setEmpty();
        if (e() && this.f1845i != null) {
            com.google.android.material.chip.a aVar = this.f1843f;
            Rect bounds = aVar.getBounds();
            rectF.setEmpty();
            if (aVar.S()) {
                float f4 = aVar.f1872f0 + aVar.f1871e0 + aVar.Q + aVar.f1870d0 + aVar.f1869c0;
                if (a0.c.c(aVar) == 0) {
                    float f5 = bounds.right;
                    rectF.right = f5;
                    rectF.left = f5 - f4;
                } else {
                    float f6 = bounds.left;
                    rectF.left = f6;
                    rectF.right = f6 + f4;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
        }
        return rectF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        int i4 = (int) closeIconTouchBounds.left;
        int i5 = (int) closeIconTouchBounds.top;
        int i6 = (int) closeIconTouchBounds.right;
        int i7 = (int) closeIconTouchBounds.bottom;
        Rect rect = this.f1854s;
        rect.set(i4, i5, i6, i7);
        return rect;
    }

    private k2.d getTextAppearance() {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            return aVar.f1879m0.f2735f;
        }
        return null;
    }

    private void setCloseIconHovered(boolean z3) {
        if (this.f1849m != z3) {
            this.f1849m = z3;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z3) {
        if (this.f1848l != z3) {
            this.f1848l = z3;
            refreshDrawableState();
        }
    }

    @Override // com.google.android.material.chip.a.InterfaceC0019a
    public final void a() {
        d(this.f1852q);
        requestLayout();
        if (Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    public final void d(int i4) {
        this.f1852q = i4;
        if (!this.o) {
            InsetDrawable insetDrawable = this.g;
            if (insetDrawable == null) {
                h();
                return;
            } else {
                if (insetDrawable != null) {
                    this.g = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    h();
                    return;
                }
                return;
            }
        }
        int max = Math.max(0, i4 - ((int) this.f1843f.B));
        int max2 = Math.max(0, i4 - this.f1843f.getIntrinsicWidth());
        if (max2 <= 0 && max <= 0) {
            InsetDrawable insetDrawable2 = this.g;
            if (insetDrawable2 == null) {
                h();
                return;
            } else {
                if (insetDrawable2 != null) {
                    this.g = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    h();
                    return;
                }
                return;
            }
        }
        int i5 = max2 > 0 ? max2 / 2 : 0;
        int i6 = max > 0 ? max / 2 : 0;
        if (this.g != null) {
            Rect rect = new Rect();
            this.g.getPadding(rect);
            if (rect.top == i6 && rect.bottom == i6 && rect.left == i5 && rect.right == i5) {
                h();
                return;
            }
        }
        if (getMinHeight() != i4) {
            setMinHeight(i4);
        }
        if (getMinWidth() != i4) {
            setMinWidth(i4);
        }
        this.g = new InsetDrawable((Drawable) this.f1843f, i5, i6, i5, i6);
        h();
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0086, code lost:
    
        if (r0 != Integer.MIN_VALUE) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:5:0x0052  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchHoverEvent(android.view.MotionEvent r10) {
        /*
            r9 = this;
            java.lang.Class<m0.a> r0 = m0.a.class
            int r1 = r10.getAction()
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = 10
            com.google.android.material.chip.Chip$b r4 = r9.f1853r
            r5 = 0
            r6 = 1
            if (r1 != r3) goto L4f
            java.lang.String r1 = "m"
            java.lang.reflect.Field r1 = r0.getDeclaredField(r1)     // Catch: java.lang.NoSuchFieldException -> L41 java.lang.reflect.InvocationTargetException -> L43 java.lang.IllegalAccessException -> L45 java.lang.NoSuchMethodException -> L47
            r1.setAccessible(r6)     // Catch: java.lang.NoSuchFieldException -> L41 java.lang.reflect.InvocationTargetException -> L43 java.lang.IllegalAccessException -> L45 java.lang.NoSuchMethodException -> L47
            java.lang.Object r1 = r1.get(r4)     // Catch: java.lang.NoSuchFieldException -> L41 java.lang.reflect.InvocationTargetException -> L43 java.lang.IllegalAccessException -> L45 java.lang.NoSuchMethodException -> L47
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.NoSuchFieldException -> L41 java.lang.reflect.InvocationTargetException -> L43 java.lang.IllegalAccessException -> L45 java.lang.NoSuchMethodException -> L47
            int r1 = r1.intValue()     // Catch: java.lang.NoSuchFieldException -> L41 java.lang.reflect.InvocationTargetException -> L43 java.lang.IllegalAccessException -> L45 java.lang.NoSuchMethodException -> L47
            if (r1 == r2) goto L4f
            java.lang.String r1 = "u"
            java.lang.Class[] r7 = new java.lang.Class[r6]     // Catch: java.lang.NoSuchFieldException -> L41 java.lang.reflect.InvocationTargetException -> L43 java.lang.IllegalAccessException -> L45 java.lang.NoSuchMethodException -> L47
            java.lang.Class r8 = java.lang.Integer.TYPE     // Catch: java.lang.NoSuchFieldException -> L41 java.lang.reflect.InvocationTargetException -> L43 java.lang.IllegalAccessException -> L45 java.lang.NoSuchMethodException -> L47
            r7[r5] = r8     // Catch: java.lang.NoSuchFieldException -> L41 java.lang.reflect.InvocationTargetException -> L43 java.lang.IllegalAccessException -> L45 java.lang.NoSuchMethodException -> L47
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r1, r7)     // Catch: java.lang.NoSuchFieldException -> L41 java.lang.reflect.InvocationTargetException -> L43 java.lang.IllegalAccessException -> L45 java.lang.NoSuchMethodException -> L47
            r0.setAccessible(r6)     // Catch: java.lang.NoSuchFieldException -> L41 java.lang.reflect.InvocationTargetException -> L43 java.lang.IllegalAccessException -> L45 java.lang.NoSuchMethodException -> L47
            java.lang.Object[] r1 = new java.lang.Object[r6]     // Catch: java.lang.NoSuchFieldException -> L41 java.lang.reflect.InvocationTargetException -> L43 java.lang.IllegalAccessException -> L45 java.lang.NoSuchMethodException -> L47
            java.lang.Integer r7 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.NoSuchFieldException -> L41 java.lang.reflect.InvocationTargetException -> L43 java.lang.IllegalAccessException -> L45 java.lang.NoSuchMethodException -> L47
            r1[r5] = r7     // Catch: java.lang.NoSuchFieldException -> L41 java.lang.reflect.InvocationTargetException -> L43 java.lang.IllegalAccessException -> L45 java.lang.NoSuchMethodException -> L47
            r0.invoke(r4, r1)     // Catch: java.lang.NoSuchFieldException -> L41 java.lang.reflect.InvocationTargetException -> L43 java.lang.IllegalAccessException -> L45 java.lang.NoSuchMethodException -> L47
            r0 = 1
            goto L50
        L41:
            r0 = move-exception
            goto L48
        L43:
            r0 = move-exception
            goto L48
        L45:
            r0 = move-exception
            goto L48
        L47:
            r0 = move-exception
        L48:
            java.lang.String r1 = "Chip"
            java.lang.String r7 = "Unable to send Accessibility Exit event"
            android.util.Log.e(r1, r7, r0)
        L4f:
            r0 = 0
        L50:
            if (r0 != 0) goto L93
            android.view.accessibility.AccessibilityManager r0 = r4.f2960h
            boolean r1 = r0.isEnabled()
            if (r1 == 0) goto L8a
            boolean r0 = r0.isTouchExplorationEnabled()
            if (r0 != 0) goto L61
            goto L8a
        L61:
            int r0 = r10.getAction()
            r1 = 7
            if (r0 == r1) goto L77
            r1 = 9
            if (r0 == r1) goto L77
            if (r0 == r3) goto L6f
            goto L8a
        L6f:
            int r0 = r4.f2965m
            if (r0 == r2) goto L8a
            r4.u(r2)
            goto L88
        L77:
            float r0 = r10.getX()
            float r1 = r10.getY()
            int r0 = r4.v(r0, r1)
            r4.u(r0)
            if (r0 == r2) goto L8a
        L88:
            r0 = 1
            goto L8b
        L8a:
            r0 = 0
        L8b:
            if (r0 != 0) goto L93
            boolean r10 = super.dispatchHoverEvent(r10)
            if (r10 == 0) goto L94
        L93:
            r5 = 1
        L94:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.dispatchHoverEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        b bVar = this.f1853r;
        bVar.getClass();
        boolean z3 = false;
        int i4 = 0;
        z3 = false;
        z3 = false;
        z3 = false;
        z3 = false;
        z3 = false;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                int i5 = 66;
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                if (keyCode == 19) {
                                    i5 = 33;
                                } else if (keyCode == 21) {
                                    i5 = 17;
                                } else if (keyCode != 22) {
                                    i5 = 130;
                                }
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z4 = false;
                                while (i4 < repeatCount && bVar.m(i5, null)) {
                                    i4++;
                                    z4 = true;
                                }
                                z3 = z4;
                                break;
                            }
                            break;
                    }
                }
                if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                    int i6 = bVar.f2964l;
                    if (i6 != Integer.MIN_VALUE) {
                        bVar.o(i6, 16);
                    }
                    z3 = true;
                }
            } else if (keyEvent.hasNoModifiers()) {
                z3 = bVar.m(2, null);
            } else if (keyEvent.hasModifiers(1)) {
                z3 = bVar.m(1, null);
            }
        }
        if (!z3 || bVar.f2964l == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [boolean, int] */
    @Override // androidx.appcompat.widget.g, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        int i4;
        super.drawableStateChanged();
        com.google.android.material.chip.a aVar = this.f1843f;
        boolean z3 = false;
        if (aVar != null && com.google.android.material.chip.a.t(aVar.N)) {
            com.google.android.material.chip.a aVar2 = this.f1843f;
            ?? isEnabled = isEnabled();
            int i5 = isEnabled;
            if (this.f1850n) {
                i5 = isEnabled + 1;
            }
            int i6 = i5;
            if (this.f1849m) {
                i6 = i5 + 1;
            }
            int i7 = i6;
            if (this.f1848l) {
                i7 = i6 + 1;
            }
            int i8 = i7;
            if (isChecked()) {
                i8 = i7 + 1;
            }
            int[] iArr = new int[i8];
            if (isEnabled()) {
                iArr[0] = 16842910;
                i4 = 1;
            } else {
                i4 = 0;
            }
            if (this.f1850n) {
                iArr[i4] = 16842908;
                i4++;
            }
            if (this.f1849m) {
                iArr[i4] = 16843623;
                i4++;
            }
            if (this.f1848l) {
                iArr[i4] = 16842919;
                i4++;
            }
            if (isChecked()) {
                iArr[i4] = 16842913;
            }
            if (!Arrays.equals(aVar2.A0, iArr)) {
                aVar2.A0 = iArr;
                if (aVar2.S()) {
                    z3 = aVar2.v(aVar2.getState(), iArr);
                }
            }
        }
        if (z3) {
            invalidate();
        }
    }

    public final boolean e() {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            Object obj = aVar.N;
            if (obj == null) {
                obj = null;
            } else if (obj instanceof f) {
                obj = ((f) obj).a();
            }
            if (obj != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean f() {
        com.google.android.material.chip.a aVar = this.f1843f;
        return aVar != null && aVar.S;
    }

    public final void g() {
        b bVar;
        if (e()) {
            com.google.android.material.chip.a aVar = this.f1843f;
            if ((aVar != null && aVar.M) && this.f1845i != null) {
                bVar = this.f1853r;
                s.r(this, bVar);
            }
        }
        bVar = null;
        s.r(this, bVar);
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.g;
        return insetDrawable == null ? this.f1843f : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            return aVar.U;
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            return aVar.V;
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            return aVar.A;
        }
        return null;
    }

    public float getChipCornerRadius() {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            return Math.max(0.0f, aVar.r());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f1843f;
    }

    public float getChipEndPadding() {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            return aVar.f1872f0;
        }
        return 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable getChipIcon() {
        Drawable drawable;
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar == null || (drawable = aVar.I) == 0) {
            return null;
        }
        boolean z3 = drawable instanceof f;
        Drawable drawable2 = drawable;
        if (z3) {
            drawable2 = ((f) drawable).a();
        }
        return drawable2;
    }

    public float getChipIconSize() {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            return aVar.K;
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            return aVar.J;
        }
        return null;
    }

    public float getChipMinHeight() {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            return aVar.B;
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            return aVar.Y;
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            return aVar.D;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            return aVar.E;
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable getCloseIcon() {
        Drawable drawable;
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar == null || (drawable = aVar.N) == 0) {
            return null;
        }
        boolean z3 = drawable instanceof f;
        Drawable drawable2 = drawable;
        if (z3) {
            drawable2 = ((f) drawable).a();
        }
        return drawable2;
    }

    public CharSequence getCloseIconContentDescription() {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            return aVar.R;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            return aVar.f1871e0;
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            return aVar.Q;
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            return aVar.f1870d0;
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            return aVar.P;
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            return aVar.E0;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final void getFocusedRect(Rect rect) {
        b bVar = this.f1853r;
        if (bVar.f2964l == 1 || bVar.f2963k == 1) {
            rect.set(getCloseIconTouchBoundsInt());
        } else {
            super.getFocusedRect(rect);
        }
    }

    public q1.g getHideMotionSpec() {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            return aVar.X;
        }
        return null;
    }

    public float getIconEndPadding() {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            return aVar.f1867a0;
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            return aVar.Z;
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            return aVar.F;
        }
        return null;
    }

    public i getShapeAppearanceModel() {
        return this.f1843f.c.f3102a;
    }

    public q1.g getShowMotionSpec() {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            return aVar.W;
        }
        return null;
    }

    public float getTextEndPadding() {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            return aVar.f1869c0;
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            return aVar.f1868b0;
        }
        return 0.0f;
    }

    public final void h() {
        if (l2.b.f2932a) {
            i();
            return;
        }
        com.google.android.material.chip.a aVar = this.f1843f;
        if (!aVar.B0) {
            aVar.B0 = true;
            aVar.C0 = l2.b.b(aVar.F);
            aVar.onStateChange(aVar.getState());
        }
        Drawable backgroundDrawable = getBackgroundDrawable();
        WeakHashMap<View, String> weakHashMap = s.f2530a;
        setBackground(backgroundDrawable);
        j();
        if (getBackgroundDrawable() == this.g && this.f1843f.getCallback() == null) {
            this.f1843f.setCallback(this.g);
        }
    }

    public final void i() {
        this.f1844h = new RippleDrawable(l2.b.b(this.f1843f.F), getBackgroundDrawable(), null);
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar.B0) {
            aVar.B0 = false;
            aVar.C0 = null;
            aVar.onStateChange(aVar.getState());
        }
        RippleDrawable rippleDrawable = this.f1844h;
        WeakHashMap<View, String> weakHashMap = s.f2530a;
        setBackground(rippleDrawable);
        j();
    }

    public final void j() {
        com.google.android.material.chip.a aVar;
        if (TextUtils.isEmpty(getText()) || (aVar = this.f1843f) == null) {
            return;
        }
        int q4 = (int) (aVar.q() + aVar.f1872f0 + aVar.f1869c0);
        com.google.android.material.chip.a aVar2 = this.f1843f;
        int p4 = (int) (aVar2.p() + aVar2.Y + aVar2.f1868b0);
        if (this.g != null) {
            Rect rect = new Rect();
            this.g.getPadding(rect);
            p4 += rect.left;
            q4 += rect.right;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        WeakHashMap<View, String> weakHashMap = s.f2530a;
        setPaddingRelative(p4, paddingTop, q4, paddingBottom);
    }

    public final void k() {
        TextPaint paint = getPaint();
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            paint.drawableState = aVar.getState();
        }
        k2.d textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.c(getContext(), paint, this.f1855u);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        androidx.navigation.s.A(this, this.f1843f);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i4) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i4 + 2);
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f1841w);
        }
        if (f()) {
            View.mergeDrawableStates(onCreateDrawableState, f1842x);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z3, int i4, Rect rect) {
        super.onFocusChanged(z3, i4, rect);
        b bVar = this.f1853r;
        int i5 = bVar.f2964l;
        if (i5 != Integer.MIN_VALUE) {
            bVar.j(i5);
        }
        if (z3) {
            bVar.m(i4, rect);
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        boolean contains;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 7) {
            if (actionMasked == 10) {
                contains = false;
            }
            return super.onHoverEvent(motionEvent);
        }
        contains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        setCloseIconHovered(contains);
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i4;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName((f() || isClickable()) ? f() ? "android.widget.CompoundButton" : "android.widget.Button" : "android.view.View");
        accessibilityNodeInfo.setCheckable(f());
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof ChipGroup) {
            ChipGroup chipGroup = (ChipGroup) getParent();
            if (chipGroup.f2709e) {
                i4 = 0;
                for (int i5 = 0; i5 < chipGroup.getChildCount(); i5++) {
                    if (chipGroup.getChildAt(i5) instanceof Chip) {
                        if (((Chip) chipGroup.getChildAt(i5)) == this) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                }
            }
            i4 = -1;
            Object tag = getTag(2131231108);
            accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) d.c.a(tag instanceof Integer ? ((Integer) tag).intValue() : -1, 1, i4, 1, isChecked()).f2585a);
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    @TargetApi(24)
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i4) {
        PointerIcon systemIcon;
        if (!getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) || !isEnabled()) {
            return null;
        }
        systemIcon = PointerIcon.getSystemIcon(getContext(), 1002);
        return systemIcon;
    }

    @Override // android.widget.TextView, android.view.View
    @TargetApi(17)
    public final void onRtlPropertiesChanged(int i4) {
        super.onRtlPropertiesChanged(i4);
        if (this.f1851p != i4) {
            this.f1851p = i4;
            j();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001e, code lost:
    
        if (r0 != 3) goto L25;
     */
    @Override // android.widget.TextView, android.view.View
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            int r0 = r6.getActionMasked()
            android.graphics.RectF r1 = r5.getCloseIconTouchBounds()
            float r2 = r6.getX()
            float r3 = r6.getY()
            boolean r1 = r1.contains(r2, r3)
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L45
            if (r0 == r2) goto L2b
            r4 = 2
            if (r0 == r4) goto L21
            r1 = 3
            if (r0 == r1) goto L40
            goto L4c
        L21:
            boolean r0 = r5.f1848l
            if (r0 == 0) goto L4c
            if (r1 != 0) goto L4a
            r5.setCloseIconPressed(r3)
            goto L4a
        L2b:
            boolean r0 = r5.f1848l
            if (r0 == 0) goto L40
            r5.playSoundEffect(r3)
            android.view.View$OnClickListener r0 = r5.f1845i
            if (r0 == 0) goto L39
            r0.onClick(r5)
        L39:
            com.google.android.material.chip.Chip$b r0 = r5.f1853r
            r0.t(r2, r2)
            r0 = 1
            goto L41
        L40:
            r0 = 0
        L41:
            r5.setCloseIconPressed(r3)
            goto L4d
        L45:
            if (r1 == 0) goto L4c
            r5.setCloseIconPressed(r2)
        L4a:
            r0 = 1
            goto L4d
        L4c:
            r0 = 0
        L4d:
            if (r0 != 0) goto L57
            boolean r6 = super.onTouchEvent(r6)
            if (r6 == 0) goto L56
            goto L57
        L56:
            r2 = 0
        L57:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f1844h) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i4) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // androidx.appcompat.widget.g, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f1844h) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // androidx.appcompat.widget.g, android.view.View
    public void setBackgroundResource(int i4) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z3) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.w(z3);
        }
    }

    public void setCheckableResource(int i4) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.w(aVar.f1873g0.getResources().getBoolean(i4));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z3) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar == null) {
            this.f1847k = z3;
            return;
        }
        if (aVar.S) {
            boolean isChecked = isChecked();
            super.setChecked(z3);
            if (isChecked == z3 || (onCheckedChangeListener = this.f1846j) == null) {
                return;
            }
            onCheckedChangeListener.onCheckedChanged(this, z3);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.x(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z3) {
        setCheckedIconVisible(z3);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i4) {
        setCheckedIconVisible(i4);
    }

    public void setCheckedIconResource(int i4) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.x(e.a.c(aVar.f1873g0, i4));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.y(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i4) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.y(e.a.b(aVar.f1873g0, i4));
        }
    }

    public void setCheckedIconVisible(int i4) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.z(aVar.f1873g0.getResources().getBoolean(i4));
        }
    }

    public void setCheckedIconVisible(boolean z3) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.z(z3);
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar == null || aVar.A == colorStateList) {
            return;
        }
        aVar.A = colorStateList;
        aVar.onStateChange(aVar.getState());
    }

    public void setChipBackgroundColorResource(int i4) {
        ColorStateList b4;
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar == null || aVar.A == (b4 = e.a.b(aVar.f1873g0, i4))) {
            return;
        }
        aVar.A = b4;
        aVar.onStateChange(aVar.getState());
    }

    @Deprecated
    public void setChipCornerRadius(float f4) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.A(f4);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i4) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.A(aVar.f1873g0.getResources().getDimension(i4));
        }
    }

    public void setChipDrawable(com.google.android.material.chip.a aVar) {
        com.google.android.material.chip.a aVar2 = this.f1843f;
        if (aVar2 != aVar) {
            if (aVar2 != null) {
                aVar2.D0 = new WeakReference<>(null);
            }
            this.f1843f = aVar;
            aVar.F0 = false;
            aVar.D0 = new WeakReference<>(this);
            d(this.f1852q);
        }
    }

    public void setChipEndPadding(float f4) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar == null || aVar.f1872f0 == f4) {
            return;
        }
        aVar.f1872f0 = f4;
        aVar.invalidateSelf();
        aVar.u();
    }

    public void setChipEndPaddingResource(int i4) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            float dimension = aVar.f1873g0.getResources().getDimension(i4);
            if (aVar.f1872f0 != dimension) {
                aVar.f1872f0 = dimension;
                aVar.invalidateSelf();
                aVar.u();
            }
        }
    }

    public void setChipIcon(Drawable drawable) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.B(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z3) {
        setChipIconVisible(z3);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i4) {
        setChipIconVisible(i4);
    }

    public void setChipIconResource(int i4) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.B(e.a.c(aVar.f1873g0, i4));
        }
    }

    public void setChipIconSize(float f4) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.C(f4);
        }
    }

    public void setChipIconSizeResource(int i4) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.C(aVar.f1873g0.getResources().getDimension(i4));
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.D(colorStateList);
        }
    }

    public void setChipIconTintResource(int i4) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.D(e.a.b(aVar.f1873g0, i4));
        }
    }

    public void setChipIconVisible(int i4) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.E(aVar.f1873g0.getResources().getBoolean(i4));
        }
    }

    public void setChipIconVisible(boolean z3) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.E(z3);
        }
    }

    public void setChipMinHeight(float f4) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar == null || aVar.B == f4) {
            return;
        }
        aVar.B = f4;
        aVar.invalidateSelf();
        aVar.u();
    }

    public void setChipMinHeightResource(int i4) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            float dimension = aVar.f1873g0.getResources().getDimension(i4);
            if (aVar.B != dimension) {
                aVar.B = dimension;
                aVar.invalidateSelf();
                aVar.u();
            }
        }
    }

    public void setChipStartPadding(float f4) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar == null || aVar.Y == f4) {
            return;
        }
        aVar.Y = f4;
        aVar.invalidateSelf();
        aVar.u();
    }

    public void setChipStartPaddingResource(int i4) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            float dimension = aVar.f1873g0.getResources().getDimension(i4);
            if (aVar.Y != dimension) {
                aVar.Y = dimension;
                aVar.invalidateSelf();
                aVar.u();
            }
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.F(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i4) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.F(e.a.b(aVar.f1873g0, i4));
        }
    }

    public void setChipStrokeWidth(float f4) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.G(f4);
        }
    }

    public void setChipStrokeWidthResource(int i4) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.G(aVar.f1873g0.getResources().getDimension(i4));
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i4) {
        setText(getResources().getString(i4));
    }

    public void setCloseIcon(Drawable drawable) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.H(drawable);
        }
        g();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar == null || aVar.R == charSequence) {
            return;
        }
        String str = e0.a.f2356d;
        Locale locale = Locale.getDefault();
        int i4 = e0.f.f2374a;
        e0.a aVar2 = TextUtils.getLayoutDirectionFromLocale(locale) == 1 ? e0.a.g : e0.a.f2358f;
        aVar.R = aVar2.c(charSequence, aVar2.c);
        aVar.invalidateSelf();
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z3) {
        setCloseIconVisible(z3);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i4) {
        setCloseIconVisible(i4);
    }

    public void setCloseIconEndPadding(float f4) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.I(f4);
        }
    }

    public void setCloseIconEndPaddingResource(int i4) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.I(aVar.f1873g0.getResources().getDimension(i4));
        }
    }

    public void setCloseIconResource(int i4) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.H(e.a.c(aVar.f1873g0, i4));
        }
        g();
    }

    public void setCloseIconSize(float f4) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.J(f4);
        }
    }

    public void setCloseIconSizeResource(int i4) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.J(aVar.f1873g0.getResources().getDimension(i4));
        }
    }

    public void setCloseIconStartPadding(float f4) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.K(f4);
        }
    }

    public void setCloseIconStartPaddingResource(int i4) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.K(aVar.f1873g0.getResources().getDimension(i4));
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.L(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i4) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.L(e.a.b(aVar.f1873g0, i4));
        }
    }

    public void setCloseIconVisible(int i4) {
        setCloseIconVisible(getResources().getBoolean(i4));
    }

    public void setCloseIconVisible(boolean z3) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.M(z3);
        }
        g();
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i4, int i5, int i6, int i7) {
        if (i4 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i6 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i4, i5, i6, i7);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i4, int i5, int i6, int i7) {
        if (i4 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i6 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i4, i5, i6, i7);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.view.View
    public void setElevation(float f4) {
        super.setElevation(f4);
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.i(f4);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f1843f == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.E0 = truncateAt;
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z3) {
        this.o = z3;
        d(this.f1852q);
    }

    @Override // android.widget.TextView
    public void setGravity(int i4) {
        if (i4 != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i4);
        }
    }

    public void setHideMotionSpec(q1.g gVar) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.X = gVar;
        }
    }

    public void setHideMotionSpecResource(int i4) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.X = q1.g.a(aVar.f1873g0, i4);
        }
    }

    public void setIconEndPadding(float f4) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.N(f4);
        }
    }

    public void setIconEndPaddingResource(int i4) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.N(aVar.f1873g0.getResources().getDimension(i4));
        }
    }

    public void setIconStartPadding(float f4) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.O(f4);
        }
    }

    public void setIconStartPaddingResource(int i4) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.O(aVar.f1873g0.getResources().getDimension(i4));
        }
    }

    @Override // android.view.View
    public void setLayoutDirection(int i4) {
        if (this.f1843f == null) {
            return;
        }
        super.setLayoutDirection(i4);
    }

    @Override // android.widget.TextView
    public void setLines(int i4) {
        if (i4 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i4);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i4) {
        if (i4 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i4);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i4) {
        super.setMaxWidth(i4);
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.G0 = i4;
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i4) {
        if (i4 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i4);
    }

    public void setOnCheckedChangeListenerInternal(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f1846j = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f1845i = onClickListener;
        g();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.P(colorStateList);
        }
        if (this.f1843f.B0) {
            return;
        }
        i();
    }

    public void setRippleColorResource(int i4) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.P(e.a.b(aVar.f1873g0, i4));
            if (this.f1843f.B0) {
                return;
            }
            i();
        }
    }

    @Override // n2.m
    public void setShapeAppearanceModel(i iVar) {
        this.f1843f.setShapeAppearanceModel(iVar);
    }

    public void setShowMotionSpec(q1.g gVar) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.W = gVar;
        }
    }

    public void setShowMotionSpecResource(int i4) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.W = q1.g.a(aVar.f1873g0, i4);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z3) {
        if (!z3) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z3);
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(aVar.F0 ? null : charSequence, bufferType);
        com.google.android.material.chip.a aVar2 = this.f1843f;
        if (aVar2 == null || TextUtils.equals(aVar2.G, charSequence)) {
            return;
        }
        aVar2.G = charSequence;
        aVar2.f1879m0.f2733d = true;
        aVar2.invalidateSelf();
        aVar2.u();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i4) {
        super.setTextAppearance(i4);
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            Context context = aVar.f1873g0;
            aVar.f1879m0.b(new k2.d(context, i4), context);
        }
        k();
    }

    public void setTextAppearanceResource(int i4) {
        setTextAppearance(getContext(), i4);
    }

    public void setTextEndPadding(float f4) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar == null || aVar.f1869c0 == f4) {
            return;
        }
        aVar.f1869c0 = f4;
        aVar.invalidateSelf();
        aVar.u();
    }

    public void setTextEndPaddingResource(int i4) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            float dimension = aVar.f1873g0.getResources().getDimension(i4);
            if (aVar.f1869c0 != dimension) {
                aVar.f1869c0 = dimension;
                aVar.invalidateSelf();
                aVar.u();
            }
        }
    }

    public void setTextStartPadding(float f4) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar == null || aVar.f1868b0 == f4) {
            return;
        }
        aVar.f1868b0 = f4;
        aVar.invalidateSelf();
        aVar.u();
    }

    public void setTextStartPaddingResource(int i4) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            float dimension = aVar.f1873g0.getResources().getDimension(i4);
            if (aVar.f1868b0 != dimension) {
                aVar.f1868b0 = dimension;
                aVar.invalidateSelf();
                aVar.u();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i4) {
        super.setTextAppearance(context, i4);
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            Context context2 = aVar.f1873g0;
            aVar.f1879m0.b(new k2.d(context2, i4), context2);
        }
        k();
    }

    public void setTextAppearance(k2.d dVar) {
        com.google.android.material.chip.a aVar = this.f1843f;
        if (aVar != null) {
            aVar.f1879m0.b(dVar, aVar.f1873g0);
        }
        k();
    }
}
