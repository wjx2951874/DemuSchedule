package d0;

import java.util.Comparator;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final a f2318a = new a();

    public class a implements Comparator<byte[]> {
        @Override // java.util.Comparator
        public final int compare(byte[] bArr, byte[] bArr2) {
            byte[] bArr3 = bArr;
            byte[] bArr4 = bArr2;
            if (bArr3.length != bArr4.length) {
                return bArr3.length - bArr4.length;
            }
            for (int i4 = 0; i4 < bArr3.length; i4++) {
                byte b4 = bArr3[i4];
                byte b5 = bArr4[i4];
                if (b4 != b5) {
                    return b4 - b5;
                }
            }
            return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x008f A[LOOP:1: B:14:0x004c->B:28:0x008f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0093 A[EDGE_INSN: B:29:0x0093->B:30:0x0093 BREAK  A[LOOP:1: B:14:0x004c->B:28:0x008f], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static d0.k a(android.content.Context r20, d0.e r21) {
        /*
            Method dump skipped, instructions count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d0.d.a(android.content.Context, d0.e):d0.k");
    }
}
