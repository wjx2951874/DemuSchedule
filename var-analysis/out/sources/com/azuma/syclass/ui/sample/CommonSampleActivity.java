package com.azuma.syclass.ui.sample;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.navigation.s;
import c1.b;
import com.azuma.syclass.ui.sample.CommonSampleActivity;
import com.xiaomi.xms.wearable.Wearable;
import com.xiaomi.xms.wearable.node.Node;
import com.xiaomi.xms.wearable.node.NodeApi;
import com.xiaomi.xms.wearable.service.OnServiceConnectionListener;
import com.xiaomi.xms.wearable.service.ServiceApi;
import com.xiaomi.xms.wearable.tasks.Task;
import java.util.List;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class CommonSampleActivity extends Activity {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f1697h = 0;
    public b c;

    /* renamed from: d, reason: collision with root package name */
    public NodeApi f1698d;

    /* renamed from: e, reason: collision with root package name */
    public ServiceApi f1699e;

    /* renamed from: f, reason: collision with root package name */
    public final a f1700f = new a();
    public Node g;

    public static final class a implements OnServiceConnectionListener {
        public a() {
        }

        @Override // com.xiaomi.xms.wearable.service.OnServiceConnectionListener
        public final void onServiceConnected() {
            b bVar = CommonSampleActivity.this.c;
            if (bVar != null) {
                bVar.f1593e.setText("service connected");
            } else {
                c3.b.h("binding");
                throw null;
            }
        }

        @Override // com.xiaomi.xms.wearable.service.OnServiceConnectionListener
        public final void onServiceDisconnected() {
            b bVar = CommonSampleActivity.this.c;
            if (bVar != null) {
                bVar.f1593e.setText("service disconnected");
            } else {
                c3.b.h("binding");
                throw null;
            }
        }
    }

    public final void a() {
        Task<List<Node>> connectedNodes;
        Task<List<Node>> addOnSuccessListener;
        NodeApi nodeApi = this.f1698d;
        if (nodeApi == null || (connectedNodes = nodeApi.getConnectedNodes()) == null || (addOnSuccessListener = connectedNodes.addOnSuccessListener(new i1.a(this, 0))) == null) {
            return;
        }
        addOnSuccessListener.addOnFailureListener(new i1.a(this, 1));
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f1698d = Wearable.getNodeApi(getApplicationContext());
        this.f1699e = Wearable.getServiceApi(getApplicationContext());
        final int i4 = 0;
        View inflate = getLayoutInflater().inflate(2131427357, (ViewGroup) null, false);
        int i5 = 2131230938;
        Button button = (Button) s.t(inflate, 2131230938);
        if (button != null) {
            i5 = 2131230963;
            Button button2 = (Button) s.t(inflate, 2131230963);
            if (button2 != null) {
                i5 = 2131230971;
                Button button3 = (Button) s.t(inflate, 2131230971);
                if (button3 != null) {
                    i5 = 2131231097;
                    Button button4 = (Button) s.t(inflate, 2131231097);
                    if (button4 != null) {
                        i5 = 2131231164;
                        TextView textView = (TextView) s.t(inflate, 2131231164);
                        if (textView != null) {
                            ScrollView scrollView = (ScrollView) inflate;
                            this.c = new b(scrollView, button, button2, button3, button4, textView);
                            c3.b.d(scrollView, "binding.root");
                            setContentView(scrollView);
                            b bVar = this.c;
                            if (bVar == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            bVar.f1590a.setOnClickListener(new View.OnClickListener(this) { // from class: i1.b

                                /* renamed from: d, reason: collision with root package name */
                                public final /* synthetic */ CommonSampleActivity f2671d;

                                {
                                    this.f2671d = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    NodeApi nodeApi;
                                    Task<Void> launchWearApp;
                                    Task<Void> addOnSuccessListener;
                                    NodeApi nodeApi2;
                                    Task<Boolean> isWearAppInstalled;
                                    Task<Boolean> addOnSuccessListener2;
                                    int i6 = i4;
                                    CommonSampleActivity commonSampleActivity = this.f2671d;
                                    switch (i6) {
                                        case 0:
                                            int i7 = CommonSampleActivity.f1697h;
                                            c3.b.e(commonSampleActivity, "this$0");
                                            commonSampleActivity.a();
                                            break;
                                        case 1:
                                            int i8 = CommonSampleActivity.f1697h;
                                            c3.b.e(commonSampleActivity, "this$0");
                                            Node node = commonSampleActivity.g;
                                            if (node != null && (nodeApi2 = commonSampleActivity.f1698d) != null && (isWearAppInstalled = nodeApi2.isWearAppInstalled(node.id)) != null && (addOnSuccessListener2 = isWearAppInstalled.addOnSuccessListener(new a(commonSampleActivity, 4))) != null) {
                                                addOnSuccessListener2.addOnFailureListener(new a(commonSampleActivity, 5));
                                                break;
                                            }
                                            break;
                                        case 2:
                                            int i9 = CommonSampleActivity.f1697h;
                                            c3.b.e(commonSampleActivity, "this$0");
                                            ServiceApi serviceApi = commonSampleActivity.f1699e;
                                            if (serviceApi != null) {
                                                serviceApi.registerServiceConnectionListener(commonSampleActivity.f1700f);
                                                break;
                                            }
                                            break;
                                        default:
                                            int i10 = CommonSampleActivity.f1697h;
                                            c3.b.e(commonSampleActivity, "this$0");
                                            Node node2 = commonSampleActivity.g;
                                            if (node2 != null && (nodeApi = commonSampleActivity.f1698d) != null && (launchWearApp = nodeApi.launchWearApp(node2.id, "/home")) != null && (addOnSuccessListener = launchWearApp.addOnSuccessListener(new a(commonSampleActivity, 2))) != null) {
                                                addOnSuccessListener.addOnFailureListener(new a(commonSampleActivity, 3));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            b bVar2 = this.c;
                            if (bVar2 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            final int i6 = 1;
                            bVar2.f1591b.setOnClickListener(new View.OnClickListener(this) { // from class: i1.b

                                /* renamed from: d, reason: collision with root package name */
                                public final /* synthetic */ CommonSampleActivity f2671d;

                                {
                                    this.f2671d = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    NodeApi nodeApi;
                                    Task<Void> launchWearApp;
                                    Task<Void> addOnSuccessListener;
                                    NodeApi nodeApi2;
                                    Task<Boolean> isWearAppInstalled;
                                    Task<Boolean> addOnSuccessListener2;
                                    int i62 = i6;
                                    CommonSampleActivity commonSampleActivity = this.f2671d;
                                    switch (i62) {
                                        case 0:
                                            int i7 = CommonSampleActivity.f1697h;
                                            c3.b.e(commonSampleActivity, "this$0");
                                            commonSampleActivity.a();
                                            break;
                                        case 1:
                                            int i8 = CommonSampleActivity.f1697h;
                                            c3.b.e(commonSampleActivity, "this$0");
                                            Node node = commonSampleActivity.g;
                                            if (node != null && (nodeApi2 = commonSampleActivity.f1698d) != null && (isWearAppInstalled = nodeApi2.isWearAppInstalled(node.id)) != null && (addOnSuccessListener2 = isWearAppInstalled.addOnSuccessListener(new a(commonSampleActivity, 4))) != null) {
                                                addOnSuccessListener2.addOnFailureListener(new a(commonSampleActivity, 5));
                                                break;
                                            }
                                            break;
                                        case 2:
                                            int i9 = CommonSampleActivity.f1697h;
                                            c3.b.e(commonSampleActivity, "this$0");
                                            ServiceApi serviceApi = commonSampleActivity.f1699e;
                                            if (serviceApi != null) {
                                                serviceApi.registerServiceConnectionListener(commonSampleActivity.f1700f);
                                                break;
                                            }
                                            break;
                                        default:
                                            int i10 = CommonSampleActivity.f1697h;
                                            c3.b.e(commonSampleActivity, "this$0");
                                            Node node2 = commonSampleActivity.g;
                                            if (node2 != null && (nodeApi = commonSampleActivity.f1698d) != null && (launchWearApp = nodeApi.launchWearApp(node2.id, "/home")) != null && (addOnSuccessListener = launchWearApp.addOnSuccessListener(new a(commonSampleActivity, 2))) != null) {
                                                addOnSuccessListener.addOnFailureListener(new a(commonSampleActivity, 3));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            b bVar3 = this.c;
                            if (bVar3 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            final int i7 = 2;
                            bVar3.f1592d.setOnClickListener(new View.OnClickListener(this) { // from class: i1.b

                                /* renamed from: d, reason: collision with root package name */
                                public final /* synthetic */ CommonSampleActivity f2671d;

                                {
                                    this.f2671d = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    NodeApi nodeApi;
                                    Task<Void> launchWearApp;
                                    Task<Void> addOnSuccessListener;
                                    NodeApi nodeApi2;
                                    Task<Boolean> isWearAppInstalled;
                                    Task<Boolean> addOnSuccessListener2;
                                    int i62 = i7;
                                    CommonSampleActivity commonSampleActivity = this.f2671d;
                                    switch (i62) {
                                        case 0:
                                            int i72 = CommonSampleActivity.f1697h;
                                            c3.b.e(commonSampleActivity, "this$0");
                                            commonSampleActivity.a();
                                            break;
                                        case 1:
                                            int i8 = CommonSampleActivity.f1697h;
                                            c3.b.e(commonSampleActivity, "this$0");
                                            Node node = commonSampleActivity.g;
                                            if (node != null && (nodeApi2 = commonSampleActivity.f1698d) != null && (isWearAppInstalled = nodeApi2.isWearAppInstalled(node.id)) != null && (addOnSuccessListener2 = isWearAppInstalled.addOnSuccessListener(new a(commonSampleActivity, 4))) != null) {
                                                addOnSuccessListener2.addOnFailureListener(new a(commonSampleActivity, 5));
                                                break;
                                            }
                                            break;
                                        case 2:
                                            int i9 = CommonSampleActivity.f1697h;
                                            c3.b.e(commonSampleActivity, "this$0");
                                            ServiceApi serviceApi = commonSampleActivity.f1699e;
                                            if (serviceApi != null) {
                                                serviceApi.registerServiceConnectionListener(commonSampleActivity.f1700f);
                                                break;
                                            }
                                            break;
                                        default:
                                            int i10 = CommonSampleActivity.f1697h;
                                            c3.b.e(commonSampleActivity, "this$0");
                                            Node node2 = commonSampleActivity.g;
                                            if (node2 != null && (nodeApi = commonSampleActivity.f1698d) != null && (launchWearApp = nodeApi.launchWearApp(node2.id, "/home")) != null && (addOnSuccessListener = launchWearApp.addOnSuccessListener(new a(commonSampleActivity, 2))) != null) {
                                                addOnSuccessListener.addOnFailureListener(new a(commonSampleActivity, 3));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            b bVar4 = this.c;
                            if (bVar4 == null) {
                                c3.b.h("binding");
                                throw null;
                            }
                            final int i8 = 3;
                            bVar4.c.setOnClickListener(new View.OnClickListener(this) { // from class: i1.b

                                /* renamed from: d, reason: collision with root package name */
                                public final /* synthetic */ CommonSampleActivity f2671d;

                                {
                                    this.f2671d = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    NodeApi nodeApi;
                                    Task<Void> launchWearApp;
                                    Task<Void> addOnSuccessListener;
                                    NodeApi nodeApi2;
                                    Task<Boolean> isWearAppInstalled;
                                    Task<Boolean> addOnSuccessListener2;
                                    int i62 = i8;
                                    CommonSampleActivity commonSampleActivity = this.f2671d;
                                    switch (i62) {
                                        case 0:
                                            int i72 = CommonSampleActivity.f1697h;
                                            c3.b.e(commonSampleActivity, "this$0");
                                            commonSampleActivity.a();
                                            break;
                                        case 1:
                                            int i82 = CommonSampleActivity.f1697h;
                                            c3.b.e(commonSampleActivity, "this$0");
                                            Node node = commonSampleActivity.g;
                                            if (node != null && (nodeApi2 = commonSampleActivity.f1698d) != null && (isWearAppInstalled = nodeApi2.isWearAppInstalled(node.id)) != null && (addOnSuccessListener2 = isWearAppInstalled.addOnSuccessListener(new a(commonSampleActivity, 4))) != null) {
                                                addOnSuccessListener2.addOnFailureListener(new a(commonSampleActivity, 5));
                                                break;
                                            }
                                            break;
                                        case 2:
                                            int i9 = CommonSampleActivity.f1697h;
                                            c3.b.e(commonSampleActivity, "this$0");
                                            ServiceApi serviceApi = commonSampleActivity.f1699e;
                                            if (serviceApi != null) {
                                                serviceApi.registerServiceConnectionListener(commonSampleActivity.f1700f);
                                                break;
                                            }
                                            break;
                                        default:
                                            int i10 = CommonSampleActivity.f1697h;
                                            c3.b.e(commonSampleActivity, "this$0");
                                            Node node2 = commonSampleActivity.g;
                                            if (node2 != null && (nodeApi = commonSampleActivity.f1698d) != null && (launchWearApp = nodeApi.launchWearApp(node2.id, "/home")) != null && (addOnSuccessListener = launchWearApp.addOnSuccessListener(new a(commonSampleActivity, 2))) != null) {
                                                addOnSuccessListener.addOnFailureListener(new a(commonSampleActivity, 3));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            a();
                            return;
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i5)));
    }
}
