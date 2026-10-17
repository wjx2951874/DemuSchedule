package androidx.activity;

import androidx.activity.ComponentActivity;
import androidx.activity.result.f;
import b.a;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a.C0015a f63d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ComponentActivity.b f64e;

    public b(ComponentActivity.b bVar, int i4, a.C0015a c0015a) {
        this.f64e = bVar;
        this.c = i4;
        this.f63d = c0015a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        androidx.activity.result.b<O> bVar;
        T t = this.f63d.f1562a;
        ComponentActivity.b bVar2 = this.f64e;
        String str = (String) bVar2.f78b.get(Integer.valueOf(this.c));
        if (str == null) {
            return;
        }
        bVar2.f80e.remove(str);
        f.a aVar = (f.a) bVar2.f81f.get(str);
        if (aVar != null && (bVar = aVar.f83a) != 0) {
            bVar.a(t);
        } else {
            bVar2.f82h.remove(str);
            bVar2.g.put(str, t);
        }
    }
}
