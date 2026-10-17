package d0;

import android.os.Handler;
import androidx.navigation.s;
import d0.j;
import z.d;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final s f2316a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f2317b;

    public c(d.a aVar, Handler handler) {
        this.f2316a = aVar;
        this.f2317b = handler;
    }

    public final void a(j.a aVar) {
        int i4 = aVar.f2335b;
        boolean z3 = i4 == 0;
        Handler handler = this.f2317b;
        s sVar = this.f2316a;
        if (z3) {
            handler.post(new a(sVar, aVar.f2334a));
        } else {
            handler.post(new b(sVar, i4));
        }
    }
}
