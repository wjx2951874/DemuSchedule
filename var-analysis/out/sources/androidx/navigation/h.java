package androidx.navigation;

import android.net.Uri;
import androidx.fragment.app.u0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class h {

    /* renamed from: i, reason: collision with root package name */
    public static final Pattern f1144i = Pattern.compile("^[a-zA-Z]+[+\\w\\-.]*:");

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList<String> f1145a = new ArrayList<>();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f1146b = new HashMap();
    public final Pattern c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f1147d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f1148e;

    /* renamed from: f, reason: collision with root package name */
    public final String f1149f;
    public final Pattern g;

    /* renamed from: h, reason: collision with root package name */
    public final String f1150h;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public String f1151a;

        /* renamed from: b, reason: collision with root package name */
        public final ArrayList<String> f1152b = new ArrayList<>();
    }

    public h(String str, String str2, String str3) {
        this.c = null;
        this.f1147d = false;
        this.f1148e = false;
        this.g = null;
        this.f1149f = str2;
        this.f1150h = str3;
        int i4 = 1;
        if (str != null) {
            Uri parse = Uri.parse(str);
            boolean z3 = parse.getQuery() != null;
            this.f1148e = z3;
            StringBuilder sb = new StringBuilder("^");
            if (!f1144i.matcher(str).find()) {
                sb.append("http[s]?://");
            }
            Pattern compile = Pattern.compile("\\{(.+?)\\}");
            if (z3) {
                Matcher matcher = Pattern.compile("(\\?)").matcher(str);
                if (matcher.find()) {
                    a(str.substring(0, matcher.start()), sb, compile);
                }
                this.f1147d = false;
                for (String str4 : parse.getQueryParameterNames()) {
                    StringBuilder sb2 = new StringBuilder();
                    String queryParameter = parse.getQueryParameter(str4);
                    Matcher matcher2 = compile.matcher(queryParameter);
                    a aVar = new a();
                    int i5 = 0;
                    while (matcher2.find()) {
                        aVar.f1152b.add(matcher2.group(i4));
                        sb2.append(Pattern.quote(queryParameter.substring(i5, matcher2.start())));
                        sb2.append("(.+?)?");
                        i5 = matcher2.end();
                        i4 = 1;
                    }
                    if (i5 < queryParameter.length()) {
                        sb2.append(Pattern.quote(queryParameter.substring(i5)));
                    }
                    aVar.f1151a = sb2.toString().replace(".*", "\\E.*\\Q");
                    this.f1146b.put(str4, aVar);
                    i4 = 1;
                }
            } else {
                this.f1147d = a(str, sb, compile);
            }
            this.c = Pattern.compile(sb.toString().replace(".*", "\\E.*\\Q"), 2);
        }
        if (str3 != null) {
            if (!Pattern.compile("^[\\s\\S]+/[\\s\\S]+$").matcher(str3).matches()) {
                throw new IllegalArgumentException(u0.g("The given mimeType ", str3, " does not match to required \"type/subtype\" format"));
            }
            String[] split = str3.split("/", -1);
            this.g = Pattern.compile(("^(" + split[0] + "|[*]+)/(" + split[1] + "|[*]+)$").replace("*|[*]", "[\\s\\S]"));
        }
    }

    public final boolean a(String str, StringBuilder sb, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        boolean z3 = !str.contains(".*");
        int i4 = 0;
        while (matcher.find()) {
            this.f1145a.add(matcher.group(1));
            sb.append(Pattern.quote(str.substring(i4, matcher.start())));
            sb.append("(.+?)");
            i4 = matcher.end();
            z3 = false;
        }
        if (i4 < str.length()) {
            sb.append(Pattern.quote(str.substring(i4)));
        }
        sb.append("($|(\\?(.)*))");
        return z3;
    }
}
