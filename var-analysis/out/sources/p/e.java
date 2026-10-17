package p;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3273a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f3274b;
    public int c;

    public e(int i4, int i5) {
        this.f3273a = i5;
        if (i5 != 1) {
            if (i4 <= 0) {
                throw new IllegalArgumentException("The max pool size must be > 0");
            }
            this.f3274b = new Object[i4];
        } else {
            if (i4 <= 0) {
                throw new IllegalArgumentException("The max pool size must be > 0");
            }
            this.f3274b = new Object[i4];
        }
    }

    public Object a() {
        int i4 = this.f3273a;
        Object[] objArr = this.f3274b;
        switch (i4) {
            case 0:
                int i5 = this.c;
                if (i5 <= 0) {
                    return null;
                }
                int i6 = i5 - 1;
                Object obj = objArr[i6];
                objArr[i6] = null;
                this.c = i6;
                return obj;
            default:
                int i7 = this.c;
                if (i7 <= 0) {
                    return null;
                }
                int i8 = i7 - 1;
                Object obj2 = objArr[i8];
                objArr[i8] = null;
                this.c = i8;
                return obj2;
        }
    }

    public boolean b(Object obj) {
        int i4;
        boolean z3;
        int i5 = this.f3273a;
        Object[] objArr = this.f3274b;
        switch (i5) {
            case 0:
                int i6 = this.c;
                if (i6 >= objArr.length) {
                    return false;
                }
                objArr[i6] = obj;
                this.c = i6 + 1;
                return true;
            default:
                int i7 = 0;
                while (true) {
                    i4 = this.c;
                    if (i7 >= i4) {
                        z3 = false;
                    } else if (objArr[i7] == obj) {
                        z3 = true;
                    } else {
                        i7++;
                    }
                }
                if (z3) {
                    throw new IllegalStateException("Already in the pool!");
                }
                if (i4 >= objArr.length) {
                    return false;
                }
                objArr[i4] = obj;
                this.c = i4 + 1;
                return true;
        }
    }
}
