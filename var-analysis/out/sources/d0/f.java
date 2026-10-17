package d0;

import android.content.Context;
import d0.j;
import java.util.concurrent.Callable;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class f implements Callable<j.a> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f2323a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f2324b;
    public final /* synthetic */ e c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2325d;

    public f(String str, Context context, e eVar, int i4) {
        this.f2323a = str;
        this.f2324b = context;
        this.c = eVar;
        this.f2325d = i4;
    }

    @Override // java.util.concurrent.Callable
    public final j.a call() {
        return j.a(this.f2323a, this.f2324b, this.c, this.f2325d);
    }
}
