package t2;

import d.r;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public abstract class h<TResult> implements Runnable {
    public r c;

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Exception e4) {
            throw new RuntimeException(e4);
        }
    }
}
