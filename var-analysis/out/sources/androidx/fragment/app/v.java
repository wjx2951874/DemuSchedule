package androidx.fragment.app;

import androidx.fragment.app.n;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class v {

    /* renamed from: a, reason: collision with root package name */
    public static final n.h<ClassLoader, n.h<String, Class<?>>> f1022a = new n.h<>();

    public static Class<?> b(ClassLoader classLoader, String str) {
        n.h<ClassLoader, n.h<String, Class<?>>> hVar = f1022a;
        n.h<String, Class<?>> orDefault = hVar.getOrDefault(classLoader, null);
        if (orDefault == null) {
            orDefault = new n.h<>();
            hVar.put(classLoader, orDefault);
        }
        Class<?> orDefault2 = orDefault.getOrDefault(str, null);
        if (orDefault2 != null) {
            return orDefault2;
        }
        Class<?> cls = Class.forName(str, false, classLoader);
        orDefault.put(str, cls);
        return cls;
    }

    public static Class<? extends n> c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e4) {
            throw new n.c(u0.g("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e4);
        } catch (ClassNotFoundException e5) {
            throw new n.c(u0.g("Unable to instantiate fragment ", str, ": make sure class name exists"), e5);
        }
    }

    public n a(String str) {
        throw null;
    }
}
