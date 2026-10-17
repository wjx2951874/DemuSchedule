package androidx.savedstate;

import android.annotation.SuppressLint;
import android.os.Bundle;
import l.b;

@SuppressLint({"RestrictedApi"})
/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final l.b<String, b> f1558a = new l.b<>();

    /* renamed from: b, reason: collision with root package name */
    public Bundle f1559b;
    public boolean c;

    /* renamed from: androidx.savedstate.a$a, reason: collision with other inner class name */
    public interface InterfaceC0014a {
        void a(c cVar);
    }

    public interface b {
        Bundle a();
    }

    public final Bundle a(String str) {
        if (!this.c) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        }
        Bundle bundle = this.f1559b;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle.getBundle(str);
        this.f1559b.remove(str);
        if (this.f1559b.isEmpty()) {
            this.f1559b = null;
        }
        return bundle2;
    }

    public final void b(String str, b bVar) {
        b bVar2;
        l.b<String, b> bVar3 = this.f1558a;
        b.c<String, b> a4 = bVar3.a(str);
        if (a4 != null) {
            bVar2 = a4.f2904d;
        } else {
            b.c<K, V> cVar = new b.c<>(str, bVar);
            bVar3.f2903f++;
            b.c cVar2 = bVar3.f2901d;
            if (cVar2 == null) {
                bVar3.c = cVar;
            } else {
                cVar2.f2905e = cVar;
                cVar.f2906f = cVar2;
            }
            bVar3.f2901d = cVar;
            bVar2 = null;
        }
        if (bVar2 != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
    }
}
