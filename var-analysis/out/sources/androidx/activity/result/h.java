package androidx.activity.result;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class h implements Parcelable {
    public static final Parcelable.Creator<h> CREATOR = new a();
    public final IntentSender c;

    /* renamed from: d, reason: collision with root package name */
    public final Intent f87d;

    /* renamed from: e, reason: collision with root package name */
    public final int f88e;

    /* renamed from: f, reason: collision with root package name */
    public final int f89f;

    public class a implements Parcelable.Creator<h> {
        @Override // android.os.Parcelable.Creator
        public final h createFromParcel(Parcel parcel) {
            return new h(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final h[] newArray(int i4) {
            return new h[i4];
        }
    }

    public h(IntentSender intentSender, Intent intent, int i4, int i5) {
        this.c = intentSender;
        this.f87d = intent;
        this.f88e = i4;
        this.f89f = i5;
    }

    public h(Parcel parcel) {
        this.c = (IntentSender) parcel.readParcelable(IntentSender.class.getClassLoader());
        this.f87d = (Intent) parcel.readParcelable(Intent.class.getClassLoader());
        this.f88e = parcel.readInt();
        this.f89f = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeParcelable(this.c, i4);
        parcel.writeParcelable(this.f87d, i4);
        parcel.writeInt(this.f88e);
        parcel.writeInt(this.f89f);
    }
}
