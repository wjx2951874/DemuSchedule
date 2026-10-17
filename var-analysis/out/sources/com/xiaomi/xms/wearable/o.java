package com.xiaomi.xms.wearable;

import com.xiaomi.xms.wearable.auth.IPermissionCallback;
import com.xiaomi.xms.wearable.auth.Permission;
import com.xiaomi.xms.wearable.exception.ExceptionUtil;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class o extends t2.h<Permission[]> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f2185d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Permission[] f2186e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f2187f;

    public class a extends IPermissionCallback.Stub {
        public a() {
        }

        @Override // com.xiaomi.xms.wearable.auth.IPermissionCallback
        public final void onFailure(Status status) {
            Exception convertStatusToException = ExceptionUtil.convertStatusToException(status);
            o oVar = o.this;
            if (convertStatusToException != null) {
                oVar.c.a(convertStatusToException);
            } else {
                oVar.c.a(new Exception("requestPermissions failed"));
            }
        }

        @Override // com.xiaomi.xms.wearable.auth.IPermissionCallback
        public final void onPermissionGranted(Permission[] permissionArr) {
            o oVar = o.this;
            if (permissionArr == null || permissionArr.length == 0) {
                oVar.c.a(new Exception("permission denied"));
            } else {
                oVar.c.b(permissionArr);
            }
        }
    }

    public o(d dVar, String str, Permission[] permissionArr) {
        this.f2187f = dVar;
        this.f2185d = str;
        this.f2186e = permissionArr;
    }

    @Override // t2.h
    public final void a() {
        this.f2187f.f2140e.o(this.f2185d, this.f2186e, new a());
    }
}
