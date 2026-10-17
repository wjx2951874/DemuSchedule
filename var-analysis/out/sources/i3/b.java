package i3;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b implements h3.b<f3.c> {

    /* renamed from: a, reason: collision with root package name */
    public final CharSequence f2745a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2746b;
    public final int c;

    /* renamed from: d, reason: collision with root package name */
    public final b3.c<CharSequence, Integer, u2.b<Integer, Integer>> f2747d;

    public static final class a implements Iterator<f3.c>, d3.a {
        public int c = -1;

        /* renamed from: d, reason: collision with root package name */
        public int f2748d;

        /* renamed from: e, reason: collision with root package name */
        public int f2749e;

        /* renamed from: f, reason: collision with root package name */
        public f3.c f2750f;
        public int g;

        public a() {
            int c = v2.e.c(b.this.f2746b, 0, b.this.f2745a.length());
            this.f2748d = c;
            this.f2749e = c;
        }

        /* JADX WARN: Code restructure failed: missing block: B:9:0x0018, code lost:
        
            if (r6 < r3) goto L9;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void a() {
            /*
                r7 = this;
                int r0 = r7.f2749e
                r1 = 0
                if (r0 >= 0) goto Lb
                r7.c = r1
                r0 = 0
                r7.f2750f = r0
                goto L77
            Lb:
                i3.b r2 = i3.b.this
                int r3 = r2.c
                r4 = -1
                r5 = 1
                if (r3 <= 0) goto L1a
                int r6 = r7.g
                int r6 = r6 + r5
                r7.g = r6
                if (r6 >= r3) goto L22
            L1a:
                java.lang.CharSequence r3 = r2.f2745a
                int r3 = r3.length()
                if (r0 <= r3) goto L34
            L22:
                f3.c r0 = new f3.c
                int r1 = r7.f2748d
                java.lang.CharSequence r2 = r2.f2745a
                int r2 = i3.j.A(r2)
                r0.<init>(r1, r2)
            L2f:
                r7.f2750f = r0
                r7.f2749e = r4
                goto L75
            L34:
                b3.c<java.lang.CharSequence, java.lang.Integer, u2.b<java.lang.Integer, java.lang.Integer>> r0 = r2.f2747d
                java.lang.CharSequence r3 = r2.f2745a
                int r6 = r7.f2749e
                java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
                java.lang.Object r0 = r0.b(r3, r6)
                u2.b r0 = (u2.b) r0
                if (r0 != 0) goto L54
                f3.c r0 = new f3.c
                int r1 = r7.f2748d
                java.lang.CharSequence r2 = r2.f2745a
                int r2 = i3.j.A(r2)
                r0.<init>(r1, r2)
                goto L2f
            L54:
                A r2 = r0.c
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                B r0 = r0.f3705d
                java.lang.Number r0 = (java.lang.Number) r0
                int r0 = r0.intValue()
                int r3 = r7.f2748d
                f3.c r3 = v2.e.p(r3, r2)
                r7.f2750f = r3
                int r2 = r2 + r0
                r7.f2748d = r2
                if (r0 != 0) goto L72
                r1 = 1
            L72:
                int r2 = r2 + r1
                r7.f2749e = r2
            L75:
                r7.c = r5
            L77:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: i3.b.a.a():void");
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.c == -1) {
                a();
            }
            return this.c == 1;
        }

        @Override // java.util.Iterator
        public final f3.c next() {
            if (this.c == -1) {
                a();
            }
            if (this.c == 0) {
                throw new NoSuchElementException();
            }
            f3.c cVar = this.f2750f;
            if (cVar == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.ranges.IntRange");
            }
            this.f2750f = null;
            this.c = -1;
            return cVar;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(CharSequence charSequence, int i4, int i5, b3.c<? super CharSequence, ? super Integer, u2.b<Integer, Integer>> cVar) {
        c3.b.e(charSequence, "input");
        this.f2745a = charSequence;
        this.f2746b = i4;
        this.c = i5;
        this.f2747d = cVar;
    }

    @Override // h3.b
    public final Iterator<f3.c> iterator() {
        return new a();
    }
}
