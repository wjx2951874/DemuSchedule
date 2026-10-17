package d0;

import android.content.Context;
import d0.j;
import java.util.concurrent.Callable;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class h implements Callable<j.a> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f2327a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f2328b;
    public final /* synthetic */ e c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2329d;

    public h(String str, Context context, e eVar, int i4) {
        this.f2327a = str;
        this.f2328b = context;
        this.c = eVar;
        this.f2329d = i4;
    }

    @Override // java.util.concurrent.Callable
    public final j.a call() {
        return j.a(this.f2327a, this.f2328b, this.c, this.f2329d);
    }
}
