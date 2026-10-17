package com.xiaomi.xms.wearable;

import com.xiaomi.xms.wearable.exception.ExceptionUtil;
import com.xiaomi.xms.wearable.message.IMessageCallback;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class h extends t2.h<Void> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f2160d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ byte[] f2161e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f2162f;

    public class a extends IMessageCallback.Stub {
        public a() {
        }

        @Override // com.xiaomi.xms.wearable.message.IMessageCallback
        public final void onMessageSent(Status status) {
            boolean isSuccess = status.isSuccess();
            h hVar = h.this;
            if (isSuccess) {
                hVar.c.b(null);
                return;
            }
            Exception convertStatusToException = ExceptionUtil.convertStatusToException(status);
            if (convertStatusToException != null) {
                hVar.c.a(convertStatusToException);
            } else {
                hVar.c.a(new Exception("sendMessage failed"));
            }
        }
    }

    public h(d dVar, String str, byte[] bArr) {
        this.f2162f = dVar;
        this.f2160d = str;
        this.f2161e = bArr;
    }

    @Override // t2.h
    public final void a() {
        this.f2162f.f2140e.i(this.f2160d, this.f2161e, new a());
    }
}
