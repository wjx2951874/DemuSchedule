package androidx.fragment.app;

import androidx.lifecycle.d;
import java.util.ArrayList;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public abstract class h0 {

    /* renamed from: b, reason: collision with root package name */
    public int f908b;
    public int c;

    /* renamed from: d, reason: collision with root package name */
    public int f909d;

    /* renamed from: e, reason: collision with root package name */
    public int f910e;

    /* renamed from: f, reason: collision with root package name */
    public int f911f;
    public boolean g;

    /* renamed from: i, reason: collision with root package name */
    public String f913i;

    /* renamed from: j, reason: collision with root package name */
    public int f914j;

    /* renamed from: k, reason: collision with root package name */
    public CharSequence f915k;

    /* renamed from: l, reason: collision with root package name */
    public int f916l;

    /* renamed from: m, reason: collision with root package name */
    public CharSequence f917m;

    /* renamed from: n, reason: collision with root package name */
    public ArrayList<String> f918n;
    public ArrayList<String> o;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList<a> f907a = new ArrayList<>();

    /* renamed from: h, reason: collision with root package name */
    public boolean f912h = true;

    /* renamed from: p, reason: collision with root package name */
    public boolean f919p = false;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public int f920a;

        /* renamed from: b, reason: collision with root package name */
        public n f921b;
        public int c;

        /* renamed from: d, reason: collision with root package name */
        public int f922d;

        /* renamed from: e, reason: collision with root package name */
        public int f923e;

        /* renamed from: f, reason: collision with root package name */
        public int f924f;
        public d.c g;

        /* renamed from: h, reason: collision with root package name */
        public d.c f925h;

        public a() {
        }

        public a(int i4, n nVar) {
            this.f920a = i4;
            this.f921b = nVar;
            d.c cVar = d.c.RESUMED;
            this.g = cVar;
            this.f925h = cVar;
        }
    }

    public final void b(a aVar) {
        this.f907a.add(aVar);
        aVar.c = this.f908b;
        aVar.f922d = this.c;
        aVar.f923e = this.f909d;
        aVar.f924f = this.f910e;
    }
}
