package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import d.a;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class Toolbar extends ViewGroup {
    public CharSequence A;
    public ColorStateList B;
    public ColorStateList C;
    public boolean D;
    public boolean E;
    public final ArrayList<View> F;
    public final ArrayList<View> G;
    public final int[] H;
    public final a I;
    public d1 J;
    public androidx.appcompat.widget.c K;
    public d L;
    public boolean M;
    public final b N;
    public ActionMenuView c;

    /* renamed from: d, reason: collision with root package name */
    public c0 f377d;

    /* renamed from: e, reason: collision with root package name */
    public c0 f378e;

    /* renamed from: f, reason: collision with root package name */
    public l f379f;
    public n g;

    /* renamed from: h, reason: collision with root package name */
    public final Drawable f380h;

    /* renamed from: i, reason: collision with root package name */
    public final CharSequence f381i;

    /* renamed from: j, reason: collision with root package name */
    public l f382j;

    /* renamed from: k, reason: collision with root package name */
    public View f383k;

    /* renamed from: l, reason: collision with root package name */
    public Context f384l;

    /* renamed from: m, reason: collision with root package name */
    public int f385m;

    /* renamed from: n, reason: collision with root package name */
    public int f386n;
    public int o;

    /* renamed from: p, reason: collision with root package name */
    public final int f387p;

    /* renamed from: q, reason: collision with root package name */
    public final int f388q;

    /* renamed from: r, reason: collision with root package name */
    public int f389r;

    /* renamed from: s, reason: collision with root package name */
    public int f390s;
    public int t;

    /* renamed from: u, reason: collision with root package name */
    public int f391u;
    public s0 v;

    /* renamed from: w, reason: collision with root package name */
    public int f392w;

    /* renamed from: x, reason: collision with root package name */
    public int f393x;

    /* renamed from: y, reason: collision with root package name */
    public final int f394y;

    /* renamed from: z, reason: collision with root package name */
    public CharSequence f395z;

    public class a implements ActionMenuView.e {
        public a() {
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            androidx.appcompat.widget.c cVar;
            ActionMenuView actionMenuView = Toolbar.this.c;
            if (actionMenuView == null || (cVar = actionMenuView.v) == null) {
                return;
            }
            cVar.n();
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            d dVar = Toolbar.this.L;
            androidx.appcompat.view.menu.h hVar = dVar == null ? null : dVar.f397d;
            if (hVar != null) {
                hVar.collapseActionView();
            }
        }
    }

    public class d implements androidx.appcompat.view.menu.j {
        public androidx.appcompat.view.menu.f c;

        /* renamed from: d, reason: collision with root package name */
        public androidx.appcompat.view.menu.h f397d;

        public d() {
        }

        @Override // androidx.appcompat.view.menu.j
        public final void a(androidx.appcompat.view.menu.f fVar, boolean z3) {
        }

        @Override // androidx.appcompat.view.menu.j
        public final boolean c(androidx.appcompat.view.menu.h hVar) {
            Toolbar toolbar = Toolbar.this;
            KeyEvent.Callback callback = toolbar.f383k;
            if (callback instanceof i.b) {
                ((i.b) callback).onActionViewCollapsed();
            }
            toolbar.removeView(toolbar.f383k);
            toolbar.removeView(toolbar.f382j);
            toolbar.f383k = null;
            ArrayList<View> arrayList = toolbar.G;
            int size = arrayList.size();
            while (true) {
                size--;
                if (size < 0) {
                    arrayList.clear();
                    this.f397d = null;
                    toolbar.requestLayout();
                    hVar.C = false;
                    hVar.f222n.p(false);
                    return true;
                }
                toolbar.addView(arrayList.get(size));
            }
        }

        @Override // androidx.appcompat.view.menu.j
        public final boolean d() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.j
        public final Parcelable e() {
            return null;
        }

        @Override // androidx.appcompat.view.menu.j
        public final void g(Context context, androidx.appcompat.view.menu.f fVar) {
            androidx.appcompat.view.menu.h hVar;
            androidx.appcompat.view.menu.f fVar2 = this.c;
            if (fVar2 != null && (hVar = this.f397d) != null) {
                fVar2.d(hVar);
            }
            this.c = fVar;
        }

        @Override // androidx.appcompat.view.menu.j
        public final int getId() {
            return 0;
        }

        @Override // androidx.appcompat.view.menu.j
        public final void h(Parcelable parcelable) {
        }

        @Override // androidx.appcompat.view.menu.j
        public final boolean j(androidx.appcompat.view.menu.h hVar) {
            Toolbar toolbar = Toolbar.this;
            toolbar.c();
            ViewParent parent = toolbar.f382j.getParent();
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f382j);
                }
                toolbar.addView(toolbar.f382j);
            }
            View actionView = hVar.getActionView();
            toolbar.f383k = actionView;
            this.f397d = hVar;
            ViewParent parent2 = actionView.getParent();
            if (parent2 != toolbar) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar.f383k);
                }
                e eVar = new e();
                eVar.f2198a = (toolbar.f387p & 112) | 8388611;
                eVar.f399b = 2;
                toolbar.f383k.setLayoutParams(eVar);
                toolbar.addView(toolbar.f383k);
            }
            int childCount = toolbar.getChildCount();
            while (true) {
                childCount--;
                if (childCount < 0) {
                    break;
                }
                View childAt = toolbar.getChildAt(childCount);
                if (((e) childAt.getLayoutParams()).f399b != 2 && childAt != toolbar.c) {
                    toolbar.removeViewAt(childCount);
                    toolbar.G.add(childAt);
                }
            }
            toolbar.requestLayout();
            hVar.C = true;
            hVar.f222n.p(false);
            KeyEvent.Callback callback = toolbar.f383k;
            if (callback instanceof i.b) {
                ((i.b) callback).onActionViewExpanded();
            }
            return true;
        }

        @Override // androidx.appcompat.view.menu.j
        public final boolean l(androidx.appcompat.view.menu.m mVar) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.j
        public final void m(boolean z3) {
            if (this.f397d != null) {
                androidx.appcompat.view.menu.f fVar = this.c;
                boolean z4 = false;
                if (fVar != null) {
                    int size = fVar.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= size) {
                            break;
                        }
                        if (this.c.getItem(i4) == this.f397d) {
                            z4 = true;
                            break;
                        }
                        i4++;
                    }
                }
                if (z4) {
                    return;
                }
                c(this.f397d);
            }
        }
    }

    public static class e extends a.C0032a {

        /* renamed from: b, reason: collision with root package name */
        public int f399b;

        public e() {
            this.f399b = 0;
            this.f2198a = 8388627;
        }

        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f399b = 0;
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f399b = 0;
        }

        public e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f399b = 0;
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }

        public e(e eVar) {
            super((a.C0032a) eVar);
            this.f399b = 0;
            this.f399b = eVar.f399b;
        }

        public e(a.C0032a c0032a) {
            super(c0032a);
            this.f399b = 0;
        }
    }

    public interface f {
    }

    public static class g extends l0.a {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* renamed from: e, reason: collision with root package name */
        public int f400e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f401f;

        public class a implements Parcelable.ClassLoaderCreator<g> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new g(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i4) {
                return new g[i4];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final g createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new g(parcel, classLoader);
            }
        }

        public g(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f400e = parcel.readInt();
            this.f401f = parcel.readInt() != 0;
        }

        public g(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // l0.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i4) {
            parcel.writeParcelable(this.c, i4);
            parcel.writeInt(this.f400e);
            parcel.writeInt(this.f401f ? 1 : 0);
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, 2130903893);
        this.f394y = 8388627;
        this.F = new ArrayList<>();
        this.G = new ArrayList<>();
        this.H = new int[2];
        this.I = new a();
        this.N = new b();
        Context context2 = getContext();
        int[] iArr = androidx.navigation.s.F;
        a1 m4 = a1.m(context2, attributeSet, iArr, 2130903893);
        g0.s.q(this, context, iArr, attributeSet, m4.f428b, 2130903893);
        this.f386n = m4.i(28, 0);
        this.o = m4.i(19, 0);
        TypedArray typedArray = m4.f428b;
        this.f394y = typedArray.getInteger(0, 8388627);
        this.f387p = typedArray.getInteger(2, 48);
        int c4 = m4.c(22, 0);
        c4 = m4.l(27) ? m4.c(27, c4) : c4;
        this.f391u = c4;
        this.t = c4;
        this.f390s = c4;
        this.f389r = c4;
        int c5 = m4.c(25, -1);
        if (c5 >= 0) {
            this.f389r = c5;
        }
        int c6 = m4.c(24, -1);
        if (c6 >= 0) {
            this.f390s = c6;
        }
        int c7 = m4.c(26, -1);
        if (c7 >= 0) {
            this.t = c7;
        }
        int c8 = m4.c(23, -1);
        if (c8 >= 0) {
            this.f391u = c8;
        }
        this.f388q = m4.d(13, -1);
        int c9 = m4.c(9, Integer.MIN_VALUE);
        int c10 = m4.c(5, Integer.MIN_VALUE);
        int d4 = m4.d(7, 0);
        int d5 = m4.d(8, 0);
        if (this.v == null) {
            this.v = new s0();
        }
        s0 s0Var = this.v;
        s0Var.f596h = false;
        if (d4 != Integer.MIN_VALUE) {
            s0Var.f594e = d4;
            s0Var.f591a = d4;
        }
        if (d5 != Integer.MIN_VALUE) {
            s0Var.f595f = d5;
            s0Var.f592b = d5;
        }
        if (c9 != Integer.MIN_VALUE || c10 != Integer.MIN_VALUE) {
            s0Var.a(c9, c10);
        }
        this.f392w = m4.c(10, Integer.MIN_VALUE);
        this.f393x = m4.c(6, Integer.MIN_VALUE);
        this.f380h = m4.e(4);
        this.f381i = m4.k(3);
        CharSequence k4 = m4.k(21);
        if (!TextUtils.isEmpty(k4)) {
            setTitle(k4);
        }
        CharSequence k5 = m4.k(18);
        if (!TextUtils.isEmpty(k5)) {
            setSubtitle(k5);
        }
        this.f384l = getContext();
        setPopupTheme(m4.i(17, 0));
        Drawable e4 = m4.e(16);
        if (e4 != null) {
            setNavigationIcon(e4);
        }
        CharSequence k6 = m4.k(15);
        if (!TextUtils.isEmpty(k6)) {
            setNavigationContentDescription(k6);
        }
        Drawable e5 = m4.e(11);
        if (e5 != null) {
            setLogo(e5);
        }
        CharSequence k7 = m4.k(12);
        if (!TextUtils.isEmpty(k7)) {
            setLogoDescription(k7);
        }
        if (m4.l(29)) {
            setTitleTextColor(m4.b(29));
        }
        if (m4.l(20)) {
            setSubtitleTextColor(m4.b(20));
        }
        if (m4.l(14)) {
            k(m4.i(14, 0));
        }
        m4.n();
    }

    public static e g(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e ? new e((e) layoutParams) : layoutParams instanceof a.C0032a ? new e((a.C0032a) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new e((ViewGroup.MarginLayoutParams) layoutParams) : new e(layoutParams);
    }

    private MenuInflater getMenuInflater() {
        return new i.f(getContext());
    }

    public static int i(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    public static int j(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void a(int i4, ArrayList arrayList) {
        WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
        boolean z3 = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i4, getLayoutDirection());
        arrayList.clear();
        if (!z3) {
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                e eVar = (e) childAt.getLayoutParams();
                if (eVar.f399b == 0 && q(childAt)) {
                    int i6 = eVar.f2198a;
                    WeakHashMap<View, String> weakHashMap2 = g0.s.f2530a;
                    int layoutDirection = getLayoutDirection();
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i6, layoutDirection) & 7;
                    if (absoluteGravity2 != 1 && absoluteGravity2 != 3 && absoluteGravity2 != 5) {
                        absoluteGravity2 = layoutDirection == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        arrayList.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i7 = childCount - 1; i7 >= 0; i7--) {
            View childAt2 = getChildAt(i7);
            e eVar2 = (e) childAt2.getLayoutParams();
            if (eVar2.f399b == 0 && q(childAt2)) {
                int i8 = eVar2.f2198a;
                WeakHashMap<View, String> weakHashMap3 = g0.s.f2530a;
                int layoutDirection2 = getLayoutDirection();
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i8, layoutDirection2) & 7;
                if (absoluteGravity3 != 1 && absoluteGravity3 != 3 && absoluteGravity3 != 5) {
                    absoluteGravity3 = layoutDirection2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    public final void b(View view, boolean z3) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        e eVar = layoutParams == null ? new e() : !checkLayoutParams(layoutParams) ? g(layoutParams) : (e) layoutParams;
        eVar.f399b = 1;
        if (!z3 || this.f383k == null) {
            addView(view, eVar);
        } else {
            view.setLayoutParams(eVar);
            this.G.add(view);
        }
    }

    public final void c() {
        if (this.f382j == null) {
            l lVar = new l(getContext(), null, 2130903892);
            this.f382j = lVar;
            lVar.setImageDrawable(this.f380h);
            this.f382j.setContentDescription(this.f381i);
            e eVar = new e();
            eVar.f2198a = (this.f387p & 112) | 8388611;
            eVar.f399b = 2;
            this.f382j.setLayoutParams(eVar);
            this.f382j.setOnClickListener(new c());
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof e);
    }

    public final void d() {
        e();
        ActionMenuView actionMenuView = this.c;
        if (actionMenuView.f297r == null) {
            androidx.appcompat.view.menu.f fVar = (androidx.appcompat.view.menu.f) actionMenuView.getMenu();
            if (this.L == null) {
                this.L = new d();
            }
            this.c.setExpandedActionViewsExclusive(true);
            fVar.b(this.L, this.f384l);
        }
    }

    public final void e() {
        if (this.c == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext(), null);
            this.c = actionMenuView;
            actionMenuView.setPopupTheme(this.f385m);
            this.c.setOnMenuItemClickListener(this.I);
            ActionMenuView actionMenuView2 = this.c;
            actionMenuView2.f300w = null;
            actionMenuView2.f301x = null;
            e eVar = new e();
            eVar.f2198a = (this.f387p & 112) | 8388613;
            this.c.setLayoutParams(eVar);
            b(this.c, false);
        }
    }

    public final void f() {
        if (this.f379f == null) {
            this.f379f = new l(getContext(), null, 2130903892);
            e eVar = new e();
            eVar.f2198a = (this.f387p & 112) | 8388611;
            this.f379f.setLayoutParams(eVar);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new e();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return g(layoutParams);
    }

    public CharSequence getCollapseContentDescription() {
        l lVar = this.f382j;
        if (lVar != null) {
            return lVar.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        l lVar = this.f382j;
        if (lVar != null) {
            return lVar.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        s0 s0Var = this.v;
        if (s0Var != null) {
            return s0Var.g ? s0Var.f591a : s0Var.f592b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i4 = this.f393x;
        return i4 != Integer.MIN_VALUE ? i4 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        s0 s0Var = this.v;
        if (s0Var != null) {
            return s0Var.f591a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        s0 s0Var = this.v;
        if (s0Var != null) {
            return s0Var.f592b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        s0 s0Var = this.v;
        if (s0Var != null) {
            return s0Var.g ? s0Var.f592b : s0Var.f591a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i4 = this.f392w;
        return i4 != Integer.MIN_VALUE ? i4 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        androidx.appcompat.view.menu.f fVar;
        ActionMenuView actionMenuView = this.c;
        return actionMenuView != null && (fVar = actionMenuView.f297r) != null && fVar.hasVisibleItems() ? Math.max(getContentInsetEnd(), Math.max(this.f393x, 0)) : getContentInsetEnd();
    }

    public int getCurrentContentInsetLeft() {
        WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f392w, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        n nVar = this.g;
        if (nVar != null) {
            return nVar.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        n nVar = this.g;
        if (nVar != null) {
            return nVar.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        d();
        return this.c.getMenu();
    }

    public CharSequence getNavigationContentDescription() {
        l lVar = this.f379f;
        if (lVar != null) {
            return lVar.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        l lVar = this.f379f;
        if (lVar != null) {
            return lVar.getDrawable();
        }
        return null;
    }

    public androidx.appcompat.widget.c getOuterActionMenuPresenter() {
        return this.K;
    }

    public Drawable getOverflowIcon() {
        d();
        return this.c.getOverflowIcon();
    }

    Context getPopupContext() {
        return this.f384l;
    }

    public int getPopupTheme() {
        return this.f385m;
    }

    public CharSequence getSubtitle() {
        return this.A;
    }

    public final TextView getSubtitleTextView() {
        return this.f378e;
    }

    public CharSequence getTitle() {
        return this.f395z;
    }

    public int getTitleMarginBottom() {
        return this.f391u;
    }

    public int getTitleMarginEnd() {
        return this.f390s;
    }

    public int getTitleMarginStart() {
        return this.f389r;
    }

    public int getTitleMarginTop() {
        return this.t;
    }

    public final TextView getTitleTextView() {
        return this.f377d;
    }

    public h0 getWrapper() {
        if (this.J == null) {
            this.J = new d1(this);
        }
        return this.J;
    }

    public final int h(View view, int i4) {
        e eVar = (e) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i5 = i4 > 0 ? (measuredHeight - i4) / 2 : 0;
        int i6 = eVar.f2198a & 112;
        if (i6 != 16 && i6 != 48 && i6 != 80) {
            i6 = this.f394y & 112;
        }
        if (i6 == 48) {
            return getPaddingTop() - i5;
        }
        if (i6 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin) - i5;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int i7 = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i8 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
        if (i7 < i8) {
            i7 = i8;
        } else {
            int i9 = (((height - paddingBottom) - measuredHeight) - i7) - paddingTop;
            int i10 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
            if (i9 < i10) {
                i7 = Math.max(0, i7 - (i10 - i9));
            }
        }
        return paddingTop + i7;
    }

    public final void k(int i4) {
        getMenuInflater().inflate(i4, getMenu());
    }

    public final boolean l(View view) {
        return view.getParent() == this || this.G.contains(view);
    }

    public final int m(View view, int i4, int i5, int[] iArr) {
        e eVar = (e) view.getLayoutParams();
        int i6 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin - iArr[0];
        int max = Math.max(0, i6) + i4;
        iArr[0] = Math.max(0, -i6);
        int h4 = h(view, i5);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max, h4, max + measuredWidth, view.getMeasuredHeight() + h4);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) eVar).rightMargin + max;
    }

    public final int n(View view, int i4, int i5, int[] iArr) {
        e eVar = (e) view.getLayoutParams();
        int i6 = ((ViewGroup.MarginLayoutParams) eVar).rightMargin - iArr[1];
        int max = i4 - Math.max(0, i6);
        iArr[1] = Math.max(0, -i6);
        int h4 = h(view, i5);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max - measuredWidth, h4, max, view.getMeasuredHeight() + h4);
        return max - (measuredWidth + ((ViewGroup.MarginLayoutParams) eVar).leftMargin);
    }

    public final int o(View view, int i4, int i5, int i6, int i7, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i8 = marginLayoutParams.leftMargin - iArr[0];
        int i9 = marginLayoutParams.rightMargin - iArr[1];
        int max = Math.max(0, i9) + Math.max(0, i8);
        iArr[0] = Math.max(0, -i8);
        iArr[1] = Math.max(0, -i9);
        view.measure(ViewGroup.getChildMeasureSpec(i4, getPaddingRight() + getPaddingLeft() + max + i5, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i6, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i7, marginLayoutParams.height));
        return view.getMeasuredWidth() + max;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.N);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.E = false;
        }
        if (!this.E) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.E = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.E = false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0288 A[LOOP:0: B:45:0x0286->B:46:0x0288, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x02a4 A[LOOP:1: B:49:0x02a2->B:50:0x02a4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02c3 A[LOOP:2: B:53:0x02c1->B:54:0x02c3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0311 A[LOOP:3: B:62:0x030f->B:63:0x0311, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0213  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onLayout(boolean r20, int r21, int r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 802
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.Toolbar.onLayout(boolean, int, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0284  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r17, int r18) {
        /*
            Method dump skipped, instructions count: 649
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.Toolbar.onMeasure(int, int):void");
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem findItem;
        if (!(parcelable instanceof g)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        g gVar = (g) parcelable;
        super.onRestoreInstanceState(gVar.c);
        ActionMenuView actionMenuView = this.c;
        androidx.appcompat.view.menu.f fVar = actionMenuView != null ? actionMenuView.f297r : null;
        int i4 = gVar.f400e;
        if (i4 != 0 && this.L != null && fVar != null && (findItem = fVar.findItem(i4)) != null) {
            findItem.expandActionView();
        }
        if (gVar.f401f) {
            b bVar = this.N;
            removeCallbacks(bVar);
            post(bVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002f, code lost:
    
        if (r1 != Integer.MIN_VALUE) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x003d, code lost:
    
        if (r1 != Integer.MIN_VALUE) goto L32;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onRtlPropertiesChanged(int r3) {
        /*
            r2 = this;
            super.onRtlPropertiesChanged(r3)
            androidx.appcompat.widget.s0 r0 = r2.v
            if (r0 != 0) goto Le
            androidx.appcompat.widget.s0 r0 = new androidx.appcompat.widget.s0
            r0.<init>()
            r2.v = r0
        Le:
            androidx.appcompat.widget.s0 r0 = r2.v
            r1 = 1
            if (r3 != r1) goto L14
            goto L15
        L14:
            r1 = 0
        L15:
            boolean r3 = r0.g
            if (r1 != r3) goto L1a
            goto L48
        L1a:
            r0.g = r1
            boolean r3 = r0.f596h
            if (r3 == 0) goto L40
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 == 0) goto L32
            int r1 = r0.f593d
            if (r1 == r3) goto L29
            goto L2b
        L29:
            int r1 = r0.f594e
        L2b:
            r0.f591a = r1
            int r1 = r0.c
            if (r1 == r3) goto L44
            goto L46
        L32:
            int r1 = r0.c
            if (r1 == r3) goto L37
            goto L39
        L37:
            int r1 = r0.f594e
        L39:
            r0.f591a = r1
            int r1 = r0.f593d
            if (r1 == r3) goto L44
            goto L46
        L40:
            int r3 = r0.f594e
            r0.f591a = r3
        L44:
            int r1 = r0.f595f
        L46:
            r0.f592b = r1
        L48:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.Toolbar.onRtlPropertiesChanged(int):void");
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        androidx.appcompat.view.menu.h hVar;
        g gVar = new g(super.onSaveInstanceState());
        d dVar = this.L;
        if (dVar != null && (hVar = dVar.f397d) != null) {
            gVar.f400e = hVar.f211a;
        }
        ActionMenuView actionMenuView = this.c;
        boolean z3 = false;
        if (actionMenuView != null) {
            androidx.appcompat.widget.c cVar = actionMenuView.v;
            if (cVar != null && cVar.k()) {
                z3 = true;
            }
        }
        gVar.f401f = z3;
        return gVar;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.D = false;
        }
        if (!this.D) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.D = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.D = false;
        }
        return true;
    }

    public final void p(View view, int i4, int i5, int i6, int i7) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i4, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i5, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i6, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + 0, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i7 >= 0) {
            if (mode != 0) {
                i7 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i7);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final boolean q(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public void setCollapseContentDescription(int i4) {
        setCollapseContentDescription(i4 != 0 ? getContext().getText(i4) : null);
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        l lVar = this.f382j;
        if (lVar != null) {
            lVar.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(int i4) {
        setCollapseIcon(e.a.c(getContext(), i4));
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.f382j.setImageDrawable(drawable);
        } else {
            l lVar = this.f382j;
            if (lVar != null) {
                lVar.setImageDrawable(this.f380h);
            }
        }
    }

    public void setCollapsible(boolean z3) {
        this.M = z3;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i4) {
        if (i4 < 0) {
            i4 = Integer.MIN_VALUE;
        }
        if (i4 != this.f393x) {
            this.f393x = i4;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i4) {
        if (i4 < 0) {
            i4 = Integer.MIN_VALUE;
        }
        if (i4 != this.f392w) {
            this.f392w = i4;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i4) {
        setLogo(e.a.c(getContext(), i4));
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.g == null) {
                this.g = new n(getContext());
            }
            if (!l(this.g)) {
                b(this.g, true);
            }
        } else {
            n nVar = this.g;
            if (nVar != null && l(nVar)) {
                removeView(this.g);
                this.G.remove(this.g);
            }
        }
        n nVar2 = this.g;
        if (nVar2 != null) {
            nVar2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(int i4) {
        setLogoDescription(getContext().getText(i4));
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.g == null) {
            this.g = new n(getContext());
        }
        n nVar = this.g;
        if (nVar != null) {
            nVar.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(int i4) {
        setNavigationContentDescription(i4 != 0 ? getContext().getText(i4) : null);
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            f();
        }
        l lVar = this.f379f;
        if (lVar != null) {
            lVar.setContentDescription(charSequence);
        }
    }

    public void setNavigationIcon(int i4) {
        setNavigationIcon(e.a.c(getContext(), i4));
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            f();
            if (!l(this.f379f)) {
                b(this.f379f, true);
            }
        } else {
            l lVar = this.f379f;
            if (lVar != null && l(lVar)) {
                removeView(this.f379f);
                this.G.remove(this.f379f);
            }
        }
        l lVar2 = this.f379f;
        if (lVar2 != null) {
            lVar2.setImageDrawable(drawable);
        }
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        f();
        this.f379f.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(f fVar) {
    }

    public void setOverflowIcon(Drawable drawable) {
        d();
        this.c.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i4) {
        if (this.f385m != i4) {
            this.f385m = i4;
            if (i4 == 0) {
                this.f384l = getContext();
            } else {
                this.f384l = new ContextThemeWrapper(getContext(), i4);
            }
        }
    }

    public void setSubtitle(int i4) {
        setSubtitle(getContext().getText(i4));
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            c0 c0Var = this.f378e;
            if (c0Var != null && l(c0Var)) {
                removeView(this.f378e);
                this.G.remove(this.f378e);
            }
        } else {
            if (this.f378e == null) {
                Context context = getContext();
                c0 c0Var2 = new c0(context, null);
                this.f378e = c0Var2;
                c0Var2.setSingleLine();
                this.f378e.setEllipsize(TextUtils.TruncateAt.END);
                int i4 = this.o;
                if (i4 != 0) {
                    this.f378e.setTextAppearance(context, i4);
                }
                ColorStateList colorStateList = this.C;
                if (colorStateList != null) {
                    this.f378e.setTextColor(colorStateList);
                }
            }
            if (!l(this.f378e)) {
                b(this.f378e, true);
            }
        }
        c0 c0Var3 = this.f378e;
        if (c0Var3 != null) {
            c0Var3.setText(charSequence);
        }
        this.A = charSequence;
    }

    public void setSubtitleTextColor(int i4) {
        setSubtitleTextColor(ColorStateList.valueOf(i4));
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.C = colorStateList;
        c0 c0Var = this.f378e;
        if (c0Var != null) {
            c0Var.setTextColor(colorStateList);
        }
    }

    public void setTitle(int i4) {
        setTitle(getContext().getText(i4));
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            c0 c0Var = this.f377d;
            if (c0Var != null && l(c0Var)) {
                removeView(this.f377d);
                this.G.remove(this.f377d);
            }
        } else {
            if (this.f377d == null) {
                Context context = getContext();
                c0 c0Var2 = new c0(context, null);
                this.f377d = c0Var2;
                c0Var2.setSingleLine();
                this.f377d.setEllipsize(TextUtils.TruncateAt.END);
                int i4 = this.f386n;
                if (i4 != 0) {
                    this.f377d.setTextAppearance(context, i4);
                }
                ColorStateList colorStateList = this.B;
                if (colorStateList != null) {
                    this.f377d.setTextColor(colorStateList);
                }
            }
            if (!l(this.f377d)) {
                b(this.f377d, true);
            }
        }
        c0 c0Var3 = this.f377d;
        if (c0Var3 != null) {
            c0Var3.setText(charSequence);
        }
        this.f395z = charSequence;
    }

    public void setTitleMarginBottom(int i4) {
        this.f391u = i4;
        requestLayout();
    }

    public void setTitleMarginEnd(int i4) {
        this.f390s = i4;
        requestLayout();
    }

    public void setTitleMarginStart(int i4) {
        this.f389r = i4;
        requestLayout();
    }

    public void setTitleMarginTop(int i4) {
        this.t = i4;
        requestLayout();
    }

    public void setTitleTextColor(int i4) {
        setTitleTextColor(ColorStateList.valueOf(i4));
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.B = colorStateList;
        c0 c0Var = this.f377d;
        if (c0Var != null) {
            c0Var.setTextColor(colorStateList);
        }
    }
}
