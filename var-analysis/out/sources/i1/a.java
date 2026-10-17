package i1;

import androidx.fragment.app.u0;
import com.azuma.syclass.ui.sample.CommonSampleActivity;
import com.xiaomi.xms.wearable.node.Node;
import com.xiaomi.xms.wearable.tasks.OnFailureListener;
import com.xiaomi.xms.wearable.tasks.OnSuccessListener;
import java.util.List;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final /* synthetic */ class a implements OnSuccessListener, OnFailureListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2669a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CommonSampleActivity f2670b;

    public /* synthetic */ a(CommonSampleActivity commonSampleActivity, int i4) {
        this.f2669a = i4;
        this.f2670b = commonSampleActivity;
    }

    @Override // com.xiaomi.xms.wearable.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        int i4 = this.f2669a;
        CommonSampleActivity commonSampleActivity = this.f2670b;
        switch (i4) {
            case 1:
                int i5 = CommonSampleActivity.f1697h;
                c3.b.e(commonSampleActivity, "this$0");
                c3.b.e(exc, "it");
                c1.b bVar = commonSampleActivity.c;
                if (bVar == null) {
                    c3.b.h("binding");
                    throw null;
                }
                bVar.f1593e.setText(u0.e(exc, new StringBuilder("get connected nodes failed message = ")));
                return;
            case 2:
            default:
                int i6 = CommonSampleActivity.f1697h;
                c3.b.e(commonSampleActivity, "this$0");
                c3.b.e(exc, "it");
                c1.b bVar2 = commonSampleActivity.c;
                if (bVar2 == null) {
                    c3.b.h("binding");
                    throw null;
                }
                bVar2.f1593e.setText(u0.e(exc, new StringBuilder("get watch app installed failed exception:")));
                return;
            case 3:
                int i7 = CommonSampleActivity.f1697h;
                c3.b.e(commonSampleActivity, "this$0");
                c3.b.e(exc, "it");
                c1.b bVar3 = commonSampleActivity.c;
                if (bVar3 == null) {
                    c3.b.h("binding");
                    throw null;
                }
                bVar3.f1593e.setText(u0.e(exc, new StringBuilder("launch app failed ")));
                return;
        }
    }

    @Override // com.xiaomi.xms.wearable.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        int i4 = this.f2669a;
        CommonSampleActivity commonSampleActivity = this.f2670b;
        switch (i4) {
            case 0:
                List list = (List) obj;
                int i5 = CommonSampleActivity.f1697h;
                c3.b.e(commonSampleActivity, "this$0");
                if (list.size() > 0) {
                    commonSampleActivity.g = (Node) list.get(0);
                }
                c1.b bVar = commonSampleActivity.c;
                if (bVar == null) {
                    c3.b.h("binding");
                    throw null;
                }
                bVar.f1593e.setText(String.valueOf(commonSampleActivity.g));
                return;
            case 1:
            default:
                Boolean bool = (Boolean) obj;
                int i6 = CommonSampleActivity.f1697h;
                c3.b.e(commonSampleActivity, "this$0");
                c1.b bVar2 = commonSampleActivity.c;
                if (bVar2 == null) {
                    c3.b.h("binding");
                    throw null;
                }
                bVar2.f1593e.setText("get watch app installed result is " + bool);
                return;
            case 2:
                int i7 = CommonSampleActivity.f1697h;
                c3.b.e(commonSampleActivity, "this$0");
                c1.b bVar3 = commonSampleActivity.c;
                if (bVar3 != null) {
                    bVar3.f1593e.setText("launch app success");
                    return;
                } else {
                    c3.b.h("binding");
                    throw null;
                }
        }
    }
}
