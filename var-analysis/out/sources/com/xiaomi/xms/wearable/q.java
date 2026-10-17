package com.xiaomi.xms.wearable;

import com.xiaomi.xms.wearable.exception.ExceptionUtil;
import com.xiaomi.xms.wearable.node.IWearAppInstalledCallback;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class q extends t2.h<Boolean> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f2191d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f2192e;

    public class a extends IWearAppInstalledCallback.Stub {
        public a() {
        }

        @Override // com.xiaomi.xms.wearable.node.IWearAppInstalledCallback
        public final void onFailure(Status status) {
            Exception convertStatusToException = ExceptionUtil.convertStatusToException(status);
            q qVar = q.this;
            if (convertStatusToException != null) {
                qVar.c.a(convertStatusToException);
            } else {
                qVar.c.a(new Exception("get isWearAppInstalled failed"));
            }
        }

        @Override // com.xiaomi.xms.wearable.node.IWearAppInstalledCallback
        public final void onWearAppInstalled(boolean z3) {
            q.this.c.b(Boolean.valueOf(z3));
        }
    }

    public q(d dVar, String str) {
        this.f2192e = dVar;
        this.f2191d = str;
    }

    @Override // t2.h
    public final void a() {
        this.f2192e.f2140e.m(this.f2191d, new a());
    }
}
