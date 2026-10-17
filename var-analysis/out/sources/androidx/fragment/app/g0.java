package androidx.fragment.app;

import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f902a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f903b;
    public final Object c;

    /* renamed from: d, reason: collision with root package name */
    public Object f904d;

    public g0() {
        this.f902a = 0;
        this.f903b = new ArrayList();
        this.c = new HashMap();
    }

    public final void a(n nVar) {
        if (((ArrayList) this.f903b).contains(nVar)) {
            throw new IllegalStateException("Fragment already added: " + nVar);
        }
        synchronized (((ArrayList) this.f903b)) {
            ((ArrayList) this.f903b).add(nVar);
        }
        nVar.f969m = true;
    }

    public final void b() {
        ((HashMap) this.c).values().removeAll(Collections.singleton(null));
    }

    public final n c(String str) {
        f0 f0Var = (f0) ((HashMap) this.c).get(str);
        if (f0Var != null) {
            return f0Var.c;
        }
        return null;
    }

    public final n d(String str) {
        for (f0 f0Var : ((HashMap) this.c).values()) {
            if (f0Var != null) {
                n nVar = f0Var.c;
                if (!str.equals(nVar.g)) {
                    nVar = nVar.v.c.d(str);
                }
                if (nVar != null) {
                    return nVar;
                }
            }
        }
        return null;
    }

    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        for (f0 f0Var : ((HashMap) this.c).values()) {
            if (f0Var != null) {
                arrayList.add(f0Var);
            }
        }
        return arrayList;
    }

    public final ArrayList f() {
        ArrayList arrayList = new ArrayList();
        for (f0 f0Var : ((HashMap) this.c).values()) {
            arrayList.add(f0Var != null ? f0Var.c : null);
        }
        return arrayList;
    }

    public final List g() {
        ArrayList arrayList;
        if (((ArrayList) this.f903b).isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (((ArrayList) this.f903b)) {
            arrayList = new ArrayList((ArrayList) this.f903b);
        }
        return arrayList;
    }

    public final void h(f0 f0Var) {
        n nVar = f0Var.c;
        String str = nVar.g;
        Object obj = this.c;
        if (((HashMap) obj).get(str) != null) {
            return;
        }
        ((HashMap) obj).put(nVar.g, f0Var);
        if (z.J(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + nVar);
        }
    }

    public final void i(f0 f0Var) {
        n nVar = f0Var.c;
        if (nVar.C) {
            ((c0) this.f904d).b(nVar);
        }
        if (((f0) ((HashMap) this.c).put(nVar.g, null)) != null && z.J(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + nVar);
        }
    }

    public final String toString() {
        switch (this.f902a) {
            case 1:
                StringBuilder sb = new StringBuilder("NavDeepLinkRequest{");
                Uri uri = (Uri) this.f903b;
                if (uri != null) {
                    sb.append(" uri=");
                    sb.append(uri.toString());
                }
                String str = (String) this.c;
                if (str != null) {
                    sb.append(" action=");
                    sb.append(str);
                }
                if (((String) this.f904d) != null) {
                    sb.append(" mimetype=");
                    sb.append((String) this.f904d);
                }
                sb.append(" }");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public g0(Intent intent) {
        this(intent.getData(), intent.getAction(), intent.getType(), 1);
        this.f902a = 1;
    }

    public /* synthetic */ g0(Object obj, Object obj2, Object obj3, int i4) {
        this.f902a = i4;
        this.f903b = obj;
        this.c = obj2;
        this.f904d = obj3;
    }
}
