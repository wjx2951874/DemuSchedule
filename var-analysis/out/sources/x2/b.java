package x2;

import x2.f;
import x2.f.a;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public abstract class b<B extends f.a, E extends B> implements f.b<E> {
    public final b3.b<f.a, E> c;

    /* renamed from: d, reason: collision with root package name */
    public final f.b<?> f3889d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [x2.f$b<?>] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r3v0, types: [b3.b<? super x2.f$a, ? extends E extends B>, b3.b<x2.f$a, E extends B>] */
    public b(f.b<B> bVar, b3.b<? super f.a, ? extends E> bVar2) {
        c3.b.e(bVar, "baseKey");
        this.c = bVar2;
        this.f3889d = bVar instanceof b ? (f.b<B>) ((b) bVar).f3889d : bVar;
    }
}
