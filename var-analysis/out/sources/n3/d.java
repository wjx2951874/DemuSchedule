package n3;

import java.util.Arrays;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class d extends b {

    /* renamed from: f, reason: collision with root package name */
    public static final r3.d f3179f = new r3.d();
    public int c;

    /* renamed from: b, reason: collision with root package name */
    public final r3.b f3180b = new r3.b(f3179f);

    /* renamed from: d, reason: collision with root package name */
    public final p3.d f3181d = new p3.d();

    /* renamed from: e, reason: collision with root package name */
    public final byte[] f3182e = new byte[2];

    public d() {
        e();
    }

    @Override // n3.b
    public final String a() {
        return m3.a.f3020j;
    }

    @Override // n3.b
    public final float b() {
        return this.f3181d.a();
    }

    @Override // n3.b
    public final int c() {
        return this.c;
    }

    @Override // n3.b
    public final int d(byte[] bArr, int i4) {
        byte[] bArr2;
        p3.d dVar;
        int i5 = i4 + 0;
        int i6 = 0;
        while (true) {
            bArr2 = this.f3182e;
            dVar = this.f3181d;
            if (i6 >= i5) {
                break;
            }
            byte b4 = bArr[i6];
            r3.b bVar = this.f3180b;
            int a4 = bVar.a(b4);
            if (a4 == 1) {
                this.c = 3;
                break;
            }
            if (a4 == 2) {
                this.c = 2;
                break;
            }
            if (a4 == 0) {
                int i7 = bVar.c;
                if (i6 == 0) {
                    bArr2[1] = bArr[0];
                    dVar.c(bArr2, 0, i7);
                } else {
                    dVar.c(bArr, i6 - 1, i7);
                }
            }
            i6++;
        }
        bArr2[0] = bArr[i5 - 1];
        if (this.c == 1) {
            if ((dVar.f3294b > 1024) && b() > 0.95f) {
                this.c = 2;
            }
        }
        return this.c;
    }

    @Override // n3.b
    public final void e() {
        this.f3180b.f3520b = 0;
        this.c = 1;
        this.f3181d.d();
        Arrays.fill(this.f3182e, (byte) 0);
    }
}
