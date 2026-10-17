package u0;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.view.View;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class w extends v {

    /* renamed from: d1, reason: collision with root package name */
    public static boolean f3689d1 = true;

    /* renamed from: e1, reason: collision with root package name */
    public static boolean f3690e1 = true;

    @Override // androidx.navigation.s
    @SuppressLint({"NewApi"})
    public void F(View view, Matrix matrix) {
        if (f3689d1) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                f3689d1 = false;
            }
        }
    }

    @Override // androidx.navigation.s
    @SuppressLint({"NewApi"})
    public void G(View view, Matrix matrix) {
        if (f3690e1) {
            try {
                view.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                f3690e1 = false;
            }
        }
    }
}
