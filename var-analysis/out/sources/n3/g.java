package n3;

import java.util.Arrays;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class g extends b {

    /* renamed from: f, reason: collision with root package name */
    public static final r3.f f3193f = new r3.f();
    public int c;

    /* renamed from: b, reason: collision with root package name */
    public final r3.b f3194b = new r3.b(f3193f);

    /* renamed from: d, reason: collision with root package name */
    public final p3.f f3195d = new p3.f();

    /* renamed from: e, reason: collision with root package name */
    public final byte[] f3196e = new byte[2];

    public g() {
        e();
    }

    @Override // n3.b
    public final String a() {
        return m3.a.f3018h;
    }

    @Override // n3.b
    public final float b() {
        return this.f3195d.a();
    }

    @Override // n3.b
    public final int c() {
        return this.c;
    }

    @Override // n3.b
    public final int d(byte[] bArr, int i4) {
        byte[] bArr2;
        p3.f fVar;
        int i5 = i4 + 0;
        int i6 = 0;
        while (true) {
            bArr2 = this.f3196e;
            fVar = this.f3195d;
            if (i6 >= i5) {
                break;
            }
            byte b4 = bArr[i6];
            r3.b bVar = this.f3194b;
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
                    fVar.c(bArr2, 0, i7);
                } else {
                    fVar.c(bArr, i6 - 1, i7);
                }
            }
            i6++;
        }
        bArr2[0] = bArr[i5 - 1];
        if (this.c == 1) {
            if ((fVar.f3294b > 1024) && b() > 0.95f) {
                this.c = 2;
            }
        }
        return this.c;
    }

    @Override // n3.b
    public final void e() {
        this.f3194b.f3520b = 0;
        this.c = 1;
        this.f3195d.d();
        Arrays.fill(this.f3196e, (byte) 0);
    }
}
