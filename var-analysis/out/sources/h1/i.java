package h1;

import android.content.Context;
import com.azuma.syclass.ui.message.MessageFragment;
import java.io.File;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class i extends c3.c implements b3.a<u2.d> {
    public final /* synthetic */ JSONArray c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f2600d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f2601e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MessageFragment f2602f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(MessageFragment messageFragment, JSONArray jSONArray, JSONObject jSONObject, boolean z3) {
        super(0);
        this.c = jSONArray;
        this.f2600d = z3;
        this.f2601e = jSONObject;
        this.f2602f = messageFragment;
    }

    @Override // b3.a
    public final u2.d a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "pushTimetable");
        jSONObject.put("classes", this.c);
        jSONObject.put("autoAddBreaks", this.f2600d);
        JSONObject jSONObject2 = this.f2601e;
        if (jSONObject2 != null) {
            jSONObject.put("abTag", jSONObject2);
        }
        l1.h hVar = l1.h.f2925a;
        MessageFragment messageFragment = this.f2602f;
        Context O = messageFragment.O();
        hVar.getClass();
        jSONObject.put("weekMode", l1.h.f(O));
        c1.g gVar = messageFragment.U;
        c3.b.c(gVar);
        gVar.f1630h.setText("状态：向手环强制推送课表...");
        File file = l1.b.f2912a;
        l1.b.f("DEBUG", "MessageFragment", "pushTimetable payload", jSONObject.toString());
        a1.h.f23a.getClass();
        a1.h.g(jSONObject);
        return u2.d.f3706a;
    }
}
