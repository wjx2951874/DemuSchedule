package n3;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class h extends b {

    /* renamed from: b, reason: collision with root package name */
    public int f3197b;
    public int c;

    /* renamed from: d, reason: collision with root package name */
    public byte f3198d;

    /* renamed from: e, reason: collision with root package name */
    public byte f3199e;

    /* renamed from: f, reason: collision with root package name */
    public b f3200f = null;
    public b g = null;

    public h() {
        e();
    }

    @Override // n3.b
    public final String a() {
        int i4 = this.f3197b - this.c;
        if (i4 >= 5) {
            return m3.a.t;
        }
        if (i4 <= -5) {
            return m3.a.f3017f;
        }
        float b4 = this.f3200f.b() - this.g.b();
        if (b4 > 0.01f) {
            return m3.a.t;
        }
        if (b4 >= -0.01f && i4 >= 0) {
            return m3.a.t;
        }
        return m3.a.f3017f;
    }

    @Override // n3.b
    public final float b() {
        return 0.0f;
    }

    @Override // n3.b
    public final int c() {
        return (this.f3200f.c() == 3 && this.g.c() == 3) ? 3 : 1;
    }

    @Override // n3.b
    public final int d(byte[] bArr, int i4) {
        if (c() == 3) {
            return 3;
        }
        int i5 = i4 + 0;
        for (int i6 = 0; i6 < i5; i6++) {
            byte b4 = bArr[i6];
            byte b5 = this.f3199e;
            if (b4 == 32) {
                if (b5 != 32) {
                    byte b6 = this.f3198d;
                    int i7 = b6 & 255;
                    if (i7 == 234 || i7 == 237 || i7 == 239 || i7 == 243 || i7 == 245) {
                        this.f3197b++;
                    } else {
                        int i8 = b6 & 255;
                        if (!(i8 == 235 || i8 == 238 || i8 == 240 || i8 == 244)) {
                        }
                        this.c++;
                    }
                }
            } else if (b5 == 32) {
                int i9 = this.f3198d & 255;
                if (i9 == 234 || i9 == 237 || i9 == 239 || i9 == 243 || i9 == 245) {
                    if (b4 == 32) {
                    }
                    this.c++;
                }
            }
            this.f3199e = this.f3198d;
            this.f3198d = b4;
        }
        return 1;
    }

    @Override // n3.b
    public final void e() {
        this.f3197b = 0;
        this.c = 0;
        this.f3198d = (byte) 32;
        this.f3199e = (byte) 32;
    }
}
