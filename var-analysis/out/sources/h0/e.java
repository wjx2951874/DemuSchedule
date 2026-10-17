package h0;

import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.List;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final Object f2586a;

    public static class a extends AccessibilityNodeProvider {

        /* renamed from: a, reason: collision with root package name */
        public final e f2587a;

        public a(e eVar) {
            this.f2587a = eVar;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i4) {
            d a4 = this.f2587a.a(i4);
            if (a4 == null) {
                return null;
            }
            return a4.f2572a;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i4) {
            this.f2587a.getClass();
            return null;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final boolean performAction(int i4, int i5, Bundle bundle) {
            return this.f2587a.c(i4, i5, bundle);
        }
    }

    public static class b extends a {
        public b(e eVar) {
            super(eVar);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final AccessibilityNodeInfo findFocus(int i4) {
            d b4 = this.f2587a.b(i4);
            if (b4 == null) {
                return null;
            }
            return b4.f2572a;
        }
    }

    public static class c extends b {
        public c(e eVar) {
            super(eVar);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final void addExtraDataToAccessibilityNodeInfo(int i4, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            this.f2587a.getClass();
        }
    }

    public e() {
        this.f2586a = Build.VERSION.SDK_INT >= 26 ? new c(this) : new b(this);
    }

    public e(AccessibilityNodeProvider accessibilityNodeProvider) {
        this.f2586a = accessibilityNodeProvider;
    }

    public d a(int i4) {
        return null;
    }

    public d b(int i4) {
        return null;
    }

    public boolean c(int i4, int i5, Bundle bundle) {
        return false;
    }
}
