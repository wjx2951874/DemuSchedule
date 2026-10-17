package r3;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final m f3519a;

    /* renamed from: b, reason: collision with root package name */
    public int f3520b = 0;
    public int c;

    public b(m mVar) {
        this.f3519a = mVar;
    }

    public final int a(byte b4) {
        int i4 = b4 & 255;
        m mVar = this.f3519a;
        int i5 = (mVar.f3540a.f3537a[i4 >> 3] >> ((i4 & 7) << 2)) & 15;
        int i6 = this.f3520b;
        if (i6 == 0) {
            this.c = mVar.f3542d[i5];
        }
        int i7 = (i6 * mVar.f3541b) + i5;
        int i8 = (mVar.c.f3537a[i7 >> 3] >> ((i7 & 7) << 2)) & 15;
        this.f3520b = i8;
        return i8;
    }
}
