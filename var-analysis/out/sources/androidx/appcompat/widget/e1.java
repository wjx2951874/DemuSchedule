package androidx.appcompat.widget;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class e1 {
    public static void a(CharSequence charSequence, View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            view.setTooltipText(charSequence);
            return;
        }
        f1 f1Var = f1.f490l;
        if (f1Var != null && f1Var.c == view) {
            f1.b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new f1(charSequence, view);
            return;
        }
        f1 f1Var2 = f1.f491m;
        if (f1Var2 != null && f1Var2.c == view) {
            f1Var2.a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }
}
