package com.google.android.material.datepicker;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.g;
import java.util.Calendar;
import java.util.Iterator;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class v extends RecyclerView.d<a> {
    public final Context c;

    /* renamed from: d, reason: collision with root package name */
    public final com.google.android.material.datepicker.a f1954d;

    /* renamed from: e, reason: collision with root package name */
    public final d<?> f1955e;

    /* renamed from: f, reason: collision with root package name */
    public final g.e f1956f;
    public final int g;

    public static class a extends RecyclerView.z {
        public final TextView t;

        /* renamed from: u, reason: collision with root package name */
        public final MaterialCalendarGridView f1957u;

        public a(LinearLayout linearLayout, boolean z3) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(2131231022);
            this.t = textView;
            WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
            new g0.v().d(textView, Boolean.TRUE);
            this.f1957u = (MaterialCalendarGridView) linearLayout.findViewById(2131231017);
            if (z3) {
                return;
            }
            textView.setVisibility(8);
        }
    }

    public v(ContextThemeWrapper contextThemeWrapper, d dVar, com.google.android.material.datepicker.a aVar, g.d dVar2) {
        Calendar calendar = aVar.c.c;
        s sVar = aVar.f1892f;
        if (calendar.compareTo(sVar.c) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (sVar.c.compareTo(aVar.f1890d.c) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        int i4 = t.f1949h;
        int i5 = g.f1916f0;
        int dimensionPixelSize = contextThemeWrapper.getResources().getDimensionPixelSize(2131099885) * i4;
        int dimensionPixelSize2 = o.X(contextThemeWrapper) ? contextThemeWrapper.getResources().getDimensionPixelSize(2131099885) : 0;
        this.c = contextThemeWrapper;
        this.g = dimensionPixelSize + dimensionPixelSize2;
        this.f1954d = aVar;
        this.f1955e = dVar;
        this.f1956f = dVar2;
        if (this.f1309a.a()) {
            throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        }
        this.f1310b = true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.d
    public final int a() {
        return this.f1954d.f1893h;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.d
    public final long b(int i4) {
        Calendar b4 = b0.b(this.f1954d.c.c);
        b4.add(2, i4);
        return new s(b4).c.getTimeInMillis();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.d
    public final void c(a aVar, int i4) {
        a aVar2 = aVar;
        com.google.android.material.datepicker.a aVar3 = this.f1954d;
        Calendar b4 = b0.b(aVar3.c.c);
        b4.add(2, i4);
        s sVar = new s(b4);
        aVar2.t.setText(sVar.m(aVar2.f1381a.getContext()));
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) aVar2.f1957u.findViewById(2131231017);
        if (materialCalendarGridView.getAdapter() == null || !sVar.equals(materialCalendarGridView.getAdapter().c)) {
            t tVar = new t(sVar, this.f1955e, aVar3);
            materialCalendarGridView.setNumColumns(sVar.f1946f);
            materialCalendarGridView.setAdapter((ListAdapter) tVar);
        } else {
            materialCalendarGridView.invalidate();
            t adapter = materialCalendarGridView.getAdapter();
            Iterator<Long> it = adapter.f1951e.iterator();
            while (it.hasNext()) {
                adapter.e(materialCalendarGridView, it.next().longValue());
            }
            d<?> dVar = adapter.f1950d;
            if (dVar != null) {
                Iterator<Long> it2 = dVar.i().iterator();
                while (it2.hasNext()) {
                    adapter.e(materialCalendarGridView, it2.next().longValue());
                }
                adapter.f1951e = dVar.i();
            }
        }
        materialCalendarGridView.setOnItemClickListener(new u(this, materialCalendarGridView));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.d
    public final RecyclerView.z d(RecyclerView recyclerView) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(recyclerView.getContext()).inflate(2131427412, (ViewGroup) recyclerView, false);
        if (!o.X(recyclerView.getContext())) {
            return new a(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.m(-1, this.g));
        return new a(linearLayout, true);
    }
}
