package n2;

import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import n2.l;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class k extends l.f {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f3152b;
    public final /* synthetic */ Matrix c;

    public k(ArrayList arrayList, Matrix matrix) {
        this.f3152b = arrayList;
        this.c = matrix;
    }

    @Override // n2.l.f
    public final void a(Matrix matrix, m2.a aVar, int i4, Canvas canvas) {
        Iterator it = this.f3152b.iterator();
        while (it.hasNext()) {
            ((l.f) it.next()).a(this.c, aVar, i4, canvas);
        }
    }
}
