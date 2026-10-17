package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.k;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public abstract class z extends RecyclerView.i {
    public final boolean g = true;

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public final boolean a(RecyclerView.z zVar, RecyclerView.z zVar2, RecyclerView.i.c cVar, RecyclerView.i.c cVar2) {
        int i4;
        int i5;
        int i6 = cVar.f1316a;
        int i7 = cVar.f1317b;
        if (zVar2.o()) {
            int i8 = cVar.f1316a;
            i5 = cVar.f1317b;
            i4 = i8;
        } else {
            i4 = cVar2.f1316a;
            i5 = cVar2.f1317b;
        }
        k kVar = (k) this;
        if (zVar == zVar2) {
            return kVar.g(zVar, i6, i7, i4, i5);
        }
        View view = zVar.f1381a;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        kVar.l(zVar);
        view.setTranslationX(translationX);
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        kVar.l(zVar2);
        float f4 = -((int) ((i4 - i6) - translationX));
        View view2 = zVar2.f1381a;
        view2.setTranslationX(f4);
        view2.setTranslationY(-((int) ((i5 - i7) - translationY)));
        view2.setAlpha(0.0f);
        kVar.f1479k.add(new k.a(zVar, zVar2, i6, i7, i4, i5));
        return true;
    }

    public abstract boolean g(RecyclerView.z zVar, int i4, int i5, int i6, int i7);
}
