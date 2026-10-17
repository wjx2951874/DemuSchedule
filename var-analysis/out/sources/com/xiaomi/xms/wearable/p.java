package com.xiaomi.xms.wearable;

import com.xiaomi.xms.wearable.exception.ExceptionUtil;
import com.xiaomi.xms.wearable.node.INodeCallback;
import com.xiaomi.xms.wearable.node.Node;
import java.util.List;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class p extends t2.h<List<Node>> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f2189d;

    public class a extends INodeCallback.Stub {
        public a() {
        }

        @Override // com.xiaomi.xms.wearable.node.INodeCallback
        public final void onFailure(Status status) {
            Exception convertStatusToException = ExceptionUtil.convertStatusToException(status);
            p pVar = p.this;
            if (convertStatusToException != null) {
                pVar.c.a(convertStatusToException);
            } else {
                pVar.c.a(new Exception("getConnectedNodes failed"));
            }
        }

        @Override // com.xiaomi.xms.wearable.node.INodeCallback
        public final void onNodesConnected(List<Node> list) {
            p.this.c.b(list);
        }
    }

    public p(d dVar) {
        this.f2189d = dVar;
    }

    @Override // t2.h
    public final void a() {
        this.f2189d.f2140e.n(new a());
    }
}
