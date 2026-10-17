package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.z;
import java.util.ArrayList;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b0 implements Parcelable {
    public static final Parcelable.Creator<b0> CREATOR = new a();
    public ArrayList<e0> c;

    /* renamed from: d, reason: collision with root package name */
    public ArrayList<String> f866d;

    /* renamed from: e, reason: collision with root package name */
    public b[] f867e;

    /* renamed from: f, reason: collision with root package name */
    public int f868f;
    public String g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList<String> f869h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList<Bundle> f870i;

    /* renamed from: j, reason: collision with root package name */
    public ArrayList<z.k> f871j;

    public class a implements Parcelable.Creator<b0> {
        @Override // android.os.Parcelable.Creator
        public final b0 createFromParcel(Parcel parcel) {
            return new b0(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final b0[] newArray(int i4) {
            return new b0[i4];
        }
    }

    public b0() {
        this.g = null;
        this.f869h = new ArrayList<>();
        this.f870i = new ArrayList<>();
    }

    public b0(Parcel parcel) {
        this.g = null;
        this.f869h = new ArrayList<>();
        this.f870i = new ArrayList<>();
        this.c = parcel.createTypedArrayList(e0.CREATOR);
        this.f866d = parcel.createStringArrayList();
        this.f867e = (b[]) parcel.createTypedArray(b.CREATOR);
        this.f868f = parcel.readInt();
        this.g = parcel.readString();
        this.f869h = parcel.createStringArrayList();
        this.f870i = parcel.createTypedArrayList(Bundle.CREATOR);
        this.f871j = parcel.createTypedArrayList(z.k.CREATOR);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeTypedList(this.c);
        parcel.writeStringList(this.f866d);
        parcel.writeTypedArray(this.f867e, i4);
        parcel.writeInt(this.f868f);
        parcel.writeString(this.g);
        parcel.writeStringList(this.f869h);
        parcel.writeTypedList(this.f870i);
        parcel.writeTypedList(this.f871j);
    }
}
