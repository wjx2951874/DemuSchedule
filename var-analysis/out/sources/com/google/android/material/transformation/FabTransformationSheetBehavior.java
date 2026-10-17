package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.transformation.FabTransformationBehavior;
import g0.s;
import java.util.HashMap;
import java.util.WeakHashMap;
import q1.g;

@Deprecated
/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class FabTransformationSheetBehavior extends FabTransformationBehavior {

    /* renamed from: i, reason: collision with root package name */
    public HashMap f2129i;

    public FabTransformationSheetBehavior() {
    }

    public FabTransformationSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior, com.google.android.material.transformation.ExpandableBehavior
    public final void s(View view, View view2, boolean z3, boolean z4) {
        int i4;
        ViewParent parent = view2.getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z3) {
                this.f2129i = new HashMap(childCount);
            }
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = coordinatorLayout.getChildAt(i5);
                boolean z5 = (childAt.getLayoutParams() instanceof CoordinatorLayout.f) && (((CoordinatorLayout.f) childAt.getLayoutParams()).f798a instanceof FabTransformationScrimBehavior);
                if (childAt != view2 && !z5) {
                    HashMap hashMap = this.f2129i;
                    if (z3) {
                        hashMap.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        WeakHashMap<View, String> weakHashMap = s.f2530a;
                        i4 = 4;
                    } else if (hashMap != null && hashMap.containsKey(childAt)) {
                        i4 = ((Integer) this.f2129i.get(childAt)).intValue();
                        WeakHashMap<View, String> weakHashMap2 = s.f2530a;
                    }
                    childAt.setImportantForAccessibility(i4);
                }
            }
            if (!z3) {
                this.f2129i = null;
            }
        }
        super.s(view, view2, z3, z4);
    }

    @Override // com.google.android.material.transformation.FabTransformationBehavior
    public final FabTransformationBehavior.b z(Context context, boolean z3) {
        int i4 = z3 ? 2130837529 : 2130837528;
        FabTransformationBehavior.b bVar = new FabTransformationBehavior.b();
        bVar.f2124a = g.a(context, i4);
        bVar.f2125b = new androidx.navigation.s();
        return bVar;
    }
}
