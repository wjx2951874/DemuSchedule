package u0;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class z extends y {

    /* renamed from: g1, reason: collision with root package name */
    public static boolean f3692g1 = true;

    @Override // androidx.navigation.s
    @SuppressLint({"NewApi"})
    public void B(View view, int i4) {
        if (Build.VERSION.SDK_INT == 28) {
            super.B(view, i4);
        } else if (f3692g1) {
            try {
                view.setTransitionVisibility(i4);
            } catch (NoSuchMethodError unused) {
                f3692g1 = false;
            }
        }
    }
}
