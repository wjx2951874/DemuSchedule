package d0;

import android.util.Base64;
import java.util.List;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final String f2319a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2320b;
    public final String c;

    /* renamed from: d, reason: collision with root package name */
    public final List<List<byte[]>> f2321d;

    /* renamed from: e, reason: collision with root package name */
    public final String f2322e;

    public e(String str, String str2, String str3, List<List<byte[]>> list) {
        this.f2319a = str;
        this.f2320b = str2;
        this.c = str3;
        list.getClass();
        this.f2321d = list;
        this.f2322e = str + "-" + str2 + "-" + str3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f2319a + ", mProviderPackage: " + this.f2320b + ", mQuery: " + this.c + ", mCertificates:");
        int i4 = 0;
        while (true) {
            List<List<byte[]>> list = this.f2321d;
            if (i4 >= list.size()) {
                sb.append("}mCertificatesArray: 0");
                return sb.toString();
            }
            sb.append(" [");
            List<byte[]> list2 = list.get(i4);
            for (int i5 = 0; i5 < list2.size(); i5++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString(list2.get(i5), 0));
                sb.append("\"");
            }
            sb.append(" ]");
            i4++;
        }
    }
}
