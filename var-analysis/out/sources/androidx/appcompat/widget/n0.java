package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class n0 implements j.f {
    public static final Method B;
    public static final Method C;
    public static final Method D;
    public final p A;
    public final Context c;

    /* renamed from: d, reason: collision with root package name */
    public ListAdapter f549d;

    /* renamed from: e, reason: collision with root package name */
    public j0 f550e;

    /* renamed from: h, reason: collision with root package name */
    public int f552h;

    /* renamed from: i, reason: collision with root package name */
    public int f553i;

    /* renamed from: k, reason: collision with root package name */
    public boolean f555k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f556l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f557m;

    /* renamed from: p, reason: collision with root package name */
    public b f559p;

    /* renamed from: q, reason: collision with root package name */
    public View f560q;

    /* renamed from: r, reason: collision with root package name */
    public AdapterView.OnItemClickListener f561r;

    /* renamed from: w, reason: collision with root package name */
    public final Handler f564w;

    /* renamed from: y, reason: collision with root package name */
    public Rect f566y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f567z;

    /* renamed from: f, reason: collision with root package name */
    public final int f551f = -2;
    public int g = -2;

    /* renamed from: j, reason: collision with root package name */
    public final int f554j = 1002;

    /* renamed from: n, reason: collision with root package name */
    public int f558n = 0;
    public final int o = Integer.MAX_VALUE;

    /* renamed from: s, reason: collision with root package name */
    public final e f562s = new e();
    public final d t = new d();

    /* renamed from: u, reason: collision with root package name */
    public final c f563u = new c();
    public final a v = new a();

    /* renamed from: x, reason: collision with root package name */
    public final Rect f565x = new Rect();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            j0 j0Var = n0.this.f550e;
            if (j0Var != null) {
                j0Var.setListSelectionHidden(true);
                j0Var.requestLayout();
            }
        }
    }

    public class b extends DataSetObserver {
        public b() {
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            n0 n0Var = n0.this;
            if (n0Var.b()) {
                n0Var.f();
            }
        }

        @Override // android.database.DataSetObserver
        public final void onInvalidated() {
            n0.this.dismiss();
        }
    }

    public class c implements AbsListView.OnScrollListener {
        public c() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScroll(AbsListView absListView, int i4, int i5, int i6) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScrollStateChanged(AbsListView absListView, int i4) {
            if (i4 == 1) {
                n0 n0Var = n0.this;
                if ((n0Var.A.getInputMethodMode() == 2) || n0Var.A.getContentView() == null) {
                    return;
                }
                Handler handler = n0Var.f564w;
                e eVar = n0Var.f562s;
                handler.removeCallbacks(eVar);
                eVar.run();
            }
        }
    }

    public class d implements View.OnTouchListener {
        public d() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            p pVar;
            int action = motionEvent.getAction();
            int x3 = (int) motionEvent.getX();
            int y3 = (int) motionEvent.getY();
            n0 n0Var = n0.this;
            if (action == 0 && (pVar = n0Var.A) != null && pVar.isShowing() && x3 >= 0) {
                p pVar2 = n0Var.A;
                if (x3 < pVar2.getWidth() && y3 >= 0 && y3 < pVar2.getHeight()) {
                    n0Var.f564w.postDelayed(n0Var.f562s, 250L);
                    return false;
                }
            }
            if (action != 1) {
                return false;
            }
            n0Var.f564w.removeCallbacks(n0Var.f562s);
            return false;
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            n0 n0Var = n0.this;
            j0 j0Var = n0Var.f550e;
            if (j0Var != null) {
                WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
                if (!j0Var.isAttachedToWindow() || n0Var.f550e.getCount() <= n0Var.f550e.getChildCount() || n0Var.f550e.getChildCount() > n0Var.o) {
                    return;
                }
                n0Var.A.setInputMethodMode(2);
                n0Var.f();
            }
        }
    }

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                B = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                D = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                C = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, Boolean.TYPE);
            } catch (NoSuchMethodException unused3) {
                Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
            }
        }
    }

    public n0(Context context, AttributeSet attributeSet, int i4, int i5) {
        this.c = context;
        this.f564w = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.navigation.s.v, i4, i5);
        this.f552h = obtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.f553i = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f555k = true;
        }
        obtainStyledAttributes.recycle();
        p pVar = new p(context, attributeSet, i4, i5);
        this.A = pVar;
        pVar.setInputMethodMode(1);
    }

    @Override // j.f
    public final boolean b() {
        return this.A.isShowing();
    }

    public final void c(int i4) {
        this.f552h = i4;
    }

    public final int d() {
        return this.f552h;
    }

    @Override // j.f
    public final void dismiss() {
        p pVar = this.A;
        pVar.dismiss();
        pVar.setContentView(null);
        this.f550e = null;
        this.f564w.removeCallbacks(this.f562s);
    }

    @Override // j.f
    public final void f() {
        int i4;
        int maxAvailableHeight;
        int paddingBottom;
        j0 j0Var;
        j0 j0Var2 = this.f550e;
        p pVar = this.A;
        Context context = this.c;
        if (j0Var2 == null) {
            j0 q4 = q(context, !this.f567z);
            this.f550e = q4;
            q4.setAdapter(this.f549d);
            this.f550e.setOnItemClickListener(this.f561r);
            this.f550e.setFocusable(true);
            this.f550e.setFocusableInTouchMode(true);
            this.f550e.setOnItemSelectedListener(new m0(this));
            this.f550e.setOnScrollListener(this.f563u);
            pVar.setContentView(this.f550e);
        }
        Drawable background = pVar.getBackground();
        Rect rect = this.f565x;
        if (background != null) {
            background.getPadding(rect);
            int i5 = rect.top;
            i4 = rect.bottom + i5;
            if (!this.f555k) {
                this.f553i = -i5;
            }
        } else {
            rect.setEmpty();
            i4 = 0;
        }
        boolean z3 = pVar.getInputMethodMode() == 2;
        View view = this.f560q;
        int i6 = this.f553i;
        if (Build.VERSION.SDK_INT <= 23) {
            Method method = C;
            if (method != null) {
                try {
                    maxAvailableHeight = ((Integer) method.invoke(pVar, view, Integer.valueOf(i6), Boolean.valueOf(z3))).intValue();
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
                }
            }
            maxAvailableHeight = pVar.getMaxAvailableHeight(view, i6);
        } else {
            maxAvailableHeight = pVar.getMaxAvailableHeight(view, i6, z3);
        }
        int i7 = this.f551f;
        if (i7 == -1) {
            paddingBottom = maxAvailableHeight + i4;
        } else {
            int i8 = this.g;
            int a4 = this.f550e.a(i8 != -2 ? i8 != -1 ? View.MeasureSpec.makeMeasureSpec(i8, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE), maxAvailableHeight + 0);
            paddingBottom = a4 + (a4 > 0 ? this.f550e.getPaddingBottom() + this.f550e.getPaddingTop() + i4 + 0 : 0);
        }
        boolean z4 = pVar.getInputMethodMode() == 2;
        j0.f.b(pVar, this.f554j);
        if (pVar.isShowing()) {
            View view2 = this.f560q;
            WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
            if (view2.isAttachedToWindow()) {
                int i9 = this.g;
                if (i9 == -1) {
                    i9 = -1;
                } else if (i9 == -2) {
                    i9 = this.f560q.getWidth();
                }
                if (i7 == -1) {
                    i7 = z4 ? paddingBottom : -1;
                    int i10 = this.g;
                    if (z4) {
                        pVar.setWidth(i10 == -1 ? -1 : 0);
                        pVar.setHeight(0);
                    } else {
                        pVar.setWidth(i10 == -1 ? -1 : 0);
                        pVar.setHeight(-1);
                    }
                } else if (i7 == -2) {
                    i7 = paddingBottom;
                }
                pVar.setOutsideTouchable(true);
                View view3 = this.f560q;
                int i11 = this.f552h;
                int i12 = this.f553i;
                if (i9 < 0) {
                    i9 = -1;
                }
                pVar.update(view3, i11, i12, i9, i7 < 0 ? -1 : i7);
                return;
            }
            return;
        }
        int i13 = this.g;
        if (i13 == -1) {
            i13 = -1;
        } else if (i13 == -2) {
            i13 = this.f560q.getWidth();
        }
        if (i7 == -1) {
            i7 = -1;
        } else if (i7 == -2) {
            i7 = paddingBottom;
        }
        pVar.setWidth(i13);
        pVar.setHeight(i7);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = B;
            if (method2 != null) {
                try {
                    method2.invoke(pVar, Boolean.TRUE);
                } catch (Exception unused2) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            pVar.setIsClippedToScreen(true);
        }
        pVar.setOutsideTouchable(true);
        pVar.setTouchInterceptor(this.t);
        if (this.f557m) {
            j0.f.a(pVar, this.f556l);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method3 = D;
            if (method3 != null) {
                try {
                    method3.invoke(pVar, this.f566y);
                } catch (Exception e4) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e4);
                }
            }
        } else {
            pVar.setEpicenterBounds(this.f566y);
        }
        pVar.showAsDropDown(this.f560q, this.f552h, this.f553i, this.f558n);
        this.f550e.setSelection(-1);
        if ((!this.f567z || this.f550e.isInTouchMode()) && (j0Var = this.f550e) != null) {
            j0Var.setListSelectionHidden(true);
            j0Var.requestLayout();
        }
        if (this.f567z) {
            return;
        }
        this.f564w.post(this.v);
    }

    public final int g() {
        if (this.f555k) {
            return this.f553i;
        }
        return 0;
    }

    public final Drawable i() {
        return this.A.getBackground();
    }

    @Override // j.f
    public final j0 k() {
        return this.f550e;
    }

    public final void m(Drawable drawable) {
        this.A.setBackgroundDrawable(drawable);
    }

    public final void n(int i4) {
        this.f553i = i4;
        this.f555k = true;
    }

    public void o(ListAdapter listAdapter) {
        b bVar = this.f559p;
        if (bVar == null) {
            this.f559p = new b();
        } else {
            ListAdapter listAdapter2 = this.f549d;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(bVar);
            }
        }
        this.f549d = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f559p);
        }
        j0 j0Var = this.f550e;
        if (j0Var != null) {
            j0Var.setAdapter(this.f549d);
        }
    }

    public j0 q(Context context, boolean z3) {
        return new j0(context, z3);
    }

    public final void r(int i4) {
        Drawable background = this.A.getBackground();
        if (background == null) {
            this.g = i4;
            return;
        }
        Rect rect = this.f565x;
        background.getPadding(rect);
        this.g = rect.left + rect.right + i4;
    }
}
