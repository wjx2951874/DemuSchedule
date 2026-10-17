package androidx.appcompat.widget;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class s0 {

    /* renamed from: a, reason: collision with root package name */
    public int f591a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int f592b = 0;
    public int c = Integer.MIN_VALUE;

    /* renamed from: d, reason: collision with root package name */
    public int f593d = Integer.MIN_VALUE;

    /* renamed from: e, reason: collision with root package name */
    public int f594e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f595f = 0;
    public boolean g = false;

    /* renamed from: h, reason: collision with root package name */
    public boolean f596h = false;

    public final void a(int i4, int i5) {
        this.c = i4;
        this.f593d = i5;
        this.f596h = true;
        if (this.g) {
            if (i5 != Integer.MIN_VALUE) {
                this.f591a = i5;
            }
            if (i4 != Integer.MIN_VALUE) {
                this.f592b = i4;
                return;
            }
            return;
        }
        if (i4 != Integer.MIN_VALUE) {
            this.f591a = i4;
        }
        if (i5 != Integer.MIN_VALUE) {
            this.f592b = i5;
        }
    }
}
