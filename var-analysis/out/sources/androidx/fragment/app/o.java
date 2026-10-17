package androidx.fragment.app;

import android.os.Bundle;
import androidx.lifecycle.d;
import androidx.savedstate.a;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class o implements a.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f991a;

    public o(q qVar) {
        this.f991a = qVar;
    }

    @Override // androidx.savedstate.a.b
    public final Bundle a() {
        q qVar;
        Bundle bundle = new Bundle();
        do {
            qVar = this.f991a;
        } while (q.o(qVar.f996k.f1021a.f1025f));
        qVar.f997l.e(d.b.ON_STOP);
        b0 V = qVar.f996k.f1021a.f1025f.V();
        if (V != null) {
            bundle.putParcelable("android:support:fragments", V);
        }
        return bundle;
    }
}
