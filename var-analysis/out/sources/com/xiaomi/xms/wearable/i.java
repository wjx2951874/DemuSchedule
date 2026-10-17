package com.xiaomi.xms.wearable;

import com.xiaomi.xms.wearable.exception.ExceptionUtil;
import com.xiaomi.xms.wearable.message.IMessageCallback;
import com.xiaomi.xms.wearable.message.IMessageListener;
import com.xiaomi.xms.wearable.message.OnMessageReceivedListener;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class i extends t2.h<Void> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f2164d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ OnMessageReceivedListener f2165e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f2166f;

    public class a extends IMessageListener.Stub {
        public a() {
        }

        @Override // com.xiaomi.xms.wearable.message.IMessageListener
        public final void onMessageReceived(String str, byte[] bArr) {
            i.this.f2165e.onMessageReceived(str, bArr);
        }
    }

    public class b extends IMessageCallback.Stub {
        public b() {
        }

        @Override // com.xiaomi.xms.wearable.message.IMessageCallback
        public final void onMessageSent(Status status) {
            if (status.isSuccess()) {
                i.this.c.b(null);
                i iVar = i.this;
                iVar.f2166f.f2144j = iVar.f2165e;
                return;
            }
            Exception convertStatusToException = ExceptionUtil.convertStatusToException(status);
            if (convertStatusToException != null) {
                i.this.c.a(convertStatusToException);
            } else {
                i.this.c.a(new Exception("registerMessageListener failed"));
            }
        }
    }

    public i(d dVar, String str, OnMessageReceivedListener onMessageReceivedListener) {
        this.f2166f = dVar;
        this.f2164d = str;
        this.f2165e = onMessageReceivedListener;
    }

    @Override // t2.h
    public final void a() {
        if (this.f2166f.f2144j != null) {
            this.c.a(new IllegalStateException("you have registered"));
        } else {
            this.f2166f.f2140e.j(this.f2164d, new a(), new b());
        }
    }
}
