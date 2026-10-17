package w;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final Class<?> f3841a;

    /* renamed from: b, reason: collision with root package name */
    public static final Field f3842b;
    public static final Field c;

    /* renamed from: d, reason: collision with root package name */
    public static final Method f3843d;

    /* renamed from: e, reason: collision with root package name */
    public static final Method f3844e;

    /* renamed from: f, reason: collision with root package name */
    public static final Method f3845f;
    public static final Handler g = new Handler(Looper.getMainLooper());

    public class a implements Runnable {
        public final /* synthetic */ c c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Object f3846d;

        public a(c cVar, Object obj) {
            this.c = cVar;
            this.f3846d = obj;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.c.f3848a = this.f3846d;
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ Application c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ c f3847d;

        public b(Application application, c cVar) {
            this.c = application;
            this.f3847d = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.c.unregisterActivityLifecycleCallbacks(this.f3847d);
        }
    }

    public static final class c implements Application.ActivityLifecycleCallbacks {

        /* renamed from: a, reason: collision with root package name */
        public Object f3848a;

        /* renamed from: b, reason: collision with root package name */
        public Activity f3849b;
        public final int c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f3850d = false;

        /* renamed from: e, reason: collision with root package name */
        public boolean f3851e = false;

        /* renamed from: f, reason: collision with root package name */
        public boolean f3852f = false;

        public c(Activity activity) {
            this.f3849b = activity;
            this.c = activity.hashCode();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            if (this.f3849b == activity) {
                this.f3849b = null;
                this.f3851e = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            if (!this.f3851e || this.f3852f || this.f3850d) {
                return;
            }
            Object obj = this.f3848a;
            boolean z3 = false;
            try {
                Object obj2 = d.c.get(activity);
                if (obj2 == obj && activity.hashCode() == this.c) {
                    d.g.postAtFrontOfQueue(new e(d.f3842b.get(activity), obj2));
                    z3 = true;
                }
            } catch (Throwable th) {
                Log.e("ActivityRecreator", "Exception while fetching field values", th);
            }
            if (z3) {
                this.f3852f = true;
                this.f3848a = null;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            if (this.f3849b == activity) {
                this.f3850d = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0086 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    static {
        /*
            java.lang.Class<android.app.Activity> r0 = android.app.Activity.class
            android.os.Handler r1 = new android.os.Handler
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            r1.<init>(r2)
            w.d.g = r1
            r1 = 0
            java.lang.String r2 = "android.app.ActivityThread"
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch: java.lang.Throwable -> L15
            goto L16
        L15:
            r2 = r1
        L16:
            w.d.f3841a = r2
            r2 = 1
            java.lang.String r3 = "mMainThread"
            java.lang.reflect.Field r3 = r0.getDeclaredField(r3)     // Catch: java.lang.Throwable -> L23
            r3.setAccessible(r2)     // Catch: java.lang.Throwable -> L23
            goto L24
        L23:
            r3 = r1
        L24:
            w.d.f3842b = r3
            java.lang.String r3 = "mToken"
            java.lang.reflect.Field r0 = r0.getDeclaredField(r3)     // Catch: java.lang.Throwable -> L30
            r0.setAccessible(r2)     // Catch: java.lang.Throwable -> L30
            goto L32
        L30:
            r0 = r1
        L32:
            w.d.c = r0
            java.lang.Class<?> r0 = w.d.f3841a
            r3 = 0
            r4 = 3
            java.lang.String r5 = "performStopActivity"
            r6 = 2
            java.lang.Class<android.os.IBinder> r7 = android.os.IBinder.class
            if (r0 != 0) goto L40
            goto L55
        L40:
            java.lang.Class[] r8 = new java.lang.Class[r4]     // Catch: java.lang.Throwable -> L54
            r8[r3] = r7     // Catch: java.lang.Throwable -> L54
            java.lang.Class r9 = java.lang.Boolean.TYPE     // Catch: java.lang.Throwable -> L54
            r8[r2] = r9     // Catch: java.lang.Throwable -> L54
            java.lang.Class<java.lang.String> r9 = java.lang.String.class
            r8[r6] = r9     // Catch: java.lang.Throwable -> L54
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r5, r8)     // Catch: java.lang.Throwable -> L54
            r0.setAccessible(r2)     // Catch: java.lang.Throwable -> L54
            goto L56
        L54:
        L55:
            r0 = r1
        L56:
            w.d.f3843d = r0
            java.lang.Class<?> r0 = w.d.f3841a
            if (r0 != 0) goto L5d
            goto L6d
        L5d:
            java.lang.Class[] r8 = new java.lang.Class[r6]     // Catch: java.lang.Throwable -> L6d
            r8[r3] = r7     // Catch: java.lang.Throwable -> L6d
            java.lang.Class r9 = java.lang.Boolean.TYPE     // Catch: java.lang.Throwable -> L6d
            r8[r2] = r9     // Catch: java.lang.Throwable -> L6d
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r5, r8)     // Catch: java.lang.Throwable -> L6d
            r0.setAccessible(r2)     // Catch: java.lang.Throwable -> L6d
            goto L6e
        L6d:
            r0 = r1
        L6e:
            w.d.f3844e = r0
            java.lang.Class<?> r0 = w.d.f3841a
            java.lang.Class<android.content.res.Configuration> r5 = android.content.res.Configuration.class
            java.lang.Class<java.util.List> r8 = java.util.List.class
            int r9 = android.os.Build.VERSION.SDK_INT
            r10 = 26
            if (r9 == r10) goto L83
            r10 = 27
            if (r9 != r10) goto L81
            goto L83
        L81:
            r9 = 0
            goto L84
        L83:
            r9 = 1
        L84:
            if (r9 == 0) goto Lb3
            if (r0 != 0) goto L89
            goto Lb3
        L89:
            java.lang.String r9 = "requestRelaunchActivity"
            r10 = 9
            java.lang.Class[] r10 = new java.lang.Class[r10]     // Catch: java.lang.Throwable -> Lb3
            r10[r3] = r7     // Catch: java.lang.Throwable -> Lb3
            r10[r2] = r8     // Catch: java.lang.Throwable -> Lb3
            r10[r6] = r8     // Catch: java.lang.Throwable -> Lb3
            java.lang.Class r3 = java.lang.Integer.TYPE     // Catch: java.lang.Throwable -> Lb3
            r10[r4] = r3     // Catch: java.lang.Throwable -> Lb3
            java.lang.Class r3 = java.lang.Boolean.TYPE     // Catch: java.lang.Throwable -> Lb3
            r4 = 4
            r10[r4] = r3     // Catch: java.lang.Throwable -> Lb3
            r4 = 5
            r10[r4] = r5     // Catch: java.lang.Throwable -> Lb3
            r4 = 6
            r10[r4] = r5     // Catch: java.lang.Throwable -> Lb3
            r4 = 7
            r10[r4] = r3     // Catch: java.lang.Throwable -> Lb3
            r4 = 8
            r10[r4] = r3     // Catch: java.lang.Throwable -> Lb3
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r9, r10)     // Catch: java.lang.Throwable -> Lb3
            r0.setAccessible(r2)     // Catch: java.lang.Throwable -> Lb3
            r1 = r0
        Lb3:
            w.d.f3845f = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: w.d.<clinit>():void");
    }

    public static boolean a(Activity activity) {
        Object obj;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 28) {
            activity.recreate();
            return true;
        }
        boolean z3 = i4 == 26 || i4 == 27;
        Method method = f3845f;
        if (z3 && method == null) {
            return false;
        }
        if (f3844e == null && f3843d == null) {
            return false;
        }
        try {
            Object obj2 = c.get(activity);
            if (obj2 == null || (obj = f3842b.get(activity)) == null) {
                return false;
            }
            Application application = activity.getApplication();
            c cVar = new c(activity);
            application.registerActivityLifecycleCallbacks(cVar);
            Handler handler = g;
            handler.post(new a(cVar, obj2));
            try {
                if (i4 == 26 || i4 == 27) {
                    Boolean bool = Boolean.FALSE;
                    method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                } else {
                    activity.recreate();
                }
                return true;
            } finally {
                handler.post(new b(application, cVar));
            }
        } catch (Throwable unused) {
            return false;
        }
    }
}
