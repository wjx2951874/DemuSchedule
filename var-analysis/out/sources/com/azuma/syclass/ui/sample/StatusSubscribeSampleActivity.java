package com.azuma.syclass.ui.sample;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.fragment.app.u0;
import androidx.navigation.s;
import c1.d;
import c3.b;
import com.azuma.syclass.ui.sample.StatusSubscribeSampleActivity;
import com.xiaomi.xms.wearable.Wearable;
import com.xiaomi.xms.wearable.node.DataItem;
import com.xiaomi.xms.wearable.node.DataSubscribeResult;
import com.xiaomi.xms.wearable.node.Node;
import com.xiaomi.xms.wearable.node.NodeApi;
import com.xiaomi.xms.wearable.node.OnDataChangedListener;
import com.xiaomi.xms.wearable.tasks.Task;
import i1.g;
import java.util.List;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class StatusSubscribeSampleActivity extends Activity {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f1708f = 0;
    public d c;

    /* renamed from: d, reason: collision with root package name */
    public NodeApi f1709d;

    /* renamed from: e, reason: collision with root package name */
    public Node f1710e;

    public final void a() {
        Task<List<Node>> connectedNodes;
        Task<List<Node>> addOnSuccessListener;
        NodeApi nodeApi = this.f1709d;
        if (nodeApi == null || (connectedNodes = nodeApi.getConnectedNodes()) == null || (addOnSuccessListener = connectedNodes.addOnSuccessListener(new g(this, 0))) == null) {
            return;
        }
        addOnSuccessListener.addOnFailureListener(new g(this, 1));
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f1709d = Wearable.getNodeApi(getApplicationContext());
        final int i4 = 0;
        View inflate = getLayoutInflater().inflate(2131427361, (ViewGroup) null, false);
        int i5 = 2131231095;
        Button button = (Button) s.t(inflate, 2131231095);
        if (button != null) {
            i5 = 2131231096;
            Button button2 = (Button) s.t(inflate, 2131231096);
            if (button2 != null) {
                i5 = 2131231098;
                Button button3 = (Button) s.t(inflate, 2131231098);
                if (button3 != null) {
                    i5 = 2131231099;
                    Button button4 = (Button) s.t(inflate, 2131231099);
                    if (button4 != null) {
                        i5 = 2131231164;
                        TextView textView = (TextView) s.t(inflate, 2131231164);
                        if (textView != null) {
                            i5 = 2131231258;
                            Button button5 = (Button) s.t(inflate, 2131231258);
                            if (button5 != null) {
                                i5 = 2131231259;
                                Button button6 = (Button) s.t(inflate, 2131231259);
                                if (button6 != null) {
                                    i5 = 2131231260;
                                    Button button7 = (Button) s.t(inflate, 2131231260);
                                    if (button7 != null) {
                                        i5 = 2131231261;
                                        Button button8 = (Button) s.t(inflate, 2131231261);
                                        if (button8 != null) {
                                            LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) inflate;
                                            this.c = new d(linearLayoutCompat, button, button2, button3, button4, textView, button5, button6, button7, button8);
                                            setContentView(linearLayoutCompat);
                                            d dVar = this.c;
                                            if (dVar == null) {
                                                b.h("binding");
                                                throw null;
                                            }
                                            dVar.f1600b.setOnClickListener(new View.OnClickListener(this) { // from class: i1.h

                                                /* renamed from: d, reason: collision with root package name */
                                                public final /* synthetic */ StatusSubscribeSampleActivity f2680d;

                                                {
                                                    this.f2680d = this;
                                                }

                                                @Override // android.view.View.OnClickListener
                                                public final void onClick(View view) {
                                                    NodeApi nodeApi;
                                                    Task<Void> unsubscribe;
                                                    Task<Void> addOnSuccessListener;
                                                    NodeApi nodeApi2;
                                                    Task<Void> subscribe;
                                                    Task<Void> addOnSuccessListener2;
                                                    NodeApi nodeApi3;
                                                    Task<Void> addOnSuccessListener3;
                                                    NodeApi nodeApi4;
                                                    Task<Void> addOnSuccessListener4;
                                                    NodeApi nodeApi5;
                                                    Task<Void> subscribe2;
                                                    Task<Void> addOnSuccessListener5;
                                                    NodeApi nodeApi6;
                                                    Task<Void> unsubscribe2;
                                                    Task<Void> addOnSuccessListener6;
                                                    NodeApi nodeApi7;
                                                    Task<Void> unsubscribe3;
                                                    Task<Void> addOnSuccessListener7;
                                                    NodeApi nodeApi8;
                                                    Task<Void> unsubscribe4;
                                                    Task<Void> addOnSuccessListener8;
                                                    int i6 = i4;
                                                    final int i7 = 3;
                                                    final int i8 = 2;
                                                    final StatusSubscribeSampleActivity statusSubscribeSampleActivity = this.f2680d;
                                                    switch (i6) {
                                                        case 0:
                                                            int i9 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node = statusSubscribeSampleActivity.f1710e;
                                                            if (node != null && (nodeApi2 = statusSubscribeSampleActivity.f1709d) != null && (subscribe = nodeApi2.subscribe(node.id, DataItem.ITEM_CONNECTION, new OnDataChangedListener() { // from class: i1.i
                                                                @Override // com.xiaomi.xms.wearable.node.OnDataChangedListener
                                                                public final void onDataChanged(String str, DataItem dataItem, DataSubscribeResult dataSubscribeResult) {
                                                                    TextView textView2;
                                                                    String str2;
                                                                    TextView textView3;
                                                                    String str3;
                                                                    TextView textView4;
                                                                    String str4;
                                                                    int i10 = i8;
                                                                    StatusSubscribeSampleActivity statusSubscribeSampleActivity2 = statusSubscribeSampleActivity;
                                                                    switch (i10) {
                                                                        case 0:
                                                                            int i11 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_SLEEP.getType()) {
                                                                                int sleepStatus = dataSubscribeResult.getSleepStatus();
                                                                                if (sleepStatus == 1) {
                                                                                    c1.d dVar2 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar2 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView3 = dVar2.f1602e;
                                                                                    str3 = "sleep status changed to sleep in";
                                                                                } else {
                                                                                    if (sleepStatus != 2) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar3 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar3 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView3 = dVar3.f1602e;
                                                                                    str3 = "charge status changed to sleep out";
                                                                                }
                                                                                textView3.setText(str3);
                                                                                return;
                                                                            }
                                                                            return;
                                                                        case 1:
                                                                            int i12 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_CHARGING.getType()) {
                                                                                int chargingStatus = dataSubscribeResult.getChargingStatus();
                                                                                if (chargingStatus == 1) {
                                                                                    c1.d dVar4 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar4 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar4.f1602e;
                                                                                    str4 = "charge status changed to start";
                                                                                } else if (chargingStatus == 2) {
                                                                                    c1.d dVar5 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar5 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar5.f1602e;
                                                                                    str4 = "charge status changed to quit";
                                                                                } else {
                                                                                    if (chargingStatus != 3) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar6 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar6 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar6.f1602e;
                                                                                    str4 = "charge status changed to finish";
                                                                                }
                                                                                textView4.setText(str4);
                                                                                return;
                                                                            }
                                                                            return;
                                                                        case 2:
                                                                            int i13 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "nodeId");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_CONNECTION.getType()) {
                                                                                if (dataSubscribeResult.getConnectedStatus() != 1) {
                                                                                    c1.d dVar7 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar7 != null) {
                                                                                        dVar7.f1602e.setText(u0.g("curNode ", str, " is disconnected"));
                                                                                        return;
                                                                                    } else {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                }
                                                                                c1.d dVar8 = statusSubscribeSampleActivity2.c;
                                                                                if (dVar8 == null) {
                                                                                    c3.b.h("binding");
                                                                                    throw null;
                                                                                }
                                                                                dVar8.f1602e.setText(u0.g("curNode ", str, " is connected"));
                                                                                Node node2 = statusSubscribeSampleActivity2.f1710e;
                                                                                if (c3.b.a(str, node2 != null ? node2.id : null)) {
                                                                                    return;
                                                                                }
                                                                                statusSubscribeSampleActivity2.a();
                                                                                return;
                                                                            }
                                                                            return;
                                                                        default:
                                                                            int i14 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_WEARING.getType()) {
                                                                                int wearingStatus = dataSubscribeResult.getWearingStatus();
                                                                                if (wearingStatus == 1) {
                                                                                    c1.d dVar9 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar9 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView2 = dVar9.f1602e;
                                                                                    str2 = "wearing status changed to wearing on";
                                                                                } else {
                                                                                    if (wearingStatus != 2) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar10 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar10 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView2 = dVar10.f1602e;
                                                                                    str2 = "wearing status changed to wearing out";
                                                                                }
                                                                                textView2.setText(str2);
                                                                                return;
                                                                            }
                                                                            return;
                                                                    }
                                                                }
                                                            })) != null && (addOnSuccessListener2 = subscribe.addOnSuccessListener(new g(statusSubscribeSampleActivity, 10))) != null) {
                                                                addOnSuccessListener2.addOnFailureListener(new g(statusSubscribeSampleActivity, 11));
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            int i10 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node2 = statusSubscribeSampleActivity.f1710e;
                                                            if (node2 != null && (nodeApi3 = statusSubscribeSampleActivity.f1709d) != null) {
                                                                final int i11 = 1;
                                                                Task<Void> subscribe3 = nodeApi3.subscribe(node2.id, DataItem.ITEM_CHARGING, new OnDataChangedListener() { // from class: i1.i
                                                                    @Override // com.xiaomi.xms.wearable.node.OnDataChangedListener
                                                                    public final void onDataChanged(String str, DataItem dataItem, DataSubscribeResult dataSubscribeResult) {
                                                                        TextView textView2;
                                                                        String str2;
                                                                        TextView textView3;
                                                                        String str3;
                                                                        TextView textView4;
                                                                        String str4;
                                                                        int i102 = i11;
                                                                        StatusSubscribeSampleActivity statusSubscribeSampleActivity2 = statusSubscribeSampleActivity;
                                                                        switch (i102) {
                                                                            case 0:
                                                                                int i112 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_SLEEP.getType()) {
                                                                                    int sleepStatus = dataSubscribeResult.getSleepStatus();
                                                                                    if (sleepStatus == 1) {
                                                                                        c1.d dVar2 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar2 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView3 = dVar2.f1602e;
                                                                                        str3 = "sleep status changed to sleep in";
                                                                                    } else {
                                                                                        if (sleepStatus != 2) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar3 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar3 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView3 = dVar3.f1602e;
                                                                                        str3 = "charge status changed to sleep out";
                                                                                    }
                                                                                    textView3.setText(str3);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            case 1:
                                                                                int i12 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_CHARGING.getType()) {
                                                                                    int chargingStatus = dataSubscribeResult.getChargingStatus();
                                                                                    if (chargingStatus == 1) {
                                                                                        c1.d dVar4 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar4 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar4.f1602e;
                                                                                        str4 = "charge status changed to start";
                                                                                    } else if (chargingStatus == 2) {
                                                                                        c1.d dVar5 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar5 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar5.f1602e;
                                                                                        str4 = "charge status changed to quit";
                                                                                    } else {
                                                                                        if (chargingStatus != 3) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar6 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar6 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar6.f1602e;
                                                                                        str4 = "charge status changed to finish";
                                                                                    }
                                                                                    textView4.setText(str4);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            case 2:
                                                                                int i13 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "nodeId");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_CONNECTION.getType()) {
                                                                                    if (dataSubscribeResult.getConnectedStatus() != 1) {
                                                                                        c1.d dVar7 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar7 != null) {
                                                                                            dVar7.f1602e.setText(u0.g("curNode ", str, " is disconnected"));
                                                                                            return;
                                                                                        } else {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                    }
                                                                                    c1.d dVar8 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar8 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    dVar8.f1602e.setText(u0.g("curNode ", str, " is connected"));
                                                                                    Node node22 = statusSubscribeSampleActivity2.f1710e;
                                                                                    if (c3.b.a(str, node22 != null ? node22.id : null)) {
                                                                                        return;
                                                                                    }
                                                                                    statusSubscribeSampleActivity2.a();
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            default:
                                                                                int i14 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_WEARING.getType()) {
                                                                                    int wearingStatus = dataSubscribeResult.getWearingStatus();
                                                                                    if (wearingStatus == 1) {
                                                                                        c1.d dVar9 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar9 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView2 = dVar9.f1602e;
                                                                                        str2 = "wearing status changed to wearing on";
                                                                                    } else {
                                                                                        if (wearingStatus != 2) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar10 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar10 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView2 = dVar10.f1602e;
                                                                                        str2 = "wearing status changed to wearing out";
                                                                                    }
                                                                                    textView2.setText(str2);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                        }
                                                                    }
                                                                });
                                                                if (subscribe3 != null && (addOnSuccessListener3 = subscribe3.addOnSuccessListener(new g(statusSubscribeSampleActivity, 8))) != null) {
                                                                    addOnSuccessListener3.addOnFailureListener(new g(statusSubscribeSampleActivity, 9));
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                        case 2:
                                                            int i12 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node3 = statusSubscribeSampleActivity.f1710e;
                                                            if (node3 != null && (nodeApi4 = statusSubscribeSampleActivity.f1709d) != null) {
                                                                final int i13 = 0;
                                                                Task<Void> subscribe4 = nodeApi4.subscribe(node3.id, DataItem.ITEM_SLEEP, new OnDataChangedListener() { // from class: i1.i
                                                                    @Override // com.xiaomi.xms.wearable.node.OnDataChangedListener
                                                                    public final void onDataChanged(String str, DataItem dataItem, DataSubscribeResult dataSubscribeResult) {
                                                                        TextView textView2;
                                                                        String str2;
                                                                        TextView textView3;
                                                                        String str3;
                                                                        TextView textView4;
                                                                        String str4;
                                                                        int i102 = i13;
                                                                        StatusSubscribeSampleActivity statusSubscribeSampleActivity2 = statusSubscribeSampleActivity;
                                                                        switch (i102) {
                                                                            case 0:
                                                                                int i112 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_SLEEP.getType()) {
                                                                                    int sleepStatus = dataSubscribeResult.getSleepStatus();
                                                                                    if (sleepStatus == 1) {
                                                                                        c1.d dVar2 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar2 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView3 = dVar2.f1602e;
                                                                                        str3 = "sleep status changed to sleep in";
                                                                                    } else {
                                                                                        if (sleepStatus != 2) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar3 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar3 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView3 = dVar3.f1602e;
                                                                                        str3 = "charge status changed to sleep out";
                                                                                    }
                                                                                    textView3.setText(str3);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            case 1:
                                                                                int i122 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_CHARGING.getType()) {
                                                                                    int chargingStatus = dataSubscribeResult.getChargingStatus();
                                                                                    if (chargingStatus == 1) {
                                                                                        c1.d dVar4 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar4 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar4.f1602e;
                                                                                        str4 = "charge status changed to start";
                                                                                    } else if (chargingStatus == 2) {
                                                                                        c1.d dVar5 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar5 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar5.f1602e;
                                                                                        str4 = "charge status changed to quit";
                                                                                    } else {
                                                                                        if (chargingStatus != 3) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar6 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar6 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar6.f1602e;
                                                                                        str4 = "charge status changed to finish";
                                                                                    }
                                                                                    textView4.setText(str4);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            case 2:
                                                                                int i132 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "nodeId");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_CONNECTION.getType()) {
                                                                                    if (dataSubscribeResult.getConnectedStatus() != 1) {
                                                                                        c1.d dVar7 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar7 != null) {
                                                                                            dVar7.f1602e.setText(u0.g("curNode ", str, " is disconnected"));
                                                                                            return;
                                                                                        } else {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                    }
                                                                                    c1.d dVar8 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar8 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    dVar8.f1602e.setText(u0.g("curNode ", str, " is connected"));
                                                                                    Node node22 = statusSubscribeSampleActivity2.f1710e;
                                                                                    if (c3.b.a(str, node22 != null ? node22.id : null)) {
                                                                                        return;
                                                                                    }
                                                                                    statusSubscribeSampleActivity2.a();
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            default:
                                                                                int i14 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_WEARING.getType()) {
                                                                                    int wearingStatus = dataSubscribeResult.getWearingStatus();
                                                                                    if (wearingStatus == 1) {
                                                                                        c1.d dVar9 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar9 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView2 = dVar9.f1602e;
                                                                                        str2 = "wearing status changed to wearing on";
                                                                                    } else {
                                                                                        if (wearingStatus != 2) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar10 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar10 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView2 = dVar10.f1602e;
                                                                                        str2 = "wearing status changed to wearing out";
                                                                                    }
                                                                                    textView2.setText(str2);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                        }
                                                                    }
                                                                });
                                                                if (subscribe4 != null && (addOnSuccessListener4 = subscribe4.addOnSuccessListener(new g(statusSubscribeSampleActivity, 4))) != null) {
                                                                    addOnSuccessListener4.addOnFailureListener(new g(statusSubscribeSampleActivity, 5));
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                        case 3:
                                                            int i14 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node4 = statusSubscribeSampleActivity.f1710e;
                                                            if (node4 != null && (nodeApi5 = statusSubscribeSampleActivity.f1709d) != null && (subscribe2 = nodeApi5.subscribe(node4.id, DataItem.ITEM_WEARING, new OnDataChangedListener() { // from class: i1.i
                                                                @Override // com.xiaomi.xms.wearable.node.OnDataChangedListener
                                                                public final void onDataChanged(String str, DataItem dataItem, DataSubscribeResult dataSubscribeResult) {
                                                                    TextView textView2;
                                                                    String str2;
                                                                    TextView textView3;
                                                                    String str3;
                                                                    TextView textView4;
                                                                    String str4;
                                                                    int i102 = i7;
                                                                    StatusSubscribeSampleActivity statusSubscribeSampleActivity2 = statusSubscribeSampleActivity;
                                                                    switch (i102) {
                                                                        case 0:
                                                                            int i112 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_SLEEP.getType()) {
                                                                                int sleepStatus = dataSubscribeResult.getSleepStatus();
                                                                                if (sleepStatus == 1) {
                                                                                    c1.d dVar2 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar2 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView3 = dVar2.f1602e;
                                                                                    str3 = "sleep status changed to sleep in";
                                                                                } else {
                                                                                    if (sleepStatus != 2) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar3 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar3 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView3 = dVar3.f1602e;
                                                                                    str3 = "charge status changed to sleep out";
                                                                                }
                                                                                textView3.setText(str3);
                                                                                return;
                                                                            }
                                                                            return;
                                                                        case 1:
                                                                            int i122 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_CHARGING.getType()) {
                                                                                int chargingStatus = dataSubscribeResult.getChargingStatus();
                                                                                if (chargingStatus == 1) {
                                                                                    c1.d dVar4 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar4 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar4.f1602e;
                                                                                    str4 = "charge status changed to start";
                                                                                } else if (chargingStatus == 2) {
                                                                                    c1.d dVar5 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar5 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar5.f1602e;
                                                                                    str4 = "charge status changed to quit";
                                                                                } else {
                                                                                    if (chargingStatus != 3) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar6 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar6 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar6.f1602e;
                                                                                    str4 = "charge status changed to finish";
                                                                                }
                                                                                textView4.setText(str4);
                                                                                return;
                                                                            }
                                                                            return;
                                                                        case 2:
                                                                            int i132 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "nodeId");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_CONNECTION.getType()) {
                                                                                if (dataSubscribeResult.getConnectedStatus() != 1) {
                                                                                    c1.d dVar7 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar7 != null) {
                                                                                        dVar7.f1602e.setText(u0.g("curNode ", str, " is disconnected"));
                                                                                        return;
                                                                                    } else {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                }
                                                                                c1.d dVar8 = statusSubscribeSampleActivity2.c;
                                                                                if (dVar8 == null) {
                                                                                    c3.b.h("binding");
                                                                                    throw null;
                                                                                }
                                                                                dVar8.f1602e.setText(u0.g("curNode ", str, " is connected"));
                                                                                Node node22 = statusSubscribeSampleActivity2.f1710e;
                                                                                if (c3.b.a(str, node22 != null ? node22.id : null)) {
                                                                                    return;
                                                                                }
                                                                                statusSubscribeSampleActivity2.a();
                                                                                return;
                                                                            }
                                                                            return;
                                                                        default:
                                                                            int i142 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_WEARING.getType()) {
                                                                                int wearingStatus = dataSubscribeResult.getWearingStatus();
                                                                                if (wearingStatus == 1) {
                                                                                    c1.d dVar9 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar9 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView2 = dVar9.f1602e;
                                                                                    str2 = "wearing status changed to wearing on";
                                                                                } else {
                                                                                    if (wearingStatus != 2) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar10 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar10 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView2 = dVar10.f1602e;
                                                                                    str2 = "wearing status changed to wearing out";
                                                                                }
                                                                                textView2.setText(str2);
                                                                                return;
                                                                            }
                                                                            return;
                                                                    }
                                                                }
                                                            })) != null && (addOnSuccessListener5 = subscribe2.addOnSuccessListener(new g(statusSubscribeSampleActivity, 12))) != null) {
                                                                addOnSuccessListener5.addOnFailureListener(new g(statusSubscribeSampleActivity, 13));
                                                                break;
                                                            }
                                                            break;
                                                        case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                                                            int i15 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node5 = statusSubscribeSampleActivity.f1710e;
                                                            if (node5 != null && (nodeApi6 = statusSubscribeSampleActivity.f1709d) != null && (unsubscribe2 = nodeApi6.unsubscribe(node5.id, DataItem.ITEM_CONNECTION)) != null && (addOnSuccessListener6 = unsubscribe2.addOnSuccessListener(new g(statusSubscribeSampleActivity, 6))) != null) {
                                                                addOnSuccessListener6.addOnFailureListener(new g(statusSubscribeSampleActivity, 7));
                                                                break;
                                                            }
                                                            break;
                                                        case 5:
                                                            int i16 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node6 = statusSubscribeSampleActivity.f1710e;
                                                            if (node6 != null && (nodeApi7 = statusSubscribeSampleActivity.f1709d) != null && (unsubscribe3 = nodeApi7.unsubscribe(node6.id, DataItem.ITEM_CHARGING)) != null && (addOnSuccessListener7 = unsubscribe3.addOnSuccessListener(new g(statusSubscribeSampleActivity, 16))) != null) {
                                                                addOnSuccessListener7.addOnFailureListener(new g(statusSubscribeSampleActivity, 17));
                                                                break;
                                                            }
                                                            break;
                                                        case 6:
                                                            int i17 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node7 = statusSubscribeSampleActivity.f1710e;
                                                            if (node7 != null && (nodeApi8 = statusSubscribeSampleActivity.f1709d) != null && (unsubscribe4 = nodeApi8.unsubscribe(node7.id, DataItem.ITEM_SLEEP)) != null && (addOnSuccessListener8 = unsubscribe4.addOnSuccessListener(new g(statusSubscribeSampleActivity, 14))) != null) {
                                                                addOnSuccessListener8.addOnFailureListener(new g(statusSubscribeSampleActivity, 15));
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            int i18 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node8 = statusSubscribeSampleActivity.f1710e;
                                                            if (node8 != null && (nodeApi = statusSubscribeSampleActivity.f1709d) != null && (unsubscribe = nodeApi.unsubscribe(node8.id, DataItem.ITEM_WEARING)) != null && (addOnSuccessListener = unsubscribe.addOnSuccessListener(new g(statusSubscribeSampleActivity, 2))) != null) {
                                                                addOnSuccessListener.addOnFailureListener(new g(statusSubscribeSampleActivity, 3));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            d dVar2 = this.c;
                                            if (dVar2 == null) {
                                                b.h("binding");
                                                throw null;
                                            }
                                            final int i6 = 1;
                                            dVar2.f1599a.setOnClickListener(new View.OnClickListener(this) { // from class: i1.h

                                                /* renamed from: d, reason: collision with root package name */
                                                public final /* synthetic */ StatusSubscribeSampleActivity f2680d;

                                                {
                                                    this.f2680d = this;
                                                }

                                                @Override // android.view.View.OnClickListener
                                                public final void onClick(View view) {
                                                    NodeApi nodeApi;
                                                    Task<Void> unsubscribe;
                                                    Task<Void> addOnSuccessListener;
                                                    NodeApi nodeApi2;
                                                    Task<Void> subscribe;
                                                    Task<Void> addOnSuccessListener2;
                                                    NodeApi nodeApi3;
                                                    Task<Void> addOnSuccessListener3;
                                                    NodeApi nodeApi4;
                                                    Task<Void> addOnSuccessListener4;
                                                    NodeApi nodeApi5;
                                                    Task<Void> subscribe2;
                                                    Task<Void> addOnSuccessListener5;
                                                    NodeApi nodeApi6;
                                                    Task<Void> unsubscribe2;
                                                    Task<Void> addOnSuccessListener6;
                                                    NodeApi nodeApi7;
                                                    Task<Void> unsubscribe3;
                                                    Task<Void> addOnSuccessListener7;
                                                    NodeApi nodeApi8;
                                                    Task<Void> unsubscribe4;
                                                    Task<Void> addOnSuccessListener8;
                                                    int i62 = i6;
                                                    final int i7 = 3;
                                                    final int i8 = 2;
                                                    final StatusSubscribeSampleActivity statusSubscribeSampleActivity = this.f2680d;
                                                    switch (i62) {
                                                        case 0:
                                                            int i9 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node = statusSubscribeSampleActivity.f1710e;
                                                            if (node != null && (nodeApi2 = statusSubscribeSampleActivity.f1709d) != null && (subscribe = nodeApi2.subscribe(node.id, DataItem.ITEM_CONNECTION, new OnDataChangedListener() { // from class: i1.i
                                                                @Override // com.xiaomi.xms.wearable.node.OnDataChangedListener
                                                                public final void onDataChanged(String str, DataItem dataItem, DataSubscribeResult dataSubscribeResult) {
                                                                    TextView textView2;
                                                                    String str2;
                                                                    TextView textView3;
                                                                    String str3;
                                                                    TextView textView4;
                                                                    String str4;
                                                                    int i102 = i8;
                                                                    StatusSubscribeSampleActivity statusSubscribeSampleActivity2 = statusSubscribeSampleActivity;
                                                                    switch (i102) {
                                                                        case 0:
                                                                            int i112 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_SLEEP.getType()) {
                                                                                int sleepStatus = dataSubscribeResult.getSleepStatus();
                                                                                if (sleepStatus == 1) {
                                                                                    c1.d dVar22 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar22 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView3 = dVar22.f1602e;
                                                                                    str3 = "sleep status changed to sleep in";
                                                                                } else {
                                                                                    if (sleepStatus != 2) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar3 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar3 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView3 = dVar3.f1602e;
                                                                                    str3 = "charge status changed to sleep out";
                                                                                }
                                                                                textView3.setText(str3);
                                                                                return;
                                                                            }
                                                                            return;
                                                                        case 1:
                                                                            int i122 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_CHARGING.getType()) {
                                                                                int chargingStatus = dataSubscribeResult.getChargingStatus();
                                                                                if (chargingStatus == 1) {
                                                                                    c1.d dVar4 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar4 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar4.f1602e;
                                                                                    str4 = "charge status changed to start";
                                                                                } else if (chargingStatus == 2) {
                                                                                    c1.d dVar5 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar5 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar5.f1602e;
                                                                                    str4 = "charge status changed to quit";
                                                                                } else {
                                                                                    if (chargingStatus != 3) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar6 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar6 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar6.f1602e;
                                                                                    str4 = "charge status changed to finish";
                                                                                }
                                                                                textView4.setText(str4);
                                                                                return;
                                                                            }
                                                                            return;
                                                                        case 2:
                                                                            int i132 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "nodeId");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_CONNECTION.getType()) {
                                                                                if (dataSubscribeResult.getConnectedStatus() != 1) {
                                                                                    c1.d dVar7 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar7 != null) {
                                                                                        dVar7.f1602e.setText(u0.g("curNode ", str, " is disconnected"));
                                                                                        return;
                                                                                    } else {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                }
                                                                                c1.d dVar8 = statusSubscribeSampleActivity2.c;
                                                                                if (dVar8 == null) {
                                                                                    c3.b.h("binding");
                                                                                    throw null;
                                                                                }
                                                                                dVar8.f1602e.setText(u0.g("curNode ", str, " is connected"));
                                                                                Node node22 = statusSubscribeSampleActivity2.f1710e;
                                                                                if (c3.b.a(str, node22 != null ? node22.id : null)) {
                                                                                    return;
                                                                                }
                                                                                statusSubscribeSampleActivity2.a();
                                                                                return;
                                                                            }
                                                                            return;
                                                                        default:
                                                                            int i142 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_WEARING.getType()) {
                                                                                int wearingStatus = dataSubscribeResult.getWearingStatus();
                                                                                if (wearingStatus == 1) {
                                                                                    c1.d dVar9 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar9 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView2 = dVar9.f1602e;
                                                                                    str2 = "wearing status changed to wearing on";
                                                                                } else {
                                                                                    if (wearingStatus != 2) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar10 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar10 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView2 = dVar10.f1602e;
                                                                                    str2 = "wearing status changed to wearing out";
                                                                                }
                                                                                textView2.setText(str2);
                                                                                return;
                                                                            }
                                                                            return;
                                                                    }
                                                                }
                                                            })) != null && (addOnSuccessListener2 = subscribe.addOnSuccessListener(new g(statusSubscribeSampleActivity, 10))) != null) {
                                                                addOnSuccessListener2.addOnFailureListener(new g(statusSubscribeSampleActivity, 11));
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            int i10 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node2 = statusSubscribeSampleActivity.f1710e;
                                                            if (node2 != null && (nodeApi3 = statusSubscribeSampleActivity.f1709d) != null) {
                                                                final int i11 = 1;
                                                                Task<Void> subscribe3 = nodeApi3.subscribe(node2.id, DataItem.ITEM_CHARGING, new OnDataChangedListener() { // from class: i1.i
                                                                    @Override // com.xiaomi.xms.wearable.node.OnDataChangedListener
                                                                    public final void onDataChanged(String str, DataItem dataItem, DataSubscribeResult dataSubscribeResult) {
                                                                        TextView textView2;
                                                                        String str2;
                                                                        TextView textView3;
                                                                        String str3;
                                                                        TextView textView4;
                                                                        String str4;
                                                                        int i102 = i11;
                                                                        StatusSubscribeSampleActivity statusSubscribeSampleActivity2 = statusSubscribeSampleActivity;
                                                                        switch (i102) {
                                                                            case 0:
                                                                                int i112 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_SLEEP.getType()) {
                                                                                    int sleepStatus = dataSubscribeResult.getSleepStatus();
                                                                                    if (sleepStatus == 1) {
                                                                                        c1.d dVar22 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar22 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView3 = dVar22.f1602e;
                                                                                        str3 = "sleep status changed to sleep in";
                                                                                    } else {
                                                                                        if (sleepStatus != 2) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar3 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar3 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView3 = dVar3.f1602e;
                                                                                        str3 = "charge status changed to sleep out";
                                                                                    }
                                                                                    textView3.setText(str3);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            case 1:
                                                                                int i122 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_CHARGING.getType()) {
                                                                                    int chargingStatus = dataSubscribeResult.getChargingStatus();
                                                                                    if (chargingStatus == 1) {
                                                                                        c1.d dVar4 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar4 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar4.f1602e;
                                                                                        str4 = "charge status changed to start";
                                                                                    } else if (chargingStatus == 2) {
                                                                                        c1.d dVar5 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar5 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar5.f1602e;
                                                                                        str4 = "charge status changed to quit";
                                                                                    } else {
                                                                                        if (chargingStatus != 3) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar6 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar6 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar6.f1602e;
                                                                                        str4 = "charge status changed to finish";
                                                                                    }
                                                                                    textView4.setText(str4);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            case 2:
                                                                                int i132 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "nodeId");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_CONNECTION.getType()) {
                                                                                    if (dataSubscribeResult.getConnectedStatus() != 1) {
                                                                                        c1.d dVar7 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar7 != null) {
                                                                                            dVar7.f1602e.setText(u0.g("curNode ", str, " is disconnected"));
                                                                                            return;
                                                                                        } else {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                    }
                                                                                    c1.d dVar8 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar8 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    dVar8.f1602e.setText(u0.g("curNode ", str, " is connected"));
                                                                                    Node node22 = statusSubscribeSampleActivity2.f1710e;
                                                                                    if (c3.b.a(str, node22 != null ? node22.id : null)) {
                                                                                        return;
                                                                                    }
                                                                                    statusSubscribeSampleActivity2.a();
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            default:
                                                                                int i142 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_WEARING.getType()) {
                                                                                    int wearingStatus = dataSubscribeResult.getWearingStatus();
                                                                                    if (wearingStatus == 1) {
                                                                                        c1.d dVar9 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar9 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView2 = dVar9.f1602e;
                                                                                        str2 = "wearing status changed to wearing on";
                                                                                    } else {
                                                                                        if (wearingStatus != 2) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar10 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar10 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView2 = dVar10.f1602e;
                                                                                        str2 = "wearing status changed to wearing out";
                                                                                    }
                                                                                    textView2.setText(str2);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                        }
                                                                    }
                                                                });
                                                                if (subscribe3 != null && (addOnSuccessListener3 = subscribe3.addOnSuccessListener(new g(statusSubscribeSampleActivity, 8))) != null) {
                                                                    addOnSuccessListener3.addOnFailureListener(new g(statusSubscribeSampleActivity, 9));
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                        case 2:
                                                            int i12 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node3 = statusSubscribeSampleActivity.f1710e;
                                                            if (node3 != null && (nodeApi4 = statusSubscribeSampleActivity.f1709d) != null) {
                                                                final int i13 = 0;
                                                                Task<Void> subscribe4 = nodeApi4.subscribe(node3.id, DataItem.ITEM_SLEEP, new OnDataChangedListener() { // from class: i1.i
                                                                    @Override // com.xiaomi.xms.wearable.node.OnDataChangedListener
                                                                    public final void onDataChanged(String str, DataItem dataItem, DataSubscribeResult dataSubscribeResult) {
                                                                        TextView textView2;
                                                                        String str2;
                                                                        TextView textView3;
                                                                        String str3;
                                                                        TextView textView4;
                                                                        String str4;
                                                                        int i102 = i13;
                                                                        StatusSubscribeSampleActivity statusSubscribeSampleActivity2 = statusSubscribeSampleActivity;
                                                                        switch (i102) {
                                                                            case 0:
                                                                                int i112 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_SLEEP.getType()) {
                                                                                    int sleepStatus = dataSubscribeResult.getSleepStatus();
                                                                                    if (sleepStatus == 1) {
                                                                                        c1.d dVar22 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar22 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView3 = dVar22.f1602e;
                                                                                        str3 = "sleep status changed to sleep in";
                                                                                    } else {
                                                                                        if (sleepStatus != 2) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar3 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar3 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView3 = dVar3.f1602e;
                                                                                        str3 = "charge status changed to sleep out";
                                                                                    }
                                                                                    textView3.setText(str3);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            case 1:
                                                                                int i122 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_CHARGING.getType()) {
                                                                                    int chargingStatus = dataSubscribeResult.getChargingStatus();
                                                                                    if (chargingStatus == 1) {
                                                                                        c1.d dVar4 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar4 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar4.f1602e;
                                                                                        str4 = "charge status changed to start";
                                                                                    } else if (chargingStatus == 2) {
                                                                                        c1.d dVar5 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar5 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar5.f1602e;
                                                                                        str4 = "charge status changed to quit";
                                                                                    } else {
                                                                                        if (chargingStatus != 3) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar6 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar6 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar6.f1602e;
                                                                                        str4 = "charge status changed to finish";
                                                                                    }
                                                                                    textView4.setText(str4);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            case 2:
                                                                                int i132 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "nodeId");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_CONNECTION.getType()) {
                                                                                    if (dataSubscribeResult.getConnectedStatus() != 1) {
                                                                                        c1.d dVar7 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar7 != null) {
                                                                                            dVar7.f1602e.setText(u0.g("curNode ", str, " is disconnected"));
                                                                                            return;
                                                                                        } else {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                    }
                                                                                    c1.d dVar8 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar8 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    dVar8.f1602e.setText(u0.g("curNode ", str, " is connected"));
                                                                                    Node node22 = statusSubscribeSampleActivity2.f1710e;
                                                                                    if (c3.b.a(str, node22 != null ? node22.id : null)) {
                                                                                        return;
                                                                                    }
                                                                                    statusSubscribeSampleActivity2.a();
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            default:
                                                                                int i142 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_WEARING.getType()) {
                                                                                    int wearingStatus = dataSubscribeResult.getWearingStatus();
                                                                                    if (wearingStatus == 1) {
                                                                                        c1.d dVar9 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar9 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView2 = dVar9.f1602e;
                                                                                        str2 = "wearing status changed to wearing on";
                                                                                    } else {
                                                                                        if (wearingStatus != 2) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar10 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar10 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView2 = dVar10.f1602e;
                                                                                        str2 = "wearing status changed to wearing out";
                                                                                    }
                                                                                    textView2.setText(str2);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                        }
                                                                    }
                                                                });
                                                                if (subscribe4 != null && (addOnSuccessListener4 = subscribe4.addOnSuccessListener(new g(statusSubscribeSampleActivity, 4))) != null) {
                                                                    addOnSuccessListener4.addOnFailureListener(new g(statusSubscribeSampleActivity, 5));
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                        case 3:
                                                            int i14 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node4 = statusSubscribeSampleActivity.f1710e;
                                                            if (node4 != null && (nodeApi5 = statusSubscribeSampleActivity.f1709d) != null && (subscribe2 = nodeApi5.subscribe(node4.id, DataItem.ITEM_WEARING, new OnDataChangedListener() { // from class: i1.i
                                                                @Override // com.xiaomi.xms.wearable.node.OnDataChangedListener
                                                                public final void onDataChanged(String str, DataItem dataItem, DataSubscribeResult dataSubscribeResult) {
                                                                    TextView textView2;
                                                                    String str2;
                                                                    TextView textView3;
                                                                    String str3;
                                                                    TextView textView4;
                                                                    String str4;
                                                                    int i102 = i7;
                                                                    StatusSubscribeSampleActivity statusSubscribeSampleActivity2 = statusSubscribeSampleActivity;
                                                                    switch (i102) {
                                                                        case 0:
                                                                            int i112 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_SLEEP.getType()) {
                                                                                int sleepStatus = dataSubscribeResult.getSleepStatus();
                                                                                if (sleepStatus == 1) {
                                                                                    c1.d dVar22 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar22 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView3 = dVar22.f1602e;
                                                                                    str3 = "sleep status changed to sleep in";
                                                                                } else {
                                                                                    if (sleepStatus != 2) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar3 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar3 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView3 = dVar3.f1602e;
                                                                                    str3 = "charge status changed to sleep out";
                                                                                }
                                                                                textView3.setText(str3);
                                                                                return;
                                                                            }
                                                                            return;
                                                                        case 1:
                                                                            int i122 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_CHARGING.getType()) {
                                                                                int chargingStatus = dataSubscribeResult.getChargingStatus();
                                                                                if (chargingStatus == 1) {
                                                                                    c1.d dVar4 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar4 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar4.f1602e;
                                                                                    str4 = "charge status changed to start";
                                                                                } else if (chargingStatus == 2) {
                                                                                    c1.d dVar5 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar5 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar5.f1602e;
                                                                                    str4 = "charge status changed to quit";
                                                                                } else {
                                                                                    if (chargingStatus != 3) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar6 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar6 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar6.f1602e;
                                                                                    str4 = "charge status changed to finish";
                                                                                }
                                                                                textView4.setText(str4);
                                                                                return;
                                                                            }
                                                                            return;
                                                                        case 2:
                                                                            int i132 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "nodeId");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_CONNECTION.getType()) {
                                                                                if (dataSubscribeResult.getConnectedStatus() != 1) {
                                                                                    c1.d dVar7 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar7 != null) {
                                                                                        dVar7.f1602e.setText(u0.g("curNode ", str, " is disconnected"));
                                                                                        return;
                                                                                    } else {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                }
                                                                                c1.d dVar8 = statusSubscribeSampleActivity2.c;
                                                                                if (dVar8 == null) {
                                                                                    c3.b.h("binding");
                                                                                    throw null;
                                                                                }
                                                                                dVar8.f1602e.setText(u0.g("curNode ", str, " is connected"));
                                                                                Node node22 = statusSubscribeSampleActivity2.f1710e;
                                                                                if (c3.b.a(str, node22 != null ? node22.id : null)) {
                                                                                    return;
                                                                                }
                                                                                statusSubscribeSampleActivity2.a();
                                                                                return;
                                                                            }
                                                                            return;
                                                                        default:
                                                                            int i142 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_WEARING.getType()) {
                                                                                int wearingStatus = dataSubscribeResult.getWearingStatus();
                                                                                if (wearingStatus == 1) {
                                                                                    c1.d dVar9 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar9 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView2 = dVar9.f1602e;
                                                                                    str2 = "wearing status changed to wearing on";
                                                                                } else {
                                                                                    if (wearingStatus != 2) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar10 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar10 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView2 = dVar10.f1602e;
                                                                                    str2 = "wearing status changed to wearing out";
                                                                                }
                                                                                textView2.setText(str2);
                                                                                return;
                                                                            }
                                                                            return;
                                                                    }
                                                                }
                                                            })) != null && (addOnSuccessListener5 = subscribe2.addOnSuccessListener(new g(statusSubscribeSampleActivity, 12))) != null) {
                                                                addOnSuccessListener5.addOnFailureListener(new g(statusSubscribeSampleActivity, 13));
                                                                break;
                                                            }
                                                            break;
                                                        case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                                                            int i15 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node5 = statusSubscribeSampleActivity.f1710e;
                                                            if (node5 != null && (nodeApi6 = statusSubscribeSampleActivity.f1709d) != null && (unsubscribe2 = nodeApi6.unsubscribe(node5.id, DataItem.ITEM_CONNECTION)) != null && (addOnSuccessListener6 = unsubscribe2.addOnSuccessListener(new g(statusSubscribeSampleActivity, 6))) != null) {
                                                                addOnSuccessListener6.addOnFailureListener(new g(statusSubscribeSampleActivity, 7));
                                                                break;
                                                            }
                                                            break;
                                                        case 5:
                                                            int i16 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node6 = statusSubscribeSampleActivity.f1710e;
                                                            if (node6 != null && (nodeApi7 = statusSubscribeSampleActivity.f1709d) != null && (unsubscribe3 = nodeApi7.unsubscribe(node6.id, DataItem.ITEM_CHARGING)) != null && (addOnSuccessListener7 = unsubscribe3.addOnSuccessListener(new g(statusSubscribeSampleActivity, 16))) != null) {
                                                                addOnSuccessListener7.addOnFailureListener(new g(statusSubscribeSampleActivity, 17));
                                                                break;
                                                            }
                                                            break;
                                                        case 6:
                                                            int i17 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node7 = statusSubscribeSampleActivity.f1710e;
                                                            if (node7 != null && (nodeApi8 = statusSubscribeSampleActivity.f1709d) != null && (unsubscribe4 = nodeApi8.unsubscribe(node7.id, DataItem.ITEM_SLEEP)) != null && (addOnSuccessListener8 = unsubscribe4.addOnSuccessListener(new g(statusSubscribeSampleActivity, 14))) != null) {
                                                                addOnSuccessListener8.addOnFailureListener(new g(statusSubscribeSampleActivity, 15));
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            int i18 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node8 = statusSubscribeSampleActivity.f1710e;
                                                            if (node8 != null && (nodeApi = statusSubscribeSampleActivity.f1709d) != null && (unsubscribe = nodeApi.unsubscribe(node8.id, DataItem.ITEM_WEARING)) != null && (addOnSuccessListener = unsubscribe.addOnSuccessListener(new g(statusSubscribeSampleActivity, 2))) != null) {
                                                                addOnSuccessListener.addOnFailureListener(new g(statusSubscribeSampleActivity, 3));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            d dVar3 = this.c;
                                            if (dVar3 == null) {
                                                b.h("binding");
                                                throw null;
                                            }
                                            final int i7 = 2;
                                            dVar3.c.setOnClickListener(new View.OnClickListener(this) { // from class: i1.h

                                                /* renamed from: d, reason: collision with root package name */
                                                public final /* synthetic */ StatusSubscribeSampleActivity f2680d;

                                                {
                                                    this.f2680d = this;
                                                }

                                                @Override // android.view.View.OnClickListener
                                                public final void onClick(View view) {
                                                    NodeApi nodeApi;
                                                    Task<Void> unsubscribe;
                                                    Task<Void> addOnSuccessListener;
                                                    NodeApi nodeApi2;
                                                    Task<Void> subscribe;
                                                    Task<Void> addOnSuccessListener2;
                                                    NodeApi nodeApi3;
                                                    Task<Void> addOnSuccessListener3;
                                                    NodeApi nodeApi4;
                                                    Task<Void> addOnSuccessListener4;
                                                    NodeApi nodeApi5;
                                                    Task<Void> subscribe2;
                                                    Task<Void> addOnSuccessListener5;
                                                    NodeApi nodeApi6;
                                                    Task<Void> unsubscribe2;
                                                    Task<Void> addOnSuccessListener6;
                                                    NodeApi nodeApi7;
                                                    Task<Void> unsubscribe3;
                                                    Task<Void> addOnSuccessListener7;
                                                    NodeApi nodeApi8;
                                                    Task<Void> unsubscribe4;
                                                    Task<Void> addOnSuccessListener8;
                                                    int i62 = i7;
                                                    final int i72 = 3;
                                                    final int i8 = 2;
                                                    final StatusSubscribeSampleActivity statusSubscribeSampleActivity = this.f2680d;
                                                    switch (i62) {
                                                        case 0:
                                                            int i9 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node = statusSubscribeSampleActivity.f1710e;
                                                            if (node != null && (nodeApi2 = statusSubscribeSampleActivity.f1709d) != null && (subscribe = nodeApi2.subscribe(node.id, DataItem.ITEM_CONNECTION, new OnDataChangedListener() { // from class: i1.i
                                                                @Override // com.xiaomi.xms.wearable.node.OnDataChangedListener
                                                                public final void onDataChanged(String str, DataItem dataItem, DataSubscribeResult dataSubscribeResult) {
                                                                    TextView textView2;
                                                                    String str2;
                                                                    TextView textView3;
                                                                    String str3;
                                                                    TextView textView4;
                                                                    String str4;
                                                                    int i102 = i8;
                                                                    StatusSubscribeSampleActivity statusSubscribeSampleActivity2 = statusSubscribeSampleActivity;
                                                                    switch (i102) {
                                                                        case 0:
                                                                            int i112 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_SLEEP.getType()) {
                                                                                int sleepStatus = dataSubscribeResult.getSleepStatus();
                                                                                if (sleepStatus == 1) {
                                                                                    c1.d dVar22 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar22 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView3 = dVar22.f1602e;
                                                                                    str3 = "sleep status changed to sleep in";
                                                                                } else {
                                                                                    if (sleepStatus != 2) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar32 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar32 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView3 = dVar32.f1602e;
                                                                                    str3 = "charge status changed to sleep out";
                                                                                }
                                                                                textView3.setText(str3);
                                                                                return;
                                                                            }
                                                                            return;
                                                                        case 1:
                                                                            int i122 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_CHARGING.getType()) {
                                                                                int chargingStatus = dataSubscribeResult.getChargingStatus();
                                                                                if (chargingStatus == 1) {
                                                                                    c1.d dVar4 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar4 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar4.f1602e;
                                                                                    str4 = "charge status changed to start";
                                                                                } else if (chargingStatus == 2) {
                                                                                    c1.d dVar5 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar5 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar5.f1602e;
                                                                                    str4 = "charge status changed to quit";
                                                                                } else {
                                                                                    if (chargingStatus != 3) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar6 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar6 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar6.f1602e;
                                                                                    str4 = "charge status changed to finish";
                                                                                }
                                                                                textView4.setText(str4);
                                                                                return;
                                                                            }
                                                                            return;
                                                                        case 2:
                                                                            int i132 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "nodeId");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_CONNECTION.getType()) {
                                                                                if (dataSubscribeResult.getConnectedStatus() != 1) {
                                                                                    c1.d dVar7 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar7 != null) {
                                                                                        dVar7.f1602e.setText(u0.g("curNode ", str, " is disconnected"));
                                                                                        return;
                                                                                    } else {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                }
                                                                                c1.d dVar8 = statusSubscribeSampleActivity2.c;
                                                                                if (dVar8 == null) {
                                                                                    c3.b.h("binding");
                                                                                    throw null;
                                                                                }
                                                                                dVar8.f1602e.setText(u0.g("curNode ", str, " is connected"));
                                                                                Node node22 = statusSubscribeSampleActivity2.f1710e;
                                                                                if (c3.b.a(str, node22 != null ? node22.id : null)) {
                                                                                    return;
                                                                                }
                                                                                statusSubscribeSampleActivity2.a();
                                                                                return;
                                                                            }
                                                                            return;
                                                                        default:
                                                                            int i142 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_WEARING.getType()) {
                                                                                int wearingStatus = dataSubscribeResult.getWearingStatus();
                                                                                if (wearingStatus == 1) {
                                                                                    c1.d dVar9 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar9 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView2 = dVar9.f1602e;
                                                                                    str2 = "wearing status changed to wearing on";
                                                                                } else {
                                                                                    if (wearingStatus != 2) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar10 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar10 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView2 = dVar10.f1602e;
                                                                                    str2 = "wearing status changed to wearing out";
                                                                                }
                                                                                textView2.setText(str2);
                                                                                return;
                                                                            }
                                                                            return;
                                                                    }
                                                                }
                                                            })) != null && (addOnSuccessListener2 = subscribe.addOnSuccessListener(new g(statusSubscribeSampleActivity, 10))) != null) {
                                                                addOnSuccessListener2.addOnFailureListener(new g(statusSubscribeSampleActivity, 11));
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            int i10 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node2 = statusSubscribeSampleActivity.f1710e;
                                                            if (node2 != null && (nodeApi3 = statusSubscribeSampleActivity.f1709d) != null) {
                                                                final int i11 = 1;
                                                                Task<Void> subscribe3 = nodeApi3.subscribe(node2.id, DataItem.ITEM_CHARGING, new OnDataChangedListener() { // from class: i1.i
                                                                    @Override // com.xiaomi.xms.wearable.node.OnDataChangedListener
                                                                    public final void onDataChanged(String str, DataItem dataItem, DataSubscribeResult dataSubscribeResult) {
                                                                        TextView textView2;
                                                                        String str2;
                                                                        TextView textView3;
                                                                        String str3;
                                                                        TextView textView4;
                                                                        String str4;
                                                                        int i102 = i11;
                                                                        StatusSubscribeSampleActivity statusSubscribeSampleActivity2 = statusSubscribeSampleActivity;
                                                                        switch (i102) {
                                                                            case 0:
                                                                                int i112 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_SLEEP.getType()) {
                                                                                    int sleepStatus = dataSubscribeResult.getSleepStatus();
                                                                                    if (sleepStatus == 1) {
                                                                                        c1.d dVar22 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar22 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView3 = dVar22.f1602e;
                                                                                        str3 = "sleep status changed to sleep in";
                                                                                    } else {
                                                                                        if (sleepStatus != 2) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar32 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar32 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView3 = dVar32.f1602e;
                                                                                        str3 = "charge status changed to sleep out";
                                                                                    }
                                                                                    textView3.setText(str3);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            case 1:
                                                                                int i122 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_CHARGING.getType()) {
                                                                                    int chargingStatus = dataSubscribeResult.getChargingStatus();
                                                                                    if (chargingStatus == 1) {
                                                                                        c1.d dVar4 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar4 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar4.f1602e;
                                                                                        str4 = "charge status changed to start";
                                                                                    } else if (chargingStatus == 2) {
                                                                                        c1.d dVar5 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar5 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar5.f1602e;
                                                                                        str4 = "charge status changed to quit";
                                                                                    } else {
                                                                                        if (chargingStatus != 3) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar6 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar6 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar6.f1602e;
                                                                                        str4 = "charge status changed to finish";
                                                                                    }
                                                                                    textView4.setText(str4);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            case 2:
                                                                                int i132 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "nodeId");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_CONNECTION.getType()) {
                                                                                    if (dataSubscribeResult.getConnectedStatus() != 1) {
                                                                                        c1.d dVar7 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar7 != null) {
                                                                                            dVar7.f1602e.setText(u0.g("curNode ", str, " is disconnected"));
                                                                                            return;
                                                                                        } else {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                    }
                                                                                    c1.d dVar8 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar8 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    dVar8.f1602e.setText(u0.g("curNode ", str, " is connected"));
                                                                                    Node node22 = statusSubscribeSampleActivity2.f1710e;
                                                                                    if (c3.b.a(str, node22 != null ? node22.id : null)) {
                                                                                        return;
                                                                                    }
                                                                                    statusSubscribeSampleActivity2.a();
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            default:
                                                                                int i142 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_WEARING.getType()) {
                                                                                    int wearingStatus = dataSubscribeResult.getWearingStatus();
                                                                                    if (wearingStatus == 1) {
                                                                                        c1.d dVar9 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar9 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView2 = dVar9.f1602e;
                                                                                        str2 = "wearing status changed to wearing on";
                                                                                    } else {
                                                                                        if (wearingStatus != 2) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar10 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar10 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView2 = dVar10.f1602e;
                                                                                        str2 = "wearing status changed to wearing out";
                                                                                    }
                                                                                    textView2.setText(str2);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                        }
                                                                    }
                                                                });
                                                                if (subscribe3 != null && (addOnSuccessListener3 = subscribe3.addOnSuccessListener(new g(statusSubscribeSampleActivity, 8))) != null) {
                                                                    addOnSuccessListener3.addOnFailureListener(new g(statusSubscribeSampleActivity, 9));
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                        case 2:
                                                            int i12 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node3 = statusSubscribeSampleActivity.f1710e;
                                                            if (node3 != null && (nodeApi4 = statusSubscribeSampleActivity.f1709d) != null) {
                                                                final int i13 = 0;
                                                                Task<Void> subscribe4 = nodeApi4.subscribe(node3.id, DataItem.ITEM_SLEEP, new OnDataChangedListener() { // from class: i1.i
                                                                    @Override // com.xiaomi.xms.wearable.node.OnDataChangedListener
                                                                    public final void onDataChanged(String str, DataItem dataItem, DataSubscribeResult dataSubscribeResult) {
                                                                        TextView textView2;
                                                                        String str2;
                                                                        TextView textView3;
                                                                        String str3;
                                                                        TextView textView4;
                                                                        String str4;
                                                                        int i102 = i13;
                                                                        StatusSubscribeSampleActivity statusSubscribeSampleActivity2 = statusSubscribeSampleActivity;
                                                                        switch (i102) {
                                                                            case 0:
                                                                                int i112 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_SLEEP.getType()) {
                                                                                    int sleepStatus = dataSubscribeResult.getSleepStatus();
                                                                                    if (sleepStatus == 1) {
                                                                                        c1.d dVar22 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar22 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView3 = dVar22.f1602e;
                                                                                        str3 = "sleep status changed to sleep in";
                                                                                    } else {
                                                                                        if (sleepStatus != 2) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar32 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar32 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView3 = dVar32.f1602e;
                                                                                        str3 = "charge status changed to sleep out";
                                                                                    }
                                                                                    textView3.setText(str3);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            case 1:
                                                                                int i122 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_CHARGING.getType()) {
                                                                                    int chargingStatus = dataSubscribeResult.getChargingStatus();
                                                                                    if (chargingStatus == 1) {
                                                                                        c1.d dVar4 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar4 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar4.f1602e;
                                                                                        str4 = "charge status changed to start";
                                                                                    } else if (chargingStatus == 2) {
                                                                                        c1.d dVar5 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar5 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar5.f1602e;
                                                                                        str4 = "charge status changed to quit";
                                                                                    } else {
                                                                                        if (chargingStatus != 3) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar6 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar6 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar6.f1602e;
                                                                                        str4 = "charge status changed to finish";
                                                                                    }
                                                                                    textView4.setText(str4);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            case 2:
                                                                                int i132 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "nodeId");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_CONNECTION.getType()) {
                                                                                    if (dataSubscribeResult.getConnectedStatus() != 1) {
                                                                                        c1.d dVar7 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar7 != null) {
                                                                                            dVar7.f1602e.setText(u0.g("curNode ", str, " is disconnected"));
                                                                                            return;
                                                                                        } else {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                    }
                                                                                    c1.d dVar8 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar8 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    dVar8.f1602e.setText(u0.g("curNode ", str, " is connected"));
                                                                                    Node node22 = statusSubscribeSampleActivity2.f1710e;
                                                                                    if (c3.b.a(str, node22 != null ? node22.id : null)) {
                                                                                        return;
                                                                                    }
                                                                                    statusSubscribeSampleActivity2.a();
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            default:
                                                                                int i142 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_WEARING.getType()) {
                                                                                    int wearingStatus = dataSubscribeResult.getWearingStatus();
                                                                                    if (wearingStatus == 1) {
                                                                                        c1.d dVar9 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar9 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView2 = dVar9.f1602e;
                                                                                        str2 = "wearing status changed to wearing on";
                                                                                    } else {
                                                                                        if (wearingStatus != 2) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar10 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar10 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView2 = dVar10.f1602e;
                                                                                        str2 = "wearing status changed to wearing out";
                                                                                    }
                                                                                    textView2.setText(str2);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                        }
                                                                    }
                                                                });
                                                                if (subscribe4 != null && (addOnSuccessListener4 = subscribe4.addOnSuccessListener(new g(statusSubscribeSampleActivity, 4))) != null) {
                                                                    addOnSuccessListener4.addOnFailureListener(new g(statusSubscribeSampleActivity, 5));
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                        case 3:
                                                            int i14 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node4 = statusSubscribeSampleActivity.f1710e;
                                                            if (node4 != null && (nodeApi5 = statusSubscribeSampleActivity.f1709d) != null && (subscribe2 = nodeApi5.subscribe(node4.id, DataItem.ITEM_WEARING, new OnDataChangedListener() { // from class: i1.i
                                                                @Override // com.xiaomi.xms.wearable.node.OnDataChangedListener
                                                                public final void onDataChanged(String str, DataItem dataItem, DataSubscribeResult dataSubscribeResult) {
                                                                    TextView textView2;
                                                                    String str2;
                                                                    TextView textView3;
                                                                    String str3;
                                                                    TextView textView4;
                                                                    String str4;
                                                                    int i102 = i72;
                                                                    StatusSubscribeSampleActivity statusSubscribeSampleActivity2 = statusSubscribeSampleActivity;
                                                                    switch (i102) {
                                                                        case 0:
                                                                            int i112 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_SLEEP.getType()) {
                                                                                int sleepStatus = dataSubscribeResult.getSleepStatus();
                                                                                if (sleepStatus == 1) {
                                                                                    c1.d dVar22 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar22 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView3 = dVar22.f1602e;
                                                                                    str3 = "sleep status changed to sleep in";
                                                                                } else {
                                                                                    if (sleepStatus != 2) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar32 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar32 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView3 = dVar32.f1602e;
                                                                                    str3 = "charge status changed to sleep out";
                                                                                }
                                                                                textView3.setText(str3);
                                                                                return;
                                                                            }
                                                                            return;
                                                                        case 1:
                                                                            int i122 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_CHARGING.getType()) {
                                                                                int chargingStatus = dataSubscribeResult.getChargingStatus();
                                                                                if (chargingStatus == 1) {
                                                                                    c1.d dVar4 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar4 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar4.f1602e;
                                                                                    str4 = "charge status changed to start";
                                                                                } else if (chargingStatus == 2) {
                                                                                    c1.d dVar5 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar5 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar5.f1602e;
                                                                                    str4 = "charge status changed to quit";
                                                                                } else {
                                                                                    if (chargingStatus != 3) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar6 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar6 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar6.f1602e;
                                                                                    str4 = "charge status changed to finish";
                                                                                }
                                                                                textView4.setText(str4);
                                                                                return;
                                                                            }
                                                                            return;
                                                                        case 2:
                                                                            int i132 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "nodeId");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_CONNECTION.getType()) {
                                                                                if (dataSubscribeResult.getConnectedStatus() != 1) {
                                                                                    c1.d dVar7 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar7 != null) {
                                                                                        dVar7.f1602e.setText(u0.g("curNode ", str, " is disconnected"));
                                                                                        return;
                                                                                    } else {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                }
                                                                                c1.d dVar8 = statusSubscribeSampleActivity2.c;
                                                                                if (dVar8 == null) {
                                                                                    c3.b.h("binding");
                                                                                    throw null;
                                                                                }
                                                                                dVar8.f1602e.setText(u0.g("curNode ", str, " is connected"));
                                                                                Node node22 = statusSubscribeSampleActivity2.f1710e;
                                                                                if (c3.b.a(str, node22 != null ? node22.id : null)) {
                                                                                    return;
                                                                                }
                                                                                statusSubscribeSampleActivity2.a();
                                                                                return;
                                                                            }
                                                                            return;
                                                                        default:
                                                                            int i142 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_WEARING.getType()) {
                                                                                int wearingStatus = dataSubscribeResult.getWearingStatus();
                                                                                if (wearingStatus == 1) {
                                                                                    c1.d dVar9 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar9 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView2 = dVar9.f1602e;
                                                                                    str2 = "wearing status changed to wearing on";
                                                                                } else {
                                                                                    if (wearingStatus != 2) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar10 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar10 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView2 = dVar10.f1602e;
                                                                                    str2 = "wearing status changed to wearing out";
                                                                                }
                                                                                textView2.setText(str2);
                                                                                return;
                                                                            }
                                                                            return;
                                                                    }
                                                                }
                                                            })) != null && (addOnSuccessListener5 = subscribe2.addOnSuccessListener(new g(statusSubscribeSampleActivity, 12))) != null) {
                                                                addOnSuccessListener5.addOnFailureListener(new g(statusSubscribeSampleActivity, 13));
                                                                break;
                                                            }
                                                            break;
                                                        case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                                                            int i15 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node5 = statusSubscribeSampleActivity.f1710e;
                                                            if (node5 != null && (nodeApi6 = statusSubscribeSampleActivity.f1709d) != null && (unsubscribe2 = nodeApi6.unsubscribe(node5.id, DataItem.ITEM_CONNECTION)) != null && (addOnSuccessListener6 = unsubscribe2.addOnSuccessListener(new g(statusSubscribeSampleActivity, 6))) != null) {
                                                                addOnSuccessListener6.addOnFailureListener(new g(statusSubscribeSampleActivity, 7));
                                                                break;
                                                            }
                                                            break;
                                                        case 5:
                                                            int i16 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node6 = statusSubscribeSampleActivity.f1710e;
                                                            if (node6 != null && (nodeApi7 = statusSubscribeSampleActivity.f1709d) != null && (unsubscribe3 = nodeApi7.unsubscribe(node6.id, DataItem.ITEM_CHARGING)) != null && (addOnSuccessListener7 = unsubscribe3.addOnSuccessListener(new g(statusSubscribeSampleActivity, 16))) != null) {
                                                                addOnSuccessListener7.addOnFailureListener(new g(statusSubscribeSampleActivity, 17));
                                                                break;
                                                            }
                                                            break;
                                                        case 6:
                                                            int i17 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node7 = statusSubscribeSampleActivity.f1710e;
                                                            if (node7 != null && (nodeApi8 = statusSubscribeSampleActivity.f1709d) != null && (unsubscribe4 = nodeApi8.unsubscribe(node7.id, DataItem.ITEM_SLEEP)) != null && (addOnSuccessListener8 = unsubscribe4.addOnSuccessListener(new g(statusSubscribeSampleActivity, 14))) != null) {
                                                                addOnSuccessListener8.addOnFailureListener(new g(statusSubscribeSampleActivity, 15));
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            int i18 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node8 = statusSubscribeSampleActivity.f1710e;
                                                            if (node8 != null && (nodeApi = statusSubscribeSampleActivity.f1709d) != null && (unsubscribe = nodeApi.unsubscribe(node8.id, DataItem.ITEM_WEARING)) != null && (addOnSuccessListener = unsubscribe.addOnSuccessListener(new g(statusSubscribeSampleActivity, 2))) != null) {
                                                                addOnSuccessListener.addOnFailureListener(new g(statusSubscribeSampleActivity, 3));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            d dVar4 = this.c;
                                            if (dVar4 == null) {
                                                b.h("binding");
                                                throw null;
                                            }
                                            final int i8 = 3;
                                            dVar4.f1601d.setOnClickListener(new View.OnClickListener(this) { // from class: i1.h

                                                /* renamed from: d, reason: collision with root package name */
                                                public final /* synthetic */ StatusSubscribeSampleActivity f2680d;

                                                {
                                                    this.f2680d = this;
                                                }

                                                @Override // android.view.View.OnClickListener
                                                public final void onClick(View view) {
                                                    NodeApi nodeApi;
                                                    Task<Void> unsubscribe;
                                                    Task<Void> addOnSuccessListener;
                                                    NodeApi nodeApi2;
                                                    Task<Void> subscribe;
                                                    Task<Void> addOnSuccessListener2;
                                                    NodeApi nodeApi3;
                                                    Task<Void> addOnSuccessListener3;
                                                    NodeApi nodeApi4;
                                                    Task<Void> addOnSuccessListener4;
                                                    NodeApi nodeApi5;
                                                    Task<Void> subscribe2;
                                                    Task<Void> addOnSuccessListener5;
                                                    NodeApi nodeApi6;
                                                    Task<Void> unsubscribe2;
                                                    Task<Void> addOnSuccessListener6;
                                                    NodeApi nodeApi7;
                                                    Task<Void> unsubscribe3;
                                                    Task<Void> addOnSuccessListener7;
                                                    NodeApi nodeApi8;
                                                    Task<Void> unsubscribe4;
                                                    Task<Void> addOnSuccessListener8;
                                                    int i62 = i8;
                                                    final int i72 = 3;
                                                    final int i82 = 2;
                                                    final StatusSubscribeSampleActivity statusSubscribeSampleActivity = this.f2680d;
                                                    switch (i62) {
                                                        case 0:
                                                            int i9 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node = statusSubscribeSampleActivity.f1710e;
                                                            if (node != null && (nodeApi2 = statusSubscribeSampleActivity.f1709d) != null && (subscribe = nodeApi2.subscribe(node.id, DataItem.ITEM_CONNECTION, new OnDataChangedListener() { // from class: i1.i
                                                                @Override // com.xiaomi.xms.wearable.node.OnDataChangedListener
                                                                public final void onDataChanged(String str, DataItem dataItem, DataSubscribeResult dataSubscribeResult) {
                                                                    TextView textView2;
                                                                    String str2;
                                                                    TextView textView3;
                                                                    String str3;
                                                                    TextView textView4;
                                                                    String str4;
                                                                    int i102 = i82;
                                                                    StatusSubscribeSampleActivity statusSubscribeSampleActivity2 = statusSubscribeSampleActivity;
                                                                    switch (i102) {
                                                                        case 0:
                                                                            int i112 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_SLEEP.getType()) {
                                                                                int sleepStatus = dataSubscribeResult.getSleepStatus();
                                                                                if (sleepStatus == 1) {
                                                                                    c1.d dVar22 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar22 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView3 = dVar22.f1602e;
                                                                                    str3 = "sleep status changed to sleep in";
                                                                                } else {
                                                                                    if (sleepStatus != 2) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar32 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar32 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView3 = dVar32.f1602e;
                                                                                    str3 = "charge status changed to sleep out";
                                                                                }
                                                                                textView3.setText(str3);
                                                                                return;
                                                                            }
                                                                            return;
                                                                        case 1:
                                                                            int i122 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_CHARGING.getType()) {
                                                                                int chargingStatus = dataSubscribeResult.getChargingStatus();
                                                                                if (chargingStatus == 1) {
                                                                                    c1.d dVar42 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar42 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar42.f1602e;
                                                                                    str4 = "charge status changed to start";
                                                                                } else if (chargingStatus == 2) {
                                                                                    c1.d dVar5 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar5 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar5.f1602e;
                                                                                    str4 = "charge status changed to quit";
                                                                                } else {
                                                                                    if (chargingStatus != 3) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar6 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar6 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar6.f1602e;
                                                                                    str4 = "charge status changed to finish";
                                                                                }
                                                                                textView4.setText(str4);
                                                                                return;
                                                                            }
                                                                            return;
                                                                        case 2:
                                                                            int i132 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "nodeId");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_CONNECTION.getType()) {
                                                                                if (dataSubscribeResult.getConnectedStatus() != 1) {
                                                                                    c1.d dVar7 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar7 != null) {
                                                                                        dVar7.f1602e.setText(u0.g("curNode ", str, " is disconnected"));
                                                                                        return;
                                                                                    } else {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                }
                                                                                c1.d dVar8 = statusSubscribeSampleActivity2.c;
                                                                                if (dVar8 == null) {
                                                                                    c3.b.h("binding");
                                                                                    throw null;
                                                                                }
                                                                                dVar8.f1602e.setText(u0.g("curNode ", str, " is connected"));
                                                                                Node node22 = statusSubscribeSampleActivity2.f1710e;
                                                                                if (c3.b.a(str, node22 != null ? node22.id : null)) {
                                                                                    return;
                                                                                }
                                                                                statusSubscribeSampleActivity2.a();
                                                                                return;
                                                                            }
                                                                            return;
                                                                        default:
                                                                            int i142 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_WEARING.getType()) {
                                                                                int wearingStatus = dataSubscribeResult.getWearingStatus();
                                                                                if (wearingStatus == 1) {
                                                                                    c1.d dVar9 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar9 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView2 = dVar9.f1602e;
                                                                                    str2 = "wearing status changed to wearing on";
                                                                                } else {
                                                                                    if (wearingStatus != 2) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar10 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar10 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView2 = dVar10.f1602e;
                                                                                    str2 = "wearing status changed to wearing out";
                                                                                }
                                                                                textView2.setText(str2);
                                                                                return;
                                                                            }
                                                                            return;
                                                                    }
                                                                }
                                                            })) != null && (addOnSuccessListener2 = subscribe.addOnSuccessListener(new g(statusSubscribeSampleActivity, 10))) != null) {
                                                                addOnSuccessListener2.addOnFailureListener(new g(statusSubscribeSampleActivity, 11));
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            int i10 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node2 = statusSubscribeSampleActivity.f1710e;
                                                            if (node2 != null && (nodeApi3 = statusSubscribeSampleActivity.f1709d) != null) {
                                                                final int i11 = 1;
                                                                Task<Void> subscribe3 = nodeApi3.subscribe(node2.id, DataItem.ITEM_CHARGING, new OnDataChangedListener() { // from class: i1.i
                                                                    @Override // com.xiaomi.xms.wearable.node.OnDataChangedListener
                                                                    public final void onDataChanged(String str, DataItem dataItem, DataSubscribeResult dataSubscribeResult) {
                                                                        TextView textView2;
                                                                        String str2;
                                                                        TextView textView3;
                                                                        String str3;
                                                                        TextView textView4;
                                                                        String str4;
                                                                        int i102 = i11;
                                                                        StatusSubscribeSampleActivity statusSubscribeSampleActivity2 = statusSubscribeSampleActivity;
                                                                        switch (i102) {
                                                                            case 0:
                                                                                int i112 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_SLEEP.getType()) {
                                                                                    int sleepStatus = dataSubscribeResult.getSleepStatus();
                                                                                    if (sleepStatus == 1) {
                                                                                        c1.d dVar22 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar22 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView3 = dVar22.f1602e;
                                                                                        str3 = "sleep status changed to sleep in";
                                                                                    } else {
                                                                                        if (sleepStatus != 2) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar32 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar32 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView3 = dVar32.f1602e;
                                                                                        str3 = "charge status changed to sleep out";
                                                                                    }
                                                                                    textView3.setText(str3);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            case 1:
                                                                                int i122 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_CHARGING.getType()) {
                                                                                    int chargingStatus = dataSubscribeResult.getChargingStatus();
                                                                                    if (chargingStatus == 1) {
                                                                                        c1.d dVar42 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar42 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar42.f1602e;
                                                                                        str4 = "charge status changed to start";
                                                                                    } else if (chargingStatus == 2) {
                                                                                        c1.d dVar5 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar5 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar5.f1602e;
                                                                                        str4 = "charge status changed to quit";
                                                                                    } else {
                                                                                        if (chargingStatus != 3) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar6 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar6 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar6.f1602e;
                                                                                        str4 = "charge status changed to finish";
                                                                                    }
                                                                                    textView4.setText(str4);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            case 2:
                                                                                int i132 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "nodeId");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_CONNECTION.getType()) {
                                                                                    if (dataSubscribeResult.getConnectedStatus() != 1) {
                                                                                        c1.d dVar7 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar7 != null) {
                                                                                            dVar7.f1602e.setText(u0.g("curNode ", str, " is disconnected"));
                                                                                            return;
                                                                                        } else {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                    }
                                                                                    c1.d dVar8 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar8 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    dVar8.f1602e.setText(u0.g("curNode ", str, " is connected"));
                                                                                    Node node22 = statusSubscribeSampleActivity2.f1710e;
                                                                                    if (c3.b.a(str, node22 != null ? node22.id : null)) {
                                                                                        return;
                                                                                    }
                                                                                    statusSubscribeSampleActivity2.a();
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            default:
                                                                                int i142 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_WEARING.getType()) {
                                                                                    int wearingStatus = dataSubscribeResult.getWearingStatus();
                                                                                    if (wearingStatus == 1) {
                                                                                        c1.d dVar9 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar9 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView2 = dVar9.f1602e;
                                                                                        str2 = "wearing status changed to wearing on";
                                                                                    } else {
                                                                                        if (wearingStatus != 2) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar10 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar10 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView2 = dVar10.f1602e;
                                                                                        str2 = "wearing status changed to wearing out";
                                                                                    }
                                                                                    textView2.setText(str2);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                        }
                                                                    }
                                                                });
                                                                if (subscribe3 != null && (addOnSuccessListener3 = subscribe3.addOnSuccessListener(new g(statusSubscribeSampleActivity, 8))) != null) {
                                                                    addOnSuccessListener3.addOnFailureListener(new g(statusSubscribeSampleActivity, 9));
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                        case 2:
                                                            int i12 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node3 = statusSubscribeSampleActivity.f1710e;
                                                            if (node3 != null && (nodeApi4 = statusSubscribeSampleActivity.f1709d) != null) {
                                                                final int i13 = 0;
                                                                Task<Void> subscribe4 = nodeApi4.subscribe(node3.id, DataItem.ITEM_SLEEP, new OnDataChangedListener() { // from class: i1.i
                                                                    @Override // com.xiaomi.xms.wearable.node.OnDataChangedListener
                                                                    public final void onDataChanged(String str, DataItem dataItem, DataSubscribeResult dataSubscribeResult) {
                                                                        TextView textView2;
                                                                        String str2;
                                                                        TextView textView3;
                                                                        String str3;
                                                                        TextView textView4;
                                                                        String str4;
                                                                        int i102 = i13;
                                                                        StatusSubscribeSampleActivity statusSubscribeSampleActivity2 = statusSubscribeSampleActivity;
                                                                        switch (i102) {
                                                                            case 0:
                                                                                int i112 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_SLEEP.getType()) {
                                                                                    int sleepStatus = dataSubscribeResult.getSleepStatus();
                                                                                    if (sleepStatus == 1) {
                                                                                        c1.d dVar22 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar22 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView3 = dVar22.f1602e;
                                                                                        str3 = "sleep status changed to sleep in";
                                                                                    } else {
                                                                                        if (sleepStatus != 2) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar32 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar32 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView3 = dVar32.f1602e;
                                                                                        str3 = "charge status changed to sleep out";
                                                                                    }
                                                                                    textView3.setText(str3);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            case 1:
                                                                                int i122 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_CHARGING.getType()) {
                                                                                    int chargingStatus = dataSubscribeResult.getChargingStatus();
                                                                                    if (chargingStatus == 1) {
                                                                                        c1.d dVar42 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar42 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar42.f1602e;
                                                                                        str4 = "charge status changed to start";
                                                                                    } else if (chargingStatus == 2) {
                                                                                        c1.d dVar5 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar5 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar5.f1602e;
                                                                                        str4 = "charge status changed to quit";
                                                                                    } else {
                                                                                        if (chargingStatus != 3) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar6 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar6 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar6.f1602e;
                                                                                        str4 = "charge status changed to finish";
                                                                                    }
                                                                                    textView4.setText(str4);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            case 2:
                                                                                int i132 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "nodeId");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_CONNECTION.getType()) {
                                                                                    if (dataSubscribeResult.getConnectedStatus() != 1) {
                                                                                        c1.d dVar7 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar7 != null) {
                                                                                            dVar7.f1602e.setText(u0.g("curNode ", str, " is disconnected"));
                                                                                            return;
                                                                                        } else {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                    }
                                                                                    c1.d dVar8 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar8 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    dVar8.f1602e.setText(u0.g("curNode ", str, " is connected"));
                                                                                    Node node22 = statusSubscribeSampleActivity2.f1710e;
                                                                                    if (c3.b.a(str, node22 != null ? node22.id : null)) {
                                                                                        return;
                                                                                    }
                                                                                    statusSubscribeSampleActivity2.a();
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            default:
                                                                                int i142 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_WEARING.getType()) {
                                                                                    int wearingStatus = dataSubscribeResult.getWearingStatus();
                                                                                    if (wearingStatus == 1) {
                                                                                        c1.d dVar9 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar9 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView2 = dVar9.f1602e;
                                                                                        str2 = "wearing status changed to wearing on";
                                                                                    } else {
                                                                                        if (wearingStatus != 2) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar10 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar10 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView2 = dVar10.f1602e;
                                                                                        str2 = "wearing status changed to wearing out";
                                                                                    }
                                                                                    textView2.setText(str2);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                        }
                                                                    }
                                                                });
                                                                if (subscribe4 != null && (addOnSuccessListener4 = subscribe4.addOnSuccessListener(new g(statusSubscribeSampleActivity, 4))) != null) {
                                                                    addOnSuccessListener4.addOnFailureListener(new g(statusSubscribeSampleActivity, 5));
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                        case 3:
                                                            int i14 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node4 = statusSubscribeSampleActivity.f1710e;
                                                            if (node4 != null && (nodeApi5 = statusSubscribeSampleActivity.f1709d) != null && (subscribe2 = nodeApi5.subscribe(node4.id, DataItem.ITEM_WEARING, new OnDataChangedListener() { // from class: i1.i
                                                                @Override // com.xiaomi.xms.wearable.node.OnDataChangedListener
                                                                public final void onDataChanged(String str, DataItem dataItem, DataSubscribeResult dataSubscribeResult) {
                                                                    TextView textView2;
                                                                    String str2;
                                                                    TextView textView3;
                                                                    String str3;
                                                                    TextView textView4;
                                                                    String str4;
                                                                    int i102 = i72;
                                                                    StatusSubscribeSampleActivity statusSubscribeSampleActivity2 = statusSubscribeSampleActivity;
                                                                    switch (i102) {
                                                                        case 0:
                                                                            int i112 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_SLEEP.getType()) {
                                                                                int sleepStatus = dataSubscribeResult.getSleepStatus();
                                                                                if (sleepStatus == 1) {
                                                                                    c1.d dVar22 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar22 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView3 = dVar22.f1602e;
                                                                                    str3 = "sleep status changed to sleep in";
                                                                                } else {
                                                                                    if (sleepStatus != 2) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar32 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar32 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView3 = dVar32.f1602e;
                                                                                    str3 = "charge status changed to sleep out";
                                                                                }
                                                                                textView3.setText(str3);
                                                                                return;
                                                                            }
                                                                            return;
                                                                        case 1:
                                                                            int i122 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_CHARGING.getType()) {
                                                                                int chargingStatus = dataSubscribeResult.getChargingStatus();
                                                                                if (chargingStatus == 1) {
                                                                                    c1.d dVar42 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar42 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar42.f1602e;
                                                                                    str4 = "charge status changed to start";
                                                                                } else if (chargingStatus == 2) {
                                                                                    c1.d dVar5 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar5 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar5.f1602e;
                                                                                    str4 = "charge status changed to quit";
                                                                                } else {
                                                                                    if (chargingStatus != 3) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar6 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar6 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar6.f1602e;
                                                                                    str4 = "charge status changed to finish";
                                                                                }
                                                                                textView4.setText(str4);
                                                                                return;
                                                                            }
                                                                            return;
                                                                        case 2:
                                                                            int i132 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "nodeId");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_CONNECTION.getType()) {
                                                                                if (dataSubscribeResult.getConnectedStatus() != 1) {
                                                                                    c1.d dVar7 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar7 != null) {
                                                                                        dVar7.f1602e.setText(u0.g("curNode ", str, " is disconnected"));
                                                                                        return;
                                                                                    } else {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                }
                                                                                c1.d dVar8 = statusSubscribeSampleActivity2.c;
                                                                                if (dVar8 == null) {
                                                                                    c3.b.h("binding");
                                                                                    throw null;
                                                                                }
                                                                                dVar8.f1602e.setText(u0.g("curNode ", str, " is connected"));
                                                                                Node node22 = statusSubscribeSampleActivity2.f1710e;
                                                                                if (c3.b.a(str, node22 != null ? node22.id : null)) {
                                                                                    return;
                                                                                }
                                                                                statusSubscribeSampleActivity2.a();
                                                                                return;
                                                                            }
                                                                            return;
                                                                        default:
                                                                            int i142 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_WEARING.getType()) {
                                                                                int wearingStatus = dataSubscribeResult.getWearingStatus();
                                                                                if (wearingStatus == 1) {
                                                                                    c1.d dVar9 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar9 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView2 = dVar9.f1602e;
                                                                                    str2 = "wearing status changed to wearing on";
                                                                                } else {
                                                                                    if (wearingStatus != 2) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar10 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar10 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView2 = dVar10.f1602e;
                                                                                    str2 = "wearing status changed to wearing out";
                                                                                }
                                                                                textView2.setText(str2);
                                                                                return;
                                                                            }
                                                                            return;
                                                                    }
                                                                }
                                                            })) != null && (addOnSuccessListener5 = subscribe2.addOnSuccessListener(new g(statusSubscribeSampleActivity, 12))) != null) {
                                                                addOnSuccessListener5.addOnFailureListener(new g(statusSubscribeSampleActivity, 13));
                                                                break;
                                                            }
                                                            break;
                                                        case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                                                            int i15 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node5 = statusSubscribeSampleActivity.f1710e;
                                                            if (node5 != null && (nodeApi6 = statusSubscribeSampleActivity.f1709d) != null && (unsubscribe2 = nodeApi6.unsubscribe(node5.id, DataItem.ITEM_CONNECTION)) != null && (addOnSuccessListener6 = unsubscribe2.addOnSuccessListener(new g(statusSubscribeSampleActivity, 6))) != null) {
                                                                addOnSuccessListener6.addOnFailureListener(new g(statusSubscribeSampleActivity, 7));
                                                                break;
                                                            }
                                                            break;
                                                        case 5:
                                                            int i16 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node6 = statusSubscribeSampleActivity.f1710e;
                                                            if (node6 != null && (nodeApi7 = statusSubscribeSampleActivity.f1709d) != null && (unsubscribe3 = nodeApi7.unsubscribe(node6.id, DataItem.ITEM_CHARGING)) != null && (addOnSuccessListener7 = unsubscribe3.addOnSuccessListener(new g(statusSubscribeSampleActivity, 16))) != null) {
                                                                addOnSuccessListener7.addOnFailureListener(new g(statusSubscribeSampleActivity, 17));
                                                                break;
                                                            }
                                                            break;
                                                        case 6:
                                                            int i17 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node7 = statusSubscribeSampleActivity.f1710e;
                                                            if (node7 != null && (nodeApi8 = statusSubscribeSampleActivity.f1709d) != null && (unsubscribe4 = nodeApi8.unsubscribe(node7.id, DataItem.ITEM_SLEEP)) != null && (addOnSuccessListener8 = unsubscribe4.addOnSuccessListener(new g(statusSubscribeSampleActivity, 14))) != null) {
                                                                addOnSuccessListener8.addOnFailureListener(new g(statusSubscribeSampleActivity, 15));
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            int i18 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node8 = statusSubscribeSampleActivity.f1710e;
                                                            if (node8 != null && (nodeApi = statusSubscribeSampleActivity.f1709d) != null && (unsubscribe = nodeApi.unsubscribe(node8.id, DataItem.ITEM_WEARING)) != null && (addOnSuccessListener = unsubscribe.addOnSuccessListener(new g(statusSubscribeSampleActivity, 2))) != null) {
                                                                addOnSuccessListener.addOnFailureListener(new g(statusSubscribeSampleActivity, 3));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            d dVar5 = this.c;
                                            if (dVar5 == null) {
                                                b.h("binding");
                                                throw null;
                                            }
                                            final int i9 = 4;
                                            dVar5.g.setOnClickListener(new View.OnClickListener(this) { // from class: i1.h

                                                /* renamed from: d, reason: collision with root package name */
                                                public final /* synthetic */ StatusSubscribeSampleActivity f2680d;

                                                {
                                                    this.f2680d = this;
                                                }

                                                @Override // android.view.View.OnClickListener
                                                public final void onClick(View view) {
                                                    NodeApi nodeApi;
                                                    Task<Void> unsubscribe;
                                                    Task<Void> addOnSuccessListener;
                                                    NodeApi nodeApi2;
                                                    Task<Void> subscribe;
                                                    Task<Void> addOnSuccessListener2;
                                                    NodeApi nodeApi3;
                                                    Task<Void> addOnSuccessListener3;
                                                    NodeApi nodeApi4;
                                                    Task<Void> addOnSuccessListener4;
                                                    NodeApi nodeApi5;
                                                    Task<Void> subscribe2;
                                                    Task<Void> addOnSuccessListener5;
                                                    NodeApi nodeApi6;
                                                    Task<Void> unsubscribe2;
                                                    Task<Void> addOnSuccessListener6;
                                                    NodeApi nodeApi7;
                                                    Task<Void> unsubscribe3;
                                                    Task<Void> addOnSuccessListener7;
                                                    NodeApi nodeApi8;
                                                    Task<Void> unsubscribe4;
                                                    Task<Void> addOnSuccessListener8;
                                                    int i62 = i9;
                                                    final int i72 = 3;
                                                    final int i82 = 2;
                                                    final StatusSubscribeSampleActivity statusSubscribeSampleActivity = this.f2680d;
                                                    switch (i62) {
                                                        case 0:
                                                            int i92 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node = statusSubscribeSampleActivity.f1710e;
                                                            if (node != null && (nodeApi2 = statusSubscribeSampleActivity.f1709d) != null && (subscribe = nodeApi2.subscribe(node.id, DataItem.ITEM_CONNECTION, new OnDataChangedListener() { // from class: i1.i
                                                                @Override // com.xiaomi.xms.wearable.node.OnDataChangedListener
                                                                public final void onDataChanged(String str, DataItem dataItem, DataSubscribeResult dataSubscribeResult) {
                                                                    TextView textView2;
                                                                    String str2;
                                                                    TextView textView3;
                                                                    String str3;
                                                                    TextView textView4;
                                                                    String str4;
                                                                    int i102 = i82;
                                                                    StatusSubscribeSampleActivity statusSubscribeSampleActivity2 = statusSubscribeSampleActivity;
                                                                    switch (i102) {
                                                                        case 0:
                                                                            int i112 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_SLEEP.getType()) {
                                                                                int sleepStatus = dataSubscribeResult.getSleepStatus();
                                                                                if (sleepStatus == 1) {
                                                                                    c1.d dVar22 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar22 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView3 = dVar22.f1602e;
                                                                                    str3 = "sleep status changed to sleep in";
                                                                                } else {
                                                                                    if (sleepStatus != 2) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar32 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar32 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView3 = dVar32.f1602e;
                                                                                    str3 = "charge status changed to sleep out";
                                                                                }
                                                                                textView3.setText(str3);
                                                                                return;
                                                                            }
                                                                            return;
                                                                        case 1:
                                                                            int i122 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_CHARGING.getType()) {
                                                                                int chargingStatus = dataSubscribeResult.getChargingStatus();
                                                                                if (chargingStatus == 1) {
                                                                                    c1.d dVar42 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar42 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar42.f1602e;
                                                                                    str4 = "charge status changed to start";
                                                                                } else if (chargingStatus == 2) {
                                                                                    c1.d dVar52 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar52 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar52.f1602e;
                                                                                    str4 = "charge status changed to quit";
                                                                                } else {
                                                                                    if (chargingStatus != 3) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar6 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar6 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar6.f1602e;
                                                                                    str4 = "charge status changed to finish";
                                                                                }
                                                                                textView4.setText(str4);
                                                                                return;
                                                                            }
                                                                            return;
                                                                        case 2:
                                                                            int i132 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "nodeId");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_CONNECTION.getType()) {
                                                                                if (dataSubscribeResult.getConnectedStatus() != 1) {
                                                                                    c1.d dVar7 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar7 != null) {
                                                                                        dVar7.f1602e.setText(u0.g("curNode ", str, " is disconnected"));
                                                                                        return;
                                                                                    } else {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                }
                                                                                c1.d dVar8 = statusSubscribeSampleActivity2.c;
                                                                                if (dVar8 == null) {
                                                                                    c3.b.h("binding");
                                                                                    throw null;
                                                                                }
                                                                                dVar8.f1602e.setText(u0.g("curNode ", str, " is connected"));
                                                                                Node node22 = statusSubscribeSampleActivity2.f1710e;
                                                                                if (c3.b.a(str, node22 != null ? node22.id : null)) {
                                                                                    return;
                                                                                }
                                                                                statusSubscribeSampleActivity2.a();
                                                                                return;
                                                                            }
                                                                            return;
                                                                        default:
                                                                            int i142 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_WEARING.getType()) {
                                                                                int wearingStatus = dataSubscribeResult.getWearingStatus();
                                                                                if (wearingStatus == 1) {
                                                                                    c1.d dVar9 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar9 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView2 = dVar9.f1602e;
                                                                                    str2 = "wearing status changed to wearing on";
                                                                                } else {
                                                                                    if (wearingStatus != 2) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar10 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar10 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView2 = dVar10.f1602e;
                                                                                    str2 = "wearing status changed to wearing out";
                                                                                }
                                                                                textView2.setText(str2);
                                                                                return;
                                                                            }
                                                                            return;
                                                                    }
                                                                }
                                                            })) != null && (addOnSuccessListener2 = subscribe.addOnSuccessListener(new g(statusSubscribeSampleActivity, 10))) != null) {
                                                                addOnSuccessListener2.addOnFailureListener(new g(statusSubscribeSampleActivity, 11));
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            int i10 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node2 = statusSubscribeSampleActivity.f1710e;
                                                            if (node2 != null && (nodeApi3 = statusSubscribeSampleActivity.f1709d) != null) {
                                                                final int i11 = 1;
                                                                Task<Void> subscribe3 = nodeApi3.subscribe(node2.id, DataItem.ITEM_CHARGING, new OnDataChangedListener() { // from class: i1.i
                                                                    @Override // com.xiaomi.xms.wearable.node.OnDataChangedListener
                                                                    public final void onDataChanged(String str, DataItem dataItem, DataSubscribeResult dataSubscribeResult) {
                                                                        TextView textView2;
                                                                        String str2;
                                                                        TextView textView3;
                                                                        String str3;
                                                                        TextView textView4;
                                                                        String str4;
                                                                        int i102 = i11;
                                                                        StatusSubscribeSampleActivity statusSubscribeSampleActivity2 = statusSubscribeSampleActivity;
                                                                        switch (i102) {
                                                                            case 0:
                                                                                int i112 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_SLEEP.getType()) {
                                                                                    int sleepStatus = dataSubscribeResult.getSleepStatus();
                                                                                    if (sleepStatus == 1) {
                                                                                        c1.d dVar22 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar22 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView3 = dVar22.f1602e;
                                                                                        str3 = "sleep status changed to sleep in";
                                                                                    } else {
                                                                                        if (sleepStatus != 2) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar32 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar32 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView3 = dVar32.f1602e;
                                                                                        str3 = "charge status changed to sleep out";
                                                                                    }
                                                                                    textView3.setText(str3);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            case 1:
                                                                                int i122 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_CHARGING.getType()) {
                                                                                    int chargingStatus = dataSubscribeResult.getChargingStatus();
                                                                                    if (chargingStatus == 1) {
                                                                                        c1.d dVar42 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar42 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar42.f1602e;
                                                                                        str4 = "charge status changed to start";
                                                                                    } else if (chargingStatus == 2) {
                                                                                        c1.d dVar52 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar52 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar52.f1602e;
                                                                                        str4 = "charge status changed to quit";
                                                                                    } else {
                                                                                        if (chargingStatus != 3) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar6 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar6 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar6.f1602e;
                                                                                        str4 = "charge status changed to finish";
                                                                                    }
                                                                                    textView4.setText(str4);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            case 2:
                                                                                int i132 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "nodeId");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_CONNECTION.getType()) {
                                                                                    if (dataSubscribeResult.getConnectedStatus() != 1) {
                                                                                        c1.d dVar7 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar7 != null) {
                                                                                            dVar7.f1602e.setText(u0.g("curNode ", str, " is disconnected"));
                                                                                            return;
                                                                                        } else {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                    }
                                                                                    c1.d dVar8 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar8 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    dVar8.f1602e.setText(u0.g("curNode ", str, " is connected"));
                                                                                    Node node22 = statusSubscribeSampleActivity2.f1710e;
                                                                                    if (c3.b.a(str, node22 != null ? node22.id : null)) {
                                                                                        return;
                                                                                    }
                                                                                    statusSubscribeSampleActivity2.a();
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            default:
                                                                                int i142 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_WEARING.getType()) {
                                                                                    int wearingStatus = dataSubscribeResult.getWearingStatus();
                                                                                    if (wearingStatus == 1) {
                                                                                        c1.d dVar9 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar9 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView2 = dVar9.f1602e;
                                                                                        str2 = "wearing status changed to wearing on";
                                                                                    } else {
                                                                                        if (wearingStatus != 2) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar10 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar10 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView2 = dVar10.f1602e;
                                                                                        str2 = "wearing status changed to wearing out";
                                                                                    }
                                                                                    textView2.setText(str2);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                        }
                                                                    }
                                                                });
                                                                if (subscribe3 != null && (addOnSuccessListener3 = subscribe3.addOnSuccessListener(new g(statusSubscribeSampleActivity, 8))) != null) {
                                                                    addOnSuccessListener3.addOnFailureListener(new g(statusSubscribeSampleActivity, 9));
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                        case 2:
                                                            int i12 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node3 = statusSubscribeSampleActivity.f1710e;
                                                            if (node3 != null && (nodeApi4 = statusSubscribeSampleActivity.f1709d) != null) {
                                                                final int i13 = 0;
                                                                Task<Void> subscribe4 = nodeApi4.subscribe(node3.id, DataItem.ITEM_SLEEP, new OnDataChangedListener() { // from class: i1.i
                                                                    @Override // com.xiaomi.xms.wearable.node.OnDataChangedListener
                                                                    public final void onDataChanged(String str, DataItem dataItem, DataSubscribeResult dataSubscribeResult) {
                                                                        TextView textView2;
                                                                        String str2;
                                                                        TextView textView3;
                                                                        String str3;
                                                                        TextView textView4;
                                                                        String str4;
                                                                        int i102 = i13;
                                                                        StatusSubscribeSampleActivity statusSubscribeSampleActivity2 = statusSubscribeSampleActivity;
                                                                        switch (i102) {
                                                                            case 0:
                                                                                int i112 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_SLEEP.getType()) {
                                                                                    int sleepStatus = dataSubscribeResult.getSleepStatus();
                                                                                    if (sleepStatus == 1) {
                                                                                        c1.d dVar22 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar22 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView3 = dVar22.f1602e;
                                                                                        str3 = "sleep status changed to sleep in";
                                                                                    } else {
                                                                                        if (sleepStatus != 2) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar32 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar32 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView3 = dVar32.f1602e;
                                                                                        str3 = "charge status changed to sleep out";
                                                                                    }
                                                                                    textView3.setText(str3);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            case 1:
                                                                                int i122 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_CHARGING.getType()) {
                                                                                    int chargingStatus = dataSubscribeResult.getChargingStatus();
                                                                                    if (chargingStatus == 1) {
                                                                                        c1.d dVar42 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar42 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar42.f1602e;
                                                                                        str4 = "charge status changed to start";
                                                                                    } else if (chargingStatus == 2) {
                                                                                        c1.d dVar52 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar52 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar52.f1602e;
                                                                                        str4 = "charge status changed to quit";
                                                                                    } else {
                                                                                        if (chargingStatus != 3) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar6 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar6 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar6.f1602e;
                                                                                        str4 = "charge status changed to finish";
                                                                                    }
                                                                                    textView4.setText(str4);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            case 2:
                                                                                int i132 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "nodeId");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_CONNECTION.getType()) {
                                                                                    if (dataSubscribeResult.getConnectedStatus() != 1) {
                                                                                        c1.d dVar7 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar7 != null) {
                                                                                            dVar7.f1602e.setText(u0.g("curNode ", str, " is disconnected"));
                                                                                            return;
                                                                                        } else {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                    }
                                                                                    c1.d dVar8 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar8 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    dVar8.f1602e.setText(u0.g("curNode ", str, " is connected"));
                                                                                    Node node22 = statusSubscribeSampleActivity2.f1710e;
                                                                                    if (c3.b.a(str, node22 != null ? node22.id : null)) {
                                                                                        return;
                                                                                    }
                                                                                    statusSubscribeSampleActivity2.a();
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            default:
                                                                                int i142 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_WEARING.getType()) {
                                                                                    int wearingStatus = dataSubscribeResult.getWearingStatus();
                                                                                    if (wearingStatus == 1) {
                                                                                        c1.d dVar9 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar9 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView2 = dVar9.f1602e;
                                                                                        str2 = "wearing status changed to wearing on";
                                                                                    } else {
                                                                                        if (wearingStatus != 2) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar10 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar10 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView2 = dVar10.f1602e;
                                                                                        str2 = "wearing status changed to wearing out";
                                                                                    }
                                                                                    textView2.setText(str2);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                        }
                                                                    }
                                                                });
                                                                if (subscribe4 != null && (addOnSuccessListener4 = subscribe4.addOnSuccessListener(new g(statusSubscribeSampleActivity, 4))) != null) {
                                                                    addOnSuccessListener4.addOnFailureListener(new g(statusSubscribeSampleActivity, 5));
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                        case 3:
                                                            int i14 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node4 = statusSubscribeSampleActivity.f1710e;
                                                            if (node4 != null && (nodeApi5 = statusSubscribeSampleActivity.f1709d) != null && (subscribe2 = nodeApi5.subscribe(node4.id, DataItem.ITEM_WEARING, new OnDataChangedListener() { // from class: i1.i
                                                                @Override // com.xiaomi.xms.wearable.node.OnDataChangedListener
                                                                public final void onDataChanged(String str, DataItem dataItem, DataSubscribeResult dataSubscribeResult) {
                                                                    TextView textView2;
                                                                    String str2;
                                                                    TextView textView3;
                                                                    String str3;
                                                                    TextView textView4;
                                                                    String str4;
                                                                    int i102 = i72;
                                                                    StatusSubscribeSampleActivity statusSubscribeSampleActivity2 = statusSubscribeSampleActivity;
                                                                    switch (i102) {
                                                                        case 0:
                                                                            int i112 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_SLEEP.getType()) {
                                                                                int sleepStatus = dataSubscribeResult.getSleepStatus();
                                                                                if (sleepStatus == 1) {
                                                                                    c1.d dVar22 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar22 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView3 = dVar22.f1602e;
                                                                                    str3 = "sleep status changed to sleep in";
                                                                                } else {
                                                                                    if (sleepStatus != 2) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar32 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar32 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView3 = dVar32.f1602e;
                                                                                    str3 = "charge status changed to sleep out";
                                                                                }
                                                                                textView3.setText(str3);
                                                                                return;
                                                                            }
                                                                            return;
                                                                        case 1:
                                                                            int i122 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_CHARGING.getType()) {
                                                                                int chargingStatus = dataSubscribeResult.getChargingStatus();
                                                                                if (chargingStatus == 1) {
                                                                                    c1.d dVar42 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar42 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar42.f1602e;
                                                                                    str4 = "charge status changed to start";
                                                                                } else if (chargingStatus == 2) {
                                                                                    c1.d dVar52 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar52 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar52.f1602e;
                                                                                    str4 = "charge status changed to quit";
                                                                                } else {
                                                                                    if (chargingStatus != 3) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar6 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar6 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar6.f1602e;
                                                                                    str4 = "charge status changed to finish";
                                                                                }
                                                                                textView4.setText(str4);
                                                                                return;
                                                                            }
                                                                            return;
                                                                        case 2:
                                                                            int i132 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "nodeId");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_CONNECTION.getType()) {
                                                                                if (dataSubscribeResult.getConnectedStatus() != 1) {
                                                                                    c1.d dVar7 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar7 != null) {
                                                                                        dVar7.f1602e.setText(u0.g("curNode ", str, " is disconnected"));
                                                                                        return;
                                                                                    } else {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                }
                                                                                c1.d dVar8 = statusSubscribeSampleActivity2.c;
                                                                                if (dVar8 == null) {
                                                                                    c3.b.h("binding");
                                                                                    throw null;
                                                                                }
                                                                                dVar8.f1602e.setText(u0.g("curNode ", str, " is connected"));
                                                                                Node node22 = statusSubscribeSampleActivity2.f1710e;
                                                                                if (c3.b.a(str, node22 != null ? node22.id : null)) {
                                                                                    return;
                                                                                }
                                                                                statusSubscribeSampleActivity2.a();
                                                                                return;
                                                                            }
                                                                            return;
                                                                        default:
                                                                            int i142 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_WEARING.getType()) {
                                                                                int wearingStatus = dataSubscribeResult.getWearingStatus();
                                                                                if (wearingStatus == 1) {
                                                                                    c1.d dVar9 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar9 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView2 = dVar9.f1602e;
                                                                                    str2 = "wearing status changed to wearing on";
                                                                                } else {
                                                                                    if (wearingStatus != 2) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar10 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar10 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView2 = dVar10.f1602e;
                                                                                    str2 = "wearing status changed to wearing out";
                                                                                }
                                                                                textView2.setText(str2);
                                                                                return;
                                                                            }
                                                                            return;
                                                                    }
                                                                }
                                                            })) != null && (addOnSuccessListener5 = subscribe2.addOnSuccessListener(new g(statusSubscribeSampleActivity, 12))) != null) {
                                                                addOnSuccessListener5.addOnFailureListener(new g(statusSubscribeSampleActivity, 13));
                                                                break;
                                                            }
                                                            break;
                                                        case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                                                            int i15 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node5 = statusSubscribeSampleActivity.f1710e;
                                                            if (node5 != null && (nodeApi6 = statusSubscribeSampleActivity.f1709d) != null && (unsubscribe2 = nodeApi6.unsubscribe(node5.id, DataItem.ITEM_CONNECTION)) != null && (addOnSuccessListener6 = unsubscribe2.addOnSuccessListener(new g(statusSubscribeSampleActivity, 6))) != null) {
                                                                addOnSuccessListener6.addOnFailureListener(new g(statusSubscribeSampleActivity, 7));
                                                                break;
                                                            }
                                                            break;
                                                        case 5:
                                                            int i16 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node6 = statusSubscribeSampleActivity.f1710e;
                                                            if (node6 != null && (nodeApi7 = statusSubscribeSampleActivity.f1709d) != null && (unsubscribe3 = nodeApi7.unsubscribe(node6.id, DataItem.ITEM_CHARGING)) != null && (addOnSuccessListener7 = unsubscribe3.addOnSuccessListener(new g(statusSubscribeSampleActivity, 16))) != null) {
                                                                addOnSuccessListener7.addOnFailureListener(new g(statusSubscribeSampleActivity, 17));
                                                                break;
                                                            }
                                                            break;
                                                        case 6:
                                                            int i17 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node7 = statusSubscribeSampleActivity.f1710e;
                                                            if (node7 != null && (nodeApi8 = statusSubscribeSampleActivity.f1709d) != null && (unsubscribe4 = nodeApi8.unsubscribe(node7.id, DataItem.ITEM_SLEEP)) != null && (addOnSuccessListener8 = unsubscribe4.addOnSuccessListener(new g(statusSubscribeSampleActivity, 14))) != null) {
                                                                addOnSuccessListener8.addOnFailureListener(new g(statusSubscribeSampleActivity, 15));
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            int i18 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node8 = statusSubscribeSampleActivity.f1710e;
                                                            if (node8 != null && (nodeApi = statusSubscribeSampleActivity.f1709d) != null && (unsubscribe = nodeApi.unsubscribe(node8.id, DataItem.ITEM_WEARING)) != null && (addOnSuccessListener = unsubscribe.addOnSuccessListener(new g(statusSubscribeSampleActivity, 2))) != null) {
                                                                addOnSuccessListener.addOnFailureListener(new g(statusSubscribeSampleActivity, 3));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            d dVar6 = this.c;
                                            if (dVar6 == null) {
                                                b.h("binding");
                                                throw null;
                                            }
                                            final int i10 = 5;
                                            dVar6.f1603f.setOnClickListener(new View.OnClickListener(this) { // from class: i1.h

                                                /* renamed from: d, reason: collision with root package name */
                                                public final /* synthetic */ StatusSubscribeSampleActivity f2680d;

                                                {
                                                    this.f2680d = this;
                                                }

                                                @Override // android.view.View.OnClickListener
                                                public final void onClick(View view) {
                                                    NodeApi nodeApi;
                                                    Task<Void> unsubscribe;
                                                    Task<Void> addOnSuccessListener;
                                                    NodeApi nodeApi2;
                                                    Task<Void> subscribe;
                                                    Task<Void> addOnSuccessListener2;
                                                    NodeApi nodeApi3;
                                                    Task<Void> addOnSuccessListener3;
                                                    NodeApi nodeApi4;
                                                    Task<Void> addOnSuccessListener4;
                                                    NodeApi nodeApi5;
                                                    Task<Void> subscribe2;
                                                    Task<Void> addOnSuccessListener5;
                                                    NodeApi nodeApi6;
                                                    Task<Void> unsubscribe2;
                                                    Task<Void> addOnSuccessListener6;
                                                    NodeApi nodeApi7;
                                                    Task<Void> unsubscribe3;
                                                    Task<Void> addOnSuccessListener7;
                                                    NodeApi nodeApi8;
                                                    Task<Void> unsubscribe4;
                                                    Task<Void> addOnSuccessListener8;
                                                    int i62 = i10;
                                                    final int i72 = 3;
                                                    final int i82 = 2;
                                                    final StatusSubscribeSampleActivity statusSubscribeSampleActivity = this.f2680d;
                                                    switch (i62) {
                                                        case 0:
                                                            int i92 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node = statusSubscribeSampleActivity.f1710e;
                                                            if (node != null && (nodeApi2 = statusSubscribeSampleActivity.f1709d) != null && (subscribe = nodeApi2.subscribe(node.id, DataItem.ITEM_CONNECTION, new OnDataChangedListener() { // from class: i1.i
                                                                @Override // com.xiaomi.xms.wearable.node.OnDataChangedListener
                                                                public final void onDataChanged(String str, DataItem dataItem, DataSubscribeResult dataSubscribeResult) {
                                                                    TextView textView2;
                                                                    String str2;
                                                                    TextView textView3;
                                                                    String str3;
                                                                    TextView textView4;
                                                                    String str4;
                                                                    int i102 = i82;
                                                                    StatusSubscribeSampleActivity statusSubscribeSampleActivity2 = statusSubscribeSampleActivity;
                                                                    switch (i102) {
                                                                        case 0:
                                                                            int i112 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_SLEEP.getType()) {
                                                                                int sleepStatus = dataSubscribeResult.getSleepStatus();
                                                                                if (sleepStatus == 1) {
                                                                                    c1.d dVar22 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar22 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView3 = dVar22.f1602e;
                                                                                    str3 = "sleep status changed to sleep in";
                                                                                } else {
                                                                                    if (sleepStatus != 2) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar32 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar32 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView3 = dVar32.f1602e;
                                                                                    str3 = "charge status changed to sleep out";
                                                                                }
                                                                                textView3.setText(str3);
                                                                                return;
                                                                            }
                                                                            return;
                                                                        case 1:
                                                                            int i122 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_CHARGING.getType()) {
                                                                                int chargingStatus = dataSubscribeResult.getChargingStatus();
                                                                                if (chargingStatus == 1) {
                                                                                    c1.d dVar42 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar42 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar42.f1602e;
                                                                                    str4 = "charge status changed to start";
                                                                                } else if (chargingStatus == 2) {
                                                                                    c1.d dVar52 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar52 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar52.f1602e;
                                                                                    str4 = "charge status changed to quit";
                                                                                } else {
                                                                                    if (chargingStatus != 3) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar62 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar62 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar62.f1602e;
                                                                                    str4 = "charge status changed to finish";
                                                                                }
                                                                                textView4.setText(str4);
                                                                                return;
                                                                            }
                                                                            return;
                                                                        case 2:
                                                                            int i132 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "nodeId");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_CONNECTION.getType()) {
                                                                                if (dataSubscribeResult.getConnectedStatus() != 1) {
                                                                                    c1.d dVar7 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar7 != null) {
                                                                                        dVar7.f1602e.setText(u0.g("curNode ", str, " is disconnected"));
                                                                                        return;
                                                                                    } else {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                }
                                                                                c1.d dVar8 = statusSubscribeSampleActivity2.c;
                                                                                if (dVar8 == null) {
                                                                                    c3.b.h("binding");
                                                                                    throw null;
                                                                                }
                                                                                dVar8.f1602e.setText(u0.g("curNode ", str, " is connected"));
                                                                                Node node22 = statusSubscribeSampleActivity2.f1710e;
                                                                                if (c3.b.a(str, node22 != null ? node22.id : null)) {
                                                                                    return;
                                                                                }
                                                                                statusSubscribeSampleActivity2.a();
                                                                                return;
                                                                            }
                                                                            return;
                                                                        default:
                                                                            int i142 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_WEARING.getType()) {
                                                                                int wearingStatus = dataSubscribeResult.getWearingStatus();
                                                                                if (wearingStatus == 1) {
                                                                                    c1.d dVar9 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar9 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView2 = dVar9.f1602e;
                                                                                    str2 = "wearing status changed to wearing on";
                                                                                } else {
                                                                                    if (wearingStatus != 2) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar10 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar10 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView2 = dVar10.f1602e;
                                                                                    str2 = "wearing status changed to wearing out";
                                                                                }
                                                                                textView2.setText(str2);
                                                                                return;
                                                                            }
                                                                            return;
                                                                    }
                                                                }
                                                            })) != null && (addOnSuccessListener2 = subscribe.addOnSuccessListener(new g(statusSubscribeSampleActivity, 10))) != null) {
                                                                addOnSuccessListener2.addOnFailureListener(new g(statusSubscribeSampleActivity, 11));
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            int i102 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node2 = statusSubscribeSampleActivity.f1710e;
                                                            if (node2 != null && (nodeApi3 = statusSubscribeSampleActivity.f1709d) != null) {
                                                                final int i11 = 1;
                                                                Task<Void> subscribe3 = nodeApi3.subscribe(node2.id, DataItem.ITEM_CHARGING, new OnDataChangedListener() { // from class: i1.i
                                                                    @Override // com.xiaomi.xms.wearable.node.OnDataChangedListener
                                                                    public final void onDataChanged(String str, DataItem dataItem, DataSubscribeResult dataSubscribeResult) {
                                                                        TextView textView2;
                                                                        String str2;
                                                                        TextView textView3;
                                                                        String str3;
                                                                        TextView textView4;
                                                                        String str4;
                                                                        int i1022 = i11;
                                                                        StatusSubscribeSampleActivity statusSubscribeSampleActivity2 = statusSubscribeSampleActivity;
                                                                        switch (i1022) {
                                                                            case 0:
                                                                                int i112 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_SLEEP.getType()) {
                                                                                    int sleepStatus = dataSubscribeResult.getSleepStatus();
                                                                                    if (sleepStatus == 1) {
                                                                                        c1.d dVar22 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar22 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView3 = dVar22.f1602e;
                                                                                        str3 = "sleep status changed to sleep in";
                                                                                    } else {
                                                                                        if (sleepStatus != 2) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar32 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar32 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView3 = dVar32.f1602e;
                                                                                        str3 = "charge status changed to sleep out";
                                                                                    }
                                                                                    textView3.setText(str3);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            case 1:
                                                                                int i122 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_CHARGING.getType()) {
                                                                                    int chargingStatus = dataSubscribeResult.getChargingStatus();
                                                                                    if (chargingStatus == 1) {
                                                                                        c1.d dVar42 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar42 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar42.f1602e;
                                                                                        str4 = "charge status changed to start";
                                                                                    } else if (chargingStatus == 2) {
                                                                                        c1.d dVar52 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar52 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar52.f1602e;
                                                                                        str4 = "charge status changed to quit";
                                                                                    } else {
                                                                                        if (chargingStatus != 3) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar62 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar62 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar62.f1602e;
                                                                                        str4 = "charge status changed to finish";
                                                                                    }
                                                                                    textView4.setText(str4);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            case 2:
                                                                                int i132 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "nodeId");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_CONNECTION.getType()) {
                                                                                    if (dataSubscribeResult.getConnectedStatus() != 1) {
                                                                                        c1.d dVar7 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar7 != null) {
                                                                                            dVar7.f1602e.setText(u0.g("curNode ", str, " is disconnected"));
                                                                                            return;
                                                                                        } else {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                    }
                                                                                    c1.d dVar8 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar8 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    dVar8.f1602e.setText(u0.g("curNode ", str, " is connected"));
                                                                                    Node node22 = statusSubscribeSampleActivity2.f1710e;
                                                                                    if (c3.b.a(str, node22 != null ? node22.id : null)) {
                                                                                        return;
                                                                                    }
                                                                                    statusSubscribeSampleActivity2.a();
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            default:
                                                                                int i142 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_WEARING.getType()) {
                                                                                    int wearingStatus = dataSubscribeResult.getWearingStatus();
                                                                                    if (wearingStatus == 1) {
                                                                                        c1.d dVar9 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar9 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView2 = dVar9.f1602e;
                                                                                        str2 = "wearing status changed to wearing on";
                                                                                    } else {
                                                                                        if (wearingStatus != 2) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar10 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar10 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView2 = dVar10.f1602e;
                                                                                        str2 = "wearing status changed to wearing out";
                                                                                    }
                                                                                    textView2.setText(str2);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                        }
                                                                    }
                                                                });
                                                                if (subscribe3 != null && (addOnSuccessListener3 = subscribe3.addOnSuccessListener(new g(statusSubscribeSampleActivity, 8))) != null) {
                                                                    addOnSuccessListener3.addOnFailureListener(new g(statusSubscribeSampleActivity, 9));
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                        case 2:
                                                            int i12 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node3 = statusSubscribeSampleActivity.f1710e;
                                                            if (node3 != null && (nodeApi4 = statusSubscribeSampleActivity.f1709d) != null) {
                                                                final int i13 = 0;
                                                                Task<Void> subscribe4 = nodeApi4.subscribe(node3.id, DataItem.ITEM_SLEEP, new OnDataChangedListener() { // from class: i1.i
                                                                    @Override // com.xiaomi.xms.wearable.node.OnDataChangedListener
                                                                    public final void onDataChanged(String str, DataItem dataItem, DataSubscribeResult dataSubscribeResult) {
                                                                        TextView textView2;
                                                                        String str2;
                                                                        TextView textView3;
                                                                        String str3;
                                                                        TextView textView4;
                                                                        String str4;
                                                                        int i1022 = i13;
                                                                        StatusSubscribeSampleActivity statusSubscribeSampleActivity2 = statusSubscribeSampleActivity;
                                                                        switch (i1022) {
                                                                            case 0:
                                                                                int i112 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_SLEEP.getType()) {
                                                                                    int sleepStatus = dataSubscribeResult.getSleepStatus();
                                                                                    if (sleepStatus == 1) {
                                                                                        c1.d dVar22 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar22 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView3 = dVar22.f1602e;
                                                                                        str3 = "sleep status changed to sleep in";
                                                                                    } else {
                                                                                        if (sleepStatus != 2) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar32 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar32 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView3 = dVar32.f1602e;
                                                                                        str3 = "charge status changed to sleep out";
                                                                                    }
                                                                                    textView3.setText(str3);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            case 1:
                                                                                int i122 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_CHARGING.getType()) {
                                                                                    int chargingStatus = dataSubscribeResult.getChargingStatus();
                                                                                    if (chargingStatus == 1) {
                                                                                        c1.d dVar42 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar42 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar42.f1602e;
                                                                                        str4 = "charge status changed to start";
                                                                                    } else if (chargingStatus == 2) {
                                                                                        c1.d dVar52 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar52 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar52.f1602e;
                                                                                        str4 = "charge status changed to quit";
                                                                                    } else {
                                                                                        if (chargingStatus != 3) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar62 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar62 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar62.f1602e;
                                                                                        str4 = "charge status changed to finish";
                                                                                    }
                                                                                    textView4.setText(str4);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            case 2:
                                                                                int i132 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "nodeId");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_CONNECTION.getType()) {
                                                                                    if (dataSubscribeResult.getConnectedStatus() != 1) {
                                                                                        c1.d dVar7 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar7 != null) {
                                                                                            dVar7.f1602e.setText(u0.g("curNode ", str, " is disconnected"));
                                                                                            return;
                                                                                        } else {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                    }
                                                                                    c1.d dVar8 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar8 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    dVar8.f1602e.setText(u0.g("curNode ", str, " is connected"));
                                                                                    Node node22 = statusSubscribeSampleActivity2.f1710e;
                                                                                    if (c3.b.a(str, node22 != null ? node22.id : null)) {
                                                                                        return;
                                                                                    }
                                                                                    statusSubscribeSampleActivity2.a();
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            default:
                                                                                int i142 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_WEARING.getType()) {
                                                                                    int wearingStatus = dataSubscribeResult.getWearingStatus();
                                                                                    if (wearingStatus == 1) {
                                                                                        c1.d dVar9 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar9 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView2 = dVar9.f1602e;
                                                                                        str2 = "wearing status changed to wearing on";
                                                                                    } else {
                                                                                        if (wearingStatus != 2) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar10 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar10 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView2 = dVar10.f1602e;
                                                                                        str2 = "wearing status changed to wearing out";
                                                                                    }
                                                                                    textView2.setText(str2);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                        }
                                                                    }
                                                                });
                                                                if (subscribe4 != null && (addOnSuccessListener4 = subscribe4.addOnSuccessListener(new g(statusSubscribeSampleActivity, 4))) != null) {
                                                                    addOnSuccessListener4.addOnFailureListener(new g(statusSubscribeSampleActivity, 5));
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                        case 3:
                                                            int i14 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node4 = statusSubscribeSampleActivity.f1710e;
                                                            if (node4 != null && (nodeApi5 = statusSubscribeSampleActivity.f1709d) != null && (subscribe2 = nodeApi5.subscribe(node4.id, DataItem.ITEM_WEARING, new OnDataChangedListener() { // from class: i1.i
                                                                @Override // com.xiaomi.xms.wearable.node.OnDataChangedListener
                                                                public final void onDataChanged(String str, DataItem dataItem, DataSubscribeResult dataSubscribeResult) {
                                                                    TextView textView2;
                                                                    String str2;
                                                                    TextView textView3;
                                                                    String str3;
                                                                    TextView textView4;
                                                                    String str4;
                                                                    int i1022 = i72;
                                                                    StatusSubscribeSampleActivity statusSubscribeSampleActivity2 = statusSubscribeSampleActivity;
                                                                    switch (i1022) {
                                                                        case 0:
                                                                            int i112 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_SLEEP.getType()) {
                                                                                int sleepStatus = dataSubscribeResult.getSleepStatus();
                                                                                if (sleepStatus == 1) {
                                                                                    c1.d dVar22 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar22 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView3 = dVar22.f1602e;
                                                                                    str3 = "sleep status changed to sleep in";
                                                                                } else {
                                                                                    if (sleepStatus != 2) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar32 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar32 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView3 = dVar32.f1602e;
                                                                                    str3 = "charge status changed to sleep out";
                                                                                }
                                                                                textView3.setText(str3);
                                                                                return;
                                                                            }
                                                                            return;
                                                                        case 1:
                                                                            int i122 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_CHARGING.getType()) {
                                                                                int chargingStatus = dataSubscribeResult.getChargingStatus();
                                                                                if (chargingStatus == 1) {
                                                                                    c1.d dVar42 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar42 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar42.f1602e;
                                                                                    str4 = "charge status changed to start";
                                                                                } else if (chargingStatus == 2) {
                                                                                    c1.d dVar52 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar52 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar52.f1602e;
                                                                                    str4 = "charge status changed to quit";
                                                                                } else {
                                                                                    if (chargingStatus != 3) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar62 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar62 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar62.f1602e;
                                                                                    str4 = "charge status changed to finish";
                                                                                }
                                                                                textView4.setText(str4);
                                                                                return;
                                                                            }
                                                                            return;
                                                                        case 2:
                                                                            int i132 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "nodeId");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_CONNECTION.getType()) {
                                                                                if (dataSubscribeResult.getConnectedStatus() != 1) {
                                                                                    c1.d dVar7 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar7 != null) {
                                                                                        dVar7.f1602e.setText(u0.g("curNode ", str, " is disconnected"));
                                                                                        return;
                                                                                    } else {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                }
                                                                                c1.d dVar8 = statusSubscribeSampleActivity2.c;
                                                                                if (dVar8 == null) {
                                                                                    c3.b.h("binding");
                                                                                    throw null;
                                                                                }
                                                                                dVar8.f1602e.setText(u0.g("curNode ", str, " is connected"));
                                                                                Node node22 = statusSubscribeSampleActivity2.f1710e;
                                                                                if (c3.b.a(str, node22 != null ? node22.id : null)) {
                                                                                    return;
                                                                                }
                                                                                statusSubscribeSampleActivity2.a();
                                                                                return;
                                                                            }
                                                                            return;
                                                                        default:
                                                                            int i142 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_WEARING.getType()) {
                                                                                int wearingStatus = dataSubscribeResult.getWearingStatus();
                                                                                if (wearingStatus == 1) {
                                                                                    c1.d dVar9 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar9 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView2 = dVar9.f1602e;
                                                                                    str2 = "wearing status changed to wearing on";
                                                                                } else {
                                                                                    if (wearingStatus != 2) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar10 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar10 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView2 = dVar10.f1602e;
                                                                                    str2 = "wearing status changed to wearing out";
                                                                                }
                                                                                textView2.setText(str2);
                                                                                return;
                                                                            }
                                                                            return;
                                                                    }
                                                                }
                                                            })) != null && (addOnSuccessListener5 = subscribe2.addOnSuccessListener(new g(statusSubscribeSampleActivity, 12))) != null) {
                                                                addOnSuccessListener5.addOnFailureListener(new g(statusSubscribeSampleActivity, 13));
                                                                break;
                                                            }
                                                            break;
                                                        case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                                                            int i15 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node5 = statusSubscribeSampleActivity.f1710e;
                                                            if (node5 != null && (nodeApi6 = statusSubscribeSampleActivity.f1709d) != null && (unsubscribe2 = nodeApi6.unsubscribe(node5.id, DataItem.ITEM_CONNECTION)) != null && (addOnSuccessListener6 = unsubscribe2.addOnSuccessListener(new g(statusSubscribeSampleActivity, 6))) != null) {
                                                                addOnSuccessListener6.addOnFailureListener(new g(statusSubscribeSampleActivity, 7));
                                                                break;
                                                            }
                                                            break;
                                                        case 5:
                                                            int i16 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node6 = statusSubscribeSampleActivity.f1710e;
                                                            if (node6 != null && (nodeApi7 = statusSubscribeSampleActivity.f1709d) != null && (unsubscribe3 = nodeApi7.unsubscribe(node6.id, DataItem.ITEM_CHARGING)) != null && (addOnSuccessListener7 = unsubscribe3.addOnSuccessListener(new g(statusSubscribeSampleActivity, 16))) != null) {
                                                                addOnSuccessListener7.addOnFailureListener(new g(statusSubscribeSampleActivity, 17));
                                                                break;
                                                            }
                                                            break;
                                                        case 6:
                                                            int i17 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node7 = statusSubscribeSampleActivity.f1710e;
                                                            if (node7 != null && (nodeApi8 = statusSubscribeSampleActivity.f1709d) != null && (unsubscribe4 = nodeApi8.unsubscribe(node7.id, DataItem.ITEM_SLEEP)) != null && (addOnSuccessListener8 = unsubscribe4.addOnSuccessListener(new g(statusSubscribeSampleActivity, 14))) != null) {
                                                                addOnSuccessListener8.addOnFailureListener(new g(statusSubscribeSampleActivity, 15));
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            int i18 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node8 = statusSubscribeSampleActivity.f1710e;
                                                            if (node8 != null && (nodeApi = statusSubscribeSampleActivity.f1709d) != null && (unsubscribe = nodeApi.unsubscribe(node8.id, DataItem.ITEM_WEARING)) != null && (addOnSuccessListener = unsubscribe.addOnSuccessListener(new g(statusSubscribeSampleActivity, 2))) != null) {
                                                                addOnSuccessListener.addOnFailureListener(new g(statusSubscribeSampleActivity, 3));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            d dVar7 = this.c;
                                            if (dVar7 == null) {
                                                b.h("binding");
                                                throw null;
                                            }
                                            final int i11 = 6;
                                            dVar7.f1604h.setOnClickListener(new View.OnClickListener(this) { // from class: i1.h

                                                /* renamed from: d, reason: collision with root package name */
                                                public final /* synthetic */ StatusSubscribeSampleActivity f2680d;

                                                {
                                                    this.f2680d = this;
                                                }

                                                @Override // android.view.View.OnClickListener
                                                public final void onClick(View view) {
                                                    NodeApi nodeApi;
                                                    Task<Void> unsubscribe;
                                                    Task<Void> addOnSuccessListener;
                                                    NodeApi nodeApi2;
                                                    Task<Void> subscribe;
                                                    Task<Void> addOnSuccessListener2;
                                                    NodeApi nodeApi3;
                                                    Task<Void> addOnSuccessListener3;
                                                    NodeApi nodeApi4;
                                                    Task<Void> addOnSuccessListener4;
                                                    NodeApi nodeApi5;
                                                    Task<Void> subscribe2;
                                                    Task<Void> addOnSuccessListener5;
                                                    NodeApi nodeApi6;
                                                    Task<Void> unsubscribe2;
                                                    Task<Void> addOnSuccessListener6;
                                                    NodeApi nodeApi7;
                                                    Task<Void> unsubscribe3;
                                                    Task<Void> addOnSuccessListener7;
                                                    NodeApi nodeApi8;
                                                    Task<Void> unsubscribe4;
                                                    Task<Void> addOnSuccessListener8;
                                                    int i62 = i11;
                                                    final int i72 = 3;
                                                    final int i82 = 2;
                                                    final StatusSubscribeSampleActivity statusSubscribeSampleActivity = this.f2680d;
                                                    switch (i62) {
                                                        case 0:
                                                            int i92 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node = statusSubscribeSampleActivity.f1710e;
                                                            if (node != null && (nodeApi2 = statusSubscribeSampleActivity.f1709d) != null && (subscribe = nodeApi2.subscribe(node.id, DataItem.ITEM_CONNECTION, new OnDataChangedListener() { // from class: i1.i
                                                                @Override // com.xiaomi.xms.wearable.node.OnDataChangedListener
                                                                public final void onDataChanged(String str, DataItem dataItem, DataSubscribeResult dataSubscribeResult) {
                                                                    TextView textView2;
                                                                    String str2;
                                                                    TextView textView3;
                                                                    String str3;
                                                                    TextView textView4;
                                                                    String str4;
                                                                    int i1022 = i82;
                                                                    StatusSubscribeSampleActivity statusSubscribeSampleActivity2 = statusSubscribeSampleActivity;
                                                                    switch (i1022) {
                                                                        case 0:
                                                                            int i112 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_SLEEP.getType()) {
                                                                                int sleepStatus = dataSubscribeResult.getSleepStatus();
                                                                                if (sleepStatus == 1) {
                                                                                    c1.d dVar22 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar22 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView3 = dVar22.f1602e;
                                                                                    str3 = "sleep status changed to sleep in";
                                                                                } else {
                                                                                    if (sleepStatus != 2) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar32 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar32 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView3 = dVar32.f1602e;
                                                                                    str3 = "charge status changed to sleep out";
                                                                                }
                                                                                textView3.setText(str3);
                                                                                return;
                                                                            }
                                                                            return;
                                                                        case 1:
                                                                            int i122 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_CHARGING.getType()) {
                                                                                int chargingStatus = dataSubscribeResult.getChargingStatus();
                                                                                if (chargingStatus == 1) {
                                                                                    c1.d dVar42 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar42 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar42.f1602e;
                                                                                    str4 = "charge status changed to start";
                                                                                } else if (chargingStatus == 2) {
                                                                                    c1.d dVar52 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar52 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar52.f1602e;
                                                                                    str4 = "charge status changed to quit";
                                                                                } else {
                                                                                    if (chargingStatus != 3) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar62 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar62 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar62.f1602e;
                                                                                    str4 = "charge status changed to finish";
                                                                                }
                                                                                textView4.setText(str4);
                                                                                return;
                                                                            }
                                                                            return;
                                                                        case 2:
                                                                            int i132 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "nodeId");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_CONNECTION.getType()) {
                                                                                if (dataSubscribeResult.getConnectedStatus() != 1) {
                                                                                    c1.d dVar72 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar72 != null) {
                                                                                        dVar72.f1602e.setText(u0.g("curNode ", str, " is disconnected"));
                                                                                        return;
                                                                                    } else {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                }
                                                                                c1.d dVar8 = statusSubscribeSampleActivity2.c;
                                                                                if (dVar8 == null) {
                                                                                    c3.b.h("binding");
                                                                                    throw null;
                                                                                }
                                                                                dVar8.f1602e.setText(u0.g("curNode ", str, " is connected"));
                                                                                Node node22 = statusSubscribeSampleActivity2.f1710e;
                                                                                if (c3.b.a(str, node22 != null ? node22.id : null)) {
                                                                                    return;
                                                                                }
                                                                                statusSubscribeSampleActivity2.a();
                                                                                return;
                                                                            }
                                                                            return;
                                                                        default:
                                                                            int i142 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_WEARING.getType()) {
                                                                                int wearingStatus = dataSubscribeResult.getWearingStatus();
                                                                                if (wearingStatus == 1) {
                                                                                    c1.d dVar9 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar9 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView2 = dVar9.f1602e;
                                                                                    str2 = "wearing status changed to wearing on";
                                                                                } else {
                                                                                    if (wearingStatus != 2) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar10 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar10 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView2 = dVar10.f1602e;
                                                                                    str2 = "wearing status changed to wearing out";
                                                                                }
                                                                                textView2.setText(str2);
                                                                                return;
                                                                            }
                                                                            return;
                                                                    }
                                                                }
                                                            })) != null && (addOnSuccessListener2 = subscribe.addOnSuccessListener(new g(statusSubscribeSampleActivity, 10))) != null) {
                                                                addOnSuccessListener2.addOnFailureListener(new g(statusSubscribeSampleActivity, 11));
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            int i102 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node2 = statusSubscribeSampleActivity.f1710e;
                                                            if (node2 != null && (nodeApi3 = statusSubscribeSampleActivity.f1709d) != null) {
                                                                final int i112 = 1;
                                                                Task<Void> subscribe3 = nodeApi3.subscribe(node2.id, DataItem.ITEM_CHARGING, new OnDataChangedListener() { // from class: i1.i
                                                                    @Override // com.xiaomi.xms.wearable.node.OnDataChangedListener
                                                                    public final void onDataChanged(String str, DataItem dataItem, DataSubscribeResult dataSubscribeResult) {
                                                                        TextView textView2;
                                                                        String str2;
                                                                        TextView textView3;
                                                                        String str3;
                                                                        TextView textView4;
                                                                        String str4;
                                                                        int i1022 = i112;
                                                                        StatusSubscribeSampleActivity statusSubscribeSampleActivity2 = statusSubscribeSampleActivity;
                                                                        switch (i1022) {
                                                                            case 0:
                                                                                int i1122 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_SLEEP.getType()) {
                                                                                    int sleepStatus = dataSubscribeResult.getSleepStatus();
                                                                                    if (sleepStatus == 1) {
                                                                                        c1.d dVar22 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar22 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView3 = dVar22.f1602e;
                                                                                        str3 = "sleep status changed to sleep in";
                                                                                    } else {
                                                                                        if (sleepStatus != 2) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar32 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar32 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView3 = dVar32.f1602e;
                                                                                        str3 = "charge status changed to sleep out";
                                                                                    }
                                                                                    textView3.setText(str3);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            case 1:
                                                                                int i122 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_CHARGING.getType()) {
                                                                                    int chargingStatus = dataSubscribeResult.getChargingStatus();
                                                                                    if (chargingStatus == 1) {
                                                                                        c1.d dVar42 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar42 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar42.f1602e;
                                                                                        str4 = "charge status changed to start";
                                                                                    } else if (chargingStatus == 2) {
                                                                                        c1.d dVar52 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar52 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar52.f1602e;
                                                                                        str4 = "charge status changed to quit";
                                                                                    } else {
                                                                                        if (chargingStatus != 3) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar62 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar62 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar62.f1602e;
                                                                                        str4 = "charge status changed to finish";
                                                                                    }
                                                                                    textView4.setText(str4);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            case 2:
                                                                                int i132 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "nodeId");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_CONNECTION.getType()) {
                                                                                    if (dataSubscribeResult.getConnectedStatus() != 1) {
                                                                                        c1.d dVar72 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar72 != null) {
                                                                                            dVar72.f1602e.setText(u0.g("curNode ", str, " is disconnected"));
                                                                                            return;
                                                                                        } else {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                    }
                                                                                    c1.d dVar8 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar8 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    dVar8.f1602e.setText(u0.g("curNode ", str, " is connected"));
                                                                                    Node node22 = statusSubscribeSampleActivity2.f1710e;
                                                                                    if (c3.b.a(str, node22 != null ? node22.id : null)) {
                                                                                        return;
                                                                                    }
                                                                                    statusSubscribeSampleActivity2.a();
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            default:
                                                                                int i142 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_WEARING.getType()) {
                                                                                    int wearingStatus = dataSubscribeResult.getWearingStatus();
                                                                                    if (wearingStatus == 1) {
                                                                                        c1.d dVar9 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar9 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView2 = dVar9.f1602e;
                                                                                        str2 = "wearing status changed to wearing on";
                                                                                    } else {
                                                                                        if (wearingStatus != 2) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar10 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar10 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView2 = dVar10.f1602e;
                                                                                        str2 = "wearing status changed to wearing out";
                                                                                    }
                                                                                    textView2.setText(str2);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                        }
                                                                    }
                                                                });
                                                                if (subscribe3 != null && (addOnSuccessListener3 = subscribe3.addOnSuccessListener(new g(statusSubscribeSampleActivity, 8))) != null) {
                                                                    addOnSuccessListener3.addOnFailureListener(new g(statusSubscribeSampleActivity, 9));
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                        case 2:
                                                            int i12 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node3 = statusSubscribeSampleActivity.f1710e;
                                                            if (node3 != null && (nodeApi4 = statusSubscribeSampleActivity.f1709d) != null) {
                                                                final int i13 = 0;
                                                                Task<Void> subscribe4 = nodeApi4.subscribe(node3.id, DataItem.ITEM_SLEEP, new OnDataChangedListener() { // from class: i1.i
                                                                    @Override // com.xiaomi.xms.wearable.node.OnDataChangedListener
                                                                    public final void onDataChanged(String str, DataItem dataItem, DataSubscribeResult dataSubscribeResult) {
                                                                        TextView textView2;
                                                                        String str2;
                                                                        TextView textView3;
                                                                        String str3;
                                                                        TextView textView4;
                                                                        String str4;
                                                                        int i1022 = i13;
                                                                        StatusSubscribeSampleActivity statusSubscribeSampleActivity2 = statusSubscribeSampleActivity;
                                                                        switch (i1022) {
                                                                            case 0:
                                                                                int i1122 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_SLEEP.getType()) {
                                                                                    int sleepStatus = dataSubscribeResult.getSleepStatus();
                                                                                    if (sleepStatus == 1) {
                                                                                        c1.d dVar22 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar22 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView3 = dVar22.f1602e;
                                                                                        str3 = "sleep status changed to sleep in";
                                                                                    } else {
                                                                                        if (sleepStatus != 2) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar32 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar32 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView3 = dVar32.f1602e;
                                                                                        str3 = "charge status changed to sleep out";
                                                                                    }
                                                                                    textView3.setText(str3);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            case 1:
                                                                                int i122 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_CHARGING.getType()) {
                                                                                    int chargingStatus = dataSubscribeResult.getChargingStatus();
                                                                                    if (chargingStatus == 1) {
                                                                                        c1.d dVar42 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar42 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar42.f1602e;
                                                                                        str4 = "charge status changed to start";
                                                                                    } else if (chargingStatus == 2) {
                                                                                        c1.d dVar52 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar52 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar52.f1602e;
                                                                                        str4 = "charge status changed to quit";
                                                                                    } else {
                                                                                        if (chargingStatus != 3) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar62 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar62 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar62.f1602e;
                                                                                        str4 = "charge status changed to finish";
                                                                                    }
                                                                                    textView4.setText(str4);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            case 2:
                                                                                int i132 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "nodeId");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_CONNECTION.getType()) {
                                                                                    if (dataSubscribeResult.getConnectedStatus() != 1) {
                                                                                        c1.d dVar72 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar72 != null) {
                                                                                            dVar72.f1602e.setText(u0.g("curNode ", str, " is disconnected"));
                                                                                            return;
                                                                                        } else {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                    }
                                                                                    c1.d dVar8 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar8 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    dVar8.f1602e.setText(u0.g("curNode ", str, " is connected"));
                                                                                    Node node22 = statusSubscribeSampleActivity2.f1710e;
                                                                                    if (c3.b.a(str, node22 != null ? node22.id : null)) {
                                                                                        return;
                                                                                    }
                                                                                    statusSubscribeSampleActivity2.a();
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            default:
                                                                                int i142 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_WEARING.getType()) {
                                                                                    int wearingStatus = dataSubscribeResult.getWearingStatus();
                                                                                    if (wearingStatus == 1) {
                                                                                        c1.d dVar9 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar9 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView2 = dVar9.f1602e;
                                                                                        str2 = "wearing status changed to wearing on";
                                                                                    } else {
                                                                                        if (wearingStatus != 2) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar10 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar10 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView2 = dVar10.f1602e;
                                                                                        str2 = "wearing status changed to wearing out";
                                                                                    }
                                                                                    textView2.setText(str2);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                        }
                                                                    }
                                                                });
                                                                if (subscribe4 != null && (addOnSuccessListener4 = subscribe4.addOnSuccessListener(new g(statusSubscribeSampleActivity, 4))) != null) {
                                                                    addOnSuccessListener4.addOnFailureListener(new g(statusSubscribeSampleActivity, 5));
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                        case 3:
                                                            int i14 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node4 = statusSubscribeSampleActivity.f1710e;
                                                            if (node4 != null && (nodeApi5 = statusSubscribeSampleActivity.f1709d) != null && (subscribe2 = nodeApi5.subscribe(node4.id, DataItem.ITEM_WEARING, new OnDataChangedListener() { // from class: i1.i
                                                                @Override // com.xiaomi.xms.wearable.node.OnDataChangedListener
                                                                public final void onDataChanged(String str, DataItem dataItem, DataSubscribeResult dataSubscribeResult) {
                                                                    TextView textView2;
                                                                    String str2;
                                                                    TextView textView3;
                                                                    String str3;
                                                                    TextView textView4;
                                                                    String str4;
                                                                    int i1022 = i72;
                                                                    StatusSubscribeSampleActivity statusSubscribeSampleActivity2 = statusSubscribeSampleActivity;
                                                                    switch (i1022) {
                                                                        case 0:
                                                                            int i1122 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_SLEEP.getType()) {
                                                                                int sleepStatus = dataSubscribeResult.getSleepStatus();
                                                                                if (sleepStatus == 1) {
                                                                                    c1.d dVar22 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar22 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView3 = dVar22.f1602e;
                                                                                    str3 = "sleep status changed to sleep in";
                                                                                } else {
                                                                                    if (sleepStatus != 2) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar32 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar32 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView3 = dVar32.f1602e;
                                                                                    str3 = "charge status changed to sleep out";
                                                                                }
                                                                                textView3.setText(str3);
                                                                                return;
                                                                            }
                                                                            return;
                                                                        case 1:
                                                                            int i122 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_CHARGING.getType()) {
                                                                                int chargingStatus = dataSubscribeResult.getChargingStatus();
                                                                                if (chargingStatus == 1) {
                                                                                    c1.d dVar42 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar42 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar42.f1602e;
                                                                                    str4 = "charge status changed to start";
                                                                                } else if (chargingStatus == 2) {
                                                                                    c1.d dVar52 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar52 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar52.f1602e;
                                                                                    str4 = "charge status changed to quit";
                                                                                } else {
                                                                                    if (chargingStatus != 3) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar62 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar62 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar62.f1602e;
                                                                                    str4 = "charge status changed to finish";
                                                                                }
                                                                                textView4.setText(str4);
                                                                                return;
                                                                            }
                                                                            return;
                                                                        case 2:
                                                                            int i132 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "nodeId");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_CONNECTION.getType()) {
                                                                                if (dataSubscribeResult.getConnectedStatus() != 1) {
                                                                                    c1.d dVar72 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar72 != null) {
                                                                                        dVar72.f1602e.setText(u0.g("curNode ", str, " is disconnected"));
                                                                                        return;
                                                                                    } else {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                }
                                                                                c1.d dVar8 = statusSubscribeSampleActivity2.c;
                                                                                if (dVar8 == null) {
                                                                                    c3.b.h("binding");
                                                                                    throw null;
                                                                                }
                                                                                dVar8.f1602e.setText(u0.g("curNode ", str, " is connected"));
                                                                                Node node22 = statusSubscribeSampleActivity2.f1710e;
                                                                                if (c3.b.a(str, node22 != null ? node22.id : null)) {
                                                                                    return;
                                                                                }
                                                                                statusSubscribeSampleActivity2.a();
                                                                                return;
                                                                            }
                                                                            return;
                                                                        default:
                                                                            int i142 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_WEARING.getType()) {
                                                                                int wearingStatus = dataSubscribeResult.getWearingStatus();
                                                                                if (wearingStatus == 1) {
                                                                                    c1.d dVar9 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar9 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView2 = dVar9.f1602e;
                                                                                    str2 = "wearing status changed to wearing on";
                                                                                } else {
                                                                                    if (wearingStatus != 2) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar10 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar10 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView2 = dVar10.f1602e;
                                                                                    str2 = "wearing status changed to wearing out";
                                                                                }
                                                                                textView2.setText(str2);
                                                                                return;
                                                                            }
                                                                            return;
                                                                    }
                                                                }
                                                            })) != null && (addOnSuccessListener5 = subscribe2.addOnSuccessListener(new g(statusSubscribeSampleActivity, 12))) != null) {
                                                                addOnSuccessListener5.addOnFailureListener(new g(statusSubscribeSampleActivity, 13));
                                                                break;
                                                            }
                                                            break;
                                                        case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                                                            int i15 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node5 = statusSubscribeSampleActivity.f1710e;
                                                            if (node5 != null && (nodeApi6 = statusSubscribeSampleActivity.f1709d) != null && (unsubscribe2 = nodeApi6.unsubscribe(node5.id, DataItem.ITEM_CONNECTION)) != null && (addOnSuccessListener6 = unsubscribe2.addOnSuccessListener(new g(statusSubscribeSampleActivity, 6))) != null) {
                                                                addOnSuccessListener6.addOnFailureListener(new g(statusSubscribeSampleActivity, 7));
                                                                break;
                                                            }
                                                            break;
                                                        case 5:
                                                            int i16 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node6 = statusSubscribeSampleActivity.f1710e;
                                                            if (node6 != null && (nodeApi7 = statusSubscribeSampleActivity.f1709d) != null && (unsubscribe3 = nodeApi7.unsubscribe(node6.id, DataItem.ITEM_CHARGING)) != null && (addOnSuccessListener7 = unsubscribe3.addOnSuccessListener(new g(statusSubscribeSampleActivity, 16))) != null) {
                                                                addOnSuccessListener7.addOnFailureListener(new g(statusSubscribeSampleActivity, 17));
                                                                break;
                                                            }
                                                            break;
                                                        case 6:
                                                            int i17 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node7 = statusSubscribeSampleActivity.f1710e;
                                                            if (node7 != null && (nodeApi8 = statusSubscribeSampleActivity.f1709d) != null && (unsubscribe4 = nodeApi8.unsubscribe(node7.id, DataItem.ITEM_SLEEP)) != null && (addOnSuccessListener8 = unsubscribe4.addOnSuccessListener(new g(statusSubscribeSampleActivity, 14))) != null) {
                                                                addOnSuccessListener8.addOnFailureListener(new g(statusSubscribeSampleActivity, 15));
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            int i18 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node8 = statusSubscribeSampleActivity.f1710e;
                                                            if (node8 != null && (nodeApi = statusSubscribeSampleActivity.f1709d) != null && (unsubscribe = nodeApi.unsubscribe(node8.id, DataItem.ITEM_WEARING)) != null && (addOnSuccessListener = unsubscribe.addOnSuccessListener(new g(statusSubscribeSampleActivity, 2))) != null) {
                                                                addOnSuccessListener.addOnFailureListener(new g(statusSubscribeSampleActivity, 3));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            d dVar8 = this.c;
                                            if (dVar8 == null) {
                                                b.h("binding");
                                                throw null;
                                            }
                                            final int i12 = 7;
                                            dVar8.f1605i.setOnClickListener(new View.OnClickListener(this) { // from class: i1.h

                                                /* renamed from: d, reason: collision with root package name */
                                                public final /* synthetic */ StatusSubscribeSampleActivity f2680d;

                                                {
                                                    this.f2680d = this;
                                                }

                                                @Override // android.view.View.OnClickListener
                                                public final void onClick(View view) {
                                                    NodeApi nodeApi;
                                                    Task<Void> unsubscribe;
                                                    Task<Void> addOnSuccessListener;
                                                    NodeApi nodeApi2;
                                                    Task<Void> subscribe;
                                                    Task<Void> addOnSuccessListener2;
                                                    NodeApi nodeApi3;
                                                    Task<Void> addOnSuccessListener3;
                                                    NodeApi nodeApi4;
                                                    Task<Void> addOnSuccessListener4;
                                                    NodeApi nodeApi5;
                                                    Task<Void> subscribe2;
                                                    Task<Void> addOnSuccessListener5;
                                                    NodeApi nodeApi6;
                                                    Task<Void> unsubscribe2;
                                                    Task<Void> addOnSuccessListener6;
                                                    NodeApi nodeApi7;
                                                    Task<Void> unsubscribe3;
                                                    Task<Void> addOnSuccessListener7;
                                                    NodeApi nodeApi8;
                                                    Task<Void> unsubscribe4;
                                                    Task<Void> addOnSuccessListener8;
                                                    int i62 = i12;
                                                    final int i72 = 3;
                                                    final int i82 = 2;
                                                    final StatusSubscribeSampleActivity statusSubscribeSampleActivity = this.f2680d;
                                                    switch (i62) {
                                                        case 0:
                                                            int i92 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node = statusSubscribeSampleActivity.f1710e;
                                                            if (node != null && (nodeApi2 = statusSubscribeSampleActivity.f1709d) != null && (subscribe = nodeApi2.subscribe(node.id, DataItem.ITEM_CONNECTION, new OnDataChangedListener() { // from class: i1.i
                                                                @Override // com.xiaomi.xms.wearable.node.OnDataChangedListener
                                                                public final void onDataChanged(String str, DataItem dataItem, DataSubscribeResult dataSubscribeResult) {
                                                                    TextView textView2;
                                                                    String str2;
                                                                    TextView textView3;
                                                                    String str3;
                                                                    TextView textView4;
                                                                    String str4;
                                                                    int i1022 = i82;
                                                                    StatusSubscribeSampleActivity statusSubscribeSampleActivity2 = statusSubscribeSampleActivity;
                                                                    switch (i1022) {
                                                                        case 0:
                                                                            int i1122 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_SLEEP.getType()) {
                                                                                int sleepStatus = dataSubscribeResult.getSleepStatus();
                                                                                if (sleepStatus == 1) {
                                                                                    c1.d dVar22 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar22 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView3 = dVar22.f1602e;
                                                                                    str3 = "sleep status changed to sleep in";
                                                                                } else {
                                                                                    if (sleepStatus != 2) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar32 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar32 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView3 = dVar32.f1602e;
                                                                                    str3 = "charge status changed to sleep out";
                                                                                }
                                                                                textView3.setText(str3);
                                                                                return;
                                                                            }
                                                                            return;
                                                                        case 1:
                                                                            int i122 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_CHARGING.getType()) {
                                                                                int chargingStatus = dataSubscribeResult.getChargingStatus();
                                                                                if (chargingStatus == 1) {
                                                                                    c1.d dVar42 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar42 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar42.f1602e;
                                                                                    str4 = "charge status changed to start";
                                                                                } else if (chargingStatus == 2) {
                                                                                    c1.d dVar52 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar52 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar52.f1602e;
                                                                                    str4 = "charge status changed to quit";
                                                                                } else {
                                                                                    if (chargingStatus != 3) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar62 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar62 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar62.f1602e;
                                                                                    str4 = "charge status changed to finish";
                                                                                }
                                                                                textView4.setText(str4);
                                                                                return;
                                                                            }
                                                                            return;
                                                                        case 2:
                                                                            int i132 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "nodeId");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_CONNECTION.getType()) {
                                                                                if (dataSubscribeResult.getConnectedStatus() != 1) {
                                                                                    c1.d dVar72 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar72 != null) {
                                                                                        dVar72.f1602e.setText(u0.g("curNode ", str, " is disconnected"));
                                                                                        return;
                                                                                    } else {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                }
                                                                                c1.d dVar82 = statusSubscribeSampleActivity2.c;
                                                                                if (dVar82 == null) {
                                                                                    c3.b.h("binding");
                                                                                    throw null;
                                                                                }
                                                                                dVar82.f1602e.setText(u0.g("curNode ", str, " is connected"));
                                                                                Node node22 = statusSubscribeSampleActivity2.f1710e;
                                                                                if (c3.b.a(str, node22 != null ? node22.id : null)) {
                                                                                    return;
                                                                                }
                                                                                statusSubscribeSampleActivity2.a();
                                                                                return;
                                                                            }
                                                                            return;
                                                                        default:
                                                                            int i142 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_WEARING.getType()) {
                                                                                int wearingStatus = dataSubscribeResult.getWearingStatus();
                                                                                if (wearingStatus == 1) {
                                                                                    c1.d dVar9 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar9 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView2 = dVar9.f1602e;
                                                                                    str2 = "wearing status changed to wearing on";
                                                                                } else {
                                                                                    if (wearingStatus != 2) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar10 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar10 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView2 = dVar10.f1602e;
                                                                                    str2 = "wearing status changed to wearing out";
                                                                                }
                                                                                textView2.setText(str2);
                                                                                return;
                                                                            }
                                                                            return;
                                                                    }
                                                                }
                                                            })) != null && (addOnSuccessListener2 = subscribe.addOnSuccessListener(new g(statusSubscribeSampleActivity, 10))) != null) {
                                                                addOnSuccessListener2.addOnFailureListener(new g(statusSubscribeSampleActivity, 11));
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            int i102 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node2 = statusSubscribeSampleActivity.f1710e;
                                                            if (node2 != null && (nodeApi3 = statusSubscribeSampleActivity.f1709d) != null) {
                                                                final int i112 = 1;
                                                                Task<Void> subscribe3 = nodeApi3.subscribe(node2.id, DataItem.ITEM_CHARGING, new OnDataChangedListener() { // from class: i1.i
                                                                    @Override // com.xiaomi.xms.wearable.node.OnDataChangedListener
                                                                    public final void onDataChanged(String str, DataItem dataItem, DataSubscribeResult dataSubscribeResult) {
                                                                        TextView textView2;
                                                                        String str2;
                                                                        TextView textView3;
                                                                        String str3;
                                                                        TextView textView4;
                                                                        String str4;
                                                                        int i1022 = i112;
                                                                        StatusSubscribeSampleActivity statusSubscribeSampleActivity2 = statusSubscribeSampleActivity;
                                                                        switch (i1022) {
                                                                            case 0:
                                                                                int i1122 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_SLEEP.getType()) {
                                                                                    int sleepStatus = dataSubscribeResult.getSleepStatus();
                                                                                    if (sleepStatus == 1) {
                                                                                        c1.d dVar22 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar22 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView3 = dVar22.f1602e;
                                                                                        str3 = "sleep status changed to sleep in";
                                                                                    } else {
                                                                                        if (sleepStatus != 2) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar32 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar32 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView3 = dVar32.f1602e;
                                                                                        str3 = "charge status changed to sleep out";
                                                                                    }
                                                                                    textView3.setText(str3);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            case 1:
                                                                                int i122 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_CHARGING.getType()) {
                                                                                    int chargingStatus = dataSubscribeResult.getChargingStatus();
                                                                                    if (chargingStatus == 1) {
                                                                                        c1.d dVar42 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar42 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar42.f1602e;
                                                                                        str4 = "charge status changed to start";
                                                                                    } else if (chargingStatus == 2) {
                                                                                        c1.d dVar52 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar52 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar52.f1602e;
                                                                                        str4 = "charge status changed to quit";
                                                                                    } else {
                                                                                        if (chargingStatus != 3) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar62 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar62 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar62.f1602e;
                                                                                        str4 = "charge status changed to finish";
                                                                                    }
                                                                                    textView4.setText(str4);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            case 2:
                                                                                int i132 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "nodeId");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_CONNECTION.getType()) {
                                                                                    if (dataSubscribeResult.getConnectedStatus() != 1) {
                                                                                        c1.d dVar72 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar72 != null) {
                                                                                            dVar72.f1602e.setText(u0.g("curNode ", str, " is disconnected"));
                                                                                            return;
                                                                                        } else {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                    }
                                                                                    c1.d dVar82 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar82 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    dVar82.f1602e.setText(u0.g("curNode ", str, " is connected"));
                                                                                    Node node22 = statusSubscribeSampleActivity2.f1710e;
                                                                                    if (c3.b.a(str, node22 != null ? node22.id : null)) {
                                                                                        return;
                                                                                    }
                                                                                    statusSubscribeSampleActivity2.a();
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            default:
                                                                                int i142 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_WEARING.getType()) {
                                                                                    int wearingStatus = dataSubscribeResult.getWearingStatus();
                                                                                    if (wearingStatus == 1) {
                                                                                        c1.d dVar9 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar9 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView2 = dVar9.f1602e;
                                                                                        str2 = "wearing status changed to wearing on";
                                                                                    } else {
                                                                                        if (wearingStatus != 2) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar10 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar10 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView2 = dVar10.f1602e;
                                                                                        str2 = "wearing status changed to wearing out";
                                                                                    }
                                                                                    textView2.setText(str2);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                        }
                                                                    }
                                                                });
                                                                if (subscribe3 != null && (addOnSuccessListener3 = subscribe3.addOnSuccessListener(new g(statusSubscribeSampleActivity, 8))) != null) {
                                                                    addOnSuccessListener3.addOnFailureListener(new g(statusSubscribeSampleActivity, 9));
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                        case 2:
                                                            int i122 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node3 = statusSubscribeSampleActivity.f1710e;
                                                            if (node3 != null && (nodeApi4 = statusSubscribeSampleActivity.f1709d) != null) {
                                                                final int i13 = 0;
                                                                Task<Void> subscribe4 = nodeApi4.subscribe(node3.id, DataItem.ITEM_SLEEP, new OnDataChangedListener() { // from class: i1.i
                                                                    @Override // com.xiaomi.xms.wearable.node.OnDataChangedListener
                                                                    public final void onDataChanged(String str, DataItem dataItem, DataSubscribeResult dataSubscribeResult) {
                                                                        TextView textView2;
                                                                        String str2;
                                                                        TextView textView3;
                                                                        String str3;
                                                                        TextView textView4;
                                                                        String str4;
                                                                        int i1022 = i13;
                                                                        StatusSubscribeSampleActivity statusSubscribeSampleActivity2 = statusSubscribeSampleActivity;
                                                                        switch (i1022) {
                                                                            case 0:
                                                                                int i1122 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_SLEEP.getType()) {
                                                                                    int sleepStatus = dataSubscribeResult.getSleepStatus();
                                                                                    if (sleepStatus == 1) {
                                                                                        c1.d dVar22 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar22 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView3 = dVar22.f1602e;
                                                                                        str3 = "sleep status changed to sleep in";
                                                                                    } else {
                                                                                        if (sleepStatus != 2) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar32 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar32 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView3 = dVar32.f1602e;
                                                                                        str3 = "charge status changed to sleep out";
                                                                                    }
                                                                                    textView3.setText(str3);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            case 1:
                                                                                int i1222 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_CHARGING.getType()) {
                                                                                    int chargingStatus = dataSubscribeResult.getChargingStatus();
                                                                                    if (chargingStatus == 1) {
                                                                                        c1.d dVar42 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar42 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar42.f1602e;
                                                                                        str4 = "charge status changed to start";
                                                                                    } else if (chargingStatus == 2) {
                                                                                        c1.d dVar52 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar52 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar52.f1602e;
                                                                                        str4 = "charge status changed to quit";
                                                                                    } else {
                                                                                        if (chargingStatus != 3) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar62 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar62 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView4 = dVar62.f1602e;
                                                                                        str4 = "charge status changed to finish";
                                                                                    }
                                                                                    textView4.setText(str4);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            case 2:
                                                                                int i132 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "nodeId");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_CONNECTION.getType()) {
                                                                                    if (dataSubscribeResult.getConnectedStatus() != 1) {
                                                                                        c1.d dVar72 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar72 != null) {
                                                                                            dVar72.f1602e.setText(u0.g("curNode ", str, " is disconnected"));
                                                                                            return;
                                                                                        } else {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                    }
                                                                                    c1.d dVar82 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar82 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    dVar82.f1602e.setText(u0.g("curNode ", str, " is connected"));
                                                                                    Node node22 = statusSubscribeSampleActivity2.f1710e;
                                                                                    if (c3.b.a(str, node22 != null ? node22.id : null)) {
                                                                                        return;
                                                                                    }
                                                                                    statusSubscribeSampleActivity2.a();
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            default:
                                                                                int i142 = StatusSubscribeSampleActivity.f1708f;
                                                                                c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                                c3.b.e(str, "<anonymous parameter 0>");
                                                                                c3.b.e(dataItem, "dataItem");
                                                                                c3.b.e(dataSubscribeResult, "data");
                                                                                if (dataItem.getType() == DataItem.ITEM_WEARING.getType()) {
                                                                                    int wearingStatus = dataSubscribeResult.getWearingStatus();
                                                                                    if (wearingStatus == 1) {
                                                                                        c1.d dVar9 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar9 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView2 = dVar9.f1602e;
                                                                                        str2 = "wearing status changed to wearing on";
                                                                                    } else {
                                                                                        if (wearingStatus != 2) {
                                                                                            return;
                                                                                        }
                                                                                        c1.d dVar10 = statusSubscribeSampleActivity2.c;
                                                                                        if (dVar10 == null) {
                                                                                            c3.b.h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        textView2 = dVar10.f1602e;
                                                                                        str2 = "wearing status changed to wearing out";
                                                                                    }
                                                                                    textView2.setText(str2);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                        }
                                                                    }
                                                                });
                                                                if (subscribe4 != null && (addOnSuccessListener4 = subscribe4.addOnSuccessListener(new g(statusSubscribeSampleActivity, 4))) != null) {
                                                                    addOnSuccessListener4.addOnFailureListener(new g(statusSubscribeSampleActivity, 5));
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                        case 3:
                                                            int i14 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node4 = statusSubscribeSampleActivity.f1710e;
                                                            if (node4 != null && (nodeApi5 = statusSubscribeSampleActivity.f1709d) != null && (subscribe2 = nodeApi5.subscribe(node4.id, DataItem.ITEM_WEARING, new OnDataChangedListener() { // from class: i1.i
                                                                @Override // com.xiaomi.xms.wearable.node.OnDataChangedListener
                                                                public final void onDataChanged(String str, DataItem dataItem, DataSubscribeResult dataSubscribeResult) {
                                                                    TextView textView2;
                                                                    String str2;
                                                                    TextView textView3;
                                                                    String str3;
                                                                    TextView textView4;
                                                                    String str4;
                                                                    int i1022 = i72;
                                                                    StatusSubscribeSampleActivity statusSubscribeSampleActivity2 = statusSubscribeSampleActivity;
                                                                    switch (i1022) {
                                                                        case 0:
                                                                            int i1122 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_SLEEP.getType()) {
                                                                                int sleepStatus = dataSubscribeResult.getSleepStatus();
                                                                                if (sleepStatus == 1) {
                                                                                    c1.d dVar22 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar22 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView3 = dVar22.f1602e;
                                                                                    str3 = "sleep status changed to sleep in";
                                                                                } else {
                                                                                    if (sleepStatus != 2) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar32 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar32 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView3 = dVar32.f1602e;
                                                                                    str3 = "charge status changed to sleep out";
                                                                                }
                                                                                textView3.setText(str3);
                                                                                return;
                                                                            }
                                                                            return;
                                                                        case 1:
                                                                            int i1222 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_CHARGING.getType()) {
                                                                                int chargingStatus = dataSubscribeResult.getChargingStatus();
                                                                                if (chargingStatus == 1) {
                                                                                    c1.d dVar42 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar42 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar42.f1602e;
                                                                                    str4 = "charge status changed to start";
                                                                                } else if (chargingStatus == 2) {
                                                                                    c1.d dVar52 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar52 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar52.f1602e;
                                                                                    str4 = "charge status changed to quit";
                                                                                } else {
                                                                                    if (chargingStatus != 3) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar62 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar62 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView4 = dVar62.f1602e;
                                                                                    str4 = "charge status changed to finish";
                                                                                }
                                                                                textView4.setText(str4);
                                                                                return;
                                                                            }
                                                                            return;
                                                                        case 2:
                                                                            int i132 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "nodeId");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_CONNECTION.getType()) {
                                                                                if (dataSubscribeResult.getConnectedStatus() != 1) {
                                                                                    c1.d dVar72 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar72 != null) {
                                                                                        dVar72.f1602e.setText(u0.g("curNode ", str, " is disconnected"));
                                                                                        return;
                                                                                    } else {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                }
                                                                                c1.d dVar82 = statusSubscribeSampleActivity2.c;
                                                                                if (dVar82 == null) {
                                                                                    c3.b.h("binding");
                                                                                    throw null;
                                                                                }
                                                                                dVar82.f1602e.setText(u0.g("curNode ", str, " is connected"));
                                                                                Node node22 = statusSubscribeSampleActivity2.f1710e;
                                                                                if (c3.b.a(str, node22 != null ? node22.id : null)) {
                                                                                    return;
                                                                                }
                                                                                statusSubscribeSampleActivity2.a();
                                                                                return;
                                                                            }
                                                                            return;
                                                                        default:
                                                                            int i142 = StatusSubscribeSampleActivity.f1708f;
                                                                            c3.b.e(statusSubscribeSampleActivity2, "this$0");
                                                                            c3.b.e(str, "<anonymous parameter 0>");
                                                                            c3.b.e(dataItem, "dataItem");
                                                                            c3.b.e(dataSubscribeResult, "data");
                                                                            if (dataItem.getType() == DataItem.ITEM_WEARING.getType()) {
                                                                                int wearingStatus = dataSubscribeResult.getWearingStatus();
                                                                                if (wearingStatus == 1) {
                                                                                    c1.d dVar9 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar9 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView2 = dVar9.f1602e;
                                                                                    str2 = "wearing status changed to wearing on";
                                                                                } else {
                                                                                    if (wearingStatus != 2) {
                                                                                        return;
                                                                                    }
                                                                                    c1.d dVar10 = statusSubscribeSampleActivity2.c;
                                                                                    if (dVar10 == null) {
                                                                                        c3.b.h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    textView2 = dVar10.f1602e;
                                                                                    str2 = "wearing status changed to wearing out";
                                                                                }
                                                                                textView2.setText(str2);
                                                                                return;
                                                                            }
                                                                            return;
                                                                    }
                                                                }
                                                            })) != null && (addOnSuccessListener5 = subscribe2.addOnSuccessListener(new g(statusSubscribeSampleActivity, 12))) != null) {
                                                                addOnSuccessListener5.addOnFailureListener(new g(statusSubscribeSampleActivity, 13));
                                                                break;
                                                            }
                                                            break;
                                                        case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                                                            int i15 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node5 = statusSubscribeSampleActivity.f1710e;
                                                            if (node5 != null && (nodeApi6 = statusSubscribeSampleActivity.f1709d) != null && (unsubscribe2 = nodeApi6.unsubscribe(node5.id, DataItem.ITEM_CONNECTION)) != null && (addOnSuccessListener6 = unsubscribe2.addOnSuccessListener(new g(statusSubscribeSampleActivity, 6))) != null) {
                                                                addOnSuccessListener6.addOnFailureListener(new g(statusSubscribeSampleActivity, 7));
                                                                break;
                                                            }
                                                            break;
                                                        case 5:
                                                            int i16 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node6 = statusSubscribeSampleActivity.f1710e;
                                                            if (node6 != null && (nodeApi7 = statusSubscribeSampleActivity.f1709d) != null && (unsubscribe3 = nodeApi7.unsubscribe(node6.id, DataItem.ITEM_CHARGING)) != null && (addOnSuccessListener7 = unsubscribe3.addOnSuccessListener(new g(statusSubscribeSampleActivity, 16))) != null) {
                                                                addOnSuccessListener7.addOnFailureListener(new g(statusSubscribeSampleActivity, 17));
                                                                break;
                                                            }
                                                            break;
                                                        case 6:
                                                            int i17 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node7 = statusSubscribeSampleActivity.f1710e;
                                                            if (node7 != null && (nodeApi8 = statusSubscribeSampleActivity.f1709d) != null && (unsubscribe4 = nodeApi8.unsubscribe(node7.id, DataItem.ITEM_SLEEP)) != null && (addOnSuccessListener8 = unsubscribe4.addOnSuccessListener(new g(statusSubscribeSampleActivity, 14))) != null) {
                                                                addOnSuccessListener8.addOnFailureListener(new g(statusSubscribeSampleActivity, 15));
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            int i18 = StatusSubscribeSampleActivity.f1708f;
                                                            c3.b.e(statusSubscribeSampleActivity, "this$0");
                                                            Node node8 = statusSubscribeSampleActivity.f1710e;
                                                            if (node8 != null && (nodeApi = statusSubscribeSampleActivity.f1709d) != null && (unsubscribe = nodeApi.unsubscribe(node8.id, DataItem.ITEM_WEARING)) != null && (addOnSuccessListener = unsubscribe.addOnSuccessListener(new g(statusSubscribeSampleActivity, 2))) != null) {
                                                                addOnSuccessListener.addOnFailureListener(new g(statusSubscribeSampleActivity, 3));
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
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i5)));
    }
}
