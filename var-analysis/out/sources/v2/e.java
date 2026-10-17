package v2;

import androidx.navigation.s;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.io.StringWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.Yaml;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class e {
    public static final void a(StringBuilder sb, Object obj, b3.b bVar) {
        CharSequence valueOf;
        if (bVar != null) {
            obj = bVar.c(obj);
        } else {
            if (!(obj == null ? true : obj instanceof CharSequence)) {
                if (obj instanceof Character) {
                    sb.append(((Character) obj).charValue());
                    return;
                } else {
                    valueOf = String.valueOf(obj);
                    sb.append(valueOf);
                }
            }
        }
        valueOf = (CharSequence) obj;
        sb.append(valueOf);
    }

    public static final void b(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                s.f(th, th2);
            }
        }
    }

    public static final int c(int i4, int i5, int i6) {
        if (i5 <= i6) {
            return i4 < i5 ? i5 : i4 > i6 ? i6 : i4;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i6 + " is less than minimum " + i5 + '.');
    }

    public static final int d(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    public static void e(InputStream inputStream, OutputStream outputStream) {
        byte[] bArr = new byte[8192];
        while (true) {
            int read = inputStream.read(bArr);
            if (read < 0) {
                return;
            } else {
                outputStream.write(bArr, 0, read);
            }
        }
    }

    public static final boolean f(char c, char c4, boolean z3) {
        if (c == c4) {
            return true;
        }
        if (!z3) {
            return false;
        }
        char upperCase = Character.toUpperCase(c);
        char upperCase2 = Character.toUpperCase(c4);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String g(List list) {
        b1.a aVar;
        char c;
        char c4;
        String str;
        String obj;
        b1.a.f1563a.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            aVar = b1.a.f1563a;
            boolean z3 = false;
            if (!hasNext) {
                break;
            }
            Object next = it.next();
            e1.a aVar2 = (e1.a) next;
            int i4 = aVar2.f2375a;
            if ((1 <= i4 && i4 < 8) && (!i3.g.v(aVar2.f2376b))) {
                aVar.getClass();
                if (b1.a.c(aVar2.c) && b1.a.c(aVar2.f2377d)) {
                    z3 = true;
                }
            }
            if (z3) {
                arrayList.add(next);
            }
        }
        List x3 = h.x(arrayList, new b1.e(new b1.d(new b1.b())));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it2 = x3.iterator();
        while (true) {
            c = 65289;
            c4 = 65288;
            if (!it2.hasNext()) {
                break;
            }
            e1.a aVar3 = (e1.a) it2.next();
            boolean v = i3.g.v(aVar3.f2378e);
            String str2 = aVar3.f2378e;
            String str3 = aVar3.f2376b;
            String obj2 = v ? i3.j.Q(str3).toString() : i3.j.Q(str3).toString() + (char) 65288 + i3.j.Q(str2).toString() + (char) 65289;
            if (!linkedHashMap.containsKey(obj2)) {
                String obj3 = i3.j.Q(str3).toString();
                u2.b[] bVarArr = new u2.b[4];
                bVarArr[0] = new u2.b("name", obj2);
                aVar.getClass();
                String obj4 = i3.j.Q(obj3).toString();
                bVarArr[1] = new u2.b("simplified_name", obj4.length() == 0 ? "" : i3.k.R(1, obj4));
                bVarArr[2] = new u2.b("teacher", "");
                bVarArr[3] = new u2.b("room", i3.j.Q(str2).toString());
                linkedHashMap.put(obj2, h3.g.s(bVarArr));
            }
        }
        Collection values = linkedHashMap.values();
        c3.b.d(values, "subjectsByKey.values");
        List A = h.A(values);
        b1.f fVar = new b1.f(new b1.c());
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj5 : x3) {
            e1.a aVar4 = (e1.a) obj5;
            Integer valueOf = Integer.valueOf(aVar4.f2375a);
            String str4 = aVar4.f2379f;
            if (str4 == null || (obj = i3.j.Q(str4).toString()) == null) {
                str = null;
            } else {
                str = obj.toLowerCase(Locale.ROOT);
                c3.b.d(str, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            }
            String str5 = "a";
            if (!c3.b.a(str, "a")) {
                str5 = "b";
                if (!c3.b.a(str, "b")) {
                    str5 = "all";
                }
            }
            u2.b bVar = new u2.b(valueOf, str5);
            Object obj6 = linkedHashMap2.get(bVar);
            if (obj6 == null) {
                obj6 = new ArrayList();
                linkedHashMap2.put(bVar, obj6);
            }
            ((List) obj6).add(obj5);
        }
        TreeMap treeMap = new TreeMap(fVar);
        treeMap.putAll(linkedHashMap2);
        ArrayList arrayList2 = new ArrayList(treeMap.size());
        for (Map.Entry entry : treeMap.entrySet()) {
            u2.b bVar2 = (u2.b) entry.getKey();
            List<e1.a> list2 = (List) entry.getValue();
            int intValue = ((Number) bVar2.c).intValue();
            String str6 = (String) bVar2.f3705d;
            c3.b.d(list2, "list");
            ArrayList arrayList3 = new ArrayList(h3.g.r(list2, 10));
            for (e1.a aVar5 : list2) {
                boolean v3 = i3.g.v(aVar5.f2378e);
                String str7 = aVar5.f2376b;
                String obj7 = v3 ? i3.j.Q(str7).toString() : i3.j.Q(str7).toString() + c4 + i3.j.Q(aVar5.f2378e).toString() + c;
                aVar.getClass();
                arrayList3.add(h3.g.s(new u2.b("subject", obj7), new u2.b("start_time", b1.a.f(aVar5.c)), new u2.b("end_time", b1.a.f(aVar5.f2377d))));
                c = 65289;
                c4 = 65288;
            }
            aVar.getClass();
            arrayList2.add(h3.g.s(new u2.b("name", "新课表"), new u2.b("enable_day", Integer.valueOf(intValue)), new u2.b("weeks", b1.a.g(str6)), new u2.b("classes", arrayList3)));
            c = 65289;
            c4 = 65288;
        }
        LinkedHashMap s3 = h3.g.s(new u2.b("version", 1), new u2.b("subjects", A), new u2.b("schedules", arrayList2));
        DumperOptions dumperOptions = new DumperOptions();
        dumperOptions.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK);
        dumperOptions.setPrettyFlow(true);
        dumperOptions.setIndent(2);
        dumperOptions.setIndicatorIndent(0);
        dumperOptions.setWidth(120);
        String dump = new Yaml(dumperOptions).dump(s3);
        c3.b.d(dump, "Yaml(options).dump(root)");
        return dump;
    }

    public static final String h(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final List i(Object... objArr) {
        if (objArr.length <= 0) {
            return j.c;
        }
        List asList = Arrays.asList(objArr);
        c3.b.d(asList, "asList(this)");
        return asList;
    }

    public static final int j(int i4) {
        if (i4 < 0) {
            return i4;
        }
        if (i4 < 3) {
            return i4 + 1;
        }
        if (i4 < 1073741824) {
            return (int) ((i4 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static final byte[] k(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, inputStream.available()));
        e(inputStream, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        c3.b.d(byteArray, "buffer.toByteArray()");
        return byteArray;
    }

    public static final String l(Reader reader) {
        StringWriter stringWriter = new StringWriter();
        char[] cArr = new char[8192];
        while (true) {
            int read = reader.read(cArr);
            if (read < 0) {
                String stringWriter2 = stringWriter.toString();
                c3.b.d(stringWriter2, "buffer.toString()");
                return stringWriter2;
            }
            stringWriter.write(cArr, 0, read);
        }
    }

    public static String m(File file) {
        Charset charset = i3.a.f2744a;
        c3.b.e(charset, "charset");
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        try {
            String l4 = l(inputStreamReader);
            b(inputStreamReader, null);
            return l4;
        } finally {
        }
    }

    public static final long n(String str, long j4, long j5, long j6) {
        String str2;
        int i4 = l3.d.f2951a;
        try {
            str2 = System.getProperty(str);
        } catch (SecurityException unused) {
            str2 = null;
        }
        if (str2 == null) {
            return j4;
        }
        Long u3 = i3.f.u(str2);
        if (u3 == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + str2 + '\'').toString());
        }
        long longValue = u3.longValue();
        if (j5 <= longValue && j6 >= longValue) {
            return longValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j5 + ".." + j6 + ", but is '" + longValue + '\'').toString());
    }

    public static int o(String str, int i4, int i5, int i6, int i7) {
        if ((i7 & 4) != 0) {
            i5 = 1;
        }
        if ((i7 & 8) != 0) {
            i6 = Integer.MAX_VALUE;
        }
        return (int) n(str, i4, i5, i6);
    }

    public static final f3.c p(int i4, int i5) {
        if (i5 > Integer.MIN_VALUE) {
            return new f3.c(i4, i5 - 1);
        }
        f3.c cVar = f3.c.f2473f;
        return f3.c.f2473f;
    }

    public static void q(File file, String str) {
        Charset charset = i3.a.f2744a;
        c3.b.e(charset, "charset");
        byte[] bytes = str.getBytes(charset);
        c3.b.d(bytes, "this as java.lang.String).getBytes(charset)");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(bytes);
            u2.d dVar = u2.d.f3706a;
            b(fileOutputStream, null);
        } finally {
        }
    }
}
