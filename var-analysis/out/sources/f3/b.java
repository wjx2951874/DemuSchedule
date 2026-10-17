package f3;

import java.util.NoSuchElementException;
import v2.m;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b extends m {
    public final int c;

    /* renamed from: d, reason: collision with root package name */
    public final int f2470d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f2471e;

    /* renamed from: f, reason: collision with root package name */
    public int f2472f;

    public b(int i4, int i5, int i6) {
        this.c = i6;
        this.f2470d = i5;
        boolean z3 = true;
        if (i6 <= 0 ? i4 < i5 : i4 > i5) {
            z3 = false;
        }
        this.f2471e = z3;
        this.f2472f = z3 ? i4 : i5;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f2471e;
    }

    @Override // v2.m
    public final int nextInt() {
        int i4 = this.f2472f;
        if (i4 != this.f2470d) {
            this.f2472f = this.c + i4;
        } else {
            if (!this.f2471e) {
                throw new NoSuchElementException();
            }
            this.f2471e = false;
        }
        return i4;
    }
}
