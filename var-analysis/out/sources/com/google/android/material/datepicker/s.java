package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.format.DateUtils;
import java.util.Arrays;
import java.util.Calendar;
import java.util.TimeZone;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class s implements Comparable<s>, Parcelable {
    public static final Parcelable.Creator<s> CREATOR = new a();
    public final Calendar c;

    /* renamed from: d, reason: collision with root package name */
    public final int f1944d;

    /* renamed from: e, reason: collision with root package name */
    public final int f1945e;

    /* renamed from: f, reason: collision with root package name */
    public final int f1946f;
    public final int g;

    /* renamed from: h, reason: collision with root package name */
    public final long f1947h;

    /* renamed from: i, reason: collision with root package name */
    public String f1948i;

    public static class a implements Parcelable.Creator<s> {
        @Override // android.os.Parcelable.Creator
        public final s createFromParcel(Parcel parcel) {
            return s.j(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public final s[] newArray(int i4) {
            return new s[i4];
        }
    }

    public s(Calendar calendar) {
        calendar.set(5, 1);
        Calendar b4 = b0.b(calendar);
        this.c = b4;
        this.f1944d = b4.get(2);
        this.f1945e = b4.get(1);
        this.f1946f = b4.getMaximum(7);
        this.g = b4.getActualMaximum(5);
        this.f1947h = b4.getTimeInMillis();
    }

    public static s j(int i4, int i5) {
        Calendar d4 = b0.d(null);
        d4.set(1, i4);
        d4.set(2, i5);
        return new s(d4);
    }

    public static s k(long j4) {
        Calendar d4 = b0.d(null);
        d4.setTimeInMillis(j4);
        return new s(d4);
    }

    @Override // java.lang.Comparable
    public final int compareTo(s sVar) {
        return this.c.compareTo(sVar.c);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f1944d == sVar.f1944d && this.f1945e == sVar.f1945e;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f1944d), Integer.valueOf(this.f1945e)});
    }

    public final int l() {
        Calendar calendar = this.c;
        int firstDayOfWeek = calendar.get(7) - calendar.getFirstDayOfWeek();
        return firstDayOfWeek < 0 ? firstDayOfWeek + this.f1946f : firstDayOfWeek;
    }

    public final String m(Context context) {
        if (this.f1948i == null) {
            this.f1948i = DateUtils.formatDateTime(context, this.c.getTimeInMillis() - TimeZone.getDefault().getOffset(r0), 36);
        }
        return this.f1948i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeInt(this.f1945e);
        parcel.writeInt(this.f1944d);
    }
}
