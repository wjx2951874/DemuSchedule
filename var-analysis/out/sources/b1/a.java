package b1;

import com.xiaomi.xms.wearable.node.DataSubscribeResult;
import e1.a;
import i3.c;
import i3.j;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CodingErrorAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.Yaml;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f1563a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static final i3.d f1564b = new i3.d("^(\\d{1,2}):([0-5]\\d)$");
    public static final i3.d c = new i3.d("^(\\d{1,2}):([0-5]\\d):([0-5]\\d)$");

    /* renamed from: b1.a$a, reason: collision with other inner class name */
    public static final class C0016a {

        /* renamed from: a, reason: collision with root package name */
        public final List<e1.a> f1565a;

        /* renamed from: b, reason: collision with root package name */
        public final String f1566b;

        public C0016a(String str, List list) {
            this.f1565a = list;
            this.f1566b = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0016a)) {
                return false;
            }
            C0016a c0016a = (C0016a) obj;
            return c3.b.a(this.f1565a, c0016a.f1565a) && c3.b.a(this.f1566b, c0016a.f1566b);
        }

        public final int hashCode() {
            int hashCode = this.f1565a.hashCode() * 31;
            String str = this.f1566b;
            return hashCode + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            return "ImportResult(courses=" + this.f1565a + ", detectedCharset=" + this.f1566b + ')';
        }
    }

    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t3) {
            return v2.e.d(Integer.valueOf(((e1.a) t).f2375a), Integer.valueOf(((e1.a) t3).f2375a));
        }
    }

    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t3) {
            return v2.e.d((Comparable) ((u2.b) t).c, (Comparable) ((u2.b) t3).c);
        }
    }

    public static final class d<T> implements Comparator {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Comparator f1567a;

        public d(b bVar) {
            this.f1567a = bVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t3) {
            int compare = this.f1567a.compare(t, t3);
            return compare != 0 ? compare : v2.e.d(((e1.a) t).c, ((e1.a) t3).c);
        }
    }

    public static final class e<T> implements Comparator {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Comparator f1568a;

        public e(d dVar) {
            this.f1568a = dVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t3) {
            int compare = this.f1568a.compare(t, t3);
            return compare != 0 ? compare : v2.e.d(a.C0037a.b(((e1.a) t).f2379f), a.C0037a.b(((e1.a) t3).f2379f));
        }
    }

    public static final class f<T> implements Comparator {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Comparator f1569a;

        public f(c cVar) {
            this.f1569a = cVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t3) {
            int compare = this.f1569a.compare(t, t3);
            return compare != 0 ? compare : v2.e.d((Comparable) ((u2.b) t).f3705d, (Comparable) ((u2.b) t3).f3705d);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String a(List list) {
        a aVar;
        char c4;
        char c5;
        String str;
        String str2;
        String obj;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            boolean z3 = false;
            aVar = f1563a;
            if (!hasNext) {
                break;
            }
            Object next = it.next();
            e1.a aVar2 = (e1.a) next;
            int i4 = aVar2.f2375a;
            if ((1 <= i4 && i4 < 8) && (!i3.g.v(aVar2.f2376b))) {
                aVar.getClass();
                if (c(aVar2.c) && c(aVar2.f2377d)) {
                    z3 = true;
                }
            }
            if (z3) {
                arrayList.add(next);
            }
        }
        List x3 = v2.h.x(arrayList, new e(new d(new b())));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it2 = x3.iterator();
        while (true) {
            c4 = 65288;
            c5 = 65289;
            if (!it2.hasNext()) {
                break;
            }
            e1.a aVar3 = (e1.a) it2.next();
            boolean v = i3.g.v(aVar3.f2378e);
            String str3 = aVar3.f2376b;
            String str4 = aVar3.f2378e;
            String obj2 = v ? j.Q(str3).toString() : j.Q(str3).toString() + (char) 65288 + j.Q(str4).toString() + (char) 65289;
            if (!linkedHashMap.containsKey(obj2)) {
                LinkedHashMap s3 = h3.g.s(new u2.b("name", obj2));
                if (!i3.g.v(str4)) {
                    s3.put("room", j.Q(str4).toString());
                }
                linkedHashMap.put(obj2, s3);
            }
        }
        Collection values = linkedHashMap.values();
        c3.b.d(values, "subjectsByKey.values");
        List A = v2.h.A(values);
        f fVar = new f(new c());
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj3 : x3) {
            e1.a aVar4 = (e1.a) obj3;
            Integer valueOf = Integer.valueOf(aVar4.f2375a);
            String str5 = aVar4.f2379f;
            if (str5 == null || (obj = j.Q(str5).toString()) == null) {
                str2 = null;
            } else {
                str2 = obj.toLowerCase(Locale.ROOT);
                c3.b.d(str2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            }
            String str6 = "a";
            if (!c3.b.a(str2, "a")) {
                str6 = "b";
                if (!c3.b.a(str2, "b")) {
                    str6 = "all";
                }
            }
            u2.b bVar = new u2.b(valueOf, str6);
            Object obj4 = linkedHashMap2.get(bVar);
            if (obj4 == null) {
                obj4 = new ArrayList();
                linkedHashMap2.put(bVar, obj4);
            }
            ((List) obj4).add(obj3);
        }
        TreeMap treeMap = new TreeMap(fVar);
        treeMap.putAll(linkedHashMap2);
        ArrayList arrayList2 = new ArrayList(treeMap.size());
        for (Map.Entry entry : treeMap.entrySet()) {
            u2.b bVar2 = (u2.b) entry.getKey();
            List<e1.a> list2 = (List) entry.getValue();
            int intValue = ((Number) bVar2.c).intValue();
            String str7 = (String) bVar2.f3705d;
            c3.b.d(list2, "list");
            ArrayList arrayList3 = new ArrayList(h3.g.r(list2, 10));
            for (e1.a aVar5 : list2) {
                boolean v3 = i3.g.v(aVar5.f2378e);
                String str8 = aVar5.f2376b;
                String obj5 = v3 ? j.Q(str8).toString() : j.Q(str8).toString() + c4 + j.Q(aVar5.f2378e).toString() + c5;
                aVar.getClass();
                arrayList3.add(h3.g.s(new u2.b("subject", obj5), new u2.b("start_time", f(aVar5.c)), new u2.b("end_time", f(aVar5.f2377d))));
                c4 = 65288;
                c5 = 65289;
            }
            u2.b[] bVarArr = new u2.b[4];
            aVar.getClass();
            switch (intValue) {
                case 1:
                    str = "星期一";
                    break;
                case 2:
                    str = "星期二";
                    break;
                case 3:
                    str = "星期三";
                    break;
                case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                    str = "星期四";
                    break;
                case 5:
                    str = "星期五";
                    break;
                case 6:
                    str = "星期六";
                    break;
                case 7:
                    str = "星期日";
                    break;
                default:
                    str = "星期?";
                    break;
            }
            bVarArr[0] = new u2.b("name", str);
            bVarArr[1] = new u2.b("enable_day", Integer.valueOf(intValue));
            bVarArr[2] = new u2.b("weeks", g(str7));
            bVarArr[3] = new u2.b("classes", arrayList3);
            arrayList2.add(h3.g.s(bVarArr));
            c4 = 65288;
            c5 = 65289;
        }
        LinkedHashMap s4 = h3.g.s(new u2.b("version", 1), new u2.b("subjects", A), new u2.b("schedules", arrayList2));
        DumperOptions dumperOptions = new DumperOptions();
        dumperOptions.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK);
        dumperOptions.setPrettyFlow(true);
        dumperOptions.setIndent(2);
        dumperOptions.setIndicatorIndent(0);
        dumperOptions.setWidth(120);
        String dump = new Yaml(dumperOptions).dump(s4);
        c3.b.d(dump, "yaml.dump(root)");
        return dump;
    }

    /* JADX WARN: Code restructure failed: missing block: B:127:0x03a6, code lost:
    
        if (r10.equals("odd") != false) goto L286;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x03b2, code lost:
    
        r12 = "a";
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x03af, code lost:
    
        if (r10.equals("奇") == false) goto L291;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x03bb, code lost:
    
        if (r10.equals("偶") == false) goto L291;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x039d, code lost:
    
        if (r10.equals("even") == false) goto L291;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x03be, code lost:
    
        r12 = "b";
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02fe A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0209 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x035e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0235  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static b1.a.C0016a b(java.io.InputStream r21) {
        /*
            Method dump skipped, instructions count: 1141
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.a.b(java.io.InputStream):b1.a$a");
    }

    public static boolean c(String str) {
        String obj = j.Q(str).toString();
        i3.d dVar = f1564b;
        dVar.getClass();
        c3.b.e(obj, "input");
        return dVar.c.matcher(obj).matches();
    }

    public static String d(byte[] bArr, Charset charset) {
        try {
            String charBuffer = charset.newDecoder().onMalformedInput(CodingErrorAction.REPORT).onUnmappableCharacter(CodingErrorAction.REPORT).decode(ByteBuffer.wrap(bArr)).toString();
            c3.b.d(charBuffer, "{\n            decoder.de…es)).toString()\n        }");
            return charBuffer;
        } catch (CharacterCodingException e4) {
            throw e4;
        }
    }

    public static String e(String str) {
        String format;
        String obj = j.Q(str).toString();
        i3.c a4 = f1564b.a(obj);
        if (a4 != null) {
            int parseInt = Integer.parseInt((String) ((c.a) a4.a()).get(1));
            int parseInt2 = Integer.parseInt((String) ((c.a) a4.a()).get(2));
            if (!(parseInt >= 0 && parseInt < 24)) {
                return null;
            }
            format = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(parseInt), Integer.valueOf(parseInt2)}, 2));
        } else {
            i3.c a5 = c.a(obj);
            if (a5 == null) {
                return null;
            }
            int parseInt3 = Integer.parseInt((String) ((c.a) a5.a()).get(1));
            int parseInt4 = Integer.parseInt((String) ((c.a) a5.a()).get(2));
            if (!(parseInt3 >= 0 && parseInt3 < 24)) {
                return null;
            }
            format = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(parseInt3), Integer.valueOf(parseInt4)}, 2));
        }
        c3.b.d(format, "format(format, *args)");
        return format;
    }

    public static String f(String str) {
        i3.c a4 = f1564b.a(j.Q(str).toString());
        if (a4 == null) {
            return "00:00:00";
        }
        String format = String.format("%02d:%02d:00", Arrays.copyOf(new Object[]{Integer.valueOf(Integer.parseInt((String) ((c.a) a4.a()).get(1))), Integer.valueOf(Integer.parseInt((String) ((c.a) a4.a()).get(2)))}, 2));
        c3.b.d(format, "format(format, *args)");
        return format;
    }

    public static String g(String str) {
        String str2;
        String obj;
        if (str == null || (obj = j.Q(str).toString()) == null) {
            str2 = null;
        } else {
            str2 = obj.toLowerCase(Locale.ROOT);
            c3.b.d(str2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        }
        String str3 = c3.b.a(str2, "a") ? "a" : c3.b.a(str2, "b") ? "b" : "all";
        return c3.b.a(str3, "a") ? "odd" : c3.b.a(str3, "b") ? "even" : "all";
    }

    public static String h(Object obj) {
        if (obj == null) {
            return "";
        }
        return j.Q(obj instanceof String ? (String) obj : obj.toString()).toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00c7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String i(java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.a.i(java.lang.Object):java.lang.String");
    }
}
