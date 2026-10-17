package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.view.View;
import android.widget.TextView;
import java.util.WeakHashMap;
import n2.f;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final Rect f1901a;

    /* renamed from: b, reason: collision with root package name */
    public final ColorStateList f1902b;
    public final ColorStateList c;

    /* renamed from: d, reason: collision with root package name */
    public final ColorStateList f1903d;

    /* renamed from: e, reason: collision with root package name */
    public final int f1904e;

    /* renamed from: f, reason: collision with root package name */
    public final n2.i f1905f;

    public b(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i4, n2.i iVar, Rect rect) {
        androidx.navigation.s.l(rect.left);
        androidx.navigation.s.l(rect.top);
        androidx.navigation.s.l(rect.right);
        androidx.navigation.s.l(rect.bottom);
        this.f1901a = rect;
        this.f1902b = colorStateList2;
        this.c = colorStateList;
        this.f1903d = colorStateList3;
        this.f1904e = i4;
        this.f1905f = iVar;
    }

    public static b a(Context context, int i4) {
        if (!(i4 != 0)) {
            throw new IllegalArgumentException("Cannot create a CalendarItemStyle with a styleResId of 0");
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i4, androidx.navigation.s.f1213l0);
        Rect rect = new Rect(obtainStyledAttributes.getDimensionPixelOffset(0, 0), obtainStyledAttributes.getDimensionPixelOffset(2, 0), obtainStyledAttributes.getDimensionPixelOffset(1, 0), obtainStyledAttributes.getDimensionPixelOffset(3, 0));
        ColorStateList a4 = k2.c.a(context, obtainStyledAttributes, 4);
        ColorStateList a5 = k2.c.a(context, obtainStyledAttributes, 9);
        ColorStateList a6 = k2.c.a(context, obtainStyledAttributes, 7);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(8, 0);
        n2.i iVar = new n2.i(n2.i.a(context, obtainStyledAttributes.getResourceId(5, 0), obtainStyledAttributes.getResourceId(6, 0), new n2.a(0)));
        obtainStyledAttributes.recycle();
        return new b(a4, a5, a6, dimensionPixelSize, iVar, rect);
    }

    public final void b(TextView textView) {
        n2.f fVar = new n2.f();
        n2.f fVar2 = new n2.f();
        n2.i iVar = this.f1905f;
        fVar.setShapeAppearanceModel(iVar);
        fVar2.setShapeAppearanceModel(iVar);
        fVar.j(this.c);
        fVar.c.f3110k = this.f1904e;
        fVar.invalidateSelf();
        f.b bVar = fVar.c;
        ColorStateList colorStateList = bVar.f3104d;
        ColorStateList colorStateList2 = this.f1903d;
        if (colorStateList != colorStateList2) {
            bVar.f3104d = colorStateList2;
            fVar.onStateChange(fVar.getState());
        }
        ColorStateList colorStateList3 = this.f1902b;
        textView.setTextColor(colorStateList3);
        Drawable rippleDrawable = Build.VERSION.SDK_INT >= 21 ? new RippleDrawable(colorStateList3.withAlpha(30), fVar, fVar2) : fVar;
        Rect rect = this.f1901a;
        InsetDrawable insetDrawable = new InsetDrawable(rippleDrawable, rect.left, rect.top, rect.right, rect.bottom);
        WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
        textView.setBackground(insetDrawable);
    }
}
