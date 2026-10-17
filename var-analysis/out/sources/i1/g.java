package i1;

import androidx.fragment.app.u0;
import com.azuma.syclass.ui.sample.StatusSubscribeSampleActivity;
import com.xiaomi.xms.wearable.node.DataSubscribeResult;
import com.xiaomi.xms.wearable.node.Node;
import com.xiaomi.xms.wearable.tasks.OnFailureListener;
import com.xiaomi.xms.wearable.tasks.OnSuccessListener;
import java.util.List;
import org.yaml.snakeyaml.emitter.Emitter;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final /* synthetic */ class g implements OnSuccessListener, OnFailureListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2678a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ StatusSubscribeSampleActivity f2679b;

    public /* synthetic */ g(StatusSubscribeSampleActivity statusSubscribeSampleActivity, int i4) {
        this.f2678a = i4;
        this.f2679b = statusSubscribeSampleActivity;
    }

    @Override // com.xiaomi.xms.wearable.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        int i4 = this.f2678a;
        StatusSubscribeSampleActivity statusSubscribeSampleActivity = this.f2679b;
        switch (i4) {
            case 1:
                int i5 = StatusSubscribeSampleActivity.f1708f;
                c3.b.e(statusSubscribeSampleActivity, "this$0");
                c3.b.e(exc, "it");
                c1.d dVar = statusSubscribeSampleActivity.c;
                if (dVar == null) {
                    c3.b.h("binding");
                    throw null;
                }
                dVar.f1602e.setText(u0.e(exc, new StringBuilder("get connected devices failed ")));
                return;
            case 2:
            case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
            case 6:
            case 8:
            case Emitter.MAX_INDENT /* 10 */:
            case 12:
            case 14:
            default:
                int i6 = StatusSubscribeSampleActivity.f1708f;
                c3.b.e(statusSubscribeSampleActivity, "this$0");
                c3.b.e(exc, "it");
                c1.d dVar2 = statusSubscribeSampleActivity.c;
                if (dVar2 == null) {
                    c3.b.h("binding");
                    throw null;
                }
                dVar2.f1602e.setText(u0.e(exc, new StringBuilder("unsubscribe charging change failed ")));
                return;
            case 3:
                int i7 = StatusSubscribeSampleActivity.f1708f;
                c3.b.e(statusSubscribeSampleActivity, "this$0");
                c3.b.e(exc, "it");
                c1.d dVar3 = statusSubscribeSampleActivity.c;
                if (dVar3 == null) {
                    c3.b.h("binding");
                    throw null;
                }
                dVar3.f1602e.setText(u0.e(exc, new StringBuilder("unsubscribe wearing change failed ")));
                return;
            case 5:
                int i8 = StatusSubscribeSampleActivity.f1708f;
                c3.b.e(statusSubscribeSampleActivity, "this$0");
                c3.b.e(exc, "it");
                c1.d dVar4 = statusSubscribeSampleActivity.c;
                if (dVar4 == null) {
                    c3.b.h("binding");
                    throw null;
                }
                dVar4.f1602e.setText(u0.e(exc, new StringBuilder("subscribe  sleep change failed ")));
                return;
            case 7:
                int i9 = StatusSubscribeSampleActivity.f1708f;
                c3.b.e(statusSubscribeSampleActivity, "this$0");
                c3.b.e(exc, "it");
                c1.d dVar5 = statusSubscribeSampleActivity.c;
                if (dVar5 == null) {
                    c3.b.h("binding");
                    throw null;
                }
                dVar5.f1602e.setText(u0.e(exc, new StringBuilder("unsubscribe connection change failed ")));
                return;
            case 9:
                int i10 = StatusSubscribeSampleActivity.f1708f;
                c3.b.e(statusSubscribeSampleActivity, "this$0");
                c3.b.e(exc, "it");
                c1.d dVar6 = statusSubscribeSampleActivity.c;
                if (dVar6 == null) {
                    c3.b.h("binding");
                    throw null;
                }
                dVar6.f1602e.setText(u0.e(exc, new StringBuilder("subscribe  charging change failed ")));
                return;
            case 11:
                int i11 = StatusSubscribeSampleActivity.f1708f;
                c3.b.e(statusSubscribeSampleActivity, "this$0");
                c3.b.e(exc, "it");
                c1.d dVar7 = statusSubscribeSampleActivity.c;
                if (dVar7 == null) {
                    c3.b.h("binding");
                    throw null;
                }
                dVar7.f1602e.setText(u0.e(exc, new StringBuilder("subscribe connection change failed ")));
                return;
            case 13:
                int i12 = StatusSubscribeSampleActivity.f1708f;
                c3.b.e(statusSubscribeSampleActivity, "this$0");
                c3.b.e(exc, "it");
                c1.d dVar8 = statusSubscribeSampleActivity.c;
                if (dVar8 == null) {
                    c3.b.h("binding");
                    throw null;
                }
                dVar8.f1602e.setText(u0.e(exc, new StringBuilder("subscribe  wearing change failed ")));
                return;
            case 15:
                int i13 = StatusSubscribeSampleActivity.f1708f;
                c3.b.e(statusSubscribeSampleActivity, "this$0");
                c3.b.e(exc, "it");
                c1.d dVar9 = statusSubscribeSampleActivity.c;
                if (dVar9 == null) {
                    c3.b.h("binding");
                    throw null;
                }
                dVar9.f1602e.setText(u0.e(exc, new StringBuilder("unsubscribe sleep change failed ")));
                return;
        }
    }

    @Override // com.xiaomi.xms.wearable.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        int i4 = this.f2678a;
        StatusSubscribeSampleActivity statusSubscribeSampleActivity = this.f2679b;
        switch (i4) {
            case 0:
                List list = (List) obj;
                int i5 = StatusSubscribeSampleActivity.f1708f;
                c3.b.e(statusSubscribeSampleActivity, "this$0");
                if (list.size() > 0) {
                    statusSubscribeSampleActivity.f1710e = (Node) list.get(0);
                }
                c1.d dVar = statusSubscribeSampleActivity.c;
                if (dVar == null) {
                    c3.b.h("binding");
                    throw null;
                }
                dVar.f1602e.setText(String.valueOf(statusSubscribeSampleActivity.f1710e));
                return;
            case 1:
            case 3:
            case 5:
            case 7:
            case 9:
            case 11:
            case 13:
            default:
                int i6 = StatusSubscribeSampleActivity.f1708f;
                c3.b.e(statusSubscribeSampleActivity, "this$0");
                c1.d dVar2 = statusSubscribeSampleActivity.c;
                if (dVar2 != null) {
                    dVar2.f1602e.setText("unsubscribe charging change success");
                    return;
                } else {
                    c3.b.h("binding");
                    throw null;
                }
            case 2:
                int i7 = StatusSubscribeSampleActivity.f1708f;
                c3.b.e(statusSubscribeSampleActivity, "this$0");
                c1.d dVar3 = statusSubscribeSampleActivity.c;
                if (dVar3 != null) {
                    dVar3.f1602e.setText("unsubscribe wearing change success");
                    return;
                } else {
                    c3.b.h("binding");
                    throw null;
                }
            case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                int i8 = StatusSubscribeSampleActivity.f1708f;
                c3.b.e(statusSubscribeSampleActivity, "this$0");
                c1.d dVar4 = statusSubscribeSampleActivity.c;
                if (dVar4 != null) {
                    dVar4.f1602e.setText("subscribe  sleep change success");
                    return;
                } else {
                    c3.b.h("binding");
                    throw null;
                }
            case 6:
                int i9 = StatusSubscribeSampleActivity.f1708f;
                c3.b.e(statusSubscribeSampleActivity, "this$0");
                c1.d dVar5 = statusSubscribeSampleActivity.c;
                if (dVar5 != null) {
                    dVar5.f1602e.setText("unsubscribe connection change success");
                    return;
                } else {
                    c3.b.h("binding");
                    throw null;
                }
            case 8:
                int i10 = StatusSubscribeSampleActivity.f1708f;
                c3.b.e(statusSubscribeSampleActivity, "this$0");
                c1.d dVar6 = statusSubscribeSampleActivity.c;
                if (dVar6 != null) {
                    dVar6.f1602e.setText("subscribe  charging change success");
                    return;
                } else {
                    c3.b.h("binding");
                    throw null;
                }
            case Emitter.MAX_INDENT /* 10 */:
                int i11 = StatusSubscribeSampleActivity.f1708f;
                c3.b.e(statusSubscribeSampleActivity, "this$0");
                c1.d dVar7 = statusSubscribeSampleActivity.c;
                if (dVar7 != null) {
                    dVar7.f1602e.setText("subscribe connection change success");
                    return;
                } else {
                    c3.b.h("binding");
                    throw null;
                }
            case 12:
                int i12 = StatusSubscribeSampleActivity.f1708f;
                c3.b.e(statusSubscribeSampleActivity, "this$0");
                c1.d dVar8 = statusSubscribeSampleActivity.c;
                if (dVar8 != null) {
                    dVar8.f1602e.setText("subscribe  wearing change success");
                    return;
                } else {
                    c3.b.h("binding");
                    throw null;
                }
            case 14:
                int i13 = StatusSubscribeSampleActivity.f1708f;
                c3.b.e(statusSubscribeSampleActivity, "this$0");
                c1.d dVar9 = statusSubscribeSampleActivity.c;
                if (dVar9 != null) {
                    dVar9.f1602e.setText("unsubscribe sleep change success");
                    return;
                } else {
                    c3.b.h("binding");
                    throw null;
                }
        }
    }
}
