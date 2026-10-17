package l;

import java.util.HashMap;
import l.b;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a<K, V> extends b<K, V> {
    public final HashMap<K, b.c<K, V>> g = new HashMap<>();

    @Override // l.b
    public final b.c<K, V> a(K k4) {
        return this.g.get(k4);
    }

    @Override // l.b
    public final V b(K k4) {
        V v = (V) super.b(k4);
        this.g.remove(k4);
        return v;
    }

    public final V c(K k4, V v) {
        b.c<K, V> a4 = a(k4);
        if (a4 != null) {
            return a4.f2904d;
        }
        HashMap<K, b.c<K, V>> hashMap = this.g;
        b.c<K, V> cVar = new b.c<>(k4, v);
        this.f2903f++;
        b.c<K, V> cVar2 = this.f2901d;
        if (cVar2 == null) {
            this.c = cVar;
        } else {
            cVar2.f2905e = cVar;
            cVar.f2906f = cVar2;
        }
        this.f2901d = cVar;
        hashMap.put(k4, cVar);
        return null;
    }
}
