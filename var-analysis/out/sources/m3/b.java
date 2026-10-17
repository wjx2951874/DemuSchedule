package m3;

import n3.f;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public int f3034a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f3035b;
    public boolean c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f3036d;

    /* renamed from: f, reason: collision with root package name */
    public byte f3038f;
    public String g;

    /* renamed from: e, reason: collision with root package name */
    public boolean f3037e = true;

    /* renamed from: i, reason: collision with root package name */
    public f f3040i = null;

    /* renamed from: h, reason: collision with root package name */
    public final n3.b[] f3039h = new n3.b[3];

    public b() {
        a();
    }

    public final void a() {
        int i4 = 0;
        this.f3035b = false;
        this.c = true;
        this.g = null;
        this.f3036d = false;
        this.f3034a = 1;
        this.f3038f = (byte) 0;
        f fVar = this.f3040i;
        if (fVar != null) {
            fVar.e();
        }
        while (true) {
            n3.b[] bVarArr = this.f3039h;
            if (i4 >= bVarArr.length) {
                return;
            }
            n3.b bVar = bVarArr[i4];
            if (bVar != null) {
                bVar.e();
            }
            i4++;
        }
    }
}
