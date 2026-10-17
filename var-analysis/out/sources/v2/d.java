package v2;

import androidx.navigation.s;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class d extends s {
    public static final List L(Object[] objArr) {
        List asList = Arrays.asList(objArr);
        c3.b.d(asList, "asList(this)");
        return asList;
    }

    public static String M(Object[] objArr) {
        c3.b.e(objArr, "<this>");
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i4 = 0;
        for (Object obj : objArr) {
            i4++;
            if (i4 > 1) {
                sb.append((CharSequence) ", ");
            }
            e.a(sb, obj, null);
        }
        sb.append((CharSequence) "");
        String sb2 = sb.toString();
        c3.b.d(sb2, "joinTo(StringBuilder(), …ed, transform).toString()");
        return sb2;
    }

    public static final <T> List<T> N(T[] tArr, Comparator<? super T> comparator) {
        c3.b.e(tArr, "<this>");
        if (!(tArr.length == 0)) {
            tArr = (T[]) Arrays.copyOf(tArr, tArr.length);
            c3.b.d(tArr, "copyOf(this, size)");
            if (tArr.length > 1) {
                Arrays.sort(tArr, comparator);
            }
        }
        List<T> asList = Arrays.asList(tArr);
        c3.b.d(asList, "asList(this)");
        return asList;
    }

    public static final List<Byte> O(byte[] bArr) {
        int length = bArr.length;
        if (length == 0) {
            return j.c;
        }
        if (length == 1) {
            List<Byte> singletonList = Collections.singletonList(Byte.valueOf(bArr[0]));
            c3.b.d(singletonList, "singletonList(element)");
            return singletonList;
        }
        ArrayList arrayList = new ArrayList(bArr.length);
        for (byte b4 : bArr) {
            arrayList.add(Byte.valueOf(b4));
        }
        return arrayList;
    }
}
