package x2;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public interface f {

    public interface a extends f {
        @Override // x2.f
        <E extends a> E get(b<E> bVar);

        b<?> getKey();
    }

    public interface b<E extends a> {
    }

    <R> R fold(R r4, b3.c<? super R, ? super a, ? extends R> cVar);

    <E extends a> E get(b<E> bVar);

    f minusKey(b<?> bVar);
}
