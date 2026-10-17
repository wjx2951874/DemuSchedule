package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.GregorianCalendar;
import java.util.Objects;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0020a();
    public final s c;

    /* renamed from: d, reason: collision with root package name */
    public final s f1890d;

    /* renamed from: e, reason: collision with root package name */
    public final c f1891e;

    /* renamed from: f, reason: collision with root package name */
    public final s f1892f;
    public final int g;

    /* renamed from: h, reason: collision with root package name */
    public final int f1893h;

    /* renamed from: com.google.android.material.datepicker.a$a, reason: collision with other inner class name */
    public static class C0020a implements Parcelable.Creator<a> {
        @Override // android.os.Parcelable.Creator
        public final a createFromParcel(Parcel parcel) {
            return new a((s) parcel.readParcelable(s.class.getClassLoader()), (s) parcel.readParcelable(s.class.getClassLoader()), (c) parcel.readParcelable(c.class.getClassLoader()), (s) parcel.readParcelable(s.class.getClassLoader()));
        }

        @Override // android.os.Parcelable.Creator
        public final a[] newArray(int i4) {
            return new a[i4];
        }
    }

    public static final class b {

        /* renamed from: e, reason: collision with root package name */
        public static final long f1894e = b0.a(s.j(1900, 0).f1947h);

        /* renamed from: f, reason: collision with root package name */
        public static final long f1895f = b0.a(s.j(2100, 11).f1947h);

        /* renamed from: a, reason: collision with root package name */
        public final long f1896a;

        /* renamed from: b, reason: collision with root package name */
        public final long f1897b;
        public Long c;

        /* renamed from: d, reason: collision with root package name */
        public final c f1898d;

        public b(a aVar) {
            this.f1896a = f1894e;
            this.f1897b = f1895f;
            this.f1898d = new e(Long.MIN_VALUE);
            this.f1896a = aVar.c.f1947h;
            this.f1897b = aVar.f1890d.f1947h;
            this.c = Long.valueOf(aVar.f1892f.f1947h);
            this.f1898d = aVar.f1891e;
        }
    }

    public interface c extends Parcelable {
        boolean f(long j4);
    }

    public a(s sVar, s sVar2, c cVar, s sVar3) {
        this.c = sVar;
        this.f1890d = sVar2;
        this.f1892f = sVar3;
        this.f1891e = cVar;
        if (sVar3 != null && sVar.c.compareTo(sVar3.c) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (sVar3 != null && sVar3.c.compareTo(sVar2.c) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (!(sVar.c instanceof GregorianCalendar)) {
            throw new IllegalArgumentException("Only Gregorian calendars are supported.");
        }
        int i4 = sVar2.f1945e;
        int i5 = sVar.f1945e;
        this.f1893h = (sVar2.f1944d - sVar.f1944d) + ((i4 - i5) * 12) + 1;
        this.g = (i4 - i5) + 1;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.c.equals(aVar.c) && this.f1890d.equals(aVar.f1890d) && Objects.equals(this.f1892f, aVar.f1892f) && this.f1891e.equals(aVar.f1891e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.c, this.f1890d, this.f1892f, this.f1891e});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeParcelable(this.c, 0);
        parcel.writeParcelable(this.f1890d, 0);
        parcel.writeParcelable(this.f1892f, 0);
        parcel.writeParcelable(this.f1891e, 0);
    }
}
