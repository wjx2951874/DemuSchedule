package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.k;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class d implements Runnable {
    public final /* synthetic */ ArrayList c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f1456d;

    public d(k kVar, ArrayList arrayList) {
        this.f1456d = kVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.c;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            k kVar = this.f1456d;
            if (!hasNext) {
                arrayList.clear();
                kVar.f1482n.remove(arrayList);
                return;
            }
            k.a aVar = (k.a) it.next();
            kVar.getClass();
            RecyclerView.z zVar = aVar.f1486a;
            View view = zVar == null ? null : zVar.f1381a;
            RecyclerView.z zVar2 = aVar.f1487b;
            View view2 = zVar2 != null ? zVar2.f1381a : null;
            ArrayList<RecyclerView.z> arrayList2 = kVar.f1485r;
            long j4 = kVar.f1315f;
            if (view != null) {
                ViewPropertyAnimator duration = view.animate().setDuration(j4);
                arrayList2.add(aVar.f1486a);
                duration.translationX(aVar.f1489e - aVar.c);
                duration.translationY(aVar.f1490f - aVar.f1488d);
                duration.alpha(0.0f).setListener(new i(kVar, aVar, duration, view)).start();
            }
            if (view2 != null) {
                ViewPropertyAnimator animate = view2.animate();
                arrayList2.add(aVar.f1487b);
                animate.translationX(0.0f).translationY(0.0f).setDuration(j4).alpha(1.0f).setListener(new j(kVar, aVar, animate, view2)).start();
            }
        }
    }
}
