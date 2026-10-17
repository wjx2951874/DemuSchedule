package n3;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class f extends b {

    /* renamed from: f, reason: collision with root package name */
    public static final r3.g f3187f = new r3.g();
    public static final r3.h g = new r3.h();

    /* renamed from: h, reason: collision with root package name */
    public static final r3.i f3188h = new r3.i();

    /* renamed from: i, reason: collision with root package name */
    public static final r3.j f3189i = new r3.j();

    /* renamed from: b, reason: collision with root package name */
    public final r3.b[] f3190b = {new r3.b(f3187f), new r3.b(g), new r3.b(f3188h), new r3.b(f3189i)};
    public int c;

    /* renamed from: d, reason: collision with root package name */
    public int f3191d;

    /* renamed from: e, reason: collision with root package name */
    public String f3192e;

    public f() {
        e();
    }

    @Override // n3.b
    public final String a() {
        return this.f3192e;
    }

    @Override // n3.b
    public final float b() {
        return 0.99f;
    }

    @Override // n3.b
    public final int c() {
        return this.f3191d;
    }

    @Override // n3.b
    public final int d(byte[] bArr, int i4) {
        int i5 = i4 + 0;
        for (int i6 = 0; i6 < i5 && this.f3191d == 1; i6++) {
            for (int i7 = this.c - 1; i7 >= 0; i7--) {
                r3.b[] bVarArr = this.f3190b;
                int a4 = bVarArr[i7].a(bArr[i6]);
                if (a4 == 1) {
                    int i8 = this.c - 1;
                    this.c = i8;
                    if (i8 <= 0) {
                        this.f3191d = 3;
                        return 3;
                    }
                    if (i7 != i8) {
                        r3.b bVar = bVarArr[i8];
                        bVarArr[i8] = bVarArr[i7];
                        bVarArr[i7] = bVar;
                    }
                } else if (a4 == 2) {
                    this.f3191d = 2;
                    this.f3192e = bVarArr[i7].f3519a.f3543e;
                    return 2;
                }
            }
        }
        return this.f3191d;
    }

    @Override // n3.b
    public final void e() {
        this.f3191d = 1;
        int i4 = 0;
        while (true) {
            r3.b[] bVarArr = this.f3190b;
            if (i4 >= bVarArr.length) {
                this.c = bVarArr.length;
                this.f3192e = null;
                return;
            } else {
                bVarArr[i4].f3520b = 0;
                i4++;
            }
        }
    }
}
