package com.xiaomi.xms.wearable;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.ArrayMap;
import com.xiaomi.xms.wearable.a;
import com.xiaomi.xms.wearable.b;
import com.xiaomi.xms.wearable.message.OnMessageReceivedListener;
import com.xiaomi.xms.wearable.node.DataItem;
import com.xiaomi.xms.wearable.node.DataSubscribeResult;
import com.xiaomi.xms.wearable.node.IDataListener;
import com.xiaomi.xms.wearable.node.OnDataChangedListener;
import com.xiaomi.xms.wearable.service.OnServiceConnectionListener;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class d {

    /* renamed from: k, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    public static d f2136k;

    /* renamed from: a, reason: collision with root package name */
    public final Context f2137a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f2138b;

    /* renamed from: d, reason: collision with root package name */
    public volatile com.xiaomi.xms.wearable.b f2139d;

    /* renamed from: e, reason: collision with root package name */
    public final com.xiaomi.xms.wearable.b f2140e;

    /* renamed from: j, reason: collision with root package name */
    public volatile OnMessageReceivedListener f2144j;
    public final LinkedList<C0031d> c = new LinkedList<>();

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f2141f = new ArrayList();
    public final a g = new a();

    /* renamed from: h, reason: collision with root package name */
    public final b f2142h = new b();

    /* renamed from: i, reason: collision with root package name */
    public final ArrayMap<Integer, OnDataChangedListener> f2143i = new ArrayMap<>();

    public class a implements ServiceConnection {

        /* renamed from: com.xiaomi.xms.wearable.d$a$a, reason: collision with other inner class name */
        public class BinderC0030a extends a.AbstractBinderC0028a {
        }

        public a() {
        }

        @Override // android.content.ServiceConnection
        public final void onBindingDied(ComponentName componentName) {
            d.this.a();
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            com.xiaomi.xms.wearable.b c0029a;
            d dVar = d.this;
            int i4 = b.a.f2134a;
            if (iBinder == null) {
                c0029a = null;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.xiaomi.xms.wearable.IWearableInterface");
                c0029a = (queryLocalInterface == null || !(queryLocalInterface instanceof com.xiaomi.xms.wearable.b)) ? new b.a.C0029a(iBinder) : (com.xiaomi.xms.wearable.b) queryLocalInterface;
            }
            dVar.f2139d = c0029a;
            d dVar2 = d.this;
            dVar2.f2138b = false;
            Iterator it = dVar2.f2141f.iterator();
            while (it.hasNext()) {
                ((OnServiceConnectionListener) it.next()).onServiceConnected();
            }
            d dVar3 = d.this;
            synchronized (dVar3.c) {
                Iterator<C0031d> it2 = dVar3.c.iterator();
                while (it2.hasNext()) {
                    C0031d next = it2.next();
                    try {
                        next.f2148a.invoke(dVar3.f2139d, next.f2149b);
                    } catch (IllegalAccessException | InvocationTargetException e4) {
                        e4.printStackTrace();
                    }
                }
                dVar3.c.clear();
            }
            try {
                d.this.f2139d.c(new BinderC0030a());
            } catch (RemoteException e5) {
                e5.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            d.this.f2139d = null;
            d dVar = d.this;
            dVar.f2138b = false;
            synchronized (dVar.c) {
                dVar.c.clear();
            }
            Iterator it = d.this.f2141f.iterator();
            while (it.hasNext()) {
                ((OnServiceConnectionListener) it.next()).onServiceDisconnected();
            }
        }
    }

    public class b extends IDataListener.Stub {
        public b() {
        }

        @Override // com.xiaomi.xms.wearable.node.IDataListener
        public final void onDataChanged(String str, DataItem dataItem, Bundle bundle) {
            d dVar = d.this;
            ArrayMap<Integer, OnDataChangedListener> arrayMap = dVar.f2143i;
            if (arrayMap != null) {
                OnDataChangedListener onDataChangedListener = arrayMap.get(Integer.valueOf(dataItem.getType()));
                dVar.getClass();
                DataSubscribeResult dataSubscribeResult = new DataSubscribeResult();
                if (dataItem.getType() == DataItem.ITEM_CONNECTION.getType()) {
                    dataSubscribeResult.setConnectedStatus(bundle.getInt(DataItem.KEY_CONNECTION_STATUS, 0));
                } else if (dataItem.getType() == DataItem.ITEM_CHARGING.getType()) {
                    dataSubscribeResult.setChargingStatus(bundle.getInt(DataItem.KEY_CHARGING_STATUS, 0));
                } else if (dataItem.getType() == DataItem.ITEM_SLEEP.getType()) {
                    dataSubscribeResult.setSleepStatus(bundle.getInt(DataItem.KEY_SLEEP_STATUS, 0));
                } else if (dataItem.getType() == DataItem.ITEM_WEARING.getType()) {
                    dataSubscribeResult.setWearingStatus(bundle.getInt(DataItem.KEY_WEARING_STATUS, 0));
                }
                if (onDataChangedListener != null) {
                    onDataChangedListener.onDataChanged(str, dataItem, dataSubscribeResult);
                }
            }
        }
    }

    public class c implements InvocationHandler {
        public c() {
        }

        @Override // java.lang.reflect.InvocationHandler
        public final Object invoke(Object obj, Method method, Object[] objArr) {
            if (d.this.f2139d == null) {
                d dVar = d.this;
                if (!dVar.f2138b) {
                    dVar.a();
                }
            }
            if (d.this.f2139d == null) {
                d dVar2 = d.this;
                if (dVar2.f2138b) {
                    synchronized (dVar2.c) {
                        d.this.c.addLast(new C0031d(method, objArr));
                    }
                    return null;
                }
            }
            if (d.this.f2139d != null) {
                return method.invoke(d.this.f2139d, objArr);
            }
            return null;
        }
    }

    /* renamed from: com.xiaomi.xms.wearable.d$d, reason: collision with other inner class name */
    public static class C0031d {

        /* renamed from: a, reason: collision with root package name */
        public final Method f2148a;

        /* renamed from: b, reason: collision with root package name */
        public final Object[] f2149b;

        public C0031d(Method method, Object[] objArr) {
            this.f2148a = method;
            this.f2149b = objArr;
        }
    }

    public d(Context context) {
        this.f2137a = context.getApplicationContext();
        a();
        this.f2140e = (com.xiaomi.xms.wearable.b) Proxy.newProxyInstance(com.xiaomi.xms.wearable.b.class.getClassLoader(), new Class[]{com.xiaomi.xms.wearable.b.class}, new c());
    }

    public final void a() {
        if (this.f2139d != null || this.f2138b) {
            return;
        }
        Intent intent = new Intent("com.xiaomi.wearable.XMS_WEARABLE_SERVICE");
        intent.setPackage("com.mi.health");
        if (this.f2137a.getPackageManager().resolveService(intent, 0) == null) {
            intent.setPackage("com.xiaomi.wearable");
        }
        this.f2138b = this.f2137a.bindService(intent, this.g, 1);
    }
}
