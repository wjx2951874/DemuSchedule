package com.xiaomi.xms.wearable;

import android.content.Context;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class c {
    public final d apiClient;

    public c(Context context) {
        d dVar;
        synchronized (d.class) {
            if (d.f2136k == null) {
                d.f2136k = new d(context);
            }
            dVar = d.f2136k;
        }
        this.apiClient = dVar;
    }
}
