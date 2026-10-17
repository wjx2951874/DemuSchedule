package e1;

import c3.b;
import i3.c;
import i3.g;
import i3.j;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import v2.h;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f2375a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2376b;
    public final String c;

    /* renamed from: d, reason: collision with root package name */
    public final String f2377d;

    /* renamed from: e, reason: collision with root package name */
    public final String f2378e;

    /* renamed from: f, reason: collision with root package name */
    public final String f2379f;
    public final String g;

    /* renamed from: h, reason: collision with root package name */
    public final List<Integer> f2380h;

    /* renamed from: e1.a$a, reason: collision with other inner class name */
    public static final class C0037a {
        public static String a(List list) {
            String sb;
            String sb2;
            b.e(list, "weeks");
            if (list.isEmpty()) {
                return "";
            }
            List w3 = h.w(list);
            ArrayList arrayList = new ArrayList();
            int intValue = ((Number) w3.get(0)).intValue();
            int size = w3.size();
            int i4 = intValue;
            for (int i5 = 1; i5 < size; i5++) {
                if (((Number) w3.get(i5)).intValue() == i4 + 1) {
                    i4 = ((Number) w3.get(i5)).intValue();
                } else {
                    if (intValue == i4) {
                        sb2 = String.valueOf(intValue);
                    } else {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(intValue);
                        sb3.append('-');
                        sb3.append(i4);
                        sb2 = sb3.toString();
                    }
                    arrayList.add(sb2);
                    intValue = ((Number) w3.get(i5)).intValue();
                    i4 = intValue;
                }
            }
            if (intValue == i4) {
                sb = String.valueOf(intValue);
            } else {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(intValue);
                sb4.append('-');
                sb4.append(i4);
                sb = sb4.toString();
            }
            arrayList.add(sb);
            return h.v(arrayList, ",", null, null, null, 62).concat("周");
        }

        public static String b(String str) {
            String str2;
            String obj;
            if (str == null || (obj = j.Q(str).toString()) == null) {
                str2 = null;
            } else {
                str2 = obj.toLowerCase(Locale.ROOT);
                b.d(str2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            }
            return b.a(str2, "a") ? "a" : b.a(str2, "b") ? "b" : "all";
        }

        public static u2.b c(String str) {
            b.e(str, "display");
            String obj = j.Q(str).toString();
            Pattern compile = Pattern.compile("^\\s*(.*?)\\s*[（(]\\s*(.+?)\\s*[）)]\\s*$");
            b.d(compile, "compile(pattern)");
            b.e(obj, "input");
            Matcher matcher = compile.matcher(obj);
            b.d(matcher, "nativePattern.matcher(input)");
            c cVar = !matcher.matches() ? null : new c(matcher, obj);
            return cVar == null ? new u2.b(obj, "") : new u2.b(j.Q((String) ((c.a) cVar.a()).get(1)).toString(), j.Q((String) ((c.a) cVar.a()).get(2)).toString());
        }
    }

    public a(int i4, String str, String str2, String str3, String str4, String str5, String str6, List<Integer> list) {
        b.e(str, "name");
        b.e(str2, "start");
        b.e(str3, "end");
        b.e(str4, "room");
        b.e(str5, "weekType");
        b.e(str6, "keyword");
        b.e(list, "weeks");
        this.f2375a = i4;
        this.f2376b = str;
        this.c = str2;
        this.f2377d = str3;
        this.f2378e = str4;
        this.f2379f = str5;
        this.g = str6;
        this.f2380h = list;
    }

    public /* synthetic */ a(int i4, String str, String str2, String str3, String str4, String str5, String str6, List list, int i5) {
        this(i4, str, str2, str3, (i5 & 16) != 0 ? "" : str4, (i5 & 32) != 0 ? "all" : str5, (i5 & 64) != 0 ? "" : str6, (i5 & 128) != 0 ? v2.j.c : list);
    }

    public static a a(a aVar, String str, String str2, String str3, String str4, String str5, String str6, List list, int i4) {
        int i5 = (i4 & 1) != 0 ? aVar.f2375a : 0;
        String str7 = (i4 & 2) != 0 ? aVar.f2376b : str;
        String str8 = (i4 & 4) != 0 ? aVar.c : str2;
        String str9 = (i4 & 8) != 0 ? aVar.f2377d : str3;
        String str10 = (i4 & 16) != 0 ? aVar.f2378e : str4;
        String str11 = (i4 & 32) != 0 ? aVar.f2379f : str5;
        String str12 = (i4 & 64) != 0 ? aVar.g : str6;
        List list2 = (i4 & 128) != 0 ? aVar.f2380h : list;
        aVar.getClass();
        b.e(str7, "name");
        b.e(str8, "start");
        b.e(str9, "end");
        b.e(str10, "room");
        b.e(str11, "weekType");
        b.e(str12, "keyword");
        b.e(list2, "weeks");
        return new a(i5, str7, str8, str9, str10, str11, str12, list2);
    }

    public final String b() {
        String obj = j.Q(this.f2378e).toString();
        boolean v = g.v(obj);
        String str = this.f2376b;
        if (v) {
            return str;
        }
        return str + (char) 65288 + obj + (char) 65289;
    }

    public final String c() {
        String obj = j.Q(this.g).toString();
        return g.v(obj) ^ true ? obj : b();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f2375a == aVar.f2375a && b.a(this.f2376b, aVar.f2376b) && b.a(this.c, aVar.c) && b.a(this.f2377d, aVar.f2377d) && b.a(this.f2378e, aVar.f2378e) && b.a(this.f2379f, aVar.f2379f) && b.a(this.g, aVar.g) && b.a(this.f2380h, aVar.f2380h);
    }

    public final int hashCode() {
        return this.f2380h.hashCode() + ((this.g.hashCode() + ((this.f2379f.hashCode() + ((this.f2378e.hashCode() + ((this.f2377d.hashCode() + ((this.c.hashCode() + ((this.f2376b.hashCode() + (this.f2375a * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Course(day=" + this.f2375a + ", name=" + this.f2376b + ", start=" + this.c + ", end=" + this.f2377d + ", room=" + this.f2378e + ", weekType=" + this.f2379f + ", keyword=" + this.g + ", weeks=" + this.f2380h + ')';
    }
}
