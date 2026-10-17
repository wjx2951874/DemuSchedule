package p0;

import androidx.activity.result.c;
import androidx.lifecycle.h;
import androidx.lifecycle.l;
import androidx.lifecycle.m;
import androidx.lifecycle.p;
import androidx.lifecycle.q;
import androidx.lifecycle.r;
import androidx.navigation.s;
import java.io.PrintWriter;
import n.i;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a extends c {
    public final h c;

    /* renamed from: d, reason: collision with root package name */
    public final b f3289d;

    /* renamed from: p0.a$a, reason: collision with other inner class name */
    public static class C0059a<D> extends l<D> {
        @Override // androidx.lifecycle.LiveData
        public final void e() {
            throw null;
        }

        @Override // androidx.lifecycle.LiveData
        public final void f() {
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.LiveData
        public final void g(m<? super D> mVar) {
            super.g(mVar);
        }

        @Override // androidx.lifecycle.l
        public final void h(D d4) {
            throw null;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #0 : ");
            s.k(null, sb);
            sb.append("}}");
            return sb.toString();
        }
    }

    public static class b extends p {
        public static final C0060a c = new C0060a();

        /* renamed from: b, reason: collision with root package name */
        public final i<C0059a> f3290b = new i<>();

        /* renamed from: p0.a$b$a, reason: collision with other inner class name */
        public static class C0060a implements q.a {
            @Override // androidx.lifecycle.q.a
            public final p a() {
                return new b();
            }
        }

        @Override // androidx.lifecycle.p
        public final void a() {
            i<C0059a> iVar = this.f3290b;
            if (iVar.f() > 0) {
                iVar.g(0).getClass();
                throw null;
            }
            int i4 = iVar.f3074f;
            Object[] objArr = iVar.f3073e;
            for (int i5 = 0; i5 < i4; i5++) {
                objArr[i5] = null;
            }
            iVar.f3074f = 0;
            iVar.c = false;
        }
    }

    public a(h hVar, r rVar) {
        this.c = hVar;
        this.f3289d = (b) new q(rVar, b.c).a(b.class);
    }

    @Deprecated
    public final void m(String str, PrintWriter printWriter) {
        i<C0059a> iVar = this.f3289d.f3290b;
        if (iVar.f() > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String str2 = str + "    ";
            if (iVar.f() <= 0) {
                return;
            }
            C0059a g = iVar.g(0);
            printWriter.print(str);
            printWriter.print("  #");
            if (iVar.c) {
                iVar.c();
            }
            printWriter.print(iVar.f3072d[0]);
            printWriter.print(": ");
            printWriter.println(g.toString());
            printWriter.print(str2);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mArgs=");
            printWriter.println((Object) null);
            printWriter.print(str2);
            printWriter.print("mLoader=");
            printWriter.println((Object) null);
            throw null;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        s.k(this.c, sb);
        sb.append("}}");
        return sb.toString();
    }
}
