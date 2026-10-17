package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.k;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class c implements Runnable {
    public final /* synthetic */ ArrayList c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f1450d;

    public c(k kVar, ArrayList arrayList) {
        this.f1450d = kVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.c;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            k kVar = this.f1450d;
            if (!hasNext) {
                arrayList.clear();
                kVar.f1481m.remove(arrayList);
                return;
            }
            k.b bVar = (k.b) it.next();
            RecyclerView.z zVar = bVar.f1491a;
            kVar.getClass();
            View view = zVar.f1381a;
            int i4 = bVar.f1493d - bVar.f1492b;
            int i5 = bVar.f1494e - bVar.c;
            if (i4 != 0) {
                view.animate().translationX(0.0f);
            }
            if (i5 != 0) {
                view.animate().translationY(0.0f);
            }
            ViewPropertyAnimator animate = view.animate();
            kVar.f1483p.add(zVar);
            animate.setDuration(kVar.f1314e).setListener(new h(kVar, zVar, i4, view, i5, animate)).start();
        }
    }
}
