package com.google.android.material.timepicker;

import android.os.Build;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import h0.d;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b extends g0.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ClockFaceView f2108d;

    public b(ClockFaceView clockFaceView) {
        this.f2108d = clockFaceView;
    }

    @Override // g0.a
    public final void d(View view, h0.d dVar) {
        View.AccessibilityDelegate accessibilityDelegate = this.f2474a;
        AccessibilityNodeInfo accessibilityNodeInfo = dVar.f2572a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        int intValue = ((Integer) view.getTag(2131231012)).intValue();
        if (intValue > 0) {
            TextView textView = this.f2108d.A.get(intValue - 1);
            if (Build.VERSION.SDK_INT >= 22) {
                accessibilityNodeInfo.setTraversalAfter(textView);
            }
        }
        dVar.i(d.c.a(0, 1, intValue, 1, view.isSelected()));
    }
}
