package g0;

import android.view.View;
import java.lang.ref.WeakReference;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference<View> f2547a;

    public z(View view) {
        this.f2547a = new WeakReference<>(view);
    }

    public final void a(float f4) {
        View view = this.f2547a.get();
        if (view != null) {
            view.animate().alpha(f4);
        }
    }

    public final void b() {
        View view = this.f2547a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public final void c(long j4) {
        View view = this.f2547a.get();
        if (view != null) {
            view.animate().setDuration(j4);
        }
    }

    public final void d(a0 a0Var) {
        View view = this.f2547a.get();
        if (view != null) {
            if (a0Var != null) {
                view.animate().setListener(new x(a0Var, view));
            } else {
                view.animate().setListener(null);
            }
        }
    }

    public final void e(float f4) {
        View view = this.f2547a.get();
        if (view != null) {
            view.animate().translationY(f4);
        }
    }
}
