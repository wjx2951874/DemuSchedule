package y;

import android.graphics.Typeface;
import y.g;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class e implements Runnable {
    public final /* synthetic */ Typeface c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g.a f3905d;

    public e(g.a aVar, Typeface typeface) {
        this.f3905d = aVar;
        this.c = typeface;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f3905d.d(this.c);
    }
}
