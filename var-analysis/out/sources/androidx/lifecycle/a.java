package androidx.lifecycle;

import androidx.lifecycle.d;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a {
    public static final a c = new a();

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f1076a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f1077b = new HashMap();

    /* renamed from: androidx.lifecycle.a$a, reason: collision with other inner class name */
    public static class C0007a {

        /* renamed from: a, reason: collision with root package name */
        public final HashMap f1078a = new HashMap();

        /* renamed from: b, reason: collision with root package name */
        public final Map<b, d.b> f1079b;

        public C0007a(HashMap hashMap) {
            this.f1079b = hashMap;
            for (Map.Entry entry : hashMap.entrySet()) {
                d.b bVar = (d.b) entry.getValue();
                List list = (List) this.f1078a.get(bVar);
                if (list == null) {
                    list = new ArrayList();
                    this.f1078a.put(bVar, list);
                }
                list.add(entry.getKey());
            }
        }

        public static void a(List<b> list, h hVar, d.b bVar, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    b bVar2 = list.get(size);
                    bVar2.getClass();
                    try {
                        int i4 = bVar2.f1080a;
                        Method method = bVar2.f1081b;
                        if (i4 == 0) {
                            method.invoke(obj, new Object[0]);
                        } else if (i4 == 1) {
                            method.invoke(obj, hVar);
                        } else if (i4 == 2) {
                            method.invoke(obj, hVar, bVar);
                        }
                    } catch (IllegalAccessException e4) {
                        throw new RuntimeException(e4);
                    } catch (InvocationTargetException e5) {
                        throw new RuntimeException("Failed to call observer method", e5.getCause());
                    }
                }
            }
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final int f1080a;

        /* renamed from: b, reason: collision with root package name */
        public final Method f1081b;

        public b(int i4, Method method) {
            this.f1080a = i4;
            this.f1081b = method;
            method.setAccessible(true);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f1080a == bVar.f1080a && this.f1081b.getName().equals(bVar.f1081b.getName());
        }

        public final int hashCode() {
            return this.f1081b.getName().hashCode() + (this.f1080a * 31);
        }
    }

    public static void c(HashMap hashMap, b bVar, d.b bVar2, Class cls) {
        d.b bVar3 = (d.b) hashMap.get(bVar);
        if (bVar3 == null || bVar2 == bVar3) {
            if (bVar3 == null) {
                hashMap.put(bVar, bVar2);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + bVar.f1081b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + bVar3 + ", new value " + bVar2);
    }

    public final C0007a a(Class<?> cls, Method[] methodArr) {
        int i4;
        Class<? super Object> superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        if (superclass != null) {
            hashMap.putAll(b(superclass).f1079b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry<b, d.b> entry : b(cls2).f1079b.entrySet()) {
                c(hashMap, entry.getKey(), entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e4) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e4);
            }
        }
        boolean z3 = false;
        for (Method method : methodArr) {
            n nVar = (n) method.getAnnotation(n.class);
            if (nVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i4 = 0;
                } else {
                    if (!parameterTypes[0].isAssignableFrom(h.class)) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i4 = 1;
                }
                d.b value = nVar.value();
                if (parameterTypes.length > 1) {
                    if (!parameterTypes[1].isAssignableFrom(d.b.class)) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (value != d.b.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i4 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                c(hashMap, new b(i4, method), value, cls);
                z3 = true;
            }
        }
        C0007a c0007a = new C0007a(hashMap);
        this.f1076a.put(cls, c0007a);
        this.f1077b.put(cls, Boolean.valueOf(z3));
        return c0007a;
    }

    public final C0007a b(Class<?> cls) {
        C0007a c0007a = (C0007a) this.f1076a.get(cls);
        return c0007a != null ? c0007a : a(cls, null);
    }
}
