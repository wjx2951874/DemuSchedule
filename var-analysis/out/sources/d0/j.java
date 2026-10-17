package d0;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import java.util.ArrayList;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public static final n.f<String, Typeface> f2331a = new n.f<>(16);

    /* renamed from: b, reason: collision with root package name */
    public static final ThreadPoolExecutor f2332b;
    public static final Object c;

    /* renamed from: d, reason: collision with root package name */
    public static final n.h<String, ArrayList<f0.a<a>>> f2333d;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final Typeface f2334a;

        /* renamed from: b, reason: collision with root package name */
        public final int f2335b;

        public a(int i4) {
            this.f2334a = null;
            this.f2335b = i4;
        }

        @SuppressLint({"WrongConstant"})
        public a(Typeface typeface) {
            this.f2334a = typeface;
            this.f2335b = 0;
        }
    }

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new m());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f2332b = threadPoolExecutor;
        c = new Object();
        f2333d = new n.h<>();
    }

    public static a a(String str, Context context, e eVar, int i4) {
        int i5;
        n.f<String, Typeface> fVar = f2331a;
        Typeface a4 = fVar.a(str);
        if (a4 != null) {
            return new a(a4);
        }
        try {
            k a5 = d.a(context, eVar);
            int i6 = 1;
            l[] lVarArr = a5.f2337b;
            int i7 = a5.f2336a;
            if (i7 != 0) {
                if (i7 == 1) {
                    i5 = -2;
                }
                i5 = -3;
            } else {
                if (lVarArr != null && lVarArr.length != 0) {
                    i6 = 0;
                    for (l lVar : lVarArr) {
                        int i8 = lVar.f2341e;
                        if (i8 != 0) {
                            if (i8 >= 0) {
                                i5 = i8;
                            }
                            i5 = -3;
                        }
                    }
                }
                i5 = i6;
            }
            if (i5 != 0) {
                return new a(i5);
            }
            Typeface b4 = z.d.f3929a.b(context, lVarArr, i4);
            if (b4 == null) {
                return new a(-3);
            }
            fVar.b(str, b4);
            return new a(b4);
        } catch (PackageManager.NameNotFoundException unused) {
            return new a(-1);
        }
    }
}
