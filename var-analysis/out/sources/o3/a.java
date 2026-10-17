package o3;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a extends b {
    @Override // o3.b
    public final int a(byte[] bArr, int i4) {
        int i5;
        if ((bArr[i4] & 255) != 164 || (i5 = bArr[i4 + 1] & 255) < 161 || i5 > 243) {
            return -1;
        }
        return i5 - 161;
    }
}
