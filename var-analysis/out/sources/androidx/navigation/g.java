package androidx.navigation;

import androidx.lifecycle.q;
import java.util.HashMap;
import java.util.Iterator;
import java.util.UUID;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class g extends androidx.lifecycle.p {
    public static final a c = new a();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap<UUID, androidx.lifecycle.r> f1143b = new HashMap<>();

    public class a implements q.a {
        @Override // androidx.lifecycle.q.a
        public final androidx.lifecycle.p a() {
            return new g();
        }
    }

    @Override // androidx.lifecycle.p
    public final void a() {
        HashMap<UUID, androidx.lifecycle.r> hashMap = this.f1143b;
        Iterator<androidx.lifecycle.r> it = hashMap.values().iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        hashMap.clear();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NavControllerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} ViewModelStores (");
        Iterator<UUID> it = this.f1143b.keySet().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
