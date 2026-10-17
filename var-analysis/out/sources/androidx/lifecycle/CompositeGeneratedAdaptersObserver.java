package androidx.lifecycle;

import androidx.lifecycle.d;
import java.util.HashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
class CompositeGeneratedAdaptersObserver implements f {

    /* renamed from: a, reason: collision with root package name */
    public final c[] f1058a;

    public CompositeGeneratedAdaptersObserver(c[] cVarArr) {
        this.f1058a = cVarArr;
    }

    @Override // androidx.lifecycle.f
    public final void c(h hVar, d.b bVar) {
        new HashMap();
        c[] cVarArr = this.f1058a;
        for (c cVar : cVarArr) {
            cVar.a();
        }
        for (c cVar2 : cVarArr) {
            cVar2.a();
        }
    }
}
