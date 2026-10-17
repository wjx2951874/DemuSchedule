package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class d0 extends RecyclerView.d<a> {
    public final g<?> c;

    public static class a extends RecyclerView.z {
        public final TextView t;

        public a(TextView textView) {
            super(textView);
            this.t = textView;
        }
    }

    public d0(g<?> gVar) {
        this.c = gVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.d
    public final int a() {
        return this.c.X.g;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.d
    public final void c(a aVar, int i4) {
        g<?> gVar = this.c;
        int i5 = gVar.X.c.f1945e + i4;
        TextView textView = aVar.t;
        String string = textView.getContext().getString(2131755087);
        textView.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(i5)));
        textView.setContentDescription(String.format(string, Integer.valueOf(i5)));
        c cVar = gVar.f1917a0;
        Calendar c = b0.c();
        b bVar = c.get(1) == i5 ? cVar.f1911f : cVar.f1909d;
        Iterator<Long> it = gVar.W.i().iterator();
        while (it.hasNext()) {
            c.setTimeInMillis(it.next().longValue());
            if (c.get(1) == i5) {
                bVar = cVar.f1910e;
            }
        }
        bVar.b(textView);
        textView.setOnClickListener(new c0(this, i5));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.d
    public final RecyclerView.z d(RecyclerView recyclerView) {
        return new a((TextView) LayoutInflater.from(recyclerView.getContext()).inflate(2131427416, (ViewGroup) recyclerView, false));
    }
}
