package f1;

import com.azuma.syclass.ui.home.HomeFragment;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class n extends c3.c implements b3.c<Integer, e1.a, u2.d> {
    public final /* synthetic */ HomeFragment c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(HomeFragment homeFragment) {
        super(2);
        this.c = homeFragment;
    }

    @Override // b3.c
    public final u2.d b(Integer num, e1.a aVar) {
        num.intValue();
        e1.a aVar2 = aVar;
        c3.b.e(aVar2, "course");
        int i4 = HomeFragment.Z;
        this.c.X(aVar2, false);
        return u2.d.f3706a;
    }
}
