package androidx.fragment.app;

import android.view.View;
import java.util.ArrayList;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class m0 implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f958d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f959e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f960f;
    public final /* synthetic */ ArrayList g;

    public m0(int i4, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
        this.c = i4;
        this.f958d = arrayList;
        this.f959e = arrayList2;
        this.f960f = arrayList3;
        this.g = arrayList4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (int i4 = 0; i4 < this.c; i4++) {
            g0.s.v((View) this.f958d.get(i4), (String) this.f959e.get(i4));
            g0.s.v((View) this.f960f.get(i4), (String) this.g.get(i4));
        }
    }
}
