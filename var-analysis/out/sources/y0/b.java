package y0;

import i3.c;
import i3.f;
import i3.j;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f3912a = new b();

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final List<e1.a> f3913a;

        /* renamed from: b, reason: collision with root package name */
        public final String f3914b;

        public a(String str, List list) {
            this.f3913a = list;
            this.f3914b = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return c3.b.a(this.f3913a, aVar.f3913a) && c3.b.a(this.f3914b, aVar.f3914b);
        }

        public final int hashCode() {
            int hashCode = this.f3913a.hashCode() * 31;
            String str = this.f3914b;
            return hashCode + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            return "ParseResult(courses=" + this.f3913a + ", message=" + this.f3914b + ')';
        }
    }

    /* renamed from: y0.b$b, reason: collision with other inner class name */
    public static final class C0073b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t3) {
            return v2.e.d(Integer.valueOf(((e1.a) t).f2375a), Integer.valueOf(((e1.a) t3).f2375a));
        }
    }

    public static final class c<T> implements Comparator {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Comparator f3915a;

        public c(C0073b c0073b) {
            this.f3915a = c0073b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t3) {
            int compare = this.f3915a.compare(t, t3);
            return compare != 0 ? compare : v2.e.d(((e1.a) t).c, ((e1.a) t3).c);
        }
    }

    public static final class d<T> implements Comparator {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Comparator f3916a;

        public d(c cVar) {
            this.f3916a = cVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t3) {
            int compare = this.f3916a.compare(t, t3);
            return compare != 0 ? compare : v2.e.d(((e1.a) t).f2377d, ((e1.a) t3).f2377d);
        }
    }

    public static final class e<T> implements Comparator {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Comparator f3917a;

        public e(d dVar) {
            this.f3917a = dVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t3) {
            int compare = this.f3917a.compare(t, t3);
            return compare != 0 ? compare : v2.e.d(((e1.a) t).f2376b, ((e1.a) t3).f2376b);
        }
    }

    public static String a(String str) {
        Pattern compile = Pattern.compile("^(\\d{1,2})[:：](\\d{1,2})$");
        c3.b.d(compile, "compile(pattern)");
        String obj = j.Q(str).toString();
        c3.b.e(obj, "input");
        Matcher matcher = compile.matcher(obj);
        c3.b.d(matcher, "nativePattern.matcher(input)");
        i3.c cVar = !matcher.matches() ? null : new i3.c(matcher, obj);
        if (cVar == null) {
            return j.Q(str).toString();
        }
        Integer t = f.t((String) ((c.a) cVar.a()).get(1));
        if (t == null) {
            return j.Q(str).toString();
        }
        int intValue = t.intValue();
        Integer t3 = f.t((String) ((c.a) cVar.a()).get(2));
        if (t3 == null) {
            return j.Q(str).toString();
        }
        int intValue2 = t3.intValue();
        if (intValue >= 0 && intValue < 24) {
            if (intValue2 >= 0 && intValue2 < 60) {
                String format = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(intValue), Integer.valueOf(intValue2)}, 2));
                c3.b.d(format, "format(this, *args)");
                return format;
            }
        }
        return j.Q(str).toString();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static y0.b.a b(java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 662
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.b.b(java.lang.String):y0.b$a");
    }
}
