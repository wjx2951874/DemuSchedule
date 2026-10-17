package com.google.android.material.datepicker;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.datepicker.a;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class o<S> extends androidx.fragment.app.m {
    public static final /* synthetic */ int B0 = 0;
    public Button A0;

    /* renamed from: k0, reason: collision with root package name */
    public final LinkedHashSet<q<? super S>> f1930k0 = new LinkedHashSet<>();

    /* renamed from: l0, reason: collision with root package name */
    public final LinkedHashSet<View.OnClickListener> f1931l0 = new LinkedHashSet<>();

    /* renamed from: m0, reason: collision with root package name */
    public final LinkedHashSet<DialogInterface.OnCancelListener> f1932m0 = new LinkedHashSet<>();
    public final LinkedHashSet<DialogInterface.OnDismissListener> n0 = new LinkedHashSet<>();

    /* renamed from: o0, reason: collision with root package name */
    public int f1933o0;

    /* renamed from: p0, reason: collision with root package name */
    public d<S> f1934p0;
    public x<S> q0;

    /* renamed from: r0, reason: collision with root package name */
    public com.google.android.material.datepicker.a f1935r0;
    public g<S> s0;

    /* renamed from: t0, reason: collision with root package name */
    public int f1936t0;

    /* renamed from: u0, reason: collision with root package name */
    public CharSequence f1937u0;

    /* renamed from: v0, reason: collision with root package name */
    public boolean f1938v0;

    /* renamed from: w0, reason: collision with root package name */
    public int f1939w0;

    /* renamed from: x0, reason: collision with root package name */
    public TextView f1940x0;

    /* renamed from: y0, reason: collision with root package name */
    public CheckableImageButton f1941y0;
    public n2.f z0;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            o oVar = o.this;
            Iterator<q<? super S>> it = oVar.f1930k0.iterator();
            while (it.hasNext()) {
                q<? super S> next = it.next();
                oVar.f1934p0.a();
                next.a();
            }
            oVar.T(false, false);
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            o oVar = o.this;
            Iterator<View.OnClickListener> it = oVar.f1931l0.iterator();
            while (it.hasNext()) {
                it.next().onClick(view);
            }
            oVar.T(false, false);
        }
    }

    public class c extends w<S> {
        public c() {
        }

        @Override // com.google.android.material.datepicker.w
        public final void a(S s3) {
            int i4 = o.B0;
            o oVar = o.this;
            oVar.a0();
            oVar.A0.setEnabled(oVar.f1934p0.h());
        }
    }

    public static int W(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(2131099883);
        s sVar = new s(b0.c());
        int dimensionPixelSize = resources.getDimensionPixelSize(2131099889);
        int dimensionPixelOffset2 = resources.getDimensionPixelOffset(2131099903);
        int i4 = sVar.f1946f;
        return ((i4 - 1) * dimensionPixelOffset2) + (dimensionPixelSize * i4) + (dimensionPixelOffset * 2);
    }

    public static boolean X(Context context) {
        return Y(context, R.attr.windowFullscreen);
    }

    public static boolean Y(Context context, int i4) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(k2.b.b(context, 2130903606, g.class.getCanonicalName()), new int[]{i4});
        boolean z3 = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        return z3;
    }

    @Override // androidx.fragment.app.m, androidx.fragment.app.n
    public final void C(Bundle bundle) {
        super.C(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f1933o0);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f1934p0);
        a.b bVar = new a.b(this.f1935r0);
        s sVar = this.s0.Y;
        if (sVar != null) {
            bVar.c = Long.valueOf(sVar.f1947h);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("DEEP_COPY_VALIDATOR_KEY", bVar.f1898d);
        s k4 = s.k(bVar.f1896a);
        s k5 = s.k(bVar.f1897b);
        a.c cVar = (a.c) bundle2.getParcelable("DEEP_COPY_VALIDATOR_KEY");
        Long l4 = bVar.c;
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", new com.google.android.material.datepicker.a(k4, k5, cVar, l4 == null ? null : s.k(l4.longValue())));
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f1936t0);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f1937u0);
    }

    @Override // androidx.fragment.app.m, androidx.fragment.app.n
    public final void D() {
        super.D();
        Window window = V().getWindow();
        if (this.f1938v0) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.z0);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = O().getResources().getDimensionPixelOffset(2131099891);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.z0, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new e2.a(V(), rect));
        }
        Z();
    }

    @Override // androidx.fragment.app.m, androidx.fragment.app.n
    public final void E() {
        this.q0.U.clear();
        super.E();
    }

    @Override // androidx.fragment.app.m
    public final Dialog U() {
        Context O = O();
        O();
        int i4 = this.f1933o0;
        if (i4 == 0) {
            i4 = this.f1934p0.d();
        }
        Dialog dialog = new Dialog(O, i4);
        Context context = dialog.getContext();
        this.f1938v0 = X(context);
        int b4 = k2.b.b(context, 2130903242, o.class.getCanonicalName());
        n2.f fVar = new n2.f(context, null, 2130903606, 2131821198);
        this.z0 = fVar;
        fVar.h(context);
        this.z0.j(ColorStateList.valueOf(b4));
        this.z0.i(g0.s.f(dialog.getWindow().getDecorView()));
        return dialog;
    }

    public final void Z() {
        x<S> xVar;
        O();
        int i4 = this.f1933o0;
        if (i4 == 0) {
            i4 = this.f1934p0.d();
        }
        d<S> dVar = this.f1934p0;
        com.google.android.material.datepicker.a aVar = this.f1935r0;
        g<S> gVar = new g<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i4);
        bundle.putParcelable("GRID_SELECTOR_KEY", dVar);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", aVar);
        bundle.putParcelable("CURRENT_MONTH_KEY", aVar.f1892f);
        gVar.R(bundle);
        this.s0 = gVar;
        if (this.f1941y0.isChecked()) {
            d<S> dVar2 = this.f1934p0;
            com.google.android.material.datepicker.a aVar2 = this.f1935r0;
            xVar = new r<>();
            Bundle bundle2 = new Bundle();
            bundle2.putInt("THEME_RES_ID_KEY", i4);
            bundle2.putParcelable("DATE_SELECTOR_KEY", dVar2);
            bundle2.putParcelable("CALENDAR_CONSTRAINTS_KEY", aVar2);
            xVar.R(bundle2);
        } else {
            xVar = this.s0;
        }
        this.q0 = xVar;
        a0();
        androidx.fragment.app.z i5 = i();
        i5.getClass();
        androidx.fragment.app.a aVar3 = new androidx.fragment.app.a(i5);
        aVar3.e(2131231027, this.q0, null, 2);
        if (aVar3.g) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        aVar3.f912h = false;
        aVar3.f852q.z(aVar3, false);
        this.q0.T(new c());
    }

    public final void a0() {
        d<S> dVar = this.f1934p0;
        k();
        String c4 = dVar.c();
        this.f1940x0.setContentDescription(String.format(q(2131755076), c4));
        this.f1940x0.setText(c4);
    }

    public final void b0(CheckableImageButton checkableImageButton) {
        this.f1941y0.setContentDescription(checkableImageButton.getContext().getString(this.f1941y0.isChecked() ? 2131755101 : 2131755103));
    }

    @Override // androidx.fragment.app.m, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnCancelListener> it = this.f1932m0.iterator();
        while (it.hasNext()) {
            it.next().onCancel(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.m, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it = this.n0.iterator();
        while (it.hasNext()) {
            it.next().onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) this.G;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.m, androidx.fragment.app.n
    public final void u(Bundle bundle) {
        super.u(bundle);
        if (bundle == null) {
            bundle = this.f964h;
        }
        this.f1933o0 = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.f1934p0 = (d) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f1935r0 = (com.google.android.material.datepicker.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f1936t0 = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f1937u0 = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.f1939w0 = bundle.getInt("INPUT_MODE_KEY");
    }

    @Override // androidx.fragment.app.n
    public final View v(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(this.f1938v0 ? 2131427421 : 2131427420, viewGroup);
        Context context = inflate.getContext();
        if (this.f1938v0) {
            inflate.findViewById(2131231027).setLayoutParams(new LinearLayout.LayoutParams(W(context), -2));
        } else {
            View findViewById = inflate.findViewById(2131231028);
            View findViewById2 = inflate.findViewById(2131231027);
            findViewById.setLayoutParams(new LinearLayout.LayoutParams(W(context), -1));
            Resources resources = O().getResources();
            int dimensionPixelOffset = resources.getDimensionPixelOffset(2131099905) + resources.getDimensionPixelOffset(2131099907) + resources.getDimensionPixelSize(2131099906);
            int dimensionPixelSize = resources.getDimensionPixelSize(2131099890);
            int i4 = t.f1949h;
            findViewById2.setMinimumHeight(dimensionPixelOffset + dimensionPixelSize + (resources.getDimensionPixelOffset(2131099904) * (i4 - 1)) + (resources.getDimensionPixelSize(2131099885) * i4) + resources.getDimensionPixelOffset(2131099882));
        }
        TextView textView = (TextView) inflate.findViewById(2131231039);
        this.f1940x0 = textView;
        WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
        textView.setAccessibilityLiveRegion(1);
        this.f1941y0 = (CheckableImageButton) inflate.findViewById(2131231041);
        TextView textView2 = (TextView) inflate.findViewById(2131231045);
        CharSequence charSequence = this.f1937u0;
        if (charSequence != null) {
            textView2.setText(charSequence);
        } else {
            textView2.setText(this.f1936t0);
        }
        this.f1941y0.setTag("TOGGLE_BUTTON_TAG");
        CheckableImageButton checkableImageButton = this.f1941y0;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, e.a.c(context, 2131165310));
        stateListDrawable.addState(new int[0], e.a.c(context, 2131165312));
        checkableImageButton.setImageDrawable(stateListDrawable);
        this.f1941y0.setChecked(this.f1939w0 != 0);
        g0.s.r(this.f1941y0, null);
        b0(this.f1941y0);
        this.f1941y0.setOnClickListener(new p(this));
        this.A0 = (Button) inflate.findViewById(2131230868);
        if (this.f1934p0.h()) {
            this.A0.setEnabled(true);
        } else {
            this.A0.setEnabled(false);
        }
        this.A0.setTag("CONFIRM_BUTTON_TAG");
        this.A0.setOnClickListener(new a());
        Button button = (Button) inflate.findViewById(2131230847);
        button.setTag("CANCEL_BUTTON_TAG");
        button.setOnClickListener(new b());
        return inflate;
    }
}
