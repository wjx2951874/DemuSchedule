package l1;

import android.os.Handler;
import android.os.Looper;
import com.xiaomi.xms.wearable.message.MessageApi;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final Handler f2924a = new Handler(Looper.getMainLooper());

    public interface a {
        void a();

        void b();

        void onFailure(Exception exc);
    }

    public static void a(MessageApi messageApi, String str, byte[] bArr, a aVar) {
        if (bArr.length == 0) {
            aVar.onFailure(new IllegalArgumentException("Data is empty"));
        } else {
            messageApi.sendMessage(str, bArr).addOnSuccessListener(new f(aVar)).addOnFailureListener(new f(aVar));
        }
    }
}
