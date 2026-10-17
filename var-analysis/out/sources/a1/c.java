package a1;

import a1.h;
import android.content.Context;
import android.os.Handler;
import android.util.Log;
import com.azuma.syclass.ui.message.MessageFragment;
import java.io.File;
import java.util.Iterator;
import l1.g;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f15d;

    public /* synthetic */ c(int i4, Object obj) {
        this.c = i4;
        this.f15d = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.c;
        Object obj = this.f15d;
        switch (i4) {
            case 0:
                String str = (String) obj;
                c3.b.e(str, "$text");
                Iterator<h.b> it = h.f31k.iterator();
                while (it.hasNext()) {
                    try {
                        it.next().a(str);
                    } catch (Exception e4) {
                        File file = l1.b.f2912a;
                        l1.b.c("WearMessageCenter", "分发消息到回调失败", e4);
                    }
                }
                break;
            case 1:
                MessageFragment.a aVar = (MessageFragment.a) obj;
                c3.b.e(aVar, "this$0");
                File file2 = l1.b.f2912a;
                StringBuilder sb = new StringBuilder("sessionId=");
                sb.append(aVar.f1686a);
                sb.append(", phase=");
                int i5 = MessageFragment.f1684b0;
                sb.append(MessageFragment.b.a(aVar.g));
                sb.append(", stepRetry=");
                sb.append(aVar.f1692i);
                l1.b.g(aVar.f1690f, "等待手环响应超时", sb.toString());
                aVar.e("等待手环响应超时");
                break;
            case 2:
                Context context = (Context) obj;
                File file3 = l1.b.f2912a;
                c3.b.e(context, "$context");
                try {
                    File file4 = new File(context.getFilesDir(), "log");
                    l1.b.f2912a = file4;
                    if (!file4.exists()) {
                        File file5 = l1.b.f2912a;
                        c3.b.c(file5);
                        file5.mkdirs();
                        StringBuilder sb2 = new StringBuilder("创建日志目录: ");
                        File file6 = l1.b.f2912a;
                        c3.b.c(file6);
                        sb2.append(file6.getAbsolutePath());
                        Log.d("Logger", sb2.toString());
                    }
                    File file7 = l1.b.f2912a;
                    l1.b.d();
                    l1.b.g = true;
                    l1.b.e("Logger", "日志系统初始化完成", null);
                    w2.a aVar2 = new w2.a();
                    aVar2.setDaemon(true);
                    aVar2.start();
                    break;
                } catch (Exception e5) {
                    Log.e("Logger", "初始化日志系统失败", e5);
                }
            default:
                g.a aVar3 = (g.a) obj;
                Handler handler = l1.g.f2924a;
                if (aVar3 != null) {
                    aVar3.b();
                }
                if (aVar3 != null) {
                    aVar3.a();
                    break;
                }
                break;
        }
    }
}
