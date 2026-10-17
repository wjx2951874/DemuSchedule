package h1;

import com.azuma.syclass.ui.message.MessageFragment;
import org.json.JSONObject;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class g extends c3.c implements b3.a<u2.d> {
    public final /* synthetic */ MessageFragment c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(MessageFragment messageFragment) {
        super(0);
        this.c = messageFragment;
    }

    @Override // b3.a
    public final u2.d a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "requestTimetable");
        c1.g gVar = this.c.U;
        c3.b.c(gVar);
        gVar.f1630h.setText("状态：向手环请求课表...");
        a1.h.f23a.getClass();
        a1.h.g(jSONObject);
        return u2.d.f3706a;
    }
}
