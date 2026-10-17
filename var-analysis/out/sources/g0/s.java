package g0;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import g0.a;
import g0.c0;
import h0.d;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@SuppressLint({"PrivateConstructorForUtilityClass"})
/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public static WeakHashMap<View, String> f2530a;

    /* renamed from: b, reason: collision with root package name */
    public static WeakHashMap<View, z> f2531b;
    public static Field c;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f2532d;

    /* renamed from: e, reason: collision with root package name */
    public static ThreadLocal<Rect> f2533e;

    /* renamed from: f, reason: collision with root package name */
    public static final int[] f2534f;
    public static final a g;

    public class a implements o {
        @Override // g0.o
        public final g0.c a(g0.c cVar) {
            return cVar;
        }
    }

    public static abstract class b<T> {

        /* renamed from: a, reason: collision with root package name */
        public final int f2535a;

        /* renamed from: b, reason: collision with root package name */
        public final Class<T> f2536b;
        public final int c;

        /* renamed from: d, reason: collision with root package name */
        public final int f2537d;

        public b(int i4, Class<T> cls, int i5, int i6) {
            this.f2535a = i4;
            this.f2536b = cls;
            this.f2537d = i5;
            this.c = i6;
        }

        public abstract T a(View view);

        public abstract void b(View view, T t);

        public final T c(View view) {
            if (Build.VERSION.SDK_INT >= this.c) {
                return a(view);
            }
            T t = (T) view.getTag(this.f2535a);
            if (this.f2536b.isInstance(t)) {
                return t;
            }
            return null;
        }

        public final void d(View view, T t) {
            if (Build.VERSION.SDK_INT >= this.c) {
                b(view, t);
                return;
            }
            if (e(c(view), t)) {
                View.AccessibilityDelegate c = s.c(view);
                g0.a aVar = c == null ? null : c instanceof a.C0040a ? ((a.C0040a) c).f2476a : new g0.a(c);
                if (aVar == null) {
                    aVar = new g0.a();
                }
                s.r(view, aVar);
                view.setTag(this.f2535a, t);
                s.i(view, this.f2537d);
            }
        }

        public abstract boolean e(T t, T t3);
    }

    public static class c {

        public class a implements View.OnApplyWindowInsetsListener {

            /* renamed from: a, reason: collision with root package name */
            public c0 f2538a = null;

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ View f2539b;
            public final /* synthetic */ m c;

            public a(View view, m mVar) {
                this.f2539b = view;
                this.c = mVar;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                c0 g = c0.g(view, windowInsets);
                int i4 = Build.VERSION.SDK_INT;
                if (i4 < 30) {
                    c.a(windowInsets, this.f2539b);
                    if (g.equals(this.f2538a)) {
                        return this.c.a(view, g).f();
                    }
                }
                this.f2538a = g;
                c0 a4 = this.c.a(view, g);
                if (i4 >= 30) {
                    return a4.f();
                }
                s.p(view);
                return a4.f();
            }
        }

        public static void a(WindowInsets windowInsets, View view) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(2131231183);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            }
        }

        public static c0 b(View view, c0 c0Var, Rect rect) {
            WindowInsets computeSystemWindowInsets;
            WindowInsets f4 = c0Var.f();
            if (f4 != null) {
                computeSystemWindowInsets = view.computeSystemWindowInsets(f4, rect);
                return c0.g(view, computeSystemWindowInsets);
            }
            rect.setEmpty();
            return c0Var;
        }

        public static c0 c(View view) {
            if (c0.a.f2490d && view.isAttachedToWindow()) {
                try {
                    Object obj = c0.a.f2488a.get(view.getRootView());
                    if (obj != null) {
                        Rect rect = (Rect) c0.a.f2489b.get(obj);
                        Rect rect2 = (Rect) c0.a.c.get(obj);
                        if (rect != null && rect2 != null) {
                            int i4 = Build.VERSION.SDK_INT;
                            c0.e dVar = i4 >= 30 ? new c0.d() : i4 >= 29 ? new c0.c() : i4 >= 20 ? new c0.b() : new c0.e();
                            dVar.c(z.b.a(rect.left, rect.top, rect.right, rect.bottom));
                            dVar.d(z.b.a(rect2.left, rect2.top, rect2.right, rect2.bottom));
                            c0 b4 = dVar.b();
                            b4.f2487a.p(b4);
                            b4.f2487a.d(view.getRootView());
                            return b4;
                        }
                    }
                } catch (IllegalAccessException e4) {
                    Log.w("WindowInsetsCompat", "Failed to get insets from AttachInfo. " + e4.getMessage(), e4);
                }
            }
            return null;
        }

        public static void d(View view, m mVar) {
            if (Build.VERSION.SDK_INT < 30) {
                view.setTag(2131231175, mVar);
            }
            if (mVar == null) {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(2131231183));
            } else {
                view.setOnApplyWindowInsetsListener(new a(view, mVar));
            }
        }
    }

    public static class d {
        public static c0 a(View view) {
            WindowInsets rootWindowInsets;
            rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return null;
            }
            c0 g = c0.g(null, rootWindowInsets);
            c0.k kVar = g.f2487a;
            kVar.p(g);
            kVar.d(view.getRootView());
            return g;
        }
    }

    public static class e {
        public static void a(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i4, int i5) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i4, i5);
        }
    }

    public interface f {
        boolean a();
    }

    public static class g {

        /* renamed from: d, reason: collision with root package name */
        public static final ArrayList<WeakReference<View>> f2540d = new ArrayList<>();

        /* renamed from: a, reason: collision with root package name */
        public WeakHashMap<View, Boolean> f2541a = null;

        /* renamed from: b, reason: collision with root package name */
        public SparseArray<WeakReference<View>> f2542b = null;
        public WeakReference<KeyEvent> c = null;

        public static boolean b(View view, KeyEvent keyEvent) {
            ArrayList arrayList = (ArrayList) view.getTag(2131231182);
            if (arrayList == null) {
                return false;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (((f) arrayList.get(size)).a()) {
                    return true;
                }
            }
            return false;
        }

        public final View a(View view, KeyEvent keyEvent) {
            View a4;
            WeakHashMap<View, Boolean> weakHashMap = this.f2541a;
            if (weakHashMap == null || !weakHashMap.containsKey(view)) {
                return null;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                do {
                    childCount--;
                    if (childCount >= 0) {
                        a4 = a(viewGroup.getChildAt(childCount), keyEvent);
                    }
                } while (a4 == null);
                return a4;
            }
            if (b(view, keyEvent)) {
                return view;
            }
            return null;
        }
    }

    static {
        new AtomicInteger(1);
        f2531b = null;
        f2532d = false;
        f2534f = new int[]{2131230736, 2131230737, 2131230748, 2131230759, 2131230762, 2131230763, 2131230764, 2131230765, 2131230766, 2131230767, 2131230738, 2131230739, 2131230740, 2131230741, 2131230742, 2131230743, 2131230744, 2131230745, 2131230746, 2131230747, 2131230749, 2131230750, 2131230751, 2131230752, 2131230753, 2131230754, 2131230755, 2131230756, 2131230757, 2131230758, 2131230760, 2131230761};
        g = new a();
        new WeakHashMap();
    }

    public static z a(View view) {
        if (f2531b == null) {
            f2531b = new WeakHashMap<>();
        }
        z zVar = f2531b.get(view);
        if (zVar != null) {
            return zVar;
        }
        z zVar2 = new z(view);
        f2531b.put(view, zVar2);
        return zVar2;
    }

    public static boolean b(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList<WeakReference<View>> arrayList = g.f2540d;
        g gVar = (g) view.getTag(2131231181);
        if (gVar == null) {
            gVar = new g();
            view.setTag(2131231181, gVar);
        }
        if (keyEvent.getAction() == 0) {
            WeakHashMap<View, Boolean> weakHashMap = gVar.f2541a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList<WeakReference<View>> arrayList2 = g.f2540d;
            if (!arrayList2.isEmpty()) {
                synchronized (arrayList2) {
                    if (gVar.f2541a == null) {
                        gVar.f2541a = new WeakHashMap<>();
                    }
                    int size = arrayList2.size();
                    while (true) {
                        size--;
                        if (size < 0) {
                            break;
                        }
                        ArrayList<WeakReference<View>> arrayList3 = g.f2540d;
                        View view2 = arrayList3.get(size).get();
                        if (view2 == null) {
                            arrayList3.remove(size);
                        } else {
                            gVar.f2541a.put(view2, Boolean.TRUE);
                            for (ViewParent parent = view2.getParent(); parent instanceof View; parent = parent.getParent()) {
                                gVar.f2541a.put((View) parent, Boolean.TRUE);
                            }
                        }
                    }
                }
            }
        }
        View a4 = gVar.a(view, keyEvent);
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (a4 != null && !KeyEvent.isModifierKey(keyCode)) {
                if (gVar.f2542b == null) {
                    gVar.f2542b = new SparseArray<>();
                }
                gVar.f2542b.put(keyCode, new WeakReference<>(a4));
            }
        }
        return a4 != null;
    }

    public static View.AccessibilityDelegate c(View view) {
        View.AccessibilityDelegate accessibilityDelegate;
        if (Build.VERSION.SDK_INT >= 29) {
            accessibilityDelegate = view.getAccessibilityDelegate();
            return accessibilityDelegate;
        }
        if (f2532d) {
            return null;
        }
        if (c == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                c = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f2532d = true;
                return null;
            }
        }
        Object obj = c.get(view);
        if (obj instanceof View.AccessibilityDelegate) {
            return (View.AccessibilityDelegate) obj;
        }
        return null;
    }

    public static CharSequence d(View view) {
        Object tag;
        if (Build.VERSION.SDK_INT >= 28) {
            tag = view.getAccessibilityPaneTitle();
        } else {
            tag = view.getTag(2131231174);
            if (!CharSequence.class.isInstance(tag)) {
                tag = null;
            }
        }
        return (CharSequence) tag;
    }

    public static ArrayList e(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(2131231171);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(2131231171, arrayList2);
        return arrayList2;
    }

    public static float f(View view) {
        float elevation;
        if (Build.VERSION.SDK_INT < 21) {
            return 0.0f;
        }
        elevation = view.getElevation();
        return elevation;
    }

    public static Rect g() {
        if (f2533e == null) {
            f2533e = new ThreadLocal<>();
        }
        Rect rect = f2533e.get();
        if (rect == null) {
            rect = new Rect();
            f2533e.set(rect);
        }
        rect.setEmpty();
        return rect;
    }

    public static String h(View view) {
        String transitionName;
        if (Build.VERSION.SDK_INT >= 21) {
            transitionName = view.getTransitionName();
            return transitionName;
        }
        WeakHashMap<View, String> weakHashMap = f2530a;
        if (weakHashMap == null) {
            return null;
        }
        return weakHashMap.get(view);
    }

    public static void i(View view, int i4) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z3 = d(view) != null && view.getVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z3) {
                AccessibilityEvent obtain = AccessibilityEvent.obtain();
                obtain.setEventType(z3 ? 32 : 2048);
                obtain.setContentChangeTypes(i4);
                if (z3) {
                    obtain.getText().add(d(view));
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                    ViewParent parent = view.getParent();
                    while (true) {
                        if (!(parent instanceof View)) {
                            break;
                        }
                        if (((View) parent).getImportantForAccessibility() == 4) {
                            view.setImportantForAccessibility(2);
                            break;
                        }
                        parent = parent.getParent();
                    }
                }
                view.sendAccessibilityEventUnchecked(obtain);
                return;
            }
            if (i4 != 32) {
                if (view.getParent() != null) {
                    try {
                        view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i4);
                        return;
                    } catch (AbstractMethodError e4) {
                        Log.e("ViewCompat", view.getParent().getClass().getSimpleName().concat(" does not fully implement ViewParent"), e4);
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent obtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(obtain2);
            obtain2.setEventType(32);
            obtain2.setContentChangeTypes(i4);
            obtain2.setSource(view);
            view.onPopulateAccessibilityEvent(obtain2);
            obtain2.getText().add(d(view));
            accessibilityManager.sendAccessibilityEvent(obtain2);
        }
    }

    public static void j(View view, int i4) {
        boolean z3;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 23) {
            view.offsetLeftAndRight(i4);
            return;
        }
        if (i5 < 21) {
            view.offsetLeftAndRight(i4);
            if (view.getVisibility() == 0) {
                w(view);
                Object parent = view.getParent();
                if (parent instanceof View) {
                    w((View) parent);
                    return;
                }
                return;
            }
            return;
        }
        Rect g4 = g();
        Object parent2 = view.getParent();
        if (parent2 instanceof View) {
            View view2 = (View) parent2;
            g4.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            z3 = !g4.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        } else {
            z3 = false;
        }
        view.offsetLeftAndRight(i4);
        if (view.getVisibility() == 0) {
            w(view);
            Object parent3 = view.getParent();
            if (parent3 instanceof View) {
                w((View) parent3);
            }
        }
        if (z3 && g4.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
            ((View) parent2).invalidate(g4);
        }
    }

    public static void k(View view, int i4) {
        boolean z3;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 23) {
            view.offsetTopAndBottom(i4);
            return;
        }
        if (i5 < 21) {
            view.offsetTopAndBottom(i4);
            if (view.getVisibility() == 0) {
                w(view);
                Object parent = view.getParent();
                if (parent instanceof View) {
                    w((View) parent);
                    return;
                }
                return;
            }
            return;
        }
        Rect g4 = g();
        Object parent2 = view.getParent();
        if (parent2 instanceof View) {
            View view2 = (View) parent2;
            g4.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            z3 = !g4.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        } else {
            z3 = false;
        }
        view.offsetTopAndBottom(i4);
        if (view.getVisibility() == 0) {
            w(view);
            Object parent3 = view.getParent();
            if (parent3 instanceof View) {
                w((View) parent3);
            }
        }
        if (z3 && g4.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
            ((View) parent2).invalidate(g4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static g0.c l(View view, g0.c cVar) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + cVar + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        n nVar = (n) view.getTag(2131231176);
        o oVar = g;
        if (nVar == null) {
            if (view instanceof o) {
                oVar = (o) view;
            }
            return oVar.a(cVar);
        }
        g0.c a4 = nVar.a(view, cVar);
        if (a4 == null) {
            return null;
        }
        if (view instanceof o) {
            oVar = (o) view;
        }
        return oVar.a(a4);
    }

    public static void m(View view, int i4) {
        if (Build.VERSION.SDK_INT >= 21) {
            n(view, i4);
            i(view, 0);
        }
    }

    public static void n(View view, int i4) {
        ArrayList e4 = e(view);
        for (int i5 = 0; i5 < e4.size(); i5++) {
            if (((d.a) e4.get(i5)).a() == i4) {
                e4.remove(i5);
                return;
            }
        }
    }

    public static void o(View view, d.a aVar, h0.f fVar) {
        d.a aVar2 = new d.a(null, aVar.f2582b, null, fVar, aVar.c);
        if (Build.VERSION.SDK_INT >= 21) {
            View.AccessibilityDelegate c4 = c(view);
            g0.a aVar3 = c4 == null ? null : c4 instanceof a.C0040a ? ((a.C0040a) c4).f2476a : new g0.a(c4);
            if (aVar3 == null) {
                aVar3 = new g0.a();
            }
            r(view, aVar3);
            n(view, aVar2.a());
            e(view).add(aVar2);
            i(view, 0);
        }
    }

    public static void p(View view) {
        if (Build.VERSION.SDK_INT >= 20) {
            view.requestApplyInsets();
        } else {
            view.requestFitSystemWindows();
        }
    }

    public static void q(View view, @SuppressLint({"ContextFirst"}) Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i4) {
        if (Build.VERSION.SDK_INT >= 29) {
            e.a(view, context, iArr, attributeSet, typedArray, i4, 0);
        }
    }

    public static void r(View view, g0.a aVar) {
        if (aVar == null && (c(view) instanceof a.C0040a)) {
            aVar = new g0.a();
        }
        view.setAccessibilityDelegate(aVar == null ? null : aVar.f2475b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void s(View view, ColorStateList colorStateList) {
        ColorStateList backgroundTintList;
        boolean z3;
        PorterDuff.Mode backgroundTintMode;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < 21) {
            if (view instanceof r) {
                ((r) view).setSupportBackgroundTintList(colorStateList);
                return;
            }
            return;
        }
        view.setBackgroundTintList(colorStateList);
        if (i4 == 21) {
            Drawable background = view.getBackground();
            backgroundTintList = view.getBackgroundTintList();
            if (backgroundTintList == null) {
                backgroundTintMode = view.getBackgroundTintMode();
                if (backgroundTintMode == null) {
                    z3 = false;
                    if (background == null && z3) {
                        if (background.isStateful()) {
                            background.setState(view.getDrawableState());
                        }
                        view.setBackground(background);
                        return;
                    }
                }
            }
            z3 = true;
            if (background == null) {
            }
        }
    }

    public static void t(View view, m mVar) {
        if (Build.VERSION.SDK_INT >= 21) {
            c.d(view, mVar);
        }
    }

    public static void u(View view, q qVar) {
        if (Build.VERSION.SDK_INT >= 24) {
            view.setPointerIcon((PointerIcon) (qVar != null ? qVar.f2529a : null));
        }
    }

    public static void v(View view, String str) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.setTransitionName(str);
            return;
        }
        if (f2530a == null) {
            f2530a = new WeakHashMap<>();
        }
        f2530a.put(view, str);
    }

    public static void w(View view) {
        float translationY = view.getTranslationY();
        view.setTranslationY(1.0f + translationY);
        view.setTranslationY(translationY);
    }
}
