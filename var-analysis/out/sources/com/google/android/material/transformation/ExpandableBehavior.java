package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import g0.s;
import java.util.ArrayList;
import java.util.WeakHashMap;

@Deprecated
/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public abstract class ExpandableBehavior extends CoordinatorLayout.c<View> {

    /* renamed from: a, reason: collision with root package name */
    public int f2113a;

    public class a implements ViewTreeObserver.OnPreDrawListener {
        public final /* synthetic */ View c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f2114d;

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ g2.a f2115e;

        public a(View view, int i4, g2.a aVar) {
            this.c = view;
            this.f2114d = i4;
            this.f2115e = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            View view = this.c;
            view.getViewTreeObserver().removeOnPreDrawListener(this);
            ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
            if (expandableBehavior.f2113a == this.f2114d) {
                g2.a aVar = this.f2115e;
                expandableBehavior.s((View) aVar, view, aVar.a(), false);
            }
            return false;
        }
    }

    public ExpandableBehavior() {
        this.f2113a = 0;
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2113a = 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public abstract boolean b(View view, View view2);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean d(CoordinatorLayout coordinatorLayout, View view, View view2) {
        int i4;
        g2.a aVar = (g2.a) view2;
        if (!(!aVar.a() ? this.f2113a != 1 : !((i4 = this.f2113a) == 0 || i4 == 2))) {
            return false;
        }
        this.f2113a = aVar.a() ? 1 : 2;
        s((View) aVar, view, aVar.a(), true);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i4) {
        g2.a aVar;
        int i5;
        WeakHashMap<View, String> weakHashMap = s.f2530a;
        if (!view.isLaidOut()) {
            ArrayList e4 = coordinatorLayout.e(view);
            int size = e4.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size) {
                    aVar = null;
                    break;
                }
                View view2 = (View) e4.get(i6);
                if (b(view, view2)) {
                    aVar = (g2.a) view2;
                    break;
                }
                i6++;
            }
            if (aVar != null) {
                if (!aVar.a() ? this.f2113a != 1 : !((i5 = this.f2113a) == 0 || i5 == 2)) {
                    int i7 = aVar.a() ? 1 : 2;
                    this.f2113a = i7;
                    view.getViewTreeObserver().addOnPreDrawListener(new a(view, i7, aVar));
                }
            }
        }
        return false;
    }

    public abstract void s(View view, View view2, boolean z3, boolean z4);
}
