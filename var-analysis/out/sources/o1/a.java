package o1;

import e1.a;
import i3.f;
import i3.g;
import i3.j;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import v2.e;
import v2.h;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f3227a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static final String[] f3228b = {"周一", "周二", "周三", "周四", "周五", "周六", "周日"};

    /* renamed from: o1.a$a, reason: collision with other inner class name */
    public static final class C0058a {

        /* renamed from: a, reason: collision with root package name */
        public final String f3229a;

        /* renamed from: b, reason: collision with root package name */
        public final e1.a f3230b;
        public final e1.a c;

        /* renamed from: d, reason: collision with root package name */
        public final List<e1.a> f3231d;

        /* renamed from: e, reason: collision with root package name */
        public final String f3232e;

        public C0058a(String str, e1.a aVar, e1.a aVar2, List<e1.a> list, String str2) {
            c3.b.e(str, "dayLabel");
            this.f3229a = str;
            this.f3230b = aVar;
            this.c = aVar2;
            this.f3231d = list;
            this.f3232e = str2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0058a)) {
                return false;
            }
            C0058a c0058a = (C0058a) obj;
            return c3.b.a(this.f3229a, c0058a.f3229a) && c3.b.a(this.f3230b, c0058a.f3230b) && c3.b.a(this.c, c0058a.c) && c3.b.a(this.f3231d, c0058a.f3231d) && c3.b.a(this.f3232e, c0058a.f3232e);
        }

        public final int hashCode() {
            int hashCode = this.f3229a.hashCode() * 31;
            e1.a aVar = this.f3230b;
            int hashCode2 = (hashCode + (aVar == null ? 0 : aVar.hashCode())) * 31;
            e1.a aVar2 = this.c;
            return this.f3232e.hashCode() + ((this.f3231d.hashCode() + ((hashCode2 + (aVar2 != null ? aVar2.hashCode() : 0)) * 31)) * 31);
        }

        public final String toString() {
            return "Snapshot(dayLabel=" + this.f3229a + ", current=" + this.f3230b + ", next=" + this.c + ", todayCourses=" + this.f3231d + ", weekLabel=" + this.f3232e + ')';
        }
    }

    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t3) {
            a aVar = a.f3227a;
            String str = ((e1.a) t).c;
            aVar.getClass();
            return e.d(Integer.valueOf(a.c(str)), Integer.valueOf(a.c(((e1.a) t3).c)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x00bc A[Catch: all -> 0x00fe, TryCatch #1 {all -> 0x00fe, blocks: (B:100:0x007c, B:101:0x008b, B:105:0x00a1, B:107:0x00bc, B:108:0x00d0, B:110:0x00d7, B:117:0x00f7, B:125:0x0105, B:134:0x0139, B:136:0x0140, B:138:0x014a, B:140:0x0154, B:149:0x0094), top: B:99:0x007c }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x014a A[Catch: all -> 0x00fe, TryCatch #1 {all -> 0x00fe, blocks: (B:100:0x007c, B:101:0x008b, B:105:0x00a1, B:107:0x00bc, B:108:0x00d0, B:110:0x00d7, B:117:0x00f7, B:125:0x0105, B:134:0x0139, B:136:0x0140, B:138:0x014a, B:140:0x0154, B:149:0x0094), top: B:99:0x007c }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x017f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x023e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01da A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0242 A[EDGE_INSN: B:48:0x0242->B:49:0x0242 BREAK  A[LOOP:0: B:20:0x01da->B:38:0x01da], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02af A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0288 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x01ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static o1.a.C0058a a(android.content.Context r27) {
        /*
            Method dump skipped, instructions count: 724
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o1.a.a(android.content.Context):o1.a$a");
    }

    public static String b(e1.a aVar) {
        String str;
        String str2;
        String obj;
        c3.b.e(aVar, "course");
        List<Integer> list = aVar.f2380h;
        if (!list.isEmpty()) {
            str2 = a.C0037a.a(list);
        } else {
            String str3 = aVar.f2379f;
            if (str3 == null || (obj = j.Q(str3).toString()) == null) {
                str = null;
            } else {
                str = obj.toLowerCase(Locale.ROOT);
                c3.b.d(str, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            }
            String str4 = c3.b.a(str, "a") ? "a" : c3.b.a(str, "b") ? "b" : "all";
            str2 = c3.b.a(str4, "a") ? "A周" : c3.b.a(str4, "b") ? "B周" : "全周";
        }
        String obj2 = j.Q(aVar.f2378e).toString();
        String[] strArr = new String[4];
        strArr[0] = "周" + aVar.f2375a;
        strArr[1] = aVar.c + '-' + aVar.f2377d;
        strArr[2] = str2;
        strArr[3] = g.v(obj2) ? null : obj2;
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < 4; i4++) {
            String str5 = strArr[i4];
            if (str5 != null) {
                arrayList.add(str5);
            }
        }
        return h.v(arrayList, "  ", null, null, null, 62);
    }

    public static int c(String str) {
        Integer t;
        Integer t3;
        List N = j.N(str, new String[]{":"});
        int i4 = 0;
        String str2 = (String) h.u(0, N);
        int intValue = (str2 == null || (t3 = f.t(str2)) == null) ? 0 : t3.intValue();
        String str3 = (String) h.u(1, N);
        if (str3 != null && (t = f.t(str3)) != null) {
            i4 = t.intValue();
        }
        return (intValue * 60) + i4;
    }
}
