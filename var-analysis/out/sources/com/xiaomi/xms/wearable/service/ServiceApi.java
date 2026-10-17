package com.xiaomi.xms.wearable.service;

import android.content.Context;
import com.xiaomi.xms.wearable.c;
import com.xiaomi.xms.wearable.d;
import com.xiaomi.xms.wearable.l;
import com.xiaomi.xms.wearable.tasks.Task;
import t2.i;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class ServiceApi extends c {
    public ServiceApi(Context context) {
        super(context);
    }

    public Task<Integer> getServiceApiLevel() {
        d dVar = this.apiClient;
        dVar.getClass();
        return i.a(new l(dVar));
    }

    public void registerServiceConnectionListener(OnServiceConnectionListener onServiceConnectionListener) {
        d dVar = this.apiClient;
        dVar.f2141f.add(onServiceConnectionListener);
        if (dVar.f2138b || dVar.f2139d == null) {
            return;
        }
        onServiceConnectionListener.onServiceConnected();
    }

    public void unregisterServiceConnectionListener(OnServiceConnectionListener onServiceConnectionListener) {
        this.apiClient.f2141f.remove(onServiceConnectionListener);
    }
}
