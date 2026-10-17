package com.azuma.syclass.ui.timetable;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import c3.b;
import com.azuma.syclass.ui.timetable.TimetableActivity;
import com.xiaomi.xms.wearable.Wearable;
import com.xiaomi.xms.wearable.auth.AuthApi;
import com.xiaomi.xms.wearable.auth.Permission;
import com.xiaomi.xms.wearable.message.MessageApi;
import com.xiaomi.xms.wearable.node.Node;
import com.xiaomi.xms.wearable.node.NodeApi;
import com.xiaomi.xms.wearable.tasks.Task;
import i3.j;
import java.util.List;
import k1.c;
import l1.g;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class TimetableActivity extends Activity {

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f1716l = 0;
    public NodeApi c;

    /* renamed from: d, reason: collision with root package name */
    public MessageApi f1717d;

    /* renamed from: e, reason: collision with root package name */
    public AuthApi f1718e;

    /* renamed from: f, reason: collision with root package name */
    public Node f1719f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public Button f1720h;

    /* renamed from: i, reason: collision with root package name */
    public Button f1721i;

    /* renamed from: j, reason: collision with root package name */
    public EditText f1722j;

    /* renamed from: k, reason: collision with root package name */
    public TextView f1723k;

    public static final class a implements g.a {
        public a() {
        }

        @Override // l1.g.a
        public final void a() {
            TextView textView = TimetableActivity.this.f1723k;
            if (textView != null) {
                textView.setText("发送成功");
            } else {
                b.h("txtStatus");
                throw null;
            }
        }

        @Override // l1.g.a
        public final void b() {
            int i4 = (int) (1.0f * 100);
            TextView textView = TimetableActivity.this.f1723k;
            if (textView == null) {
                b.h("txtStatus");
                throw null;
            }
            textView.setText("发送中... " + i4 + '%');
        }

        @Override // l1.g.a
        public final void onFailure(Exception exc) {
            TextView textView = TimetableActivity.this.f1723k;
            if (textView == null) {
                b.h("txtStatus");
                throw null;
            }
            textView.setText("发送失败: " + exc.getMessage());
        }
    }

    public final void a(Node node, String str) {
        TextView textView = this.f1723k;
        if (textView == null) {
            b.h("txtStatus");
            throw null;
        }
        textView.setText("发送中...");
        MessageApi messageApi = this.f1717d;
        if (messageApi == null) {
            return;
        }
        Handler handler = g.f2924a;
        String str2 = node.id;
        b.d(str2, "node.id");
        byte[] bytes = str.getBytes(i3.a.f2744a);
        b.d(bytes, "this as java.lang.String).getBytes(charset)");
        g.a(messageApi, str2, bytes, new a());
    }

    public final void b(Node node, String str) {
        Task<boolean[]> checkPermissions;
        Task<boolean[]> addOnSuccessListener;
        if (this.g) {
            a(node, str);
            return;
        }
        Permission[] permissionArr = {Permission.DEVICE_MANAGER, Permission.NOTIFY};
        TextView textView = this.f1723k;
        if (textView == null) {
            b.h("txtStatus");
            throw null;
        }
        textView.setText("检查权限中...");
        AuthApi authApi = this.f1718e;
        if (authApi == null || (checkPermissions = authApi.checkPermissions(node.id, permissionArr)) == null || (addOnSuccessListener = checkPermissions.addOnSuccessListener(new c(this, node, str, 0))) == null) {
            return;
        }
        addOnSuccessListener.addOnFailureListener(new c(this, node, str, 1));
    }

    public final void c() {
        Task<List<Node>> connectedNodes;
        Task<List<Node>> addOnSuccessListener;
        TextView textView = this.f1723k;
        if (textView == null) {
            b.h("txtStatus");
            throw null;
        }
        textView.setText("正在获取已连接设备...");
        NodeApi nodeApi = this.c;
        if (nodeApi == null || (connectedNodes = nodeApi.getConnectedNodes()) == null || (addOnSuccessListener = connectedNodes.addOnSuccessListener(new k1.a(this, 0))) == null) {
            return;
        }
        addOnSuccessListener.addOnFailureListener(new k1.a(this, 1));
    }

    public final String d() {
        String str;
        String obj;
        EditText editText = this.f1722j;
        if (editText == null) {
            b.h("editJson");
            throw null;
        }
        Editable text = editText.getText();
        if (text == null || (obj = text.toString()) == null || (str = j.Q(obj).toString()) == null) {
            str = "";
        }
        return str.length() > 0 ? str : "[\n  {\"day\":1,\"name\":\"语文\",\"start\":\"08:00\",\"end\":\"08:45\"},\n  {\"day\":1,\"name\":\"数学\",\"start\":\"09:00\",\"end\":\"09:45\"},\n  {\"day\":2,\"name\":\"英语\",\"start\":\"08:00\",\"end\":\"08:45\"},\n  {\"day\":2,\"name\":\"物理\",\"start\":\"09:00\",\"end\":\"09:45\"},\n  {\"day\":3,\"name\":\"化学\",\"start\":\"08:00\",\"end\":\"08:45\"},\n  {\"day\":3,\"name\":\"生物\",\"start\":\"09:00\",\"end\":\"09:45\"},\n  {\"day\":4,\"name\":\"历史\",\"start\":\"08:00\",\"end\":\"08:45\"},\n  {\"day\":4,\"name\":\"地理\",\"start\":\"09:00\",\"end\":\"09:45\"},\n  {\"day\":5,\"name\":\"体育\",\"start\":\"08:00\",\"end\":\"08:45\"},\n  {\"day\":5,\"name\":\"音乐\",\"start\":\"09:00\",\"end\":\"09:45\"}\n]";
    }

    public final void e(Node node, String str) {
        Task<Permission[]> requestPermission;
        Task<Permission[]> addOnSuccessListener;
        TextView textView = this.f1723k;
        if (textView == null) {
            b.h("txtStatus");
            throw null;
        }
        textView.setText("请求穿戴权限中...");
        AuthApi authApi = this.f1718e;
        if (authApi == null || (requestPermission = authApi.requestPermission(node.id, Permission.DEVICE_MANAGER, Permission.NOTIFY)) == null || (addOnSuccessListener = requestPermission.addOnSuccessListener(new c(this, node, str, 2))) == null) {
            return;
        }
        addOnSuccessListener.addOnFailureListener(new k1.a(this, 2));
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.c = Wearable.getNodeApi(getApplicationContext());
        this.f1717d = Wearable.getMessageApi(getApplicationContext());
        this.f1718e = Wearable.getAuthApi(getApplicationContext());
        setContentView(2131427362);
        View findViewById = findViewById(2131230818);
        b.d(findViewById, "findViewById(R.id.btnGetConnectedDevice)");
        this.f1720h = (Button) findViewById;
        View findViewById2 = findViewById(2131230835);
        b.d(findViewById2, "findViewById(R.id.btnSendTimetable)");
        this.f1721i = (Button) findViewById2;
        View findViewById3 = findViewById(2131230908);
        b.d(findViewById3, "findViewById(R.id.editTimetableJson)");
        this.f1722j = (EditText) findViewById3;
        View findViewById4 = findViewById(2131231257);
        b.d(findViewById4, "findViewById(R.id.txtStatus)");
        this.f1723k = (TextView) findViewById4;
        Button button = this.f1720h;
        if (button == null) {
            b.h("btnGetDevice");
            throw null;
        }
        final int i4 = 0;
        button.setOnClickListener(new View.OnClickListener(this) { // from class: k1.b

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ TimetableActivity f2844d;

            {
                this.f2844d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                int i5 = i4;
                TimetableActivity timetableActivity = this.f2844d;
                switch (i5) {
                    case 0:
                        int i6 = TimetableActivity.f1716l;
                        c3.b.e(timetableActivity, "this$0");
                        timetableActivity.c();
                        break;
                    default:
                        int i7 = TimetableActivity.f1716l;
                        c3.b.e(timetableActivity, "this$0");
                        Node node = timetableActivity.f1719f;
                        if (node != null) {
                            String d4 = timetableActivity.d();
                            if (!(d4.length() == 0)) {
                                timetableActivity.b(node, d4);
                                break;
                            } else {
                                str = "课程表 JSON 为空";
                            }
                        } else {
                            str = "请先连接手环";
                        }
                        Toast.makeText(timetableActivity, str, 1).show();
                        break;
                }
            }
        });
        Button button2 = this.f1721i;
        if (button2 == null) {
            b.h("btnSend");
            throw null;
        }
        final int i5 = 1;
        button2.setOnClickListener(new View.OnClickListener(this) { // from class: k1.b

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ TimetableActivity f2844d;

            {
                this.f2844d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                int i52 = i5;
                TimetableActivity timetableActivity = this.f2844d;
                switch (i52) {
                    case 0:
                        int i6 = TimetableActivity.f1716l;
                        c3.b.e(timetableActivity, "this$0");
                        timetableActivity.c();
                        break;
                    default:
                        int i7 = TimetableActivity.f1716l;
                        c3.b.e(timetableActivity, "this$0");
                        Node node = timetableActivity.f1719f;
                        if (node != null) {
                            String d4 = timetableActivity.d();
                            if (!(d4.length() == 0)) {
                                timetableActivity.b(node, d4);
                                break;
                            } else {
                                str = "课程表 JSON 为空";
                            }
                        } else {
                            str = "请先连接手环";
                        }
                        Toast.makeText(timetableActivity, str, 1).show();
                        break;
                }
            }
        });
        c();
    }
}
