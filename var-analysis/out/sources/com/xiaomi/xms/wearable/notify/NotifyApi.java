package com.xiaomi.xms.wearable.notify;

import android.content.Context;
import com.xiaomi.xms.wearable.Status;
import com.xiaomi.xms.wearable.c;
import com.xiaomi.xms.wearable.d;
import com.xiaomi.xms.wearable.k;
import com.xiaomi.xms.wearable.tasks.Task;
import t2.i;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class NotifyApi extends c {
    public NotifyApi(Context context) {
        super(context);
    }

    public Task<Status> sendNotify(String str, String str2, String str3) {
        d dVar = this.apiClient;
        dVar.getClass();
        return i.a(new k(dVar, str2, str3, str));
    }
}
