package i1;

import androidx.fragment.app.u0;
import com.azuma.syclass.ui.sample.StatusQuerySampleActivity;
import com.xiaomi.xms.wearable.node.DataQueryResult;
import com.xiaomi.xms.wearable.node.DataSubscribeResult;
import com.xiaomi.xms.wearable.node.Node;
import com.xiaomi.xms.wearable.tasks.OnFailureListener;
import com.xiaomi.xms.wearable.tasks.OnSuccessListener;
import java.util.List;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final /* synthetic */ class f implements OnSuccessListener, OnFailureListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2676a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ StatusQuerySampleActivity f2677b;

    public /* synthetic */ f(StatusQuerySampleActivity statusQuerySampleActivity, int i4) {
        this.f2676a = i4;
        this.f2677b = statusQuerySampleActivity;
    }

    @Override // com.xiaomi.xms.wearable.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        int i4 = this.f2676a;
        StatusQuerySampleActivity statusQuerySampleActivity = this.f2677b;
        switch (i4) {
            case 1:
                int i5 = StatusQuerySampleActivity.f1705f;
                c3.b.e(statusQuerySampleActivity, "this$0");
                c3.b.e(exc, "it");
                c1.c a4 = statusQuerySampleActivity.a();
                a4.g.setText(u0.e(exc, new StringBuilder("get connected devices failed ")));
                break;
            case 2:
            case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
            case 6:
            case 8:
            default:
                int i6 = StatusQuerySampleActivity.f1705f;
                c3.b.e(statusQuerySampleActivity, "this$0");
                c3.b.e(exc, "it");
                c1.c a5 = statusQuerySampleActivity.a();
                a5.g.setText(u0.e(exc, new StringBuilder("query sleep failed message = ")));
                break;
            case 3:
                int i7 = StatusQuerySampleActivity.f1705f;
                c3.b.e(statusQuerySampleActivity, "this$0");
                c3.b.e(exc, "it");
                c1.c a6 = statusQuerySampleActivity.a();
                a6.g.setText(u0.e(exc, new StringBuilder("query wearing failed message = ")));
                break;
            case 5:
                int i8 = StatusQuerySampleActivity.f1705f;
                c3.b.e(statusQuerySampleActivity, "this$0");
                c3.b.e(exc, "it");
                c1.c a7 = statusQuerySampleActivity.a();
                a7.g.setText(u0.e(exc, new StringBuilder("query connection failed : message =  ")));
                break;
            case 7:
                int i9 = StatusQuerySampleActivity.f1705f;
                c3.b.e(statusQuerySampleActivity, "this$0");
                c3.b.e(exc, "it");
                c1.c a8 = statusQuerySampleActivity.a();
                a8.g.setText(u0.e(exc, new StringBuilder("query warning failed message = ")));
                break;
            case 9:
                int i10 = StatusQuerySampleActivity.f1705f;
                c3.b.e(statusQuerySampleActivity, "this$0");
                c3.b.e(exc, "it");
                c1.c a9 = statusQuerySampleActivity.a();
                a9.g.setText(u0.e(exc, new StringBuilder("query charging failed message = ")));
                break;
        }
    }

    @Override // com.xiaomi.xms.wearable.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        int i4 = this.f2676a;
        StatusQuerySampleActivity statusQuerySampleActivity = this.f2677b;
        switch (i4) {
            case 0:
                List list = (List) obj;
                int i5 = StatusQuerySampleActivity.f1705f;
                c3.b.e(statusQuerySampleActivity, "this$0");
                if (list.size() > 0) {
                    statusQuerySampleActivity.f1707e = (Node) list.get(0);
                }
                statusQuerySampleActivity.a().g.setText(String.valueOf(statusQuerySampleActivity.f1707e));
                break;
            case 1:
            case 3:
            case 5:
            case 7:
            default:
                int i6 = StatusQuerySampleActivity.f1705f;
                c3.b.e(statusQuerySampleActivity, "this$0");
                statusQuerySampleActivity.a().g.setText("query sleep status = " + ((DataQueryResult) obj).isSleeping);
                break;
            case 2:
                int i7 = StatusQuerySampleActivity.f1705f;
                c3.b.e(statusQuerySampleActivity, "this$0");
                statusQuerySampleActivity.a().g.setText("query wearing status = " + ((DataQueryResult) obj).isWearing);
                break;
            case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                int i8 = StatusQuerySampleActivity.f1705f;
                c3.b.e(statusQuerySampleActivity, "this$0");
                statusQuerySampleActivity.a().g.setText("query connection status = " + ((DataQueryResult) obj).isConnected);
                break;
            case 6:
                int i9 = StatusQuerySampleActivity.f1705f;
                c3.b.e(statusQuerySampleActivity, "this$0");
                statusQuerySampleActivity.a().g.setText("query current battery = " + ((DataQueryResult) obj).battery);
                break;
            case 8:
                int i10 = StatusQuerySampleActivity.f1705f;
                c3.b.e(statusQuerySampleActivity, "this$0");
                statusQuerySampleActivity.a().g.setText("query charging status = " + ((DataQueryResult) obj).isCharging);
                break;
        }
    }
}
