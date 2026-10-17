package com.xiaomi.xms.wearable.auth;

import android.content.Context;
import com.xiaomi.xms.wearable.c;
import com.xiaomi.xms.wearable.d;
import com.xiaomi.xms.wearable.m;
import com.xiaomi.xms.wearable.n;
import com.xiaomi.xms.wearable.o;
import com.xiaomi.xms.wearable.tasks.Task;
import t2.i;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class AuthApi extends c {
    public AuthApi(Context context) {
        super(context);
    }

    public Task<Boolean> checkPermission(String str, Permission permission) {
        d dVar = this.apiClient;
        dVar.getClass();
        return i.a(new m(dVar, str, permission));
    }

    public Task<boolean[]> checkPermissions(String str, Permission[] permissionArr) {
        d dVar = this.apiClient;
        dVar.getClass();
        return i.a(new n(dVar, str, permissionArr));
    }

    public Task<Permission[]> requestPermission(String str, Permission... permissionArr) {
        d dVar = this.apiClient;
        dVar.getClass();
        return i.a(new o(dVar, str, permissionArr));
    }
}
