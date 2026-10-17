package androidx.appcompat.widget;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class f1 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* renamed from: l, reason: collision with root package name */
    public static f1 f490l;

    /* renamed from: m, reason: collision with root package name */
    public static f1 f491m;
    public final View c;

    /* renamed from: d, reason: collision with root package name */
    public final CharSequence f492d;

    /* renamed from: e, reason: collision with root package name */
    public final int f493e;

    /* renamed from: f, reason: collision with root package name */
    public final a f494f = new a();
    public final b g = new b();

    /* renamed from: h, reason: collision with root package name */
    public int f495h;

    /* renamed from: i, reason: collision with root package name */
    public int f496i;

    /* renamed from: j, reason: collision with root package name */
    public g1 f497j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f498k;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            f1.this.c(false);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            f1.this.a();
        }
    }

    public f1(CharSequence charSequence, View view) {
        this.c = view;
        this.f492d = charSequence;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        Method method = g0.w.f2543a;
        this.f493e = Build.VERSION.SDK_INT >= 28 ? viewConfiguration.getScaledHoverSlop() : viewConfiguration.getScaledTouchSlop() / 2;
        this.f495h = Integer.MAX_VALUE;
        this.f496i = Integer.MAX_VALUE;
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    public static void b(f1 f1Var) {
        f1 f1Var2 = f490l;
        if (f1Var2 != null) {
            f1Var2.c.removeCallbacks(f1Var2.f494f);
        }
        f490l = f1Var;
        if (f1Var != null) {
            f1Var.c.postDelayed(f1Var.f494f, ViewConfiguration.getLongPressTimeout());
        }
    }

    public final void a() {
        f1 f1Var = f491m;
        View view = this.c;
        if (f1Var == this) {
            f491m = null;
            g1 g1Var = this.f497j;
            if (g1Var != null) {
                View view2 = g1Var.f502b;
                if (view2.getParent() != null) {
                    ((WindowManager) g1Var.f501a.getSystemService("window")).removeView(view2);
                }
                this.f497j = null;
                this.f495h = Integer.MAX_VALUE;
                this.f496i = Integer.MAX_VALUE;
                view.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (f490l == this) {
            b(null);
        }
        view.removeCallbacks(this.g);
    }

    public final void c(boolean z3) {
        int height;
        int i4;
        String str;
        int i5;
        String str2;
        long longPressTimeout;
        long j4;
        long j5;
        WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
        View view = this.c;
        if (view.isAttachedToWindow()) {
            b(null);
            f1 f1Var = f491m;
            if (f1Var != null) {
                f1Var.a();
            }
            f491m = this;
            this.f498k = z3;
            g1 g1Var = new g1(view.getContext());
            this.f497j = g1Var;
            int i6 = this.f495h;
            int i7 = this.f496i;
            boolean z4 = this.f498k;
            View view2 = g1Var.f502b;
            boolean z5 = view2.getParent() != null;
            Context context = g1Var.f501a;
            if (z5) {
                if (view2.getParent() != null) {
                    ((WindowManager) context.getSystemService("window")).removeView(view2);
                }
            }
            g1Var.c.setText(this.f492d);
            WindowManager.LayoutParams layoutParams = g1Var.f503d;
            layoutParams.token = view.getApplicationWindowToken();
            int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(2131100043);
            if (view.getWidth() < dimensionPixelOffset) {
                i6 = view.getWidth() / 2;
            }
            if (view.getHeight() >= dimensionPixelOffset) {
                int dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(2131100042);
                height = i7 + dimensionPixelOffset2;
                i4 = i7 - dimensionPixelOffset2;
            } else {
                height = view.getHeight();
                i4 = 0;
            }
            layoutParams.gravity = 49;
            int dimensionPixelOffset3 = context.getResources().getDimensionPixelOffset(z4 ? 2131100046 : 2131100045);
            View rootView = view.getRootView();
            ViewGroup.LayoutParams layoutParams2 = rootView.getLayoutParams();
            if (!(layoutParams2 instanceof WindowManager.LayoutParams) || ((WindowManager.LayoutParams) layoutParams2).type != 2) {
                Context context2 = view.getContext();
                while (true) {
                    if (!(context2 instanceof ContextWrapper)) {
                        break;
                    }
                    if (context2 instanceof Activity) {
                        rootView = ((Activity) context2).getWindow().getDecorView();
                        break;
                    }
                    context2 = ((ContextWrapper) context2).getBaseContext();
                }
            }
            if (rootView == null) {
                Log.e("TooltipPopup", "Cannot find app view");
                str2 = "window";
            } else {
                Rect rect = g1Var.f504e;
                rootView.getWindowVisibleDisplayFrame(rect);
                if (rect.left >= 0 || rect.top >= 0) {
                    str = "window";
                    i5 = 0;
                } else {
                    Resources resources = context.getResources();
                    str = "window";
                    int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
                    int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
                    DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                    i5 = 0;
                    rect.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
                }
                int[] iArr = g1Var.g;
                rootView.getLocationOnScreen(iArr);
                int[] iArr2 = g1Var.f505f;
                view.getLocationOnScreen(iArr2);
                int i8 = iArr2[i5] - iArr[i5];
                iArr2[i5] = i8;
                iArr2[1] = iArr2[1] - iArr[1];
                layoutParams.x = (i8 + i6) - (rootView.getWidth() / 2);
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i5, i5);
                view2.measure(makeMeasureSpec, makeMeasureSpec);
                int measuredHeight = view2.getMeasuredHeight();
                int i9 = iArr2[1];
                int i10 = ((i4 + i9) - dimensionPixelOffset3) - measuredHeight;
                int i11 = i9 + height + dimensionPixelOffset3;
                if (!z4 ? measuredHeight + i11 <= rect.height() : i10 < 0) {
                    layoutParams.y = i10;
                } else {
                    layoutParams.y = i11;
                }
                str2 = str;
            }
            ((WindowManager) context.getSystemService(str2)).addView(view2, layoutParams);
            view.addOnAttachStateChangeListener(this);
            if (this.f498k) {
                j5 = 2500;
            } else {
                if ((view.getWindowSystemUiVisibility() & 1) == 1) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j4 = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j4 = 15000;
                }
                j5 = j4 - longPressTimeout;
            }
            b bVar = this.g;
            view.removeCallbacks(bVar);
            view.postDelayed(bVar, j5);
        }
    }

    @Override // android.view.View.OnHoverListener
    public final boolean onHover(View view, MotionEvent motionEvent) {
        boolean z3;
        if (this.f497j != null && this.f498k) {
            return false;
        }
        View view2 = this.c;
        AccessibilityManager accessibilityManager = (AccessibilityManager) view2.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                this.f495h = Integer.MAX_VALUE;
                this.f496i = Integer.MAX_VALUE;
                a();
            }
        } else if (view2.isEnabled() && this.f497j == null) {
            int x3 = (int) motionEvent.getX();
            int y3 = (int) motionEvent.getY();
            int abs = Math.abs(x3 - this.f495h);
            int i4 = this.f493e;
            if (abs > i4 || Math.abs(y3 - this.f496i) > i4) {
                this.f495h = x3;
                this.f496i = y3;
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                b(this);
            }
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        this.f495h = view.getWidth() / 2;
        this.f496i = view.getHeight() / 2;
        c(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        a();
    }
}
