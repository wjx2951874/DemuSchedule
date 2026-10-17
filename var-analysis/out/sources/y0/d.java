package y0;

import android.util.Base64;
import java.util.List;
import javax.crypto.Cipher;
import v2.h;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class d extends c3.c implements b3.b<List<? extends Byte>, CharSequence> {
    public final /* synthetic */ Cipher c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Cipher cipher) {
        super(1);
        this.c = cipher;
    }

    @Override // b3.b
    public final CharSequence c(List<? extends Byte> list) {
        List<? extends Byte> list2 = list;
        c3.b.e(list2, "chunk");
        String encodeToString = Base64.encodeToString(this.c.doFinal(h.y(list2)), 2);
        c3.b.d(encodeToString, "encodeToString(cipher.do…Array()), Base64.NO_WRAP)");
        return encodeToString;
    }
}
