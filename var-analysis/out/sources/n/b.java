package n;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import n.g;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b<K, V> extends h<K, V> implements Map<K, V> {

    /* renamed from: j, reason: collision with root package name */
    public a f3042j;

    public b() {
    }

    public b(b bVar) {
        if (bVar != null) {
            int i4 = bVar.f3071e;
            b(this.f3071e + i4);
            if (this.f3071e != 0) {
                for (int i5 = 0; i5 < i4; i5++) {
                    put(bVar.h(i5), bVar.j(i5));
                }
            } else if (i4 > 0) {
                System.arraycopy(bVar.c, 0, this.c, 0, i4);
                System.arraycopy(bVar.f3070d, 0, this.f3070d, 0, i4 << 1);
                this.f3071e = i4;
            }
        }
    }

    @Override // java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        if (this.f3042j == null) {
            this.f3042j = new a(this);
        }
        a aVar = this.f3042j;
        if (aVar.f3059a == null) {
            aVar.f3059a = new g.b();
        }
        return aVar.f3059a;
    }

    @Override // java.util.Map
    public final Set<K> keySet() {
        if (this.f3042j == null) {
            this.f3042j = new a(this);
        }
        a aVar = this.f3042j;
        if (aVar.f3060b == null) {
            aVar.f3060b = new g.c();
        }
        return aVar.f3060b;
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends K, ? extends V> map) {
        b(map.size() + this.f3071e);
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection<V> values() {
        if (this.f3042j == null) {
            this.f3042j = new a(this);
        }
        a aVar = this.f3042j;
        if (aVar.c == null) {
            aVar.c = new g.e();
        }
        return aVar.c;
    }
}
