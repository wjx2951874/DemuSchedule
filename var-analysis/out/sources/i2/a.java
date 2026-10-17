package i2;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.internal.CheckableImageButton;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a extends g0.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CheckableImageButton f2683d;

    public a(CheckableImageButton checkableImageButton) {
        this.f2683d = checkableImageButton;
    }

    @Override // g0.a
    public final void c(View view, AccessibilityEvent accessibilityEvent) {
        super.c(view, accessibilityEvent);
        accessibilityEvent.setChecked(this.f2683d.isChecked());
    }

    @Override // g0.a
    public final void d(View view, h0.d dVar) {
        View.AccessibilityDelegate accessibilityDelegate = this.f2474a;
        AccessibilityNodeInfo accessibilityNodeInfo = dVar.f2572a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        CheckableImageButton checkableImageButton = this.f2683d;
        accessibilityNodeInfo.setCheckable(checkableImageButton.f2004f);
        accessibilityNodeInfo.setChecked(checkableImageButton.isChecked());
    }
}
