package androidx.lifecycle;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final a f1099a;

    /* renamed from: b, reason: collision with root package name */
    public final r f1100b;

    public interface a {
        p a();
    }

    public static abstract class b extends c implements a {
        @Override // androidx.lifecycle.q.a
        public final p a() {
            throw new UnsupportedOperationException("create(String, Class<?>) must be called on implementaions of KeyedFactory");
        }

        public abstract p b();
    }

    public static class c {
    }

    public q(r rVar, a aVar) {
        this.f1099a = aVar;
        this.f1100b = rVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T extends p> T a(Class<T> cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        String concat = "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName);
        r rVar = this.f1100b;
        T t = (T) rVar.f1101a.get(concat);
        boolean isInstance = cls.isInstance(t);
        a aVar = this.f1099a;
        if (!isInstance) {
            t = (T) (aVar instanceof b ? ((b) aVar).b() : aVar.a());
            p put = rVar.f1101a.put(concat, t);
            if (put != null) {
                put.a();
            }
        } else if (aVar instanceof c) {
            ((c) aVar).getClass();
        }
        return t;
    }
}
