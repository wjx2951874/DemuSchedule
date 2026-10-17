package com.xiaomi.xms.wearable;

import com.xiaomi.xms.wearable.exception.ExceptionUtil;
import com.xiaomi.xms.wearable.message.IMessageCallback;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class j extends t2.h<Void> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f2169d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f2170e;

    public class a extends IMessageCallback.Stub {
        public a() {
        }

        @Override // com.xiaomi.xms.wearable.message.IMessageCallback
        public final void onMessageSent(Status status) {
            if (status.isSuccess()) {
                j.this.c.b(null);
                j.this.f2170e.f2144j = null;
                return;
            }
            Exception convertStatusToException = ExceptionUtil.convertStatusToException(status);
            if (convertStatusToException != null) {
                j.this.c.a(convertStatusToException);
            } else {
                j.this.c.a(new Exception("unregisterMessageListener failed"));
            }
        }
    }

    public j(d dVar, String str) {
        this.f2170e = dVar;
        this.f2169d = str;
    }

    @Override // t2.h
    public final void a() {
        if (this.f2170e.f2144j == null) {
            this.c.a(new IllegalStateException("you have not registered"));
        } else {
            this.f2170e.f2140e.d(this.f2169d, new a());
        }
    }
}
