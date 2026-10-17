package z;

import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.util.Log;
import androidx.navigation.s;
import java.lang.reflect.Method;
import y.g;

@SuppressLint({"NewApi"})
/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final l f3929a;

    /* renamed from: b, reason: collision with root package name */
    public static final n.f<String, Typeface> f3930b;

    public static class a extends s {

        /* renamed from: c1, reason: collision with root package name */
        public final g.a f3931c1;

        public a(g.a aVar) {
            this.f3931c1 = aVar;
        }
    }

    static {
        l eVar;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 29) {
            eVar = new i();
        } else if (i4 >= 28) {
            eVar = new h();
        } else if (i4 >= 26) {
            eVar = new g();
        } else {
            if (i4 >= 24) {
                Method method = f.f3937d;
                if (method == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                }
                if (method != null) {
                    eVar = new f();
                }
            }
            eVar = i4 >= 21 ? new e() : new l();
        }
        f3929a = eVar;
        f3930b = new n.f<>(16);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0024, code lost:
    
        if (r0.equals(r4) == false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Typeface a(android.content.Context r7, y.c.a r8, android.content.res.Resources r9, int r10, int r11, y.g.a r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z.d.a(android.content.Context, y.c$a, android.content.res.Resources, int, int, y.g$a, boolean):android.graphics.Typeface");
    }

    public static String b(Resources resources, int i4, int i5) {
        return resources.getResourcePackageName(i4) + "-" + i4 + "-" + i5;
    }
}
