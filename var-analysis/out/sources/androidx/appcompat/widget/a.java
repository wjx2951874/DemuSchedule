package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public abstract class a extends ViewGroup {
    public final C0003a c;

    /* renamed from: d, reason: collision with root package name */
    public final Context f405d;

    /* renamed from: e, reason: collision with root package name */
    public ActionMenuView f406e;

    /* renamed from: f, reason: collision with root package name */
    public c f407f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public g0.z f408h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f409i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f410j;

    /* renamed from: androidx.appcompat.widget.a$a, reason: collision with other inner class name */
    public class C0003a implements g0.a0 {
        public boolean c = false;

        /* renamed from: d, reason: collision with root package name */
        public int f411d;

        public C0003a() {
        }

        @Override // g0.a0
        public final void a() {
            if (this.c) {
                return;
            }
            a aVar = a.this;
            aVar.f408h = null;
            a.super.setVisibility(this.f411d);
        }

        @Override // g0.a0
        public final void c(View view) {
            this.c = true;
        }

        @Override // g0.a0
        public final void d() {
            a.super.setVisibility(0);
            this.c = false;
        }
    }

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public a(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        this.c = new C0003a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(2130903043, typedValue, true) || typedValue.resourceId == 0) {
            this.f405d = context;
        } else {
            this.f405d = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }

    public static int c(View view, int i4, int i5) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i4, Integer.MIN_VALUE), i5);
        return Math.max(0, (i4 - view.getMeasuredWidth()) - 0);
    }

    public static int d(View view, int i4, int i5, int i6, boolean z3) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i7 = ((i6 - measuredHeight) / 2) + i5;
        if (z3) {
            view.layout(i4 - measuredWidth, i7, i4, measuredHeight + i7);
        } else {
            view.layout(i4, i7, i4 + measuredWidth, measuredHeight + i7);
        }
        return z3 ? -measuredWidth : measuredWidth;
    }

    public final g0.z e(long j4, int i4) {
        g0.z zVar = this.f408h;
        if (zVar != null) {
            zVar.b();
        }
        C0003a c0003a = this.c;
        if (i4 != 0) {
            g0.z a4 = g0.s.a(this);
            a4.a(0.0f);
            a4.c(j4);
            a.this.f408h = a4;
            c0003a.f411d = i4;
            a4.d(c0003a);
            return a4;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        g0.z a5 = g0.s.a(this);
        a5.a(1.0f);
        a5.c(j4);
        a.this.f408h = a5;
        c0003a.f411d = i4;
        a5.d(c0003a);
        return a5;
    }

    public int getAnimatedVisibility() {
        return this.f408h != null ? this.c.f411d : getVisibility();
    }

    public int getContentHeight() {
        return this.g;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(null, androidx.navigation.s.f1206i, 2130903046, 0);
        setContentHeight(obtainStyledAttributes.getLayoutDimension(13, 0));
        obtainStyledAttributes.recycle();
        c cVar = this.f407f;
        if (cVar != null) {
            Configuration configuration2 = cVar.f149d.getResources().getConfiguration();
            int i4 = configuration2.screenWidthDp;
            int i5 = configuration2.screenHeightDp;
            cVar.f439s = (configuration2.smallestScreenWidthDp > 600 || i4 > 600 || (i4 > 960 && i5 > 720) || (i4 > 720 && i5 > 960)) ? 5 : (i4 >= 500 || (i4 > 640 && i5 > 480) || (i4 > 480 && i5 > 640)) ? 4 : i4 >= 360 ? 3 : 2;
            androidx.appcompat.view.menu.f fVar = cVar.f150e;
            if (fVar != null) {
                fVar.p(true);
            }
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f410j = false;
        }
        if (!this.f410j) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f410j = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f410j = false;
        }
        return true;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f409i = false;
        }
        if (!this.f409i) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f409i = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f409i = false;
        }
        return true;
    }

    public void setContentHeight(int i4) {
        this.g = i4;
        requestLayout();
    }

    @Override // android.view.View
    public void setVisibility(int i4) {
        if (i4 != getVisibility()) {
            g0.z zVar = this.f408h;
            if (zVar != null) {
                zVar.b();
            }
            super.setVisibility(i4);
        }
    }
}
