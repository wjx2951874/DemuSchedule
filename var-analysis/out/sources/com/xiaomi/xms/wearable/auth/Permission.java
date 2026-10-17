package com.xiaomi.xms.wearable.auth;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class Permission implements Parcelable {
    private final String name;
    public static final Permission DEVICE_MANAGER = new Permission("data_manager");
    public static final Permission NOTIFY = new Permission("notify");
    public static final Parcelable.Creator<Permission> CREATOR = new Parcelable.Creator<Permission>() { // from class: com.xiaomi.xms.wearable.auth.Permission.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Permission createFromParcel(Parcel parcel) {
            return new Permission(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Permission[] newArray(int i4) {
            return new Permission[i4];
        }
    };

    public Permission(Parcel parcel) {
        this.name = parcel.readString();
    }

    private Permission(String str) {
        this.name = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getName() {
        return this.name;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i4) {
        parcel.writeString(this.name);
    }
}
