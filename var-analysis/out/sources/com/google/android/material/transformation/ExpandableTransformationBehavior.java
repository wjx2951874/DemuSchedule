package com.google.android.material.transformation;

import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

@Deprecated
/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public abstract class ExpandableTransformationBehavior extends ExpandableBehavior {

    /* renamed from: b, reason: collision with root package name */
    public AnimatorSet f2117b;

    public ExpandableTransformationBehavior() {
    }

    public ExpandableTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior
    public void s(View view, View view2, boolean z3, boolean z4) {
        AnimatorSet animatorSet = this.f2117b;
        boolean z5 = animatorSet != null;
        if (z5) {
            animatorSet.cancel();
        }
        AnimatorSet t = t(view, view2, z3, z5);
        this.f2117b = t;
        t.addListener(new s2.a(this));
        this.f2117b.start();
        if (z4) {
            return;
        }
        this.f2117b.end();
    }

    public abstract AnimatorSet t(View view, View view2, boolean z3, boolean z4);
}
