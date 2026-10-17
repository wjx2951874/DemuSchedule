package com.google.android.material.datepicker;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Locale;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class f extends BaseAdapter {

    /* renamed from: f, reason: collision with root package name */
    public static final int f1913f;
    public final Calendar c;

    /* renamed from: d, reason: collision with root package name */
    public final int f1914d;

    /* renamed from: e, reason: collision with root package name */
    public final int f1915e;

    static {
        f1913f = Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    public f() {
        Calendar d4 = b0.d(null);
        this.c = d4;
        this.f1914d = d4.getMaximum(7);
        this.f1915e = d4.getFirstDayOfWeek();
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.f1914d;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i4) {
        int i5 = this.f1914d;
        if (i4 >= i5) {
            return null;
        }
        int i6 = i4 + this.f1915e;
        if (i6 > i5) {
            i6 -= i5;
        }
        return Integer.valueOf(i6);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i4) {
        return 0L;
    }

    @Override // android.widget.Adapter
    @SuppressLint({"WrongConstant"})
    public final View getView(int i4, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(2131427408, viewGroup, false);
        }
        int i5 = i4 + this.f1915e;
        int i6 = this.f1914d;
        if (i5 > i6) {
            i5 -= i6;
        }
        Calendar calendar = this.c;
        calendar.set(7, i5);
        textView.setText(calendar.getDisplayName(7, f1913f, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(2131755082), calendar.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }
}
