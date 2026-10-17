package androidx.savedstate;

import android.os.Bundle;
import androidx.lifecycle.d;
import androidx.lifecycle.f;
import androidx.lifecycle.h;
import androidx.lifecycle.i;
import androidx.savedstate.a;
import java.util.Map;
import l.b;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final c f1560a;

    /* renamed from: b, reason: collision with root package name */
    public final a f1561b = new a();

    public b(c cVar) {
        this.f1560a = cVar;
    }

    public final void a(Bundle bundle) {
        c cVar = this.f1560a;
        i j4 = cVar.j();
        if (j4.f1089b != d.c.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        j4.a(new Recreator(cVar));
        final a aVar = this.f1561b;
        if (aVar.c) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        if (bundle != null) {
            aVar.f1559b = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
        }
        j4.a(new f() { // from class: androidx.savedstate.SavedStateRegistry$1
            @Override // androidx.lifecycle.f
            public final void c(h hVar, d.b bVar) {
                if (bVar == d.b.ON_START || bVar == d.b.ON_STOP) {
                    a.this.getClass();
                }
            }
        });
        aVar.c = true;
    }

    public final void b(Bundle bundle) {
        a aVar = this.f1561b;
        aVar.getClass();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = aVar.f1559b;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        l.b<String, a.b> bVar = aVar.f1558a;
        bVar.getClass();
        b.d dVar = new b.d();
        bVar.f2902e.put(dVar, Boolean.FALSE);
        while (dVar.hasNext()) {
            Map.Entry entry = (Map.Entry) dVar.next();
            bundle2.putBundle((String) entry.getKey(), ((a.b) entry.getValue()).a());
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }
}
