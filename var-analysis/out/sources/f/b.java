package f;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.SparseArray;
import f.d;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class b extends Drawable implements Drawable.Callback {
    public static final /* synthetic */ int o = 0;
    public c c;

    /* renamed from: d, reason: collision with root package name */
    public Rect f2395d;

    /* renamed from: e, reason: collision with root package name */
    public Drawable f2396e;

    /* renamed from: f, reason: collision with root package name */
    public Drawable f2397f;

    /* renamed from: h, reason: collision with root package name */
    public boolean f2398h;

    /* renamed from: j, reason: collision with root package name */
    public boolean f2400j;

    /* renamed from: k, reason: collision with root package name */
    public a f2401k;

    /* renamed from: l, reason: collision with root package name */
    public long f2402l;

    /* renamed from: m, reason: collision with root package name */
    public long f2403m;

    /* renamed from: n, reason: collision with root package name */
    public C0039b f2404n;
    public int g = 255;

    /* renamed from: i, reason: collision with root package name */
    public int f2399i = -1;

    public class a implements Runnable {
        public final /* synthetic */ b c;

        public a(d dVar) {
            this.c = dVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            b bVar = this.c;
            bVar.a(true);
            bVar.invalidateSelf();
        }
    }

    /* renamed from: f.b$b, reason: collision with other inner class name */
    public static class C0039b implements Drawable.Callback {
        public Drawable.Callback c;

        @Override // android.graphics.drawable.Drawable.Callback
        public final void invalidateDrawable(Drawable drawable) {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j4) {
            Drawable.Callback callback = this.c;
            if (callback != null) {
                callback.scheduleDrawable(drawable, runnable, j4);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            Drawable.Callback callback = this.c;
            if (callback != null) {
                callback.unscheduleDrawable(drawable, runnable);
            }
        }
    }

    public static abstract class c extends Drawable.ConstantState {
        public boolean A;
        public ColorFilter B;
        public boolean C;
        public ColorStateList D;
        public PorterDuff.Mode E;
        public boolean F;
        public boolean G;

        /* renamed from: a, reason: collision with root package name */
        public final b f2405a;

        /* renamed from: b, reason: collision with root package name */
        public Resources f2406b;
        public int c;

        /* renamed from: d, reason: collision with root package name */
        public int f2407d;

        /* renamed from: e, reason: collision with root package name */
        public int f2408e;

        /* renamed from: f, reason: collision with root package name */
        public SparseArray<Drawable.ConstantState> f2409f;
        public Drawable[] g;

        /* renamed from: h, reason: collision with root package name */
        public int f2410h;

        /* renamed from: i, reason: collision with root package name */
        public boolean f2411i;

        /* renamed from: j, reason: collision with root package name */
        public boolean f2412j;

        /* renamed from: k, reason: collision with root package name */
        public Rect f2413k;

        /* renamed from: l, reason: collision with root package name */
        public boolean f2414l;

        /* renamed from: m, reason: collision with root package name */
        public boolean f2415m;

        /* renamed from: n, reason: collision with root package name */
        public int f2416n;
        public int o;

        /* renamed from: p, reason: collision with root package name */
        public int f2417p;

        /* renamed from: q, reason: collision with root package name */
        public int f2418q;

        /* renamed from: r, reason: collision with root package name */
        public boolean f2419r;

        /* renamed from: s, reason: collision with root package name */
        public int f2420s;
        public boolean t;

        /* renamed from: u, reason: collision with root package name */
        public boolean f2421u;
        public boolean v;

        /* renamed from: w, reason: collision with root package name */
        public boolean f2422w;

        /* renamed from: x, reason: collision with root package name */
        public int f2423x;

        /* renamed from: y, reason: collision with root package name */
        public int f2424y;

        /* renamed from: z, reason: collision with root package name */
        public int f2425z;

        public c(c cVar, b bVar, Resources resources) {
            this.f2411i = false;
            this.f2414l = false;
            this.f2422w = true;
            this.f2424y = 0;
            this.f2425z = 0;
            this.f2405a = bVar;
            this.f2406b = resources != null ? resources : cVar != null ? cVar.f2406b : null;
            int i4 = cVar != null ? cVar.c : 0;
            int i5 = b.o;
            i4 = resources != null ? resources.getDisplayMetrics().densityDpi : i4;
            i4 = i4 == 0 ? 160 : i4;
            this.c = i4;
            if (cVar == null) {
                this.g = new Drawable[10];
                this.f2410h = 0;
                return;
            }
            this.f2407d = cVar.f2407d;
            this.f2408e = cVar.f2408e;
            this.f2421u = true;
            this.v = true;
            this.f2411i = cVar.f2411i;
            this.f2414l = cVar.f2414l;
            this.f2422w = cVar.f2422w;
            this.f2423x = cVar.f2423x;
            this.f2424y = cVar.f2424y;
            this.f2425z = cVar.f2425z;
            this.A = cVar.A;
            this.B = cVar.B;
            this.C = cVar.C;
            this.D = cVar.D;
            this.E = cVar.E;
            this.F = cVar.F;
            this.G = cVar.G;
            if (cVar.c == i4) {
                if (cVar.f2412j) {
                    this.f2413k = cVar.f2413k != null ? new Rect(cVar.f2413k) : null;
                    this.f2412j = true;
                }
                if (cVar.f2415m) {
                    this.f2416n = cVar.f2416n;
                    this.o = cVar.o;
                    this.f2417p = cVar.f2417p;
                    this.f2418q = cVar.f2418q;
                    this.f2415m = true;
                }
            }
            if (cVar.f2419r) {
                this.f2420s = cVar.f2420s;
                this.f2419r = true;
            }
            if (cVar.t) {
                this.t = true;
            }
            Drawable[] drawableArr = cVar.g;
            this.g = new Drawable[drawableArr.length];
            this.f2410h = cVar.f2410h;
            SparseArray<Drawable.ConstantState> sparseArray = cVar.f2409f;
            this.f2409f = sparseArray != null ? sparseArray.clone() : new SparseArray<>(this.f2410h);
            int i6 = this.f2410h;
            for (int i7 = 0; i7 < i6; i7++) {
                Drawable drawable = drawableArr[i7];
                if (drawable != null) {
                    Drawable.ConstantState constantState = drawable.getConstantState();
                    if (constantState != null) {
                        this.f2409f.put(i7, constantState);
                    } else {
                        this.g[i7] = drawableArr[i7];
                    }
                }
            }
        }

        public final int a(Drawable drawable) {
            int i4 = this.f2410h;
            if (i4 >= this.g.length) {
                int i5 = i4 + 10;
                d.a aVar = (d.a) this;
                Drawable[] drawableArr = new Drawable[i5];
                Drawable[] drawableArr2 = aVar.g;
                if (drawableArr2 != null) {
                    System.arraycopy(drawableArr2, 0, drawableArr, 0, i4);
                }
                aVar.g = drawableArr;
                int[][] iArr = new int[i5][];
                System.arraycopy(aVar.H, 0, iArr, 0, i4);
                aVar.H = iArr;
            }
            drawable.mutate();
            drawable.setVisible(false, true);
            drawable.setCallback(this.f2405a);
            this.g[i4] = drawable;
            this.f2410h++;
            this.f2408e = drawable.getChangingConfigurations() | this.f2408e;
            this.f2419r = false;
            this.t = false;
            this.f2413k = null;
            this.f2412j = false;
            this.f2415m = false;
            this.f2421u = false;
            return i4;
        }

        public final void b() {
            this.f2415m = true;
            c();
            int i4 = this.f2410h;
            Drawable[] drawableArr = this.g;
            this.o = -1;
            this.f2416n = -1;
            this.f2418q = 0;
            this.f2417p = 0;
            for (int i5 = 0; i5 < i4; i5++) {
                Drawable drawable = drawableArr[i5];
                int intrinsicWidth = drawable.getIntrinsicWidth();
                if (intrinsicWidth > this.f2416n) {
                    this.f2416n = intrinsicWidth;
                }
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicHeight > this.o) {
                    this.o = intrinsicHeight;
                }
                int minimumWidth = drawable.getMinimumWidth();
                if (minimumWidth > this.f2417p) {
                    this.f2417p = minimumWidth;
                }
                int minimumHeight = drawable.getMinimumHeight();
                if (minimumHeight > this.f2418q) {
                    this.f2418q = minimumHeight;
                }
            }
        }

        public final void c() {
            SparseArray<Drawable.ConstantState> sparseArray = this.f2409f;
            if (sparseArray != null) {
                int size = sparseArray.size();
                for (int i4 = 0; i4 < size; i4++) {
                    int keyAt = this.f2409f.keyAt(i4);
                    Drawable.ConstantState valueAt = this.f2409f.valueAt(i4);
                    Drawable[] drawableArr = this.g;
                    Drawable newDrawable = valueAt.newDrawable(this.f2406b);
                    if (Build.VERSION.SDK_INT >= 23) {
                        a0.c.f(newDrawable, this.f2423x);
                    }
                    Drawable mutate = newDrawable.mutate();
                    mutate.setCallback(this.f2405a);
                    drawableArr[keyAt] = mutate;
                }
                this.f2409f = null;
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final boolean canApplyTheme() {
            boolean canApplyTheme;
            int i4 = this.f2410h;
            Drawable[] drawableArr = this.g;
            for (int i5 = 0; i5 < i4; i5++) {
                Drawable drawable = drawableArr[i5];
                if (drawable == null) {
                    Drawable.ConstantState constantState = this.f2409f.get(i5);
                    if (constantState != null) {
                        canApplyTheme = constantState.canApplyTheme();
                        if (canApplyTheme) {
                            return true;
                        }
                    } else {
                        continue;
                    }
                } else if (a0.c.a(drawable)) {
                    return true;
                }
            }
            return false;
        }

        public final Drawable d(int i4) {
            int indexOfKey;
            Drawable drawable = this.g[i4];
            if (drawable != null) {
                return drawable;
            }
            SparseArray<Drawable.ConstantState> sparseArray = this.f2409f;
            if (sparseArray == null || (indexOfKey = sparseArray.indexOfKey(i4)) < 0) {
                return null;
            }
            Drawable newDrawable = this.f2409f.valueAt(indexOfKey).newDrawable(this.f2406b);
            if (Build.VERSION.SDK_INT >= 23) {
                a0.c.f(newDrawable, this.f2423x);
            }
            Drawable mutate = newDrawable.mutate();
            mutate.setCallback(this.f2405a);
            this.g[i4] = mutate;
            this.f2409f.removeAt(indexOfKey);
            if (this.f2409f.size() == 0) {
                this.f2409f = null;
            }
            return mutate;
        }

        public abstract void e();

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return this.f2407d | this.f2408e;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0066 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(boolean r14) {
        /*
            r13 = this;
            r0 = 1
            r13.f2398h = r0
            long r1 = android.os.SystemClock.uptimeMillis()
            android.graphics.drawable.Drawable r3 = r13.f2396e
            r4 = 255(0xff, double:1.26E-321)
            r6 = 0
            r8 = 0
            if (r3 == 0) goto L36
            long r9 = r13.f2402l
            int r11 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r11 == 0) goto L38
            int r11 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r11 > 0) goto L20
            int r9 = r13.g
            r3.setAlpha(r9)
            goto L36
        L20:
            long r9 = r9 - r1
            long r9 = r9 * r4
            int r10 = (int) r9
            f.b$c r9 = r13.c
            int r9 = r9.f2424y
            int r10 = r10 / r9
            int r9 = 255 - r10
            int r10 = r13.g
            int r9 = r9 * r10
            int r9 = r9 / 255
            r3.setAlpha(r9)
            r3 = 1
            goto L39
        L36:
            r13.f2402l = r6
        L38:
            r3 = 0
        L39:
            android.graphics.drawable.Drawable r9 = r13.f2397f
            if (r9 == 0) goto L61
            long r10 = r13.f2403m
            int r12 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r12 == 0) goto L63
            int r12 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r12 > 0) goto L4e
            r9.setVisible(r8, r8)
            r0 = 0
            r13.f2397f = r0
            goto L61
        L4e:
            long r10 = r10 - r1
            long r10 = r10 * r4
            int r3 = (int) r10
            f.b$c r4 = r13.c
            int r4 = r4.f2425z
            int r3 = r3 / r4
            int r4 = r13.g
            int r3 = r3 * r4
            int r3 = r3 / 255
            r9.setAlpha(r3)
            goto L64
        L61:
            r13.f2403m = r6
        L63:
            r0 = r3
        L64:
            if (r14 == 0) goto L70
            if (r0 == 0) goto L70
            f.b$a r14 = r13.f2401k
            r3 = 16
            long r1 = r1 + r3
            r13.scheduleSelf(r14, r1)
        L70:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f.b.a(boolean):void");
    }

    @Override // android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        Resources resources;
        c cVar = this.c;
        if (theme == null) {
            cVar.getClass();
            return;
        }
        cVar.c();
        int i4 = cVar.f2410h;
        Drawable[] drawableArr = cVar.g;
        for (int i5 = 0; i5 < i4; i5++) {
            Drawable drawable = drawableArr[i5];
            if (drawable != null && a0.c.a(drawable)) {
                Drawable drawable2 = drawableArr[i5];
                if (Build.VERSION.SDK_INT >= 21) {
                    drawable2.applyTheme(theme);
                }
                cVar.f2408e |= drawableArr[i5].getChangingConfigurations();
            }
        }
        resources = theme.getResources();
        if (resources != null) {
            cVar.f2406b = resources;
            int i6 = resources.getDisplayMetrics().densityDpi;
            if (i6 == 0) {
                i6 = 160;
            }
            int i7 = cVar.c;
            cVar.c = i6;
            if (i7 != i6) {
                cVar.f2415m = false;
                cVar.f2412j = false;
            }
        }
    }

    public c b() {
        throw null;
    }

    public final void c(Drawable drawable) {
        if (this.f2404n == null) {
            this.f2404n = new C0039b();
        }
        C0039b c0039b = this.f2404n;
        c0039b.c = drawable.getCallback();
        drawable.setCallback(c0039b);
        try {
            if (this.c.f2424y <= 0 && this.f2398h) {
                drawable.setAlpha(this.g);
            }
            c cVar = this.c;
            if (cVar.C) {
                drawable.setColorFilter(cVar.B);
            } else {
                if (cVar.F) {
                    a0.c.h(drawable, cVar.D);
                }
                c cVar2 = this.c;
                if (cVar2.G) {
                    a0.c.i(drawable, cVar2.E);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.c.f2422w);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 23) {
                a0.c.f(drawable, a0.c.c(this));
            }
            drawable.setAutoMirrored(this.c.A);
            Rect rect = this.f2395d;
            if (i4 >= 21 && rect != null) {
                a0.c.e(drawable, rect.left, rect.top, rect.right, rect.bottom);
            }
        } finally {
            C0039b c0039b2 = this.f2404n;
            Drawable.Callback callback = c0039b2.c;
            c0039b2.c = null;
            drawable.setCallback(callback);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        return this.c.canApplyTheme();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean d(int r10) {
        /*
            r9 = this;
            int r0 = r9.f2399i
            r1 = 0
            if (r10 != r0) goto L6
            return r1
        L6:
            long r2 = android.os.SystemClock.uptimeMillis()
            f.b$c r0 = r9.c
            int r0 = r0.f2425z
            r4 = 0
            r5 = 0
            if (r0 <= 0) goto L2e
            android.graphics.drawable.Drawable r0 = r9.f2397f
            if (r0 == 0) goto L1a
            r0.setVisible(r1, r1)
        L1a:
            android.graphics.drawable.Drawable r0 = r9.f2396e
            if (r0 == 0) goto L29
            r9.f2397f = r0
            f.b$c r0 = r9.c
            int r0 = r0.f2425z
            long r0 = (long) r0
            long r0 = r0 + r2
            r9.f2403m = r0
            goto L35
        L29:
            r9.f2397f = r4
            r9.f2403m = r5
            goto L35
        L2e:
            android.graphics.drawable.Drawable r0 = r9.f2396e
            if (r0 == 0) goto L35
            r0.setVisible(r1, r1)
        L35:
            if (r10 < 0) goto L55
            f.b$c r0 = r9.c
            int r1 = r0.f2410h
            if (r10 >= r1) goto L55
            android.graphics.drawable.Drawable r0 = r0.d(r10)
            r9.f2396e = r0
            r9.f2399i = r10
            if (r0 == 0) goto L5a
            f.b$c r10 = r9.c
            int r10 = r10.f2424y
            if (r10 <= 0) goto L51
            long r7 = (long) r10
            long r2 = r2 + r7
            r9.f2402l = r2
        L51:
            r9.c(r0)
            goto L5a
        L55:
            r9.f2396e = r4
            r10 = -1
            r9.f2399i = r10
        L5a:
            long r0 = r9.f2402l
            r10 = 1
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 != 0) goto L67
            long r0 = r9.f2403m
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 == 0) goto L7c
        L67:
            f.b$a r0 = r9.f2401k
            if (r0 != 0) goto L76
            f.b$a r0 = new f.b$a
            r1 = r9
            f.d r1 = (f.d) r1
            r0.<init>(r1)
            r9.f2401k = r0
            goto L79
        L76:
            r9.unscheduleSelf(r0)
        L79:
            r9.a(r10)
        L7c:
            r9.invalidateSelf()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: f.b.d(int):boolean");
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable = this.f2396e;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.f2397f;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    public void e(c cVar) {
        throw null;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.g;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        int changingConfigurations = super.getChangingConfigurations();
        c cVar = this.c;
        return changingConfigurations | cVar.f2408e | cVar.f2407d;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        boolean z3;
        c cVar = this.c;
        if (!cVar.f2421u) {
            cVar.c();
            cVar.f2421u = true;
            int i4 = cVar.f2410h;
            Drawable[] drawableArr = cVar.g;
            int i5 = 0;
            while (true) {
                if (i5 >= i4) {
                    cVar.v = true;
                    z3 = true;
                    break;
                }
                if (drawableArr[i5].getConstantState() == null) {
                    cVar.v = false;
                    z3 = false;
                    break;
                }
                i5++;
            }
        } else {
            z3 = cVar.v;
        }
        if (!z3) {
            return null;
        }
        this.c.f2407d = getChangingConfigurations();
        return this.c;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable getCurrent() {
        return this.f2396e;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getHotspotBounds(Rect rect) {
        Rect rect2 = this.f2395d;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        c cVar = this.c;
        if (cVar.f2414l) {
            if (!cVar.f2415m) {
                cVar.b();
            }
            return cVar.o;
        }
        Drawable drawable = this.f2396e;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        c cVar = this.c;
        if (cVar.f2414l) {
            if (!cVar.f2415m) {
                cVar.b();
            }
            return cVar.f2416n;
        }
        Drawable drawable = this.f2396e;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumHeight() {
        c cVar = this.c;
        if (cVar.f2414l) {
            if (!cVar.f2415m) {
                cVar.b();
            }
            return cVar.f2418q;
        }
        Drawable drawable = this.f2396e;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumWidth() {
        c cVar = this.c;
        if (cVar.f2414l) {
            if (!cVar.f2415m) {
                cVar.b();
            }
            return cVar.f2417p;
        }
        Drawable drawable = this.f2396e;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f2396e;
        if (drawable == null || !drawable.isVisible()) {
            return -2;
        }
        c cVar = this.c;
        if (cVar.f2419r) {
            return cVar.f2420s;
        }
        cVar.c();
        int i4 = cVar.f2410h;
        Drawable[] drawableArr = cVar.g;
        int opacity = i4 > 0 ? drawableArr[0].getOpacity() : -2;
        for (int i5 = 1; i5 < i4; i5++) {
            opacity = Drawable.resolveOpacity(opacity, drawableArr[i5].getOpacity());
        }
        cVar.f2420s = opacity;
        cVar.f2419r = true;
        return opacity;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        Drawable drawable = this.f2396e;
        if (drawable != null) {
            drawable.getOutline(outline);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        boolean padding;
        c cVar = this.c;
        Rect rect2 = null;
        if (!cVar.f2411i) {
            Rect rect3 = cVar.f2413k;
            if (rect3 != null || cVar.f2412j) {
                rect2 = rect3;
            } else {
                cVar.c();
                Rect rect4 = new Rect();
                int i4 = cVar.f2410h;
                Drawable[] drawableArr = cVar.g;
                for (int i5 = 0; i5 < i4; i5++) {
                    if (drawableArr[i5].getPadding(rect4)) {
                        if (rect2 == null) {
                            rect2 = new Rect(0, 0, 0, 0);
                        }
                        int i6 = rect4.left;
                        if (i6 > rect2.left) {
                            rect2.left = i6;
                        }
                        int i7 = rect4.top;
                        if (i7 > rect2.top) {
                            rect2.top = i7;
                        }
                        int i8 = rect4.right;
                        if (i8 > rect2.right) {
                            rect2.right = i8;
                        }
                        int i9 = rect4.bottom;
                        if (i9 > rect2.bottom) {
                            rect2.bottom = i9;
                        }
                    }
                }
                cVar.f2412j = true;
                cVar.f2413k = rect2;
            }
        }
        if (rect2 != null) {
            rect.set(rect2);
            padding = (((rect2.left | rect2.top) | rect2.bottom) | rect2.right) != 0;
        } else {
            Drawable drawable = this.f2396e;
            padding = drawable != null ? drawable.getPadding(rect) : super.getPadding(rect);
        }
        if (this.c.A && a0.c.c(this) == 1) {
            int i10 = rect.left;
            rect.left = rect.right;
            rect.right = i10;
        }
        return padding;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        c cVar = this.c;
        if (cVar != null) {
            cVar.f2419r = false;
            cVar.t = false;
        }
        if (drawable != this.f2396e || getCallback() == null) {
            return;
        }
        getCallback().invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        return this.c.A;
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        boolean z3;
        Drawable drawable = this.f2397f;
        boolean z4 = true;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.f2397f = null;
            z3 = true;
        } else {
            z3 = false;
        }
        Drawable drawable2 = this.f2396e;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.f2398h) {
                this.f2396e.setAlpha(this.g);
            }
        }
        if (this.f2403m != 0) {
            this.f2403m = 0L;
            z3 = true;
        }
        if (this.f2402l != 0) {
            this.f2402l = 0L;
        } else {
            z4 = z3;
        }
        if (z4) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f2400j && super.mutate() == this) {
            c b4 = b();
            b4.e();
            e(b4);
            this.f2400j = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f2397f;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.f2396e;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i4) {
        c cVar = this.c;
        int i5 = this.f2399i;
        int i6 = cVar.f2410h;
        Drawable[] drawableArr = cVar.g;
        boolean z3 = false;
        for (int i7 = 0; i7 < i6; i7++) {
            Drawable drawable = drawableArr[i7];
            if (drawable != null) {
                boolean f4 = Build.VERSION.SDK_INT >= 23 ? a0.c.f(drawable, i4) : false;
                if (i7 == i5) {
                    z3 = f4;
                }
            }
        }
        cVar.f2423x = i4;
        return z3;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i4) {
        Drawable drawable = this.f2397f;
        if (drawable != null) {
            return drawable.setLevel(i4);
        }
        Drawable drawable2 = this.f2396e;
        if (drawable2 != null) {
            return drawable2.setLevel(i4);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f2397f;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        Drawable drawable2 = this.f2396e;
        if (drawable2 != null) {
            return drawable2.setState(iArr);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j4) {
        if (drawable != this.f2396e || getCallback() == null) {
            return;
        }
        getCallback().scheduleDrawable(this, runnable, j4);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i4) {
        if (this.f2398h && this.g == i4) {
            return;
        }
        this.f2398h = true;
        this.g = i4;
        Drawable drawable = this.f2396e;
        if (drawable != null) {
            if (this.f2402l == 0) {
                drawable.setAlpha(i4);
            } else {
                a(false);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z3) {
        c cVar = this.c;
        if (cVar.A != z3) {
            cVar.A = z3;
            Drawable drawable = this.f2396e;
            if (drawable != null) {
                drawable.setAutoMirrored(z3);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        c cVar = this.c;
        cVar.C = true;
        if (cVar.B != colorFilter) {
            cVar.B = colorFilter;
            Drawable drawable = this.f2396e;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setDither(boolean z3) {
        c cVar = this.c;
        if (cVar.f2422w != z3) {
            cVar.f2422w = z3;
            Drawable drawable = this.f2396e;
            if (drawable != null) {
                drawable.setDither(z3);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setHotspot(float f4, float f5) {
        Drawable drawable = this.f2396e;
        if (drawable != null) {
            a0.c.d(drawable, f4, f5);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setHotspotBounds(int i4, int i5, int i6, int i7) {
        Rect rect = this.f2395d;
        if (rect == null) {
            this.f2395d = new Rect(i4, i5, i6, i7);
        } else {
            rect.set(i4, i5, i6, i7);
        }
        Drawable drawable = this.f2396e;
        if (drawable != null) {
            a0.c.e(drawable, i4, i5, i6, i7);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        c cVar = this.c;
        cVar.F = true;
        if (cVar.D != colorStateList) {
            cVar.D = colorStateList;
            a0.c.h(this.f2396e, colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        c cVar = this.c;
        cVar.G = true;
        if (cVar.E != mode) {
            cVar.E = mode;
            a0.c.i(this.f2396e, mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z3, boolean z4) {
        boolean visible = super.setVisible(z3, z4);
        Drawable drawable = this.f2397f;
        if (drawable != null) {
            drawable.setVisible(z3, z4);
        }
        Drawable drawable2 = this.f2396e;
        if (drawable2 != null) {
            drawable2.setVisible(z3, z4);
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        if (drawable != this.f2396e || getCallback() == null) {
            return;
        }
        getCallback().unscheduleDrawable(this, runnable);
    }
}
