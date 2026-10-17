package h1;

import android.widget.TextView;
import com.azuma.syclass.ui.message.MessageFragment;
import com.azuma.syclass.ui.sample.PermissionSampleActivity;
import com.xiaomi.xms.wearable.auth.Permission;
import com.xiaomi.xms.wearable.tasks.OnSuccessListener;
import java.io.File;
import java.util.ArrayList;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final /* synthetic */ class e implements OnSuccessListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2595a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2596b;
    public final /* synthetic */ Object c;

    public /* synthetic */ e(int i4, Object obj, Object obj2) {
        this.f2595a = i4;
        this.f2596b = obj;
        this.c = obj2;
    }

    @Override // com.xiaomi.xms.wearable.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        int i4 = this.f2595a;
        Object obj2 = this.c;
        Object obj3 = this.f2596b;
        switch (i4) {
            case 0:
                MessageFragment messageFragment = (MessageFragment) obj3;
                b3.a aVar = (b3.a) obj2;
                Permission[] permissionArr = (Permission[]) obj;
                int i5 = MessageFragment.f1684b0;
                c3.b.e(messageFragment, "this$0");
                c3.b.e(aVar, "$onGranted");
                c3.b.d(permissionArr, "granted");
                if (((permissionArr.length == 0 ? 1 : 0) ^ 1) == 0) {
                    c1.g gVar = messageFragment.U;
                    c3.b.c(gVar);
                    gVar.f1630h.setText("状态：用户未授予必要权限");
                    File file = l1.b.f2912a;
                    l1.b.g("MessageFragment", "用户未授予必要权限", null);
                    break;
                } else {
                    messageFragment.Y = true;
                    c1.g gVar2 = messageFragment.U;
                    c3.b.c(gVar2);
                    gVar2.f1630h.setText("状态：权限已授予");
                    File file2 = l1.b.f2912a;
                    l1.b.e("MessageFragment", "权限申请成功", "granted=".concat(v2.d.M(permissionArr)));
                    aVar.a();
                    break;
                }
            default:
                Permission[] permissionArr2 = (Permission[]) obj3;
                PermissionSampleActivity permissionSampleActivity = (PermissionSampleActivity) obj2;
                boolean[] zArr = (boolean[]) obj;
                int i6 = PermissionSampleActivity.g;
                c3.b.e(permissionArr2, "$permissions");
                c3.b.e(permissionSampleActivity, "this$0");
                ArrayList arrayList = new ArrayList();
                int length = permissionArr2.length;
                while (r1 < length) {
                    arrayList.add(permissionArr2[r1].getName() + " grant status is " + zArr[r1]);
                    r1++;
                }
                ((TextView) permissionSampleActivity.a().f3258d).setText("check permissions result is " + arrayList);
                break;
        }
    }
}
