package androidx.navigation;

import android.os.Bundle;
import androidx.fragment.app.u0;
import androidx.navigation.q;

@q.a("navigation")
/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class k extends q<j> {

    /* renamed from: a, reason: collision with root package name */
    public final r f1167a;

    public k(r rVar) {
        this.f1167a = rVar;
    }

    @Override // androidx.navigation.q
    public final j a() {
        return new j(this);
    }

    @Override // androidx.navigation.q
    public final i b(i iVar, Bundle bundle, n nVar) {
        String str;
        j jVar = (j) iVar;
        int i4 = jVar.f1163l;
        if (i4 != 0) {
            i g = jVar.g(i4, false);
            if (g != null) {
                return this.f1167a.c(g.c).b(g, g.a(bundle), nVar);
            }
            if (jVar.f1164m == null) {
                jVar.f1164m = Integer.toString(jVar.f1163l);
            }
            throw new IllegalArgumentException(u0.g("navigation destination ", jVar.f1164m, " is not a direct child of this NavGraph"));
        }
        StringBuilder sb = new StringBuilder("no start destination defined via app:startDestination for ");
        int i5 = jVar.f1154e;
        if (i5 != 0) {
            if (jVar.f1155f == null) {
                jVar.f1155f = Integer.toString(i5);
            }
            str = jVar.f1155f;
        } else {
            str = "the root navigation";
        }
        sb.append(str);
        throw new IllegalStateException(sb.toString());
    }

    @Override // androidx.navigation.q
    public final boolean e() {
        return true;
    }
}
