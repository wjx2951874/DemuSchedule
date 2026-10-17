package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.DataSetObserver;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.b;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class x extends Spinner implements g0.r {

    /* renamed from: k, reason: collision with root package name */
    public static final int[] f625k = {R.attr.spinnerMode};
    public final androidx.appcompat.widget.e c;

    /* renamed from: d, reason: collision with root package name */
    public final Context f626d;

    /* renamed from: e, reason: collision with root package name */
    public final w f627e;

    /* renamed from: f, reason: collision with root package name */
    public SpinnerAdapter f628f;
    public final boolean g;

    /* renamed from: h, reason: collision with root package name */
    public final f f629h;

    /* renamed from: i, reason: collision with root package name */
    public int f630i;

    /* renamed from: j, reason: collision with root package name */
    public final Rect f631j;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            x xVar = x.this;
            if (!xVar.getInternalPopup().b()) {
                xVar.f629h.e(xVar.getTextDirection(), xVar.getTextAlignment());
            }
            ViewTreeObserver viewTreeObserver = xVar.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
        }
    }

    public class b implements f, DialogInterface.OnClickListener {
        public androidx.appcompat.app.b c;

        /* renamed from: d, reason: collision with root package name */
        public ListAdapter f632d;

        /* renamed from: e, reason: collision with root package name */
        public CharSequence f633e;

        public b() {
        }

        @Override // androidx.appcompat.widget.x.f
        public final boolean b() {
            androidx.appcompat.app.b bVar = this.c;
            if (bVar != null) {
                return bVar.isShowing();
            }
            return false;
        }

        @Override // androidx.appcompat.widget.x.f
        public final void c(int i4) {
            Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.x.f
        public final int d() {
            return 0;
        }

        @Override // androidx.appcompat.widget.x.f
        public final void dismiss() {
            androidx.appcompat.app.b bVar = this.c;
            if (bVar != null) {
                bVar.dismiss();
                this.c = null;
            }
        }

        @Override // androidx.appcompat.widget.x.f
        public final void e(int i4, int i5) {
            if (this.f632d == null) {
                return;
            }
            x xVar = x.this;
            b.a aVar = new b.a(xVar.getPopupContext());
            CharSequence charSequence = this.f633e;
            AlertController.b bVar = aVar.f121a;
            if (charSequence != null) {
                bVar.f112d = charSequence;
            }
            ListAdapter listAdapter = this.f632d;
            int selectedItemPosition = xVar.getSelectedItemPosition();
            bVar.g = listAdapter;
            bVar.f115h = this;
            bVar.f117j = selectedItemPosition;
            bVar.f116i = true;
            androidx.appcompat.app.b a4 = aVar.a();
            this.c = a4;
            AlertController.RecycleListView recycleListView = a4.f120e.f93e;
            recycleListView.setTextDirection(i4);
            recycleListView.setTextAlignment(i5);
            this.c.show();
        }

        @Override // androidx.appcompat.widget.x.f
        public final int g() {
            return 0;
        }

        @Override // androidx.appcompat.widget.x.f
        public final Drawable i() {
            return null;
        }

        @Override // androidx.appcompat.widget.x.f
        public final CharSequence j() {
            return this.f633e;
        }

        @Override // androidx.appcompat.widget.x.f
        public final void l(CharSequence charSequence) {
            this.f633e = charSequence;
        }

        @Override // androidx.appcompat.widget.x.f
        public final void m(Drawable drawable) {
            Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.x.f
        public final void n(int i4) {
            Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.x.f
        public final void o(ListAdapter listAdapter) {
            this.f632d = listAdapter;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i4) {
            x xVar = x.this;
            xVar.setSelection(i4);
            if (xVar.getOnItemClickListener() != null) {
                xVar.performItemClick(null, i4, this.f632d.getItemId(i4));
            }
            dismiss();
        }

        @Override // androidx.appcompat.widget.x.f
        public final void p(int i4) {
            Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
        }
    }

    public static class c implements ListAdapter, SpinnerAdapter {
        public final SpinnerAdapter c;

        /* renamed from: d, reason: collision with root package name */
        public final ListAdapter f635d;

        public c(SpinnerAdapter spinnerAdapter, Resources.Theme theme) {
            Resources.Theme dropDownViewTheme;
            this.c = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                this.f635d = (ListAdapter) spinnerAdapter;
            }
            if (theme != null) {
                if (Build.VERSION.SDK_INT >= 23 && (spinnerAdapter instanceof ThemedSpinnerAdapter)) {
                    ThemedSpinnerAdapter themedSpinnerAdapter = (ThemedSpinnerAdapter) spinnerAdapter;
                    dropDownViewTheme = themedSpinnerAdapter.getDropDownViewTheme();
                    if (dropDownViewTheme != theme) {
                        themedSpinnerAdapter.setDropDownViewTheme(theme);
                        return;
                    }
                    return;
                }
                if (spinnerAdapter instanceof w0) {
                    w0 w0Var = (w0) spinnerAdapter;
                    if (w0Var.getDropDownViewTheme() == null) {
                        w0Var.a();
                    }
                }
            }
        }

        @Override // android.widget.ListAdapter
        public final boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.f635d;
            if (listAdapter != null) {
                return listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            SpinnerAdapter spinnerAdapter = this.c;
            if (spinnerAdapter == null) {
                return 0;
            }
            return spinnerAdapter.getCount();
        }

        @Override // android.widget.SpinnerAdapter
        public final View getDropDownView(int i4, View view, ViewGroup viewGroup) {
            SpinnerAdapter spinnerAdapter = this.c;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i4, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public final Object getItem(int i4) {
            SpinnerAdapter spinnerAdapter = this.c;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getItem(i4);
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i4) {
            SpinnerAdapter spinnerAdapter = this.c;
            if (spinnerAdapter == null) {
                return -1L;
            }
            return spinnerAdapter.getItemId(i4);
        }

        @Override // android.widget.Adapter
        public final int getItemViewType(int i4) {
            return 0;
        }

        @Override // android.widget.Adapter
        public final View getView(int i4, View view, ViewGroup viewGroup) {
            return getDropDownView(i4, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public final int getViewTypeCount() {
            return 1;
        }

        @Override // android.widget.Adapter
        public final boolean hasStableIds() {
            SpinnerAdapter spinnerAdapter = this.c;
            return spinnerAdapter != null && spinnerAdapter.hasStableIds();
        }

        @Override // android.widget.Adapter
        public final boolean isEmpty() {
            return getCount() == 0;
        }

        @Override // android.widget.ListAdapter
        public final boolean isEnabled(int i4) {
            ListAdapter listAdapter = this.f635d;
            if (listAdapter != null) {
                return listAdapter.isEnabled(i4);
            }
            return true;
        }

        @Override // android.widget.Adapter
        public final void registerDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.c;
            if (spinnerAdapter != null) {
                spinnerAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.Adapter
        public final void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.c;
            if (spinnerAdapter != null) {
                spinnerAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }
    }

    public class d extends n0 implements f {
        public CharSequence E;
        public ListAdapter F;
        public final Rect G;
        public int H;

        public class a implements AdapterView.OnItemClickListener {
            public a() {
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView<?> adapterView, View view, int i4, long j4) {
                d dVar = d.this;
                x.this.setSelection(i4);
                if (x.this.getOnItemClickListener() != null) {
                    x.this.performItemClick(view, i4, dVar.F.getItemId(i4));
                }
                dVar.dismiss();
            }
        }

        public class b implements ViewTreeObserver.OnGlobalLayoutListener {
            public b() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                d dVar = d.this;
                x xVar = x.this;
                dVar.getClass();
                WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
                if (!(xVar.isAttachedToWindow() && xVar.getGlobalVisibleRect(dVar.G))) {
                    dVar.dismiss();
                } else {
                    dVar.s();
                    dVar.f();
                }
            }
        }

        public class c implements PopupWindow.OnDismissListener {
            public final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener c;

            public c(b bVar) {
                this.c = bVar;
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                ViewTreeObserver viewTreeObserver = x.this.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener(this.c);
                }
            }
        }

        public d(Context context, AttributeSet attributeSet, int i4) {
            super(context, attributeSet, i4, 0);
            this.G = new Rect();
            this.f560q = x.this;
            this.f567z = true;
            this.A.setFocusable(true);
            this.f561r = new a();
        }

        @Override // androidx.appcompat.widget.x.f
        public final void e(int i4, int i5) {
            ViewTreeObserver viewTreeObserver;
            boolean b4 = b();
            s();
            p pVar = this.A;
            pVar.setInputMethodMode(2);
            f();
            j0 j0Var = this.f550e;
            j0Var.setChoiceMode(1);
            j0Var.setTextDirection(i4);
            j0Var.setTextAlignment(i5);
            x xVar = x.this;
            int selectedItemPosition = xVar.getSelectedItemPosition();
            j0 j0Var2 = this.f550e;
            if (b() && j0Var2 != null) {
                j0Var2.setListSelectionHidden(false);
                j0Var2.setSelection(selectedItemPosition);
                if (j0Var2.getChoiceMode() != 0) {
                    j0Var2.setItemChecked(selectedItemPosition, true);
                }
            }
            if (b4 || (viewTreeObserver = xVar.getViewTreeObserver()) == null) {
                return;
            }
            b bVar = new b();
            viewTreeObserver.addOnGlobalLayoutListener(bVar);
            pVar.setOnDismissListener(new c(bVar));
        }

        @Override // androidx.appcompat.widget.x.f
        public final CharSequence j() {
            return this.E;
        }

        @Override // androidx.appcompat.widget.x.f
        public final void l(CharSequence charSequence) {
            this.E = charSequence;
        }

        @Override // androidx.appcompat.widget.n0, androidx.appcompat.widget.x.f
        public final void o(ListAdapter listAdapter) {
            super.o(listAdapter);
            this.F = listAdapter;
        }

        @Override // androidx.appcompat.widget.x.f
        public final void p(int i4) {
            this.H = i4;
        }

        public final void s() {
            int i4;
            Drawable i5 = i();
            x xVar = x.this;
            if (i5 != null) {
                i5.getPadding(xVar.f631j);
                i4 = i1.a(xVar) ? xVar.f631j.right : -xVar.f631j.left;
            } else {
                Rect rect = xVar.f631j;
                rect.right = 0;
                rect.left = 0;
                i4 = 0;
            }
            int paddingLeft = xVar.getPaddingLeft();
            int paddingRight = xVar.getPaddingRight();
            int width = xVar.getWidth();
            int i6 = xVar.f630i;
            if (i6 == -2) {
                int a4 = xVar.a((SpinnerAdapter) this.F, i());
                int i7 = xVar.getContext().getResources().getDisplayMetrics().widthPixels;
                Rect rect2 = xVar.f631j;
                int i8 = (i7 - rect2.left) - rect2.right;
                if (a4 > i8) {
                    a4 = i8;
                }
                i6 = Math.max(a4, (width - paddingLeft) - paddingRight);
            } else if (i6 == -1) {
                i6 = (width - paddingLeft) - paddingRight;
            }
            r(i6);
            this.f552h = i1.a(xVar) ? (((width - paddingRight) - this.g) - this.H) + i4 : paddingLeft + this.H + i4;
        }
    }

    public static class e extends View.BaseSavedState {
        public static final Parcelable.Creator<e> CREATOR = new a();
        public boolean c;

        public class a implements Parcelable.Creator<e> {
            @Override // android.os.Parcelable.Creator
            public final e createFromParcel(Parcel parcel) {
                return new e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final e[] newArray(int i4) {
                return new e[i4];
            }
        }

        public e(Parcel parcel) {
            super(parcel);
            this.c = parcel.readByte() != 0;
        }

        public e(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i4) {
            super.writeToParcel(parcel, i4);
            parcel.writeByte(this.c ? (byte) 1 : (byte) 0);
        }
    }

    public interface f {
        boolean b();

        void c(int i4);

        int d();

        void dismiss();

        void e(int i4, int i5);

        int g();

        Drawable i();

        CharSequence j();

        void l(CharSequence charSequence);

        void m(Drawable drawable);

        void n(int i4);

        void o(ListAdapter listAdapter);

        void p(int i4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0056, code lost:
    
        if (r5 == null) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public x(android.content.Context r11, android.util.AttributeSet r12, int r13) {
        /*
            r10 = this;
            r10.<init>(r11, r12, r13)
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r10.f631j = r0
            android.content.Context r0 = r10.getContext()
            androidx.appcompat.widget.v0.a(r10, r0)
            int[] r0 = androidx.navigation.s.C
            r1 = 0
            android.content.res.TypedArray r2 = r11.obtainStyledAttributes(r12, r0, r13, r1)
            androidx.appcompat.widget.e r3 = new androidx.appcompat.widget.e
            r3.<init>(r10)
            r10.c = r3
            r3 = 4
            int r3 = r2.getResourceId(r3, r1)
            if (r3 == 0) goto L2e
            i.c r4 = new i.c
            r4.<init>(r11, r3)
            r10.f626d = r4
            goto L30
        L2e:
            r10.f626d = r11
        L30:
            r3 = -1
            r4 = 0
            int[] r5 = androidx.appcompat.widget.x.f625k     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            android.content.res.TypedArray r5 = r11.obtainStyledAttributes(r12, r5, r13, r1)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            boolean r6 = r5.hasValue(r1)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L47
            if (r6 == 0) goto L58
            int r3 = r5.getInt(r1, r1)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L47
            goto L58
        L43:
            r11 = move-exception
            r4 = r5
            goto Lcb
        L47:
            r6 = move-exception
            goto L4f
        L49:
            r11 = move-exception
            goto Lcb
        L4c:
            r5 = move-exception
            r6 = r5
            r5 = r4
        L4f:
            java.lang.String r7 = "AppCompatSpinner"
            java.lang.String r8 = "Could not read android:spinnerMode"
            android.util.Log.i(r7, r8, r6)     // Catch: java.lang.Throwable -> L43
            if (r5 == 0) goto L5b
        L58:
            r5.recycle()
        L5b:
            r5 = 2
            r6 = 1
            if (r3 == 0) goto L93
            if (r3 == r6) goto L62
            goto La0
        L62:
            androidx.appcompat.widget.x$d r3 = new androidx.appcompat.widget.x$d
            android.content.Context r7 = r10.f626d
            r3.<init>(r7, r12, r13)
            android.content.Context r7 = r10.f626d
            androidx.appcompat.widget.a1 r0 = androidx.appcompat.widget.a1.m(r7, r12, r0, r13)
            android.content.res.TypedArray r7 = r0.f428b
            r8 = 3
            r9 = -2
            int r7 = r7.getLayoutDimension(r8, r9)
            r10.f630i = r7
            android.graphics.drawable.Drawable r7 = r0.e(r6)
            r3.m(r7)
            java.lang.String r5 = r2.getString(r5)
            r3.E = r5
            r0.n()
            r10.f629h = r3
            androidx.appcompat.widget.w r0 = new androidx.appcompat.widget.w
            r0.<init>(r10, r10, r3)
            r10.f627e = r0
            goto La0
        L93:
            androidx.appcompat.widget.x$b r0 = new androidx.appcompat.widget.x$b
            r0.<init>()
            r10.f629h = r0
            java.lang.String r3 = r2.getString(r5)
            r0.f633e = r3
        La0:
            java.lang.CharSequence[] r0 = r2.getTextArray(r1)
            if (r0 == 0) goto Lb7
            android.widget.ArrayAdapter r1 = new android.widget.ArrayAdapter
            r3 = 17367048(0x1090008, float:2.5162948E-38)
            r1.<init>(r11, r3, r0)
            r11 = 2131427438(0x7f0b006e, float:1.8476492E38)
            r1.setDropDownViewResource(r11)
            r10.setAdapter(r1)
        Lb7:
            r2.recycle()
            r10.g = r6
            android.widget.SpinnerAdapter r11 = r10.f628f
            if (r11 == 0) goto Lc5
            r10.setAdapter(r11)
            r10.f628f = r4
        Lc5:
            androidx.appcompat.widget.e r11 = r10.c
            r11.d(r12, r13)
            return
        Lcb:
            if (r4 == 0) goto Ld0
            r4.recycle()
        Ld0:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.x.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public final int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i4 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int max = Math.max(0, getSelectedItemPosition());
        int min = Math.min(spinnerAdapter.getCount(), max + 15);
        View view = null;
        int i5 = 0;
        for (int max2 = Math.max(0, max - (15 - (min - max))); max2 < min; max2++) {
            int itemViewType = spinnerAdapter.getItemViewType(max2);
            if (itemViewType != i4) {
                view = null;
                i4 = itemViewType;
            }
            view = spinnerAdapter.getView(max2, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            i5 = Math.max(i5, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return i5;
        }
        Rect rect = this.f631j;
        drawable.getPadding(rect);
        return i5 + rect.left + rect.right;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        androidx.appcompat.widget.e eVar = this.c;
        if (eVar != null) {
            eVar.a();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        f fVar = this.f629h;
        return fVar != null ? fVar.d() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        f fVar = this.f629h;
        return fVar != null ? fVar.g() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.f629h != null ? this.f630i : super.getDropDownWidth();
    }

    public final f getInternalPopup() {
        return this.f629h;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        f fVar = this.f629h;
        return fVar != null ? fVar.i() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f626d;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        f fVar = this.f629h;
        return fVar != null ? fVar.j() : super.getPrompt();
    }

    @Override // g0.r
    public ColorStateList getSupportBackgroundTintList() {
        androidx.appcompat.widget.e eVar = this.c;
        if (eVar != null) {
            return eVar.b();
        }
        return null;
    }

    @Override // g0.r
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        androidx.appcompat.widget.e eVar = this.c;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f fVar = this.f629h;
        if (fVar == null || !fVar.b()) {
            return;
        }
        fVar.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onMeasure(int i4, int i5) {
        super.onMeasure(i4, i5);
        if (this.f629h == null || View.MeasureSpec.getMode(i4) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i4)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        e eVar = (e) parcelable;
        super.onRestoreInstanceState(eVar.getSuperState());
        if (!eVar.c || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new a());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final Parcelable onSaveInstanceState() {
        e eVar = new e(super.onSaveInstanceState());
        f fVar = this.f629h;
        eVar.c = fVar != null && fVar.b();
        return eVar;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        w wVar = this.f627e;
        if (wVar == null || !wVar.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean performClick() {
        f fVar = this.f629h;
        if (fVar == null) {
            return super.performClick();
        }
        if (fVar.b()) {
            return true;
        }
        fVar.e(getTextDirection(), getTextAlignment());
        return true;
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.g) {
            this.f628f = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        f fVar = this.f629h;
        if (fVar != null) {
            Context context = this.f626d;
            if (context == null) {
                context = getContext();
            }
            fVar.o(new c(spinnerAdapter, context.getTheme()));
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        androidx.appcompat.widget.e eVar = this.c;
        if (eVar != null) {
            eVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i4) {
        super.setBackgroundResource(i4);
        androidx.appcompat.widget.e eVar = this.c;
        if (eVar != null) {
            eVar.f(i4);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i4) {
        f fVar = this.f629h;
        if (fVar == null) {
            super.setDropDownHorizontalOffset(i4);
        } else {
            fVar.p(i4);
            fVar.c(i4);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i4) {
        f fVar = this.f629h;
        if (fVar != null) {
            fVar.n(i4);
        } else {
            super.setDropDownVerticalOffset(i4);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i4) {
        if (this.f629h != null) {
            this.f630i = i4;
        } else {
            super.setDropDownWidth(i4);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        f fVar = this.f629h;
        if (fVar != null) {
            fVar.m(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i4) {
        setPopupBackgroundDrawable(e.a.c(getPopupContext(), i4));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        f fVar = this.f629h;
        if (fVar != null) {
            fVar.l(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    @Override // g0.r
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        androidx.appcompat.widget.e eVar = this.c;
        if (eVar != null) {
            eVar.h(colorStateList);
        }
    }

    @Override // g0.r
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        androidx.appcompat.widget.e eVar = this.c;
        if (eVar != null) {
            eVar.i(mode);
        }
    }
}
