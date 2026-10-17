package m0;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import g0.s;
import h0.d;
import h0.e;
import java.util.ArrayList;
import java.util.WeakHashMap;
import m0.b;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public abstract class a extends g0.a {

    /* renamed from: n, reason: collision with root package name */
    public static final Rect f2955n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
    public static final C0054a o = new C0054a();

    /* renamed from: p, reason: collision with root package name */
    public static final b f2956p = new b();

    /* renamed from: h, reason: collision with root package name */
    public final AccessibilityManager f2960h;

    /* renamed from: i, reason: collision with root package name */
    public final View f2961i;

    /* renamed from: j, reason: collision with root package name */
    public c f2962j;

    /* renamed from: d, reason: collision with root package name */
    public final Rect f2957d = new Rect();

    /* renamed from: e, reason: collision with root package name */
    public final Rect f2958e = new Rect();

    /* renamed from: f, reason: collision with root package name */
    public final Rect f2959f = new Rect();
    public final int[] g = new int[2];

    /* renamed from: k, reason: collision with root package name */
    public int f2963k = Integer.MIN_VALUE;

    /* renamed from: l, reason: collision with root package name */
    public int f2964l = Integer.MIN_VALUE;

    /* renamed from: m, reason: collision with root package name */
    public int f2965m = Integer.MIN_VALUE;

    /* renamed from: m0.a$a, reason: collision with other inner class name */
    public class C0054a implements b.a<d> {
    }

    public class b {
    }

    public class c extends e {
        public c() {
        }

        @Override // h0.e
        public final d a(int i4) {
            return new d(AccessibilityNodeInfo.obtain(a.this.n(i4).f2572a));
        }

        @Override // h0.e
        public final d b(int i4) {
            a aVar = a.this;
            int i5 = i4 == 2 ? aVar.f2963k : aVar.f2964l;
            if (i5 == Integer.MIN_VALUE) {
                return null;
            }
            return a(i5);
        }

        @Override // h0.e
        public final boolean c(int i4, int i5, Bundle bundle) {
            int i6;
            a aVar = a.this;
            View view = aVar.f2961i;
            if (i4 == -1) {
                WeakHashMap<View, String> weakHashMap = s.f2530a;
                return view.performAccessibilityAction(i5, bundle);
            }
            boolean z3 = true;
            if (i5 == 1) {
                return aVar.s(i4);
            }
            if (i5 == 2) {
                return aVar.j(i4);
            }
            if (i5 == 64) {
                AccessibilityManager accessibilityManager = aVar.f2960h;
                if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i6 = aVar.f2963k) != i4) {
                    if (i6 != Integer.MIN_VALUE) {
                        aVar.f2963k = Integer.MIN_VALUE;
                        aVar.f2961i.invalidate();
                        aVar.t(i6, 65536);
                    }
                    aVar.f2963k = i4;
                    view.invalidate();
                    aVar.t(i4, 32768);
                }
                z3 = false;
            } else {
                if (i5 != 128) {
                    return aVar.o(i4, i5);
                }
                if (aVar.f2963k == i4) {
                    aVar.f2963k = Integer.MIN_VALUE;
                    view.invalidate();
                    aVar.t(i4, 65536);
                }
                z3 = false;
            }
            return z3;
        }
    }

    public a(View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.f2961i = view;
        this.f2960h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        WeakHashMap<View, String> weakHashMap = s.f2530a;
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    @Override // g0.a
    public final e b(View view) {
        if (this.f2962j == null) {
            this.f2962j = new c();
        }
        return this.f2962j;
    }

    @Override // g0.a
    public final void c(View view, AccessibilityEvent accessibilityEvent) {
        super.c(view, accessibilityEvent);
    }

    @Override // g0.a
    public final void d(View view, d dVar) {
        this.f2474a.onInitializeAccessibilityNodeInfo(view, dVar.f2572a);
        p(dVar);
    }

    public final boolean j(int i4) {
        if (this.f2964l != i4) {
            return false;
        }
        this.f2964l = Integer.MIN_VALUE;
        r(i4, false);
        t(i4, 8);
        return true;
    }

    public final d k(int i4) {
        AccessibilityNodeInfo accessibilityNodeInfo;
        AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain();
        d dVar = new d(obtain);
        obtain.setEnabled(true);
        obtain.setFocusable(true);
        dVar.h("android.view.View");
        Rect rect = f2955n;
        obtain.setBoundsInParent(rect);
        obtain.setBoundsInScreen(rect);
        dVar.f2573b = -1;
        View view = this.f2961i;
        obtain.setParent(view);
        q(i4, dVar);
        if (dVar.f() == null && obtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        Rect rect2 = this.f2958e;
        dVar.e(rect2);
        if (rect2.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int actions = obtain.getActions();
        if ((actions & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((actions & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        obtain.setPackageName(view.getContext().getPackageName());
        dVar.c = i4;
        obtain.setSource(view, i4);
        boolean z3 = false;
        if (this.f2963k == i4) {
            obtain.setAccessibilityFocused(true);
            dVar.a(128);
        } else {
            obtain.setAccessibilityFocused(false);
            dVar.a(64);
        }
        boolean z4 = this.f2964l == i4;
        if (z4) {
            dVar.a(2);
        } else if (obtain.isFocusable()) {
            dVar.a(1);
        }
        obtain.setFocused(z4);
        int[] iArr = this.g;
        view.getLocationOnScreen(iArr);
        Rect rect3 = this.f2957d;
        obtain.getBoundsInScreen(rect3);
        if (rect3.equals(rect)) {
            dVar.e(rect3);
            if (dVar.f2573b != -1) {
                d dVar2 = new d(AccessibilityNodeInfo.obtain());
                int i5 = dVar.f2573b;
                while (true) {
                    accessibilityNodeInfo = dVar2.f2572a;
                    if (i5 == -1) {
                        break;
                    }
                    dVar2.f2573b = -1;
                    accessibilityNodeInfo.setParent(view, -1);
                    accessibilityNodeInfo.setBoundsInParent(rect);
                    q(i5, dVar2);
                    dVar2.e(rect2);
                    rect3.offset(rect2.left, rect2.top);
                    i5 = dVar2.f2573b;
                }
                accessibilityNodeInfo.recycle();
            }
            rect3.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
        }
        Rect rect4 = this.f2959f;
        if (view.getLocalVisibleRect(rect4)) {
            rect4.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
            if (rect3.intersect(rect4)) {
                dVar.f2572a.setBoundsInScreen(rect3);
                if (!rect3.isEmpty() && view.getWindowVisibility() == 0) {
                    while (true) {
                        Object parent = view.getParent();
                        if (parent instanceof View) {
                            view = (View) parent;
                            if (view.getAlpha() <= 0.0f || view.getVisibility() != 0) {
                                break;
                            }
                        } else if (parent != null) {
                            z3 = true;
                        }
                    }
                }
                if (z3) {
                    obtain.setVisibleToUser(true);
                }
            }
        }
        return dVar;
    }

    public abstract void l(ArrayList arrayList);

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0144, code lost:
    
        if (r14 < ((r15 * r15) + ((r13 * 13) * r13))) goto L69;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0150 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m(int r19, android.graphics.Rect r20) {
        /*
            Method dump skipped, instructions count: 499
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.a.m(int, android.graphics.Rect):boolean");
    }

    public final d n(int i4) {
        if (i4 != -1) {
            return k(i4);
        }
        View view = this.f2961i;
        AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(view);
        d dVar = new d(obtain);
        WeakHashMap<View, String> weakHashMap = s.f2530a;
        view.onInitializeAccessibilityNodeInfo(obtain);
        ArrayList arrayList = new ArrayList();
        l(arrayList);
        if (obtain.getChildCount() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            dVar.f2572a.addChild(view, ((Integer) arrayList.get(i5)).intValue());
        }
        return dVar;
    }

    public abstract boolean o(int i4, int i5);

    public void p(d dVar) {
    }

    public abstract void q(int i4, d dVar);

    public void r(int i4, boolean z3) {
    }

    public final boolean s(int i4) {
        int i5;
        View view = this.f2961i;
        if ((!view.isFocused() && !view.requestFocus()) || (i5 = this.f2964l) == i4) {
            return false;
        }
        if (i5 != Integer.MIN_VALUE) {
            j(i5);
        }
        if (i4 == Integer.MIN_VALUE) {
            return false;
        }
        this.f2964l = i4;
        r(i4, true);
        t(i4, 8);
        return true;
    }

    public final void t(int i4, int i5) {
        View view;
        ViewParent parent;
        AccessibilityEvent obtain;
        if (i4 == Integer.MIN_VALUE || !this.f2960h.isEnabled() || (parent = (view = this.f2961i).getParent()) == null) {
            return;
        }
        if (i4 != -1) {
            obtain = AccessibilityEvent.obtain(i5);
            d n4 = n(i4);
            obtain.getText().add(n4.f());
            AccessibilityNodeInfo accessibilityNodeInfo = n4.f2572a;
            obtain.setContentDescription(accessibilityNodeInfo.getContentDescription());
            obtain.setScrollable(accessibilityNodeInfo.isScrollable());
            obtain.setPassword(accessibilityNodeInfo.isPassword());
            obtain.setEnabled(accessibilityNodeInfo.isEnabled());
            obtain.setChecked(accessibilityNodeInfo.isChecked());
            if (obtain.getText().isEmpty() && obtain.getContentDescription() == null) {
                throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
            }
            obtain.setClassName(accessibilityNodeInfo.getClassName());
            obtain.setSource(view, i4);
            obtain.setPackageName(view.getContext().getPackageName());
        } else {
            obtain = AccessibilityEvent.obtain(i5);
            view.onInitializeAccessibilityEvent(obtain);
        }
        parent.requestSendAccessibilityEvent(view, obtain);
    }

    public final void u(int i4) {
        int i5 = this.f2965m;
        if (i5 == i4) {
            return;
        }
        this.f2965m = i4;
        t(i4, 128);
        t(i5, 256);
    }
}
