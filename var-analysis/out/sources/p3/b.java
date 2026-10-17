package p3;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public int f3293a;

    /* renamed from: b, reason: collision with root package name */
    public int f3294b;
    public int[] c;

    /* renamed from: d, reason: collision with root package name */
    public float f3295d;

    public b() {
        d();
    }

    public final float a() {
        int i4;
        int i5 = this.f3294b;
        if (i5 <= 0 || (i4 = this.f3293a) <= 4) {
            return 0.01f;
        }
        if (i5 != i4) {
            float f4 = i4 / ((i5 - i4) * this.f3295d);
            if (f4 < 0.99f) {
                return f4;
            }
        }
        return 0.99f;
    }

    public abstract int b(byte[] bArr, int i4);

    public final void c(byte[] bArr, int i4, int i5) {
        int b4 = i5 == 2 ? b(bArr, i4) : -1;
        if (b4 >= 0) {
            this.f3294b++;
            int[] iArr = this.c;
            if (b4 >= iArr.length || 512 <= iArr[b4]) {
                return;
            }
            this.f3293a++;
        }
    }

    public final void d() {
        this.f3294b = 0;
        this.f3293a = 0;
    }
}
