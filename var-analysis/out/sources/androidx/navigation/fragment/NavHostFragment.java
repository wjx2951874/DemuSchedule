package androidx.navigation.fragment;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.n;
import androidx.fragment.app.t;
import androidx.fragment.app.z;
import androidx.lifecycle.g;
import androidx.navigation.NavController;
import androidx.navigation.e;
import androidx.navigation.f;
import androidx.navigation.g;
import androidx.navigation.i;
import androidx.navigation.l;
import androidx.navigation.p;
import androidx.navigation.q;
import androidx.navigation.r;
import androidx.navigation.s;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class NavHostFragment extends n {
    public static final /* synthetic */ int Z = 0;
    public l U;
    public Boolean V = null;
    public View W;
    public int X;
    public boolean Y;

    @Override // androidx.fragment.app.n
    public final void A(boolean z3) {
        l lVar = this.U;
        if (lVar == null) {
            this.V = Boolean.valueOf(z3);
        } else {
            lVar.o = z3;
            lVar.h();
        }
    }

    @Override // androidx.fragment.app.n
    public final void C(Bundle bundle) {
        Bundle bundle2;
        l lVar = this.U;
        lVar.getClass();
        ArrayList<String> arrayList = new ArrayList<>();
        Bundle bundle3 = new Bundle();
        for (Map.Entry<String, q<? extends i>> entry : lVar.f1110k.f1191a.entrySet()) {
            String key = entry.getKey();
            Bundle d4 = entry.getValue().d();
            if (d4 != null) {
                arrayList.add(key);
                bundle3.putBundle(key, d4);
            }
        }
        if (arrayList.isEmpty()) {
            bundle2 = null;
        } else {
            bundle2 = new Bundle();
            bundle3.putStringArrayList("android-support-nav:controller:navigatorState:names", arrayList);
            bundle2.putBundle("android-support-nav:controller:navigatorState", bundle3);
        }
        ArrayDeque arrayDeque = lVar.f1107h;
        if (!arrayDeque.isEmpty()) {
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            Parcelable[] parcelableArr = new Parcelable[arrayDeque.size()];
            Iterator it = arrayDeque.iterator();
            int i4 = 0;
            while (it.hasNext()) {
                parcelableArr[i4] = new f((e) it.next());
                i4++;
            }
            bundle2.putParcelableArray("android-support-nav:controller:backStack", parcelableArr);
        }
        if (lVar.g) {
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            bundle2.putBoolean("android-support-nav:controller:deepLinkHandled", lVar.g);
        }
        if (bundle2 != null) {
            bundle.putBundle("android-support-nav:fragment:navControllerState", bundle2);
        }
        if (this.Y) {
            bundle.putBoolean("android-support-nav:fragment:defaultHost", true);
        }
        int i5 = this.X;
        if (i5 != 0) {
            bundle.putInt("android-support-nav:fragment:graphId", i5);
        }
    }

    @Override // androidx.fragment.app.n
    public final void F(View view) {
        if (!(view instanceof ViewGroup)) {
            throw new IllegalStateException("created host view " + view + " is not a ViewGroup");
        }
        view.setTag(2131231048, this.U);
        if (view.getParent() != null) {
            View view2 = (View) view.getParent();
            this.W = view2;
            if (view2.getId() == this.f977x) {
                this.W.setTag(2131231048, this.U);
            }
        }
    }

    @Override // androidx.fragment.app.n
    public final void s(Context context) {
        super.s(context);
        if (this.Y) {
            androidx.fragment.app.a aVar = new androidx.fragment.app.a(m());
            aVar.i(this);
            aVar.d(false);
        }
    }

    @Override // androidx.fragment.app.n
    public final void t(n nVar) {
        r rVar = this.U.f1110k;
        rVar.getClass();
        DialogFragmentNavigator dialogFragmentNavigator = (DialogFragmentNavigator) rVar.c(r.b(DialogFragmentNavigator.class));
        if (dialogFragmentNavigator.f1136d.remove(nVar.f979z)) {
            nVar.N.a(dialogFragmentNavigator.f1137e);
        }
    }

    @Override // androidx.fragment.app.n
    public final void u(Bundle bundle) {
        Bundle bundle2;
        l lVar = new l(O());
        this.U = lVar;
        if (this != lVar.f1108i) {
            lVar.f1108i = this;
            this.N.a(lVar.f1112m);
        }
        l lVar2 = this.U;
        androidx.fragment.app.q N = N();
        if (lVar2.f1108i == null) {
            throw new IllegalStateException("You must call setLifecycleOwner() before calling setOnBackPressedDispatcher()");
        }
        NavController.a aVar = lVar2.f1113n;
        Iterator<androidx.activity.a> it = aVar.f68b.iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
        N.f44h.a(lVar2.f1108i, aVar);
        androidx.lifecycle.i j4 = lVar2.f1108i.j();
        g gVar = lVar2.f1112m;
        j4.b(gVar);
        lVar2.f1108i.j().a(gVar);
        l lVar3 = this.U;
        Boolean bool = this.V;
        lVar3.o = bool != null && bool.booleanValue();
        lVar3.h();
        this.V = null;
        l lVar4 = this.U;
        androidx.lifecycle.r g = g();
        androidx.navigation.g gVar2 = lVar4.f1109j;
        g.a aVar2 = androidx.navigation.g.c;
        if (gVar2 != ((androidx.navigation.g) new androidx.lifecycle.q(g, aVar2).a(androidx.navigation.g.class))) {
            if (!lVar4.f1107h.isEmpty()) {
                throw new IllegalStateException("ViewModelStore should be set before setGraph call");
            }
            lVar4.f1109j = (androidx.navigation.g) new androidx.lifecycle.q(g, aVar2).a(androidx.navigation.g.class);
        }
        l lVar5 = this.U;
        lVar5.f1110k.a(new DialogFragmentNavigator(O(), i()));
        Context O = O();
        z i4 = i();
        int i5 = this.f977x;
        if (i5 == 0 || i5 == -1) {
            i5 = 2131231050;
        }
        lVar5.f1110k.a(new a(O, i4, i5));
        if (bundle != null) {
            bundle2 = bundle.getBundle("android-support-nav:fragment:navControllerState");
            if (bundle.getBoolean("android-support-nav:fragment:defaultHost", false)) {
                this.Y = true;
                androidx.fragment.app.a aVar3 = new androidx.fragment.app.a(m());
                aVar3.i(this);
                aVar3.d(false);
            }
            this.X = bundle.getInt("android-support-nav:fragment:graphId");
        } else {
            bundle2 = null;
        }
        if (bundle2 != null) {
            l lVar6 = this.U;
            bundle2.setClassLoader(lVar6.f1102a.getClassLoader());
            lVar6.f1105e = bundle2.getBundle("android-support-nav:controller:navigatorState");
            lVar6.f1106f = bundle2.getParcelableArray("android-support-nav:controller:backStack");
            lVar6.g = bundle2.getBoolean("android-support-nav:controller:deepLinkHandled");
        }
        int i6 = this.X;
        if (i6 != 0) {
            this.U.g(i6, null);
        } else {
            Bundle bundle3 = this.f964h;
            int i7 = bundle3 != null ? bundle3.getInt("android-support-nav:fragment:graphId") : 0;
            Bundle bundle4 = bundle3 != null ? bundle3.getBundle("android-support-nav:fragment:startDestinationArgs") : null;
            if (i7 != 0) {
                this.U.g(i7, bundle4);
            }
        }
        super.u(bundle);
    }

    @Override // androidx.fragment.app.n
    public final View v(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        t tVar = new t(layoutInflater.getContext());
        int i4 = this.f977x;
        if (i4 == 0 || i4 == -1) {
            i4 = 2131231050;
        }
        tVar.setId(i4);
        return tVar;
    }

    @Override // androidx.fragment.app.n
    public final void w() {
        this.E = true;
        View view = this.W;
        if (view != null && p.a(view) == this.U) {
            this.W.setTag(2131231048, null);
        }
        this.W = null;
    }

    @Override // androidx.fragment.app.n
    public final void z(Context context, AttributeSet attributeSet, Bundle bundle) {
        super.z(context, attributeSet, bundle);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.f1197d);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            this.X = resourceId;
        }
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, s.f1204h);
        if (obtainStyledAttributes2.getBoolean(0, false)) {
            this.Y = true;
        }
        obtainStyledAttributes2.recycle();
    }
}
