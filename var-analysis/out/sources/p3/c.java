package p3;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class c extends g {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f3296f;

    @Override // p3.b
    public final int b(byte[] bArr, int i4) {
        int i5;
        switch (this.f3296f) {
            case 0:
                if ((bArr[i4] & 255) < 161) {
                    return -1;
                }
                return (((r0 - 161) * 94) + (bArr[i4 + 1] & 255)) - 161;
            default:
                int i6 = bArr[i4] & 255;
                if (i6 >= 129 && i6 <= 159) {
                    i5 = i6 - 129;
                } else {
                    if (i6 < 224 || i6 > 239) {
                        return -1;
                    }
                    i5 = (i6 - 224) + 31;
                }
                int i7 = bArr[i4 + 1] & 255;
                int i8 = (i7 - 64) + (i5 * 188);
                if (i7 >= 128) {
                    i8--;
                }
                return i8;
        }
    }
}
