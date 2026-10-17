package h1;

import com.azuma.syclass.ui.message.MessageFragment;
import com.xiaomi.xms.wearable.node.Node;
import com.xiaomi.xms.wearable.tasks.OnFailureListener;
import com.xiaomi.xms.wearable.tasks.OnSuccessListener;
import java.io.File;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final /* synthetic */ class d implements OnSuccessListener, OnFailureListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MessageFragment f2593a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Node f2594b;
    public final /* synthetic */ b3.a c;

    public /* synthetic */ d(MessageFragment messageFragment, b3.a aVar, Node node) {
        this.f2593a = messageFragment;
        this.c = aVar;
        this.f2594b = node;
    }

    public /* synthetic */ d(MessageFragment messageFragment, Node node, b3.a aVar) {
        this.f2593a = messageFragment;
        this.f2594b = node;
        this.c = aVar;
    }

    @Override // com.xiaomi.xms.wearable.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        int i4 = MessageFragment.f1684b0;
        MessageFragment messageFragment = this.f2593a;
        c3.b.e(messageFragment, "this$0");
        Node node = this.f2594b;
        c3.b.e(node, "$node");
        b3.a<u2.d> aVar = this.c;
        c3.b.e(aVar, "$onGranted");
        c3.b.e(exc, "e");
        File file = l1.b.f2912a;
        l1.b.g("MessageFragment", "查询权限失败，尝试申请", exc);
        messageFragment.W(node, aVar);
    }

    @Override // com.xiaomi.xms.wearable.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        int i4 = MessageFragment.f1684b0;
        MessageFragment messageFragment = this.f2593a;
        c3.b.e(messageFragment, "this$0");
        b3.a<u2.d> aVar = this.c;
        c3.b.e(aVar, "$onGranted");
        Node node = this.f2594b;
        c3.b.e(node, "$node");
        c3.b.d(zArr, "results");
        int length = zArr.length;
        boolean z3 = false;
        int i5 = 0;
        while (true) {
            if (i5 >= length) {
                z3 = true;
                break;
            } else {
                if (!(zArr[i5])) {
                    break;
                } else {
                    i5++;
                }
            }
        }
        if (!z3) {
            messageFragment.W(node, aVar);
            return;
        }
        messageFragment.Y = true;
        File file = l1.b.f2912a;
        l1.b.e("MessageFragment", "权限已存在", "DEVICE_MANAGER + NOTIFY");
        aVar.a();
    }
}
