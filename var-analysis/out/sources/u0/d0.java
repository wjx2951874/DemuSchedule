package u0;

import android.view.View;
import android.view.WindowId;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class d0 implements e0 {

    /* renamed from: a, reason: collision with root package name */
    public final WindowId f3633a;

    public d0(View view) {
        this.f3633a = view.getWindowId();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof d0) && ((d0) obj).f3633a.equals(this.f3633a);
    }

    public final int hashCode() {
        return this.f3633a.hashCode();
    }
}
