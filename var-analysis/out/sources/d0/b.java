package d0;

import androidx.navigation.s;
import y.g;
import z.d;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b implements Runnable {
    public final /* synthetic */ s c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2315d;

    public b(s sVar, int i4) {
        this.c = sVar;
        this.f2315d = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g.a aVar = ((d.a) this.c).f3931c1;
        if (aVar != null) {
            aVar.c(this.f2315d);
        }
    }
}
