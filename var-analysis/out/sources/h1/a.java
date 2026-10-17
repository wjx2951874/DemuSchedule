package h1;

import a1.h;
import android.content.Context;
import android.widget.TextView;
import androidx.fragment.app.n;
import androidx.navigation.s;
import com.azuma.syclass.ui.message.MessageFragment;
import com.azuma.syclass.ui.settings.SettingsFragment;
import java.io.File;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final /* synthetic */ class a implements h.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2588a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f2589b;

    public /* synthetic */ a(int i4, n nVar) {
        this.f2588a = i4;
        this.f2589b = nVar;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // a1.h.b
    public final void a(String str) {
        TextView textView;
        String str2;
        String str3;
        String str4;
        int i4 = this.f2588a;
        n nVar = this.f2589b;
        switch (i4) {
            case 0:
                MessageFragment messageFragment = (MessageFragment) nVar;
                int i5 = MessageFragment.f1684b0;
                c3.b.e(messageFragment, "this$0");
                File file = l1.b.f2912a;
                l1.b.e("MessageFragment", "收到手环消息(经由中心)", str);
                try {
                    l1.b.e("MessageFragment", "收到手环原始消息", str);
                    JSONObject jSONObject = new JSONObject(str);
                    String optString = jSONObject.optString("type");
                    l1.b.e("MessageFragment", "处理手环消息", "type=" + optString);
                    if (optString != null) {
                        switch (optString.hashCode()) {
                            case -1962439573:
                                if (!optString.equals("timetableData")) {
                                    break;
                                } else {
                                    JSONArray optJSONArray = jSONObject.optJSONArray("classes");
                                    if (optJSONArray == null) {
                                        optJSONArray = new JSONArray();
                                    }
                                    JSONObject optJSONObject = jSONObject.optJSONObject("abTag");
                                    l1.b.e("MessageFragment", "收到课表数据", "课程数量：" + optJSONArray.length());
                                    messageFragment.X(optJSONArray);
                                    if (optJSONObject != null) {
                                        l1.h hVar = l1.h.f2925a;
                                        Context O = messageFragment.O();
                                        hVar.getClass();
                                        l1.h.a(O, optJSONObject);
                                    }
                                    s.H(messageFragment.O());
                                    c1.g gVar = messageFragment.U;
                                    c3.b.c(gVar);
                                    textView = gVar.f1630h;
                                    str2 = "状态：已从手环同步课表到本地";
                                    textView.setText(str2);
                                    break;
                                }
                            case 12707619:
                                if (!optString.equals("pushTimetableChunkAck")) {
                                    break;
                                } else {
                                    MessageFragment.a aVar = messageFragment.Z;
                                    if (aVar != null) {
                                        aVar.c(jSONObject);
                                        break;
                                    } else {
                                        str3 = "收到分片 ACK 但当前无活动会话";
                                        l1.b.g("MessageFragment", str3, str);
                                        break;
                                    }
                                }
                            case 32653427:
                                if (!optString.equals("timetableStatus")) {
                                    break;
                                } else {
                                    String optString2 = jSONObject.optString("phase", "unknown");
                                    l1.b.e("MessageFragment", "收到课表状态消息", "phase=" + optString2 + ", raw=" + str);
                                    c1.g gVar2 = messageFragment.U;
                                    c3.b.c(gVar2);
                                    textView = gVar2.f1630h;
                                    if (c3.b.a(optString2, "start")) {
                                        str2 = "状态：手环已开始处理课表请求...";
                                    } else {
                                        str2 = "状态：手环课表状态：" + optString2;
                                    }
                                    textView.setText(str2);
                                    break;
                                }
                            case 96784904:
                                if (!optString.equals("error")) {
                                    break;
                                } else {
                                    String optString3 = jSONObject.optString("code");
                                    String optString4 = jSONObject.optString("message");
                                    l1.b.c("MessageFragment", "手环返回错误", "code=" + optString3 + ", msg=" + optString4);
                                    c1.g gVar3 = messageFragment.U;
                                    c3.b.c(gVar3);
                                    TextView textView2 = gVar3.f1630h;
                                    if (c3.b.a(optString3, "NOT_ACTIVATED")) {
                                        str4 = "状态：应用未激活，拒绝访问";
                                    } else {
                                        str4 = "状态：手环返回错误：" + optString4;
                                    }
                                    textView2.setText(str4);
                                    MessageFragment.a aVar2 = messageFragment.Z;
                                    if (aVar2 != null && c3.b.a(optString3, "NOT_ACTIVATED")) {
                                        aVar2.a("应用未激活");
                                        messageFragment.Z = null;
                                        break;
                                    }
                                }
                                break;
                            case 1104452419:
                                if (!optString.equals("pushTimetableChunkResult")) {
                                    break;
                                } else {
                                    MessageFragment.a aVar3 = messageFragment.Z;
                                    if (aVar3 != null) {
                                        aVar3.d(jSONObject);
                                        break;
                                    } else {
                                        str3 = "收到分片同步结果但当前无活动会话";
                                        l1.b.g("MessageFragment", str3, str);
                                        break;
                                    }
                                }
                        }
                    }
                    if (!c3.b.a(optString, "logsData")) {
                        l1.b.g("MessageFragment", "收到未知类型消息", str);
                        c1.g gVar4 = messageFragment.U;
                        c3.b.c(gVar4);
                        gVar4.f1630h.setText("状态：收到未知消息：".concat(str));
                        break;
                    }
                } catch (Exception e4) {
                    File file2 = l1.b.f2912a;
                    l1.b.c("MessageFragment", "解析手环消息失败", e4);
                    c1.g gVar5 = messageFragment.U;
                    c3.b.c(gVar5);
                    gVar5.f1630h.setText("状态：解析手环消息失败");
                }
                break;
            default:
                SettingsFragment settingsFragment = (SettingsFragment) nVar;
                int i6 = SettingsFragment.f1711e0;
                c3.b.e(settingsFragment, "this$0");
                try {
                    JSONObject jSONObject2 = new JSONObject(str);
                    if (c3.b.a(jSONObject2.optString("type"), "logsData")) {
                        File file3 = l1.b.f2912a;
                        l1.b.e("SettingsFragment", "收到手环日志消息(经由中心)", null);
                        settingsFragment.W(jSONObject2);
                        break;
                    }
                } catch (Exception e5) {
                    File file4 = l1.b.f2912a;
                    l1.b.c("SettingsFragment", "解析手环日志消息失败", e5);
                    return;
                }
                break;
        }
    }
}
