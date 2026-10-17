package l1;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public static final h f2925a = new h();

    /* renamed from: b, reason: collision with root package name */
    public static final SimpleDateFormat f2926b = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final String f2927a;

        /* renamed from: b, reason: collision with root package name */
        public final String f2928b;
        public final int c;

        /* renamed from: d, reason: collision with root package name */
        public final String f2929d;

        public a(int i4, String str, String str2, String str3) {
            c3.b.e(str, "refDate");
            c3.b.e(str2, "refType");
            c3.b.e(str3, "semesterStart");
            this.f2927a = str;
            this.f2928b = str2;
            this.c = i4;
            this.f2929d = str3;
        }

        public static a a(a aVar, String str) {
            String str2 = aVar.f2927a;
            c3.b.e(str2, "refDate");
            String str3 = aVar.f2928b;
            c3.b.e(str3, "refType");
            return new a(aVar.c, str2, str3, str);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return c3.b.a(this.f2927a, aVar.f2927a) && c3.b.a(this.f2928b, aVar.f2928b) && this.c == aVar.c && c3.b.a(this.f2929d, aVar.f2929d);
        }

        public final int hashCode() {
            return this.f2929d.hashCode() + ((((this.f2928b.hashCode() + (this.f2927a.hashCode() * 31)) * 31) + this.c) * 31);
        }

        public final String toString() {
            return "AbWeekTag(refDate=" + this.f2927a + ", refType=" + this.f2928b + ", refDay=" + this.c + ", semesterStart=" + this.f2929d + ')';
        }
    }

    public static void a(Context context, JSONObject jSONObject) {
        String optString = jSONObject.optString("refDate", "");
        if (optString == null) {
            optString = "";
        }
        String optString2 = jSONObject.optString("refType", "");
        if (optString2 == null) {
            optString2 = "";
        }
        int optInt = jSONObject.optInt("refDay", 0);
        String optString3 = jSONObject.optString("semesterStart", "");
        if (optString3 == null) {
            optString3 = "";
        }
        a g = g(new a(optInt, optString, optString2, optString3));
        if (g == null) {
            return;
        }
        i(context, g);
        n(context, g);
        String optString4 = jSONObject.optString("semesterStart", "");
        if (optString4 == null) {
            optString4 = "";
        }
        if (!i3.g.v(optString4)) {
            Pattern compile = Pattern.compile("^\\d{4}-\\d{2}-\\d{2}$");
            c3.b.d(compile, "compile(pattern)");
            if (compile.matcher(optString4).matches()) {
                context.getSharedPreferences("ab_week_prefs", 0).edit().putString("semester_start", optString4).apply();
            }
        }
        String optString5 = jSONObject.optString("weekMode", "");
        String str = optString5 != null ? optString5 : "";
        if (!i3.g.v(str)) {
            l(context, str);
        }
    }

    public static Integer b(Context context) {
        c3.b.e(context, "context");
        String e4 = e(context);
        if (e4 == null) {
            return null;
        }
        try {
            Date parse = f2926b.parse(e4);
            if (parse == null) {
                return null;
            }
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(parse);
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.set(11, 0);
            calendar2.set(12, 0);
            calendar2.set(13, 0);
            calendar2.set(14, 0);
            Calendar calendar3 = (Calendar) calendar.clone();
            calendar3.add(6, -(m(calendar) - 1));
            Calendar calendar4 = (Calendar) calendar2.clone();
            calendar4.add(6, -(m(calendar2) - 1));
            int timeInMillis = (int) ((calendar4.getTimeInMillis() - calendar3.getTimeInMillis()) / 86400000);
            if (timeInMillis < 0) {
                return null;
            }
            return Integer.valueOf((timeInMillis / 7) + 1);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String c(Context context) {
        c3.b.e(context, "context");
        a h4 = h(context);
        if (h4 == null) {
            return null;
        }
        String str = h4.f2927a;
        try {
            Calendar calendar = Calendar.getInstance();
            Date parse = f2926b.parse(str);
            if (parse == null) {
                return null;
            }
            calendar.setTime(parse);
            boolean z3 = false;
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.set(11, 0);
            calendar2.set(12, 0);
            calendar2.set(13, 0);
            calendar2.set(14, 0);
            Calendar calendar3 = (Calendar) calendar.clone();
            f2925a.getClass();
            int i4 = h4.c;
            if (1 <= i4 && i4 < 8) {
                z3 = true;
            }
            if (!z3) {
                i4 = 1;
            }
            calendar3.add(6, -(i4 - 1));
            Calendar calendar4 = (Calendar) calendar2.clone();
            calendar4.add(6, -(m(calendar2) - 1));
            int timeInMillis = ((((int) ((calendar4.getTimeInMillis() - calendar3.getTimeInMillis()) / 604800000)) % 2) + 2) % 2;
            String str2 = h4.f2928b;
            if (timeInMillis != 0) {
                if (!c3.b.a(str2, "a")) {
                    return "a";
                }
                str2 = "b";
            }
            return str2;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String d(Context context) {
        c3.b.e(context, "context");
        String f4 = f(context);
        Integer b4 = b(context);
        if (!c3.b.a(f4, "ab")) {
            if (!c3.b.a(f4, "multi")) {
                return "当前: 未设置";
            }
            if (b4 == null) {
                return "当前: 未设置学期起始日";
            }
            return "当前: 第" + b4 + (char) 21608;
        }
        String c = c(context);
        String str = c3.b.a(c, "a") ? "A周" : c3.b.a(c, "b") ? "B周" : null;
        ArrayList arrayList = new ArrayList();
        if (b4 != null) {
            arrayList.add("第" + b4 + (char) 21608);
        }
        if (str != null) {
            arrayList.add(str);
        }
        return arrayList.isEmpty() ? "当前: 无AB区分" : "当前: ".concat(v2.h.v(arrayList, " | ", null, null, null, 62));
    }

    public static String e(Context context) {
        String str;
        c3.b.e(context, "context");
        a h4 = h(context);
        if (h4 == null || (str = h4.f2929d) == null || !(!i3.g.v(str))) {
            str = null;
        }
        if (str != null) {
            return str;
        }
        String string = context.getSharedPreferences("ab_week_prefs", 0).getString("semester_start", null);
        if (string == null || !(!i3.g.v(string))) {
            return null;
        }
        return string;
    }

    public static String f(Context context) {
        c3.b.e(context, "context");
        String string = context.getSharedPreferences("ab_week_prefs", 0).getString("week_mode", "none");
        return string == null ? "none" : string;
    }

    public static a g(a aVar) {
        String str = aVar.f2929d;
        boolean z3 = !i3.g.v(str);
        String str2 = aVar.f2928b;
        if (!c3.b.a(str2, "a") && !c3.b.a(str2, "b")) {
            if (z3) {
                return new a(0, "", "", str);
            }
            return null;
        }
        Pattern compile = Pattern.compile("^\\d{4}-\\d{2}-\\d{2}$");
        c3.b.d(compile, "compile(pattern)");
        String str3 = aVar.f2927a;
        c3.b.e(str3, "input");
        if (!compile.matcher(str3).matches()) {
            if (z3) {
                return new a(0, "", "", str);
            }
            return null;
        }
        Date parse = f2926b.parse(str3);
        if (parse == null) {
            return null;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(parse);
        return new a(m(calendar), str3, str2, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static l1.h.a h(android.content.Context r9) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l1.h.h(android.content.Context):l1.h$a");
    }

    public static void i(Context context, a aVar) {
        SharedPreferences.Editor putInt = context.getSharedPreferences("ab_week_prefs", 0).edit().putString("ab_ref_date", aVar.f2927a).putString("ab_ref_type", aVar.f2928b).putInt("ab_ref_day", aVar.c);
        String str = aVar.f2929d;
        if (!i3.g.v(str)) {
            putInt.putString("semester_start", str);
        }
        putInt.apply();
    }

    public static void j(Context context, String str) {
        if (c3.b.a(str, "a") || c3.b.a(str, "b")) {
            String format = f2926b.format(new Date());
            Calendar calendar = Calendar.getInstance();
            c3.b.d(calendar, "getInstance()");
            int m4 = m(calendar);
            c3.b.d(format, "today");
            a aVar = new a(m4, format, str, "");
            i(context, aVar);
            n(context, aVar);
        }
    }

    public static void k(Context context, String str) {
        SimpleDateFormat simpleDateFormat;
        Date parse;
        a aVar;
        Pattern compile = Pattern.compile("^\\d{4}-\\d{2}-\\d{2}$");
        c3.b.d(compile, "compile(pattern)");
        if (compile.matcher(str).matches() && (parse = (simpleDateFormat = f2926b).parse(str)) != null) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(parse);
            int m4 = m(calendar);
            if (m4 != 1) {
                calendar = (Calendar) calendar.clone();
                calendar.add(6, -(m4 - 1));
            }
            String format = simpleDateFormat.format(calendar.getTime());
            context.getSharedPreferences("ab_week_prefs", 0).edit().putString("semester_start", format).apply();
            a h4 = h(context);
            if (h4 != null) {
                c3.b.d(format, "mondayStr");
                aVar = a.a(h4, format);
            } else {
                c3.b.d(format, "mondayStr");
                aVar = new a(0, "", "", format);
            }
            n(context, aVar);
        }
    }

    public static void l(Context context, String str) {
        if (!(c3.b.a(str, "ab") ? true : c3.b.a(str, "multi"))) {
            str = "none";
        }
        context.getSharedPreferences("ab_week_prefs", 0).edit().putString("week_mode", str).apply();
    }

    public static int m(Calendar calendar) {
        int i4 = calendar.get(7);
        if (i4 == 1) {
            return 7;
        }
        if (i4 == 3) {
            return 2;
        }
        if (i4 == 4) {
            return 3;
        }
        if (i4 == 5) {
            return 4;
        }
        if (i4 != 6) {
            return i4 != 7 ? 1 : 6;
        }
        return 5;
    }

    public static void n(Context context, a aVar) {
        String jSONObject;
        if (aVar == null) {
            jSONObject = "{}";
        } else {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("refDate", aVar.f2927a);
            jSONObject2.put("refType", aVar.f2928b);
            jSONObject2.put("refDay", aVar.c);
            String str = aVar.f2929d;
            if (!i3.g.v(str)) {
                jSONObject2.put("semesterStart", str);
            }
            jSONObject = jSONObject2.toString();
            c3.b.d(jSONObject, "{\n            JSONObject…   }.toString()\n        }");
        }
        try {
            v2.e.q(new File(context.getFilesDir(), "ab_tag.txt"), jSONObject);
            u2.d dVar = u2.d.f3706a;
        } catch (Throwable unused) {
        }
    }
}
