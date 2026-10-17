package b;

import android.content.Intent;
import android.net.Uri;
import androidx.activity.ComponentActivity;
import b.a;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class f extends a<Uri, Boolean> {
    @Override // b.a
    public final Intent a(ComponentActivity componentActivity, Object obj) {
        return new Intent("android.media.action.IMAGE_CAPTURE").putExtra("output", (Uri) obj);
    }

    @Override // b.a
    public final /* bridge */ /* synthetic */ a.C0015a b(ComponentActivity componentActivity, Object obj) {
        return null;
    }

    @Override // b.a
    public final Object c(Intent intent, int i4) {
        return Boolean.valueOf(i4 == -1);
    }
}
