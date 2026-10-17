package p;

import java.util.Arrays;
import java.util.Comparator;
import p.b;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class f extends p.b {

    /* renamed from: f, reason: collision with root package name */
    public h[] f3275f;
    public h[] g;

    /* renamed from: h, reason: collision with root package name */
    public int f3276h;

    /* renamed from: i, reason: collision with root package name */
    public final b f3277i;

    public class a implements Comparator<h> {
        @Override // java.util.Comparator
        public final int compare(h hVar, h hVar2) {
            return hVar.f3280b - hVar2.f3280b;
        }
    }

    public class b implements Comparable {
        public h c;

        public b() {
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            return this.c.f3280b - ((h) obj).f3280b;
        }

        public final String toString() {
            String str = "[ ";
            if (this.c != null) {
                for (int i4 = 0; i4 < 9; i4++) {
                    str = str + this.c.f3284h[i4] + " ";
                }
            }
            return str + "] " + this.c;
        }
    }

    public f(c cVar) {
        super(cVar);
        this.f3275f = new h[128];
        this.g = new h[128];
        this.f3276h = 0;
        this.f3277i = new b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x004d, code lost:
    
        if (r9 < r8) goto L30;
     */
    @Override // p.b, p.d.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p.h a(boolean[] r12) {
        /*
            r11 = this;
            r0 = -1
            r1 = 0
            r2 = 0
            r3 = -1
        L4:
            int r4 = r11.f3276h
            if (r2 >= r4) goto L57
            p.h[] r4 = r11.f3275f
            r5 = r4[r2]
            int r6 = r5.f3280b
            boolean r6 = r12[r6]
            if (r6 == 0) goto L13
            goto L54
        L13:
            p.f$b r6 = r11.f3277i
            r6.c = r5
            r5 = 1
            r7 = 8
            if (r3 != r0) goto L36
        L1c:
            if (r7 < 0) goto L32
            p.h r4 = r6.c
            float[] r4 = r4.f3284h
            r4 = r4[r7]
            r8 = 0
            int r9 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r9 <= 0) goto L2a
            goto L32
        L2a:
            int r4 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r4 >= 0) goto L2f
            goto L33
        L2f:
            int r7 = r7 + (-1)
            goto L1c
        L32:
            r5 = 0
        L33:
            if (r5 == 0) goto L54
            goto L53
        L36:
            r4 = r4[r3]
        L38:
            if (r7 < 0) goto L50
            float[] r8 = r4.f3284h
            r8 = r8[r7]
            p.h r9 = r6.c
            float[] r9 = r9.f3284h
            r9 = r9[r7]
            int r10 = (r9 > r8 ? 1 : (r9 == r8 ? 0 : -1))
            if (r10 != 0) goto L4b
            int r7 = r7 + (-1)
            goto L38
        L4b:
            int r4 = (r9 > r8 ? 1 : (r9 == r8 ? 0 : -1))
            if (r4 >= 0) goto L50
            goto L51
        L50:
            r5 = 0
        L51:
            if (r5 == 0) goto L54
        L53:
            r3 = r2
        L54:
            int r2 = r2 + 1
            goto L4
        L57:
            if (r3 != r0) goto L5b
            r12 = 0
            return r12
        L5b:
            p.h[] r12 = r11.f3275f
            r12 = r12[r3]
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: p.f.a(boolean[]):p.h");
    }

    @Override // p.b
    public final boolean e() {
        return this.f3276h == 0;
    }

    @Override // p.b
    public final void i(d dVar, p.b bVar, boolean z3) {
        boolean z4;
        h hVar = bVar.f3252a;
        if (hVar == null) {
            return;
        }
        b.a aVar = bVar.f3254d;
        int k4 = aVar.k();
        for (int i4 = 0; i4 < k4; i4++) {
            h d4 = aVar.d(i4);
            float a4 = aVar.a(i4);
            b bVar2 = this.f3277i;
            bVar2.c = d4;
            boolean z5 = d4.f3279a;
            float[] fArr = hVar.f3284h;
            if (z5) {
                boolean z6 = true;
                for (int i5 = 0; i5 < 9; i5++) {
                    float[] fArr2 = bVar2.c.f3284h;
                    float f4 = (fArr[i5] * a4) + fArr2[i5];
                    fArr2[i5] = f4;
                    if (Math.abs(f4) < 1.0E-4f) {
                        bVar2.c.f3284h[i5] = 0.0f;
                    } else {
                        z6 = false;
                    }
                }
                if (z6) {
                    f.this.k(bVar2.c);
                }
                z4 = false;
            } else {
                for (int i6 = 0; i6 < 9; i6++) {
                    float f5 = fArr[i6];
                    if (f5 != 0.0f) {
                        float f6 = f5 * a4;
                        if (Math.abs(f6) < 1.0E-4f) {
                            f6 = 0.0f;
                        }
                        bVar2.c.f3284h[i6] = f6;
                    } else {
                        bVar2.c.f3284h[i6] = 0.0f;
                    }
                }
                z4 = true;
            }
            if (z4) {
                j(d4);
            }
            this.f3253b = (bVar.f3253b * a4) + this.f3253b;
        }
        k(hVar);
    }

    public final void j(h hVar) {
        int i4;
        int i5 = this.f3276h + 1;
        h[] hVarArr = this.f3275f;
        if (i5 > hVarArr.length) {
            h[] hVarArr2 = (h[]) Arrays.copyOf(hVarArr, hVarArr.length * 2);
            this.f3275f = hVarArr2;
            this.g = (h[]) Arrays.copyOf(hVarArr2, hVarArr2.length * 2);
        }
        h[] hVarArr3 = this.f3275f;
        int i6 = this.f3276h;
        hVarArr3[i6] = hVar;
        int i7 = i6 + 1;
        this.f3276h = i7;
        if (i7 > 1 && hVarArr3[i7 - 1].f3280b > hVar.f3280b) {
            int i8 = 0;
            while (true) {
                i4 = this.f3276h;
                if (i8 >= i4) {
                    break;
                }
                this.g[i8] = this.f3275f[i8];
                i8++;
            }
            Arrays.sort(this.g, 0, i4, new a());
            for (int i9 = 0; i9 < this.f3276h; i9++) {
                this.f3275f[i9] = this.g[i9];
            }
        }
        hVar.f3279a = true;
        hVar.a(this);
    }

    public final void k(h hVar) {
        int i4 = 0;
        while (i4 < this.f3276h) {
            if (this.f3275f[i4] == hVar) {
                while (true) {
                    int i5 = this.f3276h;
                    if (i4 >= i5 - 1) {
                        this.f3276h = i5 - 1;
                        hVar.f3279a = false;
                        return;
                    } else {
                        h[] hVarArr = this.f3275f;
                        int i6 = i4 + 1;
                        hVarArr[i4] = hVarArr[i6];
                        i4 = i6;
                    }
                }
            } else {
                i4++;
            }
        }
    }

    @Override // p.b
    public final String toString() {
        String str = " goal -> (" + this.f3253b + ") : ";
        for (int i4 = 0; i4 < this.f3276h; i4++) {
            h hVar = this.f3275f[i4];
            b bVar = this.f3277i;
            bVar.c = hVar;
            str = str + bVar + " ";
        }
        return str;
    }
}
