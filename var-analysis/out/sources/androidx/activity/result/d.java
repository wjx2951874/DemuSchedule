package androidx.activity.result;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class d extends c {
    public final /* synthetic */ String c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f73d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b.a f74e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f75f;

    public d(f fVar, String str, int i4, b.a aVar) {
        this.f75f = fVar;
        this.c = str;
        this.f73d = i4;
        this.f74e = aVar;
    }

    public final void m(Object obj) {
        f fVar = this.f75f;
        fVar.f80e.add(this.c);
        fVar.b(this.f73d, this.f74e, obj);
    }
}
