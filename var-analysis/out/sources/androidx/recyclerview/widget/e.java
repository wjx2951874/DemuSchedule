package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class e implements Runnable {
    public final /* synthetic */ ArrayList c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f1457d;

    public e(k kVar, ArrayList arrayList) {
        this.f1457d = kVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.c;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            k kVar = this.f1457d;
            if (!hasNext) {
                arrayList.clear();
                kVar.f1480l.remove(arrayList);
                return;
            }
            RecyclerView.z zVar = (RecyclerView.z) it.next();
            kVar.getClass();
            View view = zVar.f1381a;
            ViewPropertyAnimator animate = view.animate();
            kVar.o.add(zVar);
            animate.alpha(1.0f).setDuration(kVar.c).setListener(new g(view, animate, kVar, zVar)).start();
        }
    }
}
