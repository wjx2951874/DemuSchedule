package com.google.android.material.textfield;

import android.R;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.c0;
import androidx.appcompat.widget.i0;
import androidx.appcompat.widget.j;
import com.google.android.material.internal.CheckableImageButton;
import g0.s;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;
import n2.i;
import q2.k;
import q2.l;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class TextInputLayout extends LinearLayout {
    public boolean A;
    public int A0;
    public CharSequence B;
    public int B0;
    public boolean C;
    public int C0;
    public n2.f D;
    public int D0;
    public n2.f E;
    public boolean E0;
    public final i F;
    public final i2.c F0;
    public final int G;
    public boolean G0;
    public int H;
    public boolean H0;
    public int I;
    public ValueAnimator I0;
    public int J;
    public boolean J0;
    public int K;
    public boolean K0;
    public int L;
    public int M;
    public int N;
    public final Rect O;
    public final Rect P;
    public final RectF Q;
    public Typeface R;
    public final CheckableImageButton S;
    public ColorStateList T;
    public boolean U;
    public PorterDuff.Mode V;
    public boolean W;

    /* renamed from: a0, reason: collision with root package name */
    public ColorDrawable f2015a0;

    /* renamed from: b0, reason: collision with root package name */
    public int f2016b0;
    public final FrameLayout c;

    /* renamed from: c0, reason: collision with root package name */
    public View.OnLongClickListener f2017c0;

    /* renamed from: d, reason: collision with root package name */
    public final LinearLayout f2018d;

    /* renamed from: d0, reason: collision with root package name */
    public final LinkedHashSet<f> f2019d0;

    /* renamed from: e, reason: collision with root package name */
    public final LinearLayout f2020e;

    /* renamed from: e0, reason: collision with root package name */
    public int f2021e0;

    /* renamed from: f, reason: collision with root package name */
    public final FrameLayout f2022f;

    /* renamed from: f0, reason: collision with root package name */
    public final SparseArray<k> f2023f0;
    public EditText g;

    /* renamed from: g0, reason: collision with root package name */
    public final CheckableImageButton f2024g0;

    /* renamed from: h, reason: collision with root package name */
    public CharSequence f2025h;

    /* renamed from: h0, reason: collision with root package name */
    public final LinkedHashSet<g> f2026h0;

    /* renamed from: i, reason: collision with root package name */
    public final l f2027i;

    /* renamed from: i0, reason: collision with root package name */
    public ColorStateList f2028i0;

    /* renamed from: j, reason: collision with root package name */
    public boolean f2029j;

    /* renamed from: j0, reason: collision with root package name */
    public boolean f2030j0;

    /* renamed from: k, reason: collision with root package name */
    public int f2031k;

    /* renamed from: k0, reason: collision with root package name */
    public PorterDuff.Mode f2032k0;

    /* renamed from: l, reason: collision with root package name */
    public boolean f2033l;

    /* renamed from: l0, reason: collision with root package name */
    public boolean f2034l0;

    /* renamed from: m, reason: collision with root package name */
    public c0 f2035m;

    /* renamed from: m0, reason: collision with root package name */
    public ColorDrawable f2036m0;

    /* renamed from: n, reason: collision with root package name */
    public int f2037n;
    public int n0;
    public int o;

    /* renamed from: o0, reason: collision with root package name */
    public Drawable f2038o0;

    /* renamed from: p, reason: collision with root package name */
    public CharSequence f2039p;

    /* renamed from: p0, reason: collision with root package name */
    public View.OnLongClickListener f2040p0;

    /* renamed from: q, reason: collision with root package name */
    public boolean f2041q;
    public View.OnLongClickListener q0;

    /* renamed from: r, reason: collision with root package name */
    public c0 f2042r;

    /* renamed from: r0, reason: collision with root package name */
    public final CheckableImageButton f2043r0;

    /* renamed from: s, reason: collision with root package name */
    public ColorStateList f2044s;
    public ColorStateList s0;
    public int t;

    /* renamed from: t0, reason: collision with root package name */
    public ColorStateList f2045t0;

    /* renamed from: u, reason: collision with root package name */
    public ColorStateList f2046u;

    /* renamed from: u0, reason: collision with root package name */
    public ColorStateList f2047u0;
    public ColorStateList v;

    /* renamed from: v0, reason: collision with root package name */
    public int f2048v0;

    /* renamed from: w, reason: collision with root package name */
    public CharSequence f2049w;

    /* renamed from: w0, reason: collision with root package name */
    public int f2050w0;

    /* renamed from: x, reason: collision with root package name */
    public final c0 f2051x;

    /* renamed from: x0, reason: collision with root package name */
    public int f2052x0;

    /* renamed from: y, reason: collision with root package name */
    public CharSequence f2053y;

    /* renamed from: y0, reason: collision with root package name */
    public ColorStateList f2054y0;

    /* renamed from: z, reason: collision with root package name */
    public final c0 f2055z;
    public int z0;

    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.s(!textInputLayout.K0, false);
            if (textInputLayout.f2029j) {
                textInputLayout.n(editable.length());
            }
            if (textInputLayout.f2041q) {
                textInputLayout.t(editable.length());
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.f2024g0.performClick();
            textInputLayout.f2024g0.jumpDrawablesToCurrentState();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            TextInputLayout.this.g.requestLayout();
        }
    }

    public class d implements ValueAnimator.AnimatorUpdateListener {
        public d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.F0.j(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public static class e extends g0.a {

        /* renamed from: d, reason: collision with root package name */
        public final TextInputLayout f2057d;

        public e(TextInputLayout textInputLayout) {
            this.f2057d = textInputLayout;
        }

        @Override // g0.a
        public void d(View view, h0.d dVar) {
            View.AccessibilityDelegate accessibilityDelegate = this.f2474a;
            AccessibilityNodeInfo accessibilityNodeInfo = dVar.f2572a;
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            TextInputLayout textInputLayout = this.f2057d;
            EditText editText = textInputLayout.getEditText();
            CharSequence text = editText != null ? editText.getText() : null;
            CharSequence hint = textInputLayout.getHint();
            CharSequence error = textInputLayout.getError();
            CharSequence placeholderText = textInputLayout.getPlaceholderText();
            int counterMaxLength = textInputLayout.getCounterMaxLength();
            CharSequence counterOverflowDescription = textInputLayout.getCounterOverflowDescription();
            boolean z3 = !TextUtils.isEmpty(text);
            boolean z4 = !TextUtils.isEmpty(hint);
            boolean z5 = !textInputLayout.E0;
            boolean z6 = !TextUtils.isEmpty(error);
            boolean z7 = z6 || !TextUtils.isEmpty(counterOverflowDescription);
            String charSequence = z4 ? hint.toString() : "";
            if (z3) {
                dVar.k(text);
            } else if (!TextUtils.isEmpty(charSequence)) {
                dVar.k(charSequence);
                if (z5 && placeholderText != null) {
                    dVar.k(charSequence + ", " + ((Object) placeholderText));
                }
            } else if (placeholderText != null) {
                dVar.k(placeholderText);
            }
            if (!TextUtils.isEmpty(charSequence)) {
                int i4 = Build.VERSION.SDK_INT;
                if (i4 >= 26) {
                    dVar.j(charSequence);
                } else {
                    if (z3) {
                        charSequence = ((Object) text) + ", " + charSequence;
                    }
                    dVar.k(charSequence);
                }
                boolean z8 = !z3;
                if (i4 >= 26) {
                    accessibilityNodeInfo.setShowingHintText(z8);
                } else {
                    dVar.g(4, z8);
                }
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 21) {
                accessibilityNodeInfo.setMaxTextLength(counterMaxLength);
            }
            if (z7) {
                if (!z6) {
                    error = counterOverflowDescription;
                }
                if (i5 >= 21) {
                    accessibilityNodeInfo.setError(error);
                }
            }
            if (editText != null) {
                editText.setLabelFor(2131231200);
            }
        }
    }

    public interface f {
        void a(TextInputLayout textInputLayout);
    }

    public interface g {
        void a(TextInputLayout textInputLayout, int i4);
    }

    public static class h extends l0.a {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* renamed from: e, reason: collision with root package name */
        public CharSequence f2058e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f2059f;
        public CharSequence g;

        /* renamed from: h, reason: collision with root package name */
        public CharSequence f2060h;

        /* renamed from: i, reason: collision with root package name */
        public CharSequence f2061i;

        public static class a implements Parcelable.ClassLoaderCreator<h> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new h(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i4) {
                return new h[i4];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new h(parcel, classLoader);
            }
        }

        public h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f2058e = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f2059f = parcel.readInt() == 1;
            this.g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f2060h = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f2061i = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        }

        public h(Parcelable parcelable) {
            super(parcelable);
        }

        public final String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f2058e) + " hint=" + ((Object) this.g) + " helperText=" + ((Object) this.f2060h) + " placeholderText=" + ((Object) this.f2061i) + "}";
        }

        @Override // l0.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i4) {
            parcel.writeParcelable(this.c, i4);
            TextUtils.writeToParcel(this.f2058e, parcel, i4);
            parcel.writeInt(this.f2059f ? 1 : 0);
            TextUtils.writeToParcel(this.g, parcel, i4);
            TextUtils.writeToParcel(this.f2060h, parcel, i4);
            TextUtils.writeToParcel(this.f2061i, parcel, i4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x05d0  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x05df  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0576  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0585  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0594  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x05a3  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x05b2  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x05c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public TextInputLayout(android.content.Context r31, android.util.AttributeSet r32) {
        /*
            Method dump skipped, instructions count: 1576
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public static void d(CheckableImageButton checkableImageButton, boolean z3, ColorStateList colorStateList, boolean z4, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null && (z3 || z4)) {
            drawable = a0.c.j(drawable).mutate();
            if (z3) {
                a0.c.h(drawable, colorStateList);
            }
            if (z4) {
                a0.c.i(drawable, mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    private k getEndIconDelegate() {
        SparseArray<k> sparseArray = this.f2023f0;
        k kVar = sparseArray.get(this.f2021e0);
        return kVar != null ? kVar : sparseArray.get(0);
    }

    private CheckableImageButton getEndIconToUpdateDummyDrawable() {
        CheckableImageButton checkableImageButton = this.f2043r0;
        if (checkableImageButton.getVisibility() == 0) {
            return checkableImageButton;
        }
        if ((this.f2021e0 != 0) && g()) {
            return this.f2024g0;
        }
        return null;
    }

    public static void j(ViewGroup viewGroup, boolean z3) {
        int childCount = viewGroup.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = viewGroup.getChildAt(i4);
            childAt.setEnabled(z3);
            if (childAt instanceof ViewGroup) {
                j((ViewGroup) childAt, z3);
            }
        }
    }

    public static void l(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        WeakHashMap<View, String> weakHashMap = s.f2530a;
        boolean hasOnClickListeners = checkableImageButton.hasOnClickListeners();
        boolean z3 = onLongClickListener != null;
        boolean z4 = hasOnClickListeners || z3;
        checkableImageButton.setFocusable(z4);
        checkableImageButton.setClickable(hasOnClickListeners);
        checkableImageButton.setPressable(hasOnClickListeners);
        checkableImageButton.setLongClickable(z3);
        checkableImageButton.setImportantForAccessibility(z4 ? 1 : 2);
    }

    private void setEditText(EditText editText) {
        boolean z3;
        boolean z4;
        if (this.g != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (this.f2021e0 != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.g = editText;
        h();
        setTextInputAccessibilityDelegate(new e(this));
        Typeface typeface = this.g.getTypeface();
        i2.c cVar = this.F0;
        k2.a aVar = cVar.v;
        if (aVar != null) {
            aVar.f2849e = true;
        }
        if (cVar.f2700s != typeface) {
            cVar.f2700s = typeface;
            z3 = true;
        } else {
            z3 = false;
        }
        if (cVar.t != typeface) {
            cVar.t = typeface;
            z4 = true;
        } else {
            z4 = false;
        }
        if (z3 || z4) {
            cVar.h();
        }
        float textSize = this.g.getTextSize();
        if (cVar.f2691i != textSize) {
            cVar.f2691i = textSize;
            cVar.h();
        }
        int gravity = this.g.getGravity();
        int i4 = (gravity & (-113)) | 48;
        if (cVar.f2690h != i4) {
            cVar.f2690h = i4;
            cVar.h();
        }
        if (cVar.g != gravity) {
            cVar.g = gravity;
            cVar.h();
        }
        this.g.addTextChangedListener(new a());
        if (this.f2045t0 == null) {
            this.f2045t0 = this.g.getHintTextColors();
        }
        if (this.A) {
            if (TextUtils.isEmpty(this.B)) {
                CharSequence hint = this.g.getHint();
                this.f2025h = hint;
                setHint(hint);
                this.g.setHint((CharSequence) null);
            }
            this.C = true;
        }
        if (this.f2035m != null) {
            n(this.g.getText().length());
        }
        q();
        this.f2027i.b();
        this.f2018d.bringToFront();
        this.f2020e.bringToFront();
        this.f2022f.bringToFront();
        this.f2043r0.bringToFront();
        Iterator<f> it = this.f2019d0.iterator();
        while (it.hasNext()) {
            it.next().a(this);
        }
        u();
        x();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        s(false, true);
    }

    private void setErrorIconVisible(boolean z3) {
        this.f2043r0.setVisibility(z3 ? 0 : 8);
        this.f2022f.setVisibility(z3 ? 8 : 0);
        x();
        if (this.f2021e0 != 0) {
            return;
        }
        p();
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.B)) {
            return;
        }
        this.B = charSequence;
        i2.c cVar = this.F0;
        if (charSequence == null || !TextUtils.equals(cVar.f2702w, charSequence)) {
            cVar.f2702w = charSequence;
            cVar.f2703x = null;
            Bitmap bitmap = cVar.f2705z;
            if (bitmap != null) {
                bitmap.recycle();
                cVar.f2705z = null;
            }
            cVar.h();
        }
        if (this.E0) {
            return;
        }
        i();
    }

    private void setPlaceholderTextEnabled(boolean z3) {
        if (this.f2041q == z3) {
            return;
        }
        if (z3) {
            c0 c0Var = new c0(getContext(), null);
            this.f2042r = c0Var;
            c0Var.setId(2131231201);
            c0 c0Var2 = this.f2042r;
            WeakHashMap<View, String> weakHashMap = s.f2530a;
            c0Var2.setAccessibilityLiveRegion(1);
            setPlaceholderTextAppearance(this.t);
            setPlaceholderTextColor(this.f2044s);
            c0 c0Var3 = this.f2042r;
            if (c0Var3 != null) {
                this.c.addView(c0Var3);
                this.f2042r.setVisibility(0);
            }
        } else {
            c0 c0Var4 = this.f2042r;
            if (c0Var4 != null) {
                c0Var4.setVisibility(8);
            }
            this.f2042r = null;
        }
        this.f2041q = z3;
    }

    public final void a(float f4) {
        i2.c cVar = this.F0;
        if (cVar.c == f4) {
            return;
        }
        if (this.I0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.I0 = valueAnimator;
            valueAnimator.setInterpolator(q1.a.f3381b);
            this.I0.setDuration(167L);
            this.I0.addUpdateListener(new d());
        }
        this.I0.setFloatValues(cVar.c, f4);
        this.I0.start();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i4, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i4, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        FrameLayout frameLayout = this.c;
        frameLayout.addView(view, layoutParams2);
        frameLayout.setLayoutParams(layoutParams);
        r();
        setEditText((EditText) view);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b() {
        /*
            r7 = this;
            n2.f r0 = r7.D
            if (r0 != 0) goto L5
            return
        L5:
            n2.i r1 = r7.F
            r0.setShapeAppearanceModel(r1)
            int r0 = r7.H
            r1 = 2
            r2 = -1
            r3 = 0
            r4 = 1
            if (r0 != r1) goto L21
            int r0 = r7.J
            if (r0 <= r2) goto L1c
            int r0 = r7.M
            if (r0 == 0) goto L1c
            r0 = 1
            goto L1d
        L1c:
            r0 = 0
        L1d:
            if (r0 == 0) goto L21
            r0 = 1
            goto L22
        L21:
            r0 = 0
        L22:
            if (r0 == 0) goto L45
            n2.f r0 = r7.D
            int r1 = r7.J
            float r1 = (float) r1
            int r5 = r7.M
            n2.f$b r6 = r0.c
            r6.f3110k = r1
            r0.invalidateSelf()
            android.content.res.ColorStateList r1 = android.content.res.ColorStateList.valueOf(r5)
            n2.f$b r5 = r0.c
            android.content.res.ColorStateList r6 = r5.f3104d
            if (r6 == r1) goto L45
            r5.f3104d = r1
            int[] r1 = r0.getState()
            r0.onStateChange(r1)
        L45:
            int r0 = r7.N
            int r1 = r7.H
            if (r1 != r4) goto L62
            android.content.Context r0 = r7.getContext()
            r1 = 2130903242(0x7f0300ca, float:1.7413296E38)
            android.util.TypedValue r0 = k2.b.a(r0, r1)
            if (r0 == 0) goto L5b
            int r0 = r0.data
            goto L5c
        L5b:
            r0 = 0
        L5c:
            int r1 = r7.N
            int r0 = z.a.a(r1, r0)
        L62:
            r7.N = r0
            n2.f r1 = r7.D
            android.content.res.ColorStateList r0 = android.content.res.ColorStateList.valueOf(r0)
            r1.j(r0)
            int r0 = r7.f2021e0
            r1 = 3
            if (r0 != r1) goto L7b
            android.widget.EditText r0 = r7.g
            android.graphics.drawable.Drawable r0 = r0.getBackground()
            r0.invalidateSelf()
        L7b:
            n2.f r0 = r7.E
            if (r0 != 0) goto L80
            goto L97
        L80:
            int r1 = r7.J
            if (r1 <= r2) goto L89
            int r1 = r7.M
            if (r1 == 0) goto L89
            r3 = 1
        L89:
            if (r3 == 0) goto L94
            int r1 = r7.M
            android.content.res.ColorStateList r1 = android.content.res.ColorStateList.valueOf(r1)
            r0.j(r1)
        L94:
            r7.invalidate()
        L97:
            r7.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.b():void");
    }

    public final void c() {
        d(this.f2024g0, this.f2030j0, this.f2028i0, this.f2034l0, this.f2032k0);
    }

    @Override // android.view.ViewGroup, android.view.View
    @TargetApi(26)
    public final void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i4) {
        EditText editText = this.g;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i4);
            return;
        }
        if (this.f2025h != null) {
            boolean z3 = this.C;
            this.C = false;
            CharSequence hint = editText.getHint();
            this.g.setHint(this.f2025h);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i4);
                return;
            } finally {
                this.g.setHint(hint);
                this.C = z3;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i4);
        onProvideAutofillVirtualStructure(viewStructure, i4);
        FrameLayout frameLayout = this.c;
        viewStructure.setChildCount(frameLayout.getChildCount());
        for (int i5 = 0; i5 < frameLayout.getChildCount(); i5++) {
            View childAt = frameLayout.getChildAt(i5);
            ViewStructure newChild = viewStructure.newChild(i5);
            childAt.dispatchProvideAutofillStructure(newChild, i4);
            if (childAt == this.g) {
                newChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        this.K0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.K0 = false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.A) {
            i2.c cVar = this.F0;
            cVar.getClass();
            int save = canvas.save();
            if (cVar.f2703x != null && cVar.f2686b) {
                cVar.N.getLineLeft(0);
                cVar.E.setTextSize(cVar.B);
                float f4 = cVar.f2698q;
                float f5 = cVar.f2699r;
                float f6 = cVar.A;
                if (f6 != 1.0f) {
                    canvas.scale(f6, f6, f4, f5);
                }
                canvas.translate(f4, f5);
                cVar.N.draw(canvas);
                canvas.restoreToCount(save);
            }
        }
        n2.f fVar = this.E;
        if (fVar != null) {
            Rect bounds = fVar.getBounds();
            bounds.top = bounds.bottom - this.J;
            this.E.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        boolean z3;
        ColorStateList colorStateList;
        boolean z4;
        if (this.J0) {
            return;
        }
        this.J0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        i2.c cVar = this.F0;
        if (cVar != null) {
            cVar.C = drawableState;
            ColorStateList colorStateList2 = cVar.f2694l;
            if ((colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = cVar.f2693k) != null && colorStateList.isStateful())) {
                cVar.h();
                z4 = true;
            } else {
                z4 = false;
            }
            z3 = z4 | false;
        } else {
            z3 = false;
        }
        if (this.g != null) {
            WeakHashMap<View, String> weakHashMap = s.f2530a;
            s(isLaidOut() && isEnabled(), false);
        }
        q();
        z();
        if (z3) {
            invalidate();
        }
        this.J0 = false;
    }

    public final int e() {
        float f4;
        if (!this.A) {
            return 0;
        }
        int i4 = this.H;
        i2.c cVar = this.F0;
        if (i4 == 0 || i4 == 1) {
            TextPaint textPaint = cVar.F;
            textPaint.setTextSize(cVar.f2692j);
            textPaint.setTypeface(cVar.f2700s);
            if (Build.VERSION.SDK_INT >= 21) {
                textPaint.setLetterSpacing(cVar.M);
            }
            f4 = -textPaint.ascent();
        } else {
            if (i4 != 2) {
                return 0;
            }
            TextPaint textPaint2 = cVar.F;
            textPaint2.setTextSize(cVar.f2692j);
            textPaint2.setTypeface(cVar.f2700s);
            if (Build.VERSION.SDK_INT >= 21) {
                textPaint2.setLetterSpacing(cVar.M);
            }
            f4 = (-textPaint2.ascent()) / 2.0f;
        }
        return (int) f4;
    }

    public final boolean f() {
        return this.A && !TextUtils.isEmpty(this.B) && (this.D instanceof q2.f);
    }

    public final boolean g() {
        return this.f2022f.getVisibility() == 0 && this.f2024g0.getVisibility() == 0;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.g;
        if (editText == null) {
            return super.getBaseline();
        }
        return e() + getPaddingTop() + editText.getBaseline();
    }

    public n2.f getBoxBackground() {
        int i4 = this.H;
        if (i4 == 1 || i4 == 2) {
            return this.D;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.N;
    }

    public int getBoxBackgroundMode() {
        return this.H;
    }

    public float getBoxCornerRadiusBottomEnd() {
        n2.f fVar = this.D;
        return fVar.c.f3102a.f3126h.a(fVar.g());
    }

    public float getBoxCornerRadiusBottomStart() {
        n2.f fVar = this.D;
        return fVar.c.f3102a.g.a(fVar.g());
    }

    public float getBoxCornerRadiusTopEnd() {
        n2.f fVar = this.D;
        return fVar.c.f3102a.f3125f.a(fVar.g());
    }

    public float getBoxCornerRadiusTopStart() {
        n2.f fVar = this.D;
        return fVar.c.f3102a.f3124e.a(fVar.g());
    }

    public int getBoxStrokeColor() {
        return this.f2052x0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.f2054y0;
    }

    public int getBoxStrokeWidth() {
        return this.K;
    }

    public int getBoxStrokeWidthFocused() {
        return this.L;
    }

    public int getCounterMaxLength() {
        return this.f2031k;
    }

    public CharSequence getCounterOverflowDescription() {
        c0 c0Var;
        if (this.f2029j && this.f2033l && (c0Var = this.f2035m) != null) {
            return c0Var.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.f2046u;
    }

    public ColorStateList getCounterTextColor() {
        return this.f2046u;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f2045t0;
    }

    public EditText getEditText() {
        return this.g;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f2024g0.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.f2024g0.getDrawable();
    }

    public int getEndIconMode() {
        return this.f2021e0;
    }

    public CheckableImageButton getEndIconView() {
        return this.f2024g0;
    }

    public CharSequence getError() {
        l lVar = this.f2027i;
        if (lVar.f3415k) {
            return lVar.f3414j;
        }
        return null;
    }

    public CharSequence getErrorContentDescription() {
        return this.f2027i.f3417m;
    }

    public int getErrorCurrentTextColors() {
        return this.f2027i.g();
    }

    public Drawable getErrorIconDrawable() {
        return this.f2043r0.getDrawable();
    }

    public final int getErrorTextCurrentColor() {
        return this.f2027i.g();
    }

    public CharSequence getHelperText() {
        l lVar = this.f2027i;
        if (lVar.f3420q) {
            return lVar.f3419p;
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        c0 c0Var = this.f2027i.f3421r;
        if (c0Var != null) {
            return c0Var.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHint() {
        if (this.A) {
            return this.B;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        i2.c cVar = this.F0;
        TextPaint textPaint = cVar.F;
        textPaint.setTextSize(cVar.f2692j);
        textPaint.setTypeface(cVar.f2700s);
        if (Build.VERSION.SDK_INT >= 21) {
            textPaint.setLetterSpacing(cVar.M);
        }
        return -textPaint.ascent();
    }

    public final int getHintCurrentCollapsedTextColor() {
        i2.c cVar = this.F0;
        return cVar.e(cVar.f2694l);
    }

    public ColorStateList getHintTextColor() {
        return this.f2047u0;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f2024g0.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f2024g0.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.f2041q) {
            return this.f2039p;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.t;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.f2044s;
    }

    public CharSequence getPrefixText() {
        return this.f2049w;
    }

    public ColorStateList getPrefixTextColor() {
        return this.f2051x.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.f2051x;
    }

    public CharSequence getStartIconContentDescription() {
        return this.S.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.S.getDrawable();
    }

    public CharSequence getSuffixText() {
        return this.f2053y;
    }

    public ColorStateList getSuffixTextColor() {
        return this.f2055z.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.f2055z;
    }

    public Typeface getTypeface() {
        return this.R;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h() {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.h():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i() {
        /*
            Method dump skipped, instructions count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.i():void");
    }

    public final void k(CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int[] drawableState = getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] copyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, copyOf, length, drawableState2.length);
        int colorForState = colorStateList.getColorForState(copyOf, colorStateList.getDefaultColor());
        Drawable mutate = a0.c.j(drawable).mutate();
        a0.c.h(mutate, ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(mutate);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
    
        if (r3.getTextColors().getDefaultColor() == (-65281)) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m(android.widget.TextView r3, int r4) {
        /*
            r2 = this;
            r0 = 1
            j0.g.e(r3, r4)     // Catch: java.lang.Exception -> L1b
            int r4 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L1b
            r1 = 23
            if (r4 < r1) goto L18
            android.content.res.ColorStateList r4 = r3.getTextColors()     // Catch: java.lang.Exception -> L1b
            int r4 = r4.getDefaultColor()     // Catch: java.lang.Exception -> L1b
            r1 = -65281(0xffffffffffff00ff, float:NaN)
            if (r4 != r1) goto L18
            goto L1c
        L18:
            r4 = 0
            r0 = 0
            goto L1c
        L1b:
        L1c:
            if (r0 == 0) goto L32
            r4 = 2131820851(0x7f110133, float:1.9274429E38)
            j0.g.e(r3, r4)
            android.content.Context r4 = r2.getContext()
            r0 = 2131034197(0x7f050055, float:1.7678905E38)
            int r4 = x.a.a(r4, r0)
            r3.setTextColor(r4)
        L32:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.m(android.widget.TextView, int):void");
    }

    public final void n(int i4) {
        boolean z3 = this.f2033l;
        int i5 = this.f2031k;
        String str = null;
        if (i5 == -1) {
            this.f2035m.setText(String.valueOf(i4));
            this.f2035m.setContentDescription(null);
            this.f2033l = false;
        } else {
            this.f2033l = i4 > i5;
            Context context = getContext();
            this.f2035m.setContentDescription(context.getString(this.f2033l ? 2131755044 : 2131755043, Integer.valueOf(i4), Integer.valueOf(this.f2031k)));
            if (z3 != this.f2033l) {
                o();
            }
            String str2 = e0.a.f2356d;
            Locale locale = Locale.getDefault();
            int i6 = e0.f.f2374a;
            e0.a aVar = TextUtils.getLayoutDirectionFromLocale(locale) == 1 ? e0.a.g : e0.a.f2358f;
            c0 c0Var = this.f2035m;
            String string = getContext().getString(2131755045, Integer.valueOf(i4), Integer.valueOf(this.f2031k));
            if (string == null) {
                aVar.getClass();
            } else {
                str = aVar.c(string, aVar.c).toString();
            }
            c0Var.setText(str);
        }
        if (this.g == null || z3 == this.f2033l) {
            return;
        }
        s(false, false);
        z();
        q();
    }

    public final void o() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        c0 c0Var = this.f2035m;
        if (c0Var != null) {
            m(c0Var, this.f2033l ? this.f2037n : this.o);
            if (!this.f2033l && (colorStateList2 = this.f2046u) != null) {
                this.f2035m.setTextColor(colorStateList2);
            }
            if (!this.f2033l || (colorStateList = this.v) == null) {
                return;
            }
            this.f2035m.setTextColor(colorStateList);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01c4  */
    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLayout(boolean r7, int r8, int r9, int r10, int r11) {
        /*
            Method dump skipped, instructions count: 465
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i4, int i5) {
        boolean z3;
        EditText editText;
        int max;
        super.onMeasure(i4, i5);
        if (this.g != null && this.g.getMeasuredHeight() < (max = Math.max(this.f2020e.getMeasuredHeight(), this.f2018d.getMeasuredHeight()))) {
            this.g.setMinimumHeight(max);
            z3 = true;
        } else {
            z3 = false;
        }
        boolean p4 = p();
        if (z3 || p4) {
            this.g.post(new c());
        }
        if (this.f2042r != null && (editText = this.g) != null) {
            this.f2042r.setGravity(editText.getGravity());
            this.f2042r.setPadding(this.g.getCompoundPaddingLeft(), this.g.getCompoundPaddingTop(), this.g.getCompoundPaddingRight(), this.g.getCompoundPaddingBottom());
        }
        u();
        x();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.c);
        setError(hVar.f2058e);
        if (hVar.f2059f) {
            this.f2024g0.post(new b());
        }
        setHint(hVar.g);
        setHelperText(hVar.f2060h);
        setPlaceholderText(hVar.f2061i);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        h hVar = new h(super.onSaveInstanceState());
        if (this.f2027i.e()) {
            hVar.f2058e = getError();
        }
        hVar.f2059f = (this.f2021e0 != 0) && this.f2024g0.isChecked();
        hVar.g = getHint();
        hVar.f2060h = getHelperText();
        hVar.f2061i = getPlaceholderText();
        return hVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0087, code lost:
    
        if (g() != false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008b, code lost:
    
        if (r10.f2053y != null) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean p() {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.p():boolean");
    }

    public final void q() {
        Drawable background;
        c0 c0Var;
        int currentTextColor;
        EditText editText = this.g;
        if (editText == null || this.H != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (i0.a(background)) {
            background = background.mutate();
        }
        l lVar = this.f2027i;
        if (lVar.e()) {
            currentTextColor = lVar.g();
        } else {
            if (!this.f2033l || (c0Var = this.f2035m) == null) {
                a0.c.b(background);
                this.g.refreshDrawableState();
                return;
            }
            currentTextColor = c0Var.getCurrentTextColor();
        }
        background.setColorFilter(j.c(currentTextColor, PorterDuff.Mode.SRC_IN));
    }

    public final void r() {
        if (this.H != 1) {
            FrameLayout frameLayout = this.c;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
            int e4 = e();
            if (e4 != layoutParams.topMargin) {
                layoutParams.topMargin = e4;
                frameLayout.requestLayout();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:97:0x0088, code lost:
    
        if (r0 != null) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void s(boolean r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.s(boolean, boolean):void");
    }

    public void setBoxBackgroundColor(int i4) {
        if (this.N != i4) {
            this.N = i4;
            this.z0 = i4;
            this.B0 = i4;
            this.C0 = i4;
            b();
        }
    }

    public void setBoxBackgroundColorResource(int i4) {
        setBoxBackgroundColor(x.a.a(getContext(), i4));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.z0 = defaultColor;
        this.N = defaultColor;
        this.A0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.B0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.C0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        b();
    }

    public void setBoxBackgroundMode(int i4) {
        if (i4 == this.H) {
            return;
        }
        this.H = i4;
        if (this.g != null) {
            h();
        }
    }

    public void setBoxStrokeColor(int i4) {
        if (this.f2052x0 != i4) {
            this.f2052x0 = i4;
            z();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        int defaultColor;
        if (!colorStateList.isStateful()) {
            if (this.f2052x0 != colorStateList.getDefaultColor()) {
                defaultColor = colorStateList.getDefaultColor();
            }
            z();
        } else {
            this.f2048v0 = colorStateList.getDefaultColor();
            this.D0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f2050w0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            defaultColor = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        }
        this.f2052x0 = defaultColor;
        z();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.f2054y0 != colorStateList) {
            this.f2054y0 = colorStateList;
            z();
        }
    }

    public void setBoxStrokeWidth(int i4) {
        this.K = i4;
        z();
    }

    public void setBoxStrokeWidthFocused(int i4) {
        this.L = i4;
        z();
    }

    public void setBoxStrokeWidthFocusedResource(int i4) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i4));
    }

    public void setBoxStrokeWidthResource(int i4) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i4));
    }

    public void setCounterEnabled(boolean z3) {
        if (this.f2029j != z3) {
            l lVar = this.f2027i;
            if (z3) {
                c0 c0Var = new c0(getContext(), null);
                this.f2035m = c0Var;
                c0Var.setId(2131231198);
                Typeface typeface = this.R;
                if (typeface != null) {
                    this.f2035m.setTypeface(typeface);
                }
                this.f2035m.setMaxLines(1);
                lVar.a(this.f2035m, 2);
                ((ViewGroup.MarginLayoutParams) this.f2035m.getLayoutParams()).setMarginStart(getResources().getDimensionPixelOffset(2131100009));
                o();
                if (this.f2035m != null) {
                    EditText editText = this.g;
                    n(editText == null ? 0 : editText.getText().length());
                }
            } else {
                lVar.i(this.f2035m, 2);
                this.f2035m = null;
            }
            this.f2029j = z3;
        }
    }

    public void setCounterMaxLength(int i4) {
        if (this.f2031k != i4) {
            if (i4 <= 0) {
                i4 = -1;
            }
            this.f2031k = i4;
            if (!this.f2029j || this.f2035m == null) {
                return;
            }
            EditText editText = this.g;
            n(editText == null ? 0 : editText.getText().length());
        }
    }

    public void setCounterOverflowTextAppearance(int i4) {
        if (this.f2037n != i4) {
            this.f2037n = i4;
            o();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.v != colorStateList) {
            this.v = colorStateList;
            o();
        }
    }

    public void setCounterTextAppearance(int i4) {
        if (this.o != i4) {
            this.o = i4;
            o();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.f2046u != colorStateList) {
            this.f2046u = colorStateList;
            o();
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f2045t0 = colorStateList;
        this.f2047u0 = colorStateList;
        if (this.g != null) {
            s(false, false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z3) {
        j(this, z3);
        super.setEnabled(z3);
    }

    public void setEndIconActivated(boolean z3) {
        this.f2024g0.setActivated(z3);
    }

    public void setEndIconCheckable(boolean z3) {
        this.f2024g0.setCheckable(z3);
    }

    public void setEndIconContentDescription(int i4) {
        setEndIconContentDescription(i4 != 0 ? getResources().getText(i4) : null);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        if (getEndIconContentDescription() != charSequence) {
            this.f2024g0.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(int i4) {
        setEndIconDrawable(i4 != 0 ? e.a.c(getContext(), i4) : null);
    }

    public void setEndIconDrawable(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f2024g0;
        checkableImageButton.setImageDrawable(drawable);
        k(checkableImageButton, this.f2028i0);
    }

    public void setEndIconMode(int i4) {
        int i5 = this.f2021e0;
        this.f2021e0 = i4;
        Iterator<g> it = this.f2026h0.iterator();
        while (it.hasNext()) {
            it.next().a(this, i5);
        }
        setEndIconVisible(i4 != 0);
        if (getEndIconDelegate().b(this.H)) {
            getEndIconDelegate().a();
            c();
        } else {
            throw new IllegalStateException("The current box background mode " + this.H + " is not supported by the end icon mode " + i4);
        }
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        View.OnLongClickListener onLongClickListener = this.f2040p0;
        CheckableImageButton checkableImageButton = this.f2024g0;
        checkableImageButton.setOnClickListener(onClickListener);
        l(checkableImageButton, onLongClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f2040p0 = onLongClickListener;
        CheckableImageButton checkableImageButton = this.f2024g0;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        l(checkableImageButton, onLongClickListener);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        if (this.f2028i0 != colorStateList) {
            this.f2028i0 = colorStateList;
            this.f2030j0 = true;
            c();
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        if (this.f2032k0 != mode) {
            this.f2032k0 = mode;
            this.f2034l0 = true;
            c();
        }
    }

    public void setEndIconVisible(boolean z3) {
        if (g() != z3) {
            this.f2024g0.setVisibility(z3 ? 0 : 8);
            x();
            p();
        }
    }

    public void setError(CharSequence charSequence) {
        l lVar = this.f2027i;
        if (!lVar.f3415k) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            lVar.h();
            return;
        }
        lVar.c();
        lVar.f3414j = charSequence;
        lVar.f3416l.setText(charSequence);
        int i4 = lVar.f3412h;
        if (i4 != 1) {
            lVar.f3413i = 1;
        }
        lVar.k(i4, lVar.f3413i, lVar.j(lVar.f3416l, charSequence));
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        l lVar = this.f2027i;
        lVar.f3417m = charSequence;
        c0 c0Var = lVar.f3416l;
        if (c0Var != null) {
            c0Var.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z3) {
        l lVar = this.f2027i;
        if (lVar.f3415k == z3) {
            return;
        }
        lVar.c();
        TextInputLayout textInputLayout = lVar.f3408b;
        if (z3) {
            c0 c0Var = new c0(lVar.f3407a, null);
            lVar.f3416l = c0Var;
            c0Var.setId(2131231199);
            lVar.f3416l.setTextAlignment(5);
            Typeface typeface = lVar.f3423u;
            if (typeface != null) {
                lVar.f3416l.setTypeface(typeface);
            }
            int i4 = lVar.f3418n;
            lVar.f3418n = i4;
            c0 c0Var2 = lVar.f3416l;
            if (c0Var2 != null) {
                textInputLayout.m(c0Var2, i4);
            }
            ColorStateList colorStateList = lVar.o;
            lVar.o = colorStateList;
            c0 c0Var3 = lVar.f3416l;
            if (c0Var3 != null && colorStateList != null) {
                c0Var3.setTextColor(colorStateList);
            }
            CharSequence charSequence = lVar.f3417m;
            lVar.f3417m = charSequence;
            c0 c0Var4 = lVar.f3416l;
            if (c0Var4 != null) {
                c0Var4.setContentDescription(charSequence);
            }
            lVar.f3416l.setVisibility(4);
            c0 c0Var5 = lVar.f3416l;
            WeakHashMap<View, String> weakHashMap = s.f2530a;
            c0Var5.setAccessibilityLiveRegion(1);
            lVar.a(lVar.f3416l, 0);
        } else {
            lVar.h();
            lVar.i(lVar.f3416l, 0);
            lVar.f3416l = null;
            textInputLayout.q();
            textInputLayout.z();
        }
        lVar.f3415k = z3;
    }

    public void setErrorIconDrawable(int i4) {
        setErrorIconDrawable(i4 != 0 ? e.a.c(getContext(), i4) : null);
        k(this.f2043r0, this.s0);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        View.OnLongClickListener onLongClickListener = this.q0;
        CheckableImageButton checkableImageButton = this.f2043r0;
        checkableImageButton.setOnClickListener(onClickListener);
        l(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.q0 = onLongClickListener;
        CheckableImageButton checkableImageButton = this.f2043r0;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        l(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        this.s0 = colorStateList;
        CheckableImageButton checkableImageButton = this.f2043r0;
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null) {
            drawable = a0.c.j(drawable).mutate();
            a0.c.h(drawable, colorStateList);
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        CheckableImageButton checkableImageButton = this.f2043r0;
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null) {
            drawable = a0.c.j(drawable).mutate();
            a0.c.i(drawable, mode);
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    public void setErrorTextAppearance(int i4) {
        l lVar = this.f2027i;
        lVar.f3418n = i4;
        c0 c0Var = lVar.f3416l;
        if (c0Var != null) {
            lVar.f3408b.m(c0Var, i4);
        }
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        l lVar = this.f2027i;
        lVar.o = colorStateList;
        c0 c0Var = lVar.f3416l;
        if (c0Var == null || colorStateList == null) {
            return;
        }
        c0Var.setTextColor(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z3) {
        if (this.G0 != z3) {
            this.G0 = z3;
            s(false, false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        l lVar = this.f2027i;
        if (isEmpty) {
            if (lVar.f3420q) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!lVar.f3420q) {
            setHelperTextEnabled(true);
        }
        lVar.c();
        lVar.f3419p = charSequence;
        lVar.f3421r.setText(charSequence);
        int i4 = lVar.f3412h;
        if (i4 != 2) {
            lVar.f3413i = 2;
        }
        lVar.k(i4, lVar.f3413i, lVar.j(lVar.f3421r, charSequence));
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        l lVar = this.f2027i;
        lVar.t = colorStateList;
        c0 c0Var = lVar.f3421r;
        if (c0Var == null || colorStateList == null) {
            return;
        }
        c0Var.setTextColor(colorStateList);
    }

    public void setHelperTextEnabled(boolean z3) {
        l lVar = this.f2027i;
        if (lVar.f3420q == z3) {
            return;
        }
        lVar.c();
        if (z3) {
            c0 c0Var = new c0(lVar.f3407a, null);
            lVar.f3421r = c0Var;
            c0Var.setId(2131231200);
            lVar.f3421r.setTextAlignment(5);
            Typeface typeface = lVar.f3423u;
            if (typeface != null) {
                lVar.f3421r.setTypeface(typeface);
            }
            lVar.f3421r.setVisibility(4);
            c0 c0Var2 = lVar.f3421r;
            WeakHashMap<View, String> weakHashMap = s.f2530a;
            c0Var2.setAccessibilityLiveRegion(1);
            int i4 = lVar.f3422s;
            lVar.f3422s = i4;
            c0 c0Var3 = lVar.f3421r;
            if (c0Var3 != null) {
                j0.g.e(c0Var3, i4);
            }
            ColorStateList colorStateList = lVar.t;
            lVar.t = colorStateList;
            c0 c0Var4 = lVar.f3421r;
            if (c0Var4 != null && colorStateList != null) {
                c0Var4.setTextColor(colorStateList);
            }
            lVar.a(lVar.f3421r, 1);
        } else {
            lVar.c();
            int i5 = lVar.f3412h;
            if (i5 == 2) {
                lVar.f3413i = 0;
            }
            lVar.k(i5, lVar.f3413i, lVar.j(lVar.f3421r, null));
            lVar.i(lVar.f3421r, 1);
            lVar.f3421r = null;
            TextInputLayout textInputLayout = lVar.f3408b;
            textInputLayout.q();
            textInputLayout.z();
        }
        lVar.f3420q = z3;
    }

    public void setHelperTextTextAppearance(int i4) {
        l lVar = this.f2027i;
        lVar.f3422s = i4;
        c0 c0Var = lVar.f3421r;
        if (c0Var != null) {
            j0.g.e(c0Var, i4);
        }
    }

    public void setHint(int i4) {
        setHint(i4 != 0 ? getResources().getText(i4) : null);
    }

    public void setHint(CharSequence charSequence) {
        if (this.A) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z3) {
        this.H0 = z3;
    }

    public void setHintEnabled(boolean z3) {
        if (z3 != this.A) {
            this.A = z3;
            if (z3) {
                CharSequence hint = this.g.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.B)) {
                        setHint(hint);
                    }
                    this.g.setHint((CharSequence) null);
                }
                this.C = true;
            } else {
                this.C = false;
                if (!TextUtils.isEmpty(this.B) && TextUtils.isEmpty(this.g.getHint())) {
                    this.g.setHint(this.B);
                }
                setHintInternal(null);
            }
            if (this.g != null) {
                r();
            }
        }
    }

    public void setHintTextAppearance(int i4) {
        i2.c cVar = this.F0;
        View view = cVar.f2685a;
        k2.d dVar = new k2.d(view.getContext(), i4);
        ColorStateList colorStateList = dVar.f2850a;
        if (colorStateList != null) {
            cVar.f2694l = colorStateList;
        }
        float f4 = dVar.f2858k;
        if (f4 != 0.0f) {
            cVar.f2692j = f4;
        }
        ColorStateList colorStateList2 = dVar.f2851b;
        if (colorStateList2 != null) {
            cVar.L = colorStateList2;
        }
        cVar.J = dVar.f2854f;
        cVar.K = dVar.g;
        cVar.I = dVar.f2855h;
        cVar.M = dVar.f2857j;
        k2.a aVar = cVar.v;
        if (aVar != null) {
            aVar.f2849e = true;
        }
        i2.b bVar = new i2.b(cVar);
        dVar.a();
        cVar.v = new k2.a(bVar, dVar.f2861n);
        dVar.b(view.getContext(), cVar.v);
        cVar.h();
        this.f2047u0 = cVar.f2694l;
        if (this.g != null) {
            s(false, false);
            r();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f2047u0 != colorStateList) {
            if (this.f2045t0 == null) {
                this.F0.i(colorStateList);
            }
            this.f2047u0 = colorStateList;
            if (this.g != null) {
                s(false, false);
            }
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i4) {
        setPasswordVisibilityToggleContentDescription(i4 != 0 ? getResources().getText(i4) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f2024g0.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i4) {
        setPasswordVisibilityToggleDrawable(i4 != 0 ? e.a.c(getContext(), i4) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f2024g0.setImageDrawable(drawable);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z3) {
        if (z3 && this.f2021e0 != 1) {
            setEndIconMode(1);
        } else {
            if (z3) {
                return;
            }
            setEndIconMode(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        this.f2028i0 = colorStateList;
        this.f2030j0 = true;
        c();
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        this.f2032k0 = mode;
        this.f2034l0 = true;
        c();
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.f2041q && TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f2041q) {
                setPlaceholderTextEnabled(true);
            }
            this.f2039p = charSequence;
        }
        EditText editText = this.g;
        t(editText != null ? editText.getText().length() : 0);
    }

    public void setPlaceholderTextAppearance(int i4) {
        this.t = i4;
        c0 c0Var = this.f2042r;
        if (c0Var != null) {
            j0.g.e(c0Var, i4);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.f2044s != colorStateList) {
            this.f2044s = colorStateList;
            c0 c0Var = this.f2042r;
            if (c0Var == null || colorStateList == null) {
                return;
            }
            c0Var.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        this.f2049w = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f2051x.setText(charSequence);
        v();
    }

    public void setPrefixTextAppearance(int i4) {
        j0.g.e(this.f2051x, i4);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.f2051x.setTextColor(colorStateList);
    }

    public void setStartIconCheckable(boolean z3) {
        this.S.setCheckable(z3);
    }

    public void setStartIconContentDescription(int i4) {
        setStartIconContentDescription(i4 != 0 ? getResources().getText(i4) : null);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        if (getStartIconContentDescription() != charSequence) {
            this.S.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(int i4) {
        setStartIconDrawable(i4 != 0 ? e.a.c(getContext(), i4) : null);
    }

    public void setStartIconDrawable(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.S;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            setStartIconVisible(true);
            k(checkableImageButton, this.T);
        } else {
            setStartIconVisible(false);
            setStartIconOnClickListener(null);
            setStartIconOnLongClickListener(null);
            setStartIconContentDescription((CharSequence) null);
        }
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        View.OnLongClickListener onLongClickListener = this.f2017c0;
        CheckableImageButton checkableImageButton = this.S;
        checkableImageButton.setOnClickListener(onClickListener);
        l(checkableImageButton, onLongClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f2017c0 = onLongClickListener;
        CheckableImageButton checkableImageButton = this.S;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        l(checkableImageButton, onLongClickListener);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        if (this.T != colorStateList) {
            this.T = colorStateList;
            this.U = true;
            d(this.S, true, colorStateList, this.W, this.V);
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        if (this.V != mode) {
            this.V = mode;
            this.W = true;
            d(this.S, this.U, this.T, true, mode);
        }
    }

    public void setStartIconVisible(boolean z3) {
        CheckableImageButton checkableImageButton = this.S;
        if ((checkableImageButton.getVisibility() == 0) != z3) {
            checkableImageButton.setVisibility(z3 ? 0 : 8);
            u();
            p();
        }
    }

    public void setSuffixText(CharSequence charSequence) {
        this.f2053y = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f2055z.setText(charSequence);
        y();
    }

    public void setSuffixTextAppearance(int i4) {
        j0.g.e(this.f2055z, i4);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.f2055z.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(e eVar) {
        EditText editText = this.g;
        if (editText != null) {
            s.r(editText, eVar);
        }
    }

    public void setTypeface(Typeface typeface) {
        boolean z3;
        if (typeface != this.R) {
            this.R = typeface;
            i2.c cVar = this.F0;
            k2.a aVar = cVar.v;
            boolean z4 = true;
            if (aVar != null) {
                aVar.f2849e = true;
            }
            if (cVar.f2700s != typeface) {
                cVar.f2700s = typeface;
                z3 = true;
            } else {
                z3 = false;
            }
            if (cVar.t != typeface) {
                cVar.t = typeface;
            } else {
                z4 = false;
            }
            if (z3 || z4) {
                cVar.h();
            }
            l lVar = this.f2027i;
            if (typeface != lVar.f3423u) {
                lVar.f3423u = typeface;
                c0 c0Var = lVar.f3416l;
                if (c0Var != null) {
                    c0Var.setTypeface(typeface);
                }
                c0 c0Var2 = lVar.f3421r;
                if (c0Var2 != null) {
                    c0Var2.setTypeface(typeface);
                }
            }
            c0 c0Var3 = this.f2035m;
            if (c0Var3 != null) {
                c0Var3.setTypeface(typeface);
            }
        }
    }

    public final void t(int i4) {
        if (i4 != 0 || this.E0) {
            c0 c0Var = this.f2042r;
            if (c0Var == null || !this.f2041q) {
                return;
            }
            c0Var.setText((CharSequence) null);
            this.f2042r.setVisibility(4);
            return;
        }
        c0 c0Var2 = this.f2042r;
        if (c0Var2 == null || !this.f2041q) {
            return;
        }
        c0Var2.setText(this.f2039p);
        this.f2042r.setVisibility(0);
        this.f2042r.bringToFront();
    }

    public final void u() {
        if (this.g == null) {
            return;
        }
        int i4 = 0;
        if (!(this.S.getVisibility() == 0)) {
            EditText editText = this.g;
            WeakHashMap<View, String> weakHashMap = s.f2530a;
            i4 = editText.getPaddingStart();
        }
        c0 c0Var = this.f2051x;
        int compoundPaddingTop = this.g.getCompoundPaddingTop();
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(2131099833);
        int compoundPaddingBottom = this.g.getCompoundPaddingBottom();
        WeakHashMap<View, String> weakHashMap2 = s.f2530a;
        c0Var.setPaddingRelative(i4, compoundPaddingTop, dimensionPixelSize, compoundPaddingBottom);
    }

    public final void v() {
        this.f2051x.setVisibility((this.f2049w == null || this.E0) ? 8 : 0);
        p();
    }

    public final void w(boolean z3, boolean z4) {
        int defaultColor = this.f2054y0.getDefaultColor();
        int colorForState = this.f2054y0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.f2054y0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z3) {
            this.M = colorForState2;
        } else if (z4) {
            this.M = colorForState;
        } else {
            this.M = defaultColor;
        }
    }

    public final void x() {
        if (this.g == null) {
            return;
        }
        int i4 = 0;
        if (!g()) {
            if (!(this.f2043r0.getVisibility() == 0)) {
                EditText editText = this.g;
                WeakHashMap<View, String> weakHashMap = s.f2530a;
                i4 = editText.getPaddingEnd();
            }
        }
        c0 c0Var = this.f2055z;
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(2131099833);
        int paddingTop = this.g.getPaddingTop();
        int paddingBottom = this.g.getPaddingBottom();
        WeakHashMap<View, String> weakHashMap2 = s.f2530a;
        c0Var.setPaddingRelative(dimensionPixelSize, paddingTop, i4, paddingBottom);
    }

    public final void y() {
        c0 c0Var = this.f2055z;
        int visibility = c0Var.getVisibility();
        boolean z3 = (this.f2053y == null || this.E0) ? false : true;
        c0Var.setVisibility(z3 ? 0 : 8);
        if (visibility != c0Var.getVisibility()) {
            getEndIconDelegate().c(z3);
        }
        p();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void z() {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.z():void");
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f2043r0.setImageDrawable(drawable);
        setErrorIconVisible(drawable != null && this.f2027i.f3415k);
    }
}
