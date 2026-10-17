package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    public final RecyclerView.l f1546a;

    /* renamed from: b, reason: collision with root package name */
    public int f1547b = Integer.MIN_VALUE;
    public final Rect c = new Rect();

    public s(RecyclerView.l lVar) {
        this.f1546a = lVar;
    }

    public static s a(RecyclerView.l lVar, int i4) {
        if (i4 == 0) {
            return new q(lVar);
        }
        if (i4 == 1) {
            return new r(lVar);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public abstract int b(View view);

    public abstract int c(View view);

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f();

    public abstract int g();

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public abstract int m(View view);

    public abstract int n(View view);

    public abstract void o(int i4);
}
