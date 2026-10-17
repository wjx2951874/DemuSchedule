package androidx.navigation;

import android.annotation.SuppressLint;
import androidx.fragment.app.u0;
import androidx.navigation.q;
import java.util.HashMap;

@SuppressLint({"TypeParameterUnusedInFormals"})
/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class r {

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap<Class<?>, String> f1190b = new HashMap<>();

    /* renamed from: a, reason: collision with root package name */
    public final HashMap<String, q<? extends i>> f1191a = new HashMap<>();

    public static String b(Class<? extends q> cls) {
        HashMap<Class<?>, String> hashMap = f1190b;
        String str = hashMap.get(cls);
        if (str == null) {
            q.a aVar = (q.a) cls.getAnnotation(q.a.class);
            str = aVar != null ? aVar.value() : null;
            if (!((str == null || str.isEmpty()) ? false : true)) {
                throw new IllegalArgumentException("No @Navigator.Name annotation found for ".concat(cls.getSimpleName()));
            }
            hashMap.put(cls, str);
        }
        return str;
    }

    public final void a(q qVar) {
        String b4 = b(qVar.getClass());
        if (!((b4 == null || b4.isEmpty()) ? false : true)) {
            throw new IllegalArgumentException("navigator name cannot be an empty string");
        }
        this.f1191a.put(b4, qVar);
    }

    public final <T extends q<?>> T c(String str) {
        if (!((str == null || str.isEmpty()) ? false : true)) {
            throw new IllegalArgumentException("navigator name cannot be an empty string");
        }
        q<? extends i> qVar = this.f1191a.get(str);
        if (qVar != null) {
            return qVar;
        }
        throw new IllegalStateException(u0.g("Could not find Navigator with name \"", str, "\". You must call NavController.addNavigator() for each navigation type."));
    }
}
