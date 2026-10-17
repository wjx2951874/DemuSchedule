package com.google.android.material.datepicker;

import android.view.View;
import java.util.Calendar;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class c0 implements View.OnClickListener {
    public final /* synthetic */ int c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f1912d;

    public c0(d0 d0Var, int i4) {
        this.f1912d = d0Var;
        this.c = i4;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        d0 d0Var = this.f1912d;
        s j4 = s.j(this.c, d0Var.c.Y.f1944d);
        g<?> gVar = d0Var.c;
        a aVar = gVar.X;
        s sVar = aVar.c;
        Calendar calendar = sVar.c;
        Calendar calendar2 = j4.c;
        if (calendar2.compareTo(calendar) < 0) {
            j4 = sVar;
        } else {
            s sVar2 = aVar.f1890d;
            if (calendar2.compareTo(sVar2.c) > 0) {
                j4 = sVar2;
            }
        }
        gVar.V(j4);
        gVar.W(1);
    }
}
