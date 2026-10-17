package com.google.android.material.datepicker;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.o;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class g<S> extends x<S> {

    /* renamed from: f0, reason: collision with root package name */
    public static final /* synthetic */ int f1916f0 = 0;
    public int V;
    public com.google.android.material.datepicker.d<S> W;
    public com.google.android.material.datepicker.a X;
    public s Y;
    public int Z;

    /* renamed from: a0, reason: collision with root package name */
    public com.google.android.material.datepicker.c f1917a0;

    /* renamed from: b0, reason: collision with root package name */
    public RecyclerView f1918b0;

    /* renamed from: c0, reason: collision with root package name */
    public RecyclerView f1919c0;

    /* renamed from: d0, reason: collision with root package name */
    public View f1920d0;

    /* renamed from: e0, reason: collision with root package name */
    public View f1921e0;

    public class a implements Runnable {
        public final /* synthetic */ int c;

        public a(int i4) {
            this.c = i4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            RecyclerView recyclerView = g.this.f1919c0;
            if (recyclerView.f1304w) {
                return;
            }
            RecyclerView.l lVar = recyclerView.f1294n;
            if (lVar == null) {
                Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            } else {
                lVar.s0(recyclerView, this.c);
            }
        }
    }

    public class b extends g0.a {
        @Override // g0.a
        public final void d(View view, h0.d dVar) {
            View.AccessibilityDelegate accessibilityDelegate = this.f2474a;
            AccessibilityNodeInfo accessibilityNodeInfo = dVar.f2572a;
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.setCollectionInfo(null);
        }
    }

    public class c extends z {
        public final /* synthetic */ int E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i4, int i5) {
            super(i4);
            this.E = i5;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public final void v0(RecyclerView.w wVar, int[] iArr) {
            int i4 = this.E;
            g gVar = g.this;
            if (i4 == 0) {
                iArr[0] = gVar.f1919c0.getWidth();
                iArr[1] = gVar.f1919c0.getWidth();
            } else {
                iArr[0] = gVar.f1919c0.getHeight();
                iArr[1] = gVar.f1919c0.getHeight();
            }
        }
    }

    public class d implements e {
        public d() {
        }
    }

    public interface e {
    }

    @Override // androidx.fragment.app.n
    public final void C(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.V);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.W);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.X);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.Y);
    }

    @Override // com.google.android.material.datepicker.x
    public final boolean T(o.c cVar) {
        return super.T(cVar);
    }

    public final void U(int i4) {
        this.f1919c0.post(new a(i4));
    }

    public final void V(s sVar) {
        RecyclerView recyclerView;
        int i4;
        s sVar2 = ((v) this.f1919c0.getAdapter()).f1954d.c;
        Calendar calendar = sVar2.c;
        if (!(calendar instanceof GregorianCalendar)) {
            throw new IllegalArgumentException("Only Gregorian calendars are supported.");
        }
        int i5 = sVar.f1945e;
        int i6 = sVar2.f1945e;
        int i7 = sVar.f1944d;
        int i8 = sVar2.f1944d;
        int i9 = (i7 - i8) + ((i5 - i6) * 12);
        s sVar3 = this.Y;
        if (!(calendar instanceof GregorianCalendar)) {
            throw new IllegalArgumentException("Only Gregorian calendars are supported.");
        }
        int i10 = i9 - ((sVar3.f1944d - i8) + ((sVar3.f1945e - i6) * 12));
        boolean z3 = Math.abs(i10) > 3;
        boolean z4 = i10 > 0;
        this.Y = sVar;
        if (!z3 || !z4) {
            if (z3) {
                recyclerView = this.f1919c0;
                i4 = i9 + 3;
            }
            U(i9);
        }
        recyclerView = this.f1919c0;
        i4 = i9 - 3;
        recyclerView.Z(i4);
        U(i9);
    }

    public final void W(int i4) {
        this.Z = i4;
        if (i4 == 2) {
            this.f1918b0.getLayoutManager().i0(this.Y.f1945e - ((d0) this.f1918b0.getAdapter()).c.X.c.f1945e);
            this.f1920d0.setVisibility(0);
            this.f1921e0.setVisibility(8);
            return;
        }
        if (i4 == 1) {
            this.f1920d0.setVisibility(8);
            this.f1921e0.setVisibility(0);
            V(this.Y);
        }
    }

    @Override // androidx.fragment.app.n
    public final void u(Bundle bundle) {
        super.u(bundle);
        if (bundle == null) {
            bundle = this.f964h;
        }
        this.V = bundle.getInt("THEME_RES_ID_KEY");
        this.W = (com.google.android.material.datepicker.d) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.X = (com.google.android.material.datepicker.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.Y = (s) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x013a, code lost:
    
        r9 = new androidx.recyclerview.widget.u();
     */
    @Override // androidx.fragment.app.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View v(android.view.LayoutInflater r7, android.view.ViewGroup r8, android.os.Bundle r9) {
        /*
            Method dump skipped, instructions count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.g.v(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }
}
