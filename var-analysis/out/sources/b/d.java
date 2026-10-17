package b;

import android.content.Intent;
import android.os.Process;
import androidx.activity.ComponentActivity;
import b.a;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class d extends a<String[], Map<String, Boolean>> {
    @Override // b.a
    public final Intent a(ComponentActivity componentActivity, Object obj) {
        return new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", (String[]) obj);
    }

    @Override // b.a
    public final a.C0015a b(ComponentActivity componentActivity, Object obj) {
        String[] strArr = (String[]) obj;
        if (strArr == null || strArr.length == 0) {
            return new a.C0015a(Collections.emptyMap());
        }
        n.b bVar = new n.b();
        boolean z3 = true;
        for (String str : strArr) {
            Object obj2 = x.a.f3868a;
            if (str == null) {
                throw new IllegalArgumentException("permission is null");
            }
            boolean z4 = componentActivity.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
            bVar.put(str, Boolean.valueOf(z4));
            if (!z4) {
                z3 = false;
            }
        }
        if (z3) {
            return new a.C0015a(bVar);
        }
        return null;
    }

    @Override // b.a
    public final Object c(Intent intent, int i4) {
        if (i4 == -1 && intent != null) {
            String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
            if (intArrayExtra != null && stringArrayExtra != null) {
                HashMap hashMap = new HashMap();
                int length = stringArrayExtra.length;
                for (int i5 = 0; i5 < length; i5++) {
                    hashMap.put(stringArrayExtra[i5], Boolean.valueOf(intArrayExtra[i5] == 0));
                }
                return hashMap;
            }
        }
        return Collections.emptyMap();
    }
}
