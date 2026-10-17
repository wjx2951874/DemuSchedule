package w;

import android.app.Activity;
import android.content.pm.PackageManager;
import androidx.activity.ComponentActivity;
import w.c;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a implements Runnable {
    public final /* synthetic */ String[] c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f3838d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3839e;

    public a(int i4, ComponentActivity componentActivity, String[] strArr) {
        this.c = strArr;
        this.f3838d = componentActivity;
        this.f3839e = i4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        String[] strArr = this.c;
        int[] iArr = new int[strArr.length];
        Activity activity = this.f3838d;
        PackageManager packageManager = activity.getPackageManager();
        String packageName = activity.getPackageName();
        int length = strArr.length;
        for (int i4 = 0; i4 < length; i4++) {
            iArr[i4] = packageManager.checkPermission(strArr[i4], packageName);
        }
        ((c.a) activity).onRequestPermissionsResult(this.f3839e, strArr, iArr);
    }
}
