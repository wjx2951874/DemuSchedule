package o3;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class c extends b {
    @Override // o3.b
    public final int a(byte[] bArr, int i4) {
        int i5;
        if ((bArr[i4] & 255) != 130 || (i5 = bArr[i4 + 1] & 255) < 159 || i5 > 241) {
            return -1;
        }
        return i5 - 159;
    }
}
