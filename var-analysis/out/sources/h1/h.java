package h1;

import com.azuma.syclass.ui.message.MessageFragment;
import com.azuma.syclass.ui.message.MessageFragment.a;
import java.io.File;
import java.util.ArrayList;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class h extends c3.c implements b3.a<u2.d> {
    public final /* synthetic */ MessageFragment c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONArray f2597d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f2598e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ JSONObject f2599f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(MessageFragment messageFragment, JSONArray jSONArray, JSONObject jSONObject, boolean z3) {
        super(0);
        this.c = messageFragment;
        this.f2597d = jSONArray;
        this.f2598e = z3;
        this.f2599f = jSONObject;
    }

    @Override // b3.a
    public final u2.d a() {
        JSONArray jSONArray;
        int i4;
        boolean z3 = this.f2598e;
        JSONObject jSONObject = this.f2599f;
        int i5 = MessageFragment.f1684b0;
        MessageFragment messageFragment = this.c;
        messageFragment.getClass();
        ArrayList arrayList = new ArrayList();
        int i6 = 0;
        while (true) {
            jSONArray = this.f2597d;
            if (i6 >= jSONArray.length()) {
                break;
            }
            JSONArray jSONArray2 = new JSONArray();
            for (int i7 = 0; i7 < 15 && (i4 = i6 + i7) < jSONArray.length(); i7++) {
                jSONArray2.put(jSONArray.opt(i4));
            }
            arrayList.add(jSONArray2);
            i6 += 15;
        }
        if (arrayList.isEmpty()) {
            File file = l1.b.f2912a;
            l1.b.g("MessageFragment", "分片同步：切分后为空，回退到单包发送", null);
        } else {
            String uuid = UUID.randomUUID().toString();
            c3.b.d(uuid, "randomUUID().toString()");
            String substring = uuid.substring(0, 8);
            c3.b.d(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            File file2 = l1.b.f2912a;
            l1.b.e("MessageFragment", "启动分片同步会话", "sessionId=" + substring + ", 课程=" + jSONArray.length() + ", 分片=" + arrayList.size());
            MessageFragment.a aVar = messageFragment.new a(substring, arrayList, z3, jSONObject, jSONArray.length());
            messageFragment.Z = aVar;
            aVar.i();
        }
        return u2.d.f3706a;
    }
}
