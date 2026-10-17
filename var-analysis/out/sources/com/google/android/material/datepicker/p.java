package com.google.android.material.datepicker;

import android.view.View;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class p implements View.OnClickListener {
    public final /* synthetic */ o c;

    public p(o oVar) {
        this.c = oVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        o oVar = this.c;
        oVar.A0.setEnabled(oVar.f1934p0.h());
        oVar.f1941y0.toggle();
        oVar.b0(oVar.f1941y0);
        oVar.Z();
    }
}
