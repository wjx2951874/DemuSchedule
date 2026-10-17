package j3;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public abstract class j extends c {
    public abstract j a();

    @Override // j3.c
    public String toString() {
        j jVar;
        String str;
        int i4 = e.f2824a;
        j jVar2 = l3.c.f2950a;
        if (this == jVar2) {
            str = "Dispatchers.Main";
        } else {
            try {
                jVar = jVar2.a();
            } catch (UnsupportedOperationException unused) {
                jVar = null;
            }
            str = this == jVar ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        return getClass().getSimpleName() + '@' + v2.e.h(this);
    }
}
