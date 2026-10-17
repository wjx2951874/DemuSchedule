package k1;

import android.widget.TextView;
import com.azuma.syclass.ui.timetable.TimetableActivity;
import com.xiaomi.xms.wearable.node.Node;
import com.xiaomi.xms.wearable.tasks.OnFailureListener;
import com.xiaomi.xms.wearable.tasks.OnSuccessListener;
import java.util.List;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final /* synthetic */ class a implements OnSuccessListener, OnFailureListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2842a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TimetableActivity f2843b;

    public /* synthetic */ a(TimetableActivity timetableActivity, int i4) {
        this.f2842a = i4;
        this.f2843b = timetableActivity;
    }

    @Override // com.xiaomi.xms.wearable.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        int i4 = this.f2842a;
        TimetableActivity timetableActivity = this.f2843b;
        switch (i4) {
            case 1:
                int i5 = TimetableActivity.f1716l;
                c3.b.e(timetableActivity, "this$0");
                c3.b.e(exc, "e");
                TextView textView = timetableActivity.f1723k;
                if (textView == null) {
                    c3.b.h("txtStatus");
                    throw null;
                }
                textView.setText("获取设备失败: " + exc.getMessage());
                return;
            default:
                int i6 = TimetableActivity.f1716l;
                c3.b.e(timetableActivity, "this$0");
                c3.b.e(exc, "e");
                TextView textView2 = timetableActivity.f1723k;
                if (textView2 == null) {
                    c3.b.h("txtStatus");
                    throw null;
                }
                textView2.setText("申请权限失败: " + exc.getMessage());
                return;
        }
    }

    @Override // com.xiaomi.xms.wearable.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        List list = (List) obj;
        int i4 = TimetableActivity.f1716l;
        TimetableActivity timetableActivity = this.f2843b;
        c3.b.e(timetableActivity, "this$0");
        c3.b.d(list, "it");
        if (!(!list.isEmpty())) {
            timetableActivity.f1719f = null;
            TextView textView = timetableActivity.f1723k;
            if (textView != null) {
                textView.setText("未发现已连接的手环，请先在米穿戴 App 中连接设备");
                return;
            } else {
                c3.b.h("txtStatus");
                throw null;
            }
        }
        timetableActivity.f1719f = (Node) list.get(0);
        TextView textView2 = timetableActivity.f1723k;
        if (textView2 == null) {
            c3.b.h("txtStatus");
            throw null;
        }
        textView2.setText("已连接设备: " + timetableActivity.f1719f);
        Node node = timetableActivity.f1719f;
        if (node != null) {
            timetableActivity.b(node, timetableActivity.d());
        }
    }
}
