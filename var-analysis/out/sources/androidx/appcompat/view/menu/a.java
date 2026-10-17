package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import androidx.appcompat.view.menu.j;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public abstract class a implements j {
    public final Context c;

    /* renamed from: d, reason: collision with root package name */
    public Context f149d;

    /* renamed from: e, reason: collision with root package name */
    public f f150e;

    /* renamed from: f, reason: collision with root package name */
    public final LayoutInflater f151f;
    public j.a g;

    /* renamed from: h, reason: collision with root package name */
    public final int f152h = 2131427331;

    /* renamed from: i, reason: collision with root package name */
    public final int f153i = 2131427330;

    /* renamed from: j, reason: collision with root package name */
    public k f154j;

    /* renamed from: k, reason: collision with root package name */
    public int f155k;

    public a(Context context) {
        this.c = context;
        this.f151f = LayoutInflater.from(context);
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean c(h hVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public final int getId() {
        return this.f155k;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void i(j.a aVar) {
        this.g = aVar;
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean j(h hVar) {
        return false;
    }
}
