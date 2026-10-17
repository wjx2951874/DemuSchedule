package h0;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a extends ClickableSpan {
    public final int c;

    /* renamed from: d, reason: collision with root package name */
    public final d f2569d;

    /* renamed from: e, reason: collision with root package name */
    public final int f2570e;

    public a(int i4, d dVar, int i5) {
        this.c = i4;
        this.f2569d = dVar;
        this.f2570e = i5;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.c);
        this.f2569d.f2572a.performAction(this.f2570e, bundle);
    }
}
