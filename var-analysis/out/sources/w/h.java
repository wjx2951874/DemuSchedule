package w;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class h implements Iterable<Intent> {
    public final ArrayList<Intent> c = new ArrayList<>();

    /* renamed from: d, reason: collision with root package name */
    public final Context f3854d;

    public h(Context context) {
        this.f3854d = context;
    }

    public final void a(ComponentName componentName) {
        Context context = this.f3854d;
        ArrayList<Intent> arrayList = this.c;
        int size = arrayList.size();
        while (true) {
            try {
                Intent b4 = g.b(context, componentName);
                if (b4 == null) {
                    return;
                }
                arrayList.add(size, b4);
                componentName = b4.getComponent();
            } catch (PackageManager.NameNotFoundException e4) {
                Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                throw new IllegalArgumentException(e4);
            }
        }
    }

    public final void b() {
        ArrayList<Intent> arrayList = this.c;
        if (arrayList.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[arrayList.size()]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        Object obj = x.a.f3868a;
        this.f3854d.startActivities(intentArr, null);
    }

    @Override // java.lang.Iterable
    @Deprecated
    public final Iterator<Intent> iterator() {
        return this.c.iterator();
    }
}
