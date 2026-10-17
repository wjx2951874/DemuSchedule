package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.appcompat.widget.k0;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class FitWindowsLinearLayout extends LinearLayout implements k0 {
    public k0.a c;

    public FitWindowsLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        k0.a aVar = this.c;
        if (aVar != null) {
            rect.top = ((d.l) aVar).f2258a.P(null, rect);
        }
        return super.fitSystemWindows(rect);
    }

    @Override // androidx.appcompat.widget.k0
    public void setOnFitSystemWindowsListener(k0.a aVar) {
        this.c = aVar;
    }
}
