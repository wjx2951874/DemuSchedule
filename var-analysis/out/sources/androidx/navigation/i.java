package androidx.navigation;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import androidx.fragment.app.g0;
import androidx.navigation.h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class i {
    public final String c;

    /* renamed from: d, reason: collision with root package name */
    public j f1153d;

    /* renamed from: e, reason: collision with root package name */
    public int f1154e;

    /* renamed from: f, reason: collision with root package name */
    public String f1155f;
    public CharSequence g;

    /* renamed from: h, reason: collision with root package name */
    public ArrayList<h> f1156h;

    /* renamed from: i, reason: collision with root package name */
    public n.i<c> f1157i;

    /* renamed from: j, reason: collision with root package name */
    public HashMap<String, d> f1158j;

    public static class a implements Comparable<a> {
        public final i c;

        /* renamed from: d, reason: collision with root package name */
        public final Bundle f1159d;

        /* renamed from: e, reason: collision with root package name */
        public final boolean f1160e;

        /* renamed from: f, reason: collision with root package name */
        public final boolean f1161f;
        public final int g;

        public a(i iVar, Bundle bundle, boolean z3, boolean z4, int i4) {
            this.c = iVar;
            this.f1159d = bundle;
            this.f1160e = z3;
            this.f1161f = z4;
            this.g = i4;
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final int compareTo(a aVar) {
            boolean z3 = this.f1160e;
            if (z3 && !aVar.f1160e) {
                return 1;
            }
            if (!z3 && aVar.f1160e) {
                return -1;
            }
            Bundle bundle = this.f1159d;
            if (bundle != null && aVar.f1159d == null) {
                return 1;
            }
            if (bundle == null && aVar.f1159d != null) {
                return -1;
            }
            if (bundle != null) {
                int size = bundle.size() - aVar.f1159d.size();
                if (size > 0) {
                    return 1;
                }
                if (size < 0) {
                    return -1;
                }
            }
            boolean z4 = this.f1161f;
            if (z4 && !aVar.f1161f) {
                return 1;
            }
            if (z4 || !aVar.f1161f) {
                return this.g - aVar.g;
            }
            return -1;
        }
    }

    static {
        new HashMap();
    }

    public i(q<? extends i> qVar) {
        this.c = r.b(qVar.getClass());
    }

    public static String c(Context context, int i4) {
        if (i4 <= 16777215) {
            return Integer.toString(i4);
        }
        try {
            return context.getResources().getResourceName(i4);
        } catch (Resources.NotFoundException unused) {
            return Integer.toString(i4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[LOOP:1: B:26:0x0054->B:40:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.os.Bundle a(android.os.Bundle r6) {
        /*
            r5 = this;
            if (r6 != 0) goto Le
            java.util.HashMap<java.lang.String, androidx.navigation.d> r0 = r5.f1158j
            if (r0 == 0) goto Lc
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Le
        Lc:
            r6 = 0
            return r6
        Le:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.util.HashMap<java.lang.String, androidx.navigation.d> r1 = r5.f1158j
            if (r1 == 0) goto L43
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L1f:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L43
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getValue()
            androidx.navigation.d r3 = (androidx.navigation.d) r3
            java.lang.Object r2 = r2.getKey()
            java.lang.String r2 = (java.lang.String) r2
            boolean r4 = r3.c
            if (r4 == 0) goto L1f
            androidx.navigation.o r4 = r3.f1121a
            java.lang.Object r3 = r3.f1123d
            r4.d(r0, r2, r3)
            goto L1f
        L43:
            if (r6 == 0) goto Lbb
            r0.putAll(r6)
            java.util.HashMap<java.lang.String, androidx.navigation.d> r6 = r5.f1158j
            if (r6 == 0) goto Lbb
            java.util.Set r6 = r6.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L54:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto Lbb
            java.lang.Object r1 = r6.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getValue()
            androidx.navigation.d r2 = (androidx.navigation.d) r2
            java.lang.Object r3 = r1.getKey()
            java.lang.String r3 = (java.lang.String) r3
            boolean r4 = r2.f1122b
            if (r4 != 0) goto L7d
            boolean r4 = r0.containsKey(r3)
            if (r4 == 0) goto L7d
            java.lang.Object r4 = r0.get(r3)
            if (r4 != 0) goto L7d
            goto L84
        L7d:
            androidx.navigation.o r2 = r2.f1121a     // Catch: java.lang.ClassCastException -> L84
            r2.a(r3, r0)     // Catch: java.lang.ClassCastException -> L84
            r2 = 1
            goto L85
        L84:
            r2 = 0
        L85:
            if (r2 == 0) goto L88
            goto L54
        L88:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Wrong argument type for '"
            r0.<init>(r2)
            java.lang.Object r2 = r1.getKey()
            java.lang.String r2 = (java.lang.String) r2
            r0.append(r2)
            java.lang.String r2 = "' in argument bundle. "
            r0.append(r2)
            java.lang.Object r1 = r1.getValue()
            androidx.navigation.d r1 = (androidx.navigation.d) r1
            androidx.navigation.o r1 = r1.f1121a
            java.lang.String r1 = r1.b()
            r0.append(r1)
            java.lang.String r1 = " expected."
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r6.<init>(r0)
            throw r6
        Lbb:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.i.a(android.os.Bundle):android.os.Bundle");
    }

    public final c b(int i4) {
        n.i<c> iVar = this.f1157i;
        c cVar = iVar == null ? null : (c) iVar.d(i4, null);
        if (cVar != null) {
            return cVar;
        }
        j jVar = this.f1153d;
        if (jVar != null) {
            return jVar.b(i4);
        }
        return null;
    }

    public a d(g0 g0Var) {
        Bundle bundle;
        int i4;
        int i5;
        Bundle bundle2;
        Matcher matcher;
        HashMap hashMap;
        boolean z3;
        boolean z4;
        ArrayList<h> arrayList = this.f1156h;
        Bundle bundle3 = null;
        if (arrayList == null) {
            return null;
        }
        Iterator<h> it = arrayList.iterator();
        a aVar = null;
        while (it.hasNext()) {
            h next = it.next();
            Uri uri = (Uri) g0Var.f903b;
            if (uri != null) {
                HashMap<String, d> hashMap2 = this.f1158j;
                Map emptyMap = hashMap2 == null ? Collections.emptyMap() : Collections.unmodifiableMap(hashMap2);
                next.getClass();
                Matcher matcher2 = next.c.matcher(uri.toString());
                if (matcher2.matches()) {
                    bundle2 = new Bundle();
                    ArrayList<String> arrayList2 = next.f1145a;
                    int size = arrayList2.size();
                    int i6 = 0;
                    while (true) {
                        if (i6 < size) {
                            String str = arrayList2.get(i6);
                            i6++;
                            String decode = Uri.decode(matcher2.group(i6));
                            d dVar = (d) emptyMap.get(str);
                            if (dVar != null) {
                                o oVar = dVar.f1121a;
                                try {
                                    oVar.d(bundle2, str, oVar.e(decode));
                                } catch (IllegalArgumentException unused) {
                                    z4 = true;
                                }
                            } else {
                                bundle2.putString(str, decode);
                            }
                            z4 = false;
                            if (z4) {
                                break;
                            }
                        } else if (next.f1148e) {
                            HashMap hashMap3 = next.f1146b;
                            for (String str2 : hashMap3.keySet()) {
                                h.a aVar2 = (h.a) hashMap3.get(str2);
                                String queryParameter = uri.getQueryParameter(str2);
                                if (queryParameter != null) {
                                    matcher = Pattern.compile(aVar2.f1151a).matcher(queryParameter);
                                    if (!matcher.matches()) {
                                    }
                                } else {
                                    matcher = null;
                                }
                                int i7 = 0;
                                while (i7 < aVar2.f1152b.size()) {
                                    String decode2 = matcher != null ? Uri.decode(matcher.group(i7 + 1)) : null;
                                    String str3 = aVar2.f1152b.get(i7);
                                    d dVar2 = (d) emptyMap.get(str3);
                                    Uri uri2 = uri;
                                    if (decode2 != null) {
                                        hashMap = hashMap3;
                                        if (decode2.replaceAll("[{}]", "").equals(str3)) {
                                            continue;
                                        } else {
                                            if (dVar2 != null) {
                                                o oVar2 = dVar2.f1121a;
                                                try {
                                                    oVar2.d(bundle2, str3, oVar2.e(decode2));
                                                } catch (IllegalArgumentException unused2) {
                                                    z3 = true;
                                                }
                                            } else {
                                                bundle2.putString(str3, decode2);
                                            }
                                            z3 = false;
                                            if (z3) {
                                            }
                                        }
                                    } else {
                                        hashMap = hashMap3;
                                    }
                                    i7++;
                                    uri = uri2;
                                    hashMap3 = hashMap;
                                }
                            }
                        }
                    }
                    bundle2 = null;
                } else {
                    bundle2 = bundle3;
                }
                bundle = bundle2;
            } else {
                bundle = null;
            }
            String str4 = (String) g0Var.c;
            boolean z5 = str4 != null && str4.equals(next.f1149f);
            String str5 = (String) g0Var.f904d;
            if (str5 != null) {
                String str6 = next.f1150h;
                if (str6 == null || !next.g.matcher(str5).matches()) {
                    i5 = -1;
                } else {
                    String[] split = str6.split("/", -1);
                    String str7 = split[0];
                    String str8 = split[1];
                    String[] split2 = str5.split("/", -1);
                    String str9 = split2[0];
                    String str10 = split2[1];
                    i5 = str7.equals(str9) ? 2 : 0;
                    if (str8.equals(str10)) {
                        i5++;
                    }
                }
                i4 = i5;
            } else {
                i4 = -1;
            }
            if (bundle != null || z5 || i4 > -1) {
                a aVar3 = new a(this, bundle, next.f1147d, z5, i4);
                if (aVar == null || aVar3.compareTo(aVar) > 0) {
                    aVar = aVar3;
                }
            }
            bundle3 = null;
        }
        return aVar;
    }

    public void e(Context context, AttributeSet attributeSet) {
        TypedArray obtainAttributes = context.getResources().obtainAttributes(attributeSet, s.F0);
        int resourceId = obtainAttributes.getResourceId(1, 0);
        this.f1154e = resourceId;
        this.f1155f = null;
        this.f1155f = c(context, resourceId);
        this.g = obtainAttributes.getText(0);
        obtainAttributes.recycle();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("(");
        String str = this.f1155f;
        if (str == null) {
            sb.append("0x");
            str = Integer.toHexString(this.f1154e);
        }
        sb.append(str);
        sb.append(")");
        if (this.g != null) {
            sb.append(" label=");
            sb.append(this.g);
        }
        return sb.toString();
    }
}
