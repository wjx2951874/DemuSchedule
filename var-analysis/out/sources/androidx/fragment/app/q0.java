package androidx.fragment.app;

import androidx.fragment.app.s0;
import java.util.ArrayList;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class q0 implements Runnable {
    public final /* synthetic */ s0.a c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f1000d;

    public q0(s0 s0Var, s0.a aVar) {
        this.f1000d = s0Var;
        this.c = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList<s0.b> arrayList = this.f1000d.f1008b;
        s0.a aVar = this.c;
        if (arrayList.contains(aVar)) {
            u0.a(aVar.f1012a, aVar.c.G);
        }
    }
}
