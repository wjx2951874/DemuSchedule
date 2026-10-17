package n3;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class n extends b {

    /* renamed from: e, reason: collision with root package name */
    public static final r3.n f3222e = new r3.n();
    public int c;

    /* renamed from: d, reason: collision with root package name */
    public int f3224d = 0;

    /* renamed from: b, reason: collision with root package name */
    public final r3.b f3223b = new r3.b(f3222e);

    public n() {
        e();
    }

    @Override // n3.b
    public final String a() {
        return m3.a.f3029u;
    }

    @Override // n3.b
    public final float b() {
        float f4 = 0.99f;
        if (this.f3224d >= 6) {
            return 0.99f;
        }
        for (int i4 = 0; i4 < this.f3224d; i4++) {
            f4 *= 0.5f;
        }
        return 1.0f - f4;
    }

    @Override // n3.b
    public final int c() {
        return this.c;
    }

    @Override // n3.b
    public final int d(byte[] bArr, int i4) {
        int i5 = 0;
        int i6 = i4 + 0;
        while (true) {
            if (i5 >= i6) {
                break;
            }
            byte b4 = bArr[i5];
            r3.b bVar = this.f3223b;
            int a4 = bVar.a(b4);
            if (a4 == 1) {
                this.c = 3;
                break;
            }
            if (a4 == 2) {
                this.c = 2;
                break;
            }
            if (a4 == 0 && bVar.c >= 2) {
                this.f3224d++;
            }
            i5++;
        }
        if (this.c == 1 && b() > 0.95f) {
            this.c = 2;
        }
        return this.c;
    }

    @Override // n3.b
    public final void e() {
        this.f3223b.f3520b = 0;
        this.f3224d = 0;
        this.c = 1;
    }
}
