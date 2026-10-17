package j0;

import android.content.res.ColorStateList;
import android.os.Build;
import android.widget.CompoundButton;
import java.lang.reflect.Field;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static Field f2802a;

    /* renamed from: b, reason: collision with root package name */
    public static boolean f2803b;

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(CompoundButton compoundButton, ColorStateList colorStateList) {
        if (Build.VERSION.SDK_INT >= 21) {
            compoundButton.setButtonTintList(colorStateList);
        } else if (compoundButton instanceof i) {
            ((i) compoundButton).setSupportButtonTintList(colorStateList);
        }
    }
}
