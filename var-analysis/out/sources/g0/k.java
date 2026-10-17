package g0;

import android.view.View;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public interface k {
    boolean onNestedFling(View view, float f4, float f5, boolean z3);

    boolean onNestedPreFling(View view, float f4, float f5);

    void onNestedPreScroll(View view, int i4, int i5, int[] iArr);

    void onNestedScroll(View view, int i4, int i5, int i6, int i7);

    void onNestedScrollAccepted(View view, View view2, int i4);

    boolean onStartNestedScroll(View view, View view2, int i4);

    void onStopNestedScroll(View view);
}
