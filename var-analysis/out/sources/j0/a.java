package j0;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import g0.s;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public abstract class a implements View.OnTouchListener {

    /* renamed from: s, reason: collision with root package name */
    public static final int f2780s = ViewConfiguration.getTapTimeout();
    public final C0044a c;

    /* renamed from: d, reason: collision with root package name */
    public final AccelerateInterpolator f2781d;

    /* renamed from: e, reason: collision with root package name */
    public final View f2782e;

    /* renamed from: f, reason: collision with root package name */
    public b f2783f;
    public final float[] g;

    /* renamed from: h, reason: collision with root package name */
    public final float[] f2784h;

    /* renamed from: i, reason: collision with root package name */
    public int f2785i;

    /* renamed from: j, reason: collision with root package name */
    public int f2786j;

    /* renamed from: k, reason: collision with root package name */
    public final float[] f2787k;

    /* renamed from: l, reason: collision with root package name */
    public final float[] f2788l;

    /* renamed from: m, reason: collision with root package name */
    public final float[] f2789m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f2790n;
    public boolean o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f2791p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f2792q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f2793r;

    /* renamed from: j0.a$a, reason: collision with other inner class name */
    public static class C0044a {

        /* renamed from: a, reason: collision with root package name */
        public int f2794a;

        /* renamed from: b, reason: collision with root package name */
        public int f2795b;
        public float c;

        /* renamed from: d, reason: collision with root package name */
        public float f2796d;

        /* renamed from: h, reason: collision with root package name */
        public float f2799h;

        /* renamed from: i, reason: collision with root package name */
        public int f2800i;

        /* renamed from: e, reason: collision with root package name */
        public long f2797e = Long.MIN_VALUE;
        public long g = -1;

        /* renamed from: f, reason: collision with root package name */
        public long f2798f = 0;

        public final float a(long j4) {
            if (j4 < this.f2797e) {
                return 0.0f;
            }
            long j5 = this.g;
            if (j5 < 0 || j4 < j5) {
                return a.b((j4 - r0) / this.f2794a, 0.0f, 1.0f) * 0.5f;
            }
            float f4 = this.f2799h;
            return (a.b((j4 - j5) / this.f2800i, 0.0f, 1.0f) * f4) + (1.0f - f4);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            a aVar = a.this;
            if (aVar.f2792q) {
                boolean z3 = aVar.o;
                C0044a c0044a = aVar.c;
                if (z3) {
                    aVar.o = false;
                    c0044a.getClass();
                    long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                    c0044a.f2797e = currentAnimationTimeMillis;
                    c0044a.g = -1L;
                    c0044a.f2798f = currentAnimationTimeMillis;
                    c0044a.f2799h = 0.5f;
                }
                if ((c0044a.g > 0 && AnimationUtils.currentAnimationTimeMillis() > c0044a.g + ((long) c0044a.f2800i)) || !aVar.e()) {
                    aVar.f2792q = false;
                    return;
                }
                boolean z4 = aVar.f2791p;
                View view = aVar.f2782e;
                if (z4) {
                    aVar.f2791p = false;
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                }
                if (c0044a.f2798f == 0) {
                    throw new RuntimeException("Cannot compute scroll delta before calling start()");
                }
                long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                float a4 = c0044a.a(currentAnimationTimeMillis2);
                long j4 = currentAnimationTimeMillis2 - c0044a.f2798f;
                c0044a.f2798f = currentAnimationTimeMillis2;
                ((e) aVar).t.scrollListBy((int) (j4 * ((a4 * 4.0f) + ((-4.0f) * a4 * a4)) * c0044a.f2796d));
                WeakHashMap<View, String> weakHashMap = s.f2530a;
                view.postOnAnimation(this);
            }
        }
    }

    public a(View view) {
        C0044a c0044a = new C0044a();
        this.c = c0044a;
        this.f2781d = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.g = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f2784h = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.f2787k = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.f2788l = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f2789m = fArr5;
        this.f2782e = view;
        float f4 = Resources.getSystem().getDisplayMetrics().density;
        float f5 = ((int) ((1575.0f * f4) + 0.5f)) / 1000.0f;
        fArr5[0] = f5;
        fArr5[1] = f5;
        float f6 = ((int) ((f4 * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f6;
        fArr4[1] = f6;
        this.f2785i = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.f2786j = f2780s;
        c0044a.f2794a = 500;
        c0044a.f2795b = 500;
    }

    public static float b(float f4, float f5, float f6) {
        return f4 > f6 ? f6 : f4 < f5 ? f5 : f4;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x003c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float a(float r4, float r5, float r6, int r7) {
        /*
            r3 = this;
            float[] r0 = r3.g
            r0 = r0[r7]
            float[] r1 = r3.f2784h
            r1 = r1[r7]
            float r0 = r0 * r5
            r2 = 0
            float r0 = b(r0, r2, r1)
            float r1 = r3.c(r4, r0)
            float r5 = r5 - r4
            float r4 = r3.c(r5, r0)
            float r4 = r4 - r1
            android.view.animation.AccelerateInterpolator r5 = r3.f2781d
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 >= 0) goto L26
            float r4 = -r4
            float r4 = r5.getInterpolation(r4)
            float r4 = -r4
            goto L2e
        L26:
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 <= 0) goto L37
            float r4 = r5.getInterpolation(r4)
        L2e:
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0 = 1065353216(0x3f800000, float:1.0)
            float r4 = b(r4, r5, r0)
            goto L38
        L37:
            r4 = 0
        L38:
            int r5 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r5 != 0) goto L3d
            return r2
        L3d:
            float[] r5 = r3.f2787k
            r5 = r5[r7]
            float[] r0 = r3.f2788l
            r0 = r0[r7]
            float[] r1 = r3.f2789m
            r7 = r1[r7]
            float r5 = r5 * r6
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 <= 0) goto L56
            float r4 = r4 * r5
            float r4 = b(r4, r0, r7)
            return r4
        L56:
            float r4 = -r4
            float r4 = r4 * r5
            float r4 = b(r4, r0, r7)
            float r4 = -r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: j0.a.a(float, float, float, int):float");
    }

    public final float c(float f4, float f5) {
        if (f5 == 0.0f) {
            return 0.0f;
        }
        int i4 = this.f2785i;
        if (i4 == 0 || i4 == 1) {
            if (f4 < f5) {
                if (f4 >= 0.0f) {
                    return 1.0f - (f4 / f5);
                }
                if (this.f2792q && i4 == 1) {
                    return 1.0f;
                }
            }
        } else if (i4 == 2 && f4 < 0.0f) {
            return f4 / (-f5);
        }
        return 0.0f;
    }

    public final void d() {
        int i4 = 0;
        if (this.o) {
            this.f2792q = false;
            return;
        }
        C0044a c0044a = this.c;
        c0044a.getClass();
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int i5 = (int) (currentAnimationTimeMillis - c0044a.f2797e);
        int i6 = c0044a.f2795b;
        if (i5 > i6) {
            i4 = i6;
        } else if (i5 >= 0) {
            i4 = i5;
        }
        c0044a.f2800i = i4;
        c0044a.f2799h = c0044a.a(currentAnimationTimeMillis);
        c0044a.g = currentAnimationTimeMillis;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0054 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean e() {
        /*
            r9 = this;
            j0.a$a r0 = r9.c
            float r1 = r0.f2796d
            float r2 = java.lang.Math.abs(r1)
            float r1 = r1 / r2
            int r1 = (int) r1
            float r0 = r0.c
            float r2 = java.lang.Math.abs(r0)
            float r0 = r0 / r2
            int r0 = (int) r0
            r2 = 0
            if (r1 == 0) goto L55
            r3 = r9
            j0.e r3 = (j0.e) r3
            android.widget.ListView r3 = r3.t
            int r4 = r3.getCount()
            r5 = 1
            if (r4 != 0) goto L23
        L21:
            r1 = 0
            goto L51
        L23:
            int r6 = r3.getChildCount()
            int r7 = r3.getFirstVisiblePosition()
            int r8 = r7 + r6
            if (r1 <= 0) goto L41
            if (r8 < r4) goto L50
            int r6 = r6 - r5
            android.view.View r1 = r3.getChildAt(r6)
            int r1 = r1.getBottom()
            int r3 = r3.getHeight()
            if (r1 > r3) goto L50
            goto L21
        L41:
            if (r1 >= 0) goto L21
            if (r7 > 0) goto L50
            android.view.View r1 = r3.getChildAt(r2)
            int r1 = r1.getTop()
            if (r1 < 0) goto L50
            goto L21
        L50:
            r1 = 1
        L51:
            if (r1 != 0) goto L54
            goto L55
        L54:
            r2 = 1
        L55:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: j0.a.e():boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0013, code lost:
    
        if (r0 != 3) goto L29;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r8, android.view.MotionEvent r9) {
        /*
            r7 = this;
            boolean r0 = r7.f2793r
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            int r0 = r9.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L1a
            if (r0 == r2) goto L16
            r3 = 2
            if (r0 == r3) goto L1e
            r8 = 3
            if (r0 == r8) goto L16
            goto L7b
        L16:
            r7.d()
            goto L7b
        L1a:
            r7.f2791p = r2
            r7.f2790n = r1
        L1e:
            float r0 = r9.getX()
            int r3 = r8.getWidth()
            float r3 = (float) r3
            android.view.View r4 = r7.f2782e
            int r5 = r4.getWidth()
            float r5 = (float) r5
            float r0 = r7.a(r0, r3, r5, r1)
            float r9 = r9.getY()
            int r8 = r8.getHeight()
            float r8 = (float) r8
            int r3 = r4.getHeight()
            float r3 = (float) r3
            float r8 = r7.a(r9, r8, r3, r2)
            j0.a$a r9 = r7.c
            r9.c = r0
            r9.f2796d = r8
            boolean r8 = r7.f2792q
            if (r8 != 0) goto L7b
            boolean r8 = r7.e()
            if (r8 == 0) goto L7b
            j0.a$b r8 = r7.f2783f
            if (r8 != 0) goto L5f
            j0.a$b r8 = new j0.a$b
            r8.<init>()
            r7.f2783f = r8
        L5f:
            r7.f2792q = r2
            r7.o = r2
            boolean r8 = r7.f2790n
            if (r8 != 0) goto L74
            int r8 = r7.f2786j
            if (r8 <= 0) goto L74
            j0.a$b r9 = r7.f2783f
            long r5 = (long) r8
            java.util.WeakHashMap<android.view.View, java.lang.String> r8 = g0.s.f2530a
            r4.postOnAnimationDelayed(r9, r5)
            goto L79
        L74:
            j0.a$b r8 = r7.f2783f
            r8.run()
        L79:
            r7.f2790n = r2
        L7b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: j0.a.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
