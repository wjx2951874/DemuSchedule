package i3;

import java.util.Collection;
import java.util.Iterator;
import v2.m;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class g extends f {
    public static final boolean v(String str) {
        boolean z3;
        c3.b.e(str, "<this>");
        if (str.length() == 0) {
            return true;
        }
        Iterable cVar = new f3.c(0, str.length() - 1);
        if (!(cVar instanceof Collection) || !((Collection) cVar).isEmpty()) {
            Iterator<Integer> it = cVar.iterator();
            while (((f3.b) it).f2471e) {
                char charAt = str.charAt(((m) it).nextInt());
                if (!(Character.isWhitespace(charAt) || Character.isSpaceChar(charAt))) {
                    z3 = false;
                    break;
                }
            }
        }
        z3 = true;
        return z3;
    }

    public static final boolean w(int i4, int i5, int i6, String str, String str2, boolean z3) {
        c3.b.e(str, "<this>");
        c3.b.e(str2, "other");
        return !z3 ? str.regionMatches(i4, str2, i5, i6) : str.regionMatches(z3, i4, str2, i5, i6);
    }

    public static String x(String str, String str2, String str3) {
        c3.b.e(str, "<this>");
        int B = j.B(0, str, str2, false);
        if (B < 0) {
            return str;
        }
        int length = str2.length();
        int i4 = length >= 1 ? length : 1;
        int length2 = str3.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        int i5 = 0;
        do {
            sb.append((CharSequence) str, i5, B);
            sb.append(str3);
            i5 = B + length;
            if (B >= str.length()) {
                break;
            }
            B = j.B(B + i4, str, str2, false);
        } while (B > 0);
        sb.append((CharSequence) str, i5, str.length());
        String sb2 = sb.toString();
        c3.b.d(sb2, "stringBuilder.append(this, i, length).toString()");
        return sb2;
    }

    public static boolean y(String str, String str2) {
        c3.b.e(str, "<this>");
        return str.startsWith(str2);
    }
}
