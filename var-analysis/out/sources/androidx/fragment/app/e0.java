package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class e0 implements Parcelable {
    public static final Parcelable.Creator<e0> CREATOR = new a();
    public final String c;

    /* renamed from: d, reason: collision with root package name */
    public final String f884d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f885e;

    /* renamed from: f, reason: collision with root package name */
    public final int f886f;
    public final int g;

    /* renamed from: h, reason: collision with root package name */
    public final String f887h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f888i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f889j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f890k;

    /* renamed from: l, reason: collision with root package name */
    public final Bundle f891l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f892m;

    /* renamed from: n, reason: collision with root package name */
    public final int f893n;
    public Bundle o;

    public class a implements Parcelable.Creator<e0> {
        @Override // android.os.Parcelable.Creator
        public final e0 createFromParcel(Parcel parcel) {
            return new e0(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final e0[] newArray(int i4) {
            return new e0[i4];
        }
    }

    public e0(Parcel parcel) {
        this.c = parcel.readString();
        this.f884d = parcel.readString();
        this.f885e = parcel.readInt() != 0;
        this.f886f = parcel.readInt();
        this.g = parcel.readInt();
        this.f887h = parcel.readString();
        this.f888i = parcel.readInt() != 0;
        this.f889j = parcel.readInt() != 0;
        this.f890k = parcel.readInt() != 0;
        this.f891l = parcel.readBundle();
        this.f892m = parcel.readInt() != 0;
        this.o = parcel.readBundle();
        this.f893n = parcel.readInt();
    }

    public e0(n nVar) {
        this.c = nVar.getClass().getName();
        this.f884d = nVar.g;
        this.f885e = nVar.o;
        this.f886f = nVar.f977x;
        this.g = nVar.f978y;
        this.f887h = nVar.f979z;
        this.f888i = nVar.C;
        this.f889j = nVar.f970n;
        this.f890k = nVar.B;
        this.f891l = nVar.f964h;
        this.f892m = nVar.A;
        this.f893n = nVar.M.ordinal();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.c);
        sb.append(" (");
        sb.append(this.f884d);
        sb.append(")}:");
        if (this.f885e) {
            sb.append(" fromLayout");
        }
        int i4 = this.g;
        if (i4 != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(i4));
        }
        String str = this.f887h;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(str);
        }
        if (this.f888i) {
            sb.append(" retainInstance");
        }
        if (this.f889j) {
            sb.append(" removing");
        }
        if (this.f890k) {
            sb.append(" detached");
        }
        if (this.f892m) {
            sb.append(" hidden");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeString(this.c);
        parcel.writeString(this.f884d);
        parcel.writeInt(this.f885e ? 1 : 0);
        parcel.writeInt(this.f886f);
        parcel.writeInt(this.g);
        parcel.writeString(this.f887h);
        parcel.writeInt(this.f888i ? 1 : 0);
        parcel.writeInt(this.f889j ? 1 : 0);
        parcel.writeInt(this.f890k ? 1 : 0);
        parcel.writeBundle(this.f891l);
        parcel.writeInt(this.f892m ? 1 : 0);
        parcel.writeBundle(this.o);
        parcel.writeInt(this.f893n);
    }
}
