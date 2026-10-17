package m0;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import g0.s;
import java.util.Arrays;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class c {
    public static final a v = new a();

    /* renamed from: a, reason: collision with root package name */
    public int f2970a;

    /* renamed from: b, reason: collision with root package name */
    public int f2971b;

    /* renamed from: d, reason: collision with root package name */
    public float[] f2972d;

    /* renamed from: e, reason: collision with root package name */
    public float[] f2973e;

    /* renamed from: f, reason: collision with root package name */
    public float[] f2974f;
    public float[] g;

    /* renamed from: h, reason: collision with root package name */
    public int[] f2975h;

    /* renamed from: i, reason: collision with root package name */
    public int[] f2976i;

    /* renamed from: j, reason: collision with root package name */
    public int[] f2977j;

    /* renamed from: k, reason: collision with root package name */
    public int f2978k;

    /* renamed from: l, reason: collision with root package name */
    public VelocityTracker f2979l;

    /* renamed from: m, reason: collision with root package name */
    public final float f2980m;

    /* renamed from: n, reason: collision with root package name */
    public final float f2981n;
    public final int o;

    /* renamed from: p, reason: collision with root package name */
    public final OverScroller f2982p;

    /* renamed from: q, reason: collision with root package name */
    public final AbstractC0056c f2983q;

    /* renamed from: r, reason: collision with root package name */
    public View f2984r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f2985s;
    public final ViewGroup t;
    public int c = -1;

    /* renamed from: u, reason: collision with root package name */
    public final b f2986u = new b();

    public class a implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f4) {
            float f5 = f4 - 1.0f;
            return (f5 * f5 * f5 * f5 * f5) + 1.0f;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            c.this.p(0);
        }
    }

    /* renamed from: m0.c$c, reason: collision with other inner class name */
    public static abstract class AbstractC0056c {
        public abstract int a(View view, int i4);

        public abstract int b(View view, int i4);

        public int c(View view) {
            return 0;
        }

        public int d() {
            return 0;
        }

        public void e(View view, int i4) {
        }

        public abstract void f(int i4);

        public abstract void g(View view, int i4, int i5);

        public abstract void h(View view, float f4, float f5);

        public abstract boolean i(View view, int i4);
    }

    public c(Context context, ViewGroup viewGroup, AbstractC0056c abstractC0056c) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (abstractC0056c == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.t = viewGroup;
        this.f2983q = abstractC0056c;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.o = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f2971b = viewConfiguration.getScaledTouchSlop();
        this.f2980m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f2981n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f2982p = new OverScroller(context, v);
    }

    public final void a() {
        this.c = -1;
        float[] fArr = this.f2972d;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f2973e, 0.0f);
            Arrays.fill(this.f2974f, 0.0f);
            Arrays.fill(this.g, 0.0f);
            Arrays.fill(this.f2975h, 0);
            Arrays.fill(this.f2976i, 0);
            Arrays.fill(this.f2977j, 0);
            this.f2978k = 0;
        }
        VelocityTracker velocityTracker = this.f2979l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f2979l = null;
        }
    }

    public final void b(View view, int i4) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = this.t;
        if (parent != viewGroup) {
            throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + viewGroup + ")");
        }
        this.f2984r = view;
        this.c = i4;
        this.f2983q.e(view, i4);
        p(1);
    }

    public final boolean c(float f4, float f5, int i4, int i5) {
        float abs = Math.abs(f4);
        float abs2 = Math.abs(f5);
        if ((this.f2975h[i4] & i5) != i5 || (0 & i5) == 0 || (this.f2977j[i4] & i5) == i5 || (this.f2976i[i4] & i5) == i5) {
            return false;
        }
        int i6 = this.f2971b;
        if (abs <= i6 && abs2 <= i6) {
            return false;
        }
        if (abs < abs2 * 0.5f) {
            this.f2983q.getClass();
        }
        return (this.f2976i[i4] & i5) == 0 && abs > ((float) this.f2971b);
    }

    public final boolean d(View view, float f4, float f5) {
        if (view == null) {
            return false;
        }
        AbstractC0056c abstractC0056c = this.f2983q;
        boolean z3 = abstractC0056c.c(view) > 0;
        boolean z4 = abstractC0056c.d() > 0;
        if (!z3 || !z4) {
            return z3 ? Math.abs(f4) > ((float) this.f2971b) : z4 && Math.abs(f5) > ((float) this.f2971b);
        }
        float f6 = (f5 * f5) + (f4 * f4);
        int i4 = this.f2971b;
        return f6 > ((float) (i4 * i4));
    }

    public final void e(int i4) {
        float[] fArr = this.f2972d;
        if (fArr != null) {
            int i5 = this.f2978k;
            int i6 = 1 << i4;
            if ((i6 & i5) != 0) {
                fArr[i4] = 0.0f;
                this.f2973e[i4] = 0.0f;
                this.f2974f[i4] = 0.0f;
                this.g[i4] = 0.0f;
                this.f2975h[i4] = 0;
                this.f2976i[i4] = 0;
                this.f2977j[i4] = 0;
                this.f2978k = (i6 ^ (-1)) & i5;
            }
        }
    }

    public final int f(int i4, int i5, int i6) {
        if (i4 == 0) {
            return 0;
        }
        float width = this.t.getWidth() / 2;
        float sin = (((float) Math.sin((Math.min(1.0f, Math.abs(i4) / r0) - 0.5f) * 0.47123894f)) * width) + width;
        int abs = Math.abs(i5);
        return Math.min(abs > 0 ? Math.round(Math.abs(sin / abs) * 1000.0f) * 4 : (int) (((Math.abs(i4) / i6) + 1.0f) * 256.0f), 600);
    }

    public final boolean g() {
        if (this.f2970a == 2) {
            OverScroller overScroller = this.f2982p;
            boolean computeScrollOffset = overScroller.computeScrollOffset();
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int left = currX - this.f2984r.getLeft();
            int top = currY - this.f2984r.getTop();
            if (left != 0) {
                s.j(this.f2984r, left);
            }
            if (top != 0) {
                s.k(this.f2984r, top);
            }
            if (left != 0 || top != 0) {
                this.f2983q.g(this.f2984r, currX, currY);
            }
            if (computeScrollOffset && currX == overScroller.getFinalX() && currY == overScroller.getFinalY()) {
                overScroller.abortAnimation();
                computeScrollOffset = false;
            }
            if (!computeScrollOffset) {
                this.t.post(this.f2986u);
            }
        }
        return this.f2970a == 2;
    }

    public final View h(int i4, int i5) {
        ViewGroup viewGroup = this.t;
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            this.f2983q.getClass();
            View childAt = viewGroup.getChildAt(childCount);
            if (i4 >= childAt.getLeft() && i4 < childAt.getRight() && i5 >= childAt.getTop() && i5 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public final boolean i(int i4, int i5, int i6, int i7) {
        float f4;
        float f5;
        float f6;
        float f7;
        int left = this.f2984r.getLeft();
        int top = this.f2984r.getTop();
        int i8 = i4 - left;
        int i9 = i5 - top;
        OverScroller overScroller = this.f2982p;
        if (i8 == 0 && i9 == 0) {
            overScroller.abortAnimation();
            p(0);
            return false;
        }
        View view = this.f2984r;
        int i10 = (int) this.f2981n;
        int i11 = (int) this.f2980m;
        int abs = Math.abs(i6);
        if (abs < i10) {
            i6 = 0;
        } else if (abs > i11) {
            i6 = i6 > 0 ? i11 : -i11;
        }
        int abs2 = Math.abs(i7);
        if (abs2 < i10) {
            i7 = 0;
        } else if (abs2 > i11) {
            i7 = i7 > 0 ? i11 : -i11;
        }
        int abs3 = Math.abs(i8);
        int abs4 = Math.abs(i9);
        int abs5 = Math.abs(i6);
        int abs6 = Math.abs(i7);
        int i12 = abs5 + abs6;
        int i13 = abs3 + abs4;
        if (i6 != 0) {
            f4 = abs5;
            f5 = i12;
        } else {
            f4 = abs3;
            f5 = i13;
        }
        float f8 = f4 / f5;
        if (i7 != 0) {
            f6 = abs6;
            f7 = i12;
        } else {
            f6 = abs4;
            f7 = i13;
        }
        float f9 = f6 / f7;
        AbstractC0056c abstractC0056c = this.f2983q;
        overScroller.startScroll(left, top, i8, i9, (int) ((f(i9, i7, abstractC0056c.d()) * f9) + (f(i8, i6, abstractC0056c.c(view)) * f8)));
        p(2);
        return true;
    }

    public final boolean j(int i4) {
        if ((this.f2978k & (1 << i4)) != 0) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i4 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    public final void k(MotionEvent motionEvent) {
        int i4;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f2979l == null) {
            this.f2979l = VelocityTracker.obtain();
        }
        this.f2979l.addMovement(motionEvent);
        int i5 = 0;
        AbstractC0056c abstractC0056c = this.f2983q;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (this.f2970a != 1) {
                        int pointerCount = motionEvent.getPointerCount();
                        while (i5 < pointerCount) {
                            int pointerId = motionEvent.getPointerId(i5);
                            if (j(pointerId)) {
                                float x3 = motionEvent.getX(i5);
                                float y3 = motionEvent.getY(i5);
                                float f4 = x3 - this.f2972d[pointerId];
                                float f5 = y3 - this.f2973e[pointerId];
                                m(f4, f5, pointerId);
                                if (this.f2970a != 1) {
                                    View h4 = h((int) x3, (int) y3);
                                    if (d(h4, f4, f5) && s(h4, pointerId)) {
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            }
                            i5++;
                        }
                    } else {
                        if (!j(this.c)) {
                            return;
                        }
                        int findPointerIndex = motionEvent.findPointerIndex(this.c);
                        float x4 = motionEvent.getX(findPointerIndex);
                        float y4 = motionEvent.getY(findPointerIndex);
                        float[] fArr = this.f2974f;
                        int i6 = this.c;
                        int i7 = (int) (x4 - fArr[i6]);
                        int i8 = (int) (y4 - this.g[i6]);
                        int left = this.f2984r.getLeft() + i7;
                        int top = this.f2984r.getTop() + i8;
                        int left2 = this.f2984r.getLeft();
                        int top2 = this.f2984r.getTop();
                        if (i7 != 0) {
                            left = abstractC0056c.a(this.f2984r, left);
                            s.j(this.f2984r, left - left2);
                        }
                        if (i8 != 0) {
                            top = abstractC0056c.b(this.f2984r, top);
                            s.k(this.f2984r, top - top2);
                        }
                        if (i7 != 0 || i8 != 0) {
                            abstractC0056c.g(this.f2984r, left, top);
                        }
                    }
                    o(motionEvent);
                    return;
                }
                if (actionMasked != 3) {
                    if (actionMasked != 5) {
                        if (actionMasked != 6) {
                            return;
                        }
                        int pointerId2 = motionEvent.getPointerId(actionIndex);
                        if (this.f2970a == 1 && pointerId2 == this.c) {
                            int pointerCount2 = motionEvent.getPointerCount();
                            while (true) {
                                if (i5 >= pointerCount2) {
                                    i4 = -1;
                                    break;
                                }
                                int pointerId3 = motionEvent.getPointerId(i5);
                                if (pointerId3 != this.c) {
                                    View h5 = h((int) motionEvent.getX(i5), (int) motionEvent.getY(i5));
                                    View view = this.f2984r;
                                    if (h5 == view && s(view, pointerId3)) {
                                        i4 = this.c;
                                        break;
                                    }
                                }
                                i5++;
                            }
                            if (i4 == -1) {
                                l();
                            }
                        }
                        e(pointerId2);
                        return;
                    }
                    int pointerId4 = motionEvent.getPointerId(actionIndex);
                    float x5 = motionEvent.getX(actionIndex);
                    float y5 = motionEvent.getY(actionIndex);
                    n(x5, y5, pointerId4);
                    if (this.f2970a != 0) {
                        int i9 = (int) x5;
                        int i10 = (int) y5;
                        View view2 = this.f2984r;
                        if (view2 != null && i9 >= view2.getLeft() && i9 < view2.getRight() && i10 >= view2.getTop() && i10 < view2.getBottom()) {
                            i5 = 1;
                        }
                        if (i5 != 0) {
                            s(this.f2984r, pointerId4);
                            return;
                        }
                        return;
                    }
                    s(h((int) x5, (int) y5), pointerId4);
                    if ((this.f2975h[pointerId4] & 0) == 0) {
                        return;
                    }
                } else if (this.f2970a == 1) {
                    this.f2985s = true;
                    abstractC0056c.h(this.f2984r, 0.0f, 0.0f);
                    this.f2985s = false;
                    if (this.f2970a == 1) {
                        p(0);
                    }
                }
            } else if (this.f2970a == 1) {
                l();
            }
            a();
            return;
        }
        float x6 = motionEvent.getX();
        float y6 = motionEvent.getY();
        int pointerId5 = motionEvent.getPointerId(0);
        View h6 = h((int) x6, (int) y6);
        n(x6, y6, pointerId5);
        s(h6, pointerId5);
        if ((this.f2975h[pointerId5] & 0) == 0) {
            return;
        }
        abstractC0056c.getClass();
    }

    public final void l() {
        VelocityTracker velocityTracker = this.f2979l;
        float f4 = this.f2980m;
        velocityTracker.computeCurrentVelocity(1000, f4);
        float xVelocity = this.f2979l.getXVelocity(this.c);
        float abs = Math.abs(xVelocity);
        float f5 = 0.0f;
        float f6 = this.f2981n;
        if (abs < f6) {
            xVelocity = 0.0f;
        } else if (abs > f4) {
            xVelocity = xVelocity > 0.0f ? f4 : -f4;
        }
        float yVelocity = this.f2979l.getYVelocity(this.c);
        float abs2 = Math.abs(yVelocity);
        if (abs2 >= f6) {
            if (abs2 > f4) {
                if (yVelocity <= 0.0f) {
                    f4 = -f4;
                }
                f5 = f4;
            } else {
                f5 = yVelocity;
            }
        }
        this.f2985s = true;
        this.f2983q.h(this.f2984r, xVelocity, f5);
        this.f2985s = false;
        if (this.f2970a == 1) {
            p(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public final void m(float f4, float f5, int i4) {
        boolean c = c(f4, f5, i4, 1);
        boolean z3 = c;
        if (c(f5, f4, i4, 4)) {
            z3 = (c ? 1 : 0) | 4;
        }
        boolean z4 = z3;
        if (c(f4, f5, i4, 2)) {
            z4 = (z3 ? 1 : 0) | 2;
        }
        ?? r02 = z4;
        if (c(f5, f4, i4, 8)) {
            r02 = (z4 ? 1 : 0) | 8;
        }
        if (r02 != 0) {
            int[] iArr = this.f2976i;
            iArr[i4] = iArr[i4] | r02;
            this.f2983q.getClass();
        }
    }

    public final void n(float f4, float f5, int i4) {
        float[] fArr = this.f2972d;
        if (fArr == null || fArr.length <= i4) {
            int i5 = i4 + 1;
            float[] fArr2 = new float[i5];
            float[] fArr3 = new float[i5];
            float[] fArr4 = new float[i5];
            float[] fArr5 = new float[i5];
            int[] iArr = new int[i5];
            int[] iArr2 = new int[i5];
            int[] iArr3 = new int[i5];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f2973e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f2974f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f2975h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f2976i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f2977j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f2972d = fArr2;
            this.f2973e = fArr3;
            this.f2974f = fArr4;
            this.g = fArr5;
            this.f2975h = iArr;
            this.f2976i = iArr2;
            this.f2977j = iArr3;
        }
        float[] fArr9 = this.f2972d;
        this.f2974f[i4] = f4;
        fArr9[i4] = f4;
        float[] fArr10 = this.f2973e;
        this.g[i4] = f5;
        fArr10[i4] = f5;
        int[] iArr7 = this.f2975h;
        int i6 = (int) f4;
        int i7 = (int) f5;
        ViewGroup viewGroup = this.t;
        int left = viewGroup.getLeft();
        int i8 = this.o;
        int i9 = i6 < left + i8 ? 1 : 0;
        if (i7 < viewGroup.getTop() + i8) {
            i9 |= 4;
        }
        if (i6 > viewGroup.getRight() - i8) {
            i9 |= 2;
        }
        if (i7 > viewGroup.getBottom() - i8) {
            i9 |= 8;
        }
        iArr7[i4] = i9;
        this.f2978k |= 1 << i4;
    }

    public final void o(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i4 = 0; i4 < pointerCount; i4++) {
            int pointerId = motionEvent.getPointerId(i4);
            if (j(pointerId)) {
                float x3 = motionEvent.getX(i4);
                float y3 = motionEvent.getY(i4);
                this.f2974f[pointerId] = x3;
                this.g[pointerId] = y3;
            }
        }
    }

    public final void p(int i4) {
        this.t.removeCallbacks(this.f2986u);
        if (this.f2970a != i4) {
            this.f2970a = i4;
            this.f2983q.f(i4);
            if (this.f2970a == 0) {
                this.f2984r = null;
            }
        }
    }

    public final boolean q(int i4, int i5) {
        if (this.f2985s) {
            return i(i4, i5, (int) this.f2979l.getXVelocity(this.c), (int) this.f2979l.getYVelocity(this.c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0057, code lost:
    
        if ((r18.f2975h[r2] & 0) != 0) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x011b, code lost:
    
        r7.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00cf, code lost:
    
        if (r13 != r12) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0119, code lost:
    
        if ((r18.f2975h[r1] & 0) != 0) goto L71;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean r(android.view.MotionEvent r19) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.c.r(android.view.MotionEvent):boolean");
    }

    public final boolean s(View view, int i4) {
        if (view == this.f2984r && this.c == i4) {
            return true;
        }
        if (view == null || !this.f2983q.i(view, i4)) {
            return false;
        }
        this.c = i4;
        b(view, i4);
        return true;
    }
}
