package com.google.android.material.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import androidx.navigation.s;
import com.google.android.material.button.MaterialButton;
import h0.d;
import i2.n;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TreeMap;
import java.util.WeakHashMap;
import n2.i;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class MaterialButtonToggleGroup extends LinearLayout {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f1824m = 0;
    public final ArrayList c;

    /* renamed from: d, reason: collision with root package name */
    public final c f1825d;

    /* renamed from: e, reason: collision with root package name */
    public final f f1826e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedHashSet<e> f1827f;
    public final a g;

    /* renamed from: h, reason: collision with root package name */
    public Integer[] f1828h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f1829i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f1830j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f1831k;

    /* renamed from: l, reason: collision with root package name */
    public int f1832l;

    public class a implements Comparator<MaterialButton> {
        public a() {
        }

        @Override // java.util.Comparator
        public final int compare(MaterialButton materialButton, MaterialButton materialButton2) {
            MaterialButton materialButton3 = materialButton;
            MaterialButton materialButton4 = materialButton2;
            int compareTo = Boolean.valueOf(materialButton3.isChecked()).compareTo(Boolean.valueOf(materialButton4.isChecked()));
            if (compareTo != 0) {
                return compareTo;
            }
            int compareTo2 = Boolean.valueOf(materialButton3.isPressed()).compareTo(Boolean.valueOf(materialButton4.isPressed()));
            if (compareTo2 != 0) {
                return compareTo2;
            }
            MaterialButtonToggleGroup materialButtonToggleGroup = MaterialButtonToggleGroup.this;
            return Integer.valueOf(materialButtonToggleGroup.indexOfChild(materialButton3)).compareTo(Integer.valueOf(materialButtonToggleGroup.indexOfChild(materialButton4)));
        }
    }

    public class b extends g0.a {
        public b() {
        }

        @Override // g0.a
        public final void d(View view, h0.d dVar) {
            int i4;
            this.f2474a.onInitializeAccessibilityNodeInfo(view, dVar.f2572a);
            int i5 = MaterialButtonToggleGroup.f1824m;
            MaterialButtonToggleGroup materialButtonToggleGroup = MaterialButtonToggleGroup.this;
            materialButtonToggleGroup.getClass();
            if (view instanceof MaterialButton) {
                i4 = 0;
                for (int i6 = 0; i6 < materialButtonToggleGroup.getChildCount(); i6++) {
                    if (materialButtonToggleGroup.getChildAt(i6) == view) {
                        break;
                    }
                    if ((materialButtonToggleGroup.getChildAt(i6) instanceof MaterialButton) && materialButtonToggleGroup.d(i6)) {
                        i4++;
                    }
                }
            }
            i4 = -1;
            dVar.i(d.c.a(0, 1, i4, 1, ((MaterialButton) view).isChecked()));
        }
    }

    public class c implements MaterialButton.a {
        public c() {
        }

        @Override // com.google.android.material.button.MaterialButton.a
        public final void a(MaterialButton materialButton, boolean z3) {
            MaterialButtonToggleGroup materialButtonToggleGroup = MaterialButtonToggleGroup.this;
            if (materialButtonToggleGroup.f1829i) {
                return;
            }
            if (materialButtonToggleGroup.f1830j) {
                materialButtonToggleGroup.f1832l = z3 ? materialButton.getId() : -1;
            }
            if (materialButtonToggleGroup.f(materialButton.getId(), z3)) {
                materialButtonToggleGroup.b(materialButton.getId(), materialButton.isChecked());
            }
            materialButtonToggleGroup.invalidate();
        }
    }

    public static class d {

        /* renamed from: e, reason: collision with root package name */
        public static final n2.a f1836e = new n2.a(0.0f);

        /* renamed from: a, reason: collision with root package name */
        public final n2.c f1837a;

        /* renamed from: b, reason: collision with root package name */
        public final n2.c f1838b;
        public final n2.c c;

        /* renamed from: d, reason: collision with root package name */
        public final n2.c f1839d;

        public d(n2.c cVar, n2.c cVar2, n2.c cVar3, n2.c cVar4) {
            this.f1837a = cVar;
            this.f1838b = cVar3;
            this.c = cVar4;
            this.f1839d = cVar2;
        }
    }

    public interface e {
        void a();
    }

    public class f implements MaterialButton.b {
        public f() {
        }
    }

    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet) {
        super(r2.a.a(context, attributeSet, 2130903594, 2131821197), attributeSet, 2130903594);
        this.c = new ArrayList();
        this.f1825d = new c();
        this.f1826e = new f();
        this.f1827f = new LinkedHashSet<>();
        this.g = new a();
        this.f1829i = false;
        TypedArray d4 = n.d(getContext(), attributeSet, s.f1209j0, 2130903594, 2131821197, new int[0]);
        setSingleSelection(d4.getBoolean(2, false));
        this.f1832l = d4.getResourceId(0, -1);
        this.f1831k = d4.getBoolean(1, false);
        setChildrenDrawingOrderEnabled(true);
        d4.recycle();
        WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
        setImportantForAccessibility(1);
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            if (d(i4)) {
                return i4;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (d(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private int getVisibleButtonCount() {
        int i4 = 0;
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            if ((getChildAt(i5) instanceof MaterialButton) && d(i5)) {
                i4++;
            }
        }
        return i4;
    }

    private void setCheckedId(int i4) {
        this.f1832l = i4;
        b(i4, true);
    }

    private void setGeneratedIdIfNeeded(MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
            materialButton.setId(View.generateViewId());
        }
    }

    private void setupButtonChild(MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.f1813f.add(this.f1825d);
        materialButton.setOnPressedChangeListenerInternal(this.f1826e);
        materialButton.setShouldDrawSurfaceColorStroke(true);
    }

    public final void a() {
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex == -1) {
            return;
        }
        for (int i4 = firstVisibleChildIndex + 1; i4 < getChildCount(); i4++) {
            MaterialButton c4 = c(i4);
            int min = Math.min(c4.getStrokeWidth(), c(i4 - 1).getStrokeWidth());
            ViewGroup.LayoutParams layoutParams = c4.getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height);
            if (getOrientation() == 0) {
                layoutParams2.setMarginEnd(0);
                layoutParams2.setMarginStart(-min);
                layoutParams2.topMargin = 0;
            } else {
                layoutParams2.bottomMargin = 0;
                layoutParams2.topMargin = -min;
                layoutParams2.setMarginStart(0);
            }
            c4.setLayoutParams(layoutParams2);
        }
        if (getChildCount() == 0 || firstVisibleChildIndex == -1) {
            return;
        }
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) c(firstVisibleChildIndex).getLayoutParams();
        if (getOrientation() == 1) {
            layoutParams3.topMargin = 0;
            layoutParams3.bottomMargin = 0;
        } else {
            layoutParams3.setMarginEnd(0);
            layoutParams3.setMarginStart(0);
            layoutParams3.leftMargin = 0;
            layoutParams3.rightMargin = 0;
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i4, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e("MaterialButtonToggleGroup", "Child views must be of type MaterialButton.");
            return;
        }
        super.addView(view, i4, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setGeneratedIdIfNeeded(materialButton);
        setupButtonChild(materialButton);
        if (materialButton.isChecked()) {
            f(materialButton.getId(), true);
            setCheckedId(materialButton.getId());
        }
        i shapeAppearanceModel = materialButton.getShapeAppearanceModel();
        this.c.add(new d(shapeAppearanceModel.f3124e, shapeAppearanceModel.f3126h, shapeAppearanceModel.f3125f, shapeAppearanceModel.g));
        g0.s.r(materialButton, new b());
    }

    public final void b(int i4, boolean z3) {
        Iterator<e> it = this.f1827f.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    public final MaterialButton c(int i4) {
        return (MaterialButton) getChildAt(i4);
    }

    public final boolean d(int i4) {
        return getChildAt(i4).getVisibility() != 8;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        TreeMap treeMap = new TreeMap(this.g);
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            treeMap.put(c(i4), Integer.valueOf(i4));
        }
        this.f1828h = (Integer[]) treeMap.values().toArray(new Integer[0]);
        super.dispatchDraw(canvas);
    }

    public final void e(int i4, boolean z3) {
        View findViewById = findViewById(i4);
        if (findViewById instanceof MaterialButton) {
            this.f1829i = true;
            ((MaterialButton) findViewById).setChecked(z3);
            this.f1829i = false;
        }
    }

    public final boolean f(int i4, boolean z3) {
        List<Integer> checkedButtonIds = getCheckedButtonIds();
        if (this.f1831k && checkedButtonIds.isEmpty()) {
            e(i4, true);
            this.f1832l = i4;
            return false;
        }
        if (z3 && this.f1830j) {
            checkedButtonIds.remove(Integer.valueOf(i4));
            Iterator<Integer> it = checkedButtonIds.iterator();
            while (it.hasNext()) {
                int intValue = it.next().intValue();
                e(intValue, false);
                b(intValue, false);
            }
        }
        return true;
    }

    public final void g() {
        d dVar;
        int childCount = getChildCount();
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        for (int i4 = 0; i4 < childCount; i4++) {
            MaterialButton c4 = c(i4);
            if (c4.getVisibility() != 8) {
                i shapeAppearanceModel = c4.getShapeAppearanceModel();
                shapeAppearanceModel.getClass();
                i.a aVar = new i.a(shapeAppearanceModel);
                d dVar2 = (d) this.c.get(i4);
                if (firstVisibleChildIndex != lastVisibleChildIndex) {
                    boolean z3 = getOrientation() == 0;
                    n2.a aVar2 = d.f1836e;
                    if (i4 == firstVisibleChildIndex) {
                        if (z3) {
                            WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
                            dVar = getLayoutDirection() == 1 ? new d(aVar2, aVar2, dVar2.f1838b, dVar2.c) : new d(dVar2.f1837a, dVar2.f1839d, aVar2, aVar2);
                        } else {
                            dVar = new d(dVar2.f1837a, aVar2, dVar2.f1838b, aVar2);
                        }
                    } else if (i4 != lastVisibleChildIndex) {
                        dVar2 = null;
                    } else if (z3) {
                        WeakHashMap<View, String> weakHashMap2 = g0.s.f2530a;
                        dVar = getLayoutDirection() == 1 ? new d(dVar2.f1837a, dVar2.f1839d, aVar2, aVar2) : new d(aVar2, aVar2, dVar2.f1838b, dVar2.c);
                    } else {
                        dVar = new d(aVar2, dVar2.f1839d, aVar2, dVar2.c);
                    }
                    dVar2 = dVar;
                }
                if (dVar2 == null) {
                    aVar.f3134e = new n2.a(0.0f);
                    aVar.f3135f = new n2.a(0.0f);
                    aVar.g = new n2.a(0.0f);
                    aVar.f3136h = new n2.a(0.0f);
                } else {
                    aVar.f3134e = dVar2.f1837a;
                    aVar.f3136h = dVar2.f1839d;
                    aVar.f3135f = dVar2.f1838b;
                    aVar.g = dVar2.c;
                }
                c4.setShapeAppearanceModel(new i(aVar));
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return MaterialButtonToggleGroup.class.getName();
    }

    public int getCheckedButtonId() {
        if (this.f1830j) {
            return this.f1832l;
        }
        return -1;
    }

    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            MaterialButton c4 = c(i4);
            if (c4.isChecked()) {
                arrayList.add(Integer.valueOf(c4.getId()));
            }
        }
        return arrayList;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i4, int i5) {
        Integer[] numArr = this.f1828h;
        if (numArr != null && i5 < numArr.length) {
            return numArr[i5].intValue();
        }
        Log.w("MaterialButtonToggleGroup", "Child order wasn't updated");
        return i5;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        int i4 = this.f1832l;
        if (i4 != -1) {
            e(i4, true);
            f(i4, true);
            setCheckedId(i4);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) d.b.a(1, getVisibleButtonCount(), this.f1830j ? 1 : 2).f2584a);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i4, int i5) {
        g();
        a();
        super.onMeasure(i4, i5);
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            MaterialButton materialButton = (MaterialButton) view;
            materialButton.f1813f.remove(this.f1825d);
            materialButton.setOnPressedChangeListenerInternal(null);
        }
        int indexOfChild = indexOfChild(view);
        if (indexOfChild >= 0) {
            this.c.remove(indexOfChild);
        }
        g();
        a();
    }

    public void setSelectionRequired(boolean z3) {
        this.f1831k = z3;
    }

    public void setSingleSelection(int i4) {
        setSingleSelection(getResources().getBoolean(i4));
    }

    public void setSingleSelection(boolean z3) {
        if (this.f1830j != z3) {
            this.f1830j = z3;
            this.f1829i = true;
            for (int i4 = 0; i4 < getChildCount(); i4++) {
                MaterialButton c4 = c(i4);
                c4.setChecked(false);
                b(c4.getId(), false);
            }
            this.f1829i = false;
            setCheckedId(-1);
        }
    }
}
