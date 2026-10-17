package l1;

import java.io.File;
import java.io.FileFilter;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final /* synthetic */ class a implements FileFilter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2911a;

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        switch (this.f2911a) {
            case 0:
                String name = file.getName();
                c3.b.d(name, "file.name");
                return name.startsWith("android_log_");
            default:
                String name2 = file.getName();
                c3.b.d(name2, "file.name");
                return name2.startsWith("android_log_");
        }
    }
}
