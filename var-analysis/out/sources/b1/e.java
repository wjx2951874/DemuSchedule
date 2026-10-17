package b1;

import e1.a;
import java.util.Comparator;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class e<T> implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Comparator f1571a;

    public e(d dVar) {
        this.f1571a = dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(T t, T t3) {
        int compare = this.f1571a.compare(t, t3);
        return compare != 0 ? compare : v2.e.d(a.C0037a.b(((e1.a) t).f2379f), a.C0037a.b(((e1.a) t3).f2379f));
    }
}
