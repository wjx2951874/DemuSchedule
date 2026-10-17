package h1;

import androidx.fragment.app.u0;
import com.azuma.syclass.ui.message.MessageFragment;
import com.xiaomi.xms.wearable.node.Node;
import com.xiaomi.xms.wearable.tasks.OnFailureListener;
import com.xiaomi.xms.wearable.tasks.OnSuccessListener;
import java.io.File;
import java.util.List;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final /* synthetic */ class c implements OnSuccessListener, OnFailureListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2591a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MessageFragment f2592b;

    public /* synthetic */ c(MessageFragment messageFragment, int i4) {
        this.f2591a = i4;
        this.f2592b = messageFragment;
    }

    @Override // com.xiaomi.xms.wearable.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        int i4 = this.f2591a;
        MessageFragment messageFragment = this.f2592b;
        switch (i4) {
            case 1:
                int i5 = MessageFragment.f1684b0;
                c3.b.e(messageFragment, "this$0");
                c3.b.e(exc, "e");
                File file = l1.b.f2912a;
                l1.b.c("MessageFragment", "获取设备失败", exc);
                c1.g gVar = messageFragment.U;
                c3.b.c(gVar);
                gVar.f1630h.setText(u0.e(exc, new StringBuilder("状态：获取设备失败 ")));
                break;
            case 2:
            default:
                int i6 = MessageFragment.f1684b0;
                c3.b.e(messageFragment, "this$0");
                c3.b.e(exc, "e");
                c1.g gVar2 = messageFragment.U;
                c3.b.c(gVar2);
                gVar2.f1630h.setText(u0.e(exc, new StringBuilder("状态：申请权限失败 ")));
                File file2 = l1.b.f2912a;
                l1.b.c("MessageFragment", "申请权限失败", exc);
                break;
            case 3:
                int i7 = MessageFragment.f1684b0;
                c3.b.e(messageFragment, "this$0");
                c3.b.e(exc, "e");
                c1.g gVar3 = messageFragment.U;
                c3.b.c(gVar3);
                gVar3.f1630h.setText(u0.e(exc, new StringBuilder("状态：启动失败 ")));
                break;
        }
    }

    @Override // com.xiaomi.xms.wearable.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        int i4 = this.f2591a;
        MessageFragment messageFragment = this.f2592b;
        switch (i4) {
            case 0:
                List list = (List) obj;
                int i5 = MessageFragment.f1684b0;
                c3.b.e(messageFragment, "this$0");
                c3.b.d(list, "it");
                if (!(!list.isEmpty())) {
                    File file = l1.b.f2912a;
                    l1.b.g("MessageFragment", "未发现已连接设备", null);
                    messageFragment.X = null;
                    c1.g gVar = messageFragment.U;
                    c3.b.c(gVar);
                    gVar.g.setText("当前设备：未连接");
                    c1.g gVar2 = messageFragment.U;
                    c3.b.c(gVar2);
                    gVar2.f1630h.setText("状态：未发现已连接设备");
                    break;
                } else {
                    messageFragment.X = (Node) list.get(0);
                    File file2 = l1.b.f2912a;
                    StringBuilder sb = new StringBuilder("name=");
                    Node node = messageFragment.X;
                    sb.append(node != null ? node.name : null);
                    sb.append(", id=");
                    Node node2 = messageFragment.X;
                    sb.append(node2 != null ? node2.id : null);
                    l1.b.e("MessageFragment", "找到设备", sb.toString());
                    c1.g gVar3 = messageFragment.U;
                    c3.b.c(gVar3);
                    Node node3 = messageFragment.X;
                    String str = node3 != null ? node3.name : null;
                    if (str == null) {
                        str = "未知设备";
                    }
                    gVar3.g.setText("当前设备：".concat(str));
                    c1.g gVar4 = messageFragment.U;
                    c3.b.c(gVar4);
                    gVar4.f1630h.setText("状态：已找到设备");
                    Node node4 = messageFragment.X;
                    if (node4 != null) {
                        messageFragment.U(node4, f.c);
                        break;
                    }
                }
                break;
            default:
                int i6 = MessageFragment.f1684b0;
                c3.b.e(messageFragment, "this$0");
                c1.g gVar5 = messageFragment.U;
                c3.b.c(gVar5);
                gVar5.f1630h.setText("状态：已请求启动手环应用");
                break;
        }
    }
}
