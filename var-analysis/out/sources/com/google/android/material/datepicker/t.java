package com.google.android.material.datepicker;

import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class t extends BaseAdapter {

    /* renamed from: h, reason: collision with root package name */
    public static final int f1949h = b0.d(null).getMaximum(4);
    public final s c;

    /* renamed from: d, reason: collision with root package name */
    public final d<?> f1950d;

    /* renamed from: e, reason: collision with root package name */
    public Collection<Long> f1951e;

    /* renamed from: f, reason: collision with root package name */
    public c f1952f;
    public final a g;

    public t(s sVar, d<?> dVar, a aVar) {
        this.c = sVar;
        this.f1950d = dVar;
        this.g = aVar;
        this.f1951e = dVar.i();
    }

    public final int b() {
        return this.c.l();
    }

    @Override // android.widget.Adapter
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Long getItem(int i4) {
        s sVar = this.c;
        if (i4 < sVar.l() || i4 > (sVar.l() + sVar.g) - 1) {
            return null;
        }
        int l4 = (i4 - sVar.l()) + 1;
        Calendar b4 = b0.b(sVar.c);
        b4.set(5, l4);
        return Long.valueOf(b4.getTimeInMillis());
    }

    public final void d(TextView textView, long j4) {
        b bVar;
        if (textView == null) {
            return;
        }
        boolean z3 = false;
        if (this.g.f1891e.f(j4)) {
            textView.setEnabled(true);
            Iterator<Long> it = this.f1950d.i().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (b0.a(j4) == b0.a(it.next().longValue())) {
                    z3 = true;
                    break;
                }
            }
            if (z3) {
                bVar = this.f1952f.f1908b;
            } else {
                long timeInMillis = b0.c().getTimeInMillis();
                c cVar = this.f1952f;
                bVar = timeInMillis == j4 ? cVar.c : cVar.f1907a;
            }
        } else {
            textView.setEnabled(false);
            bVar = this.f1952f.g;
        }
        bVar.b(textView);
    }

    public final void e(MaterialCalendarGridView materialCalendarGridView, long j4) {
        s k4 = s.k(j4);
        s sVar = this.c;
        if (k4.equals(sVar)) {
            Calendar b4 = b0.b(sVar.c);
            b4.setTimeInMillis(j4);
            d((TextView) materialCalendarGridView.getChildAt((materialCalendarGridView.getAdapter().b() + (b4.get(5) - 1)) - materialCalendarGridView.getFirstVisiblePosition()), j4);
        }
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return b() + this.c.g;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i4) {
        return i4 / this.c.f1946f;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x010a  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View getView(int r9, android.view.View r10, android.view.ViewGroup r11) {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.t.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return true;
    }
}
