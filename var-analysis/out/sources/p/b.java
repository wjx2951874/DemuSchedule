package p;

import java.util.ArrayList;
import p.d;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class b implements d.a {

    /* renamed from: d, reason: collision with root package name */
    public a f3254d;

    /* renamed from: a, reason: collision with root package name */
    public h f3252a = null;

    /* renamed from: b, reason: collision with root package name */
    public float f3253b = 0.0f;
    public final ArrayList<h> c = new ArrayList<>();

    /* renamed from: e, reason: collision with root package name */
    public boolean f3255e = false;

    public interface a {
        float a(int i4);

        float b(b bVar, boolean z3);

        float c(h hVar, boolean z3);

        void clear();

        h d(int i4);

        float e(h hVar);

        void f(h hVar, float f4);

        boolean g(h hVar);

        void h(float f4);

        void i(h hVar, float f4, boolean z3);

        void j();

        int k();
    }

    public b() {
    }

    public b(c cVar) {
        this.f3254d = new p.a(this, cVar);
    }

    @Override // p.d.a
    public h a(boolean[] zArr) {
        return f(zArr, null);
    }

    public final void b(d dVar, int i4) {
        this.f3254d.f(dVar.k(i4), 1.0f);
        this.f3254d.f(dVar.k(i4), -1.0f);
    }

    public final void c(h hVar, h hVar2, h hVar3, int i4) {
        boolean z3 = false;
        if (i4 != 0) {
            if (i4 < 0) {
                i4 *= -1;
                z3 = true;
            }
            this.f3253b = i4;
        }
        if (z3) {
            this.f3254d.f(hVar, 1.0f);
            this.f3254d.f(hVar2, -1.0f);
            this.f3254d.f(hVar3, -1.0f);
        } else {
            this.f3254d.f(hVar, -1.0f);
            this.f3254d.f(hVar2, 1.0f);
            this.f3254d.f(hVar3, 1.0f);
        }
    }

    public final void d(h hVar, h hVar2, h hVar3, int i4) {
        boolean z3 = false;
        if (i4 != 0) {
            if (i4 < 0) {
                i4 *= -1;
                z3 = true;
            }
            this.f3253b = i4;
        }
        if (z3) {
            this.f3254d.f(hVar, 1.0f);
            this.f3254d.f(hVar2, -1.0f);
            this.f3254d.f(hVar3, 1.0f);
        } else {
            this.f3254d.f(hVar, -1.0f);
            this.f3254d.f(hVar2, 1.0f);
            this.f3254d.f(hVar3, -1.0f);
        }
    }

    public boolean e() {
        return this.f3252a == null && this.f3253b == 0.0f && this.f3254d.k() == 0;
    }

    public final h f(boolean[] zArr, h hVar) {
        int i4;
        int k4 = this.f3254d.k();
        h hVar2 = null;
        float f4 = 0.0f;
        for (int i5 = 0; i5 < k4; i5++) {
            float a4 = this.f3254d.a(i5);
            if (a4 < 0.0f) {
                h d4 = this.f3254d.d(i5);
                if ((zArr == null || !zArr[d4.f3280b]) && d4 != hVar && (((i4 = d4.f3285i) == 3 || i4 == 4) && a4 < f4)) {
                    f4 = a4;
                    hVar2 = d4;
                }
            }
        }
        return hVar2;
    }

    public final void g(h hVar) {
        h hVar2 = this.f3252a;
        if (hVar2 != null) {
            this.f3254d.f(hVar2, -1.0f);
            this.f3252a.c = -1;
            this.f3252a = null;
        }
        float c = this.f3254d.c(hVar, true) * (-1.0f);
        this.f3252a = hVar;
        if (c == 1.0f) {
            return;
        }
        this.f3253b /= c;
        this.f3254d.h(c);
    }

    public final void h(d dVar, h hVar, boolean z3) {
        if (hVar.f3283f) {
            float e4 = this.f3254d.e(hVar);
            this.f3253b = (hVar.f3282e * e4) + this.f3253b;
            this.f3254d.c(hVar, z3);
            if (z3) {
                hVar.b(this);
            }
            if (this.f3254d.k() == 0) {
                this.f3255e = true;
                dVar.f3261a = true;
            }
        }
    }

    public void i(d dVar, b bVar, boolean z3) {
        float b4 = this.f3254d.b(bVar, z3);
        this.f3253b = (bVar.f3253b * b4) + this.f3253b;
        if (z3) {
            bVar.f3252a.b(this);
        }
        if (this.f3252a == null || this.f3254d.k() != 0) {
            return;
        }
        this.f3255e = true;
        dVar.f3261a = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            r8 = this;
            p.h r0 = r8.f3252a
            if (r0 != 0) goto L7
            java.lang.String r0 = "0"
            goto L17
        L7:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = ""
            r0.<init>(r1)
            p.h r1 = r8.f3252a
            r0.append(r1)
            java.lang.String r0 = r0.toString()
        L17:
            java.lang.String r1 = " = "
            java.lang.String r0 = p.g.a(r0, r1)
            float r1 = r8.f3253b
            r2 = 0
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L38
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            float r0 = r8.f3253b
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r1 = 1
            goto L39
        L38:
            r1 = 0
        L39:
            p.b$a r4 = r8.f3254d
            int r4 = r4.k()
        L3f:
            if (r2 >= r4) goto Lb1
            p.b$a r5 = r8.f3254d
            p.h r5 = r5.d(r2)
            if (r5 != 0) goto L4a
            goto Lae
        L4a:
            p.b$a r6 = r8.f3254d
            float r6 = r6.a(r2)
            int r7 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r7 != 0) goto L55
            goto Lae
        L55:
            java.lang.String r5 = r5.toString()
            if (r1 != 0) goto L6a
            int r1 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r1 >= 0) goto L8a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = "- "
            goto L7f
        L6a:
            int r1 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r1 <= 0) goto L75
            java.lang.String r1 = " + "
            java.lang.String r0 = p.g.a(r0, r1)
            goto L8a
        L75:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = " - "
        L7f:
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r6 = r6 * r1
        L8a:
            r1 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r1 != 0) goto L96
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            goto La3
        L96:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = " "
        La3:
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = r1.toString()
            r1 = 1
        Lae:
            int r2 = r2 + 1
            goto L3f
        Lb1:
            if (r1 != 0) goto Lb9
            java.lang.String r1 = "0.0"
            java.lang.String r0 = p.g.a(r0, r1)
        Lb9:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p.b.toString():java.lang.String");
    }
}
