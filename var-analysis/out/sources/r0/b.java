package r0;

import android.view.Menu;
import android.view.MenuItem;
import androidx.navigation.NavController;
import androidx.navigation.i;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.lang.ref.WeakReference;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b implements NavController.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeakReference f3497a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ NavController f3498b;

    public b(WeakReference weakReference, NavController navController) {
        this.f3497a = weakReference;
        this.f3498b = navController;
    }

    @Override // androidx.navigation.NavController.b
    public final void a(i iVar) {
        int i4;
        BottomNavigationView bottomNavigationView = (BottomNavigationView) this.f3497a.get();
        if (bottomNavigationView == null) {
            this.f3498b.f1111l.remove(this);
            return;
        }
        Menu menu = bottomNavigationView.getMenu();
        int size = menu.size();
        for (int i5 = 0; i5 < size; i5++) {
            MenuItem item = menu.getItem(i5);
            int itemId = item.getItemId();
            i iVar2 = iVar;
            do {
                i4 = iVar2.f1154e;
                if (i4 == itemId) {
                    break;
                } else {
                    iVar2 = iVar2.f1153d;
                }
            } while (iVar2 != null);
            if (i4 == itemId) {
                item.setChecked(true);
            }
        }
    }
}
