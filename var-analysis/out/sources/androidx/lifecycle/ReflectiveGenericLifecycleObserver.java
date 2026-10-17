package androidx.lifecycle;

import androidx.lifecycle.a;
import androidx.lifecycle.d;
import java.util.HashMap;
import java.util.List;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
class ReflectiveGenericLifecycleObserver implements f {

    /* renamed from: a, reason: collision with root package name */
    public final Object f1073a;

    /* renamed from: b, reason: collision with root package name */
    public final a.C0007a f1074b;

    public ReflectiveGenericLifecycleObserver(Object obj) {
        this.f1073a = obj;
        this.f1074b = a.c.b(obj.getClass());
    }

    @Override // androidx.lifecycle.f
    public final void c(h hVar, d.b bVar) {
        HashMap hashMap = this.f1074b.f1078a;
        List list = (List) hashMap.get(bVar);
        Object obj = this.f1073a;
        a.C0007a.a(list, hVar, bVar, obj);
        a.C0007a.a((List) hashMap.get(d.b.ON_ANY), hVar, bVar, obj);
    }
}
