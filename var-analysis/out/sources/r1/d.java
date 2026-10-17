package r1;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class d<V extends View> extends CoordinatorLayout.c<V> {

    /* renamed from: a, reason: collision with root package name */
    public e f3510a;

    /* renamed from: b, reason: collision with root package name */
    public int f3511b;

    public d() {
        this.f3511b = 0;
    }

    public d(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3511b = 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean h(CoordinatorLayout coordinatorLayout, V v, int i4) {
        t(coordinatorLayout, v, i4);
        if (this.f3510a == null) {
            this.f3510a = new e(v);
        }
        e eVar = this.f3510a;
        View view = eVar.f3512a;
        eVar.f3513b = view.getTop();
        eVar.c = view.getLeft();
        this.f3510a.a();
        int i5 = this.f3511b;
        if (i5 == 0) {
            return true;
        }
        e eVar2 = this.f3510a;
        if (eVar2.f3514d != i5) {
            eVar2.f3514d = i5;
            eVar2.a();
        }
        this.f3511b = 0;
        return true;
    }

    public final int s() {
        e eVar = this.f3510a;
        if (eVar != null) {
            return eVar.f3514d;
        }
        return 0;
    }

    public void t(CoordinatorLayout coordinatorLayout, V v, int i4) {
        coordinatorLayout.q(v, i4);
    }
}
