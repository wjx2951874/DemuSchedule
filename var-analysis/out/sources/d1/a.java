package d1;

import androidx.fragment.app.u0;
import i3.c;
import i3.g;
import i3.j;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a {

    /* renamed from: d1.a$a, reason: collision with other inner class name */
    public static final class C0034a {

        /* renamed from: a, reason: collision with root package name */
        public final List<e1.a> f2347a;

        /* renamed from: b, reason: collision with root package name */
        public final String f2348b;
        public final String c;

        public C0034a(List<e1.a> list, String str, String str2) {
            this.f2347a = list;
            this.f2348b = str;
            this.c = str2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0034a)) {
                return false;
            }
            C0034a c0034a = (C0034a) obj;
            return c3.b.a(this.f2347a, c0034a.f2347a) && c3.b.a(this.f2348b, c0034a.f2348b) && c3.b.a(this.c, c0034a.c);
        }

        public final int hashCode() {
            int hashCode = this.f2347a.hashCode() * 31;
            String str = this.f2348b;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.c;
            return hashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public final String toString() {
            return "ImportResult(courses=" + this.f2347a + ", message=" + this.f2348b + ", suggestedSemesterStart=" + this.c + ')';
        }
    }

    public static TimeZone a(String str) {
        u0.i(1, "option");
        int d4 = u0.d(1);
        if ((d4 & 2) != 0) {
            d4 |= 64;
        }
        Pattern compile = Pattern.compile("TZID=([^;:]+)", d4);
        c3.b.d(compile, "compile(pattern, ensureUnicodeCase(option.value))");
        c3.b.e(str, "input");
        Matcher matcher = compile.matcher(str);
        c3.b.d(matcher, "nativePattern.matcher(input)");
        i3.c cVar = !matcher.find(0) ? null : new i3.c(matcher, str);
        if (cVar == null) {
            return null;
        }
        String obj = j.Q((String) ((c.a) cVar.a()).get(1)).toString();
        if (obj.length() == 0) {
            return null;
        }
        return TimeZone.getTimeZone(obj);
    }

    public static String b(Calendar calendar) {
        String format = String.format(Locale.US, "%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(calendar.get(11)), Integer.valueOf(calendar.get(12))}, 2));
        c3.b.d(format, "format(locale, format, *args)");
        return format;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:169:0x052a  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0572  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0801  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0804 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:317:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x04f4  */
    /* JADX WARN: Type inference failed for: r4v29, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v30, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v35, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v63, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.util.Calendar] */
    /* JADX WARN: Type inference failed for: r9v35, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static d1.a.C0034a c(java.io.InputStream r41, java.lang.String r42) {
        /*
            Method dump skipped, instructions count: 2126
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d1.a.c(java.io.InputStream, java.lang.String):d1.a$a");
    }

    public static Calendar d(String str, TimeZone timeZone) {
        String obj = j.Q(str).toString();
        Calendar calendar = Calendar.getInstance();
        c3.b.e(obj, "<this>");
        if (g.w(obj.length() - 1, 0, 1, obj, "Z", true)) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd'T'HHmmss'Z'", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            try {
                Date parse = simpleDateFormat.parse(obj);
                c3.b.c(parse);
                calendar.setTime(parse);
                Calendar calendar2 = Calendar.getInstance();
                calendar2.setTimeInMillis(calendar.getTimeInMillis());
                return calendar2;
            } catch (ParseException unused) {
                return null;
            }
        }
        if (!j.z(obj, "T", false)) {
            return null;
        }
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyyMMdd'T'HHmmss", Locale.US);
        if (timeZone != null) {
            simpleDateFormat2.setTimeZone(timeZone);
        }
        try {
            Date parse2 = simpleDateFormat2.parse(obj);
            c3.b.c(parse2);
            calendar.setTime(parse2);
            return calendar;
        } catch (ParseException unused2) {
            return null;
        }
    }

    public static u2.b e(String str) {
        int D = j.D(str, ':', 0, 6);
        if (D <= 0) {
            return null;
        }
        String substring = str.substring(0, D);
        c3.b.d(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        String substring2 = str.substring(D + 1);
        c3.b.d(substring2, "this as java.lang.String).substring(startIndex)");
        return new u2.b(substring, substring2);
    }

    public static String f(String str) {
        return g.x(g.x(g.x(g.x(str, "\\n", "\n"), "\\,", ","), "\\;", ";"), "\\\\", "\\");
    }

    public static int g(Calendar calendar, Calendar calendar2) {
        int i4;
        Calendar calendar3 = (Calendar) calendar.clone();
        int i5 = calendar3.get(7);
        if (i5 != 1) {
            i4 = 3;
            if (i5 == 3) {
                i4 = 1;
            } else if (i5 == 4) {
                i4 = 2;
            } else if (i5 != 5) {
                i4 = i5 != 6 ? i5 != 7 ? 0 : 5 : 4;
            }
        } else {
            i4 = 6;
        }
        calendar3.add(6, -i4);
        calendar3.set(11, 0);
        calendar3.set(12, 0);
        calendar3.set(13, 0);
        calendar3.set(14, 0);
        Calendar calendar4 = (Calendar) calendar2.clone();
        calendar4.set(11, 0);
        calendar4.set(12, 0);
        calendar4.set(13, 0);
        calendar4.set(14, 0);
        int timeInMillis = (int) ((calendar3.getTimeInMillis() - calendar4.getTimeInMillis()) / 86400000);
        if (timeInMillis < 0) {
            return 0;
        }
        return (timeInMillis / 7) + 1;
    }
}
