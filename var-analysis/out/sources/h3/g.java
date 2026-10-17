package h3;

import java.util.Collection;
import java.util.LinkedHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class g extends v2.e {
    public static final int r(Iterable iterable, int i4) {
        c3.b.e(iterable, "<this>");
        return iterable instanceof Collection ? ((Collection) iterable).size() : i4;
    }

    public static final LinkedHashMap s(u2.b... bVarArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(v2.e.j(bVarArr.length));
        for (u2.b bVar : bVarArr) {
            linkedHashMap.put(bVar.c, bVar.f3705d);
        }
        return linkedHashMap;
    }
}
