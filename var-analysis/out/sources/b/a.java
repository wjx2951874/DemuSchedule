package b;

import android.annotation.SuppressLint;
import android.content.Intent;
import androidx.activity.ComponentActivity;
import java.util.Map;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public abstract class a<I, O> {

    /* renamed from: b.a$a, reason: collision with other inner class name */
    public static final class C0015a<T> {

        /* renamed from: a, reason: collision with root package name */
        @SuppressLint({"UnknownNullness"})
        public final T f1562a;

        /* JADX WARN: Multi-variable type inference failed */
        public C0015a(@SuppressLint({"UnknownNullness"}) Map map) {
            this.f1562a = map;
        }
    }

    public abstract Intent a(ComponentActivity componentActivity, @SuppressLint({"UnknownNullness"}) Object obj);

    public C0015a b(ComponentActivity componentActivity, @SuppressLint({"UnknownNullness"}) Object obj) {
        return null;
    }

    @SuppressLint({"UnknownNullness"})
    public abstract Object c(Intent intent, int i4);
}
