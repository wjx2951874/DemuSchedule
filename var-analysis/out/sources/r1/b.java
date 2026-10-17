package r1;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import g0.s;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public abstract class b<V extends View> extends d<V> {
    public a c;

    /* renamed from: d, reason: collision with root package name */
    public OverScroller f3500d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f3501e;

    /* renamed from: f, reason: collision with root package name */
    public int f3502f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public int f3503h;

    /* renamed from: i, reason: collision with root package name */
    public VelocityTracker f3504i;

    public class a implements Runnable {
        public final CoordinatorLayout c;

        /* renamed from: d, reason: collision with root package name */
        public final V f3505d;

        public a(CoordinatorLayout coordinatorLayout, V v) {
            this.c = coordinatorLayout;
            this.f3505d = v;
        }

        @Override // java.lang.Runnable
        public final void run() {
            b bVar;
            OverScroller overScroller;
            V v = this.f3505d;
            if (v == null || (overScroller = (bVar = b.this).f3500d) == null) {
                return;
            }
            boolean computeScrollOffset = overScroller.computeScrollOffset();
            CoordinatorLayout coordinatorLayout = this.c;
            if (!computeScrollOffset) {
                bVar.y(v, coordinatorLayout);
                return;
            }
            bVar.A(coordinatorLayout, v, bVar.f3500d.getCurrY());
            WeakHashMap<View, String> weakHashMap = s.f2530a;
            v.postOnAnimation(this);
        }
    }

    public b() {
        this.f3502f = -1;
        this.f3503h = -1;
    }

    public b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3502f = -1;
        this.f3503h = -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A(CoordinatorLayout coordinatorLayout, View view, int i4) {
        z(coordinatorLayout, view, i4, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean g(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        int findPointerIndex;
        if (this.f3503h < 0) {
            this.f3503h = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f3501e) {
            int i4 = this.f3502f;
            if (i4 == -1 || (findPointerIndex = motionEvent.findPointerIndex(i4)) == -1) {
                return false;
            }
            int y3 = (int) motionEvent.getY(findPointerIndex);
            if (Math.abs(y3 - this.g) > this.f3503h) {
                this.g = y3;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f3502f = -1;
            int x3 = (int) motionEvent.getX();
            int y4 = (int) motionEvent.getY();
            boolean z3 = u(v) && coordinatorLayout.l(v, x3, y4);
            this.f3501e = z3;
            if (z3) {
                this.g = y4;
                this.f3502f = motionEvent.getPointerId(0);
                if (this.f3504i == null) {
                    this.f3504i = VelocityTracker.obtain();
                }
                OverScroller overScroller = this.f3500d;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.f3500d.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.f3504i;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00db A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00cb  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean r(androidx.coordinatorlayout.widget.CoordinatorLayout r20, V r21, android.view.MotionEvent r22) {
        /*
            Method dump skipped, instructions count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r1.b.r(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    public boolean u(V v) {
        return false;
    }

    public int v(V v) {
        return -v.getHeight();
    }

    public int w(V v) {
        return v.getHeight();
    }

    public int x() {
        return s();
    }

    public void y(View view, CoordinatorLayout coordinatorLayout) {
    }

    public int z(CoordinatorLayout coordinatorLayout, V v, int i4, int i5, int i6) {
        int o;
        int s3 = s();
        if (i5 == 0 || s3 < i5 || s3 > i6 || s3 == (o = androidx.navigation.s.o(i4, i5, i6))) {
            return 0;
        }
        e eVar = this.f3510a;
        if (eVar == null) {
            this.f3511b = o;
        } else if (eVar.f3514d != o) {
            eVar.f3514d = o;
            eVar.a();
        }
        return s3 - o;
    }
}
