package i3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class j extends g {
    public static final int A(CharSequence charSequence) {
        c3.b.e(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int B(int i4, CharSequence charSequence, String str, boolean z3) {
        c3.b.e(charSequence, "<this>");
        c3.b.e(str, "string");
        return (z3 || !(charSequence instanceof String)) ? C(charSequence, str, i4, charSequence.length(), z3, false) : ((String) charSequence).indexOf(str, i4);
    }

    /* JADX WARN: Incorrect condition in loop: B:18:0x004a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int C(java.lang.CharSequence r8, java.lang.CharSequence r9, int r10, int r11, boolean r12, boolean r13) {
        /*
            r0 = -1
            r1 = 0
            if (r13 != 0) goto L14
            f3.c r13 = new f3.c
            if (r10 >= 0) goto L9
            r10 = 0
        L9:
            int r1 = r8.length()
            if (r11 <= r1) goto L10
            r11 = r1
        L10:
            r13.<init>(r10, r11)
            goto L23
        L14:
            int r13 = A(r8)
            if (r10 <= r13) goto L1b
            r10 = r13
        L1b:
            if (r11 >= 0) goto L1e
            r11 = 0
        L1e:
            f3.a r13 = new f3.a
            r13.<init>(r10, r11, r0)
        L23:
            boolean r10 = r8 instanceof java.lang.String
            int r11 = r13.c
            int r1 = r13.f2469e
            int r13 = r13.f2468d
            if (r10 == 0) goto L51
            boolean r10 = r9 instanceof java.lang.String
            if (r10 == 0) goto L51
            if (r1 <= 0) goto L35
            if (r11 <= r13) goto L39
        L35:
            if (r1 >= 0) goto L68
            if (r13 > r11) goto L68
        L39:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
            r2 = 0
            r6 = r8
            java.lang.String r6 = (java.lang.String) r6
            int r4 = r9.length()
            r3 = r11
            r7 = r12
            boolean r10 = i3.g.w(r2, r3, r4, r5, r6, r7)
            if (r10 == 0) goto L4d
            return r11
        L4d:
            if (r11 == r13) goto L68
            int r11 = r11 + r1
            goto L39
        L51:
            if (r1 <= 0) goto L55
            if (r11 <= r13) goto L59
        L55:
            if (r1 >= 0) goto L68
            if (r13 > r11) goto L68
        L59:
            int r10 = r9.length()
            boolean r10 = J(r9, r8, r11, r10, r12)
            if (r10 == 0) goto L64
            return r11
        L64:
            if (r11 == r13) goto L68
            int r11 = r11 + r1
            goto L59
        L68:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: i3.j.C(java.lang.CharSequence, java.lang.CharSequence, int, int, boolean, boolean):int");
    }

    public static int D(CharSequence charSequence, char c, int i4, int i5) {
        if ((i5 & 2) != 0) {
            i4 = 0;
        }
        return !(charSequence instanceof String) ? F(i4, charSequence, false, new char[]{c}) : ((String) charSequence).indexOf(c, i4);
    }

    public static /* synthetic */ int E(CharSequence charSequence, String str, int i4, boolean z3, int i5) {
        if ((i5 & 2) != 0) {
            i4 = 0;
        }
        if ((i5 & 4) != 0) {
            z3 = false;
        }
        return B(i4, charSequence, str, z3);
    }

    public static final int F(int i4, CharSequence charSequence, boolean z3, char[] cArr) {
        boolean z4;
        c3.b.e(charSequence, "<this>");
        c3.b.e(cArr, "chars");
        if (!z3 && cArr.length == 1 && (charSequence instanceof String)) {
            int length = cArr.length;
            if (length == 0) {
                throw new NoSuchElementException("Array is empty.");
            }
            if (length != 1) {
                throw new IllegalArgumentException("Array has more than one element.");
            }
            return ((String) charSequence).indexOf(cArr[0], i4);
        }
        if (i4 < 0) {
            i4 = 0;
        }
        int A = A(charSequence);
        if (i4 > A) {
            return -1;
        }
        while (true) {
            char charAt = charSequence.charAt(i4);
            int length2 = cArr.length;
            int i5 = 0;
            while (true) {
                if (i5 >= length2) {
                    z4 = false;
                    break;
                }
                if (v2.e.f(cArr[i5], charAt, z3)) {
                    z4 = true;
                    break;
                }
                i5++;
            }
            if (z4) {
                return i4;
            }
            if (i4 == A) {
                return -1;
            }
            i4++;
        }
    }

    public static int G(CharSequence charSequence, String str, int i4) {
        int A = (i4 & 2) != 0 ? A(charSequence) : 0;
        c3.b.e(charSequence, "<this>");
        c3.b.e(str, "string");
        return !(charSequence instanceof String) ? C(charSequence, str, A, 0, false, true) : ((String) charSequence).lastIndexOf(str, A);
    }

    public static final List H(String str) {
        c3.b.e(str, "<this>");
        return h3.e.t(new h3.i(I(str, new String[]{"\r\n", "\n", "\r"}, false, 0), new i(str)));
    }

    public static b I(CharSequence charSequence, String[] strArr, boolean z3, int i4) {
        L(i4);
        List asList = Arrays.asList(strArr);
        c3.b.d(asList, "asList(this)");
        return new b(charSequence, 0, i4, new h(asList, z3));
    }

    public static final boolean J(CharSequence charSequence, CharSequence charSequence2, int i4, int i5, boolean z3) {
        c3.b.e(charSequence, "<this>");
        c3.b.e(charSequence2, "other");
        if (i4 < 0 || charSequence.length() - i5 < 0 || i4 > charSequence2.length() - i5) {
            return false;
        }
        for (int i6 = 0; i6 < i5; i6++) {
            if (!v2.e.f(charSequence.charAt(0 + i6), charSequence2.charAt(i4 + i6), z3)) {
                return false;
            }
        }
        return true;
    }

    public static final String K(String str, String str2) {
        c3.b.e(str2, "<this>");
        if (!str2.startsWith(str)) {
            return str2;
        }
        String substring = str2.substring(str.length());
        c3.b.d(substring, "this as java.lang.String).substring(startIndex)");
        return substring;
    }

    public static final void L(int i4) {
        if (i4 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i4).toString());
    }

    public static final List M(int i4, CharSequence charSequence, String str, boolean z3) {
        L(i4);
        int i5 = 0;
        int B = B(0, charSequence, str, z3);
        if (B != -1) {
            if (i4 != 1) {
                boolean z4 = i4 > 0;
                int i6 = 10;
                if (z4 && i4 <= 10) {
                    i6 = i4;
                }
                ArrayList arrayList = new ArrayList(i6);
                do {
                    arrayList.add(charSequence.subSequence(i5, B).toString());
                    i5 = str.length() + B;
                    if (z4 && arrayList.size() == i4 - 1) {
                        break;
                    }
                    B = B(i5, charSequence, str, z3);
                } while (B != -1);
                arrayList.add(charSequence.subSequence(i5, charSequence.length()).toString());
                return arrayList;
            }
        }
        List singletonList = Collections.singletonList(charSequence.toString());
        c3.b.d(singletonList, "singletonList(element)");
        return singletonList;
    }

    public static List N(CharSequence charSequence, String[] strArr) {
        c3.b.e(charSequence, "<this>");
        if (strArr.length == 1) {
            String str = strArr[0];
            if (!(str.length() == 0)) {
                return M(0, charSequence, str, false);
            }
        }
        h3.h hVar = new h3.h(I(charSequence, strArr, false, 0));
        ArrayList arrayList = new ArrayList(h3.g.r(hVar, 10));
        Iterator<Object> it = hVar.iterator();
        while (it.hasNext()) {
            arrayList.add(O(charSequence, (f3.c) it.next()));
        }
        return arrayList;
    }

    public static final String O(CharSequence charSequence, f3.c cVar) {
        c3.b.e(charSequence, "<this>");
        c3.b.e(cVar, "range");
        return charSequence.subSequence(Integer.valueOf(cVar.c).intValue(), Integer.valueOf(cVar.f2468d).intValue() + 1).toString();
    }

    public static final String P(String str, String str2, String str3) {
        c3.b.e(str3, "missingDelimiterValue");
        int E = E(str, str2, 0, false, 6);
        if (E == -1) {
            return str3;
        }
        String substring = str.substring(str2.length() + E, str.length());
        c3.b.d(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public static final CharSequence Q(CharSequence charSequence) {
        c3.b.e(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i4 = 0;
        boolean z3 = false;
        while (i4 <= length) {
            char charAt = charSequence.charAt(!z3 ? i4 : length);
            boolean z4 = Character.isWhitespace(charAt) || Character.isSpaceChar(charAt);
            if (z3) {
                if (!z4) {
                    break;
                }
                length--;
            } else if (z4) {
                i4++;
            } else {
                z3 = true;
            }
        }
        return charSequence.subSequence(i4, length + 1);
    }

    public static final boolean z(String str, String str2, boolean z3) {
        c3.b.e(str, "<this>");
        return E(str, str2, 0, z3, 2) >= 0;
    }
}
