package com.google.android.material.datepicker;

import android.widget.AdapterView;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class u implements AdapterView.OnItemClickListener {
    public final /* synthetic */ MaterialCalendarGridView c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f1953d;

    public u(v vVar, MaterialCalendarGridView materialCalendarGridView) {
        this.f1953d = vVar;
        this.c = materialCalendarGridView;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    @Override // android.widget.AdapterView.OnItemClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onItemClick(android.widget.AdapterView<?> r1, android.view.View r2, int r3, long r4) {
        /*
            r0 = this;
            com.google.android.material.datepicker.MaterialCalendarGridView r1 = r0.c
            com.google.android.material.datepicker.t r2 = r1.getAdapter()
            int r4 = r2.b()
            if (r3 < r4) goto L1b
            com.google.android.material.datepicker.s r2 = r2.c
            int r4 = r2.l()
            int r2 = r2.g
            int r4 = r4 + r2
            int r4 = r4 + (-1)
            if (r3 > r4) goto L1b
            r2 = 1
            goto L1c
        L1b:
            r2 = 0
        L1c:
            if (r2 == 0) goto L75
            com.google.android.material.datepicker.v r2 = r0.f1953d
            com.google.android.material.datepicker.g$e r2 = r2.f1956f
            com.google.android.material.datepicker.t r1 = r1.getAdapter()
            java.lang.Long r1 = r1.getItem(r3)
            long r3 = r1.longValue()
            com.google.android.material.datepicker.g$d r2 = (com.google.android.material.datepicker.g.d) r2
            com.google.android.material.datepicker.g r1 = com.google.android.material.datepicker.g.this
            com.google.android.material.datepicker.a r2 = r1.X
            com.google.android.material.datepicker.a$c r2 = r2.f1891e
            boolean r2 = r2.f(r3)
            if (r2 == 0) goto L75
            com.google.android.material.datepicker.d<S> r2 = r1.W
            r2.b()
            java.util.LinkedHashSet<com.google.android.material.datepicker.w<S>> r2 = r1.U
            java.util.Iterator r2 = r2.iterator()
        L47:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L5d
            java.lang.Object r3 = r2.next()
            com.google.android.material.datepicker.w r3 = (com.google.android.material.datepicker.w) r3
            com.google.android.material.datepicker.d<S> r4 = r1.W
            java.lang.Object r4 = r4.a()
            r3.a(r4)
            goto L47
        L5d:
            androidx.recyclerview.widget.RecyclerView r2 = r1.f1919c0
            androidx.recyclerview.widget.RecyclerView$d r2 = r2.getAdapter()
            androidx.recyclerview.widget.RecyclerView$e r2 = r2.f1309a
            r2.b()
            androidx.recyclerview.widget.RecyclerView r1 = r1.f1918b0
            if (r1 == 0) goto L75
            androidx.recyclerview.widget.RecyclerView$d r1 = r1.getAdapter()
            androidx.recyclerview.widget.RecyclerView$e r1 = r1.f1309a
            r1.b()
        L75:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.u.onItemClick(android.widget.AdapterView, android.view.View, int, long):void");
    }
}
