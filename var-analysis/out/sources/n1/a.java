package n1;

import i3.f;
import i3.g;
import i3.j;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import u2.c;
import v2.e;
import v2.h;
import v2.k;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f3075a = new a();

    /* renamed from: n1.a$a, reason: collision with other inner class name */
    public static final class C0057a {

        /* renamed from: a, reason: collision with root package name */
        public final List<e1.a> f3076a;

        /* renamed from: b, reason: collision with root package name */
        public final String f3077b;

        public C0057a(String str, List list) {
            c3.b.e(str, "message");
            this.f3076a = list;
            this.f3077b = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0057a)) {
                return false;
            }
            C0057a c0057a = (C0057a) obj;
            return c3.b.a(this.f3076a, c0057a.f3076a) && c3.b.a(this.f3077b, c0057a.f3077b);
        }

        public final int hashCode() {
            return this.f3077b.hashCode() + (this.f3076a.hashCode() * 31);
        }

        public final String toString() {
            return "ImportResult(courses=" + this.f3076a + ", message=" + this.f3077b + ')';
        }
    }

    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t3) {
            return e.d(Integer.valueOf(((e1.a) t).f2375a), Integer.valueOf(((e1.a) t3).f2375a));
        }
    }

    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t3) {
            a aVar = a.f3075a;
            return e.d(Integer.valueOf(a.a(aVar, (String) ((u2.b) t).c)), Integer.valueOf(a.a(aVar, (String) ((u2.b) t3).c)));
        }
    }

    public static final class d<T> implements Comparator {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Comparator f3078a;

        public d(b bVar) {
            this.f3078a = bVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t3) {
            int compare = this.f3078a.compare(t, t3);
            return compare != 0 ? compare : e.d(((e1.a) t).c, ((e1.a) t3).c);
        }
    }

    public static final int a(a aVar, String str) {
        Integer t;
        Integer t3;
        aVar.getClass();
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

    public static String b(List list) {
        int i4;
        String str;
        String obj;
        LinkedHashMap linkedHashMap;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            boolean z3 = false;
            i4 = 1;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            e1.a aVar = (e1.a) next;
            int i5 = aVar.f2375a;
            if ((1 <= i5 && i5 < 8) && (!g.v(aVar.f2376b))) {
                f3075a.getClass();
                if (d(aVar.c) && d(aVar.f2377d)) {
                    z3 = true;
                }
            }
            if (z3) {
                arrayList.add(next);
            }
        }
        List<e1.a> x3 = h.x(arrayList, new d(new b()));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (e1.a aVar2 : x3) {
            linkedHashSet.add(new u2.b(aVar2.c, aVar2.f2377d));
        }
        List x4 = h.x(linkedHashSet, new c());
        JSONArray jSONArray = new JSONArray();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        int i6 = 0;
        for (Object obj2 : x4) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            u2.b bVar = (u2.b) obj2;
            linkedHashMap2.put(bVar, Integer.valueOf(i7));
            jSONArray.put(new JSONObject().put("node", i7).put("startTime", bVar.c).put("endTime", bVar.f3705d).put("timeTable", 1));
            i6 = i7;
        }
        JSONObject put = new JSONObject().put("courseLen", 45).put("id", 1).put("name", "默认").put("sameBreakLen", false).put("sameLen", true).put("theBreakLen", 10);
        JSONObject put2 = new JSONObject().put("id", 1).put("tableName", "Var课程表").put("timeTable", 1);
        int size = x4.size();
        if (size < 1) {
            size = 1;
        }
        JSONObject put3 = put2.put("nodes", size).put("maxWeek", 25);
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        JSONArray jSONArray2 = new JSONArray();
        Iterator it2 = x3.iterator();
        int i8 = 0;
        while (it2.hasNext()) {
            String obj3 = j.Q(((e1.a) it2.next()).f2376b).toString();
            if (linkedHashMap3.containsKey(obj3)) {
                linkedHashMap = linkedHashMap2;
            } else {
                linkedHashMap3.put(obj3, Integer.valueOf(i8));
                linkedHashMap = linkedHashMap2;
                jSONArray2.put(new JSONObject().put("id", i8).put("tableId", i4).put("courseName", obj3).put("note", "无").put("credit", 0.0d).put("color", "#ff2196f3"));
                i8++;
            }
            linkedHashMap2 = linkedHashMap;
            i4 = 1;
        }
        LinkedHashMap linkedHashMap4 = linkedHashMap2;
        JSONArray jSONArray3 = new JSONArray();
        Iterator it3 = x3.iterator();
        while (it3.hasNext()) {
            e1.a aVar3 = (e1.a) it3.next();
            LinkedHashMap linkedHashMap5 = linkedHashMap4;
            Integer num = (Integer) linkedHashMap5.get(new u2.b(aVar3.c, aVar3.f2377d));
            if (num != null) {
                int intValue = num.intValue();
                String str2 = aVar3.f2379f;
                if (str2 == null || (obj = j.Q(str2).toString()) == null) {
                    str = null;
                } else {
                    str = obj.toLowerCase(Locale.ROOT);
                    c3.b.d(str, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                }
                Iterator it4 = it3;
                String str3 = c3.b.a(str, "a") ? "a" : c3.b.a(str, "b") ? "b" : "all";
                int i9 = c3.b.a(str3, "a") ? 1 : c3.b.a(str3, "b") ? 2 : 0;
                JSONObject jSONObject = new JSONObject();
                Integer num2 = (Integer) linkedHashMap3.get(j.Q(aVar3.f2376b).toString());
                if (num2 == null) {
                    num2 = 0;
                }
                c3.b.d(num2, "courseIdMap[c.name.trim()] ?: 0");
                jSONArray3.put(jSONObject.put("id", num2.intValue()).put("tableId", 1).put("day", aVar3.f2375a).put("startNode", intValue).put("step", 1).put("startWeek", 1).put("endWeek", 25).put("room", aVar3.f2378e).put("teacher", "").put("type", i9).put("ownTime", false).put("startTime", "").put("endTime", "").put("level", 0));
                linkedHashMap4 = linkedHashMap5;
                linkedHashMap3 = linkedHashMap3;
                it3 = it4;
            } else {
                linkedHashMap4 = linkedHashMap5;
            }
        }
        return h.v(e.i(put.toString(), jSONArray.toString(), put3.toString(), jSONArray2.toString(), jSONArray3.toString()), "\n", null, null, null, 62);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C0057a c(InputStream inputStream) {
        Object aVar;
        Map map;
        Object aVar2;
        Object aVar3;
        String str;
        try {
            String str2 = new String(e.k(inputStream), i3.a.f2744a);
            e.b(inputStream, null);
            List M = j.M(0, str2, String.valueOf('\n'), false);
            ArrayList arrayList = new ArrayList(h3.g.r(M, 10));
            Iterator it = M.iterator();
            while (it.hasNext()) {
                arrayList.add(j.Q((String) it.next()).toString());
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                if (true ^ g.v((String) next)) {
                    arrayList2.add(next);
                }
            }
            int size = arrayList2.size();
            v2.j jVar = v2.j.c;
            if (size < 5) {
                return new C0057a("WakeUp 文件格式不完整（至少需要 5 段 JSON）", jVar);
            }
            try {
                aVar = new JSONArray((String) arrayList2.get(1));
            } catch (Throwable th) {
                aVar = new c.a(th);
            }
            if (aVar instanceof c.a) {
                aVar = null;
            }
            JSONArray jSONArray = (JSONArray) aVar;
            Map map2 = k.c;
            if (jSONArray == null) {
                map = map2;
            } else {
                Map linkedHashMap = new LinkedHashMap();
                int length = jSONArray.length();
                for (int i4 = 0; i4 < length; i4++) {
                    JSONObject optJSONObject = jSONArray.optJSONObject(i4);
                    if (optJSONObject != null) {
                        int optInt = optJSONObject.optInt("node", 0);
                        String optString = optJSONObject.optString("startTime", "");
                        c3.b.d(optString, "obj.optString(\"startTime\", \"\")");
                        String obj = j.Q(optString).toString();
                        String optString2 = optJSONObject.optString("endTime", "");
                        c3.b.d(optString2, "obj.optString(\"endTime\", \"\")");
                        String obj2 = j.Q(optString2).toString();
                        if (optInt > 0 && d(obj) && d(obj2)) {
                            linkedHashMap.put(Integer.valueOf(optInt), new u2.b(obj, obj2));
                        }
                    }
                }
                map = linkedHashMap;
            }
            if (map.isEmpty()) {
                return new C0057a("未解析到节次时间表", jVar);
            }
            try {
                aVar2 = new JSONArray((String) arrayList2.get(3));
            } catch (Throwable th2) {
                aVar2 = new c.a(th2);
            }
            if (aVar2 instanceof c.a) {
                aVar2 = null;
            }
            JSONArray jSONArray2 = (JSONArray) aVar2;
            if (jSONArray2 != null) {
                map2 = new LinkedHashMap();
                int length2 = jSONArray2.length();
                for (int i5 = 0; i5 < length2; i5++) {
                    JSONObject optJSONObject2 = jSONArray2.optJSONObject(i5);
                    if (optJSONObject2 != null) {
                        int optInt2 = optJSONObject2.optInt("id", -1);
                        String optString3 = optJSONObject2.optString("courseName", "");
                        c3.b.d(optString3, "obj.optString(\"courseName\", \"\")");
                        String obj3 = j.Q(optString3).toString();
                        String optString4 = optJSONObject2.optString("note", "");
                        c3.b.d(optString4, "obj.optString(\"note\", \"\")");
                        String obj4 = j.Q(optString4).toString();
                        if (optInt2 >= 0 && (!g.v(obj3))) {
                            map2.put(Integer.valueOf(optInt2), new u2.b(obj3, obj4));
                        }
                    }
                }
            }
            try {
                aVar3 = new JSONArray((String) arrayList2.get(4));
            } catch (Throwable th3) {
                aVar3 = new c.a(th3);
            }
            if (u2.c.a(aVar3) != null) {
                return new C0057a("课程安排段解析失败", jVar);
            }
            JSONArray jSONArray3 = (JSONArray) aVar3;
            ArrayList arrayList3 = new ArrayList();
            int length3 = jSONArray3.length();
            for (int i6 = 0; i6 < length3; i6++) {
                JSONObject optJSONObject3 = jSONArray3.optJSONObject(i6);
                if (optJSONObject3 != null) {
                    int optInt3 = optJSONObject3.optInt("day", 0);
                    int optInt4 = optJSONObject3.optInt("startNode", 0);
                    int optInt5 = optJSONObject3.optInt("step", 1);
                    if (optInt5 < 1) {
                        optInt5 = 1;
                    }
                    int i7 = (optInt5 + optInt4) - 1;
                    u2.b bVar = (u2.b) map.get(Integer.valueOf(optInt4));
                    String str3 = bVar != null ? (String) bVar.c : null;
                    String str4 = str3 == null ? "" : str3;
                    u2.b bVar2 = (u2.b) map.get(Integer.valueOf(i7));
                    String str5 = bVar2 != null ? (String) bVar2.f3705d : null;
                    String str6 = str5 == null ? "" : str5;
                    if ((1 <= optInt3 && optInt3 < 8) && !g.v(str4) && !g.v(str6)) {
                        u2.b bVar3 = (u2.b) map2.get(Integer.valueOf(optJSONObject3.optInt("id", -1)));
                        String obj5 = (bVar3 == null || (str = (String) bVar3.c) == null) ? null : j.Q(str).toString();
                        String str7 = obj5 == null ? "" : obj5;
                        if (!g.v(str7)) {
                            String optString5 = optJSONObject3.optString("room", "");
                            c3.b.d(optString5, "obj.optString(\"room\", \"\")");
                            String obj6 = j.Q(optString5).toString();
                            int optInt6 = optJSONObject3.optInt("type", 0);
                            arrayList3.add(new e1.a(optInt3, str7, str4, str6, obj6, optInt6 != 1 ? optInt6 != 2 ? "all" : "b" : "a", null, null, 192));
                        }
                    }
                }
            }
            return new C0057a("解析完成，共 " + arrayList3.size() + " 节", arrayList3);
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                e.b(inputStream, th4);
                throw th5;
            }
        }
    }

    public static boolean d(String str) {
        Integer t;
        List N = j.N(str, new String[]{":"});
        if (N.size() != 2 || (t = f.t((String) N.get(0))) == null) {
            return false;
        }
        int intValue = t.intValue();
        Integer t3 = f.t((String) N.get(1));
        if (t3 == null) {
            return false;
        }
        int intValue2 = t3.intValue();
        if (intValue >= 0 && intValue < 24) {
            return intValue2 >= 0 && intValue2 < 60;
        }
        return false;
    }
}
