package n3;

import java.nio.ByteBuffer;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class i extends b {

    /* renamed from: e, reason: collision with root package name */
    public static final byte[] f3201e = {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 1, 1, 1, 1, 1, 1, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 1, 1, 1, 1, 1, 1, 0, 1, 7, 1, 1, 1, 1, 1, 1, 5, 1, 5, 0, 5, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 7, 1, 7, 0, 7, 5, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 4, 4, 4, 4, 4, 4, 5, 5, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 4, 4, 4, 4, 4, 1, 4, 4, 4, 4, 4, 5, 5, 5, 6, 6, 6, 6, 6, 6, 7, 7, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 6, 6, 6, 6, 6, 1, 6, 6, 6, 6, 6, 7, 7, 7};

    /* renamed from: f, reason: collision with root package name */
    public static final byte[] f3202f = {0, 0, 0, 0, 0, 0, 0, 0, 0, 3, 3, 3, 3, 3, 3, 3, 0, 3, 3, 3, 3, 3, 3, 3, 0, 3, 3, 3, 1, 1, 3, 3, 0, 3, 3, 3, 1, 2, 1, 2, 0, 3, 3, 3, 3, 3, 3, 3, 0, 3, 1, 3, 1, 1, 1, 3, 0, 3, 1, 3, 1, 1, 3, 3};

    /* renamed from: b, reason: collision with root package name */
    public int f3203b;
    public byte c;

    /* renamed from: d, reason: collision with root package name */
    public final int[] f3204d = new int[4];

    public i() {
        e();
    }

    @Override // n3.b
    public final String a() {
        return m3.a.f3027r;
    }

    @Override // n3.b
    public final float b() {
        int[] iArr;
        float f4;
        if (this.f3203b == 3) {
            return 0.01f;
        }
        int i4 = 0;
        int i5 = 0;
        while (true) {
            iArr = this.f3204d;
            if (i4 >= iArr.length) {
                break;
            }
            i5 += iArr[i4];
            i4++;
        }
        if (i5 <= 0) {
            f4 = 0.0f;
        } else {
            float f5 = i5;
            f4 = ((iArr[3] * 1.0f) / f5) - ((iArr[1] * 20.0f) / f5);
        }
        return (f4 >= 0.0f ? f4 : 0.0f) * 0.5f;
    }

    @Override // n3.b
    public final int c() {
        return this.f3203b;
    }

    @Override // n3.b
    public final int d(byte[] bArr, int i4) {
        ByteBuffer allocate = ByteBuffer.allocate(i4);
        int i5 = 0;
        int i6 = i4 + 0;
        int i7 = 0;
        boolean z3 = false;
        int i8 = 0;
        while (true) {
            boolean z4 = true;
            if (i7 >= i6) {
                break;
            }
            byte b4 = bArr[i7];
            if (b4 == 62) {
                z3 = false;
            } else if (b4 == 60) {
                z3 = true;
            }
            if ((b4 & 128) == 0) {
                int i9 = b4 & 255;
                if (i9 >= 65 && ((i9 <= 90 || i9 >= 97) && i9 <= 122)) {
                    z4 = false;
                }
                if (z4) {
                    if (i7 > i8 && !z3) {
                        allocate.put(bArr, i8, i7 - i8);
                        allocate.put((byte) 32);
                    }
                    i8 = i7 + 1;
                }
            }
            i7++;
        }
        if (!z3 && i7 > i8) {
            allocate.put(bArr, i8, i7 - i8);
        }
        byte[] array = allocate.array();
        int position = allocate.position();
        while (true) {
            if (i5 >= position) {
                break;
            }
            byte b5 = f3201e[array[i5] & 255];
            byte b6 = f3202f[(this.c * 8) + b5];
            if (b6 == 0) {
                this.f3203b = 3;
                break;
            }
            int[] iArr = this.f3204d;
            iArr[b6] = iArr[b6] + 1;
            this.c = b5;
            i5++;
        }
        return this.f3203b;
    }

    @Override // n3.b
    public final void e() {
        this.f3203b = 1;
        this.c = (byte) 1;
        int i4 = 0;
        while (true) {
            int[] iArr = this.f3204d;
            if (i4 >= iArr.length) {
                return;
            }
            iArr[i4] = 0;
            i4++;
        }
    }
}
