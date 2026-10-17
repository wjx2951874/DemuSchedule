package com.xiaomi.xms.wearable;

import com.xiaomi.xms.wearable.auth.IPermissionCheckCallback;
import com.xiaomi.xms.wearable.auth.Permission;
import com.xiaomi.xms.wearable.exception.ExceptionUtil;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class m extends t2.h<Boolean> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f2177d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Permission f2178e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f2179f;

    public class a extends IPermissionCheckCallback.Stub {
        public a() {
        }

        @Override // com.xiaomi.xms.wearable.auth.IPermissionCheckCallback
        public final void onFailure(Status status) {
            Exception convertStatusToException = ExceptionUtil.convertStatusToException(status);
            m mVar = m.this;
            if (convertStatusToException != null) {
                mVar.c.a(convertStatusToException);
                return;
            }
            mVar.c.a(new Exception("checkPermission " + mVar.f2178e.getName() + " failed"));
        }

        @Override // com.xiaomi.xms.wearable.auth.IPermissionCheckCallback
        public final void onPermissionGranted(boolean z3) {
            m.this.c.b(Boolean.valueOf(z3));
        }
    }

    public m(d dVar, String str, Permission permission) {
        this.f2179f = dVar;
        this.f2177d = str;
        this.f2178e = permission;
    }

    @Override // t2.h
    public final void a() {
        if (this.f2179f.f2139d == null) {
            throw new IllegalStateException("not bond");
        }
        this.f2179f.f2139d.k(this.f2177d, this.f2178e, new a());
    }
}
