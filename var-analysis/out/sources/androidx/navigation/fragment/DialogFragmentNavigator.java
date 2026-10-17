package androidx.navigation.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.m;
import androidx.fragment.app.n;
import androidx.fragment.app.v;
import androidx.fragment.app.z;
import androidx.lifecycle.d;
import androidx.lifecycle.f;
import androidx.lifecycle.h;
import androidx.navigation.NavController;
import androidx.navigation.b;
import androidx.navigation.i;
import androidx.navigation.p;
import androidx.navigation.q;
import androidx.navigation.s;
import java.util.HashSet;

@q.a("dialog")
/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class DialogFragmentNavigator extends q<a> {

    /* renamed from: a, reason: collision with root package name */
    public final Context f1134a;

    /* renamed from: b, reason: collision with root package name */
    public final z f1135b;
    public int c = 0;

    /* renamed from: d, reason: collision with root package name */
    public final HashSet<String> f1136d = new HashSet<>();

    /* renamed from: e, reason: collision with root package name */
    public final f f1137e = new f() { // from class: androidx.navigation.fragment.DialogFragmentNavigator.1
        @Override // androidx.lifecycle.f
        public final void c(h hVar, d.b bVar) {
            NavController a4;
            if (bVar == d.b.ON_STOP) {
                m mVar = (m) hVar;
                if (mVar.V().isShowing()) {
                    return;
                }
                int i4 = NavHostFragment.Z;
                n nVar = mVar;
                while (true) {
                    if (nVar == null) {
                        View view = mVar.G;
                        if (view != null) {
                            a4 = p.a(view);
                        } else {
                            Dialog dialog = mVar.f951f0;
                            if (dialog == null || dialog.getWindow() == null) {
                                throw new IllegalStateException("Fragment " + mVar + " does not have a NavController set");
                            }
                            a4 = p.a(dialog.getWindow().getDecorView());
                        }
                    } else if (nVar instanceof NavHostFragment) {
                        a4 = ((NavHostFragment) nVar).U;
                        if (a4 == null) {
                            throw new IllegalStateException("NavController is not available before onCreate()");
                        }
                    } else {
                        n nVar2 = nVar.m().f1042q;
                        if (nVar2 instanceof NavHostFragment) {
                            a4 = ((NavHostFragment) nVar2).U;
                            if (a4 == null) {
                                throw new IllegalStateException("NavController is not available before onCreate()");
                            }
                        } else {
                            nVar = nVar.f976w;
                        }
                    }
                }
                if (!a4.f1107h.isEmpty() && a4.f(a4.c().f1154e, true)) {
                    a4.a();
                }
            }
        }
    };

    public static class a extends i implements b {

        /* renamed from: k, reason: collision with root package name */
        public String f1138k;

        public a(q<? extends a> qVar) {
            super(qVar);
        }

        @Override // androidx.navigation.i
        public final void e(Context context, AttributeSet attributeSet) {
            super.e(context, attributeSet);
            TypedArray obtainAttributes = context.getResources().obtainAttributes(attributeSet, s.f1201f);
            String string = obtainAttributes.getString(0);
            if (string != null) {
                this.f1138k = string;
            }
            obtainAttributes.recycle();
        }
    }

    public DialogFragmentNavigator(Context context, z zVar) {
        this.f1134a = context;
        this.f1135b = zVar;
    }

    @Override // androidx.navigation.q
    public final a a() {
        return new a(this);
    }

    @Override // androidx.navigation.q
    public final i b(i iVar, Bundle bundle, androidx.navigation.n nVar) {
        a aVar = (a) iVar;
        z zVar = this.f1135b;
        if (zVar.N()) {
            Log.i("DialogFragmentNavigator", "Ignoring navigate() call: FragmentManager has already saved its state");
            return null;
        }
        String str = aVar.f1138k;
        if (str == null) {
            throw new IllegalStateException("DialogFragment class was not set");
        }
        char charAt = str.charAt(0);
        Context context = this.f1134a;
        if (charAt == '.') {
            str = context.getPackageName() + str;
        }
        v G = zVar.G();
        context.getClassLoader();
        n a4 = G.a(str);
        if (!m.class.isAssignableFrom(a4.getClass())) {
            StringBuilder sb = new StringBuilder("Dialog destination ");
            String str2 = aVar.f1138k;
            if (str2 == null) {
                throw new IllegalStateException("DialogFragment class was not set");
            }
            sb.append(str2);
            sb.append(" is not an instance of DialogFragment");
            throw new IllegalArgumentException(sb.toString());
        }
        m mVar = (m) a4;
        mVar.R(bundle);
        mVar.N.a(this.f1137e);
        StringBuilder sb2 = new StringBuilder("androidx-nav-fragment:navigator:dialog:");
        int i4 = this.c;
        this.c = i4 + 1;
        sb2.append(i4);
        String sb3 = sb2.toString();
        mVar.f953h0 = false;
        mVar.f954i0 = true;
        androidx.fragment.app.a aVar2 = new androidx.fragment.app.a(zVar);
        aVar2.e(0, mVar, sb3, 1);
        aVar2.d(false);
        return aVar;
    }

    @Override // androidx.navigation.q
    public final void c(Bundle bundle) {
        this.c = bundle.getInt("androidx-nav-dialogfragment:navigator:count", 0);
        for (int i4 = 0; i4 < this.c; i4++) {
            m mVar = (m) this.f1135b.E("androidx-nav-fragment:navigator:dialog:" + i4);
            if (mVar != null) {
                mVar.N.a(this.f1137e);
            } else {
                this.f1136d.add("androidx-nav-fragment:navigator:dialog:" + i4);
            }
        }
    }

    @Override // androidx.navigation.q
    public final Bundle d() {
        if (this.c == 0) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("androidx-nav-dialogfragment:navigator:count", this.c);
        return bundle;
    }

    @Override // androidx.navigation.q
    public final boolean e() {
        if (this.c == 0) {
            return false;
        }
        z zVar = this.f1135b;
        if (zVar.N()) {
            Log.i("DialogFragmentNavigator", "Ignoring popBackStack() call: FragmentManager has already saved its state");
            return false;
        }
        StringBuilder sb = new StringBuilder("androidx-nav-fragment:navigator:dialog:");
        int i4 = this.c - 1;
        this.c = i4;
        sb.append(i4);
        n E = zVar.E(sb.toString());
        if (E != null) {
            E.N.b(this.f1137e);
            ((m) E).T(false, false);
        }
        return true;
    }
}
