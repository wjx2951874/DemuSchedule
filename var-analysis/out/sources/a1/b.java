package a1;

import com.xiaomi.xms.wearable.auth.Permission;
import com.xiaomi.xms.wearable.message.OnMessageReceivedListener;
import com.xiaomi.xms.wearable.node.DataSubscribeResult;
import com.xiaomi.xms.wearable.node.Node;
import com.xiaomi.xms.wearable.tasks.OnFailureListener;
import com.xiaomi.xms.wearable.tasks.OnSuccessListener;
import i3.j;
import java.io.File;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final /* synthetic */ class b implements OnMessageReceivedListener, OnSuccessListener, OnFailureListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14a;

    public /* synthetic */ b(int i4) {
        this.f14a = i4;
    }

    @Override // com.xiaomi.xms.wearable.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        switch (this.f14a) {
            case 2:
                c3.b.e(exc, "e");
                File file = l1.b.f2912a;
                l1.b.c("WearMessageCenter", "获取已连接设备失败", exc);
                break;
            case 3:
            case 5:
            default:
                c3.b.e(exc, "e");
                String message = exc.getMessage();
                if (!(message != null && j.z(message, "registered", false))) {
                    h.f29i = false;
                    File file2 = l1.b.f2912a;
                    l1.b.c("WearMessageCenter", "全局消息监听器注册失败", exc);
                    break;
                } else {
                    h.f29i = true;
                    File file3 = l1.b.f2912a;
                    l1.b.g("WearMessageCenter", "监听器似乎已存在 (忽略报错)", exc);
                    break;
                }
                break;
            case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                c3.b.e(exc, "e");
                File file4 = l1.b.f2912a;
                l1.b.c("WearMessageCenter", "检查连接设备失败", exc);
                break;
            case 6:
                c3.b.e(exc, "e");
                File file5 = l1.b.f2912a;
                l1.b.c("WearMessageCenter", "申请权限失败", exc);
                break;
        }
    }

    @Override // com.xiaomi.xms.wearable.message.OnMessageReceivedListener
    public final void onMessageReceived(String str, byte[] bArr) {
        JSONObject jSONObject;
        boolean z3;
        h hVar;
        c3.b.e(str, "nodeId");
        c3.b.e(bArr, "bytes");
        try {
            String str2 = new String(bArr, i3.a.f2744a);
            int i4 = 0;
            if (i3.g.y(j.Q(str2).toString(), "{")) {
                jSONObject = new JSONObject(str2);
                if (jSONObject.has("__c")) {
                    z3 = true;
                    hVar = h.f23a;
                    if (!z3 && jSONObject != null) {
                        hVar.getClass();
                        h.c(jSONObject);
                        return;
                    }
                    File file = l1.b.f2912a;
                    l1.b.e("WearMessageCenter", "收到普通消息", "nodeId=" + str + ", length=" + str2.length());
                    hVar.getClass();
                    h.f30j.post(new c(i4, str2));
                }
            }
            jSONObject = null;
            z3 = false;
            hVar = h.f23a;
            if (!z3) {
            }
            File file2 = l1.b.f2912a;
            l1.b.e("WearMessageCenter", "收到普通消息", "nodeId=" + str + ", length=" + str2.length());
            hVar.getClass();
            h.f30j.post(new c(i4, str2));
        } catch (Throwable th) {
            File file3 = l1.b.f2912a;
            l1.b.c("WearMessageCenter", "OnMessageReceivedListener 内部发生严重错误", new Exception(th));
        }
    }

    @Override // com.xiaomi.xms.wearable.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        boolean z3 = true;
        switch (this.f14a) {
            case 1:
                List list = (List) obj;
                if (list != null && !list.isEmpty()) {
                    z3 = false;
                }
                if (!z3) {
                    h.g = (Node) list.get(0);
                    File file = l1.b.f2912a;
                    StringBuilder sb = new StringBuilder("name=");
                    Node node = h.g;
                    sb.append(node != null ? node.name : null);
                    sb.append(", id=");
                    Node node2 = h.g;
                    sb.append(node2 != null ? node2.id : null);
                    l1.b.e("WearMessageCenter", "找到已连接设备", sb.toString());
                    h.f23a.getClass();
                    h.b(false);
                    break;
                } else {
                    File file2 = l1.b.f2912a;
                    l1.b.g("WearMessageCenter", "当前没有已连接设备", null);
                    break;
                }
            case 2:
            default:
                Permission[] permissionArr = (Permission[]) obj;
                c3.b.d(permissionArr, "granted");
                if (!(!(permissionArr.length == 0))) {
                    File file3 = l1.b.f2912a;
                    l1.b.g("WearMessageCenter", "用户未授予必要权限", null);
                    break;
                } else {
                    h.f28h = true;
                    File file4 = l1.b.f2912a;
                    l1.b.e("WearMessageCenter", "权限申请成功", "granted=".concat(v2.d.M(permissionArr)));
                    h.f23a.getClass();
                    h.e(true);
                    break;
                }
            case 3:
                List list2 = (List) obj;
                if (!(list2 == null || list2.isEmpty())) {
                    Node node3 = (Node) list2.get(0);
                    Node node4 = h.g;
                    if (c3.b.a(node4 != null ? node4.id : null, node3.id)) {
                        h.g = node3;
                    } else {
                        File file5 = l1.b.f2912a;
                        StringBuilder sb2 = new StringBuilder("old=");
                        Node node5 = h.g;
                        sb2.append(node5 != null ? node5.id : null);
                        sb2.append(", new=");
                        sb2.append(node3.id);
                        l1.b.e("WearMessageCenter", "设备已切换", sb2.toString());
                        h.g = node3;
                        h.f28h = false;
                        h.f29i = false;
                    }
                    h.f23a.getClass();
                    h.b(true);
                    break;
                } else {
                    File file6 = l1.b.f2912a;
                    l1.b.g("WearMessageCenter", "当前没有已连接设备 (ensureConnection)", null);
                    h.g = null;
                    break;
                }
                break;
        }
    }
}
