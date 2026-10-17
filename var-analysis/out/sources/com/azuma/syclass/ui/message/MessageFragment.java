package com.azuma.syclass.ui.message;

import a1.c;
import a1.h;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.n;
import androidx.fragment.app.u0;
import androidx.navigation.s;
import c1.g;
import com.azuma.syclass.ui.message.MessageFragment;
import com.google.android.material.button.MaterialButton;
import com.xiaomi.xms.wearable.Wearable;
import com.xiaomi.xms.wearable.auth.AuthApi;
import com.xiaomi.xms.wearable.auth.Permission;
import com.xiaomi.xms.wearable.node.Node;
import com.xiaomi.xms.wearable.node.NodeApi;
import com.xiaomi.xms.wearable.tasks.Task;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import l1.e;
import org.json.JSONArray;
import org.json.JSONObject;
import u2.d;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class MessageFragment extends n {

    /* renamed from: b0, reason: collision with root package name */
    public static final /* synthetic */ int f1684b0 = 0;
    public g U;
    public NodeApi V;
    public AuthApi W;
    public Node X;
    public boolean Y;
    public a Z;

    /* renamed from: a0, reason: collision with root package name */
    public final h1.a f1685a0 = new h1.a(0, this);

    public final class a {

        /* renamed from: a, reason: collision with root package name */
        public final String f1686a;

        /* renamed from: b, reason: collision with root package name */
        public final List<JSONArray> f1687b;
        public final boolean c;

        /* renamed from: d, reason: collision with root package name */
        public final JSONObject f1688d;

        /* renamed from: e, reason: collision with root package name */
        public final int f1689e;
        public int g;

        /* renamed from: h, reason: collision with root package name */
        public int f1691h;

        /* renamed from: i, reason: collision with root package name */
        public int f1692i;

        /* renamed from: j, reason: collision with root package name */
        public int f1693j;

        /* renamed from: l, reason: collision with root package name */
        public c f1695l;

        /* renamed from: f, reason: collision with root package name */
        public final String f1690f = "ChunkedPush";

        /* renamed from: k, reason: collision with root package name */
        public final Handler f1694k = new Handler(Looper.getMainLooper());

        public a(String str, ArrayList arrayList, boolean z3, JSONObject jSONObject, int i4) {
            this.f1686a = str;
            this.f1687b = arrayList;
            this.c = z3;
            this.f1688d = jSONObject;
            this.f1689e = i4;
        }

        public final void a(String str) {
            File file = l1.b.f2912a;
            l1.b.g(this.f1690f, "中止分片同步会话", "sessionId=" + this.f1686a + ", reason=" + str);
            b();
            this.g = 5;
            j("状态：分片同步已中止（" + str + (char) 65289);
        }

        public final void b() {
            c cVar = this.f1695l;
            if (cVar != null) {
                this.f1694k.removeCallbacks(cVar);
            }
            this.f1695l = null;
        }

        public final void c(JSONObject jSONObject) {
            boolean a4 = c3.b.a(jSONObject.optString("sessionId"), this.f1686a);
            String str = this.f1690f;
            if (!a4) {
                File file = l1.b.f2912a;
                l1.b.g(str, "ACK 会话不匹配，忽略", jSONObject.toString());
                return;
            }
            String optString = jSONObject.optString("phase");
            if (!jSONObject.optBoolean("ok", true)) {
                String optString2 = jSONObject.optString("message", "");
                File file2 = l1.b.f2912a;
                l1.b.g(str, "手环返回 ACK 失败", "phase=" + optString + ", msg=" + optString2);
                StringBuilder sb = new StringBuilder("手环报错：");
                sb.append(optString2);
                e(sb.toString());
                return;
            }
            b();
            this.f1692i = 0;
            if (c3.b.a(optString, "start")) {
                if (this.g == 1) {
                    g(0);
                    return;
                }
                File file3 = l1.b.f2912a;
                StringBuilder sb2 = new StringBuilder("phase=");
                int i4 = MessageFragment.f1684b0;
                sb2.append(b.a(this.g));
                l1.b.g(str, "状态不匹配的 start ACK，忽略", sb2.toString());
                return;
            }
            if (!c3.b.a(optString, "part")) {
                File file4 = l1.b.f2912a;
                l1.b.g(str, "未知 ACK phase", optString);
                return;
            }
            if (this.g != 2) {
                File file5 = l1.b.f2912a;
                StringBuilder sb3 = new StringBuilder("phase=");
                int i5 = MessageFragment.f1684b0;
                sb3.append(b.a(this.g));
                l1.b.g(str, "状态不匹配的 part ACK，忽略", sb3.toString());
                return;
            }
            int optInt = jSONObject.optInt("index", -1);
            if (optInt == this.f1691h) {
                int i6 = optInt + 1;
                if (i6 < this.f1687b.size()) {
                    g(i6);
                    return;
                } else {
                    h();
                    return;
                }
            }
            File file6 = l1.b.f2912a;
            l1.b.g(str, "ACK 分片序号不匹配", "expected=" + this.f1691h + ", got=" + optInt);
        }

        public final void d(JSONObject jSONObject) {
            String sb;
            String str;
            String optString = jSONObject.optString("sessionId");
            String str2 = this.f1686a;
            boolean a4 = c3.b.a(optString, str2);
            String str3 = this.f1690f;
            if (!a4) {
                File file = l1.b.f2912a;
                str = "Result 会话不匹配，忽略";
                sb = jSONObject.toString();
            } else {
                if (this.g == 3) {
                    b();
                    boolean optBoolean = jSONObject.optBoolean("success", false);
                    MessageFragment messageFragment = MessageFragment.this;
                    if (optBoolean) {
                        int optInt = jSONObject.optInt("count", this.f1689e);
                        this.g = 4;
                        File file2 = l1.b.f2912a;
                        l1.b.e(str3, "分片同步完成", "sessionId=" + str2 + ", count=" + optInt + ", 重传次数=" + this.f1693j);
                        StringBuilder sb2 = new StringBuilder("状态：同步成功 ✓ 共 ");
                        sb2.append(optInt);
                        sb2.append(" 条课程");
                        j(sb2.toString());
                        if (messageFragment.Z != this) {
                            return;
                        }
                    } else {
                        String optString2 = jSONObject.optString("message", "未知错误");
                        File file3 = l1.b.f2912a;
                        l1.b.g(str3, "手环解析失败", "sessionId=" + str2 + ", msg=" + optString2);
                        int i4 = this.f1693j;
                        if (i4 < 3) {
                            this.f1693j = i4 + 1;
                            l1.b.e(str3, "解析失败，重新整轮发送", "次数=" + this.f1693j);
                            j("状态：手环解析失败，重新发送（第" + this.f1693j + " 次）...");
                            i();
                            return;
                        }
                        this.g = 5;
                        l1.b.c(str3, "分片同步最终失败", "sessionId=" + str2 + ", msg=" + optString2);
                        StringBuilder sb3 = new StringBuilder("状态：同步失败：");
                        sb3.append(optString2);
                        j(sb3.toString());
                        if (messageFragment.Z != this) {
                            return;
                        }
                    }
                    messageFragment.Z = null;
                    return;
                }
                File file4 = l1.b.f2912a;
                StringBuilder sb4 = new StringBuilder("phase=");
                int i5 = MessageFragment.f1684b0;
                sb4.append(b.a(this.g));
                sb = sb4.toString();
                str = "状态不匹配的 Result，忽略";
            }
            l1.b.g(str3, str, sb);
        }

        public final void e(String str) {
            int i4 = this.f1692i;
            String str2 = this.f1690f;
            if (i4 >= 3) {
                File file = l1.b.f2912a;
                StringBuilder sb = new StringBuilder("sessionId=");
                sb.append(this.f1686a);
                sb.append(", phase=");
                int i5 = MessageFragment.f1684b0;
                sb.append(b.a(this.g));
                sb.append(", reason=");
                sb.append(str);
                l1.b.c(str2, "单步重试已达上限，会话失败", sb.toString());
                this.g = 5;
                b();
                j("状态：同步失败（" + str + (char) 65289);
                MessageFragment messageFragment = MessageFragment.this;
                if (messageFragment.Z == this) {
                    messageFragment.Z = null;
                    return;
                }
                return;
            }
            this.f1692i = i4 + 1;
            j("状态：超时重试（第" + this.f1692i + " 次，" + str + "）...");
            int i6 = this.g;
            if (i6 == 1) {
                i();
                return;
            }
            if (i6 == 2) {
                g(this.f1691h);
                return;
            }
            if (i6 == 3) {
                h();
                return;
            }
            File file2 = l1.b.f2912a;
            StringBuilder sb2 = new StringBuilder("phase=");
            int i7 = MessageFragment.f1684b0;
            sb2.append(b.a(this.g));
            l1.b.g(str2, "当前阶段不可重试", sb2.toString());
        }

        public final void f() {
            b();
            c cVar = new c(1, this);
            this.f1695l = cVar;
            this.f1694k.postDelayed(cVar, 10000L);
        }

        public final void g(int i4) {
            this.g = 2;
            this.f1691h = i4;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "pushTimetableChunkPart");
            String str = this.f1686a;
            jSONObject.put("sessionId", str);
            jSONObject.put("index", i4);
            List<JSONArray> list = this.f1687b;
            jSONObject.put("total", list.size());
            jSONObject.put("classes", list.get(i4));
            File file = l1.b.f2912a;
            l1.b.e(this.f1690f, "发送 chunkPart", "sessionId=" + str + ", index=" + i4 + '/' + list.size() + ", count=" + list.get(i4).length());
            StringBuilder sb = new StringBuilder("状态：发送分片 ");
            sb.append(i4 + 1);
            sb.append('/');
            sb.append(list.size());
            sb.append(" ...");
            j(sb.toString());
            h.f23a.getClass();
            h.g(jSONObject);
            f();
        }

        public final void h() {
            this.g = 3;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "pushTimetableChunkFinish");
            String str = this.f1686a;
            jSONObject.put("sessionId", str);
            jSONObject.put("total", this.f1687b.size());
            jSONObject.put("totalClasses", this.f1689e);
            File file = l1.b.f2912a;
            l1.b.e(this.f1690f, "发送 chunkFinish", u0.f("sessionId=", str));
            j("状态：等待手环解析课表...");
            h.f23a.getClass();
            h.g(jSONObject);
            f();
        }

        public final void i() {
            this.g = 1;
            this.f1691h = 0;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "pushTimetableChunkStart");
            String str = this.f1686a;
            jSONObject.put("sessionId", str);
            List<JSONArray> list = this.f1687b;
            jSONObject.put("total", list.size());
            int i4 = this.f1689e;
            jSONObject.put("totalClasses", i4);
            jSONObject.put("autoAddBreaks", this.c);
            JSONObject jSONObject2 = this.f1688d;
            if (jSONObject2 != null) {
                jSONObject.put("abTag", jSONObject2);
            }
            l1.h hVar = l1.h.f2925a;
            Context O = MessageFragment.this.O();
            hVar.getClass();
            jSONObject.put("weekMode", l1.h.f(O));
            File file = l1.b.f2912a;
            l1.b.e(this.f1690f, "发送 chunkStart", "sessionId=" + str + ", total=" + list.size() + ", classes=" + i4);
            StringBuilder sb = new StringBuilder("状态：开始分片同步（共");
            sb.append(list.size());
            sb.append("片，");
            sb.append(i4);
            sb.append(" 条课程）...");
            j(sb.toString());
            h.f23a.getClass();
            h.g(jSONObject);
            f();
        }

        public final void j(String str) {
            try {
                g gVar = MessageFragment.this.U;
                TextView textView = gVar != null ? gVar.f1630h : null;
                if (textView == null) {
                    return;
                }
                textView.setText(str);
            } catch (Exception unused) {
            }
        }
    }

    public static final class b {
        public static final String a(int i4) {
            int i5 = MessageFragment.f1684b0;
            if (i4 == 0) {
                return "IDLE";
            }
            if (i4 == 1) {
                return "WAIT_START_ACK";
            }
            if (i4 == 2) {
                return "WAIT_CHUNK_ACK";
            }
            if (i4 == 3) {
                return "WAIT_FINISH_RESULT";
            }
            if (i4 == 4) {
                return "DONE";
            }
            if (i4 == 5) {
                return "FAILED";
            }
            return "UNKNOWN(" + i4 + ')';
        }
    }

    static {
        new b();
    }

    @Override // androidx.fragment.app.n
    public final void B() {
        this.E = true;
        T();
    }

    @Override // androidx.fragment.app.n
    public final void D() {
        this.E = true;
        h.f23a.getClass();
        h1.a aVar = this.f1685a0;
        c3.b.e(aVar, "callback");
        h.f31k.add(aVar);
        h.a();
    }

    @Override // androidx.fragment.app.n
    public final void E() {
        this.E = true;
        h.f23a.getClass();
        h1.a aVar = this.f1685a0;
        c3.b.e(aVar, "callback");
        h.f31k.remove(aVar);
    }

    @Override // androidx.fragment.app.n
    public final void F(View view) {
        c3.b.e(view, "view");
        g gVar = this.U;
        c3.b.c(gVar);
        final int i4 = 0;
        gVar.f1628e.setOnClickListener(new View.OnClickListener(this) { // from class: h1.b

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ MessageFragment f2590d;

            {
                this.f2590d = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:33:0x00b5  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x00ca  */
            @Override // android.view.View.OnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onClick(android.view.View r23) {
                /*
                    Method dump skipped, instructions count: 706
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: h1.b.onClick(android.view.View):void");
            }
        });
        g gVar2 = this.U;
        c3.b.c(gVar2);
        final int i5 = 1;
        gVar2.c.setOnClickListener(new View.OnClickListener(this) { // from class: h1.b

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ MessageFragment f2590d;

            {
                this.f2590d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                /*
                    Method dump skipped, instructions count: 706
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: h1.b.onClick(android.view.View):void");
            }
        });
        g gVar3 = this.U;
        c3.b.c(gVar3);
        final int i6 = 2;
        gVar3.f1627d.setOnClickListener(new View.OnClickListener(this) { // from class: h1.b

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ MessageFragment f2590d;

            {
                this.f2590d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                /*
                    Method dump skipped, instructions count: 706
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: h1.b.onClick(android.view.View):void");
            }
        });
        g gVar4 = this.U;
        c3.b.c(gVar4);
        final int i7 = 3;
        gVar4.f1626b.setOnClickListener(new View.OnClickListener(this) { // from class: h1.b

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ MessageFragment f2590d;

            {
                this.f2590d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                /*
                    Method dump skipped, instructions count: 706
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: h1.b.onClick(android.view.View):void");
            }
        });
        g gVar5 = this.U;
        c3.b.c(gVar5);
        final int i8 = 4;
        gVar5.f1625a.setOnClickListener(new View.OnClickListener(this) { // from class: h1.b

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ MessageFragment f2590d;

            {
                this.f2590d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                /*
                    Method dump skipped, instructions count: 706
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: h1.b.onClick(android.view.View):void");
            }
        });
        T();
        V();
    }

    public final void T() {
        e eVar = e.f2921a;
        Context O = O();
        eVar.getClass();
        int c = e.c(O);
        g gVar = this.U;
        c3.b.c(gVar);
        Button button = gVar.f1628e;
        c3.b.d(button, "binding.btnRefreshDevice");
        e.b(button, c);
        g gVar2 = this.U;
        c3.b.c(gVar2);
        Button button2 = gVar2.c;
        c3.b.d(button2, "binding.btnPullTimetable");
        e.b(button2, c);
        g gVar3 = this.U;
        c3.b.c(gVar3);
        MaterialButton materialButton = gVar3.f1627d;
        c3.b.d(materialButton, "binding.btnPushTimetable");
        e.a(materialButton, O());
        g gVar4 = this.U;
        c3.b.c(gVar4);
        MaterialButton materialButton2 = gVar4.f1626b;
        c3.b.d(materialButton2, "binding.btnLaunchWearApp");
        e.a(materialButton2, O());
        g gVar5 = this.U;
        c3.b.c(gVar5);
        MaterialButton materialButton3 = gVar5.f1625a;
        c3.b.d(materialButton3, "binding.btnInstallQuickApp");
        e.a(materialButton3, O());
    }

    public final void U(Node node, b3.a<d> aVar) {
        Task<boolean[]> checkPermissions;
        Task<boolean[]> addOnSuccessListener;
        if (this.Y) {
            aVar.a();
            return;
        }
        Permission[] permissionArr = {Permission.DEVICE_MANAGER, Permission.NOTIFY};
        g gVar = this.U;
        c3.b.c(gVar);
        gVar.f1630h.setText("状态：检查权限中...");
        AuthApi authApi = this.W;
        if (authApi == null || (checkPermissions = authApi.checkPermissions(node.id, permissionArr)) == null || (addOnSuccessListener = checkPermissions.addOnSuccessListener(new h1.d(this, aVar, node))) == null) {
            return;
        }
        addOnSuccessListener.addOnFailureListener(new h1.d(this, node, aVar));
    }

    public final void V() {
        Task<List<Node>> connectedNodes;
        Task<List<Node>> addOnSuccessListener;
        File file = l1.b.f2912a;
        l1.b.e("MessageFragment", "开始搜索已连接设备", null);
        g gVar = this.U;
        c3.b.c(gVar);
        gVar.f1630h.setText("状态：正在搜索已连接设备...");
        NodeApi nodeApi = this.V;
        if (nodeApi == null || (connectedNodes = nodeApi.getConnectedNodes()) == null || (addOnSuccessListener = connectedNodes.addOnSuccessListener(new h1.c(this, 0))) == null) {
            return;
        }
        addOnSuccessListener.addOnFailureListener(new h1.c(this, 1));
    }

    public final void W(Node node, b3.a<d> aVar) {
        Task<Permission[]> requestPermission;
        Task<Permission[]> addOnSuccessListener;
        g gVar = this.U;
        c3.b.c(gVar);
        gVar.f1630h.setText("状态：请求穿戴权限中...");
        AuthApi authApi = this.W;
        if (authApi == null || (requestPermission = authApi.requestPermission(node.id, Permission.DEVICE_MANAGER, Permission.NOTIFY)) == null || (addOnSuccessListener = requestPermission.addOnSuccessListener(new h1.e(0, this, aVar))) == null) {
            return;
        }
        addOnSuccessListener.addOnFailureListener(new h1.c(this, 4));
    }

    public final void X(JSONArray jSONArray) {
        try {
            File file = new File(O().getFilesDir(), "timetable.json");
            String jSONArray2 = jSONArray.toString();
            c3.b.d(jSONArray2, "arr.toString()");
            v2.e.q(file, jSONArray2);
            s.H(O());
        } catch (Exception e4) {
            File file2 = l1.b.f2912a;
            l1.b.c("MessageFragment", "保存本地课表失败", e4);
        }
    }

    @Override // androidx.fragment.app.n
    public final void s(Context context) {
        c3.b.e(context, "context");
        super.s(context);
        Context applicationContext = context.getApplicationContext();
        this.V = Wearable.getNodeApi(applicationContext);
        this.W = Wearable.getAuthApi(applicationContext);
        h hVar = h.f23a;
        c3.b.d(applicationContext, "appCtx");
        hVar.getClass();
        h.d(applicationContext);
    }

    @Override // androidx.fragment.app.n
    public final View v(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        c3.b.e(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(2131427383, viewGroup, false);
        int i4 = 2131230824;
        MaterialButton materialButton = (MaterialButton) s.t(inflate, 2131230824);
        if (materialButton != null) {
            i4 = 2131230825;
            MaterialButton materialButton2 = (MaterialButton) s.t(inflate, 2131230825);
            if (materialButton2 != null) {
                i4 = 2131230828;
                Button button = (Button) s.t(inflate, 2131230828);
                if (button != null) {
                    i4 = 2131230829;
                    MaterialButton materialButton3 = (MaterialButton) s.t(inflate, 2131230829);
                    if (materialButton3 != null) {
                        i4 = 2131230831;
                        Button button2 = (Button) s.t(inflate, 2131230831);
                        if (button2 != null) {
                            i4 = 2131230982;
                            if (((LinearLayout) s.t(inflate, 2131230982)) != null) {
                                i4 = 2131230984;
                                if (((LinearLayout) s.t(inflate, 2131230984)) != null) {
                                    i4 = 2131231169;
                                    SwitchCompat switchCompat = (SwitchCompat) s.t(inflate, 2131231169);
                                    if (switchCompat != null) {
                                        i4 = 2131231225;
                                        TextView textView = (TextView) s.t(inflate, 2131231225);
                                        if (textView != null) {
                                            i4 = 2131231237;
                                            if (((TextView) s.t(inflate, 2131231237)) != null) {
                                                i4 = 2131231248;
                                                TextView textView2 = (TextView) s.t(inflate, 2131231248);
                                                if (textView2 != null) {
                                                    i4 = 2131231249;
                                                    if (((TextView) s.t(inflate, 2131231249)) != null) {
                                                        i4 = 2131231253;
                                                        if (((TextView) s.t(inflate, 2131231253)) != null) {
                                                            ScrollView scrollView = (ScrollView) inflate;
                                                            this.U = new g(scrollView, materialButton, materialButton2, button, materialButton3, button2, switchCompat, textView, textView2);
                                                            c3.b.d(scrollView, "binding.root");
                                                            return scrollView;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i4)));
    }

    @Override // androidx.fragment.app.n
    public final void w() {
        this.E = true;
        a aVar = this.Z;
        if (aVar != null) {
            aVar.a("Fragment 销毁");
        }
        this.Z = null;
        this.U = null;
    }
}
