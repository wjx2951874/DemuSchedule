package com.google.android.material.datepicker;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Calendar;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class m implements View.OnClickListener {
    public final /* synthetic */ v c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f1929d;

    public m(g gVar, v vVar) {
        this.f1929d = gVar;
        this.c = vVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        g gVar = this.f1929d;
        int G0 = ((LinearLayoutManager) gVar.f1919c0.getLayoutManager()).G0() - 1;
        if (G0 >= 0) {
            Calendar b4 = b0.b(this.c.f1954d.c.c);
            b4.add(2, G0);
            gVar.V(new s(b4));
        }
    }
}
