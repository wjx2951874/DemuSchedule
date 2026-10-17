package com.google.android.material.timepicker;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.navigation.s;
import com.google.android.material.timepicker.ClockHandView;
import h0.d;
import java.util.Arrays;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
class ClockFaceView extends c implements ClockHandView.a {
    public final SparseArray<TextView> A;
    public final b B;
    public final int[] C;
    public final float[] D;
    public final int E;
    public String[] F;
    public float G;
    public final ColorStateList H;

    /* renamed from: x, reason: collision with root package name */
    public final ClockHandView f2096x;

    /* renamed from: y, reason: collision with root package name */
    public final Rect f2097y;

    /* renamed from: z, reason: collision with root package name */
    public final RectF f2098z;

    public ClockFaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130903611);
        this.f2097y = new Rect();
        this.f2098z = new RectF();
        SparseArray<TextView> sparseArray = new SparseArray<>();
        this.A = sparseArray;
        this.D = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.f1194b0, 2130903611, 2131821249);
        Resources resources = getResources();
        ColorStateList a4 = k2.c.a(context, obtainStyledAttributes, 1);
        this.H = a4;
        LayoutInflater.from(context).inflate(2131427393, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(2131230996);
        this.f2096x = clockHandView;
        this.E = resources.getDimensionPixelSize(2131099811);
        int colorForState = a4.getColorForState(new int[]{R.attr.state_selected}, a4.getDefaultColor());
        this.C = new int[]{colorForState, colorForState, a4.getDefaultColor()};
        clockHandView.c.add(this);
        int defaultColor = e.a.b(context, 2131034253).getDefaultColor();
        ColorStateList a5 = k2.c.a(context, obtainStyledAttributes, 0);
        setBackgroundColor(a5 != null ? a5.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new a(this));
        setFocusable(true);
        obtainStyledAttributes.recycle();
        this.B = new b(this);
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        this.F = strArr;
        LayoutInflater from = LayoutInflater.from(getContext());
        int size = sparseArray.size();
        for (int i4 = 0; i4 < Math.max(this.F.length, size); i4++) {
            TextView textView = sparseArray.get(i4);
            if (i4 >= this.F.length) {
                removeView(textView);
                sparseArray.remove(i4);
            } else {
                if (textView == null) {
                    textView = (TextView) from.inflate(2131427392, (ViewGroup) this, false);
                    sparseArray.put(i4, textView);
                    addView(textView);
                }
                textView.setVisibility(0);
                textView.setText(this.F[i4]);
                textView.setTag(2131231012, Integer.valueOf(i4));
                g0.s.r(textView, this.B);
                textView.setTextColor(this.H);
            }
        }
    }

    @Override // com.google.android.material.timepicker.ClockHandView.a
    public final void a(float f4) {
        if (Math.abs(this.G - f4) > 0.001f) {
            this.G = f4;
            i();
        }
    }

    public final void i() {
        RectF rectF = this.f2096x.g;
        int i4 = 0;
        while (true) {
            SparseArray<TextView> sparseArray = this.A;
            if (i4 >= sparseArray.size()) {
                return;
            }
            TextView textView = sparseArray.get(i4);
            if (textView != null) {
                Rect rect = this.f2097y;
                textView.getDrawingRect(rect);
                rect.offset(textView.getPaddingLeft(), textView.getPaddingTop());
                offsetDescendantRectToMyCoords(textView, rect);
                RectF rectF2 = this.f2098z;
                rectF2.set(rect);
                textView.getPaint().setShader(!RectF.intersects(rectF, rectF2) ? null : new RadialGradient(rectF.centerX() - rectF2.left, rectF.centerY() - rectF2.top, 0.5f * rectF.width(), this.C, this.D, Shader.TileMode.CLAMP));
                textView.invalidate();
            }
            i4++;
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) d.b.a(1, this.F.length, 1).f2584a);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i4, int i5, int i6, int i7) {
        super.onLayout(z3, i4, i5, i6, i7);
        i();
    }
}
