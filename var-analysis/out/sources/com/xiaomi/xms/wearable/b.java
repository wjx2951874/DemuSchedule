package com.xiaomi.xms.wearable;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.xiaomi.xms.wearable.a;
import com.xiaomi.xms.wearable.auth.IPermissionCallback;
import com.xiaomi.xms.wearable.auth.IPermissionCheckCallback;
import com.xiaomi.xms.wearable.auth.IPermissionsCheckCallback;
import com.xiaomi.xms.wearable.auth.Permission;
import com.xiaomi.xms.wearable.message.IMessageCallback;
import com.xiaomi.xms.wearable.message.IMessageListener;
import com.xiaomi.xms.wearable.node.DataItem;
import com.xiaomi.xms.wearable.node.IDataCallback;
import com.xiaomi.xms.wearable.node.IDataListener;
import com.xiaomi.xms.wearable.node.INodeCallback;
import com.xiaomi.xms.wearable.node.IWearAppInstalledCallback;
import com.xiaomi.xms.wearable.node.IWearAppLaunchedCallback;
import com.xiaomi.xms.wearable.notify.INotifyCallback;
import com.xiaomi.xms.wearable.notify.NotificationData;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public interface b extends IInterface {

    public static abstract class a extends Binder implements b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f2134a = 0;

        /* renamed from: com.xiaomi.xms.wearable.b$a$a, reason: collision with other inner class name */
        public static class C0029a implements b {

            /* renamed from: a, reason: collision with root package name */
            public final IBinder f2135a;

            public C0029a(IBinder iBinder) {
                this.f2135a = iBinder;
            }

            @Override // com.xiaomi.xms.wearable.b
            public final void a(String str, String str2, IWearAppLaunchedCallback iWearAppLaunchedCallback) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.xiaomi.xms.wearable.IWearableInterface");
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeStrongBinder(iWearAppLaunchedCallback.asBinder());
                    if (!this.f2135a.transact(7, obtain, obtain2, 0)) {
                        int i4 = a.f2134a;
                    }
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f2135a;
            }

            @Override // com.xiaomi.xms.wearable.b
            public final void b(String str, Permission[] permissionArr, IPermissionsCheckCallback iPermissionsCheckCallback) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.xiaomi.xms.wearable.IWearableInterface");
                    obtain.writeString(str);
                    obtain.writeTypedArray(permissionArr, 0);
                    obtain.writeStrongBinder(iPermissionsCheckCallback.asBinder());
                    if (!this.f2135a.transact(3, obtain, obtain2, 0)) {
                        int i4 = a.f2134a;
                    }
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.xiaomi.xms.wearable.b
            public final void c(com.xiaomi.xms.wearable.a aVar) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.xiaomi.xms.wearable.IWearableInterface");
                    obtain.writeStrongBinder((a.AbstractBinderC0028a) aVar);
                    if (!this.f2135a.transact(14, obtain, obtain2, 0)) {
                        int i4 = a.f2134a;
                    }
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.xiaomi.xms.wearable.b
            public final void d(String str, IMessageCallback iMessageCallback) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.xiaomi.xms.wearable.IWearableInterface");
                    obtain.writeString(str);
                    obtain.writeStrongBinder(iMessageCallback.asBinder());
                    if (!this.f2135a.transact(13, obtain, obtain2, 0)) {
                        int i4 = a.f2134a;
                    }
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.xiaomi.xms.wearable.b
            public final int e() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.xiaomi.xms.wearable.IWearableInterface");
                    if (!this.f2135a.transact(1, obtain, obtain2, 0)) {
                        int i4 = a.f2134a;
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.xiaomi.xms.wearable.b
            public final void f(String str, DataItem dataItem, IDataCallback iDataCallback) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.xiaomi.xms.wearable.IWearableInterface");
                    obtain.writeString(str);
                    if (dataItem != null) {
                        obtain.writeInt(1);
                        dataItem.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(iDataCallback.asBinder());
                    if (!this.f2135a.transact(8, obtain, obtain2, 0)) {
                        int i4 = a.f2134a;
                    }
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.xiaomi.xms.wearable.b
            public final void g(String str, DataItem dataItem) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.xiaomi.xms.wearable.IWearableInterface");
                    obtain.writeString(str);
                    if (dataItem != null) {
                        obtain.writeInt(1);
                        dataItem.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.f2135a.transact(10, obtain, obtain2, 0)) {
                        int i4 = a.f2134a;
                    }
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.xiaomi.xms.wearable.b
            public final void h(String str, NotificationData notificationData, INotifyCallback iNotifyCallback) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.xiaomi.xms.wearable.IWearableInterface");
                    obtain.writeString(str);
                    obtain.writeInt(1);
                    notificationData.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(iNotifyCallback.asBinder());
                    if (!this.f2135a.transact(15, obtain, obtain2, 0)) {
                        int i4 = a.f2134a;
                    }
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.xiaomi.xms.wearable.b
            public final void i(String str, byte[] bArr, IMessageCallback iMessageCallback) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.xiaomi.xms.wearable.IWearableInterface");
                    obtain.writeString(str);
                    obtain.writeByteArray(bArr);
                    obtain.writeStrongBinder(iMessageCallback.asBinder());
                    if (!this.f2135a.transact(11, obtain, obtain2, 0)) {
                        int i4 = a.f2134a;
                    }
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.xiaomi.xms.wearable.b
            public final void j(String str, IMessageListener iMessageListener, IMessageCallback iMessageCallback) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.xiaomi.xms.wearable.IWearableInterface");
                    obtain.writeString(str);
                    obtain.writeStrongBinder(iMessageListener.asBinder());
                    obtain.writeStrongBinder(iMessageCallback.asBinder());
                    if (!this.f2135a.transact(12, obtain, obtain2, 0)) {
                        int i4 = a.f2134a;
                    }
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.xiaomi.xms.wearable.b
            public final void k(String str, Permission permission, IPermissionCheckCallback iPermissionCheckCallback) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.xiaomi.xms.wearable.IWearableInterface");
                    obtain.writeString(str);
                    if (permission != null) {
                        obtain.writeInt(1);
                        permission.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(iPermissionCheckCallback.asBinder());
                    if (!this.f2135a.transact(2, obtain, obtain2, 0)) {
                        int i4 = a.f2134a;
                    }
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.xiaomi.xms.wearable.b
            public final void l(String str, DataItem dataItem, IDataListener iDataListener) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.xiaomi.xms.wearable.IWearableInterface");
                    obtain.writeString(str);
                    if (dataItem != null) {
                        obtain.writeInt(1);
                        dataItem.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(iDataListener != null ? iDataListener.asBinder() : null);
                    if (!this.f2135a.transact(9, obtain, obtain2, 0)) {
                        int i4 = a.f2134a;
                    }
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.xiaomi.xms.wearable.b
            public final void m(String str, IWearAppInstalledCallback iWearAppInstalledCallback) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.xiaomi.xms.wearable.IWearableInterface");
                    obtain.writeString(str);
                    obtain.writeStrongBinder(iWearAppInstalledCallback.asBinder());
                    if (!this.f2135a.transact(6, obtain, obtain2, 0)) {
                        int i4 = a.f2134a;
                    }
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.xiaomi.xms.wearable.b
            public final void n(INodeCallback iNodeCallback) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.xiaomi.xms.wearable.IWearableInterface");
                    obtain.writeStrongBinder(iNodeCallback.asBinder());
                    if (!this.f2135a.transact(5, obtain, obtain2, 0)) {
                        int i4 = a.f2134a;
                    }
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.xiaomi.xms.wearable.b
            public final void o(String str, Permission[] permissionArr, IPermissionCallback iPermissionCallback) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.xiaomi.xms.wearable.IWearableInterface");
                    obtain.writeString(str);
                    obtain.writeTypedArray(permissionArr, 0);
                    obtain.writeStrongBinder(iPermissionCallback.asBinder());
                    if (!this.f2135a.transact(4, obtain, obtain2, 0)) {
                        int i4 = a.f2134a;
                    }
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }
    }

    void a(String str, String str2, IWearAppLaunchedCallback iWearAppLaunchedCallback);

    void b(String str, Permission[] permissionArr, IPermissionsCheckCallback iPermissionsCheckCallback);

    void c(com.xiaomi.xms.wearable.a aVar);

    void d(String str, IMessageCallback iMessageCallback);

    int e();

    void f(String str, DataItem dataItem, IDataCallback iDataCallback);

    void g(String str, DataItem dataItem);

    void h(String str, NotificationData notificationData, INotifyCallback iNotifyCallback);

    void i(String str, byte[] bArr, IMessageCallback iMessageCallback);

    void j(String str, IMessageListener iMessageListener, IMessageCallback iMessageCallback);

    void k(String str, Permission permission, IPermissionCheckCallback iPermissionCheckCallback);

    void l(String str, DataItem dataItem, IDataListener iDataListener);

    void m(String str, IWearAppInstalledCallback iWearAppInstalledCallback);

    void n(INodeCallback iNodeCallback);

    void o(String str, Permission[] permissionArr, IPermissionCallback iPermissionCallback);
}
