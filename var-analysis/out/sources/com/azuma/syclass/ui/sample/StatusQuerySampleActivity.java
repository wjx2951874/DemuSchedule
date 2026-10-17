package com.azuma.syclass.ui.sample;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.navigation.s;
import c1.c;
import c3.b;
import com.azuma.syclass.ui.sample.StatusQuerySampleActivity;
import com.xiaomi.xms.wearable.Wearable;
import com.xiaomi.xms.wearable.node.DataItem;
import com.xiaomi.xms.wearable.node.DataQueryResult;
import com.xiaomi.xms.wearable.node.Node;
import com.xiaomi.xms.wearable.node.NodeApi;
import com.xiaomi.xms.wearable.tasks.Task;
import i1.f;
import java.util.List;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class StatusQuerySampleActivity extends Activity {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f1705f = 0;
    public c c;

    /* renamed from: d, reason: collision with root package name */
    public NodeApi f1706d;

    /* renamed from: e, reason: collision with root package name */
    public Node f1707e;

    public final c a() {
        c cVar = this.c;
        if (cVar != null) {
            return cVar;
        }
        b.h("binding");
        throw null;
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        Task<List<Node>> connectedNodes;
        Task<List<Node>> addOnSuccessListener;
        super.onCreate(bundle);
        this.f1706d = Wearable.getNodeApi(getApplicationContext());
        final int i4 = 0;
        View inflate = getLayoutInflater().inflate(2131427360, (ViewGroup) null, false);
        int i5 = 2131231083;
        Button button = (Button) s.t(inflate, 2131231083);
        if (button != null) {
            i5 = 2131231084;
            Button button2 = (Button) s.t(inflate, 2131231084);
            if (button2 != null) {
                i5 = 2131231085;
                Button button3 = (Button) s.t(inflate, 2131231085);
                if (button3 != null) {
                    i5 = 2131231086;
                    Button button4 = (Button) s.t(inflate, 2131231086);
                    if (button4 != null) {
                        i5 = 2131231087;
                        Button button5 = (Button) s.t(inflate, 2131231087);
                        if (button5 != null) {
                            i5 = 2131231164;
                            TextView textView = (TextView) s.t(inflate, 2131231164);
                            if (textView != null) {
                                this.c = new c((LinearLayoutCompat) inflate, button, button2, button3, button4, button5, textView);
                                setContentView(a().f1594a);
                                a().c.setOnClickListener(new View.OnClickListener(this) { // from class: i1.e

                                    /* renamed from: d, reason: collision with root package name */
                                    public final /* synthetic */ StatusQuerySampleActivity f2675d;

                                    {
                                        this.f2675d = this;
                                    }

                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        NodeApi nodeApi;
                                        Task<DataQueryResult> query;
                                        Task<DataQueryResult> addOnSuccessListener2;
                                        NodeApi nodeApi2;
                                        Task<DataQueryResult> query2;
                                        Task<DataQueryResult> addOnSuccessListener3;
                                        NodeApi nodeApi3;
                                        Task<DataQueryResult> query3;
                                        Task<DataQueryResult> addOnSuccessListener4;
                                        NodeApi nodeApi4;
                                        Task<DataQueryResult> query4;
                                        Task<DataQueryResult> addOnSuccessListener5;
                                        NodeApi nodeApi5;
                                        Task<DataQueryResult> query5;
                                        Task<DataQueryResult> addOnSuccessListener6;
                                        int i6 = i4;
                                        StatusQuerySampleActivity statusQuerySampleActivity = this.f2675d;
                                        switch (i6) {
                                            case 0:
                                                int i7 = StatusQuerySampleActivity.f1705f;
                                                c3.b.e(statusQuerySampleActivity, "this$0");
                                                Node node = statusQuerySampleActivity.f1707e;
                                                if (node != null && (nodeApi2 = statusQuerySampleActivity.f1706d) != null && (query2 = nodeApi2.query(node.id, DataItem.ITEM_CONNECTION)) != null && (addOnSuccessListener3 = query2.addOnSuccessListener(new f(statusQuerySampleActivity, 4))) != null) {
                                                    addOnSuccessListener3.addOnFailureListener(new f(statusQuerySampleActivity, 5));
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                int i8 = StatusQuerySampleActivity.f1705f;
                                                c3.b.e(statusQuerySampleActivity, "this$0");
                                                Node node2 = statusQuerySampleActivity.f1707e;
                                                if (node2 != null && (nodeApi3 = statusQuerySampleActivity.f1706d) != null && (query3 = nodeApi3.query(node2.id, DataItem.ITEM_CHARGING)) != null && (addOnSuccessListener4 = query3.addOnSuccessListener(new f(statusQuerySampleActivity, 8))) != null) {
                                                    addOnSuccessListener4.addOnFailureListener(new f(statusQuerySampleActivity, 9));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                int i9 = StatusQuerySampleActivity.f1705f;
                                                c3.b.e(statusQuerySampleActivity, "this$0");
                                                Node node3 = statusQuerySampleActivity.f1707e;
                                                if (node3 != null && (nodeApi4 = statusQuerySampleActivity.f1706d) != null && (query4 = nodeApi4.query(node3.id, DataItem.ITEM_SLEEP)) != null && (addOnSuccessListener5 = query4.addOnSuccessListener(new f(statusQuerySampleActivity, 10))) != null) {
                                                    addOnSuccessListener5.addOnFailureListener(new f(statusQuerySampleActivity, 11));
                                                    break;
                                                }
                                                break;
                                            case 3:
                                                int i10 = StatusQuerySampleActivity.f1705f;
                                                c3.b.e(statusQuerySampleActivity, "this$0");
                                                Node node4 = statusQuerySampleActivity.f1707e;
                                                if (node4 != null && (nodeApi5 = statusQuerySampleActivity.f1706d) != null && (query5 = nodeApi5.query(node4.id, DataItem.ITEM_WEARING)) != null && (addOnSuccessListener6 = query5.addOnSuccessListener(new f(statusQuerySampleActivity, 2))) != null) {
                                                    addOnSuccessListener6.addOnFailureListener(new f(statusQuerySampleActivity, 3));
                                                    break;
                                                }
                                                break;
                                            default:
                                                int i11 = StatusQuerySampleActivity.f1705f;
                                                c3.b.e(statusQuerySampleActivity, "this$0");
                                                Node node5 = statusQuerySampleActivity.f1707e;
                                                if (node5 != null && (nodeApi = statusQuerySampleActivity.f1706d) != null && (query = nodeApi.query(node5.id, DataItem.ITEM_BATTERY)) != null && (addOnSuccessListener2 = query.addOnSuccessListener(new f(statusQuerySampleActivity, 6))) != null) {
                                                    addOnSuccessListener2.addOnFailureListener(new f(statusQuerySampleActivity, 7));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                final int i6 = 1;
                                a().f1595b.setOnClickListener(new View.OnClickListener(this) { // from class: i1.e

                                    /* renamed from: d, reason: collision with root package name */
                                    public final /* synthetic */ StatusQuerySampleActivity f2675d;

                                    {
                                        this.f2675d = this;
                                    }

                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        NodeApi nodeApi;
                                        Task<DataQueryResult> query;
                                        Task<DataQueryResult> addOnSuccessListener2;
                                        NodeApi nodeApi2;
                                        Task<DataQueryResult> query2;
                                        Task<DataQueryResult> addOnSuccessListener3;
                                        NodeApi nodeApi3;
                                        Task<DataQueryResult> query3;
                                        Task<DataQueryResult> addOnSuccessListener4;
                                        NodeApi nodeApi4;
                                        Task<DataQueryResult> query4;
                                        Task<DataQueryResult> addOnSuccessListener5;
                                        NodeApi nodeApi5;
                                        Task<DataQueryResult> query5;
                                        Task<DataQueryResult> addOnSuccessListener6;
                                        int i62 = i6;
                                        StatusQuerySampleActivity statusQuerySampleActivity = this.f2675d;
                                        switch (i62) {
                                            case 0:
                                                int i7 = StatusQuerySampleActivity.f1705f;
                                                c3.b.e(statusQuerySampleActivity, "this$0");
                                                Node node = statusQuerySampleActivity.f1707e;
                                                if (node != null && (nodeApi2 = statusQuerySampleActivity.f1706d) != null && (query2 = nodeApi2.query(node.id, DataItem.ITEM_CONNECTION)) != null && (addOnSuccessListener3 = query2.addOnSuccessListener(new f(statusQuerySampleActivity, 4))) != null) {
                                                    addOnSuccessListener3.addOnFailureListener(new f(statusQuerySampleActivity, 5));
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                int i8 = StatusQuerySampleActivity.f1705f;
                                                c3.b.e(statusQuerySampleActivity, "this$0");
                                                Node node2 = statusQuerySampleActivity.f1707e;
                                                if (node2 != null && (nodeApi3 = statusQuerySampleActivity.f1706d) != null && (query3 = nodeApi3.query(node2.id, DataItem.ITEM_CHARGING)) != null && (addOnSuccessListener4 = query3.addOnSuccessListener(new f(statusQuerySampleActivity, 8))) != null) {
                                                    addOnSuccessListener4.addOnFailureListener(new f(statusQuerySampleActivity, 9));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                int i9 = StatusQuerySampleActivity.f1705f;
                                                c3.b.e(statusQuerySampleActivity, "this$0");
                                                Node node3 = statusQuerySampleActivity.f1707e;
                                                if (node3 != null && (nodeApi4 = statusQuerySampleActivity.f1706d) != null && (query4 = nodeApi4.query(node3.id, DataItem.ITEM_SLEEP)) != null && (addOnSuccessListener5 = query4.addOnSuccessListener(new f(statusQuerySampleActivity, 10))) != null) {
                                                    addOnSuccessListener5.addOnFailureListener(new f(statusQuerySampleActivity, 11));
                                                    break;
                                                }
                                                break;
                                            case 3:
                                                int i10 = StatusQuerySampleActivity.f1705f;
                                                c3.b.e(statusQuerySampleActivity, "this$0");
                                                Node node4 = statusQuerySampleActivity.f1707e;
                                                if (node4 != null && (nodeApi5 = statusQuerySampleActivity.f1706d) != null && (query5 = nodeApi5.query(node4.id, DataItem.ITEM_WEARING)) != null && (addOnSuccessListener6 = query5.addOnSuccessListener(new f(statusQuerySampleActivity, 2))) != null) {
                                                    addOnSuccessListener6.addOnFailureListener(new f(statusQuerySampleActivity, 3));
                                                    break;
                                                }
                                                break;
                                            default:
                                                int i11 = StatusQuerySampleActivity.f1705f;
                                                c3.b.e(statusQuerySampleActivity, "this$0");
                                                Node node5 = statusQuerySampleActivity.f1707e;
                                                if (node5 != null && (nodeApi = statusQuerySampleActivity.f1706d) != null && (query = nodeApi.query(node5.id, DataItem.ITEM_BATTERY)) != null && (addOnSuccessListener2 = query.addOnSuccessListener(new f(statusQuerySampleActivity, 6))) != null) {
                                                    addOnSuccessListener2.addOnFailureListener(new f(statusQuerySampleActivity, 7));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                final int i7 = 2;
                                a().f1596d.setOnClickListener(new View.OnClickListener(this) { // from class: i1.e

                                    /* renamed from: d, reason: collision with root package name */
                                    public final /* synthetic */ StatusQuerySampleActivity f2675d;

                                    {
                                        this.f2675d = this;
                                    }

                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        NodeApi nodeApi;
                                        Task<DataQueryResult> query;
                                        Task<DataQueryResult> addOnSuccessListener2;
                                        NodeApi nodeApi2;
                                        Task<DataQueryResult> query2;
                                        Task<DataQueryResult> addOnSuccessListener3;
                                        NodeApi nodeApi3;
                                        Task<DataQueryResult> query3;
                                        Task<DataQueryResult> addOnSuccessListener4;
                                        NodeApi nodeApi4;
                                        Task<DataQueryResult> query4;
                                        Task<DataQueryResult> addOnSuccessListener5;
                                        NodeApi nodeApi5;
                                        Task<DataQueryResult> query5;
                                        Task<DataQueryResult> addOnSuccessListener6;
                                        int i62 = i7;
                                        StatusQuerySampleActivity statusQuerySampleActivity = this.f2675d;
                                        switch (i62) {
                                            case 0:
                                                int i72 = StatusQuerySampleActivity.f1705f;
                                                c3.b.e(statusQuerySampleActivity, "this$0");
                                                Node node = statusQuerySampleActivity.f1707e;
                                                if (node != null && (nodeApi2 = statusQuerySampleActivity.f1706d) != null && (query2 = nodeApi2.query(node.id, DataItem.ITEM_CONNECTION)) != null && (addOnSuccessListener3 = query2.addOnSuccessListener(new f(statusQuerySampleActivity, 4))) != null) {
                                                    addOnSuccessListener3.addOnFailureListener(new f(statusQuerySampleActivity, 5));
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                int i8 = StatusQuerySampleActivity.f1705f;
                                                c3.b.e(statusQuerySampleActivity, "this$0");
                                                Node node2 = statusQuerySampleActivity.f1707e;
                                                if (node2 != null && (nodeApi3 = statusQuerySampleActivity.f1706d) != null && (query3 = nodeApi3.query(node2.id, DataItem.ITEM_CHARGING)) != null && (addOnSuccessListener4 = query3.addOnSuccessListener(new f(statusQuerySampleActivity, 8))) != null) {
                                                    addOnSuccessListener4.addOnFailureListener(new f(statusQuerySampleActivity, 9));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                int i9 = StatusQuerySampleActivity.f1705f;
                                                c3.b.e(statusQuerySampleActivity, "this$0");
                                                Node node3 = statusQuerySampleActivity.f1707e;
                                                if (node3 != null && (nodeApi4 = statusQuerySampleActivity.f1706d) != null && (query4 = nodeApi4.query(node3.id, DataItem.ITEM_SLEEP)) != null && (addOnSuccessListener5 = query4.addOnSuccessListener(new f(statusQuerySampleActivity, 10))) != null) {
                                                    addOnSuccessListener5.addOnFailureListener(new f(statusQuerySampleActivity, 11));
                                                    break;
                                                }
                                                break;
                                            case 3:
                                                int i10 = StatusQuerySampleActivity.f1705f;
                                                c3.b.e(statusQuerySampleActivity, "this$0");
                                                Node node4 = statusQuerySampleActivity.f1707e;
                                                if (node4 != null && (nodeApi5 = statusQuerySampleActivity.f1706d) != null && (query5 = nodeApi5.query(node4.id, DataItem.ITEM_WEARING)) != null && (addOnSuccessListener6 = query5.addOnSuccessListener(new f(statusQuerySampleActivity, 2))) != null) {
                                                    addOnSuccessListener6.addOnFailureListener(new f(statusQuerySampleActivity, 3));
                                                    break;
                                                }
                                                break;
                                            default:
                                                int i11 = StatusQuerySampleActivity.f1705f;
                                                c3.b.e(statusQuerySampleActivity, "this$0");
                                                Node node5 = statusQuerySampleActivity.f1707e;
                                                if (node5 != null && (nodeApi = statusQuerySampleActivity.f1706d) != null && (query = nodeApi.query(node5.id, DataItem.ITEM_BATTERY)) != null && (addOnSuccessListener2 = query.addOnSuccessListener(new f(statusQuerySampleActivity, 6))) != null) {
                                                    addOnSuccessListener2.addOnFailureListener(new f(statusQuerySampleActivity, 7));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                final int i8 = 3;
                                a().f1598f.setOnClickListener(new View.OnClickListener(this) { // from class: i1.e

                                    /* renamed from: d, reason: collision with root package name */
                                    public final /* synthetic */ StatusQuerySampleActivity f2675d;

                                    {
                                        this.f2675d = this;
                                    }

                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        NodeApi nodeApi;
                                        Task<DataQueryResult> query;
                                        Task<DataQueryResult> addOnSuccessListener2;
                                        NodeApi nodeApi2;
                                        Task<DataQueryResult> query2;
                                        Task<DataQueryResult> addOnSuccessListener3;
                                        NodeApi nodeApi3;
                                        Task<DataQueryResult> query3;
                                        Task<DataQueryResult> addOnSuccessListener4;
                                        NodeApi nodeApi4;
                                        Task<DataQueryResult> query4;
                                        Task<DataQueryResult> addOnSuccessListener5;
                                        NodeApi nodeApi5;
                                        Task<DataQueryResult> query5;
                                        Task<DataQueryResult> addOnSuccessListener6;
                                        int i62 = i8;
                                        StatusQuerySampleActivity statusQuerySampleActivity = this.f2675d;
                                        switch (i62) {
                                            case 0:
                                                int i72 = StatusQuerySampleActivity.f1705f;
                                                c3.b.e(statusQuerySampleActivity, "this$0");
                                                Node node = statusQuerySampleActivity.f1707e;
                                                if (node != null && (nodeApi2 = statusQuerySampleActivity.f1706d) != null && (query2 = nodeApi2.query(node.id, DataItem.ITEM_CONNECTION)) != null && (addOnSuccessListener3 = query2.addOnSuccessListener(new f(statusQuerySampleActivity, 4))) != null) {
                                                    addOnSuccessListener3.addOnFailureListener(new f(statusQuerySampleActivity, 5));
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                int i82 = StatusQuerySampleActivity.f1705f;
                                                c3.b.e(statusQuerySampleActivity, "this$0");
                                                Node node2 = statusQuerySampleActivity.f1707e;
                                                if (node2 != null && (nodeApi3 = statusQuerySampleActivity.f1706d) != null && (query3 = nodeApi3.query(node2.id, DataItem.ITEM_CHARGING)) != null && (addOnSuccessListener4 = query3.addOnSuccessListener(new f(statusQuerySampleActivity, 8))) != null) {
                                                    addOnSuccessListener4.addOnFailureListener(new f(statusQuerySampleActivity, 9));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                int i9 = StatusQuerySampleActivity.f1705f;
                                                c3.b.e(statusQuerySampleActivity, "this$0");
                                                Node node3 = statusQuerySampleActivity.f1707e;
                                                if (node3 != null && (nodeApi4 = statusQuerySampleActivity.f1706d) != null && (query4 = nodeApi4.query(node3.id, DataItem.ITEM_SLEEP)) != null && (addOnSuccessListener5 = query4.addOnSuccessListener(new f(statusQuerySampleActivity, 10))) != null) {
                                                    addOnSuccessListener5.addOnFailureListener(new f(statusQuerySampleActivity, 11));
                                                    break;
                                                }
                                                break;
                                            case 3:
                                                int i10 = StatusQuerySampleActivity.f1705f;
                                                c3.b.e(statusQuerySampleActivity, "this$0");
                                                Node node4 = statusQuerySampleActivity.f1707e;
                                                if (node4 != null && (nodeApi5 = statusQuerySampleActivity.f1706d) != null && (query5 = nodeApi5.query(node4.id, DataItem.ITEM_WEARING)) != null && (addOnSuccessListener6 = query5.addOnSuccessListener(new f(statusQuerySampleActivity, 2))) != null) {
                                                    addOnSuccessListener6.addOnFailureListener(new f(statusQuerySampleActivity, 3));
                                                    break;
                                                }
                                                break;
                                            default:
                                                int i11 = StatusQuerySampleActivity.f1705f;
                                                c3.b.e(statusQuerySampleActivity, "this$0");
                                                Node node5 = statusQuerySampleActivity.f1707e;
                                                if (node5 != null && (nodeApi = statusQuerySampleActivity.f1706d) != null && (query = nodeApi.query(node5.id, DataItem.ITEM_BATTERY)) != null && (addOnSuccessListener2 = query.addOnSuccessListener(new f(statusQuerySampleActivity, 6))) != null) {
                                                    addOnSuccessListener2.addOnFailureListener(new f(statusQuerySampleActivity, 7));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                final int i9 = 4;
                                a().f1597e.setOnClickListener(new View.OnClickListener(this) { // from class: i1.e

                                    /* renamed from: d, reason: collision with root package name */
                                    public final /* synthetic */ StatusQuerySampleActivity f2675d;

                                    {
                                        this.f2675d = this;
                                    }

                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        NodeApi nodeApi;
                                        Task<DataQueryResult> query;
                                        Task<DataQueryResult> addOnSuccessListener2;
                                        NodeApi nodeApi2;
                                        Task<DataQueryResult> query2;
                                        Task<DataQueryResult> addOnSuccessListener3;
                                        NodeApi nodeApi3;
                                        Task<DataQueryResult> query3;
                                        Task<DataQueryResult> addOnSuccessListener4;
                                        NodeApi nodeApi4;
                                        Task<DataQueryResult> query4;
                                        Task<DataQueryResult> addOnSuccessListener5;
                                        NodeApi nodeApi5;
                                        Task<DataQueryResult> query5;
                                        Task<DataQueryResult> addOnSuccessListener6;
                                        int i62 = i9;
                                        StatusQuerySampleActivity statusQuerySampleActivity = this.f2675d;
                                        switch (i62) {
                                            case 0:
                                                int i72 = StatusQuerySampleActivity.f1705f;
                                                c3.b.e(statusQuerySampleActivity, "this$0");
                                                Node node = statusQuerySampleActivity.f1707e;
                                                if (node != null && (nodeApi2 = statusQuerySampleActivity.f1706d) != null && (query2 = nodeApi2.query(node.id, DataItem.ITEM_CONNECTION)) != null && (addOnSuccessListener3 = query2.addOnSuccessListener(new f(statusQuerySampleActivity, 4))) != null) {
                                                    addOnSuccessListener3.addOnFailureListener(new f(statusQuerySampleActivity, 5));
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                int i82 = StatusQuerySampleActivity.f1705f;
                                                c3.b.e(statusQuerySampleActivity, "this$0");
                                                Node node2 = statusQuerySampleActivity.f1707e;
                                                if (node2 != null && (nodeApi3 = statusQuerySampleActivity.f1706d) != null && (query3 = nodeApi3.query(node2.id, DataItem.ITEM_CHARGING)) != null && (addOnSuccessListener4 = query3.addOnSuccessListener(new f(statusQuerySampleActivity, 8))) != null) {
                                                    addOnSuccessListener4.addOnFailureListener(new f(statusQuerySampleActivity, 9));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                int i92 = StatusQuerySampleActivity.f1705f;
                                                c3.b.e(statusQuerySampleActivity, "this$0");
                                                Node node3 = statusQuerySampleActivity.f1707e;
                                                if (node3 != null && (nodeApi4 = statusQuerySampleActivity.f1706d) != null && (query4 = nodeApi4.query(node3.id, DataItem.ITEM_SLEEP)) != null && (addOnSuccessListener5 = query4.addOnSuccessListener(new f(statusQuerySampleActivity, 10))) != null) {
                                                    addOnSuccessListener5.addOnFailureListener(new f(statusQuerySampleActivity, 11));
                                                    break;
                                                }
                                                break;
                                            case 3:
                                                int i10 = StatusQuerySampleActivity.f1705f;
                                                c3.b.e(statusQuerySampleActivity, "this$0");
                                                Node node4 = statusQuerySampleActivity.f1707e;
                                                if (node4 != null && (nodeApi5 = statusQuerySampleActivity.f1706d) != null && (query5 = nodeApi5.query(node4.id, DataItem.ITEM_WEARING)) != null && (addOnSuccessListener6 = query5.addOnSuccessListener(new f(statusQuerySampleActivity, 2))) != null) {
                                                    addOnSuccessListener6.addOnFailureListener(new f(statusQuerySampleActivity, 3));
                                                    break;
                                                }
                                                break;
                                            default:
                                                int i11 = StatusQuerySampleActivity.f1705f;
                                                c3.b.e(statusQuerySampleActivity, "this$0");
                                                Node node5 = statusQuerySampleActivity.f1707e;
                                                if (node5 != null && (nodeApi = statusQuerySampleActivity.f1706d) != null && (query = nodeApi.query(node5.id, DataItem.ITEM_BATTERY)) != null && (addOnSuccessListener2 = query.addOnSuccessListener(new f(statusQuerySampleActivity, 6))) != null) {
                                                    addOnSuccessListener2.addOnFailureListener(new f(statusQuerySampleActivity, 7));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                NodeApi nodeApi = this.f1706d;
                                if (nodeApi == null || (connectedNodes = nodeApi.getConnectedNodes()) == null || (addOnSuccessListener = connectedNodes.addOnSuccessListener(new f(this, 0))) == null) {
                                    return;
                                }
                                addOnSuccessListener.addOnFailureListener(new f(this, 1));
                                return;
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i5)));
    }
}
