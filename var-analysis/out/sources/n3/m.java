package n3;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class m extends b {

    /* renamed from: b, reason: collision with root package name */
    public int f3215b;
    public final q3.k c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f3216d;

    /* renamed from: e, reason: collision with root package name */
    public short f3217e;

    /* renamed from: f, reason: collision with root package name */
    public int f3218f;
    public final int[] g;

    /* renamed from: h, reason: collision with root package name */
    public int f3219h;

    /* renamed from: i, reason: collision with root package name */
    public int f3220i;

    /* renamed from: j, reason: collision with root package name */
    public final b f3221j;

    public m(q3.a aVar, boolean z3, h hVar) {
        this.c = aVar;
        this.f3216d = z3;
        this.f3221j = hVar;
        this.g = new int[4];
        e();
    }

    public m(q3.k kVar) {
        this.c = kVar;
        this.f3216d = false;
        this.f3221j = null;
        this.g = new int[4];
        e();
    }

    @Override // n3.b
    public final String a() {
        b bVar = this.f3221j;
        return bVar == null ? this.c.f3444d : bVar.a();
    }

    @Override // n3.b
    public final float b() {
        int i4 = this.f3218f;
        if (i4 <= 0) {
            return 0.01f;
        }
        float f4 = ((((this.g[3] * 1.0f) / i4) / this.c.c) * this.f3220i) / this.f3219h;
        if (f4 >= 1.0f) {
            return 0.99f;
        }
        return f4;
    }

    @Override // n3.b
    public final int c() {
        return this.f3215b;
    }

    @Override // n3.b
    public final int d(byte[] bArr, int i4) {
        int i5;
        int i6 = i4 + 0;
        for (int i7 = 0; i7 < i6; i7++) {
            int i8 = bArr[i7] & 255;
            q3.k kVar = this.c;
            short s3 = kVar.f3442a[i8];
            if (s3 < 250) {
                this.f3219h++;
            }
            if (s3 < 64) {
                this.f3220i++;
                short s4 = this.f3217e;
                if (s4 < 64) {
                    this.f3218f++;
                    byte[] bArr2 = kVar.f3443b;
                    boolean z3 = this.f3216d;
                    int[] iArr = this.g;
                    if (z3) {
                        byte b4 = bArr2[(s3 * 64) + s4];
                        iArr[b4] = iArr[b4] + 1;
                    } else {
                        byte b5 = bArr2[(s4 * 64) + s3];
                        iArr[b5] = iArr[b5] + 1;
                    }
                }
            }
            this.f3217e = s3;
        }
        if (this.f3215b == 1 && this.f3218f > 1024) {
            float b6 = b();
            if (b6 <= 0.95f) {
                i5 = b6 < 0.05f ? 3 : 2;
            }
            this.f3215b = i5;
        }
        return this.f3215b;
    }

    @Override // n3.b
    public final void e() {
        this.f3215b = 1;
        this.f3217e = (short) 255;
        for (int i4 = 0; i4 < 4; i4++) {
            this.g[i4] = 0;
        }
        this.f3218f = 0;
        this.f3219h = 0;
        this.f3220i = 0;
    }
}
