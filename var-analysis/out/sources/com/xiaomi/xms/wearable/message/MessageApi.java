package com.xiaomi.xms.wearable.message;

import android.content.Context;
import com.xiaomi.xms.wearable.c;
import com.xiaomi.xms.wearable.d;
import com.xiaomi.xms.wearable.h;
import com.xiaomi.xms.wearable.j;
import com.xiaomi.xms.wearable.tasks.Task;
import t2.i;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class MessageApi extends c {
    public MessageApi(Context context) {
        super(context);
    }

    public Task<Void> addListener(String str, OnMessageReceivedListener onMessageReceivedListener) {
        d dVar = this.apiClient;
        dVar.getClass();
        return i.a(new com.xiaomi.xms.wearable.i(dVar, str, onMessageReceivedListener));
    }

    public Task<Void> removeListener(String str) {
        d dVar = this.apiClient;
        dVar.getClass();
        return i.a(new j(dVar, str));
    }

    public Task<Void> sendMessage(String str, byte[] bArr) {
        d dVar = this.apiClient;
        dVar.getClass();
        return i.a(new h(dVar, str, bArr));
    }
}
