package com.azuma.syclass.ui.sample;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.navigation.s;
import c3.b;
import com.azuma.syclass.ui.sample.PermissionSampleActivity;
import com.xiaomi.xms.wearable.Wearable;
import com.xiaomi.xms.wearable.auth.AuthApi;
import com.xiaomi.xms.wearable.auth.Permission;
import com.xiaomi.xms.wearable.node.Node;
import com.xiaomi.xms.wearable.node.NodeApi;
import com.xiaomi.xms.wearable.tasks.Task;
import java.util.List;
import p.c;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class PermissionSampleActivity extends Activity {
    public static final /* synthetic */ int g = 0;
    public c c;

    /* renamed from: d, reason: collision with root package name */
    public NodeApi f1702d;

    /* renamed from: e, reason: collision with root package name */
    public AuthApi f1703e;

    /* renamed from: f, reason: collision with root package name */
    public Node f1704f;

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
        this.f1702d = Wearable.getNodeApi(getApplicationContext());
        this.f1703e = Wearable.getAuthApi(getApplicationContext());
        final int i4 = 0;
        View inflate = getLayoutInflater().inflate(2131427359, (ViewGroup) null, false);
        int i5 = 2131230853;
        Button button = (Button) s.t(inflate, 2131230853);
        if (button != null) {
            i5 = 2131231100;
            Button button2 = (Button) s.t(inflate, 2131231100);
            if (button2 != null) {
                i5 = 2131231164;
                TextView textView = (TextView) s.t(inflate, 2131231164);
                if (textView != null) {
                    this.c = new c((LinearLayoutCompat) inflate, button, button2, textView);
                    setContentView((LinearLayoutCompat) a().f3256a);
                    ((Button) a().f3257b).setOnClickListener(new View.OnClickListener(this) { // from class: i1.d

                        /* renamed from: d, reason: collision with root package name */
                        public final /* synthetic */ PermissionSampleActivity f2674d;

                        {
                            this.f2674d = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            AuthApi authApi;
                            Task<Permission[]> requestPermission;
                            Task<Permission[]> addOnSuccessListener2;
                            Task<boolean[]> checkPermissions;
                            Task<boolean[]> addOnSuccessListener3;
                            int i6 = i4;
                            int i7 = 1;
                            PermissionSampleActivity permissionSampleActivity = this.f2674d;
                            switch (i6) {
                                case 0:
                                    int i8 = PermissionSampleActivity.g;
                                    c3.b.e(permissionSampleActivity, "this$0");
                                    Node node = permissionSampleActivity.f1704f;
                                    if (node != null) {
                                        Permission permission = Permission.DEVICE_MANAGER;
                                        c3.b.d(permission, "DEVICE_MANAGER");
                                        Permission permission2 = Permission.NOTIFY;
                                        c3.b.d(permission2, "NOTIFY");
                                        Permission[] permissionArr = {permission, permission2};
                                        AuthApi authApi2 = permissionSampleActivity.f1703e;
                                        if (authApi2 != null && (checkPermissions = authApi2.checkPermissions(node.id, permissionArr)) != null && (addOnSuccessListener3 = checkPermissions.addOnSuccessListener(new h1.e(i7, permissionArr, permissionSampleActivity))) != null) {
                                            addOnSuccessListener3.addOnFailureListener(new c(permissionSampleActivity, 4));
                                            break;
                                        }
                                    }
                                    break;
                                default:
                                    int i9 = PermissionSampleActivity.g;
                                    c3.b.e(permissionSampleActivity, "this$0");
                                    Node node2 = permissionSampleActivity.f1704f;
                                    if (node2 != null && (authApi = permissionSampleActivity.f1703e) != null && (requestPermission = authApi.requestPermission(node2.id, Permission.DEVICE_MANAGER, Permission.NOTIFY)) != null && (addOnSuccessListener2 = requestPermission.addOnSuccessListener(new c(permissionSampleActivity, 2))) != null) {
                                        addOnSuccessListener2.addOnFailureListener(new c(permissionSampleActivity, 3));
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    final int i6 = 1;
                    ((Button) a().c).setOnClickListener(new View.OnClickListener(this) { // from class: i1.d

                        /* renamed from: d, reason: collision with root package name */
                        public final /* synthetic */ PermissionSampleActivity f2674d;

                        {
                            this.f2674d = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            AuthApi authApi;
                            Task<Permission[]> requestPermission;
                            Task<Permission[]> addOnSuccessListener2;
                            Task<boolean[]> checkPermissions;
                            Task<boolean[]> addOnSuccessListener3;
                            int i62 = i6;
                            int i7 = 1;
                            PermissionSampleActivity permissionSampleActivity = this.f2674d;
                            switch (i62) {
                                case 0:
                                    int i8 = PermissionSampleActivity.g;
                                    c3.b.e(permissionSampleActivity, "this$0");
                                    Node node = permissionSampleActivity.f1704f;
                                    if (node != null) {
                                        Permission permission = Permission.DEVICE_MANAGER;
                                        c3.b.d(permission, "DEVICE_MANAGER");
                                        Permission permission2 = Permission.NOTIFY;
                                        c3.b.d(permission2, "NOTIFY");
                                        Permission[] permissionArr = {permission, permission2};
                                        AuthApi authApi2 = permissionSampleActivity.f1703e;
                                        if (authApi2 != null && (checkPermissions = authApi2.checkPermissions(node.id, permissionArr)) != null && (addOnSuccessListener3 = checkPermissions.addOnSuccessListener(new h1.e(i7, permissionArr, permissionSampleActivity))) != null) {
                                            addOnSuccessListener3.addOnFailureListener(new c(permissionSampleActivity, 4));
                                            break;
                                        }
                                    }
                                    break;
                                default:
                                    int i9 = PermissionSampleActivity.g;
                                    c3.b.e(permissionSampleActivity, "this$0");
                                    Node node2 = permissionSampleActivity.f1704f;
                                    if (node2 != null && (authApi = permissionSampleActivity.f1703e) != null && (requestPermission = authApi.requestPermission(node2.id, Permission.DEVICE_MANAGER, Permission.NOTIFY)) != null && (addOnSuccessListener2 = requestPermission.addOnSuccessListener(new c(permissionSampleActivity, 2))) != null) {
                                        addOnSuccessListener2.addOnFailureListener(new c(permissionSampleActivity, 3));
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    NodeApi nodeApi = this.f1702d;
                    if (nodeApi == null || (connectedNodes = nodeApi.getConnectedNodes()) == null || (addOnSuccessListener = connectedNodes.addOnSuccessListener(new i1.c(this, 0))) == null) {
                        return;
                    }
                    addOnSuccessListener.addOnFailureListener(new i1.c(this, 1));
                    return;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i5)));
    }
}
