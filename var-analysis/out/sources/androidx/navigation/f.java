package androidx.navigation;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.UUID;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class f implements Parcelable {
    public static final Parcelable.Creator<f> CREATOR = new a();
    public final UUID c;

    /* renamed from: d, reason: collision with root package name */
    public final int f1131d;

    /* renamed from: e, reason: collision with root package name */
    public final Bundle f1132e;

    /* renamed from: f, reason: collision with root package name */
    public final Bundle f1133f;

    public class a implements Parcelable.Creator<f> {
        @Override // android.os.Parcelable.Creator
        public final f createFromParcel(Parcel parcel) {
            return new f(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final f[] newArray(int i4) {
            return new f[i4];
        }
    }

    public f(Parcel parcel) {
        this.c = UUID.fromString(parcel.readString());
        this.f1131d = parcel.readInt();
        this.f1132e = parcel.readBundle(f.class.getClassLoader());
        this.f1133f = parcel.readBundle(f.class.getClassLoader());
    }

    public f(e eVar) {
        this.c = eVar.g;
        this.f1131d = eVar.c.f1154e;
        this.f1132e = eVar.f1124d;
        Bundle bundle = new Bundle();
        this.f1133f = bundle;
        eVar.f1126f.b(bundle);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeString(this.c.toString());
        parcel.writeInt(this.f1131d);
        parcel.writeBundle(this.f1132e);
        parcel.writeBundle(this.f1133f);
    }
}
