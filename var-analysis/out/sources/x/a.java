package x;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f3868a = new Object();

    public static int a(Context context, int i4) {
        int color;
        if (Build.VERSION.SDK_INT < 23) {
            return context.getResources().getColor(i4);
        }
        color = context.getColor(i4);
        return color;
    }

    public static Drawable b(Context context, int i4) {
        Drawable drawable;
        if (Build.VERSION.SDK_INT < 21) {
            return context.getResources().getDrawable(i4);
        }
        drawable = context.getDrawable(i4);
        return drawable;
    }
}
