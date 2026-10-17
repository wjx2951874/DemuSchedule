package v1;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import androidx.appcompat.view.menu.h;
import androidx.appcompat.view.menu.k;
import g0.s;
import h0.d;
import i2.l;
import java.util.HashSet;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class e extends ViewGroup implements k {
    public static final int[] C = {R.attr.state_checked};
    public static final int[] D = {-16842910};
    public f A;
    public androidx.appcompat.view.menu.f B;
    public final u0.a c;

    /* renamed from: d, reason: collision with root package name */
    public final int f3797d;

    /* renamed from: e, reason: collision with root package name */
    public final int f3798e;

    /* renamed from: f, reason: collision with root package name */
    public final int f3799f;
    public final int g;

    /* renamed from: h, reason: collision with root package name */
    public final int f3800h;

    /* renamed from: i, reason: collision with root package name */
    public final d f3801i;

    /* renamed from: j, reason: collision with root package name */
    public final f0.c f3802j;

    /* renamed from: k, reason: collision with root package name */
    public final SparseArray<View.OnTouchListener> f3803k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f3804l;

    /* renamed from: m, reason: collision with root package name */
    public int f3805m;

    /* renamed from: n, reason: collision with root package name */
    public b[] f3806n;
    public int o;

    /* renamed from: p, reason: collision with root package name */
    public int f3807p;

    /* renamed from: q, reason: collision with root package name */
    public ColorStateList f3808q;

    /* renamed from: r, reason: collision with root package name */
    public int f3809r;

    /* renamed from: s, reason: collision with root package name */
    public ColorStateList f3810s;
    public final ColorStateList t;

    /* renamed from: u, reason: collision with root package name */
    public int f3811u;
    public int v;

    /* renamed from: w, reason: collision with root package name */
    public Drawable f3812w;

    /* renamed from: x, reason: collision with root package name */
    public int f3813x;

    /* renamed from: y, reason: collision with root package name */
    public final int[] f3814y;

    /* renamed from: z, reason: collision with root package name */
    public SparseArray<s1.a> f3815z;

    public e(Context context) {
        super(context, null);
        this.f3802j = new f0.c(5);
        this.f3803k = new SparseArray<>(5);
        this.o = 0;
        this.f3807p = 0;
        this.f3815z = new SparseArray<>(5);
        Resources resources = getResources();
        this.f3797d = resources.getDimensionPixelSize(2131099753);
        this.f3798e = resources.getDimensionPixelSize(2131099754);
        this.f3799f = resources.getDimensionPixelSize(2131099747);
        this.g = resources.getDimensionPixelSize(2131099748);
        this.f3800h = resources.getDimensionPixelSize(2131099751);
        this.t = b();
        u0.a aVar = new u0.a();
        this.c = aVar;
        aVar.L(0);
        aVar.A(115L);
        aVar.C(new o0.b());
        aVar.I(new l());
        this.f3801i = new d(this);
        this.f3814y = new int[5];
        WeakHashMap<View, String> weakHashMap = s.f2530a;
        setImportantForAccessibility(1);
    }

    private b getNewItem() {
        b bVar = (b) this.f3802j.a();
        return bVar == null ? new b(getContext()) : bVar;
    }

    private void setBadgeIfNeeded(b bVar) {
        s1.a aVar;
        int id = bVar.getId();
        if ((id != -1) && (aVar = this.f3815z.get(id)) != null) {
            bVar.setBadge(aVar);
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void a() {
        removeAllViews();
        b[] bVarArr = this.f3806n;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                if (bVar != null) {
                    this.f3802j.b(bVar);
                    if (bVar.f3796r != null) {
                        ImageView imageView = bVar.f3788i;
                        if (imageView != null) {
                            bVar.setClipChildren(true);
                            bVar.setClipToPadding(true);
                            s1.a aVar = bVar.f3796r;
                            if (aVar != null) {
                                if (aVar.c() != null) {
                                    aVar.c().setForeground(null);
                                } else {
                                    imageView.getOverlay().remove(aVar);
                                }
                            }
                        }
                        bVar.f3796r = null;
                    }
                }
            }
        }
        if (this.B.size() == 0) {
            this.o = 0;
            this.f3807p = 0;
            this.f3806n = null;
            return;
        }
        HashSet hashSet = new HashSet();
        for (int i4 = 0; i4 < this.B.size(); i4++) {
            hashSet.add(Integer.valueOf(this.B.getItem(i4).getItemId()));
        }
        for (int i5 = 0; i5 < this.f3815z.size(); i5++) {
            int keyAt = this.f3815z.keyAt(i5);
            if (!hashSet.contains(Integer.valueOf(keyAt))) {
                this.f3815z.delete(keyAt);
            }
        }
        this.f3806n = new b[this.B.size()];
        int i6 = this.f3805m;
        boolean z3 = i6 != -1 ? i6 == 0 : this.B.l().size() > 3;
        for (int i7 = 0; i7 < this.B.size(); i7++) {
            this.A.f3816d = true;
            this.B.getItem(i7).setCheckable(true);
            this.A.f3816d = false;
            b newItem = getNewItem();
            this.f3806n[i7] = newItem;
            newItem.setIconTintList(this.f3808q);
            newItem.setIconSize(this.f3809r);
            newItem.setTextColor(this.t);
            newItem.setTextAppearanceInactive(this.f3811u);
            newItem.setTextAppearanceActive(this.v);
            newItem.setTextColor(this.f3810s);
            Drawable drawable = this.f3812w;
            if (drawable != null) {
                newItem.setItemBackground(drawable);
            } else {
                newItem.setItemBackground(this.f3813x);
            }
            newItem.setShifting(z3);
            newItem.setLabelVisibilityMode(this.f3805m);
            h hVar = (h) this.B.getItem(i7);
            newItem.b(hVar);
            newItem.setItemPosition(i7);
            SparseArray<View.OnTouchListener> sparseArray = this.f3803k;
            int i8 = hVar.f211a;
            newItem.setOnTouchListener(sparseArray.get(i8));
            newItem.setOnClickListener(this.f3801i);
            int i9 = this.o;
            if (i9 != 0 && i8 == i9) {
                this.f3807p = i7;
            }
            setBadgeIfNeeded(newItem);
            addView(newItem);
        }
        int min = Math.min(this.B.size() - 1, this.f3807p);
        this.f3807p = min;
        this.B.getItem(min).setChecked(true);
    }

    public final ColorStateList b() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(R.attr.textColorSecondary, typedValue, true)) {
            return null;
        }
        ColorStateList b4 = e.a.b(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(2130903236, typedValue, true)) {
            return null;
        }
        int i4 = typedValue.data;
        int defaultColor = b4.getDefaultColor();
        int[] iArr = D;
        return new ColorStateList(new int[][]{iArr, C, ViewGroup.EMPTY_STATE_SET}, new int[]{b4.getColorForState(iArr, defaultColor), i4, defaultColor});
    }

    @Override // androidx.appcompat.view.menu.k
    public final void c(androidx.appcompat.view.menu.f fVar) {
        this.B = fVar;
    }

    public SparseArray<s1.a> getBadgeDrawables() {
        return this.f3815z;
    }

    public ColorStateList getIconTintList() {
        return this.f3808q;
    }

    public Drawable getItemBackground() {
        b[] bVarArr = this.f3806n;
        return (bVarArr == null || bVarArr.length <= 0) ? this.f3812w : bVarArr[0].getBackground();
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.f3813x;
    }

    public int getItemIconSize() {
        return this.f3809r;
    }

    public int getItemTextAppearanceActive() {
        return this.v;
    }

    public int getItemTextAppearanceInactive() {
        return this.f3811u;
    }

    public ColorStateList getItemTextColor() {
        return this.f3810s;
    }

    public int getLabelVisibilityMode() {
        return this.f3805m;
    }

    public int getSelectedItemId() {
        return this.o;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) d.b.a(1, this.B.l().size(), 1).f2584a);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i4, int i5, int i6, int i7) {
        int childCount = getChildCount();
        int i8 = i6 - i4;
        int i9 = i7 - i5;
        int i10 = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                WeakHashMap<View, String> weakHashMap = s.f2530a;
                if (getLayoutDirection() == 1) {
                    int i12 = i8 - i10;
                    childAt.layout(i12 - childAt.getMeasuredWidth(), 0, i12, i9);
                } else {
                    childAt.layout(i10, 0, childAt.getMeasuredWidth() + i10, i9);
                }
                i10 += childAt.getMeasuredWidth();
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i4, int i5) {
        int size = View.MeasureSpec.getSize(i4);
        int size2 = this.B.l().size();
        int childCount = getChildCount();
        int i6 = this.f3800h;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i6, 1073741824);
        int i7 = this.f3805m;
        boolean z3 = i7 != -1 ? i7 == 0 : size2 > 3;
        int i8 = this.f3799f;
        int[] iArr = this.f3814y;
        if (z3 && this.f3804l) {
            View childAt = getChildAt(this.f3807p);
            int visibility = childAt.getVisibility();
            int i9 = this.g;
            if (visibility != 8) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, Integer.MIN_VALUE), makeMeasureSpec);
                i9 = Math.max(i9, childAt.getMeasuredWidth());
            }
            int i10 = size2 - (childAt.getVisibility() != 8 ? 1 : 0);
            int min = Math.min(size - (this.f3798e * i10), Math.min(i9, i8));
            int i11 = size - min;
            int min2 = Math.min(i11 / (i10 != 0 ? i10 : 1), this.f3797d);
            int i12 = i11 - (i10 * min2);
            int i13 = 0;
            while (i13 < childCount) {
                if (getChildAt(i13).getVisibility() != 8) {
                    int i14 = i13 == this.f3807p ? min : min2;
                    iArr[i13] = i14;
                    if (i12 > 0) {
                        iArr[i13] = i14 + 1;
                        i12--;
                    }
                } else {
                    iArr[i13] = 0;
                }
                i13++;
            }
        } else {
            int min3 = Math.min(size / (size2 != 0 ? size2 : 1), i8);
            int i15 = size - (size2 * min3);
            for (int i16 = 0; i16 < childCount; i16++) {
                if (getChildAt(i16).getVisibility() != 8) {
                    iArr[i16] = min3;
                    if (i15 > 0) {
                        iArr[i16] = min3 + 1;
                        i15--;
                    }
                } else {
                    iArr[i16] = 0;
                }
            }
        }
        int i17 = 0;
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt2 = getChildAt(i18);
            if (childAt2.getVisibility() != 8) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec(iArr[i18], 1073741824), makeMeasureSpec);
                childAt2.getLayoutParams().width = childAt2.getMeasuredWidth();
                i17 += childAt2.getMeasuredWidth();
            }
        }
        setMeasuredDimension(View.resolveSizeAndState(i17, View.MeasureSpec.makeMeasureSpec(i17, 1073741824), 0), View.resolveSizeAndState(i6, makeMeasureSpec, 0));
    }

    public void setBadgeDrawables(SparseArray<s1.a> sparseArray) {
        this.f3815z = sparseArray;
        b[] bVarArr = this.f3806n;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                bVar.setBadge(sparseArray.get(bVar.getId()));
            }
        }
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f3808q = colorStateList;
        b[] bVarArr = this.f3806n;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                bVar.setIconTintList(colorStateList);
            }
        }
    }

    public void setItemBackground(Drawable drawable) {
        this.f3812w = drawable;
        b[] bVarArr = this.f3806n;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                bVar.setItemBackground(drawable);
            }
        }
    }

    public void setItemBackgroundRes(int i4) {
        this.f3813x = i4;
        b[] bVarArr = this.f3806n;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                bVar.setItemBackground(i4);
            }
        }
    }

    public void setItemHorizontalTranslationEnabled(boolean z3) {
        this.f3804l = z3;
    }

    public void setItemIconSize(int i4) {
        this.f3809r = i4;
        b[] bVarArr = this.f3806n;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                bVar.setIconSize(i4);
            }
        }
    }

    public void setItemTextAppearanceActive(int i4) {
        this.v = i4;
        b[] bVarArr = this.f3806n;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                bVar.setTextAppearanceActive(i4);
                ColorStateList colorStateList = this.f3810s;
                if (colorStateList != null) {
                    bVar.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextAppearanceInactive(int i4) {
        this.f3811u = i4;
        b[] bVarArr = this.f3806n;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                bVar.setTextAppearanceInactive(i4);
                ColorStateList colorStateList = this.f3810s;
                if (colorStateList != null) {
                    bVar.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f3810s = colorStateList;
        b[] bVarArr = this.f3806n;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                bVar.setTextColor(colorStateList);
            }
        }
    }

    public void setLabelVisibilityMode(int i4) {
        this.f3805m = i4;
    }

    public void setPresenter(f fVar) {
        this.A = fVar;
    }
}
