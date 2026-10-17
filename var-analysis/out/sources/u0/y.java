package u0;

import android.annotation.SuppressLint;
import android.view.View;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class y extends w {

    /* renamed from: f1, reason: collision with root package name */
    public static boolean f3691f1 = true;

    @Override // androidx.navigation.s
    @SuppressLint({"NewApi"})
    public void z(View view, int i4, int i5, int i6, int i7) {
        if (f3691f1) {
            try {
                view.setLeftTopRightBottom(i4, i5, i6, i7);
            } catch (NoSuchMethodError unused) {
                f3691f1 = false;
            }
        }
    }
}
