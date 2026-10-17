package p;

import android.util.SparseArray;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import java.util.ArrayList;
import java.util.HashSet;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final Object f3256a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f3257b;
    public final Object c;

    /* renamed from: d, reason: collision with root package name */
    public Object f3258d;

    public c(int i4) {
        if (i4 == 1) {
            this.f3256a = new e(10, 1);
            this.f3257b = new n.h();
            this.c = new ArrayList();
            this.f3258d = new HashSet();
            return;
        }
        if (i4 != 2) {
            this.f3256a = new e(256, 0);
            this.f3257b = new e(256, 0);
            this.c = new e(256, 0);
            this.f3258d = new h[32];
            return;
        }
        this.f3256a = new n.b();
        this.f3257b = new SparseArray();
        this.c = new n.e();
        this.f3258d = new n.b();
    }

    public /* synthetic */ c(LinearLayoutCompat linearLayoutCompat, Button button, Button button2, TextView textView) {
        this.f3256a = linearLayoutCompat;
        this.f3257b = button;
        this.c = button2;
        this.f3258d = textView;
    }

    public final void a(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) ((n.h) this.f3257b).getOrDefault(obj, null);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i4 = 0; i4 < size; i4++) {
                a(arrayList2.get(i4), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }
}
