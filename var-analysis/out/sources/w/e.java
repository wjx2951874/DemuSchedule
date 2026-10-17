package w;

import android.util.Log;
import java.lang.reflect.Method;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class e implements Runnable {
    public final /* synthetic */ Object c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f3853d;

    public e(Object obj, Object obj2) {
        this.c = obj;
        this.f3853d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Method method = d.f3843d;
            Object obj = this.f3853d;
            Object obj2 = this.c;
            if (method != null) {
                method.invoke(obj2, obj, Boolean.FALSE, "AppCompat recreation");
            } else {
                d.f3844e.invoke(obj2, obj, Boolean.FALSE);
            }
        } catch (RuntimeException e4) {
            if (e4.getClass() == RuntimeException.class && e4.getMessage() != null && e4.getMessage().startsWith("Unable to stop")) {
                throw e4;
            }
        } catch (Throwable th) {
            Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
        }
    }
}
