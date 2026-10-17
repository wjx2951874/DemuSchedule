package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.b;
import g0.s;
import java.util.HashMap;
import java.util.WeakHashMap;
import n2.g;
import n2.i;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class c extends ConstraintLayout {

    /* renamed from: u, reason: collision with root package name */
    public final a f2109u;
    public int v;

    /* renamed from: w, reason: collision with root package name */
    public n2.f f2110w;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            c.this.h();
        }
    }

    public c(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public c(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        LayoutInflater.from(context).inflate(2131427394, this);
        n2.f fVar = new n2.f();
        this.f2110w = fVar;
        g gVar = new g(0.5f);
        i iVar = fVar.c.f3102a;
        iVar.getClass();
        i.a aVar = new i.a(iVar);
        aVar.f3134e = gVar;
        aVar.f3135f = gVar;
        aVar.g = gVar;
        aVar.f3136h = gVar;
        fVar.setShapeAppearanceModel(new i(aVar));
        this.f2110w.j(ColorStateList.valueOf(-1));
        n2.f fVar2 = this.f2110w;
        WeakHashMap<View, String> weakHashMap = s.f2530a;
        setBackground(fVar2);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.navigation.s.s0, i4, 0);
        this.v = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f2109u = new a();
        obtainStyledAttributes.recycle();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void addView(View view, int i4, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i4, layoutParams);
        if (view.getId() == -1) {
            WeakHashMap<View, String> weakHashMap = s.f2530a;
            view.setId(View.generateViewId());
        }
        Handler handler = getHandler();
        if (handler != null) {
            a aVar = this.f2109u;
            handler.removeCallbacks(aVar);
            handler.post(aVar);
        }
    }

    public final void h() {
        int childCount = getChildCount();
        int i4 = 1;
        for (int i5 = 0; i5 < childCount; i5++) {
            if ("skip".equals(getChildAt(i5).getTag())) {
                i4++;
            }
        }
        androidx.constraintlayout.widget.b bVar = new androidx.constraintlayout.widget.b();
        bVar.b(this);
        float f4 = 0.0f;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getId() != 2131230862 && !"skip".equals(childAt.getTag())) {
                int id = childAt.getId();
                int i7 = this.v;
                HashMap<Integer, b.a> hashMap = bVar.c;
                if (!hashMap.containsKey(Integer.valueOf(id))) {
                    hashMap.put(Integer.valueOf(id), new b.a());
                }
                b.C0006b c0006b = hashMap.get(Integer.valueOf(id)).f713d;
                c0006b.f743w = 2131230862;
                c0006b.f744x = i7;
                c0006b.f745y = f4;
                f4 = (360.0f / (childCount - i4)) + f4;
            }
        }
        bVar.a(this);
        setConstraintSet(null);
        requestLayout();
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        h();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        Handler handler = getHandler();
        if (handler != null) {
            a aVar = this.f2109u;
            handler.removeCallbacks(aVar);
            handler.post(aVar);
        }
    }

    @Override // android.view.View
    public final void setBackgroundColor(int i4) {
        this.f2110w.j(ColorStateList.valueOf(i4));
    }
}
