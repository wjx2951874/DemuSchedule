package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.j0;
import androidx.appcompat.widget.o0;
import androidx.appcompat.widget.p;
import androidx.appcompat.widget.p0;
import g0.s;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b extends j.d implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public ViewTreeObserver A;
    public PopupWindow.OnDismissListener B;
    public boolean C;

    /* renamed from: d, reason: collision with root package name */
    public final Context f156d;

    /* renamed from: e, reason: collision with root package name */
    public final int f157e;

    /* renamed from: f, reason: collision with root package name */
    public final int f158f;
    public final int g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f159h;

    /* renamed from: i, reason: collision with root package name */
    public final Handler f160i;

    /* renamed from: q, reason: collision with root package name */
    public View f167q;

    /* renamed from: r, reason: collision with root package name */
    public View f168r;

    /* renamed from: s, reason: collision with root package name */
    public int f169s;
    public boolean t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f170u;
    public int v;

    /* renamed from: w, reason: collision with root package name */
    public int f171w;

    /* renamed from: y, reason: collision with root package name */
    public boolean f173y;

    /* renamed from: z, reason: collision with root package name */
    public j.a f174z;

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f161j = new ArrayList();

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f162k = new ArrayList();

    /* renamed from: l, reason: collision with root package name */
    public final a f163l = new a();

    /* renamed from: m, reason: collision with root package name */
    public final ViewOnAttachStateChangeListenerC0002b f164m = new ViewOnAttachStateChangeListenerC0002b();

    /* renamed from: n, reason: collision with root package name */
    public final c f165n = new c();
    public int o = 0;

    /* renamed from: p, reason: collision with root package name */
    public int f166p = 0;

    /* renamed from: x, reason: collision with root package name */
    public boolean f172x = false;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            b bVar = b.this;
            if (bVar.b()) {
                ArrayList arrayList = bVar.f162k;
                if (arrayList.size() <= 0 || ((d) arrayList.get(0)).f175a.f567z) {
                    return;
                }
                View view = bVar.f168r;
                if (view == null || !view.isShown()) {
                    bVar.dismiss();
                    return;
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((d) it.next()).f175a.f();
                }
            }
        }
    }

    /* renamed from: androidx.appcompat.view.menu.b$b, reason: collision with other inner class name */
    public class ViewOnAttachStateChangeListenerC0002b implements View.OnAttachStateChangeListener {
        public ViewOnAttachStateChangeListenerC0002b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            b bVar = b.this;
            ViewTreeObserver viewTreeObserver = bVar.A;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    bVar.A = view.getViewTreeObserver();
                }
                bVar.A.removeGlobalOnLayoutListener(bVar.f163l);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public class c implements o0 {
        public c() {
        }

        @Override // androidx.appcompat.widget.o0
        public final void a(f fVar, MenuItem menuItem) {
            b.this.f160i.removeCallbacksAndMessages(fVar);
        }

        @Override // androidx.appcompat.widget.o0
        public final void h(f fVar, h hVar) {
            b bVar = b.this;
            bVar.f160i.removeCallbacksAndMessages(null);
            ArrayList arrayList = bVar.f162k;
            int size = arrayList.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size) {
                    i4 = -1;
                    break;
                } else if (fVar == ((d) arrayList.get(i4)).f176b) {
                    break;
                } else {
                    i4++;
                }
            }
            if (i4 == -1) {
                return;
            }
            int i5 = i4 + 1;
            bVar.f160i.postAtTime(new androidx.appcompat.view.menu.c(this, i5 < arrayList.size() ? (d) arrayList.get(i5) : null, hVar, fVar), fVar, SystemClock.uptimeMillis() + 200);
        }
    }

    public static class d {

        /* renamed from: a, reason: collision with root package name */
        public final p0 f175a;

        /* renamed from: b, reason: collision with root package name */
        public final f f176b;
        public final int c;

        public d(p0 p0Var, f fVar, int i4) {
            this.f175a = p0Var;
            this.f176b = fVar;
            this.c = i4;
        }
    }

    public b(Context context, View view, int i4, int i5, boolean z3) {
        this.f156d = context;
        this.f167q = view;
        this.f158f = i4;
        this.g = i5;
        this.f159h = z3;
        WeakHashMap<View, String> weakHashMap = s.f2530a;
        this.f169s = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.f157e = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(2131099671));
        this.f160i = new Handler();
    }

    @Override // androidx.appcompat.view.menu.j
    public final void a(f fVar, boolean z3) {
        int i4;
        ArrayList arrayList = this.f162k;
        int size = arrayList.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                i5 = -1;
                break;
            } else if (fVar == ((d) arrayList.get(i5)).f176b) {
                break;
            } else {
                i5++;
            }
        }
        if (i5 < 0) {
            return;
        }
        int i6 = i5 + 1;
        if (i6 < arrayList.size()) {
            ((d) arrayList.get(i6)).f176b.c(false);
        }
        d dVar = (d) arrayList.remove(i5);
        dVar.f176b.r(this);
        boolean z4 = this.C;
        p0 p0Var = dVar.f175a;
        if (z4) {
            if (Build.VERSION.SDK_INT >= 23) {
                p0Var.A.setExitTransition(null);
            } else {
                p0Var.getClass();
            }
            p0Var.A.setAnimationStyle(0);
        }
        p0Var.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            i4 = ((d) arrayList.get(size2 - 1)).c;
        } else {
            View view = this.f167q;
            WeakHashMap<View, String> weakHashMap = s.f2530a;
            i4 = view.getLayoutDirection() == 1 ? 0 : 1;
        }
        this.f169s = i4;
        if (size2 != 0) {
            if (z3) {
                ((d) arrayList.get(0)).f176b.c(false);
                return;
            }
            return;
        }
        dismiss();
        j.a aVar = this.f174z;
        if (aVar != null) {
            aVar.a(fVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.A;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.A.removeGlobalOnLayoutListener(this.f163l);
            }
            this.A = null;
        }
        this.f168r.removeOnAttachStateChangeListener(this.f164m);
        this.B.onDismiss();
    }

    @Override // j.f
    public final boolean b() {
        ArrayList arrayList = this.f162k;
        return arrayList.size() > 0 && ((d) arrayList.get(0)).f175a.b();
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean d() {
        return false;
    }

    @Override // j.f
    public final void dismiss() {
        ArrayList arrayList = this.f162k;
        int size = arrayList.size();
        if (size <= 0) {
            return;
        }
        d[] dVarArr = (d[]) arrayList.toArray(new d[size]);
        while (true) {
            size--;
            if (size < 0) {
                return;
            }
            d dVar = dVarArr[size];
            if (dVar.f175a.b()) {
                dVar.f175a.dismiss();
            }
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final Parcelable e() {
        return null;
    }

    @Override // j.f
    public final void f() {
        if (b()) {
            return;
        }
        ArrayList arrayList = this.f161j;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            x((f) it.next());
        }
        arrayList.clear();
        View view = this.f167q;
        this.f168r = view;
        if (view != null) {
            boolean z3 = this.A == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.A = viewTreeObserver;
            if (z3) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f163l);
            }
            this.f168r.addOnAttachStateChangeListener(this.f164m);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final void h(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.j
    public final void i(j.a aVar) {
        this.f174z = aVar;
    }

    @Override // j.f
    public final j0 k() {
        ArrayList arrayList = this.f162k;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((d) arrayList.get(arrayList.size() - 1)).f175a.f550e;
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean l(m mVar) {
        Iterator it = this.f162k.iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            if (mVar == dVar.f176b) {
                dVar.f175a.f550e.requestFocus();
                return true;
            }
        }
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        n(mVar);
        j.a aVar = this.f174z;
        if (aVar != null) {
            aVar.b(mVar);
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void m(boolean z3) {
        Iterator it = this.f162k.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = ((d) it.next()).f175a.f550e.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((e) adapter).notifyDataSetChanged();
        }
    }

    @Override // j.d
    public final void n(f fVar) {
        fVar.b(this, this.f156d);
        if (b()) {
            x(fVar);
        } else {
            this.f161j.add(fVar);
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        d dVar;
        ArrayList arrayList = this.f162k;
        int size = arrayList.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                dVar = null;
                break;
            }
            dVar = (d) arrayList.get(i4);
            if (!dVar.f175a.b()) {
                break;
            } else {
                i4++;
            }
        }
        if (dVar != null) {
            dVar.f176b.c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i4, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i4 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // j.d
    public final void p(View view) {
        if (this.f167q != view) {
            this.f167q = view;
            int i4 = this.o;
            WeakHashMap<View, String> weakHashMap = s.f2530a;
            this.f166p = Gravity.getAbsoluteGravity(i4, view.getLayoutDirection());
        }
    }

    @Override // j.d
    public final void q(boolean z3) {
        this.f172x = z3;
    }

    @Override // j.d
    public final void r(int i4) {
        if (this.o != i4) {
            this.o = i4;
            View view = this.f167q;
            WeakHashMap<View, String> weakHashMap = s.f2530a;
            this.f166p = Gravity.getAbsoluteGravity(i4, view.getLayoutDirection());
        }
    }

    @Override // j.d
    public final void s(int i4) {
        this.t = true;
        this.v = i4;
    }

    @Override // j.d
    public final void t(PopupWindow.OnDismissListener onDismissListener) {
        this.B = onDismissListener;
    }

    @Override // j.d
    public final void u(boolean z3) {
        this.f173y = z3;
    }

    @Override // j.d
    public final void v(int i4) {
        this.f170u = true;
        this.f171w = i4;
    }

    public final void x(f fVar) {
        View view;
        d dVar;
        char c4;
        int i4;
        int i5;
        int width;
        MenuItem menuItem;
        e eVar;
        int i6;
        int firstVisiblePosition;
        Context context = this.f156d;
        LayoutInflater from = LayoutInflater.from(context);
        e eVar2 = new e(fVar, from, this.f159h, 2131427339);
        if (!b() && this.f172x) {
            eVar2.f186e = true;
        } else if (b()) {
            eVar2.f186e = j.d.w(fVar);
        }
        int o = j.d.o(eVar2, context, this.f157e);
        p0 p0Var = new p0(context, this.f158f, this.g);
        p0Var.E = this.f165n;
        p0Var.f561r = this;
        p pVar = p0Var.A;
        pVar.setOnDismissListener(this);
        p0Var.f560q = this.f167q;
        p0Var.f558n = this.f166p;
        p0Var.f567z = true;
        pVar.setFocusable(true);
        pVar.setInputMethodMode(2);
        p0Var.o(eVar2);
        p0Var.r(o);
        p0Var.f558n = this.f166p;
        ArrayList arrayList = this.f162k;
        if (arrayList.size() > 0) {
            dVar = (d) arrayList.get(arrayList.size() - 1);
            f fVar2 = dVar.f176b;
            int size = fVar2.size();
            int i7 = 0;
            while (true) {
                if (i7 >= size) {
                    menuItem = null;
                    break;
                }
                menuItem = fVar2.getItem(i7);
                if (menuItem.hasSubMenu() && fVar == menuItem.getSubMenu()) {
                    break;
                } else {
                    i7++;
                }
            }
            if (menuItem != null) {
                j0 j0Var = dVar.f175a.f550e;
                ListAdapter adapter = j0Var.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    i6 = headerViewListAdapter.getHeadersCount();
                    eVar = (e) headerViewListAdapter.getWrappedAdapter();
                } else {
                    eVar = (e) adapter;
                    i6 = 0;
                }
                int count = eVar.getCount();
                int i8 = 0;
                while (true) {
                    if (i8 >= count) {
                        i8 = -1;
                        break;
                    } else if (menuItem == eVar.getItem(i8)) {
                        break;
                    } else {
                        i8++;
                    }
                }
                if (i8 != -1 && (firstVisiblePosition = (i8 + i6) - j0Var.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < j0Var.getChildCount()) {
                    view = j0Var.getChildAt(firstVisiblePosition);
                }
            }
            view = null;
        } else {
            view = null;
            dVar = null;
        }
        if (view != null) {
            if (Build.VERSION.SDK_INT <= 28) {
                Method method = p0.F;
                if (method != null) {
                    try {
                        method.invoke(pVar, Boolean.FALSE);
                    } catch (Exception unused) {
                        Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                    }
                }
            } else {
                pVar.setTouchModal(false);
            }
            int i9 = Build.VERSION.SDK_INT;
            if (i9 >= 23) {
                pVar.setEnterTransition(null);
            }
            j0 j0Var2 = ((d) arrayList.get(arrayList.size() - 1)).f175a.f550e;
            int[] iArr = new int[2];
            j0Var2.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            this.f168r.getWindowVisibleDisplayFrame(rect);
            int i10 = (this.f169s != 1 ? iArr[0] - o >= 0 : (j0Var2.getWidth() + iArr[0]) + o > rect.right) ? 0 : 1;
            boolean z3 = i10 == 1;
            this.f169s = i10;
            if (i9 >= 26) {
                p0Var.f560q = view;
                i5 = 0;
                i4 = 0;
            } else {
                int[] iArr2 = new int[2];
                this.f167q.getLocationOnScreen(iArr2);
                int[] iArr3 = new int[2];
                view.getLocationOnScreen(iArr3);
                if ((this.f166p & 7) == 5) {
                    c4 = 0;
                    iArr2[0] = this.f167q.getWidth() + iArr2[0];
                    iArr3[0] = view.getWidth() + iArr3[0];
                } else {
                    c4 = 0;
                }
                i4 = iArr3[c4] - iArr2[c4];
                i5 = iArr3[1] - iArr2[1];
            }
            if ((this.f166p & 5) != 5) {
                if (z3) {
                    width = i4 + view.getWidth();
                    p0Var.f552h = width;
                    p0Var.f557m = true;
                    p0Var.f556l = true;
                    p0Var.n(i5);
                }
                width = i4 - o;
                p0Var.f552h = width;
                p0Var.f557m = true;
                p0Var.f556l = true;
                p0Var.n(i5);
            } else if (z3) {
                width = i4 + o;
                p0Var.f552h = width;
                p0Var.f557m = true;
                p0Var.f556l = true;
                p0Var.n(i5);
            } else {
                o = view.getWidth();
                width = i4 - o;
                p0Var.f552h = width;
                p0Var.f557m = true;
                p0Var.f556l = true;
                p0Var.n(i5);
            }
        } else {
            if (this.t) {
                p0Var.f552h = this.v;
            }
            if (this.f170u) {
                p0Var.n(this.f171w);
            }
            Rect rect2 = this.c;
            p0Var.f566y = rect2 != null ? new Rect(rect2) : null;
        }
        arrayList.add(new d(p0Var, fVar, this.f169s));
        p0Var.f();
        j0 j0Var3 = p0Var.f550e;
        j0Var3.setOnKeyListener(this);
        if (dVar == null && this.f173y && fVar.f200m != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(2131427346, (ViewGroup) j0Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(fVar.f200m);
            j0Var3.addHeaderView(frameLayout, null, false);
            p0Var.f();
        }
    }
}
