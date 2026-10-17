package androidx.fragment.app;

import androidx.fragment.app.s0;
import java.util.ArrayList;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class r0 implements Runnable {
    public final /* synthetic */ s0.a c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f1006d;

    public r0(s0 s0Var, s0.a aVar) {
        this.f1006d = s0Var;
        this.c = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s0 s0Var = this.f1006d;
        ArrayList<s0.b> arrayList = s0Var.f1008b;
        s0.a aVar = this.c;
        arrayList.remove(aVar);
        s0Var.c.remove(aVar);
    }
}
