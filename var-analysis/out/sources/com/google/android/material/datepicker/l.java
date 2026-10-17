package com.google.android.material.datepicker;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Calendar;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class l implements View.OnClickListener {
    public final /* synthetic */ v c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f1928d;

    public l(g gVar, v vVar) {
        this.f1928d = gVar;
        this.c = vVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        g gVar = this.f1928d;
        int F0 = ((LinearLayoutManager) gVar.f1919c0.getLayoutManager()).F0() + 1;
        if (F0 < gVar.f1919c0.getAdapter().a()) {
            Calendar b4 = b0.b(this.c.f1954d.c.c);
            b4.add(2, F0);
            gVar.V(new s(b4));
        }
    }
}
