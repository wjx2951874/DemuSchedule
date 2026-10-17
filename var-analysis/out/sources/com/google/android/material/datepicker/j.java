package com.google.android.material.datepicker;

import android.text.format.DateUtils;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.TimeZone;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class j extends RecyclerView.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f1926a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaterialButton f1927b;
    public final /* synthetic */ g c;

    public j(g gVar, v vVar, MaterialButton materialButton) {
        this.c = gVar;
        this.f1926a = vVar;
        this.f1927b = materialButton;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public final void a(RecyclerView recyclerView, int i4) {
        if (i4 == 0) {
            recyclerView.announceForAccessibility(this.f1927b.getText());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public final void b(RecyclerView recyclerView, int i4, int i5) {
        g gVar = this.c;
        int F0 = i4 < 0 ? ((LinearLayoutManager) gVar.f1919c0.getLayoutManager()).F0() : ((LinearLayoutManager) gVar.f1919c0.getLayoutManager()).G0();
        v vVar = this.f1926a;
        Calendar b4 = b0.b(vVar.f1954d.c.c);
        b4.add(2, F0);
        gVar.Y = new s(b4);
        Calendar b5 = b0.b(vVar.f1954d.c.c);
        b5.add(2, F0);
        b5.set(5, 1);
        Calendar b6 = b0.b(b5);
        b6.get(2);
        b6.get(1);
        b6.getMaximum(7);
        b6.getActualMaximum(5);
        b6.getTimeInMillis();
        this.f1927b.setText(DateUtils.formatDateTime(vVar.c, b6.getTimeInMillis() - TimeZone.getDefault().getOffset(r4), 36));
    }
}
