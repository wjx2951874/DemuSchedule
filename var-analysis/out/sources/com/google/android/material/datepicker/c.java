package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final b f1907a;

    /* renamed from: b, reason: collision with root package name */
    public final b f1908b;
    public final b c;

    /* renamed from: d, reason: collision with root package name */
    public final b f1909d;

    /* renamed from: e, reason: collision with root package name */
    public final b f1910e;

    /* renamed from: f, reason: collision with root package name */
    public final b f1911f;
    public final b g;

    public c(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(k2.b.b(context, 2130903606, g.class.getCanonicalName()), androidx.navigation.s.f1211k0);
        this.f1907a = b.a(context, obtainStyledAttributes.getResourceId(3, 0));
        this.g = b.a(context, obtainStyledAttributes.getResourceId(1, 0));
        this.f1908b = b.a(context, obtainStyledAttributes.getResourceId(2, 0));
        this.c = b.a(context, obtainStyledAttributes.getResourceId(4, 0));
        ColorStateList a4 = k2.c.a(context, obtainStyledAttributes, 6);
        this.f1909d = b.a(context, obtainStyledAttributes.getResourceId(8, 0));
        this.f1910e = b.a(context, obtainStyledAttributes.getResourceId(7, 0));
        this.f1911f = b.a(context, obtainStyledAttributes.getResourceId(9, 0));
        new Paint().setColor(a4.getDefaultColor());
        obtainStyledAttributes.recycle();
    }
}
