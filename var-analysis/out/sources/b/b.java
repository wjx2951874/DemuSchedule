package b;

import android.annotation.TargetApi;
import android.content.Intent;
import android.net.Uri;
import androidx.activity.ComponentActivity;
import b.a;

@TargetApi(19)
/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b extends a<String[], Uri> {
    @Override // b.a
    public final Intent a(ComponentActivity componentActivity, Object obj) {
        return new Intent("android.intent.action.OPEN_DOCUMENT").putExtra("android.intent.extra.MIME_TYPES", (String[]) obj).setType("*/*");
    }

    @Override // b.a
    public final /* bridge */ /* synthetic */ a.C0015a b(ComponentActivity componentActivity, Object obj) {
        return null;
    }

    @Override // b.a
    public final Object c(Intent intent, int i4) {
        if (intent == null || i4 != -1) {
            return null;
        }
        return intent.getData();
    }
}
