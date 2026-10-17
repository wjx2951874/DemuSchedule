package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcelable;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class p implements a.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f994a;

    public p(q qVar) {
        this.f994a = qVar;
    }

    @Override // a.b
    public final void a() {
        q qVar = this.f994a;
        w<?> wVar = qVar.f996k.f1021a;
        wVar.f1025f.c(wVar, wVar, null);
        Bundle a4 = qVar.f43f.f1561b.a("android:support:fragments");
        if (a4 != null) {
            Parcelable parcelable = a4.getParcelable("android:support:fragments");
            w<?> wVar2 = qVar.f996k.f1021a;
            if (!(wVar2 instanceof androidx.lifecycle.s)) {
                throw new IllegalStateException("Your FragmentHostCallback must implement ViewModelStoreOwner to call restoreSaveState(). Call restoreAllState()  if you're still using retainNestedNonConfig().");
            }
            wVar2.f1025f.U(parcelable);
        }
    }
}
