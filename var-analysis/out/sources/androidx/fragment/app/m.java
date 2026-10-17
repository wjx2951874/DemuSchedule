package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.h0;
import androidx.fragment.app.n;
import androidx.fragment.app.z.m;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class m extends n implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    public Handler U;

    /* renamed from: d0, reason: collision with root package name */
    public boolean f949d0;

    /* renamed from: f0, reason: collision with root package name */
    public Dialog f951f0;

    /* renamed from: g0, reason: collision with root package name */
    public boolean f952g0;

    /* renamed from: h0, reason: collision with root package name */
    public boolean f953h0;

    /* renamed from: i0, reason: collision with root package name */
    public boolean f954i0;
    public final a V = new a();
    public final b W = new b();
    public final c X = new c();
    public int Y = 0;
    public int Z = 0;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f946a0 = true;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f947b0 = true;

    /* renamed from: c0, reason: collision with root package name */
    public int f948c0 = -1;

    /* renamed from: e0, reason: collision with root package name */
    public final d f950e0 = new d();

    /* renamed from: j0, reason: collision with root package name */
    public boolean f955j0 = false;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        @SuppressLint({"SyntheticAccessor"})
        public final void run() {
            m mVar = m.this;
            mVar.X.onDismiss(mVar.f951f0);
        }
    }

    public class b implements DialogInterface.OnCancelListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        @SuppressLint({"SyntheticAccessor"})
        public final void onCancel(DialogInterface dialogInterface) {
            m mVar = m.this;
            Dialog dialog = mVar.f951f0;
            if (dialog != null) {
                mVar.onCancel(dialog);
            }
        }
    }

    public class c implements DialogInterface.OnDismissListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        @SuppressLint({"SyntheticAccessor"})
        public final void onDismiss(DialogInterface dialogInterface) {
            m mVar = m.this;
            Dialog dialog = mVar.f951f0;
            if (dialog != null) {
                mVar.onDismiss(dialog);
            }
        }
    }

    public class d implements androidx.lifecycle.m<androidx.lifecycle.h> {
        public d() {
        }
    }

    public class e extends androidx.activity.result.c {
        public final /* synthetic */ androidx.activity.result.c c;

        public e(n.a aVar) {
            this.c = aVar;
        }

        @Override // androidx.activity.result.c
        public final View h(int i4) {
            androidx.activity.result.c cVar = this.c;
            if (cVar.l()) {
                return cVar.h(i4);
            }
            Dialog dialog = m.this.f951f0;
            if (dialog != null) {
                return dialog.findViewById(i4);
            }
            return null;
        }

        @Override // androidx.activity.result.c
        public final boolean l() {
            return this.c.l() || m.this.f955j0;
        }
    }

    @Override // androidx.fragment.app.n
    public void C(Bundle bundle) {
        Dialog dialog = this.f951f0;
        if (dialog != null) {
            Bundle onSaveInstanceState = dialog.onSaveInstanceState();
            onSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", onSaveInstanceState);
        }
        int i4 = this.Y;
        if (i4 != 0) {
            bundle.putInt("android:style", i4);
        }
        int i5 = this.Z;
        if (i5 != 0) {
            bundle.putInt("android:theme", i5);
        }
        boolean z3 = this.f946a0;
        if (!z3) {
            bundle.putBoolean("android:cancelable", z3);
        }
        boolean z4 = this.f947b0;
        if (!z4) {
            bundle.putBoolean("android:showsDialog", z4);
        }
        int i6 = this.f948c0;
        if (i6 != -1) {
            bundle.putInt("android:backStackId", i6);
        }
    }

    @Override // androidx.fragment.app.n
    public void D() {
        this.E = true;
        Dialog dialog = this.f951f0;
        if (dialog != null) {
            this.f952g0 = false;
            dialog.show();
            View decorView = this.f951f0.getWindow().getDecorView();
            decorView.setTag(2131231268, this);
            decorView.setTag(2131231270, this);
            decorView.setTag(2131231269, this);
        }
    }

    @Override // androidx.fragment.app.n
    public void E() {
        this.E = true;
        Dialog dialog = this.f951f0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // androidx.fragment.app.n
    public final void G(Bundle bundle) {
        Bundle bundle2;
        this.E = true;
        if (this.f951f0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f951f0.onRestoreInstanceState(bundle2);
    }

    @Override // androidx.fragment.app.n
    public final void H(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.H(layoutInflater, viewGroup, bundle);
        if (this.G != null || this.f951f0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f951f0.onRestoreInstanceState(bundle2);
    }

    public final void T(boolean z3, boolean z4) {
        if (this.f953h0) {
            return;
        }
        this.f953h0 = true;
        this.f954i0 = false;
        Dialog dialog = this.f951f0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.f951f0.dismiss();
            if (!z4) {
                if (Looper.myLooper() == this.U.getLooper()) {
                    onDismiss(this.f951f0);
                } else {
                    this.U.post(this.V);
                }
            }
        }
        this.f952g0 = true;
        if (this.f948c0 >= 0) {
            z m4 = m();
            int i4 = this.f948c0;
            if (i4 >= 0) {
                m4.w(m4.new m(null, i4), false);
                this.f948c0 = -1;
                return;
            } else {
                throw new IllegalArgumentException("Bad id: " + i4);
            }
        }
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(m());
        z zVar = this.t;
        if (zVar != null && zVar != aVar.f852q) {
            throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + toString() + " is already attached to a FragmentManager.");
        }
        aVar.b(new h0.a(3, this));
        if (z3) {
            aVar.d(true);
        } else {
            aVar.d(false);
        }
    }

    public Dialog U() {
        if (z.J(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new Dialog(O(), this.Z);
    }

    public final Dialog V() {
        Dialog dialog = this.f951f0;
        if (dialog != null) {
            return dialog;
        }
        throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
    }

    @Override // androidx.fragment.app.n
    public final androidx.activity.result.c c() {
        return new e(new n.a());
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.f952g0) {
            return;
        }
        if (z.J(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        T(true, true);
    }

    @Override // androidx.fragment.app.n
    public final void s(Context context) {
        super.s(context);
        this.P.d(this.f950e0);
        if (this.f954i0) {
            return;
        }
        this.f953h0 = false;
    }

    @Override // androidx.fragment.app.n
    public void u(Bundle bundle) {
        super.u(bundle);
        this.U = new Handler();
        this.f947b0 = this.f978y == 0;
        if (bundle != null) {
            this.Y = bundle.getInt("android:style", 0);
            this.Z = bundle.getInt("android:theme", 0);
            this.f946a0 = bundle.getBoolean("android:cancelable", true);
            this.f947b0 = bundle.getBoolean("android:showsDialog", this.f947b0);
            this.f948c0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // androidx.fragment.app.n
    public final void w() {
        this.E = true;
        Dialog dialog = this.f951f0;
        if (dialog != null) {
            this.f952g0 = true;
            dialog.setOnDismissListener(null);
            this.f951f0.dismiss();
            if (!this.f953h0) {
                onDismiss(this.f951f0);
            }
            this.f951f0 = null;
            this.f955j0 = false;
        }
    }

    @Override // androidx.fragment.app.n
    public final void x() {
        this.E = true;
        if (!this.f954i0 && !this.f953h0) {
            this.f953h0 = true;
        }
        this.P.g(this.f950e0);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0046 A[Catch: all -> 0x006b, TryCatch #0 {all -> 0x006b, blocks: (B:10:0x001a, B:12:0x0026, B:18:0x003e, B:20:0x0046, B:21:0x004d, B:23:0x0030, B:25:0x0036, B:26:0x003b, B:27:0x0065), top: B:9:0x001a }] */
    @Override // androidx.fragment.app.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.LayoutInflater y(android.os.Bundle r8) {
        /*
            r7 = this;
            android.view.LayoutInflater r8 = super.y(r8)
            boolean r0 = r7.f947b0
            java.lang.String r1 = "FragmentManager"
            r2 = 2
            if (r0 == 0) goto L98
            boolean r3 = r7.f949d0
            if (r3 == 0) goto L11
            goto L98
        L11:
            if (r0 != 0) goto L14
            goto L6f
        L14:
            boolean r0 = r7.f955j0
            if (r0 != 0) goto L6f
            r0 = 0
            r3 = 1
            r7.f949d0 = r3     // Catch: java.lang.Throwable -> L6b
            android.app.Dialog r4 = r7.U()     // Catch: java.lang.Throwable -> L6b
            r7.f951f0 = r4     // Catch: java.lang.Throwable -> L6b
            boolean r5 = r7.f947b0     // Catch: java.lang.Throwable -> L6b
            if (r5 == 0) goto L65
            int r5 = r7.Y     // Catch: java.lang.Throwable -> L6b
            if (r5 == r3) goto L3b
            if (r5 == r2) goto L3b
            r6 = 3
            if (r5 == r6) goto L30
            goto L3e
        L30:
            android.view.Window r5 = r4.getWindow()     // Catch: java.lang.Throwable -> L6b
            if (r5 == 0) goto L3b
            r6 = 24
            r5.addFlags(r6)     // Catch: java.lang.Throwable -> L6b
        L3b:
            r4.requestWindowFeature(r3)     // Catch: java.lang.Throwable -> L6b
        L3e:
            android.content.Context r4 = r7.k()     // Catch: java.lang.Throwable -> L6b
            boolean r5 = r4 instanceof android.app.Activity     // Catch: java.lang.Throwable -> L6b
            if (r5 == 0) goto L4d
            android.app.Dialog r5 = r7.f951f0     // Catch: java.lang.Throwable -> L6b
            android.app.Activity r4 = (android.app.Activity) r4     // Catch: java.lang.Throwable -> L6b
            r5.setOwnerActivity(r4)     // Catch: java.lang.Throwable -> L6b
        L4d:
            android.app.Dialog r4 = r7.f951f0     // Catch: java.lang.Throwable -> L6b
            boolean r5 = r7.f946a0     // Catch: java.lang.Throwable -> L6b
            r4.setCancelable(r5)     // Catch: java.lang.Throwable -> L6b
            android.app.Dialog r4 = r7.f951f0     // Catch: java.lang.Throwable -> L6b
            androidx.fragment.app.m$b r5 = r7.W     // Catch: java.lang.Throwable -> L6b
            r4.setOnCancelListener(r5)     // Catch: java.lang.Throwable -> L6b
            android.app.Dialog r4 = r7.f951f0     // Catch: java.lang.Throwable -> L6b
            androidx.fragment.app.m$c r5 = r7.X     // Catch: java.lang.Throwable -> L6b
            r4.setOnDismissListener(r5)     // Catch: java.lang.Throwable -> L6b
            r7.f955j0 = r3     // Catch: java.lang.Throwable -> L6b
            goto L68
        L65:
            r3 = 0
            r7.f951f0 = r3     // Catch: java.lang.Throwable -> L6b
        L68:
            r7.f949d0 = r0
            goto L6f
        L6b:
            r8 = move-exception
            r7.f949d0 = r0
            throw r8
        L6f:
            boolean r0 = androidx.fragment.app.z.J(r2)
            if (r0 == 0) goto L8b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "get layout inflater for DialogFragment "
            r0.<init>(r2)
            r0.append(r7)
            java.lang.String r2 = " from dialog context"
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            android.util.Log.d(r1, r0)
        L8b:
            android.app.Dialog r0 = r7.f951f0
            if (r0 == 0) goto L97
            android.content.Context r0 = r0.getContext()
            android.view.LayoutInflater r8 = r8.cloneInContext(r0)
        L97:
            return r8
        L98:
            boolean r0 = androidx.fragment.app.z.J(r2)
            if (r0 == 0) goto Lc9
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "getting layout inflater for DialogFragment "
            r0.<init>(r2)
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            boolean r2 = r7.f947b0
            if (r2 != 0) goto Lb8
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "mShowsDialog = false: "
            r2.<init>(r3)
            goto Lbf
        Lb8:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "mCreatingDialog = true: "
            r2.<init>(r3)
        Lbf:
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            android.util.Log.d(r1, r0)
        Lc9:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.m.y(android.os.Bundle):android.view.LayoutInflater");
    }
}
