package com.xiaomi.xms.wearable;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.util.Log;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public interface a extends IInterface {

    /* renamed from: com.xiaomi.xms.wearable.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0028a extends Binder implements a {
        public AbstractBinderC0028a() {
            attachInterface(this, "com.xiaomi.xms.wearable.IServiceConnectedListener");
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i4, Parcel parcel, Parcel parcel2, int i5) {
            if (i4 == 1) {
                parcel.enforceInterface("com.xiaomi.xms.wearable.IServiceConnectedListener");
                Log.d("com.xiaomi.xms.wearable.d", "registerConnectedListener success");
                return true;
            }
            if (i4 != 1598968902) {
                return super.onTransact(i4, parcel, parcel2, i5);
            }
            parcel2.writeString("com.xiaomi.xms.wearable.IServiceConnectedListener");
            return true;
        }
    }
}
