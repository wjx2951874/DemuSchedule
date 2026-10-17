package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.b;
import androidx.navigation.s;
import java.util.HashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class c extends ViewGroup {
    public b c;

    public static class a extends ConstraintLayout.a {

        /* renamed from: m0, reason: collision with root package name */
        public final float f765m0;
        public final boolean n0;

        /* renamed from: o0, reason: collision with root package name */
        public final float f766o0;

        /* renamed from: p0, reason: collision with root package name */
        public final float f767p0;
        public final float q0;

        /* renamed from: r0, reason: collision with root package name */
        public final float f768r0;
        public final float s0;

        /* renamed from: t0, reason: collision with root package name */
        public final float f769t0;

        /* renamed from: u0, reason: collision with root package name */
        public final float f770u0;

        /* renamed from: v0, reason: collision with root package name */
        public final float f771v0;

        /* renamed from: w0, reason: collision with root package name */
        public final float f772w0;

        /* renamed from: x0, reason: collision with root package name */
        public final float f773x0;

        /* renamed from: y0, reason: collision with root package name */
        public final float f774y0;

        public a() {
            this.f765m0 = 1.0f;
            this.n0 = false;
            this.f766o0 = 0.0f;
            this.f767p0 = 0.0f;
            this.q0 = 0.0f;
            this.f768r0 = 0.0f;
            this.s0 = 1.0f;
            this.f769t0 = 1.0f;
            this.f770u0 = 0.0f;
            this.f771v0 = 0.0f;
            this.f772w0 = 0.0f;
            this.f773x0 = 0.0f;
            this.f774y0 = 0.0f;
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f765m0 = 1.0f;
            this.n0 = false;
            this.f766o0 = 0.0f;
            this.f767p0 = 0.0f;
            this.q0 = 0.0f;
            this.f768r0 = 0.0f;
            this.s0 = 1.0f;
            this.f769t0 = 1.0f;
            this.f770u0 = 0.0f;
            this.f771v0 = 0.0f;
            this.f772w0 = 0.0f;
            this.f773x0 = 0.0f;
            this.f774y0 = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.I0);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i4 = 0; i4 < indexCount; i4++) {
                int index = obtainStyledAttributes.getIndex(i4);
                if (index == 15) {
                    this.f765m0 = obtainStyledAttributes.getFloat(index, this.f765m0);
                } else if (index == 28) {
                    if (Build.VERSION.SDK_INT >= 21) {
                        this.f766o0 = obtainStyledAttributes.getFloat(index, this.f766o0);
                        this.n0 = true;
                    }
                } else if (index == 23) {
                    this.q0 = obtainStyledAttributes.getFloat(index, this.q0);
                } else if (index == 24) {
                    this.f768r0 = obtainStyledAttributes.getFloat(index, this.f768r0);
                } else if (index == 22) {
                    this.f767p0 = obtainStyledAttributes.getFloat(index, this.f767p0);
                } else if (index == 20) {
                    this.s0 = obtainStyledAttributes.getFloat(index, this.s0);
                } else if (index == 21) {
                    this.f769t0 = obtainStyledAttributes.getFloat(index, this.f769t0);
                } else if (index == 16) {
                    this.f770u0 = obtainStyledAttributes.getFloat(index, this.f770u0);
                } else if (index == 17) {
                    this.f771v0 = obtainStyledAttributes.getFloat(index, this.f771v0);
                } else if (index == 18) {
                    this.f772w0 = obtainStyledAttributes.getFloat(index, this.f772w0);
                } else if (index == 19) {
                    this.f773x0 = obtainStyledAttributes.getFloat(index, this.f773x0);
                } else if (index == 27 && Build.VERSION.SDK_INT >= 21) {
                    this.f774y0 = obtainStyledAttributes.getFloat(index, this.f774y0);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new a();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.a(layoutParams);
    }

    public b getConstraintSet() {
        if (this.c == null) {
            this.c = new b();
        }
        b bVar = this.c;
        bVar.getClass();
        int childCount = getChildCount();
        HashMap<Integer, b.a> hashMap = bVar.c;
        hashMap.clear();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            a aVar = (a) childAt.getLayoutParams();
            int id = childAt.getId();
            if (bVar.f710b && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!hashMap.containsKey(Integer.valueOf(id))) {
                hashMap.put(Integer.valueOf(id), new b.a());
            }
            b.a aVar2 = hashMap.get(Integer.valueOf(id));
            if (childAt instanceof androidx.constraintlayout.widget.a) {
                androidx.constraintlayout.widget.a aVar3 = (androidx.constraintlayout.widget.a) childAt;
                aVar2.c(id, aVar);
                if (aVar3 instanceof Barrier) {
                    b.C0006b c0006b = aVar2.f713d;
                    c0006b.f721c0 = 1;
                    Barrier barrier = (Barrier) aVar3;
                    c0006b.f718a0 = barrier.getType();
                    c0006b.f723d0 = barrier.getReferencedIds();
                    c0006b.f720b0 = barrier.getMargin();
                }
            }
            aVar2.c(id, aVar);
        }
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i4, int i5, int i6, int i7) {
    }
}
