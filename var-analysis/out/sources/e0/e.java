package e0;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final d f2368a = new d(null, false);

    /* renamed from: b, reason: collision with root package name */
    public static final d f2369b = new d(null, true);
    public static final d c;

    /* renamed from: d, reason: collision with root package name */
    public static final d f2370d;

    public static class a implements b {

        /* renamed from: a, reason: collision with root package name */
        public static final a f2371a = new a();

        @Override // e0.e.b
        public final int a(CharSequence charSequence, int i4) {
            int i5 = i4 + 0;
            int i6 = 2;
            for (int i7 = 0; i7 < i5 && i6 == 2; i7++) {
                byte directionality = Character.getDirectionality(charSequence.charAt(i7));
                d dVar = e.f2368a;
                if (directionality != 0) {
                    if (directionality != 1 && directionality != 2) {
                        switch (directionality) {
                            case 14:
                            case 15:
                                break;
                            case 16:
                            case 17:
                                break;
                            default:
                                i6 = 2;
                                break;
                        }
                    }
                    i6 = 0;
                }
                i6 = 1;
            }
            return i6;
        }
    }

    public interface b {
        int a(CharSequence charSequence, int i4);
    }

    public static abstract class c implements e0.d {

        /* renamed from: a, reason: collision with root package name */
        public final b f2372a;

        public c(a aVar) {
            this.f2372a = aVar;
        }

        public abstract boolean a();

        public final boolean b(CharSequence charSequence, int i4) {
            if (charSequence == null || i4 < 0 || charSequence.length() - i4 < 0) {
                throw new IllegalArgumentException();
            }
            b bVar = this.f2372a;
            if (bVar == null) {
                return a();
            }
            int a4 = bVar.a(charSequence, i4);
            if (a4 == 0) {
                return true;
            }
            if (a4 != 1) {
                return a();
            }
            return false;
        }
    }

    public static class d extends c {

        /* renamed from: b, reason: collision with root package name */
        public final boolean f2373b;

        public d(a aVar, boolean z3) {
            super(aVar);
            this.f2373b = z3;
        }

        @Override // e0.e.c
        public final boolean a() {
            return this.f2373b;
        }
    }

    static {
        a aVar = a.f2371a;
        c = new d(aVar, false);
        f2370d = new d(aVar, true);
    }
}
