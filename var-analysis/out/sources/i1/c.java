package i1;

import android.widget.TextView;
import com.azuma.syclass.ui.sample.PermissionSampleActivity;
import com.xiaomi.xms.wearable.auth.Permission;
import com.xiaomi.xms.wearable.node.Node;
import com.xiaomi.xms.wearable.tasks.OnFailureListener;
import com.xiaomi.xms.wearable.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final /* synthetic */ class c implements OnSuccessListener, OnFailureListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2672a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PermissionSampleActivity f2673b;

    public /* synthetic */ c(PermissionSampleActivity permissionSampleActivity, int i4) {
        this.f2672a = i4;
        this.f2673b = permissionSampleActivity;
    }

    @Override // com.xiaomi.xms.wearable.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        int i4 = this.f2672a;
        PermissionSampleActivity permissionSampleActivity = this.f2673b;
        switch (i4) {
            case 1:
                int i5 = PermissionSampleActivity.g;
                c3.b.e(permissionSampleActivity, "this$0");
                c3.b.e(exc, "it");
                ((TextView) permissionSampleActivity.a().f3258d).setText("get connected devices failed " + exc.getMessage());
                break;
            case 2:
            default:
                int i6 = PermissionSampleActivity.g;
                c3.b.e(permissionSampleActivity, "this$0");
                c3.b.e(exc, "it");
                ((TextView) permissionSampleActivity.a().f3258d).setText("check permissions failed:" + exc.getMessage());
                break;
            case 3:
                int i7 = PermissionSampleActivity.g;
                c3.b.e(permissionSampleActivity, "this$0");
                c3.b.e(exc, "it");
                ((TextView) permissionSampleActivity.a().f3258d).setText("request permission failed:" + exc.getMessage());
                break;
        }
    }

    @Override // com.xiaomi.xms.wearable.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        int i4 = this.f2672a;
        PermissionSampleActivity permissionSampleActivity = this.f2673b;
        switch (i4) {
            case 0:
                List list = (List) obj;
                int i5 = PermissionSampleActivity.g;
                c3.b.e(permissionSampleActivity, "this$0");
                if (list.size() > 0) {
                    permissionSampleActivity.f1704f = (Node) list.get(0);
                }
                ((TextView) permissionSampleActivity.a().f3258d).setText(String.valueOf(permissionSampleActivity.f1704f));
                break;
            default:
                Permission[] permissionArr = (Permission[]) obj;
                int i6 = PermissionSampleActivity.g;
                c3.b.e(permissionSampleActivity, "this$0");
                ArrayList arrayList = new ArrayList();
                c3.b.d(permissionArr, "permissions");
                for (Permission permission : permissionArr) {
                    String name = permission.getName();
                    c3.b.d(name, "permission.name");
                    arrayList.add(name);
                }
                ((TextView) permissionSampleActivity.a().f3258d).setText("granted permission is " + arrayList);
                break;
        }
    }
}
