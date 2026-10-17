package g1;

import android.content.Intent;
import android.net.Uri;
import androidx.activity.ComponentActivity;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class g extends b.a<u2.d, Uri> {

    /* renamed from: a, reason: collision with root package name */
    public final String f2564a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2565b;

    public g(String str, String str2) {
        this.f2564a = str;
        this.f2565b = str2;
    }

    @Override // b.a
    public final Intent a(ComponentActivity componentActivity, Object obj) {
        c3.b.e(componentActivity, "context");
        c3.b.e((u2.d) obj, "input");
        Intent intent = new Intent("android.intent.action.CREATE_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType(this.f2564a);
        intent.putExtra("android.intent.extra.TITLE", this.f2565b);
        return intent;
    }

    @Override // b.a
    public final Object c(Intent intent, int i4) {
        if (i4 == -1 && intent != null) {
            return intent.getData();
        }
        return null;
    }
}
