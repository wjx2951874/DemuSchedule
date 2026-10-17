package u1;

import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b extends FloatingActionButton.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3694a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BottomAppBar f3695b;

    public class a extends FloatingActionButton.a {
        public a() {
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.a
        public final void b() {
            BottomAppBar bottomAppBar = b.this.f3695b;
            int i4 = BottomAppBar.W;
            bottomAppBar.getClass();
        }
    }

    public b(BottomAppBar bottomAppBar, int i4) {
        this.f3695b = bottomAppBar;
        this.f3694a = i4;
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.a
    public final void a(FloatingActionButton floatingActionButton) {
        floatingActionButton.setTranslationX(this.f3695b.t(this.f3694a));
        floatingActionButton.k(new a(), true);
    }
}
