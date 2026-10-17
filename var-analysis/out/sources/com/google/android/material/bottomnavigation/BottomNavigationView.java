package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.StateSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.a1;
import androidx.navigation.s;
import i2.n;
import i2.o;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import v1.e;
import v1.f;
import v1.g;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class BottomNavigationView extends FrameLayout {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f1773i = 0;
    public final v1.c c;

    /* renamed from: d, reason: collision with root package name */
    public final e f1774d;

    /* renamed from: e, reason: collision with root package name */
    public final f f1775e;

    /* renamed from: f, reason: collision with root package name */
    public ColorStateList f1776f;
    public i.f g;

    /* renamed from: h, reason: collision with root package name */
    public b f1777h;

    public interface a {
    }

    public interface b {
    }

    public static class c extends l0.a {
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* renamed from: e, reason: collision with root package name */
        public Bundle f1778e;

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
            this.f1778e = parcel.readBundle(classLoader == null ? c.class.getClassLoader() : classLoader);
        }

        public c(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // l0.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i4) {
            parcel.writeParcelable(this.c, i4);
            parcel.writeBundle(this.f1778e);
        }
    }

    public BottomNavigationView(Context context, AttributeSet attributeSet) {
        super(r2.a.a(context, attributeSet, 2130903134, 2131821135), attributeSet, 2130903134);
        f fVar = new f();
        this.f1775e = fVar;
        Context context2 = getContext();
        v1.c cVar = new v1.c(context2);
        this.c = cVar;
        e eVar = new e(context2);
        this.f1774d = eVar;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        eVar.setLayoutParams(layoutParams);
        fVar.c = eVar;
        fVar.f3817e = 1;
        eVar.setPresenter(fVar);
        cVar.b(fVar, cVar.f190a);
        getContext();
        fVar.c.B = cVar;
        int[] iArr = s.X;
        n.a(context2, attributeSet, 2130903134, 2131821135);
        n.b(context2, attributeSet, iArr, 2130903134, 2131821135, 8, 7);
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, 2130903134, 2131821135);
        a1 a1Var = new a1(context2, obtainStyledAttributes);
        eVar.setIconTintList(a1Var.l(5) ? a1Var.b(5) : eVar.b());
        setItemIconSize(a1Var.d(4, getResources().getDimensionPixelSize(2131099752)));
        if (a1Var.l(8)) {
            setItemTextAppearanceInactive(a1Var.i(8, 0));
        }
        if (a1Var.l(7)) {
            setItemTextAppearanceActive(a1Var.i(7, 0));
        }
        if (a1Var.l(9)) {
            setItemTextColor(a1Var.b(9));
        }
        if (getBackground() == null || (getBackground() instanceof ColorDrawable)) {
            n2.f fVar2 = new n2.f();
            Drawable background = getBackground();
            if (background instanceof ColorDrawable) {
                fVar2.j(ColorStateList.valueOf(((ColorDrawable) background).getColor()));
            }
            fVar2.h(context2);
            WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
            setBackground(fVar2);
        }
        if (a1Var.l(1)) {
            setElevation(a1Var.d(1, 0));
        }
        a0.c.h(getBackground().mutate(), k2.c.b(context2, a1Var, 0));
        setLabelVisibilityMode(obtainStyledAttributes.getInteger(10, -1));
        setItemHorizontalTranslationEnabled(a1Var.a(3, true));
        int i4 = a1Var.i(2, 0);
        if (i4 != 0) {
            eVar.setItemBackgroundRes(i4);
        } else {
            setItemRippleColor(k2.c.b(context2, a1Var, 6));
        }
        if (a1Var.l(11)) {
            int i5 = a1Var.i(11, 0);
            fVar.f3816d = true;
            getMenuInflater().inflate(i5, cVar);
            fVar.f3816d = false;
            fVar.m(true);
        }
        a1Var.n();
        addView(eVar, layoutParams);
        if (Build.VERSION.SDK_INT < 21 && !(getBackground() instanceof n2.f)) {
            View view = new View(context2);
            view.setBackgroundColor(x.a.a(context2, 2131034169));
            view.setLayoutParams(new FrameLayout.LayoutParams(-1, getResources().getDimensionPixelSize(2131099757)));
            addView(view);
        }
        cVar.f193e = new com.google.android.material.bottomnavigation.a(this);
        o.a(this, new g());
    }

    private MenuInflater getMenuInflater() {
        if (this.g == null) {
            this.g = new i.f(getContext());
        }
        return this.g;
    }

    public Drawable getItemBackground() {
        return this.f1774d.getItemBackground();
    }

    @Deprecated
    public int getItemBackgroundResource() {
        return this.f1774d.getItemBackgroundRes();
    }

    public int getItemIconSize() {
        return this.f1774d.getItemIconSize();
    }

    public ColorStateList getItemIconTintList() {
        return this.f1774d.getIconTintList();
    }

    public ColorStateList getItemRippleColor() {
        return this.f1776f;
    }

    public int getItemTextAppearanceActive() {
        return this.f1774d.getItemTextAppearanceActive();
    }

    public int getItemTextAppearanceInactive() {
        return this.f1774d.getItemTextAppearanceInactive();
    }

    public ColorStateList getItemTextColor() {
        return this.f1774d.getItemTextColor();
    }

    public int getLabelVisibilityMode() {
        return this.f1774d.getLabelVisibilityMode();
    }

    public int getMaxItemCount() {
        return 5;
    }

    public Menu getMenu() {
        return this.c;
    }

    public int getSelectedItemId() {
        return this.f1774d.getSelectedItemId();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof n2.f) {
            s.A(this, (n2.f) background);
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        c cVar = (c) parcelable;
        super.onRestoreInstanceState(cVar.c);
        Bundle bundle = cVar.f1778e;
        v1.c cVar2 = this.c;
        cVar2.getClass();
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray != null) {
            CopyOnWriteArrayList<WeakReference<j>> copyOnWriteArrayList = cVar2.f206u;
            if (copyOnWriteArrayList.isEmpty()) {
                return;
            }
            Iterator<WeakReference<j>> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                WeakReference<j> next = it.next();
                j jVar = next.get();
                if (jVar == null) {
                    copyOnWriteArrayList.remove(next);
                } else {
                    int id = jVar.getId();
                    if (id > 0 && (parcelable2 = (Parcelable) sparseParcelableArray.get(id)) != null) {
                        jVar.h(parcelable2);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable e4;
        c cVar = new c(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        cVar.f1778e = bundle;
        CopyOnWriteArrayList<WeakReference<j>> copyOnWriteArrayList = this.c.f206u;
        if (!copyOnWriteArrayList.isEmpty()) {
            SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
            Iterator<WeakReference<j>> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                WeakReference<j> next = it.next();
                j jVar = next.get();
                if (jVar == null) {
                    copyOnWriteArrayList.remove(next);
                } else {
                    int id = jVar.getId();
                    if (id > 0 && (e4 = jVar.e()) != null) {
                        sparseArray.put(id, e4);
                    }
                }
            }
            bundle.putSparseParcelableArray("android:menu:presenters", sparseArray);
        }
        return cVar;
    }

    @Override // android.view.View
    public void setElevation(float f4) {
        if (Build.VERSION.SDK_INT >= 21) {
            super.setElevation(f4);
        }
        Drawable background = getBackground();
        if (background instanceof n2.f) {
            ((n2.f) background).i(f4);
        }
    }

    public void setItemBackground(Drawable drawable) {
        this.f1774d.setItemBackground(drawable);
        this.f1776f = null;
    }

    public void setItemBackgroundResource(int i4) {
        this.f1774d.setItemBackgroundRes(i4);
        this.f1776f = null;
    }

    public void setItemHorizontalTranslationEnabled(boolean z3) {
        e eVar = this.f1774d;
        if (eVar.f3804l != z3) {
            eVar.setItemHorizontalTranslationEnabled(z3);
            this.f1775e.m(false);
        }
    }

    public void setItemIconSize(int i4) {
        this.f1774d.setItemIconSize(i4);
    }

    public void setItemIconSizeRes(int i4) {
        setItemIconSize(getResources().getDimensionPixelSize(i4));
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.f1774d.setIconTintList(colorStateList);
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        ColorStateList colorStateList2;
        Drawable j4;
        ColorStateList colorStateList3 = this.f1776f;
        e eVar = this.f1774d;
        if (colorStateList3 == colorStateList) {
            if (colorStateList != null || eVar.getItemBackground() == null) {
                return;
            }
            eVar.setItemBackground(null);
            return;
        }
        this.f1776f = colorStateList;
        if (colorStateList == null) {
            eVar.setItemBackground(null);
            return;
        }
        boolean z3 = l2.b.f2932a;
        int[] iArr = l2.b.f2933b;
        int[] iArr2 = l2.b.f2939j;
        int[] iArr3 = l2.b.f2936f;
        if (z3) {
            colorStateList2 = new ColorStateList(new int[][]{iArr2, StateSet.NOTHING}, new int[]{l2.b.a(colorStateList, iArr3), l2.b.a(colorStateList, iArr)});
        } else {
            int[] iArr4 = l2.b.g;
            int[] iArr5 = l2.b.f2937h;
            int[] iArr6 = l2.b.f2938i;
            int[] iArr7 = l2.b.c;
            int[] iArr8 = l2.b.f2934d;
            int[] iArr9 = l2.b.f2935e;
            colorStateList2 = new ColorStateList(new int[][]{iArr3, iArr4, iArr5, iArr6, iArr2, iArr, iArr7, iArr8, iArr9, StateSet.NOTHING}, new int[]{l2.b.a(colorStateList, iArr3), l2.b.a(colorStateList, iArr4), l2.b.a(colorStateList, iArr5), l2.b.a(colorStateList, iArr6), 0, l2.b.a(colorStateList, iArr), l2.b.a(colorStateList, iArr7), l2.b.a(colorStateList, iArr8), l2.b.a(colorStateList, iArr9), 0});
        }
        if (Build.VERSION.SDK_INT >= 21) {
            j4 = new RippleDrawable(colorStateList2, null, null);
        } else {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(1.0E-5f);
            j4 = a0.c.j(gradientDrawable);
            a0.c.h(j4, colorStateList2);
        }
        eVar.setItemBackground(j4);
    }

    public void setItemTextAppearanceActive(int i4) {
        this.f1774d.setItemTextAppearanceActive(i4);
    }

    public void setItemTextAppearanceInactive(int i4) {
        this.f1774d.setItemTextAppearanceInactive(i4);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f1774d.setItemTextColor(colorStateList);
    }

    public void setLabelVisibilityMode(int i4) {
        e eVar = this.f1774d;
        if (eVar.getLabelVisibilityMode() != i4) {
            eVar.setLabelVisibilityMode(i4);
            this.f1775e.m(false);
        }
    }

    public void setOnNavigationItemReselectedListener(a aVar) {
    }

    public void setOnNavigationItemSelectedListener(b bVar) {
        this.f1777h = bVar;
    }

    public void setSelectedItemId(int i4) {
        v1.c cVar = this.c;
        MenuItem findItem = cVar.findItem(i4);
        if (findItem == null || cVar.q(findItem, this.f1775e, 0)) {
            return;
        }
        findItem.setChecked(true);
    }
}
