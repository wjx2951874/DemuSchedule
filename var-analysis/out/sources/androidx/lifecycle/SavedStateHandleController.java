package androidx.lifecycle;

import androidx.lifecycle.d;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
final class SavedStateHandleController implements f {

    /* renamed from: androidx.lifecycle.SavedStateHandleController$1, reason: invalid class name */
    class AnonymousClass1 implements f {
        public AnonymousClass1() {
            throw null;
        }

        @Override // androidx.lifecycle.f
        public final void c(h hVar, d.b bVar) {
            if (bVar == d.b.ON_START) {
                throw null;
            }
        }
    }

    @Override // androidx.lifecycle.f
    public final void c(h hVar, d.b bVar) {
        if (bVar == d.b.ON_DESTROY) {
            hVar.j().b(this);
        }
    }
}
