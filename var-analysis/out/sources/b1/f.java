package b1;

import java.util.Comparator;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class f<T> implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Comparator f1572a;

    public f(c cVar) {
        this.f1572a = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(T t, T t3) {
        int compare = this.f1572a.compare(t, t3);
        return compare != 0 ? compare : v2.e.d((Comparable) ((u2.b) t).f3705d, (Comparable) ((u2.b) t3).f3705d);
    }
}
