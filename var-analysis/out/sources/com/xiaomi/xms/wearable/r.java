package com.xiaomi.xms.wearable;

import com.xiaomi.xms.wearable.exception.ExceptionUtil;
import com.xiaomi.xms.wearable.node.IWearAppLaunchedCallback;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class r extends t2.h<Void> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f2194d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f2195e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f2196f;

    public class a extends IWearAppLaunchedCallback.Stub {
        public a() {
        }

        @Override // com.xiaomi.xms.wearable.node.IWearAppLaunchedCallback
        public final void onWearAppLaunched(Status status) {
            boolean isSuccess = status.isSuccess();
            r rVar = r.this;
            if (isSuccess) {
                rVar.c.b(null);
                return;
            }
            Exception convertStatusToException = ExceptionUtil.convertStatusToException(status);
            if (convertStatusToException != null) {
                rVar.c.a(convertStatusToException);
            } else {
                rVar.c.a(new Exception("launchWearApp failed"));
            }
        }
    }

    public r(d dVar, String str, String str2) {
        this.f2196f = dVar;
        this.f2194d = str;
        this.f2195e = str2;
    }

    @Override // t2.h
    public final void a() {
        this.f2196f.f2140e.a(this.f2194d, this.f2195e, new a());
    }
}
