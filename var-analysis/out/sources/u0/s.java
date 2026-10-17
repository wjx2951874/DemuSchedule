package u0;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class s {

    /* renamed from: b, reason: collision with root package name */
    public final View f3684b;

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f3683a = new HashMap();
    public final ArrayList<l> c = new ArrayList<>();

    @Deprecated
    public s() {
    }

    public s(View view) {
        this.f3684b = view;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f3684b == sVar.f3684b && this.f3683a.equals(sVar.f3683a);
    }

    public final int hashCode() {
        return this.f3683a.hashCode() + (this.f3684b.hashCode() * 31);
    }

    public final String toString() {
        String a4 = p.g.a(("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f3684b + "\n", "    values:");
        HashMap hashMap = this.f3683a;
        for (String str : hashMap.keySet()) {
            a4 = a4 + "    " + str + ": " + hashMap.get(str) + "\n";
        }
        return a4;
    }
}
