package u0;

import android.graphics.Matrix;
import android.view.View;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a0 extends z {
    @Override // u0.z, androidx.navigation.s
    public final void B(View view, int i4) {
        view.setTransitionVisibility(i4);
    }

    @Override // u0.w, androidx.navigation.s
    public final void F(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // u0.w, androidx.navigation.s
    public final void G(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }

    @Override // u0.v
    public final float L(View view) {
        float transitionAlpha;
        transitionAlpha = view.getTransitionAlpha();
        return transitionAlpha;
    }

    @Override // u0.v
    public final void M(View view, float f4) {
        view.setTransitionAlpha(f4);
    }

    @Override // u0.y, androidx.navigation.s
    public final void z(View view, int i4, int i5, int i6, int i7) {
        view.setLeftTopRightBottom(i4, i5, i6, i7);
    }
}
