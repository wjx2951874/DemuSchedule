package com.xiaomi.xms.wearable;

import com.xiaomi.xms.wearable.exception.ExceptionUtil;
import com.xiaomi.xms.wearable.notify.INotifyCallback;
import com.xiaomi.xms.wearable.notify.NotificationData;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class k extends t2.h<Status> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f2172d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f2173e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f2174f;
    public final /* synthetic */ d g;

    public class a extends INotifyCallback.Stub {
        public a() {
        }

        @Override // com.xiaomi.xms.wearable.notify.INotifyCallback
        public final void onResult(Status status) {
            boolean isSuccess = status.isSuccess();
            k kVar = k.this;
            if (isSuccess) {
                kVar.c.b(status);
                return;
            }
            Exception convertStatusToException = ExceptionUtil.convertStatusToException(status);
            if (convertStatusToException != null) {
                kVar.c.a(convertStatusToException);
            } else {
                kVar.c.a(new Exception("send Notification failed"));
            }
        }
    }

    public k(d dVar, String str, String str2, String str3) {
        this.g = dVar;
        this.f2172d = str;
        this.f2173e = str2;
        this.f2174f = str3;
    }

    @Override // t2.h
    public final void a() {
        NotificationData notificationData = new NotificationData();
        notificationData.setTitle(this.f2172d);
        notificationData.setMessage(this.f2173e);
        this.g.f2140e.h(this.f2174f, notificationData, new a());
    }
}
