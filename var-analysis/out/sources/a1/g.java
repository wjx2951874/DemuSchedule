package a1;

import com.xiaomi.xms.wearable.tasks.OnFailureListener;
import com.xiaomi.xms.wearable.tasks.OnSuccessListener;
import java.io.File;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final /* synthetic */ class g implements OnSuccessListener, OnFailureListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b3.a f22a;

    @Override // com.xiaomi.xms.wearable.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        b3.a aVar = this.f22a;
        c3.b.e(aVar, "$doRegister");
        c3.b.e(exc, "it");
        File file = l1.b.f2912a;
        l1.b.g("WearMessageCenter", "移除旧监听器失败（可能本就不存在），继续注册", null);
        aVar.a();
    }

    @Override // com.xiaomi.xms.wearable.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        b3.a aVar = this.f22a;
        c3.b.e(aVar, "$doRegister");
        aVar.a();
    }
}
