package com.google.android.material.textfield;

import android.R;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.LinearInterpolator;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import com.google.android.material.textfield.TextInputLayout;
import g0.s;
import i2.m;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import n2.f;
import n2.i;
import q2.g;
import q2.h;
import q2.i;
import q2.j;
import q2.k;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b extends k {

    /* renamed from: q, reason: collision with root package name */
    public static final boolean f2071q;

    /* renamed from: d, reason: collision with root package name */
    public final a f2072d;

    /* renamed from: e, reason: collision with root package name */
    public final ViewOnFocusChangeListenerC0026b f2073e;

    /* renamed from: f, reason: collision with root package name */
    public final c f2074f;
    public final d g;

    /* renamed from: h, reason: collision with root package name */
    @SuppressLint({"ClickableViewAccessibility"})
    public final e f2075h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f2076i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f2077j;

    /* renamed from: k, reason: collision with root package name */
    public long f2078k;

    /* renamed from: l, reason: collision with root package name */
    public StateListDrawable f2079l;

    /* renamed from: m, reason: collision with root package name */
    public n2.f f2080m;

    /* renamed from: n, reason: collision with root package name */
    public AccessibilityManager f2081n;
    public ValueAnimator o;

    /* renamed from: p, reason: collision with root package name */
    public ValueAnimator f2082p;

    public class a extends m {

        /* renamed from: com.google.android.material.textfield.b$a$a, reason: collision with other inner class name */
        public class RunnableC0025a implements Runnable {
            public final /* synthetic */ AutoCompleteTextView c;

            public RunnableC0025a(AutoCompleteTextView autoCompleteTextView) {
                this.c = autoCompleteTextView;
            }

            @Override // java.lang.Runnable
            public final void run() {
                boolean isPopupShowing = this.c.isPopupShowing();
                a aVar = a.this;
                b bVar = b.this;
                boolean z3 = b.f2071q;
                bVar.g(isPopupShowing);
                b.this.f2076i = isPopupShowing;
            }
        }

        public a() {
        }

        @Override // i2.m, android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            b bVar = b.this;
            EditText editText = bVar.f3405a.getEditText();
            if (!(editText instanceof AutoCompleteTextView)) {
                throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
            }
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
            if (bVar.f2081n.isTouchExplorationEnabled()) {
                if ((autoCompleteTextView.getKeyListener() != null) && !bVar.c.hasFocus()) {
                    autoCompleteTextView.dismissDropDown();
                }
            }
            autoCompleteTextView.post(new RunnableC0025a(autoCompleteTextView));
        }
    }

    /* renamed from: com.google.android.material.textfield.b$b, reason: collision with other inner class name */
    public class ViewOnFocusChangeListenerC0026b implements View.OnFocusChangeListener {
        public ViewOnFocusChangeListenerC0026b() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public final void onFocusChange(View view, boolean z3) {
            b bVar = b.this;
            bVar.f3405a.setEndIconActivated(z3);
            if (z3) {
                return;
            }
            bVar.g(false);
            bVar.f2076i = false;
        }
    }

    public class c extends TextInputLayout.e {
        public c(TextInputLayout textInputLayout) {
            super(textInputLayout);
        }

        @Override // com.google.android.material.textfield.TextInputLayout.e, g0.a
        public final void d(View view, h0.d dVar) {
            super.d(view, dVar);
            boolean z3 = true;
            if (!(b.this.f3405a.getEditText().getKeyListener() != null)) {
                dVar.h(Spinner.class.getName());
            }
            int i4 = Build.VERSION.SDK_INT;
            AccessibilityNodeInfo accessibilityNodeInfo = dVar.f2572a;
            if (i4 >= 26) {
                z3 = accessibilityNodeInfo.isShowingHintText();
            } else {
                Bundle extras = accessibilityNodeInfo.getExtras();
                if (extras == null || (extras.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & 4) != 4) {
                    z3 = false;
                }
            }
            if (z3) {
                dVar.j(null);
            }
        }

        @Override // g0.a
        public final void e(View view, AccessibilityEvent accessibilityEvent) {
            super.e(view, accessibilityEvent);
            b bVar = b.this;
            EditText editText = bVar.f3405a.getEditText();
            if (!(editText instanceof AutoCompleteTextView)) {
                throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
            }
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
            if (accessibilityEvent.getEventType() == 1 && bVar.f2081n.isTouchExplorationEnabled()) {
                if (bVar.f3405a.getEditText().getKeyListener() != null) {
                    return;
                }
                b.d(bVar, autoCompleteTextView);
            }
        }
    }

    public class d implements TextInputLayout.f {
        public d() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.f
        public final void a(TextInputLayout textInputLayout) {
            Drawable drawable;
            EditText editText = textInputLayout.getEditText();
            if (!(editText instanceof AutoCompleteTextView)) {
                throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
            }
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
            boolean z3 = b.f2071q;
            b bVar = b.this;
            if (z3) {
                int boxBackgroundMode = bVar.f3405a.getBoxBackgroundMode();
                if (boxBackgroundMode == 2) {
                    drawable = bVar.f2080m;
                } else if (boxBackgroundMode == 1) {
                    drawable = bVar.f2079l;
                }
                autoCompleteTextView.setDropDownBackgroundDrawable(drawable);
            } else {
                bVar.getClass();
            }
            b.e(bVar, autoCompleteTextView);
            autoCompleteTextView.setOnTouchListener(new h(bVar, autoCompleteTextView));
            autoCompleteTextView.setOnFocusChangeListener(bVar.f2073e);
            if (z3) {
                autoCompleteTextView.setOnDismissListener(new i(bVar));
            }
            autoCompleteTextView.setThreshold(0);
            a aVar = bVar.f2072d;
            autoCompleteTextView.removeTextChangedListener(aVar);
            autoCompleteTextView.addTextChangedListener(aVar);
            textInputLayout.setEndIconCheckable(true);
            textInputLayout.setErrorIconDrawable((Drawable) null);
            if (!(autoCompleteTextView.getKeyListener() != null)) {
                WeakHashMap<View, String> weakHashMap = s.f2530a;
                bVar.c.setImportantForAccessibility(2);
            }
            textInputLayout.setTextInputAccessibilityDelegate(bVar.f2074f);
            textInputLayout.setEndIconVisible(true);
        }
    }

    public class e implements TextInputLayout.g {

        public class a implements Runnable {
            public final /* synthetic */ AutoCompleteTextView c;

            public a(AutoCompleteTextView autoCompleteTextView) {
                this.c = autoCompleteTextView;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.c.removeTextChangedListener(b.this.f2072d);
            }
        }

        public e() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.g
        public final void a(TextInputLayout textInputLayout, int i4) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) textInputLayout.getEditText();
            if (autoCompleteTextView == null || i4 != 3) {
                return;
            }
            autoCompleteTextView.post(new a(autoCompleteTextView));
            if (autoCompleteTextView.getOnFocusChangeListener() == b.this.f2073e) {
                autoCompleteTextView.setOnFocusChangeListener(null);
            }
            autoCompleteTextView.setOnTouchListener(null);
            if (b.f2071q) {
                autoCompleteTextView.setOnDismissListener(null);
            }
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            b bVar = b.this;
            b.d(bVar, (AutoCompleteTextView) bVar.f3405a.getEditText());
        }
    }

    static {
        f2071q = Build.VERSION.SDK_INT >= 21;
    }

    public b(TextInputLayout textInputLayout) {
        super(textInputLayout);
        this.f2072d = new a();
        this.f2073e = new ViewOnFocusChangeListenerC0026b();
        this.f2074f = new c(textInputLayout);
        this.g = new d();
        this.f2075h = new e();
        this.f2076i = false;
        this.f2077j = false;
        this.f2078k = Long.MAX_VALUE;
    }

    public static void d(b bVar, AutoCompleteTextView autoCompleteTextView) {
        if (autoCompleteTextView == null) {
            bVar.getClass();
            return;
        }
        bVar.getClass();
        long currentTimeMillis = System.currentTimeMillis() - bVar.f2078k;
        if (currentTimeMillis < 0 || currentTimeMillis > 300) {
            bVar.f2076i = false;
        }
        if (bVar.f2076i) {
            bVar.f2076i = false;
            return;
        }
        if (f2071q) {
            bVar.g(!bVar.f2077j);
        } else {
            bVar.f2077j = !bVar.f2077j;
            bVar.c.toggle();
        }
        if (!bVar.f2077j) {
            autoCompleteTextView.dismissDropDown();
        } else {
            autoCompleteTextView.requestFocus();
            autoCompleteTextView.showDropDown();
        }
    }

    public static void e(b bVar, AutoCompleteTextView autoCompleteTextView) {
        LayerDrawable layerDrawable;
        bVar.getClass();
        if (autoCompleteTextView.getKeyListener() != null) {
            return;
        }
        TextInputLayout textInputLayout = bVar.f3405a;
        int boxBackgroundMode = textInputLayout.getBoxBackgroundMode();
        n2.f boxBackground = textInputLayout.getBoxBackground();
        int u3 = androidx.navigation.s.u(autoCompleteTextView, 2130903227);
        int[][] iArr = {new int[]{R.attr.state_pressed}, new int[0]};
        boolean z3 = f2071q;
        if (boxBackgroundMode == 2) {
            int u4 = androidx.navigation.s.u(autoCompleteTextView, 2130903242);
            n2.f fVar = new n2.f(boxBackground.c.f3102a);
            int w3 = androidx.navigation.s.w(u3, u4, 0.1f);
            fVar.j(new ColorStateList(iArr, new int[]{w3, 0}));
            if (z3) {
                fVar.setTint(u4);
                ColorStateList colorStateList = new ColorStateList(iArr, new int[]{w3, u4});
                n2.f fVar2 = new n2.f(boxBackground.c.f3102a);
                fVar2.setTint(-1);
                layerDrawable = new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, fVar, fVar2), boxBackground});
            } else {
                layerDrawable = new LayerDrawable(new Drawable[]{fVar, boxBackground});
            }
            WeakHashMap<View, String> weakHashMap = s.f2530a;
            autoCompleteTextView.setBackground(layerDrawable);
            return;
        }
        if (boxBackgroundMode == 1) {
            int boxBackgroundColor = textInputLayout.getBoxBackgroundColor();
            int[] iArr2 = {androidx.navigation.s.w(u3, boxBackgroundColor, 0.1f), boxBackgroundColor};
            if (z3) {
                RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(iArr, iArr2), boxBackground, boxBackground);
                WeakHashMap<View, String> weakHashMap2 = s.f2530a;
                autoCompleteTextView.setBackground(rippleDrawable);
                return;
            }
            n2.f fVar3 = new n2.f(boxBackground.c.f3102a);
            fVar3.j(new ColorStateList(iArr, iArr2));
            LayerDrawable layerDrawable2 = new LayerDrawable(new Drawable[]{boxBackground, fVar3});
            WeakHashMap<View, String> weakHashMap3 = s.f2530a;
            int paddingStart = autoCompleteTextView.getPaddingStart();
            int paddingTop = autoCompleteTextView.getPaddingTop();
            int paddingEnd = autoCompleteTextView.getPaddingEnd();
            int paddingBottom = autoCompleteTextView.getPaddingBottom();
            autoCompleteTextView.setBackground(layerDrawable2);
            autoCompleteTextView.setPaddingRelative(paddingStart, paddingTop, paddingEnd, paddingBottom);
        }
    }

    @Override // q2.k
    public final void a() {
        Context context = this.f3406b;
        float dimensionPixelOffset = context.getResources().getDimensionPixelOffset(2131099986);
        float dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(2131099930);
        int dimensionPixelOffset3 = context.getResources().getDimensionPixelOffset(2131099932);
        n2.f f4 = f(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        n2.f f5 = f(0.0f, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        this.f2080m = f4;
        StateListDrawable stateListDrawable = new StateListDrawable();
        this.f2079l = stateListDrawable;
        stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, f4);
        this.f2079l.addState(new int[0], f5);
        Drawable c4 = e.a.c(context, f2071q ? 2131165320 : 2131165321);
        TextInputLayout textInputLayout = this.f3405a;
        textInputLayout.setEndIconDrawable(c4);
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(2131755049));
        textInputLayout.setEndIconOnClickListener(new f());
        LinkedHashSet<TextInputLayout.f> linkedHashSet = textInputLayout.f2019d0;
        d dVar = this.g;
        linkedHashSet.add(dVar);
        if (textInputLayout.g != null) {
            dVar.a(textInputLayout);
        }
        textInputLayout.f2026h0.add(this.f2075h);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        LinearInterpolator linearInterpolator = q1.a.f3380a;
        ofFloat.setInterpolator(linearInterpolator);
        ofFloat.setDuration(67);
        ofFloat.addUpdateListener(new g(this));
        this.f2082p = ofFloat;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat2.setInterpolator(linearInterpolator);
        ofFloat2.setDuration(50);
        ofFloat2.addUpdateListener(new g(this));
        this.o = ofFloat2;
        ofFloat2.addListener(new j(this));
        this.f2081n = (AccessibilityManager) context.getSystemService("accessibility");
    }

    @Override // q2.k
    public final boolean b(int i4) {
        return i4 != 0;
    }

    public final n2.f f(float f4, float f5, float f6, int i4) {
        i.a aVar = new i.a();
        aVar.f3134e = new n2.a(f4);
        aVar.f3135f = new n2.a(f4);
        aVar.f3136h = new n2.a(f5);
        aVar.g = new n2.a(f5);
        n2.i iVar = new n2.i(aVar);
        Paint paint = n2.f.f3083y;
        String simpleName = n2.f.class.getSimpleName();
        Context context = this.f3406b;
        int b4 = k2.b.b(context, 2130903242, simpleName);
        n2.f fVar = new n2.f();
        fVar.h(context);
        fVar.j(ColorStateList.valueOf(b4));
        fVar.i(f6);
        fVar.setShapeAppearanceModel(iVar);
        f.b bVar = fVar.c;
        if (bVar.f3107h == null) {
            bVar.f3107h = new Rect();
        }
        fVar.c.f3107h.set(0, i4, 0, i4);
        fVar.invalidateSelf();
        return fVar;
    }

    public final void g(boolean z3) {
        if (this.f2077j != z3) {
            this.f2077j = z3;
            this.f2082p.cancel();
            this.o.start();
        }
    }
}
