package androidx.navigation;

import android.os.Bundle;
import android.os.Parcelable;
import java.io.Serializable;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public abstract class o<T> {

    /* renamed from: b, reason: collision with root package name */
    public static final c f1175b = new c();
    public static final d c = new d();

    /* renamed from: d, reason: collision with root package name */
    public static final e f1176d = new e();

    /* renamed from: e, reason: collision with root package name */
    public static final f f1177e = new f();

    /* renamed from: f, reason: collision with root package name */
    public static final g f1178f = new g();
    public static final h g = new h();

    /* renamed from: h, reason: collision with root package name */
    public static final i f1179h = new i();

    /* renamed from: i, reason: collision with root package name */
    public static final j f1180i = new j();

    /* renamed from: j, reason: collision with root package name */
    public static final k f1181j = new k();

    /* renamed from: k, reason: collision with root package name */
    public static final a f1182k = new a();

    /* renamed from: l, reason: collision with root package name */
    public static final b f1183l = new b();

    /* renamed from: a, reason: collision with root package name */
    public final boolean f1184a;

    public class a extends o<String> {
        public a() {
            super(true);
        }

        @Override // androidx.navigation.o
        public final Object a(String str, Bundle bundle) {
            return (String) bundle.get(str);
        }

        @Override // androidx.navigation.o
        public final String b() {
            return "string";
        }

        @Override // androidx.navigation.o
        /* renamed from: c */
        public final String e(String str) {
            return str;
        }

        @Override // androidx.navigation.o
        public final void d(Bundle bundle, String str, String str2) {
            bundle.putString(str, str2);
        }
    }

    public class b extends o<String[]> {
        public b() {
            super(true);
        }

        @Override // androidx.navigation.o
        public final Object a(String str, Bundle bundle) {
            return (String[]) bundle.get(str);
        }

        @Override // androidx.navigation.o
        public final String b() {
            return "string[]";
        }

        @Override // androidx.navigation.o
        /* renamed from: c */
        public final String[] e(String str) {
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // androidx.navigation.o
        public final void d(Bundle bundle, String str, String[] strArr) {
            bundle.putStringArray(str, strArr);
        }
    }

    public class c extends o<Integer> {
        public c() {
            super(false);
        }

        @Override // androidx.navigation.o
        public final Object a(String str, Bundle bundle) {
            return (Integer) bundle.get(str);
        }

        @Override // androidx.navigation.o
        public final String b() {
            return "integer";
        }

        @Override // androidx.navigation.o
        /* renamed from: c */
        public final Integer e(String str) {
            return Integer.valueOf(str.startsWith("0x") ? Integer.parseInt(str.substring(2), 16) : Integer.parseInt(str));
        }

        @Override // androidx.navigation.o
        public final void d(Bundle bundle, String str, Integer num) {
            bundle.putInt(str, num.intValue());
        }
    }

    public class d extends o<Integer> {
        public d() {
            super(false);
        }

        @Override // androidx.navigation.o
        public final Object a(String str, Bundle bundle) {
            return (Integer) bundle.get(str);
        }

        @Override // androidx.navigation.o
        public final String b() {
            return "reference";
        }

        @Override // androidx.navigation.o
        /* renamed from: c */
        public final Integer e(String str) {
            return Integer.valueOf(str.startsWith("0x") ? Integer.parseInt(str.substring(2), 16) : Integer.parseInt(str));
        }

        @Override // androidx.navigation.o
        public final void d(Bundle bundle, String str, Integer num) {
            bundle.putInt(str, num.intValue());
        }
    }

    public class e extends o<int[]> {
        public e() {
            super(true);
        }

        @Override // androidx.navigation.o
        public final Object a(String str, Bundle bundle) {
            return (int[]) bundle.get(str);
        }

        @Override // androidx.navigation.o
        public final String b() {
            return "integer[]";
        }

        @Override // androidx.navigation.o
        /* renamed from: c */
        public final int[] e(String str) {
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // androidx.navigation.o
        public final void d(Bundle bundle, String str, int[] iArr) {
            bundle.putIntArray(str, iArr);
        }
    }

    public class f extends o<Long> {
        public f() {
            super(false);
        }

        @Override // androidx.navigation.o
        public final Object a(String str, Bundle bundle) {
            return (Long) bundle.get(str);
        }

        @Override // androidx.navigation.o
        public final String b() {
            return "long";
        }

        @Override // androidx.navigation.o
        /* renamed from: c */
        public final Long e(String str) {
            if (str.endsWith("L")) {
                str = str.substring(0, str.length() - 1);
            }
            return Long.valueOf(str.startsWith("0x") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str));
        }

        @Override // androidx.navigation.o
        public final void d(Bundle bundle, String str, Long l4) {
            bundle.putLong(str, l4.longValue());
        }
    }

    public class g extends o<long[]> {
        public g() {
            super(true);
        }

        @Override // androidx.navigation.o
        public final Object a(String str, Bundle bundle) {
            return (long[]) bundle.get(str);
        }

        @Override // androidx.navigation.o
        public final String b() {
            return "long[]";
        }

        @Override // androidx.navigation.o
        /* renamed from: c */
        public final long[] e(String str) {
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // androidx.navigation.o
        public final void d(Bundle bundle, String str, long[] jArr) {
            bundle.putLongArray(str, jArr);
        }
    }

    public class h extends o<Float> {
        public h() {
            super(false);
        }

        @Override // androidx.navigation.o
        public final Object a(String str, Bundle bundle) {
            return (Float) bundle.get(str);
        }

        @Override // androidx.navigation.o
        public final String b() {
            return "float";
        }

        @Override // androidx.navigation.o
        /* renamed from: c */
        public final Float e(String str) {
            return Float.valueOf(Float.parseFloat(str));
        }

        @Override // androidx.navigation.o
        public final void d(Bundle bundle, String str, Float f4) {
            bundle.putFloat(str, f4.floatValue());
        }
    }

    public class i extends o<float[]> {
        public i() {
            super(true);
        }

        @Override // androidx.navigation.o
        public final Object a(String str, Bundle bundle) {
            return (float[]) bundle.get(str);
        }

        @Override // androidx.navigation.o
        public final String b() {
            return "float[]";
        }

        @Override // androidx.navigation.o
        /* renamed from: c */
        public final float[] e(String str) {
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // androidx.navigation.o
        public final void d(Bundle bundle, String str, float[] fArr) {
            bundle.putFloatArray(str, fArr);
        }
    }

    public class j extends o<Boolean> {
        public j() {
            super(false);
        }

        @Override // androidx.navigation.o
        public final Object a(String str, Bundle bundle) {
            return (Boolean) bundle.get(str);
        }

        @Override // androidx.navigation.o
        public final String b() {
            return "boolean";
        }

        @Override // androidx.navigation.o
        /* renamed from: c */
        public final Boolean e(String str) {
            if ("true".equals(str)) {
                return Boolean.TRUE;
            }
            if ("false".equals(str)) {
                return Boolean.FALSE;
            }
            throw new IllegalArgumentException("A boolean NavType only accepts \"true\" or \"false\" values.");
        }

        @Override // androidx.navigation.o
        public final void d(Bundle bundle, String str, Boolean bool) {
            bundle.putBoolean(str, bool.booleanValue());
        }
    }

    public class k extends o<boolean[]> {
        public k() {
            super(true);
        }

        @Override // androidx.navigation.o
        public final Object a(String str, Bundle bundle) {
            return (boolean[]) bundle.get(str);
        }

        @Override // androidx.navigation.o
        public final String b() {
            return "boolean[]";
        }

        @Override // androidx.navigation.o
        /* renamed from: c */
        public final boolean[] e(String str) {
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // androidx.navigation.o
        public final void d(Bundle bundle, String str, boolean[] zArr) {
            bundle.putBooleanArray(str, zArr);
        }
    }

    public static final class l<D extends Enum> extends p<D> {

        /* renamed from: n, reason: collision with root package name */
        public final Class<D> f1185n;

        public l(Class<D> cls) {
            super(cls, 0);
            if (cls.isEnum()) {
                this.f1185n = cls;
                return;
            }
            throw new IllegalArgumentException(cls + " is not an Enum type.");
        }

        @Override // androidx.navigation.o.p, androidx.navigation.o
        public final String b() {
            return this.f1185n.getName();
        }

        @Override // androidx.navigation.o.p
        /* renamed from: f, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public final D e(String str) {
            Class<D> cls = this.f1185n;
            for (D d4 : cls.getEnumConstants()) {
                if (d4.name().equals(str)) {
                    return d4;
                }
            }
            throw new IllegalArgumentException("Enum value " + str + " not found for type " + cls.getName() + ".");
        }
    }

    public static final class m<D extends Parcelable> extends o<D[]> {

        /* renamed from: m, reason: collision with root package name */
        public final Class<D[]> f1186m;

        public m(Class<D> cls) {
            super(true);
            if (!Parcelable.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException(cls + " does not implement Parcelable.");
            }
            try {
                this.f1186m = (Class<D[]>) Class.forName("[L" + cls.getName() + ";");
            } catch (ClassNotFoundException e4) {
                throw new RuntimeException(e4);
            }
        }

        @Override // androidx.navigation.o
        public final Object a(String str, Bundle bundle) {
            return (Parcelable[]) bundle.get(str);
        }

        @Override // androidx.navigation.o
        public final String b() {
            return this.f1186m.getName();
        }

        @Override // androidx.navigation.o
        /* renamed from: c */
        public final Object e(String str) {
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // androidx.navigation.o
        public final void d(Bundle bundle, String str, Object obj) {
            Parcelable[] parcelableArr = (Parcelable[]) obj;
            this.f1186m.cast(parcelableArr);
            bundle.putParcelableArray(str, parcelableArr);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || m.class != obj.getClass()) {
                return false;
            }
            return this.f1186m.equals(((m) obj).f1186m);
        }

        public final int hashCode() {
            return this.f1186m.hashCode();
        }
    }

    public static final class n<D> extends o<D> {

        /* renamed from: m, reason: collision with root package name */
        public final Class<D> f1187m;

        public n(Class<D> cls) {
            super(true);
            if (Parcelable.class.isAssignableFrom(cls) || Serializable.class.isAssignableFrom(cls)) {
                this.f1187m = cls;
                return;
            }
            throw new IllegalArgumentException(cls + " does not implement Parcelable or Serializable.");
        }

        @Override // androidx.navigation.o
        public final Object a(String str, Bundle bundle) {
            return bundle.get(str);
        }

        @Override // androidx.navigation.o
        public final String b() {
            return this.f1187m.getName();
        }

        @Override // androidx.navigation.o
        /* renamed from: c */
        public final D e(String str) {
            throw new UnsupportedOperationException("Parcelables don't support default values.");
        }

        @Override // androidx.navigation.o
        public final void d(Bundle bundle, String str, D d4) {
            this.f1187m.cast(d4);
            if (d4 == null || (d4 instanceof Parcelable)) {
                bundle.putParcelable(str, (Parcelable) d4);
            } else if (d4 instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) d4);
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || n.class != obj.getClass()) {
                return false;
            }
            return this.f1187m.equals(((n) obj).f1187m);
        }

        public final int hashCode() {
            return this.f1187m.hashCode();
        }
    }

    /* renamed from: androidx.navigation.o$o, reason: collision with other inner class name */
    public static final class C0010o<D extends Serializable> extends o<D[]> {

        /* renamed from: m, reason: collision with root package name */
        public final Class<D[]> f1188m;

        public C0010o(Class<D> cls) {
            super(true);
            if (!Serializable.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException(cls + " does not implement Serializable.");
            }
            try {
                this.f1188m = (Class<D[]>) Class.forName("[L" + cls.getName() + ";");
            } catch (ClassNotFoundException e4) {
                throw new RuntimeException(e4);
            }
        }

        @Override // androidx.navigation.o
        public final Object a(String str, Bundle bundle) {
            return (Serializable[]) bundle.get(str);
        }

        @Override // androidx.navigation.o
        public final String b() {
            return this.f1188m.getName();
        }

        @Override // androidx.navigation.o
        /* renamed from: c */
        public final Object e(String str) {
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v1, types: [java.io.Serializable, java.io.Serializable[], java.lang.Object] */
        @Override // androidx.navigation.o
        public final void d(Bundle bundle, String str, Object obj) {
            ?? r4 = (Serializable[]) obj;
            this.f1188m.cast(r4);
            bundle.putSerializable(str, r4);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C0010o.class != obj.getClass()) {
                return false;
            }
            return this.f1188m.equals(((C0010o) obj).f1188m);
        }

        public final int hashCode() {
            return this.f1188m.hashCode();
        }
    }

    public static class p<D extends Serializable> extends o<D> {

        /* renamed from: m, reason: collision with root package name */
        public final Class<D> f1189m;

        public p(Class<D> cls) {
            super(true);
            if (!Serializable.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException(cls + " does not implement Serializable.");
            }
            if (!cls.isEnum()) {
                this.f1189m = cls;
                return;
            }
            throw new IllegalArgumentException(cls + " is an Enum. You should use EnumType instead.");
        }

        public p(Class cls, int i4) {
            super(false);
            if (Serializable.class.isAssignableFrom(cls)) {
                this.f1189m = cls;
                return;
            }
            throw new IllegalArgumentException(cls + " does not implement Serializable.");
        }

        @Override // androidx.navigation.o
        public final Object a(String str, Bundle bundle) {
            return (Serializable) bundle.get(str);
        }

        @Override // androidx.navigation.o
        public String b() {
            return this.f1189m.getName();
        }

        @Override // androidx.navigation.o
        public final void d(Bundle bundle, String str, Object obj) {
            Serializable serializable = (Serializable) obj;
            this.f1189m.cast(serializable);
            bundle.putSerializable(str, serializable);
        }

        @Override // androidx.navigation.o
        public D e(String str) {
            throw new UnsupportedOperationException("Serializables don't support default values.");
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof p) {
                return this.f1189m.equals(((p) obj).f1189m);
            }
            return false;
        }

        public final int hashCode() {
            return this.f1189m.hashCode();
        }
    }

    public o(boolean z3) {
        this.f1184a = z3;
    }

    public abstract Object a(String str, Bundle bundle);

    public abstract String b();

    /* renamed from: c */
    public abstract T e(String str);

    public abstract void d(Bundle bundle, String str, T t);

    public final String toString() {
        return b();
    }
}
