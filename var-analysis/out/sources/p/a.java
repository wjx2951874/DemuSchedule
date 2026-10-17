package p;

import java.util.Arrays;
import p.b;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a implements b.a {

    /* renamed from: b, reason: collision with root package name */
    public final b f3245b;
    public final c c;

    /* renamed from: a, reason: collision with root package name */
    public int f3244a = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f3246d = 8;

    /* renamed from: e, reason: collision with root package name */
    public int[] f3247e = new int[8];

    /* renamed from: f, reason: collision with root package name */
    public int[] f3248f = new int[8];
    public float[] g = new float[8];

    /* renamed from: h, reason: collision with root package name */
    public int f3249h = -1;

    /* renamed from: i, reason: collision with root package name */
    public int f3250i = -1;

    /* renamed from: j, reason: collision with root package name */
    public boolean f3251j = false;

    public a(b bVar, c cVar) {
        this.f3245b = bVar;
        this.c = cVar;
    }

    @Override // p.b.a
    public final float a(int i4) {
        int i5 = this.f3249h;
        for (int i6 = 0; i5 != -1 && i6 < this.f3244a; i6++) {
            if (i6 == i4) {
                return this.g[i5];
            }
            i5 = this.f3248f[i5];
        }
        return 0.0f;
    }

    @Override // p.b.a
    public final float b(b bVar, boolean z3) {
        float e4 = e(bVar.f3252a);
        c(bVar.f3252a, z3);
        b.a aVar = bVar.f3254d;
        int k4 = aVar.k();
        for (int i4 = 0; i4 < k4; i4++) {
            h d4 = aVar.d(i4);
            i(d4, aVar.e(d4) * e4, z3);
        }
        return e4;
    }

    @Override // p.b.a
    public final float c(h hVar, boolean z3) {
        int i4 = this.f3249h;
        if (i4 == -1) {
            return 0.0f;
        }
        int i5 = 0;
        int i6 = -1;
        while (i4 != -1 && i5 < this.f3244a) {
            if (this.f3247e[i4] == hVar.f3280b) {
                if (i4 == this.f3249h) {
                    this.f3249h = this.f3248f[i4];
                } else {
                    int[] iArr = this.f3248f;
                    iArr[i6] = iArr[i4];
                }
                if (z3) {
                    hVar.b(this.f3245b);
                }
                hVar.f3288l--;
                this.f3244a--;
                this.f3247e[i4] = -1;
                if (this.f3251j) {
                    this.f3250i = i4;
                }
                return this.g[i4];
            }
            i5++;
            i6 = i4;
            i4 = this.f3248f[i4];
        }
        return 0.0f;
    }

    @Override // p.b.a
    public final void clear() {
        int i4 = this.f3249h;
        for (int i5 = 0; i4 != -1 && i5 < this.f3244a; i5++) {
            h hVar = ((h[]) this.c.f3258d)[this.f3247e[i4]];
            if (hVar != null) {
                hVar.b(this.f3245b);
            }
            i4 = this.f3248f[i4];
        }
        this.f3249h = -1;
        this.f3250i = -1;
        this.f3251j = false;
        this.f3244a = 0;
    }

    @Override // p.b.a
    public final h d(int i4) {
        int i5 = this.f3249h;
        for (int i6 = 0; i5 != -1 && i6 < this.f3244a; i6++) {
            if (i6 == i4) {
                return ((h[]) this.c.f3258d)[this.f3247e[i5]];
            }
            i5 = this.f3248f[i5];
        }
        return null;
    }

    @Override // p.b.a
    public final float e(h hVar) {
        int i4 = this.f3249h;
        for (int i5 = 0; i4 != -1 && i5 < this.f3244a; i5++) {
            if (this.f3247e[i4] == hVar.f3280b) {
                return this.g[i4];
            }
            i4 = this.f3248f[i4];
        }
        return 0.0f;
    }

    @Override // p.b.a
    public final void f(h hVar, float f4) {
        if (f4 == 0.0f) {
            c(hVar, true);
            return;
        }
        int i4 = this.f3249h;
        b bVar = this.f3245b;
        if (i4 == -1) {
            this.f3249h = 0;
            this.g[0] = f4;
            this.f3247e[0] = hVar.f3280b;
            this.f3248f[0] = -1;
            hVar.f3288l++;
            hVar.a(bVar);
            this.f3244a++;
            if (this.f3251j) {
                return;
            }
            int i5 = this.f3250i + 1;
            this.f3250i = i5;
            int[] iArr = this.f3247e;
            if (i5 >= iArr.length) {
                this.f3251j = true;
                this.f3250i = iArr.length - 1;
                return;
            }
            return;
        }
        int i6 = -1;
        for (int i7 = 0; i4 != -1 && i7 < this.f3244a; i7++) {
            int i8 = this.f3247e[i4];
            int i9 = hVar.f3280b;
            if (i8 == i9) {
                this.g[i4] = f4;
                return;
            }
            if (i8 < i9) {
                i6 = i4;
            }
            i4 = this.f3248f[i4];
        }
        int i10 = this.f3250i;
        int i11 = i10 + 1;
        if (this.f3251j) {
            int[] iArr2 = this.f3247e;
            if (iArr2[i10] != -1) {
                i10 = iArr2.length;
            }
        } else {
            i10 = i11;
        }
        int[] iArr3 = this.f3247e;
        if (i10 >= iArr3.length && this.f3244a < iArr3.length) {
            int i12 = 0;
            while (true) {
                int[] iArr4 = this.f3247e;
                if (i12 >= iArr4.length) {
                    break;
                }
                if (iArr4[i12] == -1) {
                    i10 = i12;
                    break;
                }
                i12++;
            }
        }
        int[] iArr5 = this.f3247e;
        if (i10 >= iArr5.length) {
            i10 = iArr5.length;
            int i13 = this.f3246d * 2;
            this.f3246d = i13;
            this.f3251j = false;
            this.f3250i = i10 - 1;
            this.g = Arrays.copyOf(this.g, i13);
            this.f3247e = Arrays.copyOf(this.f3247e, this.f3246d);
            this.f3248f = Arrays.copyOf(this.f3248f, this.f3246d);
        }
        this.f3247e[i10] = hVar.f3280b;
        this.g[i10] = f4;
        int[] iArr6 = this.f3248f;
        if (i6 != -1) {
            iArr6[i10] = iArr6[i6];
            iArr6[i6] = i10;
        } else {
            iArr6[i10] = this.f3249h;
            this.f3249h = i10;
        }
        hVar.f3288l++;
        hVar.a(bVar);
        int i14 = this.f3244a + 1;
        this.f3244a = i14;
        if (!this.f3251j) {
            this.f3250i++;
        }
        int[] iArr7 = this.f3247e;
        if (i14 >= iArr7.length) {
            this.f3251j = true;
        }
        if (this.f3250i >= iArr7.length) {
            this.f3251j = true;
            this.f3250i = iArr7.length - 1;
        }
    }

    @Override // p.b.a
    public final boolean g(h hVar) {
        int i4 = this.f3249h;
        if (i4 == -1) {
            return false;
        }
        for (int i5 = 0; i4 != -1 && i5 < this.f3244a; i5++) {
            if (this.f3247e[i4] == hVar.f3280b) {
                return true;
            }
            i4 = this.f3248f[i4];
        }
        return false;
    }

    @Override // p.b.a
    public final void h(float f4) {
        int i4 = this.f3249h;
        for (int i5 = 0; i4 != -1 && i5 < this.f3244a; i5++) {
            float[] fArr = this.g;
            fArr[i4] = fArr[i4] / f4;
            i4 = this.f3248f[i4];
        }
    }

    @Override // p.b.a
    public final void i(h hVar, float f4, boolean z3) {
        if (f4 <= -0.001f || f4 >= 0.001f) {
            int i4 = this.f3249h;
            b bVar = this.f3245b;
            if (i4 == -1) {
                this.f3249h = 0;
                this.g[0] = f4;
                this.f3247e[0] = hVar.f3280b;
                this.f3248f[0] = -1;
                hVar.f3288l++;
                hVar.a(bVar);
                this.f3244a++;
                if (this.f3251j) {
                    return;
                }
                int i5 = this.f3250i + 1;
                this.f3250i = i5;
                int[] iArr = this.f3247e;
                if (i5 >= iArr.length) {
                    this.f3251j = true;
                    this.f3250i = iArr.length - 1;
                    return;
                }
                return;
            }
            int i6 = -1;
            for (int i7 = 0; i4 != -1 && i7 < this.f3244a; i7++) {
                int i8 = this.f3247e[i4];
                int i9 = hVar.f3280b;
                if (i8 == i9) {
                    float[] fArr = this.g;
                    float f5 = fArr[i4] + f4;
                    if (f5 > -0.001f && f5 < 0.001f) {
                        f5 = 0.0f;
                    }
                    fArr[i4] = f5;
                    if (f5 == 0.0f) {
                        if (i4 == this.f3249h) {
                            this.f3249h = this.f3248f[i4];
                        } else {
                            int[] iArr2 = this.f3248f;
                            iArr2[i6] = iArr2[i4];
                        }
                        if (z3) {
                            hVar.b(bVar);
                        }
                        if (this.f3251j) {
                            this.f3250i = i4;
                        }
                        hVar.f3288l--;
                        this.f3244a--;
                        return;
                    }
                    return;
                }
                if (i8 < i9) {
                    i6 = i4;
                }
                i4 = this.f3248f[i4];
            }
            int i10 = this.f3250i;
            int i11 = i10 + 1;
            if (this.f3251j) {
                int[] iArr3 = this.f3247e;
                if (iArr3[i10] != -1) {
                    i10 = iArr3.length;
                }
            } else {
                i10 = i11;
            }
            int[] iArr4 = this.f3247e;
            if (i10 >= iArr4.length && this.f3244a < iArr4.length) {
                int i12 = 0;
                while (true) {
                    int[] iArr5 = this.f3247e;
                    if (i12 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i12] == -1) {
                        i10 = i12;
                        break;
                    }
                    i12++;
                }
            }
            int[] iArr6 = this.f3247e;
            if (i10 >= iArr6.length) {
                i10 = iArr6.length;
                int i13 = this.f3246d * 2;
                this.f3246d = i13;
                this.f3251j = false;
                this.f3250i = i10 - 1;
                this.g = Arrays.copyOf(this.g, i13);
                this.f3247e = Arrays.copyOf(this.f3247e, this.f3246d);
                this.f3248f = Arrays.copyOf(this.f3248f, this.f3246d);
            }
            this.f3247e[i10] = hVar.f3280b;
            this.g[i10] = f4;
            int[] iArr7 = this.f3248f;
            if (i6 != -1) {
                iArr7[i10] = iArr7[i6];
                iArr7[i6] = i10;
            } else {
                iArr7[i10] = this.f3249h;
                this.f3249h = i10;
            }
            hVar.f3288l++;
            hVar.a(bVar);
            this.f3244a++;
            if (!this.f3251j) {
                this.f3250i++;
            }
            int i14 = this.f3250i;
            int[] iArr8 = this.f3247e;
            if (i14 >= iArr8.length) {
                this.f3251j = true;
                this.f3250i = iArr8.length - 1;
            }
        }
    }

    @Override // p.b.a
    public final void j() {
        int i4 = this.f3249h;
        for (int i5 = 0; i4 != -1 && i5 < this.f3244a; i5++) {
            float[] fArr = this.g;
            fArr[i4] = fArr[i4] * (-1.0f);
            i4 = this.f3248f[i4];
        }
    }

    @Override // p.b.a
    public final int k() {
        return this.f3244a;
    }

    public final String toString() {
        int i4 = this.f3249h;
        String str = "";
        for (int i5 = 0; i4 != -1 && i5 < this.f3244a; i5++) {
            str = (g.a(str, " -> ") + this.g[i4] + " : ") + ((h[]) this.c.f3258d)[this.f3247e[i4]];
            i4 = this.f3248f[i4];
        }
        return str;
    }
}
