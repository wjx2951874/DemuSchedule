package p;

import java.util.Arrays;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public boolean f3279a;

    /* renamed from: e, reason: collision with root package name */
    public float f3282e;

    /* renamed from: i, reason: collision with root package name */
    public int f3285i;

    /* renamed from: b, reason: collision with root package name */
    public int f3280b = -1;
    public int c = -1;

    /* renamed from: d, reason: collision with root package name */
    public int f3281d = 0;

    /* renamed from: f, reason: collision with root package name */
    public boolean f3283f = false;
    public final float[] g = new float[9];

    /* renamed from: h, reason: collision with root package name */
    public final float[] f3284h = new float[9];

    /* renamed from: j, reason: collision with root package name */
    public b[] f3286j = new b[16];

    /* renamed from: k, reason: collision with root package name */
    public int f3287k = 0;

    /* renamed from: l, reason: collision with root package name */
    public int f3288l = 0;

    public h(int i4) {
        this.f3285i = i4;
    }

    public final void a(b bVar) {
        int i4 = 0;
        while (true) {
            int i5 = this.f3287k;
            if (i4 >= i5) {
                b[] bVarArr = this.f3286j;
                if (i5 >= bVarArr.length) {
                    this.f3286j = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.f3286j;
                int i6 = this.f3287k;
                bVarArr2[i6] = bVar;
                this.f3287k = i6 + 1;
                return;
            }
            if (this.f3286j[i4] == bVar) {
                return;
            } else {
                i4++;
            }
        }
    }

    public final void b(b bVar) {
        int i4 = this.f3287k;
        int i5 = 0;
        while (i5 < i4) {
            if (this.f3286j[i5] == bVar) {
                while (i5 < i4 - 1) {
                    b[] bVarArr = this.f3286j;
                    int i6 = i5 + 1;
                    bVarArr[i5] = bVarArr[i6];
                    i5 = i6;
                }
                this.f3287k--;
                return;
            }
            i5++;
        }
    }

    public final void c() {
        this.f3285i = 5;
        this.f3281d = 0;
        this.f3280b = -1;
        this.c = -1;
        this.f3282e = 0.0f;
        this.f3283f = false;
        int i4 = this.f3287k;
        for (int i5 = 0; i5 < i4; i5++) {
            this.f3286j[i5] = null;
        }
        this.f3287k = 0;
        this.f3288l = 0;
        this.f3279a = false;
        Arrays.fill(this.f3284h, 0.0f);
    }

    public final void d(d dVar, float f4) {
        this.f3282e = f4;
        this.f3283f = true;
        int i4 = this.f3287k;
        this.c = -1;
        for (int i5 = 0; i5 < i4; i5++) {
            this.f3286j[i5].h(dVar, this, false);
        }
        this.f3287k = 0;
    }

    public final void e(d dVar, b bVar) {
        int i4 = this.f3287k;
        for (int i5 = 0; i5 < i4; i5++) {
            this.f3286j[i5].i(dVar, bVar, false);
        }
        this.f3287k = 0;
    }

    public final String toString() {
        return "" + this.f3280b;
    }
}
