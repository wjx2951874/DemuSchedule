package i3;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class k extends j {
    public static final String R(int i4, String str) {
        c3.b.e(str, "<this>");
        if (!(i4 >= 0)) {
            throw new IllegalArgumentException(("Requested character count " + i4 + " is less than zero.").toString());
        }
        int length = str.length();
        if (i4 > length) {
            i4 = length;
        }
        String substring = str.substring(0, i4);
        c3.b.d(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }
}
