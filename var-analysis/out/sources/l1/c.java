package l1;

import java.io.File;
import java.util.Comparator;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class c<T> implements Comparator {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(T t, T t3) {
        return v2.e.d(((File) t3).getName(), ((File) t).getName());
    }
}
