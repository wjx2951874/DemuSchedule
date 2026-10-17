package l3;

import java.lang.Comparable;
import l3.f;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class e<T extends f & Comparable<? super T>> {
    private volatile int _size;

    public final boolean a() {
        return this._size == 0;
    }

    public final T b() {
        synchronized (this) {
        }
        return null;
    }

    public final T c(int i4) {
        c3.b.c(null);
        this._size--;
        if (i4 < this._size) {
            e(i4, this._size);
            int i5 = (i4 - 1) / 2;
            if (i4 > 0) {
                throw null;
            }
            int i6 = (i4 * 2) + 1;
            if (i6 < this._size) {
                c3.b.c(null);
                if (i6 + 1 < this._size) {
                    throw null;
                }
                throw null;
            }
        }
        throw null;
    }

    public final void d(int i4) {
        if (i4 <= 0) {
            return;
        }
        c3.b.c(null);
        int i5 = (i4 - 1) / 2;
        throw null;
    }

    public final void e(int i4, int i5) {
        c3.b.c(null);
        throw null;
    }
}
