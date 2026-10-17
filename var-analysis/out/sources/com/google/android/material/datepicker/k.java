package com.google.android.material.datepicker;

import android.view.View;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class k implements View.OnClickListener {
    public final /* synthetic */ g c;

    public k(g gVar) {
        this.c = gVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        g gVar = this.c;
        int i4 = gVar.Z;
        if (i4 == 2) {
            gVar.W(1);
        } else if (i4 == 1) {
            gVar.W(2);
        }
    }
}
