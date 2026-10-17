package r3;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final int[] f3537a;

    public k(int[] iArr) {
        this.f3537a = (int[]) iArr.clone();
    }

    public static int a(int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
        return i4 | (i5 << 4) | (((i7 << 4) | i6) << 8) | (((((i11 << 4) | i10) << 8) | ((i9 << 4) | i8)) << 16);
    }
}
