package n3;

import java.util.Arrays;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class c extends b {
    public static final r3.c g = new r3.c();
    public int c;

    /* renamed from: b, reason: collision with root package name */
    public final r3.b f3175b = new r3.b(g);

    /* renamed from: d, reason: collision with root package name */
    public final o3.a f3176d = new o3.a();

    /* renamed from: e, reason: collision with root package name */
    public final p3.c f3177e = new p3.c(0);

    /* renamed from: f, reason: collision with root package name */
    public final byte[] f3178f = new byte[2];

    public c() {
        e();
    }

    @Override // n3.b
    public final String a() {
        return m3.a.f3019i;
    }

    @Override // n3.b
    public final float b() {
        int i4 = this.f3176d.f3242b;
        return Math.max(i4 > 4 ? (i4 - r0.f3241a[0]) / i4 : -1.0f, this.f3177e.a());
    }

    @Override // n3.b
    public final int c() {
        return this.c;
    }

    @Override // n3.b
    public final int d(byte[] bArr, int i4) {
        o3.a aVar;
        byte[] bArr2;
        int i5 = i4 + 0;
        int i6 = 0;
        while (true) {
            aVar = this.f3176d;
            bArr2 = this.f3178f;
            if (i6 >= i5) {
                break;
            }
            byte b4 = bArr[i6];
            r3.b bVar = this.f3175b;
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
                p3.c cVar = this.f3177e;
                if (i6 == 0) {
                    bArr2[1] = bArr[0];
                    aVar.b(bArr2, 0, i7);
                    cVar.c(bArr2, 0, i7);
                } else {
                    int i8 = i6 - 1;
                    aVar.b(bArr, i8, i7);
                    cVar.c(bArr, i8, i7);
                }
            }
            i6++;
        }
        bArr2[0] = bArr[i5 - 1];
        if (this.c == 1) {
            if ((aVar.f3242b > 100) && b() > 0.95f) {
                this.c = 2;
            }
        }
        return this.c;
    }

    @Override // n3.b
    public final void e() {
        this.f3175b.f3520b = 0;
        this.c = 1;
        this.f3176d.c();
        this.f3177e.d();
        Arrays.fill(this.f3178f, (byte) 0);
    }
}
