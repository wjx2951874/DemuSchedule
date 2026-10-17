package d1;

import java.util.Comparator;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class c<T> implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Comparator f2349a;

    public c(b bVar) {
        this.f2349a = bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(T t, T t3) {
        int compare = this.f2349a.compare(t, t3);
        return compare != 0 ? compare : v2.e.d(((e1.a) t).c, ((e1.a) t3).c);
    }
}
