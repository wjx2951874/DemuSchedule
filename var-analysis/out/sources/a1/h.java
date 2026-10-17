package a1;

import a1.h;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import com.xiaomi.xms.wearable.Wearable;
import com.xiaomi.xms.wearable.auth.AuthApi;
import com.xiaomi.xms.wearable.auth.Permission;
import com.xiaomi.xms.wearable.message.MessageApi;
import com.xiaomi.xms.wearable.node.Node;
import com.xiaomi.xms.wearable.node.NodeApi;
import com.xiaomi.xms.wearable.tasks.OnSuccessListener;
import com.xiaomi.xms.wearable.tasks.Task;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.function.BiFunction;
import l1.g;
import org.json.JSONObject;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class h {
    public static Context c;

    /* renamed from: d, reason: collision with root package name */
    public static NodeApi f25d;

    /* renamed from: e, reason: collision with root package name */
    public static MessageApi f26e;

    /* renamed from: f, reason: collision with root package name */
    public static AuthApi f27f;
    public static Node g;

    /* renamed from: h, reason: collision with root package name */
    public static boolean f28h;

    /* renamed from: i, reason: collision with root package name */
    public static boolean f29i;

    /* renamed from: a, reason: collision with root package name */
    public static final h f23a = new h();

    /* renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap<String, a> f24b = new ConcurrentHashMap<>();

    /* renamed from: j, reason: collision with root package name */
    public static final Handler f30j = new Handler(Looper.getMainLooper());

    /* renamed from: k, reason: collision with root package name */
    public static final CopyOnWriteArraySet<b> f31k = new CopyOnWriteArraySet<>();

    /* renamed from: l, reason: collision with root package name */
    public static final a1.b f32l = new a1.b(0);

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f33a;

        /* renamed from: b, reason: collision with root package name */
        public final byte[][] f34b;
        public int c;

        /* renamed from: d, reason: collision with root package name */
        public final long f35d;

        public a(int i4, byte[][] bArr) {
            long currentTimeMillis = System.currentTimeMillis();
            this.f33a = i4;
            this.f34b = bArr;
            this.c = 0;
            this.f35d = currentTimeMillis;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f33a == aVar.f33a && c3.b.a(this.f34b, aVar.f34b) && this.c == aVar.c && this.f35d == aVar.f35d;
        }

        public final int hashCode() {
            int hashCode = (((Arrays.hashCode(this.f34b) + (this.f33a * 31)) * 31) + this.c) * 31;
            long j4 = this.f35d;
            return hashCode + ((int) (j4 ^ (j4 >>> 32)));
        }

        public final String toString() {
            return "ChunkBuffer(total=" + this.f33a + ", parts=" + Arrays.toString(this.f34b) + ", count=" + this.c + ", timestamp=" + this.f35d + ')';
        }
    }

    public interface b {
        void a(String str);
    }

    public static final class c extends c3.c implements b3.a<Task<Void>> {
        public final /* synthetic */ MessageApi c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Node f36d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(MessageApi messageApi, Node node) {
            super(0);
            this.c = messageApi;
            this.f36d = node;
        }

        @Override // b3.a
        public final Task<Void> a() {
            File file = l1.b.f2912a;
            l1.b.e("WearMessageCenter", "旧监听器清理流程结束，开始重新注册", null);
            Node node = this.f36d;
            return this.c.addListener(node.id, h.f32l).addOnSuccessListener(new f(node)).addOnFailureListener(new a1.b(7));
        }
    }

    public static final class d implements g.a {
        @Override // l1.g.a
        public final void a() {
            File file = l1.b.f2912a;
            l1.b.e("WearMessageCenter", "消息发送成功", null);
        }

        @Override // l1.g.a
        public final void b() {
        }

        @Override // l1.g.a
        public final void onFailure(Exception exc) {
            File file = l1.b.f2912a;
            l1.b.c("WearMessageCenter", "消息发送失败", exc);
        }
    }

    public static void a() {
        Task<List<Node>> connectedNodes;
        Task<List<Node>> addOnSuccessListener;
        File file = l1.b.f2912a;
        l1.b.e("WearMessageCenter", "执行 ensureConnection 保活检查", null);
        if (c == null) {
            l1.b.g("WearMessageCenter", "WearMessageCenter 尚未初始化，跳过保活", null);
            return;
        }
        NodeApi nodeApi = f25d;
        if (nodeApi == null || (connectedNodes = nodeApi.getConnectedNodes()) == null || (addOnSuccessListener = connectedNodes.addOnSuccessListener(new a1.b(3))) == null) {
            return;
        }
        addOnSuccessListener.addOnFailureListener(new a1.b(4));
    }

    public static void b(final boolean z3) {
        final Node node = g;
        if (node == null) {
            return;
        }
        if (f28h) {
            e(z3);
            return;
        }
        AuthApi authApi = f27f;
        if (authApi == null) {
            return;
        }
        Permission[] permissionArr = {Permission.DEVICE_MANAGER, Permission.NOTIFY};
        File file = l1.b.f2912a;
        l1.b.e("WearMessageCenter", "检查穿戴权限中...", null);
        authApi.checkPermissions(node.id, permissionArr).addOnSuccessListener(new OnSuccessListener() { // from class: a1.e
            @Override // com.xiaomi.xms.wearable.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                boolean[] zArr = (boolean[]) obj;
                Node node2 = node;
                c3.b.e(node2, "$node");
                c3.b.d(zArr, "results");
                int length = zArr.length;
                boolean z4 = false;
                int i4 = 0;
                while (true) {
                    if (i4 >= length) {
                        z4 = true;
                        break;
                    } else {
                        if (!(zArr[i4])) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                }
                h hVar = h.f23a;
                if (!z4) {
                    hVar.getClass();
                    h.f(node2);
                    return;
                }
                h.f28h = true;
                File file2 = l1.b.f2912a;
                l1.b.e("WearMessageCenter", "已有必要权限", null);
                hVar.getClass();
                h.e(z3);
            }
        }).addOnFailureListener(new f(node));
    }

    /* JADX WARN: Type inference failed for: r2v6, types: [a1.d] */
    public static void c(JSONObject jSONObject) {
        final byte[] bytes;
        try {
            final String string = jSONObject.getString("id");
            final int i4 = jSONObject.getInt("i");
            final int i5 = jSONObject.getInt("t");
            String string2 = jSONObject.getString("d");
            c3.b.d(string, "id");
            if (!i3.g.v(string) && i5 > 0 && i4 >= 0 && i4 < i5) {
                if (c3.b.a(jSONObject.optString("e"), "b64")) {
                    bytes = Base64.decode(string2, 0);
                } else {
                    c3.b.d(string2, "d");
                    bytes = string2.getBytes(i3.a.f2744a);
                    c3.b.d(bytes, "this as java.lang.String).getBytes(charset)");
                }
                f24b.compute(string, new BiFunction() { // from class: a1.d
                    @Override // java.util.function.BiFunction
                    public final Object apply(Object obj, Object obj2) {
                        int i6 = i5;
                        int i7 = i4;
                        byte[] bArr = bytes;
                        String str = string;
                        h.a aVar = (h.a) obj2;
                        c3.b.e((String) obj, "<anonymous parameter 0>");
                        if (aVar == null) {
                            aVar = new h.a(i6, new byte[i6][]);
                        }
                        byte[][] bArr2 = aVar.f34b;
                        if (bArr2[i7] == null) {
                            bArr2[i7] = bArr;
                            aVar.c++;
                            File file = l1.b.f2912a;
                            l1.b.e("WearMessageCenter", "收到分片消息", "id=" + str + ", i=" + i7 + '/' + i6);
                        }
                        if (aVar.c != aVar.f33a) {
                            return aVar;
                        }
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        int i8 = 0;
                        for (byte[] bArr3 : aVar.f34b) {
                            if (bArr3 != null) {
                                byteArrayOutputStream.write(bArr3);
                            }
                        }
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        c3.b.d(byteArray, "out.toByteArray()");
                        String str2 = new String(byteArray, i3.a.f2744a);
                        File file2 = l1.b.f2912a;
                        l1.b.e("WearMessageCenter", "分片消息组装完成", "id=" + str + ", totalLength=" + str2.length());
                        h.f23a.getClass();
                        h.f30j.post(new c(i8, str2));
                        return null;
                    }
                });
                return;
            }
            File file = l1.b.f2912a;
            l1.b.g("WearMessageCenter", "收到非法分片，已忽略", "id=" + string + ", i=" + i4 + ", t=" + i5);
        } catch (Exception e4) {
            File file2 = l1.b.f2912a;
            l1.b.c("WearMessageCenter", "处理分片消息失败", e4);
        }
    }

    public static void d(Context context) {
        Task<List<Node>> connectedNodes;
        Task<List<Node>> addOnSuccessListener;
        if (c != null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        c = applicationContext;
        c3.b.c(applicationContext);
        f25d = Wearable.getNodeApi(applicationContext);
        f26e = Wearable.getMessageApi(applicationContext);
        f27f = Wearable.getAuthApi(applicationContext);
        File file = l1.b.f2912a;
        l1.b.e("WearMessageCenter", "初始化 WearMessageCenter，开始查找已连接设备", null);
        NodeApi nodeApi = f25d;
        if (nodeApi == null || (connectedNodes = nodeApi.getConnectedNodes()) == null || (addOnSuccessListener = connectedNodes.addOnSuccessListener(new a1.b(1))) == null) {
            return;
        }
        addOnSuccessListener.addOnFailureListener(new a1.b(2));
    }

    public static void e(boolean z3) {
        MessageApi messageApi;
        if (f29i && !z3) {
            File file = l1.b.f2912a;
            l1.b.e("WearMessageCenter", "监听器已注册，跳过", null);
            return;
        }
        Node node = g;
        if (node == null || (messageApi = f26e) == null) {
            return;
        }
        File file2 = l1.b.f2912a;
        l1.b.e("WearMessageCenter", "准备注册全局消息监听器 (force=" + z3 + ')', "nodeId=" + node.id);
        c cVar = new c(messageApi, node);
        Task<Void> removeListener = messageApi.removeListener(node.id);
        removeListener.addOnSuccessListener(new g(cVar));
        removeListener.addOnFailureListener(new g(cVar));
    }

    public static void f(Node node) {
        AuthApi authApi = f27f;
        if (authApi == null) {
            return;
        }
        authApi.requestPermission(node.id, Permission.DEVICE_MANAGER, Permission.NOTIFY).addOnSuccessListener(new a1.b(5)).addOnFailureListener(new a1.b(6));
    }

    public static void g(JSONObject jSONObject) {
        Node node = g;
        if (node == null) {
            File file = l1.b.f2912a;
            l1.b.g("WearMessageCenter", "发送失败：当前无已连接设备", null);
            return;
        }
        MessageApi messageApi = f26e;
        if (messageApi == null) {
            File file2 = l1.b.f2912a;
            l1.b.c("WearMessageCenter", "发送失败：MessageApi 为空", null);
            return;
        }
        String jSONObject2 = jSONObject.toString();
        c3.b.d(jSONObject2, "json.toString()");
        byte[] bytes = jSONObject2.getBytes(i3.a.f2744a);
        c3.b.d(bytes, "this as java.lang.String).getBytes(charset)");
        File file3 = l1.b.f2912a;
        l1.b.e("WearMessageCenter", "向手环发送消息", "length=" + bytes.length);
        Handler handler = l1.g.f2924a;
        String str = node.id;
        c3.b.d(str, "node.id");
        l1.g.a(messageApi, str, bytes, new d());
    }
}
