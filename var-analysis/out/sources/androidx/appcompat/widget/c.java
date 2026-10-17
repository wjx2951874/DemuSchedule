package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.widget.ActionMenuView;
import java.util.ArrayList;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class c extends androidx.appcompat.view.menu.a {
    public int A;

    /* renamed from: l, reason: collision with root package name */
    public d f433l;

    /* renamed from: m, reason: collision with root package name */
    public Drawable f434m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f435n;
    public boolean o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f436p;

    /* renamed from: q, reason: collision with root package name */
    public int f437q;

    /* renamed from: r, reason: collision with root package name */
    public int f438r;

    /* renamed from: s, reason: collision with root package name */
    public int f439s;
    public boolean t;

    /* renamed from: u, reason: collision with root package name */
    public final SparseBooleanArray f440u;
    public e v;

    /* renamed from: w, reason: collision with root package name */
    public a f441w;

    /* renamed from: x, reason: collision with root package name */
    public RunnableC0004c f442x;

    /* renamed from: y, reason: collision with root package name */
    public b f443y;

    /* renamed from: z, reason: collision with root package name */
    public final f f444z;

    public class a extends androidx.appcompat.view.menu.i {
        public a(Context context, androidx.appcompat.view.menu.m mVar, View view) {
            super(context, mVar, view, false);
            if (!((mVar.A.f229x & 32) == 32)) {
                View view2 = c.this.f433l;
                this.f237f = view2 == null ? (View) c.this.f154j : view2;
            }
            f fVar = c.this.f444z;
            this.f239i = fVar;
            j.d dVar = this.f240j;
            if (dVar != null) {
                dVar.i(fVar);
            }
        }

        @Override // androidx.appcompat.view.menu.i
        public final void c() {
            c cVar = c.this;
            cVar.f441w = null;
            cVar.A = 0;
            super.c();
        }
    }

    public class b extends ActionMenuItemView.b {
        public b() {
        }
    }

    /* renamed from: androidx.appcompat.widget.c$c, reason: collision with other inner class name */
    public class RunnableC0004c implements Runnable {
        public final e c;

        public RunnableC0004c(e eVar) {
            this.c = eVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            f.a aVar;
            c cVar = c.this;
            androidx.appcompat.view.menu.f fVar = cVar.f150e;
            if (fVar != null && (aVar = fVar.f193e) != null) {
                aVar.b(fVar);
            }
            View view = (View) cVar.f154j;
            if (view != null && view.getWindowToken() != null) {
                e eVar = this.c;
                boolean z3 = true;
                if (!eVar.b()) {
                    if (eVar.f237f == null) {
                        z3 = false;
                    } else {
                        eVar.d(0, 0, false, false);
                    }
                }
                if (z3) {
                    cVar.v = eVar;
                }
            }
            cVar.f442x = null;
        }
    }

    public class d extends n implements ActionMenuView.a {

        public class a extends l0 {
            public a(View view) {
                super(view);
            }

            @Override // androidx.appcompat.widget.l0
            public final j.f b() {
                e eVar = c.this.v;
                if (eVar == null) {
                    return null;
                }
                return eVar.a();
            }

            @Override // androidx.appcompat.widget.l0
            public final boolean c() {
                c.this.n();
                return true;
            }

            @Override // androidx.appcompat.widget.l0
            public final boolean d() {
                c cVar = c.this;
                if (cVar.f442x != null) {
                    return false;
                }
                cVar.f();
                return true;
            }
        }

        public d(Context context) {
            super(context, null, 2130903072);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            e1.a(getContentDescription(), this);
            setOnTouchListener(new a(this));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public final boolean a() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public final boolean c() {
            return false;
        }

        @Override // android.view.View
        public final boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            c.this.n();
            return true;
        }

        @Override // android.widget.ImageView
        public final boolean setFrame(int i4, int i5, int i6, int i7) {
            boolean frame = super.setFrame(i4, i5, i6, i7);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int max = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                a0.c.e(background, paddingLeft - max, paddingTop - max, paddingLeft + max, paddingTop + max);
            }
            return frame;
        }
    }

    public class e extends androidx.appcompat.view.menu.i {
        public e(Context context, androidx.appcompat.view.menu.f fVar, d dVar) {
            super(context, fVar, dVar, true);
            this.g = 8388613;
            f fVar2 = c.this.f444z;
            this.f239i = fVar2;
            j.d dVar2 = this.f240j;
            if (dVar2 != null) {
                dVar2.i(fVar2);
            }
        }

        @Override // androidx.appcompat.view.menu.i
        public final void c() {
            c cVar = c.this;
            androidx.appcompat.view.menu.f fVar = cVar.f150e;
            if (fVar != null) {
                fVar.c(true);
            }
            cVar.v = null;
            super.c();
        }
    }

    public class f implements j.a {
        public f() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final void a(androidx.appcompat.view.menu.f fVar, boolean z3) {
            if (fVar instanceof androidx.appcompat.view.menu.m) {
                fVar.k().c(false);
            }
            j.a aVar = c.this.g;
            if (aVar != null) {
                aVar.a(fVar, z3);
            }
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final boolean b(androidx.appcompat.view.menu.f fVar) {
            c cVar = c.this;
            if (fVar == cVar.f150e) {
                return false;
            }
            cVar.A = ((androidx.appcompat.view.menu.m) fVar).A.f211a;
            j.a aVar = cVar.g;
            if (aVar != null) {
                return aVar.b(fVar);
            }
            return false;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class g implements Parcelable {
        public static final Parcelable.Creator<g> CREATOR = new a();
        public int c;

        public class a implements Parcelable.Creator<g> {
            @Override // android.os.Parcelable.Creator
            public final g createFromParcel(Parcel parcel) {
                return new g(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final g[] newArray(int i4) {
                return new g[i4];
            }
        }

        public g() {
        }

        public g(Parcel parcel) {
            this.c = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i4) {
            parcel.writeInt(this.c);
        }
    }

    public c(Context context) {
        super(context);
        this.f440u = new SparseBooleanArray();
        this.f444z = new f();
    }

    @Override // androidx.appcompat.view.menu.j
    public final void a(androidx.appcompat.view.menu.f fVar, boolean z3) {
        f();
        a aVar = this.f441w;
        if (aVar != null && aVar.b()) {
            aVar.f240j.dismiss();
        }
        j.a aVar2 = this.g;
        if (aVar2 != null) {
            aVar2.a(fVar, z3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v4, types: [androidx.appcompat.view.menu.k$a] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    public final View b(androidx.appcompat.view.menu.h hVar, View view, ViewGroup viewGroup) {
        View actionView = hVar.getActionView();
        if (actionView == null || hVar.e()) {
            ActionMenuItemView actionMenuItemView = view instanceof k.a ? (k.a) view : (k.a) this.f151f.inflate(this.f153i, viewGroup, false);
            actionMenuItemView.b(hVar);
            ActionMenuItemView actionMenuItemView2 = actionMenuItemView;
            actionMenuItemView2.setItemInvoker((ActionMenuView) this.f154j);
            if (this.f443y == null) {
                this.f443y = new b();
            }
            actionMenuItemView2.setPopupCallback(this.f443y);
            actionView = actionMenuItemView;
        }
        actionView.setVisibility(hVar.C ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!((ActionMenuView) viewGroup).checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(ActionMenuView.j(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean d() {
        ArrayList<androidx.appcompat.view.menu.h> arrayList;
        int i4;
        int i5;
        boolean z3;
        c cVar = this;
        androidx.appcompat.view.menu.f fVar = cVar.f150e;
        if (fVar != null) {
            arrayList = fVar.l();
            i4 = arrayList.size();
        } else {
            arrayList = null;
            i4 = 0;
        }
        int i6 = cVar.f439s;
        int i7 = cVar.f438r;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) cVar.f154j;
        int i8 = 0;
        boolean z4 = false;
        int i9 = 0;
        int i10 = 0;
        while (true) {
            i5 = 2;
            z3 = true;
            if (i8 >= i4) {
                break;
            }
            androidx.appcompat.view.menu.h hVar = arrayList.get(i8);
            int i11 = hVar.f230y;
            if ((i11 & 2) == 2) {
                i9++;
            } else if ((i11 & 1) == 1) {
                i10++;
            } else {
                z4 = true;
            }
            if (cVar.t && hVar.C) {
                i6 = 0;
            }
            i8++;
        }
        if (cVar.o && (z4 || i10 + i9 > i6)) {
            i6--;
        }
        int i12 = i6 - i9;
        SparseBooleanArray sparseBooleanArray = cVar.f440u;
        sparseBooleanArray.clear();
        int i13 = 0;
        int i14 = 0;
        while (i13 < i4) {
            androidx.appcompat.view.menu.h hVar2 = arrayList.get(i13);
            int i15 = hVar2.f230y;
            boolean z5 = (i15 & 2) == i5;
            int i16 = hVar2.f212b;
            if (z5) {
                View b4 = cVar.b(hVar2, null, viewGroup);
                b4.measure(makeMeasureSpec, makeMeasureSpec);
                int measuredWidth = b4.getMeasuredWidth();
                i7 -= measuredWidth;
                if (i14 == 0) {
                    i14 = measuredWidth;
                }
                if (i16 != 0) {
                    sparseBooleanArray.put(i16, z3);
                }
                hVar2.f(z3);
            } else if ((i15 & 1) == z3) {
                boolean z6 = sparseBooleanArray.get(i16);
                boolean z7 = (i12 > 0 || z6) && i7 > 0;
                if (z7) {
                    View b5 = cVar.b(hVar2, null, viewGroup);
                    b5.measure(makeMeasureSpec, makeMeasureSpec);
                    int measuredWidth2 = b5.getMeasuredWidth();
                    i7 -= measuredWidth2;
                    if (i14 == 0) {
                        i14 = measuredWidth2;
                    }
                    z7 &= i7 + i14 > 0;
                }
                if (z7 && i16 != 0) {
                    sparseBooleanArray.put(i16, true);
                } else if (z6) {
                    sparseBooleanArray.put(i16, false);
                    for (int i17 = 0; i17 < i13; i17++) {
                        androidx.appcompat.view.menu.h hVar3 = arrayList.get(i17);
                        if (hVar3.f212b == i16) {
                            if ((hVar3.f229x & 32) == 32) {
                                i12++;
                            }
                            hVar3.f(false);
                        }
                    }
                }
                if (z7) {
                    i12--;
                }
                hVar2.f(z7);
            } else {
                hVar2.f(false);
                i13++;
                i5 = 2;
                cVar = this;
                z3 = true;
            }
            i13++;
            i5 = 2;
            cVar = this;
            z3 = true;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.j
    public final Parcelable e() {
        g gVar = new g();
        gVar.c = this.A;
        return gVar;
    }

    public final boolean f() {
        Object obj;
        RunnableC0004c runnableC0004c = this.f442x;
        if (runnableC0004c != null && (obj = this.f154j) != null) {
            ((View) obj).removeCallbacks(runnableC0004c);
            this.f442x = null;
            return true;
        }
        e eVar = this.v;
        if (eVar == null) {
            return false;
        }
        if (eVar.b()) {
            eVar.f240j.dismiss();
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void g(Context context, androidx.appcompat.view.menu.f fVar) {
        this.f149d = context;
        LayoutInflater.from(context);
        this.f150e = fVar;
        Resources resources = context.getResources();
        if (!this.f436p) {
            this.o = true;
        }
        int i4 = 2;
        this.f437q = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i5 = configuration.screenWidthDp;
        int i6 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i5 > 600 || ((i5 > 960 && i6 > 720) || (i5 > 720 && i6 > 960))) {
            i4 = 5;
        } else if (i5 >= 500 || ((i5 > 640 && i6 > 480) || (i5 > 480 && i6 > 640))) {
            i4 = 4;
        } else if (i5 >= 360) {
            i4 = 3;
        }
        this.f439s = i4;
        int i7 = this.f437q;
        if (this.o) {
            if (this.f433l == null) {
                d dVar = new d(this.c);
                this.f433l = dVar;
                if (this.f435n) {
                    dVar.setImageDrawable(this.f434m);
                    this.f434m = null;
                    this.f435n = false;
                }
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f433l.measure(makeMeasureSpec, makeMeasureSpec);
            }
            i7 -= this.f433l.getMeasuredWidth();
        } else {
            this.f433l = null;
        }
        this.f438r = i7;
        float f4 = resources.getDisplayMetrics().density;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void h(Parcelable parcelable) {
        int i4;
        MenuItem findItem;
        if ((parcelable instanceof g) && (i4 = ((g) parcelable).c) > 0 && (findItem = this.f150e.findItem(i4)) != null) {
            l((androidx.appcompat.view.menu.m) findItem.getSubMenu());
        }
    }

    public final boolean k() {
        e eVar = this.v;
        return eVar != null && eVar.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008f  */
    @Override // androidx.appcompat.view.menu.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean l(androidx.appcompat.view.menu.m r9) {
        /*
            r8 = this;
            boolean r0 = r9.hasVisibleItems()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            r0 = r9
        L9:
            androidx.appcompat.view.menu.f r2 = r0.f259z
            androidx.appcompat.view.menu.f r3 = r8.f150e
            if (r2 == r3) goto L13
            r0 = r2
            androidx.appcompat.view.menu.m r0 = (androidx.appcompat.view.menu.m) r0
            goto L9
        L13:
            androidx.appcompat.view.menu.k r2 = r8.f154j
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            if (r2 != 0) goto L1a
            goto L38
        L1a:
            int r3 = r2.getChildCount()
            r4 = 0
        L1f:
            if (r4 >= r3) goto L38
            android.view.View r5 = r2.getChildAt(r4)
            boolean r6 = r5 instanceof androidx.appcompat.view.menu.k.a
            if (r6 == 0) goto L35
            r6 = r5
            androidx.appcompat.view.menu.k$a r6 = (androidx.appcompat.view.menu.k.a) r6
            androidx.appcompat.view.menu.h r6 = r6.getItemData()
            androidx.appcompat.view.menu.h r7 = r0.A
            if (r6 != r7) goto L35
            goto L39
        L35:
            int r4 = r4 + 1
            goto L1f
        L38:
            r5 = 0
        L39:
            if (r5 != 0) goto L3c
            return r1
        L3c:
            androidx.appcompat.view.menu.h r0 = r9.A
            int r0 = r0.f211a
            r8.A = r0
            int r0 = r9.size()
            r2 = 0
        L47:
            r3 = 1
            if (r2 >= r0) goto L5f
            android.view.MenuItem r4 = r9.getItem(r2)
            boolean r6 = r4.isVisible()
            if (r6 == 0) goto L5c
            android.graphics.drawable.Drawable r4 = r4.getIcon()
            if (r4 == 0) goto L5c
            r0 = 1
            goto L60
        L5c:
            int r2 = r2 + 1
            goto L47
        L5f:
            r0 = 0
        L60:
            androidx.appcompat.widget.c$a r2 = new androidx.appcompat.widget.c$a
            android.content.Context r4 = r8.f149d
            r2.<init>(r4, r9, r5)
            r8.f441w = r2
            r2.f238h = r0
            j.d r2 = r2.f240j
            if (r2 == 0) goto L72
            r2.q(r0)
        L72:
            androidx.appcompat.widget.c$a r0 = r8.f441w
            boolean r2 = r0.b()
            if (r2 == 0) goto L7c
        L7a:
            r1 = 1
            goto L85
        L7c:
            android.view.View r2 = r0.f237f
            if (r2 != 0) goto L81
            goto L85
        L81:
            r0.d(r1, r1, r1, r1)
            goto L7a
        L85:
            if (r1 == 0) goto L8f
            androidx.appcompat.view.menu.j$a r0 = r8.g
            if (r0 == 0) goto L8e
            r0.b(r9)
        L8e:
            return r3
        L8f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "MenuPopupHelper cannot be used without an anchor"
            r9.<init>(r0)
            goto L98
        L97:
            throw r9
        L98:
            goto L97
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.c.l(androidx.appcompat.view.menu.m):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.j
    public final void m(boolean z3) {
        int i4;
        boolean z4;
        ViewGroup viewGroup = (ViewGroup) this.f154j;
        ArrayList<androidx.appcompat.view.menu.h> arrayList = null;
        boolean z5 = false;
        if (viewGroup != null) {
            androidx.appcompat.view.menu.f fVar = this.f150e;
            if (fVar != null) {
                fVar.i();
                ArrayList<androidx.appcompat.view.menu.h> l4 = this.f150e.l();
                int size = l4.size();
                i4 = 0;
                for (int i5 = 0; i5 < size; i5++) {
                    androidx.appcompat.view.menu.h hVar = l4.get(i5);
                    if ((hVar.f229x & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i4);
                        androidx.appcompat.view.menu.h itemData = childAt instanceof k.a ? ((k.a) childAt).getItemData() : null;
                        View b4 = b(hVar, childAt, viewGroup);
                        if (hVar != itemData) {
                            b4.setPressed(false);
                            b4.jumpDrawablesToCurrentState();
                        }
                        if (b4 != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) b4.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(b4);
                            }
                            ((ViewGroup) this.f154j).addView(b4, i4);
                        }
                        i4++;
                    }
                }
            } else {
                i4 = 0;
            }
            while (i4 < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i4) == this.f433l) {
                    z4 = false;
                } else {
                    viewGroup.removeViewAt(i4);
                    z4 = true;
                }
                if (!z4) {
                    i4++;
                }
            }
        }
        ((View) this.f154j).requestLayout();
        androidx.appcompat.view.menu.f fVar2 = this.f150e;
        if (fVar2 != null) {
            fVar2.i();
            ArrayList<androidx.appcompat.view.menu.h> arrayList2 = fVar2.f196i;
            int size2 = arrayList2.size();
            for (int i6 = 0; i6 < size2; i6++) {
                g0.b bVar = arrayList2.get(i6).A;
            }
        }
        androidx.appcompat.view.menu.f fVar3 = this.f150e;
        if (fVar3 != null) {
            fVar3.i();
            arrayList = fVar3.f197j;
        }
        if (this.o && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z5 = !arrayList.get(0).C;
            } else if (size3 > 0) {
                z5 = true;
            }
        }
        d dVar = this.f433l;
        if (z5) {
            if (dVar == null) {
                this.f433l = new d(this.c);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.f433l.getParent();
            if (viewGroup3 != this.f154j) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.f433l);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f154j;
                d dVar2 = this.f433l;
                actionMenuView.getClass();
                ActionMenuView.c cVar = new ActionMenuView.c();
                ((LinearLayout.LayoutParams) cVar).gravity = 16;
                cVar.f304a = true;
                actionMenuView.addView(dVar2, cVar);
            }
        } else if (dVar != null) {
            Object parent = dVar.getParent();
            Object obj = this.f154j;
            if (parent == obj) {
                ((ViewGroup) obj).removeView(this.f433l);
            }
        }
        ((ActionMenuView) this.f154j).setOverflowReserved(this.o);
    }

    public final boolean n() {
        androidx.appcompat.view.menu.f fVar;
        if (!this.o || k() || (fVar = this.f150e) == null || this.f154j == null || this.f442x != null) {
            return false;
        }
        fVar.i();
        if (fVar.f197j.isEmpty()) {
            return false;
        }
        RunnableC0004c runnableC0004c = new RunnableC0004c(new e(this.f149d, this.f150e, this.f433l));
        this.f442x = runnableC0004c;
        ((View) this.f154j).post(runnableC0004c);
        return true;
    }
}
