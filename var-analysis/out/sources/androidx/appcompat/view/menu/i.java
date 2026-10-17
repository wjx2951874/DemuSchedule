package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.j;
import g0.s;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    public final Context f233a;

    /* renamed from: b, reason: collision with root package name */
    public final f f234b;
    public final boolean c;

    /* renamed from: d, reason: collision with root package name */
    public final int f235d;

    /* renamed from: e, reason: collision with root package name */
    public final int f236e;

    /* renamed from: f, reason: collision with root package name */
    public View f237f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f238h;

    /* renamed from: i, reason: collision with root package name */
    public j.a f239i;

    /* renamed from: j, reason: collision with root package name */
    public j.d f240j;

    /* renamed from: k, reason: collision with root package name */
    public PopupWindow.OnDismissListener f241k;

    /* renamed from: l, reason: collision with root package name */
    public final a f242l;

    public class a implements PopupWindow.OnDismissListener {
        public a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public final void onDismiss() {
            i.this.c();
        }
    }

    public i(int i4, int i5, Context context, View view, f fVar, boolean z3) {
        this.g = 8388611;
        this.f242l = new a();
        this.f233a = context;
        this.f234b = fVar;
        this.f237f = view;
        this.c = z3;
        this.f235d = i4;
        this.f236e = i5;
    }

    public i(Context context, f fVar, View view, boolean z3) {
        this(2130903073, 0, context, view, fVar, z3);
    }

    public final j.d a() {
        j.d lVar;
        if (this.f240j == null) {
            Context context = this.f233a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            if (Math.min(point.x, point.y) >= context.getResources().getDimensionPixelSize(2131099670)) {
                lVar = new b(this.f233a, this.f237f, this.f235d, this.f236e, this.c);
            } else {
                lVar = new l(this.f235d, this.f236e, this.f233a, this.f237f, this.f234b, this.c);
            }
            lVar.n(this.f234b);
            lVar.t(this.f242l);
            lVar.p(this.f237f);
            lVar.i(this.f239i);
            lVar.q(this.f238h);
            lVar.r(this.g);
            this.f240j = lVar;
        }
        return this.f240j;
    }

    public final boolean b() {
        j.d dVar = this.f240j;
        return dVar != null && dVar.b();
    }

    public void c() {
        this.f240j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f241k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final void d(int i4, int i5, boolean z3, boolean z4) {
        j.d a4 = a();
        a4.u(z4);
        if (z3) {
            int i6 = this.g;
            View view = this.f237f;
            WeakHashMap<View, String> weakHashMap = s.f2530a;
            if ((Gravity.getAbsoluteGravity(i6, view.getLayoutDirection()) & 7) == 5) {
                i4 -= this.f237f.getWidth();
            }
            a4.s(i4);
            a4.v(i5);
            int i7 = (int) ((this.f233a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            a4.c = new Rect(i4 - i7, i5 - i7, i4 + i7, i5 + i7);
        }
        a4.f();
    }
}
