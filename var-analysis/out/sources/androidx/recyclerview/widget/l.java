package androidx.recyclerview.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class l extends RecyclerView.k implements RecyclerView.o {
    public static final int[] C = {R.attr.state_pressed};
    public static final int[] D = new int[0];
    public int A;
    public final a B;

    /* renamed from: a, reason: collision with root package name */
    public final int f1495a;

    /* renamed from: b, reason: collision with root package name */
    public final int f1496b;
    public final StateListDrawable c;

    /* renamed from: d, reason: collision with root package name */
    public final Drawable f1497d;

    /* renamed from: e, reason: collision with root package name */
    public final int f1498e;

    /* renamed from: f, reason: collision with root package name */
    public final int f1499f;
    public final StateListDrawable g;

    /* renamed from: h, reason: collision with root package name */
    public final Drawable f1500h;

    /* renamed from: i, reason: collision with root package name */
    public final int f1501i;

    /* renamed from: j, reason: collision with root package name */
    public final int f1502j;

    /* renamed from: k, reason: collision with root package name */
    public int f1503k;

    /* renamed from: l, reason: collision with root package name */
    public int f1504l;

    /* renamed from: m, reason: collision with root package name */
    public float f1505m;

    /* renamed from: n, reason: collision with root package name */
    public int f1506n;
    public int o;

    /* renamed from: p, reason: collision with root package name */
    public float f1507p;

    /* renamed from: s, reason: collision with root package name */
    public RecyclerView f1510s;

    /* renamed from: z, reason: collision with root package name */
    public final ValueAnimator f1515z;

    /* renamed from: q, reason: collision with root package name */
    public int f1508q = 0;

    /* renamed from: r, reason: collision with root package name */
    public int f1509r = 0;
    public boolean t = false;

    /* renamed from: u, reason: collision with root package name */
    public boolean f1511u = false;
    public int v = 0;

    /* renamed from: w, reason: collision with root package name */
    public int f1512w = 0;

    /* renamed from: x, reason: collision with root package name */
    public final int[] f1513x = new int[2];

    /* renamed from: y, reason: collision with root package name */
    public final int[] f1514y = new int[2];

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            l lVar = l.this;
            int i4 = lVar.A;
            ValueAnimator valueAnimator = lVar.f1515z;
            if (i4 == 1) {
                valueAnimator.cancel();
            } else if (i4 != 2) {
                return;
            }
            lVar.A = 3;
            valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
            valueAnimator.setDuration(500);
            valueAnimator.start();
        }
    }

    public class b extends RecyclerView.p {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.p
        public final void b(RecyclerView recyclerView, int i4, int i5) {
            int computeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
            int computeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
            l lVar = l.this;
            int computeVerticalScrollRange = lVar.f1510s.computeVerticalScrollRange();
            int i6 = lVar.f1509r;
            int i7 = computeVerticalScrollRange - i6;
            int i8 = lVar.f1495a;
            lVar.t = i7 > 0 && i6 >= i8;
            int computeHorizontalScrollRange = lVar.f1510s.computeHorizontalScrollRange();
            int i9 = lVar.f1508q;
            boolean z3 = computeHorizontalScrollRange - i9 > 0 && i9 >= i8;
            lVar.f1511u = z3;
            boolean z4 = lVar.t;
            if (!z4 && !z3) {
                if (lVar.v != 0) {
                    lVar.i(0);
                    return;
                }
                return;
            }
            if (z4) {
                float f4 = i6;
                lVar.f1504l = (int) ((((f4 / 2.0f) + computeVerticalScrollOffset) * f4) / computeVerticalScrollRange);
                lVar.f1503k = Math.min(i6, (i6 * i6) / computeVerticalScrollRange);
            }
            if (lVar.f1511u) {
                float f5 = computeHorizontalScrollOffset;
                float f6 = i9;
                lVar.o = (int) ((((f6 / 2.0f) + f5) * f6) / computeHorizontalScrollRange);
                lVar.f1506n = Math.min(i9, (i9 * i9) / computeHorizontalScrollRange);
            }
            int i10 = lVar.v;
            if (i10 == 0 || i10 == 1) {
                lVar.i(1);
            }
        }
    }

    public class c extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        public boolean f1517a = false;

        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.f1517a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (this.f1517a) {
                this.f1517a = false;
                return;
            }
            l lVar = l.this;
            if (((Float) lVar.f1515z.getAnimatedValue()).floatValue() == 0.0f) {
                lVar.A = 0;
                lVar.i(0);
            } else {
                lVar.A = 2;
                lVar.f1510s.invalidate();
            }
        }
    }

    public class d implements ValueAnimator.AnimatorUpdateListener {
        public d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            l lVar = l.this;
            lVar.c.setAlpha(floatValue);
            lVar.f1497d.setAlpha(floatValue);
            lVar.f1510s.invalidate();
        }
    }

    public l(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i4, int i5, int i6) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f1515z = ofFloat;
        this.A = 0;
        a aVar = new a();
        this.B = aVar;
        b bVar = new b();
        this.c = stateListDrawable;
        this.f1497d = drawable;
        this.g = stateListDrawable2;
        this.f1500h = drawable2;
        this.f1498e = Math.max(i4, stateListDrawable.getIntrinsicWidth());
        this.f1499f = Math.max(i4, drawable.getIntrinsicWidth());
        this.f1501i = Math.max(i4, stateListDrawable2.getIntrinsicWidth());
        this.f1502j = Math.max(i4, drawable2.getIntrinsicWidth());
        this.f1495a = i5;
        this.f1496b = i6;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        ofFloat.addListener(new c());
        ofFloat.addUpdateListener(new d());
        RecyclerView recyclerView2 = this.f1510s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            RecyclerView.l lVar = recyclerView2.f1294n;
            if (lVar != null) {
                lVar.c("Cannot remove item decoration during a scroll  or layout");
            }
            ArrayList<RecyclerView.k> arrayList = recyclerView2.o;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                recyclerView2.setWillNotDraw(recyclerView2.getOverScrollMode() == 2);
            }
            recyclerView2.M();
            recyclerView2.requestLayout();
            RecyclerView recyclerView3 = this.f1510s;
            recyclerView3.f1296p.remove(this);
            if (recyclerView3.f1298q == this) {
                recyclerView3.f1298q = null;
            }
            ArrayList arrayList2 = this.f1510s.f1281g0;
            if (arrayList2 != null) {
                arrayList2.remove(bVar);
            }
            this.f1510s.removeCallbacks(aVar);
        }
        this.f1510s = recyclerView;
        if (recyclerView != null) {
            recyclerView.g(this);
            this.f1510s.f1296p.add(this);
            this.f1510s.h(bVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final boolean a(MotionEvent motionEvent) {
        int i4 = this.v;
        if (i4 == 1) {
            boolean g = g(motionEvent.getX(), motionEvent.getY());
            boolean f4 = f(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() == 0 && (g || f4)) {
                if (f4) {
                    this.f1512w = 1;
                    this.f1507p = (int) motionEvent.getX();
                } else if (g) {
                    this.f1512w = 2;
                    this.f1505m = (int) motionEvent.getY();
                }
                i(2);
                return true;
            }
        } else if (i4 == 2) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final void b() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00bc, code lost:
    
        if (r9 >= 0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0114, code lost:
    
        if (r5 >= 0) goto L49;
     */
    @Override // androidx.recyclerview.widget.RecyclerView.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.l.c(android.view.MotionEvent):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.k
    public final void e(Canvas canvas) {
        int i4;
        if (this.f1508q != this.f1510s.getWidth() || this.f1509r != this.f1510s.getHeight()) {
            this.f1508q = this.f1510s.getWidth();
            this.f1509r = this.f1510s.getHeight();
            i(0);
            return;
        }
        if (this.A != 0) {
            if (this.t) {
                int i5 = this.f1508q;
                int i6 = this.f1498e;
                int i7 = i5 - i6;
                int i8 = this.f1504l;
                int i9 = this.f1503k;
                int i10 = i8 - (i9 / 2);
                StateListDrawable stateListDrawable = this.c;
                stateListDrawable.setBounds(0, 0, i6, i9);
                int i11 = this.f1509r;
                int i12 = this.f1499f;
                Drawable drawable = this.f1497d;
                drawable.setBounds(0, 0, i12, i11);
                RecyclerView recyclerView = this.f1510s;
                WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
                if (recyclerView.getLayoutDirection() == 1) {
                    drawable.draw(canvas);
                    canvas.translate(i6, i10);
                    canvas.scale(-1.0f, 1.0f);
                    stateListDrawable.draw(canvas);
                    canvas.scale(1.0f, 1.0f);
                    i4 = -i6;
                } else {
                    canvas.translate(i7, 0.0f);
                    drawable.draw(canvas);
                    canvas.translate(0.0f, i10);
                    stateListDrawable.draw(canvas);
                    i4 = -i7;
                }
                canvas.translate(i4, -i10);
            }
            if (this.f1511u) {
                int i13 = this.f1509r;
                int i14 = this.f1501i;
                int i15 = i13 - i14;
                int i16 = this.o;
                int i17 = this.f1506n;
                int i18 = i16 - (i17 / 2);
                StateListDrawable stateListDrawable2 = this.g;
                stateListDrawable2.setBounds(0, 0, i17, i14);
                int i19 = this.f1508q;
                int i20 = this.f1502j;
                Drawable drawable2 = this.f1500h;
                drawable2.setBounds(0, 0, i19, i20);
                canvas.translate(0.0f, i15);
                drawable2.draw(canvas);
                canvas.translate(i18, 0.0f);
                stateListDrawable2.draw(canvas);
                canvas.translate(-i18, -i15);
            }
        }
    }

    public final boolean f(float f4, float f5) {
        if (f5 >= this.f1509r - this.f1501i) {
            int i4 = this.o;
            int i5 = this.f1506n;
            if (f4 >= i4 - (i5 / 2) && f4 <= (i5 / 2) + i4) {
                return true;
            }
        }
        return false;
    }

    public final boolean g(float f4, float f5) {
        RecyclerView recyclerView = this.f1510s;
        WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
        boolean z3 = recyclerView.getLayoutDirection() == 1;
        int i4 = this.f1498e;
        if (z3) {
            if (f4 > i4 / 2) {
                return false;
            }
        } else if (f4 < this.f1508q - i4) {
            return false;
        }
        int i5 = this.f1504l;
        int i6 = this.f1503k / 2;
        return f5 >= ((float) (i5 - i6)) && f5 <= ((float) (i6 + i5));
    }

    public final void h(int i4) {
        RecyclerView recyclerView = this.f1510s;
        a aVar = this.B;
        recyclerView.removeCallbacks(aVar);
        this.f1510s.postDelayed(aVar, i4);
    }

    public final void i(int i4) {
        int i5;
        StateListDrawable stateListDrawable = this.c;
        if (i4 == 2 && this.v != 2) {
            stateListDrawable.setState(C);
            this.f1510s.removeCallbacks(this.B);
        }
        if (i4 == 0) {
            this.f1510s.invalidate();
        } else {
            j();
        }
        if (this.v != 2 || i4 == 2) {
            i5 = i4 == 1 ? 1500 : 1200;
            this.v = i4;
        }
        stateListDrawable.setState(D);
        h(i5);
        this.v = i4;
    }

    public final void j() {
        int i4 = this.A;
        ValueAnimator valueAnimator = this.f1515z;
        if (i4 != 0) {
            if (i4 != 3) {
                return;
            } else {
                valueAnimator.cancel();
            }
        }
        this.A = 1;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        valueAnimator.setDuration(500L);
        valueAnimator.setStartDelay(0L);
        valueAnimator.start();
    }
}
