package androidx.appcompat.view.menu;

import android.view.MenuItem;
import androidx.appcompat.view.menu.b;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class c implements Runnable {
    public final /* synthetic */ b.d c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MenuItem f177d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f178e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b.c f179f;

    public c(b.c cVar, b.d dVar, h hVar, f fVar) {
        this.f179f = cVar;
        this.c = dVar;
        this.f177d = hVar;
        this.f178e = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b.d dVar = this.c;
        if (dVar != null) {
            b.c cVar = this.f179f;
            b.this.C = true;
            dVar.f176b.c(false);
            b.this.C = false;
        }
        MenuItem menuItem = this.f177d;
        if (menuItem.isEnabled() && menuItem.hasSubMenu()) {
            this.f178e.q(menuItem, null, 4);
        }
    }
}
