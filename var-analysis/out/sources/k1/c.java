package k1;

import android.widget.TextView;
import com.azuma.syclass.ui.timetable.TimetableActivity;
import com.xiaomi.xms.wearable.auth.Permission;
import com.xiaomi.xms.wearable.node.Node;
import com.xiaomi.xms.wearable.tasks.OnFailureListener;
import com.xiaomi.xms.wearable.tasks.OnSuccessListener;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final /* synthetic */ class c implements OnSuccessListener, OnFailureListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2845a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TimetableActivity f2846b;
    public final /* synthetic */ Node c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f2847d;

    public /* synthetic */ c(TimetableActivity timetableActivity, Node node, String str, int i4) {
        this.f2845a = i4;
        this.f2846b = timetableActivity;
        this.c = node;
        this.f2847d = str;
    }

    @Override // com.xiaomi.xms.wearable.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        int i4 = TimetableActivity.f1716l;
        TimetableActivity timetableActivity = this.f2846b;
        c3.b.e(timetableActivity, "this$0");
        Node node = this.c;
        c3.b.e(node, "$node");
        String str = this.f2847d;
        c3.b.e(str, "$json");
        c3.b.e(exc, "e");
        TextView textView = timetableActivity.f1723k;
        if (textView == null) {
            c3.b.h("txtStatus");
            throw null;
        }
        textView.setText("获取权限状态失败，将尝试申请权限: " + exc.getMessage());
        timetableActivity.e(node, str);
    }

    @Override // com.xiaomi.xms.wearable.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        int i4 = this.f2845a;
        String str = this.f2847d;
        Node node = this.c;
        TimetableActivity timetableActivity = this.f2846b;
        switch (i4) {
            case 0:
                boolean[] zArr = (boolean[]) obj;
                int i5 = TimetableActivity.f1716l;
                c3.b.e(timetableActivity, "this$0");
                c3.b.e(node, "$node");
                c3.b.e(str, "$json");
                c3.b.d(zArr, "results");
                int length = zArr.length;
                int i6 = 0;
                while (true) {
                    if (i6 < length) {
                        if (zArr[i6]) {
                            i6++;
                        }
                    } else {
                        r7 = true;
                    }
                }
                if (!r7) {
                    timetableActivity.e(node, str);
                    return;
                } else {
                    timetableActivity.g = true;
                    timetableActivity.a(node, str);
                    return;
                }
            default:
                Permission[] permissionArr = (Permission[]) obj;
                int i7 = TimetableActivity.f1716l;
                c3.b.e(timetableActivity, "this$0");
                c3.b.e(node, "$node");
                c3.b.e(str, "$json");
                c3.b.d(permissionArr, "grantedPermissions");
                if (!(!(permissionArr.length == 0))) {
                    TextView textView = timetableActivity.f1723k;
                    if (textView != null) {
                        textView.setText("用户未授予必要权限，发送已取消");
                        return;
                    } else {
                        c3.b.h("txtStatus");
                        throw null;
                    }
                }
                timetableActivity.g = true;
                TextView textView2 = timetableActivity.f1723k;
                if (textView2 == null) {
                    c3.b.h("txtStatus");
                    throw null;
                }
                textView2.setText("权限已授予，准备发送课程表...");
                timetableActivity.a(node, str);
                return;
        }
    }
}
