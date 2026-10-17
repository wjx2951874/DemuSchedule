package d0;

import android.graphics.Typeface;
import androidx.navigation.s;
import y.g;
import z.d;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a implements Runnable {
    public final /* synthetic */ s c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Typeface f2314d;

    public a(s sVar, Typeface typeface) {
        this.c = sVar;
        this.f2314d = typeface;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g.a aVar = ((d.a) this.c).f3931c1;
        if (aVar != null) {
            aVar.d(this.f2314d);
        }
    }
}
