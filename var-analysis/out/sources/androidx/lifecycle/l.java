package androidx.lifecycle;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class l<T> extends LiveData<T> {
    public void h(T t) {
        LiveData.a("setValue");
        this.g++;
        this.f1066e = t;
        c(null);
    }
}
