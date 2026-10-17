package com.xiaomi.xms.wearable;

import com.xiaomi.xms.wearable.auth.IPermissionsCheckCallback;
import com.xiaomi.xms.wearable.auth.Permission;
import com.xiaomi.xms.wearable.exception.ExceptionUtil;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class n extends t2.h<boolean[]> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f2181d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Permission[] f2182e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f2183f;

    public class a extends IPermissionsCheckCallback.Stub {
        public a() {
        }

        @Override // com.xiaomi.xms.wearable.auth.IPermissionsCheckCallback
        public final void onFailure(Status status) {
            Exception convertStatusToException = ExceptionUtil.convertStatusToException(status);
            n nVar = n.this;
            if (convertStatusToException != null) {
                nVar.c.a(convertStatusToException);
                return;
            }
            nVar.c.a(new Exception("checkPermission " + nVar.f2182e + " failed"));
        }

        @Override // com.xiaomi.xms.wearable.auth.IPermissionsCheckCallback
        public final void onPermissionGranted(boolean[] zArr) {
            n.this.c.b(zArr);
        }
    }

    public n(d dVar, String str, Permission[] permissionArr) {
        this.f2183f = dVar;
        this.f2181d = str;
        this.f2182e = permissionArr;
    }

    @Override // t2.h
    public final void a() {
        if (this.f2183f.f2139d == null) {
            throw new IllegalStateException("not bond");
        }
        this.f2183f.f2139d.b(this.f2181d, this.f2182e, new a());
    }
}
