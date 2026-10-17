package androidx.fragment.app;

import androidx.fragment.app.s0;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class c implements Runnable {
    public final /* synthetic */ List c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0.b f872d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f873e;

    public c(l lVar, ArrayList arrayList, s0.b bVar) {
        this.f873e = lVar;
        this.c = arrayList;
        this.f872d = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List list = this.c;
        s0.b bVar = this.f872d;
        if (list.contains(bVar)) {
            list.remove(bVar);
            this.f873e.getClass();
            u0.a(bVar.f1012a, bVar.c.G);
        }
    }
}
