package v1;

import android.content.Context;
import android.view.SubMenu;
import androidx.appcompat.view.menu.h;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class c extends androidx.appcompat.view.menu.f {
    public c(Context context) {
        super(context);
    }

    @Override // androidx.appcompat.view.menu.f
    public final h a(int i4, int i5, int i6, CharSequence charSequence) {
        if (size() + 1 > 5) {
            throw new IllegalArgumentException("Maximum number of items supported by BottomNavigationView is 5. Limit can be checked with BottomNavigationView#getMaxItemCount()");
        }
        w();
        h a4 = super.a(i4, i5, i6, charSequence);
        a4.f229x = (a4.f229x & (-5)) | 4;
        v();
        return a4;
    }

    @Override // androidx.appcompat.view.menu.f, android.view.Menu
    public final SubMenu addSubMenu(int i4, int i5, int i6, CharSequence charSequence) {
        throw new UnsupportedOperationException("BottomNavigationView does not support submenus");
    }
}
