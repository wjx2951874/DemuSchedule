package androidx.fragment.app;

import android.util.Log;
import androidx.lifecycle.q;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class c0 extends androidx.lifecycle.p {

    /* renamed from: h, reason: collision with root package name */
    public static final a f874h = new a();

    /* renamed from: e, reason: collision with root package name */
    public final boolean f877e;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap<String, n> f875b = new HashMap<>();
    public final HashMap<String, c0> c = new HashMap<>();

    /* renamed from: d, reason: collision with root package name */
    public final HashMap<String, androidx.lifecycle.r> f876d = new HashMap<>();

    /* renamed from: f, reason: collision with root package name */
    public boolean f878f = false;
    public boolean g = false;

    public class a implements q.a {
        @Override // androidx.lifecycle.q.a
        public final androidx.lifecycle.p a() {
            return new c0(true);
        }
    }

    public c0(boolean z3) {
        this.f877e = z3;
    }

    @Override // androidx.lifecycle.p
    public final void a() {
        if (z.J(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f878f = true;
    }

    public final void b(n nVar) {
        if (this.g) {
            if (z.J(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if ((this.f875b.remove(nVar.g) != null) && z.J(2)) {
                Log.v("FragmentManager", "Updating retained Fragments: Removed " + nVar);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c0.class != obj.getClass()) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return this.f875b.equals(c0Var.f875b) && this.c.equals(c0Var.c) && this.f876d.equals(c0Var.f876d);
    }

    public final int hashCode() {
        return this.f876d.hashCode() + ((this.c.hashCode() + (this.f875b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator<n> it = this.f875b.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator<String> it2 = this.c.keySet().iterator();
        while (it2.hasNext()) {
            sb.append(it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator<String> it3 = this.f876d.keySet().iterator();
        while (it3.hasNext()) {
            sb.append(it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
