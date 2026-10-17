package a1;

import com.xiaomi.xms.wearable.node.Node;
import com.xiaomi.xms.wearable.tasks.OnFailureListener;
import com.xiaomi.xms.wearable.tasks.OnSuccessListener;
import java.io.File;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final /* synthetic */ class f implements OnFailureListener, OnSuccessListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Node f21a;

    @Override // com.xiaomi.xms.wearable.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        Node node = this.f21a;
        c3.b.e(node, "$node");
        c3.b.e(exc, "e");
        File file = l1.b.f2912a;
        l1.b.g("WearMessageCenter", "检查权限失败，尝试申请", exc);
        h.f23a.getClass();
        h.f(node);
    }

    @Override // com.xiaomi.xms.wearable.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        Node node = this.f21a;
        c3.b.e(node, "$node");
        h.f29i = true;
        File file = l1.b.f2912a;
        l1.b.e("WearMessageCenter", "全局消息监听器注册成功", "nodeId=" + node.id);
    }
}
