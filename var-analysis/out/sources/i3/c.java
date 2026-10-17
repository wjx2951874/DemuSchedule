package i3;

import java.util.List;
import java.util.regex.Matcher;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final Matcher f2752a;

    /* renamed from: b, reason: collision with root package name */
    public a f2753b;

    public static final class a extends v2.c<String> {
        public a() {
        }

        @Override // v2.a
        public final int a() {
            return c.this.f2752a.groupCount() + 1;
        }

        @Override // v2.a, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof String) {
                return super.contains((String) obj);
            }
            return false;
        }

        @Override // v2.c, java.util.List
        public final Object get(int i4) {
            String group = c.this.f2752a.group(i4);
            return group == null ? "" : group;
        }

        @Override // v2.c, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof String) {
                return super.indexOf((String) obj);
            }
            return -1;
        }

        @Override // v2.c, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof String) {
                return super.lastIndexOf((String) obj);
            }
            return -1;
        }
    }

    public c(Matcher matcher, CharSequence charSequence) {
        c3.b.e(charSequence, "input");
        this.f2752a = matcher;
    }

    public final List<String> a() {
        if (this.f2753b == null) {
            this.f2753b = new a();
        }
        a aVar = this.f2753b;
        c3.b.c(aVar);
        return aVar;
    }
}
