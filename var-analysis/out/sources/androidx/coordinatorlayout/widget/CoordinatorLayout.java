package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.fragment.app.u0;
import g0.c0;
import g0.j;
import g0.l;
import g0.m;
import g0.s;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class CoordinatorLayout extends ViewGroup implements g0.i, j {
    public static final String v;

    /* renamed from: w, reason: collision with root package name */
    public static final Class<?>[] f777w;

    /* renamed from: x, reason: collision with root package name */
    public static final ThreadLocal<Map<String, Constructor<c>>> f778x;

    /* renamed from: y, reason: collision with root package name */
    public static final i f779y;

    /* renamed from: z, reason: collision with root package name */
    public static final f0.c f780z;
    public final ArrayList c;

    /* renamed from: d, reason: collision with root package name */
    public final p.c f781d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f782e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f783f;
    public final int[] g;

    /* renamed from: h, reason: collision with root package name */
    public final int[] f784h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f785i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f786j;

    /* renamed from: k, reason: collision with root package name */
    public final int[] f787k;

    /* renamed from: l, reason: collision with root package name */
    public View f788l;

    /* renamed from: m, reason: collision with root package name */
    public View f789m;

    /* renamed from: n, reason: collision with root package name */
    public g f790n;
    public boolean o;

    /* renamed from: p, reason: collision with root package name */
    public c0 f791p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f792q;

    /* renamed from: r, reason: collision with root package name */
    public Drawable f793r;

    /* renamed from: s, reason: collision with root package name */
    public ViewGroup.OnHierarchyChangeListener f794s;
    public a t;

    /* renamed from: u, reason: collision with root package name */
    public final l f795u;

    public class a implements m {
        public a() {
        }

        @Override // g0.m
        public final c0 a(View view, c0 c0Var) {
            CoordinatorLayout coordinatorLayout = CoordinatorLayout.this;
            if (!Objects.equals(coordinatorLayout.f791p, c0Var)) {
                coordinatorLayout.f791p = c0Var;
                boolean z3 = c0Var.d() > 0;
                coordinatorLayout.f792q = z3;
                coordinatorLayout.setWillNotDraw(!z3 && coordinatorLayout.getBackground() == null);
                c0.k kVar = c0Var.f2487a;
                if (!kVar.m()) {
                    int childCount = coordinatorLayout.getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = coordinatorLayout.getChildAt(i4);
                        WeakHashMap<View, String> weakHashMap = s.f2530a;
                        if (childAt.getFitsSystemWindows() && ((f) childAt.getLayoutParams()).f798a != null && kVar.m()) {
                            break;
                        }
                    }
                }
                coordinatorLayout.requestLayout();
            }
            return c0Var;
        }
    }

    public interface b {
        c getBehavior();
    }

    public static abstract class c<V extends View> {
        public c() {
        }

        public c(Context context, AttributeSet attributeSet) {
        }

        public boolean a(View view) {
            return false;
        }

        public boolean b(View view, View view2) {
            return false;
        }

        public void c(f fVar) {
        }

        public boolean d(CoordinatorLayout coordinatorLayout, V v, View view) {
            return false;
        }

        public void e(CoordinatorLayout coordinatorLayout, View view) {
        }

        public void f() {
        }

        public boolean g(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
            return false;
        }

        public boolean h(CoordinatorLayout coordinatorLayout, V v, int i4) {
            return false;
        }

        public boolean i(CoordinatorLayout coordinatorLayout, View view, int i4, int i5, int i6) {
            return false;
        }

        public boolean j(View view) {
            return false;
        }

        public void k(CoordinatorLayout coordinatorLayout, V v, View view, int i4, int i5, int[] iArr, int i6) {
        }

        public void l(CoordinatorLayout coordinatorLayout, View view, int i4, int i5, int i6, int[] iArr) {
            iArr[0] = iArr[0] + i5;
            iArr[1] = iArr[1] + i6;
        }

        public boolean m(CoordinatorLayout coordinatorLayout, V v, Rect rect, boolean z3) {
            return false;
        }

        public void n(View view, Parcelable parcelable) {
        }

        public Parcelable o(View view) {
            return View.BaseSavedState.EMPTY_STATE;
        }

        public boolean p(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i4, int i5) {
            return false;
        }

        public void q(CoordinatorLayout coordinatorLayout, V v, View view, int i4) {
        }

        public boolean r(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
            return false;
        }
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Deprecated
    public @interface d {
        Class<? extends c> value();
    }

    public class e implements ViewGroup.OnHierarchyChangeListener {
        public e() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewAdded(View view, View view2) {
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f794s;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewRemoved(View view, View view2) {
            CoordinatorLayout coordinatorLayout = CoordinatorLayout.this;
            coordinatorLayout.p(2);
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = coordinatorLayout.f794s;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    public static class f extends ViewGroup.MarginLayoutParams {

        /* renamed from: a, reason: collision with root package name */
        public c f798a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f799b;
        public final int c;

        /* renamed from: d, reason: collision with root package name */
        public int f800d;

        /* renamed from: e, reason: collision with root package name */
        public final int f801e;

        /* renamed from: f, reason: collision with root package name */
        public final int f802f;
        public final int g;

        /* renamed from: h, reason: collision with root package name */
        public int f803h;

        /* renamed from: i, reason: collision with root package name */
        public int f804i;

        /* renamed from: j, reason: collision with root package name */
        public int f805j;

        /* renamed from: k, reason: collision with root package name */
        public View f806k;

        /* renamed from: l, reason: collision with root package name */
        public View f807l;

        /* renamed from: m, reason: collision with root package name */
        public boolean f808m;

        /* renamed from: n, reason: collision with root package name */
        public boolean f809n;
        public boolean o;

        /* renamed from: p, reason: collision with root package name */
        public boolean f810p;

        /* renamed from: q, reason: collision with root package name */
        public final Rect f811q;

        public f() {
            super(-2, -2);
            this.f799b = false;
            this.c = 0;
            this.f800d = 0;
            this.f801e = -1;
            this.f802f = -1;
            this.g = 0;
            this.f803h = 0;
            this.f811q = new Rect();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public f(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            c newInstance;
            this.f799b = false;
            this.c = 0;
            this.f800d = 0;
            this.f801e = -1;
            this.f802f = -1;
            this.g = 0;
            this.f803h = 0;
            this.f811q = new Rect();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.navigation.s.S0);
            this.c = obtainStyledAttributes.getInteger(0, 0);
            this.f802f = obtainStyledAttributes.getResourceId(1, -1);
            this.f800d = obtainStyledAttributes.getInteger(2, 0);
            this.f801e = obtainStyledAttributes.getInteger(6, -1);
            this.g = obtainStyledAttributes.getInt(5, 0);
            this.f803h = obtainStyledAttributes.getInt(4, 0);
            boolean hasValue = obtainStyledAttributes.hasValue(3);
            this.f799b = hasValue;
            if (hasValue) {
                String string = obtainStyledAttributes.getString(3);
                String str = CoordinatorLayout.v;
                if (TextUtils.isEmpty(string)) {
                    newInstance = null;
                } else {
                    if (string.startsWith(".")) {
                        string = context.getPackageName() + string;
                    } else if (string.indexOf(46) < 0) {
                        String str2 = CoordinatorLayout.v;
                        if (!TextUtils.isEmpty(str2)) {
                            string = str2 + '.' + string;
                        }
                    }
                    try {
                        ThreadLocal<Map<String, Constructor<c>>> threadLocal = CoordinatorLayout.f778x;
                        Map<String, Constructor<c>> map = threadLocal.get();
                        if (map == null) {
                            map = new HashMap<>();
                            threadLocal.set(map);
                        }
                        Constructor<c> constructor = map.get(string);
                        if (constructor == null) {
                            constructor = Class.forName(string, false, context.getClassLoader()).getConstructor(CoordinatorLayout.f777w);
                            constructor.setAccessible(true);
                            map.put(string, constructor);
                        }
                        newInstance = constructor.newInstance(context, attributeSet);
                    } catch (Exception e4) {
                        throw new RuntimeException(u0.f("Could not inflate Behavior subclass ", string), e4);
                    }
                }
                this.f798a = newInstance;
            }
            obtainStyledAttributes.recycle();
            c cVar = this.f798a;
            if (cVar != null) {
                cVar.c(this);
            }
        }

        public f(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f799b = false;
            this.c = 0;
            this.f800d = 0;
            this.f801e = -1;
            this.f802f = -1;
            this.g = 0;
            this.f803h = 0;
            this.f811q = new Rect();
        }

        public f(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f799b = false;
            this.c = 0;
            this.f800d = 0;
            this.f801e = -1;
            this.f802f = -1;
            this.g = 0;
            this.f803h = 0;
            this.f811q = new Rect();
        }

        public f(f fVar) {
            super((ViewGroup.MarginLayoutParams) fVar);
            this.f799b = false;
            this.c = 0;
            this.f800d = 0;
            this.f801e = -1;
            this.f802f = -1;
            this.g = 0;
            this.f803h = 0;
            this.f811q = new Rect();
        }

        public final boolean a(int i4) {
            if (i4 == 0) {
                return this.f809n;
            }
            if (i4 != 1) {
                return false;
            }
            return this.o;
        }
    }

    public class g implements ViewTreeObserver.OnPreDrawListener {
        public g() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            CoordinatorLayout.this.p(0);
            return true;
        }
    }

    public static class h extends l0.a {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* renamed from: e, reason: collision with root package name */
        public SparseArray<Parcelable> f812e;

        public static class a implements Parcelable.ClassLoaderCreator<h> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new h(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i4) {
                return new h[i4];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new h(parcel, classLoader);
            }
        }

        public h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int readInt = parcel.readInt();
            int[] iArr = new int[readInt];
            parcel.readIntArray(iArr);
            Parcelable[] readParcelableArray = parcel.readParcelableArray(classLoader);
            this.f812e = new SparseArray<>(readInt);
            for (int i4 = 0; i4 < readInt; i4++) {
                this.f812e.append(iArr[i4], readParcelableArray[i4]);
            }
        }

        public h(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // l0.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i4) {
            parcel.writeParcelable(this.c, i4);
            SparseArray<Parcelable> sparseArray = this.f812e;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i5 = 0; i5 < size; i5++) {
                iArr[i5] = this.f812e.keyAt(i5);
                parcelableArr[i5] = this.f812e.valueAt(i5);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i4);
        }
    }

    public static class i implements Comparator<View> {
        @Override // java.util.Comparator
        public final int compare(View view, View view2) {
            View view3 = view;
            View view4 = view2;
            WeakHashMap<View, String> weakHashMap = s.f2530a;
            int i4 = Build.VERSION.SDK_INT;
            float z3 = i4 >= 21 ? view3.getZ() : 0.0f;
            float z4 = i4 >= 21 ? view4.getZ() : 0.0f;
            if (z3 > z4) {
                return -1;
            }
            return z3 < z4 ? 1 : 0;
        }
    }

    static {
        Package r02 = CoordinatorLayout.class.getPackage();
        v = r02 != null ? r02.getName() : null;
        if (Build.VERSION.SDK_INT >= 21) {
            f779y = new i();
        } else {
            f779y = null;
        }
        f777w = new Class[]{Context.class, AttributeSet.class};
        f778x = new ThreadLocal<>();
        f780z = new f0.c(12);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130903269);
        this.c = new ArrayList();
        this.f781d = new p.c(1);
        this.f782e = new ArrayList();
        this.f783f = new ArrayList();
        this.g = new int[2];
        this.f784h = new int[2];
        this.f795u = new l();
        int[] iArr = androidx.navigation.s.R0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 2130903269, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, obtainStyledAttributes, 2130903269, 0);
        }
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            Resources resources = context.getResources();
            int[] intArray = resources.getIntArray(resourceId);
            this.f787k = intArray;
            float f4 = resources.getDisplayMetrics().density;
            int length = intArray.length;
            for (int i4 = 0; i4 < length; i4++) {
                this.f787k[i4] = (int) (r3[i4] * f4);
            }
        }
        this.f793r = obtainStyledAttributes.getDrawable(1);
        obtainStyledAttributes.recycle();
        x();
        super.setOnHierarchyChangeListener(new e());
        WeakHashMap<View, String> weakHashMap = s.f2530a;
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    public static Rect a() {
        Rect rect = (Rect) f780z.a();
        return rect == null ? new Rect() : rect;
    }

    public static void g(int i4, Rect rect, Rect rect2, f fVar, int i5, int i6) {
        int i7 = fVar.c;
        if (i7 == 0) {
            i7 = 17;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i7, i4);
        int i8 = fVar.f800d;
        if ((i8 & 7) == 0) {
            i8 |= 8388611;
        }
        if ((i8 & 112) == 0) {
            i8 |= 48;
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i8, i4);
        int i9 = absoluteGravity & 7;
        int i10 = absoluteGravity & 112;
        int i11 = absoluteGravity2 & 7;
        int i12 = absoluteGravity2 & 112;
        int width = i11 != 1 ? i11 != 5 ? rect.left : rect.right : rect.left + (rect.width() / 2);
        int height = i12 != 16 ? i12 != 80 ? rect.top : rect.bottom : rect.top + (rect.height() / 2);
        if (i9 == 1) {
            width -= i5 / 2;
        } else if (i9 != 5) {
            width -= i5;
        }
        if (i10 == 16) {
            height -= i6 / 2;
        } else if (i10 != 80) {
            height -= i6;
        }
        rect2.set(width, height, i5 + width, i6 + height);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static f k(View view) {
        f fVar = (f) view.getLayoutParams();
        if (!fVar.f799b) {
            if (view instanceof b) {
                c behavior = ((b) view).getBehavior();
                if (behavior == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                c cVar = fVar.f798a;
                if (cVar != behavior) {
                    if (cVar != null) {
                        cVar.f();
                    }
                    fVar.f798a = behavior;
                    fVar.f799b = true;
                    if (behavior != null) {
                        behavior.c(fVar);
                    }
                }
            } else {
                d dVar = null;
                for (Class<?> cls = view.getClass(); cls != null; cls = cls.getSuperclass()) {
                    dVar = (d) cls.getAnnotation(d.class);
                    if (dVar != null) {
                        break;
                    }
                }
                if (dVar != null) {
                    try {
                        c newInstance = dVar.value().getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                        c cVar2 = fVar.f798a;
                        if (cVar2 != newInstance) {
                            if (cVar2 != null) {
                                cVar2.f();
                            }
                            fVar.f798a = newInstance;
                            fVar.f799b = true;
                            if (newInstance != null) {
                                newInstance.c(fVar);
                            }
                        }
                    } catch (Exception e4) {
                        Log.e("CoordinatorLayout", "Default behavior class " + dVar.value().getName() + " could not be instantiated. Did you forget a default constructor?", e4);
                    }
                }
            }
            fVar.f799b = true;
        }
        return fVar;
    }

    public static void v(View view, int i4) {
        f fVar = (f) view.getLayoutParams();
        int i5 = fVar.f804i;
        if (i5 != i4) {
            s.j(view, i4 - i5);
            fVar.f804i = i4;
        }
    }

    public static void w(View view, int i4) {
        f fVar = (f) view.getLayoutParams();
        int i5 = fVar.f805j;
        if (i5 != i4) {
            s.k(view, i4 - i5);
            fVar.f805j = i4;
        }
    }

    public final void b(f fVar, Rect rect, int i4, int i5) {
        int width = getWidth();
        int height = getHeight();
        int max = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i4) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin));
        int max2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i5) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin));
        rect.set(max, max2, i4 + max, i5 + max2);
    }

    @Override // g0.i
    public final void c(View view, View view2, int i4, int i5) {
        l lVar = this.f795u;
        if (i5 == 1) {
            lVar.f2526b = i4;
        } else {
            lVar.f2525a = i4;
        }
        this.f789m = view2;
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            ((f) getChildAt(i6).getLayoutParams()).getClass();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof f) && super.checkLayoutParams(layoutParams);
    }

    public final void d(View view, Rect rect, boolean z3) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z3) {
            f(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j4) {
        c cVar = ((f) view.getLayoutParams()).f798a;
        if (cVar != null) {
            cVar.getClass();
        }
        return super.drawChild(canvas, view, j4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f793r;
        boolean z3 = false;
        if (drawable != null && drawable.isStateful()) {
            z3 = false | drawable.setState(drawableState);
        }
        if (z3) {
            invalidate();
        }
    }

    public final ArrayList e(View view) {
        n.h hVar = (n.h) this.f781d.f3257b;
        int i4 = hVar.f3071e;
        ArrayList arrayList = null;
        for (int i5 = 0; i5 < i4; i5++) {
            ArrayList arrayList2 = (ArrayList) hVar.j(i5);
            if (arrayList2 != null && arrayList2.contains(view)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(hVar.h(i5));
            }
        }
        ArrayList arrayList3 = this.f783f;
        arrayList3.clear();
        if (arrayList != null) {
            arrayList3.addAll(arrayList);
        }
        return arrayList3;
    }

    public final void f(View view, Rect rect) {
        ThreadLocal<Matrix> threadLocal = u.a.f3605a;
        rect.set(0, 0, view.getWidth(), view.getHeight());
        ThreadLocal<Matrix> threadLocal2 = u.a.f3605a;
        Matrix matrix = threadLocal2.get();
        if (matrix == null) {
            matrix = new Matrix();
            threadLocal2.set(matrix);
        } else {
            matrix.reset();
        }
        u.a.a(this, view, matrix);
        ThreadLocal<RectF> threadLocal3 = u.a.f3606b;
        RectF rectF = threadLocal3.get();
        if (rectF == null) {
            rectF = new RectF();
            threadLocal3.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new f();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new f(getContext(), attributeSet);
    }

    public final List<View> getDependencySortedChildren() {
        t();
        return Collections.unmodifiableList(this.c);
    }

    public final c0 getLastWindowInsets() {
        return this.f791p;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        l lVar = this.f795u;
        return lVar.f2526b | lVar.f2525a;
    }

    public Drawable getStatusBarBackground() {
        return this.f793r;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingBottom() + getPaddingTop());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingRight() + getPaddingLeft());
    }

    public final int h(int i4) {
        StringBuilder sb;
        int[] iArr = this.f787k;
        if (iArr == null) {
            sb = new StringBuilder("No keylines defined for ");
            sb.append(this);
            sb.append(" - attempted index lookup ");
            sb.append(i4);
        } else {
            if (i4 >= 0 && i4 < iArr.length) {
                return iArr[i4];
            }
            sb = new StringBuilder("Keyline index ");
            sb.append(i4);
            sb.append(" out of range for ");
            sb.append(this);
        }
        Log.e("CoordinatorLayout", sb.toString());
        return 0;
    }

    @Override // g0.i
    public final void i(View view, int i4) {
        l lVar = this.f795u;
        if (i4 == 1) {
            lVar.f2526b = 0;
        } else {
            lVar.f2525a = 0;
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            f fVar = (f) childAt.getLayoutParams();
            if (fVar.a(i4)) {
                c cVar = fVar.f798a;
                if (cVar != null) {
                    cVar.q(this, childAt, view, i4);
                }
                if (i4 == 0) {
                    fVar.f809n = false;
                } else if (i4 == 1) {
                    fVar.o = false;
                }
                fVar.f810p = false;
            }
        }
        this.f789m = null;
    }

    @Override // g0.i
    public final void j(View view, int i4, int i5, int[] iArr, int i6) {
        c cVar;
        int childCount = getChildCount();
        boolean z3 = false;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(i6) && (cVar = fVar.f798a) != null) {
                    int[] iArr2 = this.g;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    cVar.k(this, childAt, view, i4, i5, iArr2, i6);
                    int[] iArr3 = this.g;
                    i7 = i4 > 0 ? Math.max(i7, iArr3[0]) : Math.min(i7, iArr3[0]);
                    i8 = i5 > 0 ? Math.max(i8, iArr3[1]) : Math.min(i8, iArr3[1]);
                    z3 = true;
                }
            }
        }
        iArr[0] = i7;
        iArr[1] = i8;
        if (z3) {
            p(1);
        }
    }

    public final boolean l(View view, int i4, int i5) {
        f0.c cVar = f780z;
        Rect a4 = a();
        f(view, a4);
        try {
            return a4.contains(i4, i5);
        } finally {
            a4.setEmpty();
            cVar.b(a4);
        }
    }

    @Override // g0.j
    public final void m(View view, int i4, int i5, int i6, int i7, int i8, int[] iArr) {
        c cVar;
        int childCount = getChildCount();
        boolean z3 = false;
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(i8) && (cVar = fVar.f798a) != null) {
                    int[] iArr2 = this.g;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    cVar.l(this, childAt, i5, i6, i7, iArr2);
                    i9 = i6 > 0 ? Math.max(i9, iArr2[0]) : Math.min(i9, iArr2[0]);
                    i10 = i7 > 0 ? Math.max(i10, iArr2[1]) : Math.min(i10, iArr2[1]);
                    z3 = true;
                }
            }
        }
        iArr[0] = iArr[0] + i9;
        iArr[1] = iArr[1] + i10;
        if (z3) {
            p(1);
        }
    }

    @Override // g0.i
    public final void n(View view, int i4, int i5, int i6, int i7, int i8) {
        m(view, i4, i5, i6, i7, 0, this.f784h);
    }

    @Override // g0.i
    public final boolean o(View view, View view2, int i4, int i5) {
        int childCount = getChildCount();
        boolean z3 = false;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                c cVar = fVar.f798a;
                if (cVar != null) {
                    boolean p4 = cVar.p(this, childAt, view, view2, i4, i5);
                    z3 |= p4;
                    if (i5 == 0) {
                        fVar.f809n = p4;
                    } else if (i5 == 1) {
                        fVar.o = p4;
                    }
                } else if (i5 == 0) {
                    fVar.f809n = false;
                } else if (i5 == 1) {
                    fVar.o = false;
                }
            }
        }
        return z3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        u(false);
        if (this.o) {
            if (this.f790n == null) {
                this.f790n = new g();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f790n);
        }
        if (this.f791p == null) {
            WeakHashMap<View, String> weakHashMap = s.f2530a;
            if (getFitsSystemWindows()) {
                s.p(this);
            }
        }
        this.f786j = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        u(false);
        if (this.o && this.f790n != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f790n);
        }
        View view = this.f789m;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.f786j = false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f792q || this.f793r == null) {
            return;
        }
        c0 c0Var = this.f791p;
        int d4 = c0Var != null ? c0Var.d() : 0;
        if (d4 > 0) {
            this.f793r.setBounds(0, 0, getWidth(), d4);
            this.f793r.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            u(true);
        }
        boolean s3 = s(motionEvent, 0);
        if (actionMasked == 1 || actionMasked == 3) {
            u(true);
        }
        return s3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i4, int i5, int i6, int i7) {
        c cVar;
        WeakHashMap<View, String> weakHashMap = s.f2530a;
        int layoutDirection = getLayoutDirection();
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            View view = (View) arrayList.get(i8);
            if (view.getVisibility() != 8 && ((cVar = ((f) view.getLayoutParams()).f798a) == null || !cVar.h(this, view, layoutDirection))) {
                q(view, layoutDirection);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x0193, code lost:
    
        if (r0.i(r32, r19, r25, r20, r26) == false) goto L82;
     */
    /* JADX WARN: Removed duplicated region for block: B:63:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0196  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r33, int r34) {
        /*
            Method dump skipped, instructions count: 525
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, g0.k
    public final boolean onNestedFling(View view, float f4, float f5, boolean z3) {
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(0)) {
                    c cVar = fVar.f798a;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, g0.k
    public final boolean onNestedPreFling(View view, float f4, float f5) {
        c cVar;
        int childCount = getChildCount();
        boolean z3 = false;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(0) && (cVar = fVar.f798a) != null) {
                    z3 |= cVar.j(view);
                }
            }
        }
        return z3;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, g0.k
    public final void onNestedPreScroll(View view, int i4, int i5, int[] iArr) {
        j(view, i4, i5, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, g0.k
    public final void onNestedScroll(View view, int i4, int i5, int i6, int i7) {
        n(view, i4, i5, i6, i7, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, g0.k
    public final void onNestedScrollAccepted(View view, View view2, int i4) {
        c(view, view2, i4, 0);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.c);
        SparseArray<Parcelable> sparseArray = hVar.f812e;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            int id = childAt.getId();
            c cVar = k(childAt).f798a;
            if (id != -1 && cVar != null && (parcelable2 = sparseArray.get(id)) != null) {
                cVar.n(childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable o;
        h hVar = new h(super.onSaveInstanceState());
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            int id = childAt.getId();
            c cVar = ((f) childAt.getLayoutParams()).f798a;
            if (id != -1 && cVar != null && (o = cVar.o(childAt)) != null) {
                sparseArray.append(id, o);
            }
        }
        hVar.f812e = sparseArray;
        return hVar;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, g0.k
    public final boolean onStartNestedScroll(View view, View view2, int i4) {
        return o(view, view2, i4, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, g0.k
    public final void onStopNestedScroll(View view) {
        i(view, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0012, code lost:
    
        if (r3 != false) goto L8;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            int r2 = r18.getActionMasked()
            android.view.View r3 = r0.f788l
            r4 = 1
            r5 = 0
            if (r3 != 0) goto L15
            boolean r3 = r0.s(r1, r4)
            if (r3 == 0) goto L29
            goto L16
        L15:
            r3 = 0
        L16:
            android.view.View r6 = r0.f788l
            android.view.ViewGroup$LayoutParams r6 = r6.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r6 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r6
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r6 = r6.f798a
            if (r6 == 0) goto L29
            android.view.View r7 = r0.f788l
            boolean r6 = r6.r(r0, r7, r1)
            goto L2a
        L29:
            r6 = 0
        L2a:
            android.view.View r7 = r0.f788l
            r8 = 0
            if (r7 != 0) goto L35
            boolean r1 = super.onTouchEvent(r18)
            r6 = r6 | r1
            goto L48
        L35:
            if (r3 == 0) goto L48
            long r11 = android.os.SystemClock.uptimeMillis()
            r13 = 3
            r14 = 0
            r15 = 0
            r16 = 0
            r9 = r11
            android.view.MotionEvent r8 = android.view.MotionEvent.obtain(r9, r11, r13, r14, r15, r16)
            super.onTouchEvent(r8)
        L48:
            if (r8 == 0) goto L4d
            r8.recycle()
        L4d:
            if (r2 == r4) goto L52
            r1 = 3
            if (r2 != r1) goto L55
        L52:
            r0.u(r5)
        L55:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void p(int i4) {
        int i5;
        Rect rect;
        int i6;
        ArrayList arrayList;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        int width;
        int i7;
        int i8;
        int i9;
        int height;
        int i10;
        int i11;
        int i12;
        int i13;
        f fVar;
        ArrayList arrayList2;
        int i14;
        Rect rect2;
        int i15;
        View view;
        f0.c cVar;
        f fVar2;
        int i16;
        boolean z7;
        c cVar2;
        WeakHashMap<View, String> weakHashMap = s.f2530a;
        int layoutDirection = getLayoutDirection();
        ArrayList arrayList3 = this.c;
        int size = arrayList3.size();
        Rect a4 = a();
        Rect a5 = a();
        Rect a6 = a();
        int i17 = i4;
        int i18 = 0;
        while (true) {
            f0.c cVar3 = f780z;
            if (i18 >= size) {
                Rect rect3 = a6;
                a4.setEmpty();
                cVar3.b(a4);
                a5.setEmpty();
                cVar3.b(a5);
                rect3.setEmpty();
                cVar3.b(rect3);
                return;
            }
            View view2 = (View) arrayList3.get(i18);
            f fVar3 = (f) view2.getLayoutParams();
            if (i17 == 0 && view2.getVisibility() == 8) {
                arrayList = arrayList3;
                i6 = size;
                rect = a6;
                i5 = i18;
            } else {
                int i19 = 0;
                while (i19 < i18) {
                    if (fVar3.f807l == ((View) arrayList3.get(i19))) {
                        f fVar4 = (f) view2.getLayoutParams();
                        if (fVar4.f806k != null) {
                            Rect a7 = a();
                            Rect a8 = a();
                            arrayList2 = arrayList3;
                            Rect a9 = a();
                            i13 = i19;
                            f(fVar4.f806k, a7);
                            d(view2, a8, false);
                            int measuredWidth = view2.getMeasuredWidth();
                            i14 = size;
                            int measuredHeight = view2.getMeasuredHeight();
                            i15 = i18;
                            fVar = fVar3;
                            view = view2;
                            rect2 = a6;
                            cVar = cVar3;
                            g(layoutDirection, a7, a9, fVar4, measuredWidth, measuredHeight);
                            if (a9.left == a8.left && a9.top == a8.top) {
                                fVar2 = fVar4;
                                i16 = measuredWidth;
                                z7 = false;
                            } else {
                                fVar2 = fVar4;
                                i16 = measuredWidth;
                                z7 = true;
                            }
                            b(fVar2, a9, i16, measuredHeight);
                            int i20 = a9.left - a8.left;
                            int i21 = a9.top - a8.top;
                            if (i20 != 0) {
                                s.j(view, i20);
                            }
                            if (i21 != 0) {
                                s.k(view, i21);
                            }
                            if (z7 && (cVar2 = fVar2.f798a) != null) {
                                cVar2.d(this, view, fVar2.f806k);
                            }
                            a7.setEmpty();
                            cVar.b(a7);
                            a8.setEmpty();
                            cVar.b(a8);
                            a9.setEmpty();
                            cVar.b(a9);
                            i19 = i13 + 1;
                            cVar3 = cVar;
                            view2 = view;
                            arrayList3 = arrayList2;
                            size = i14;
                            i18 = i15;
                            fVar3 = fVar;
                            a6 = rect2;
                        }
                    }
                    i13 = i19;
                    fVar = fVar3;
                    arrayList2 = arrayList3;
                    i14 = size;
                    rect2 = a6;
                    i15 = i18;
                    view = view2;
                    cVar = cVar3;
                    i19 = i13 + 1;
                    cVar3 = cVar;
                    view2 = view;
                    arrayList3 = arrayList2;
                    size = i14;
                    i18 = i15;
                    fVar3 = fVar;
                    a6 = rect2;
                }
                f fVar5 = fVar3;
                ArrayList arrayList4 = arrayList3;
                int i22 = size;
                Rect rect4 = a6;
                i5 = i18;
                View view3 = view2;
                f0.c cVar4 = cVar3;
                d(view3, a5, true);
                if (fVar5.g != 0 && !a5.isEmpty()) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(fVar5.g, layoutDirection);
                    int i23 = absoluteGravity & 112;
                    if (i23 == 48) {
                        a4.top = Math.max(a4.top, a5.bottom);
                    } else if (i23 == 80) {
                        a4.bottom = Math.max(a4.bottom, getHeight() - a5.top);
                    }
                    int i24 = absoluteGravity & 7;
                    if (i24 == 3) {
                        a4.left = Math.max(a4.left, a5.right);
                    } else if (i24 == 5) {
                        a4.right = Math.max(a4.right, getWidth() - a5.left);
                    }
                }
                if (fVar5.f803h != 0 && view3.getVisibility() == 0) {
                    WeakHashMap<View, String> weakHashMap2 = s.f2530a;
                    if (view3.isLaidOut() && view3.getWidth() > 0 && view3.getHeight() > 0) {
                        f fVar6 = (f) view3.getLayoutParams();
                        c cVar5 = fVar6.f798a;
                        Rect a10 = a();
                        Rect a11 = a();
                        a11.set(view3.getLeft(), view3.getTop(), view3.getRight(), view3.getBottom());
                        if (cVar5 == null || !cVar5.a(view3)) {
                            a10.set(a11);
                        } else if (!a11.contains(a10)) {
                            throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + a10.toShortString() + " | Bounds:" + a11.toShortString());
                        }
                        a11.setEmpty();
                        cVar4.b(a11);
                        if (!a10.isEmpty()) {
                            int absoluteGravity2 = Gravity.getAbsoluteGravity(fVar6.f803h, layoutDirection);
                            if ((absoluteGravity2 & 48) != 48 || (i11 = (a10.top - ((ViewGroup.MarginLayoutParams) fVar6).topMargin) - fVar6.f805j) >= (i12 = a4.top)) {
                                z4 = false;
                            } else {
                                w(view3, i12 - i11);
                                z4 = true;
                            }
                            if ((absoluteGravity2 & 80) == 80 && (height = ((getHeight() - a10.bottom) - ((ViewGroup.MarginLayoutParams) fVar6).bottomMargin) + fVar6.f805j) < (i10 = a4.bottom)) {
                                w(view3, height - i10);
                                z4 = true;
                            }
                            if (!z4) {
                                w(view3, 0);
                            }
                            if ((absoluteGravity2 & 3) != 3 || (i8 = (a10.left - ((ViewGroup.MarginLayoutParams) fVar6).leftMargin) - fVar6.f804i) >= (i9 = a4.left)) {
                                z5 = false;
                            } else {
                                v(view3, i9 - i8);
                                z5 = true;
                            }
                            if ((absoluteGravity2 & 5) != 5 || (width = ((getWidth() - a10.right) - ((ViewGroup.MarginLayoutParams) fVar6).rightMargin) + fVar6.f804i) >= (i7 = a4.right)) {
                                z6 = z5;
                            } else {
                                v(view3, width - i7);
                                z6 = true;
                            }
                            if (!z6) {
                                v(view3, 0);
                            }
                        }
                        a10.setEmpty();
                        cVar4.b(a10);
                    }
                }
                if (i4 != 2) {
                    rect = rect4;
                    rect.set(((f) view3.getLayoutParams()).f811q);
                    if (rect.equals(a5)) {
                        arrayList = arrayList4;
                        i6 = i22;
                        i17 = i4;
                    } else {
                        ((f) view3.getLayoutParams()).f811q.set(a5);
                    }
                } else {
                    rect = rect4;
                }
                int i25 = i5 + 1;
                i6 = i22;
                while (true) {
                    arrayList = arrayList4;
                    if (i25 >= i6) {
                        break;
                    }
                    View view4 = (View) arrayList.get(i25);
                    f fVar7 = (f) view4.getLayoutParams();
                    c cVar6 = fVar7.f798a;
                    if (cVar6 != null && cVar6.b(view4, view3)) {
                        if (i4 == 0 && fVar7.f810p) {
                            fVar7.f810p = false;
                        } else {
                            if (i4 != 2) {
                                z3 = cVar6.d(this, view4, view3);
                            } else {
                                cVar6.e(this, view3);
                                z3 = true;
                            }
                            if (i4 == 1) {
                                fVar7.f810p = z3;
                            }
                        }
                    }
                    i25++;
                    arrayList4 = arrayList;
                }
                i17 = i4;
            }
            i18 = i5 + 1;
            a6 = rect;
            size = i6;
            arrayList3 = arrayList;
        }
    }

    public final void q(View view, int i4) {
        Rect a4;
        Rect a5;
        f fVar = (f) view.getLayoutParams();
        View view2 = fVar.f806k;
        int i5 = 0;
        if (view2 == null && fVar.f802f != -1) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        f0.c cVar = f780z;
        if (view2 != null) {
            a4 = a();
            a5 = a();
            try {
                f(view2, a4);
                f fVar2 = (f) view.getLayoutParams();
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                g(i4, a4, a5, fVar2, measuredWidth, measuredHeight);
                b(fVar2, a5, measuredWidth, measuredHeight);
                view.layout(a5.left, a5.top, a5.right, a5.bottom);
                return;
            } finally {
                a4.setEmpty();
                cVar.b(a4);
                a5.setEmpty();
                cVar.b(a5);
            }
        }
        int i6 = fVar.f801e;
        if (i6 < 0) {
            f fVar3 = (f) view.getLayoutParams();
            a4 = a();
            a4.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar3).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar3).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) fVar3).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) fVar3).bottomMargin);
            if (this.f791p != null) {
                WeakHashMap<View, String> weakHashMap = s.f2530a;
                if (getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                    a4.left = this.f791p.b() + a4.left;
                    a4.top = this.f791p.d() + a4.top;
                    a4.right -= this.f791p.c();
                    a4.bottom -= this.f791p.a();
                }
            }
            a5 = a();
            int i7 = fVar3.c;
            if ((i7 & 7) == 0) {
                i7 |= 8388611;
            }
            if ((i7 & 112) == 0) {
                i7 |= 48;
            }
            Gravity.apply(i7, view.getMeasuredWidth(), view.getMeasuredHeight(), a4, a5, i4);
            view.layout(a5.left, a5.top, a5.right, a5.bottom);
            return;
        }
        f fVar4 = (f) view.getLayoutParams();
        int i8 = fVar4.c;
        if (i8 == 0) {
            i8 = 8388661;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i8, i4);
        int i9 = absoluteGravity & 7;
        int i10 = absoluteGravity & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth2 = view.getMeasuredWidth();
        int measuredHeight2 = view.getMeasuredHeight();
        if (i4 == 1) {
            i6 = width - i6;
        }
        int h4 = h(i6) - measuredWidth2;
        if (i9 == 1) {
            h4 += measuredWidth2 / 2;
        } else if (i9 == 5) {
            h4 += measuredWidth2;
        }
        if (i10 == 16) {
            i5 = 0 + (measuredHeight2 / 2);
        } else if (i10 == 80) {
            i5 = measuredHeight2 + 0;
        }
        int max = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar4).leftMargin, Math.min(h4, ((width - getPaddingRight()) - measuredWidth2) - ((ViewGroup.MarginLayoutParams) fVar4).rightMargin));
        int max2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar4).topMargin, Math.min(i5, ((height - getPaddingBottom()) - measuredHeight2) - ((ViewGroup.MarginLayoutParams) fVar4).bottomMargin));
        view.layout(max, max2, measuredWidth2 + max, measuredHeight2 + max2);
    }

    public final void r(View view, int i4, int i5, int i6) {
        measureChildWithMargins(view, i4, i5, i6, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z3) {
        c cVar = ((f) view.getLayoutParams()).f798a;
        if (cVar == null || !cVar.m(this, view, rect, z3)) {
            return super.requestChildRectangleOnScreen(view, rect, z3);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z3) {
        super.requestDisallowInterceptTouchEvent(z3);
        if (!z3 || this.f785i) {
            return;
        }
        u(false);
        this.f785i = true;
    }

    public final boolean s(MotionEvent motionEvent, int i4) {
        boolean z3;
        int actionMasked = motionEvent.getActionMasked();
        ArrayList arrayList = this.f782e;
        arrayList.clear();
        boolean isChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i5 = childCount - 1; i5 >= 0; i5--) {
            arrayList.add(getChildAt(isChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i5) : i5));
        }
        i iVar = f779y;
        if (iVar != null) {
            Collections.sort(arrayList, iVar);
        }
        int size = arrayList.size();
        MotionEvent motionEvent2 = null;
        boolean z4 = false;
        boolean z5 = false;
        for (int i6 = 0; i6 < size; i6++) {
            View view = (View) arrayList.get(i6);
            f fVar = (f) view.getLayoutParams();
            c cVar = fVar.f798a;
            if (!(z4 || z5) || actionMasked == 0) {
                if (!z4 && cVar != null) {
                    if (i4 == 0) {
                        z4 = cVar.g(this, view, motionEvent);
                    } else if (i4 == 1) {
                        z4 = cVar.r(this, view, motionEvent);
                    }
                    if (z4) {
                        this.f788l = view;
                    }
                }
                if (fVar.f798a == null) {
                    fVar.f808m = false;
                }
                boolean z6 = fVar.f808m;
                if (z6) {
                    z3 = true;
                } else {
                    z3 = z6 | false;
                    fVar.f808m = z3;
                }
                z5 = z3 && !z6;
                if (z3 && !z5) {
                    break;
                }
            } else if (cVar != null) {
                if (motionEvent2 == null) {
                    long uptimeMillis = SystemClock.uptimeMillis();
                    motionEvent2 = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                }
                if (i4 == 0) {
                    cVar.g(this, view, motionEvent2);
                } else if (i4 == 1) {
                    cVar.r(this, view, motionEvent2);
                }
            }
        }
        arrayList.clear();
        return z4;
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z3) {
        super.setFitsSystemWindows(z3);
        x();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f794s = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.f793r;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable mutate = drawable != null ? drawable.mutate() : null;
            this.f793r = mutate;
            if (mutate != null) {
                if (mutate.isStateful()) {
                    this.f793r.setState(getDrawableState());
                }
                Drawable drawable3 = this.f793r;
                WeakHashMap<View, String> weakHashMap = s.f2530a;
                a0.c.f(drawable3, getLayoutDirection());
                this.f793r.setVisible(getVisibility() == 0, false);
                this.f793r.setCallback(this);
            }
            WeakHashMap<View, String> weakHashMap2 = s.f2530a;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarBackgroundColor(int i4) {
        setStatusBarBackground(new ColorDrawable(i4));
    }

    public void setStatusBarBackgroundResource(int i4) {
        setStatusBarBackground(i4 != 0 ? x.a.b(getContext(), i4) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i4) {
        super.setVisibility(i4);
        boolean z3 = i4 == 0;
        Drawable drawable = this.f793r;
        if (drawable == null || drawable.isVisible() == z3) {
            return;
        }
        this.f793r.setVisible(z3, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x0159, code lost:
    
        throw new java.lang.IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0075, code lost:
    
        if (r12 != false) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x015a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void t() {
        /*
            Method dump skipped, instructions count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.t():void");
    }

    public final void u(boolean z3) {
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            c cVar = ((f) childAt.getLayoutParams()).f798a;
            if (cVar != null) {
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z3) {
                    cVar.g(this, childAt, obtain);
                } else {
                    cVar.r(this, childAt, obtain);
                }
                obtain.recycle();
            }
        }
        for (int i5 = 0; i5 < childCount; i5++) {
            ((f) getChildAt(i5).getLayoutParams()).f808m = false;
        }
        this.f788l = null;
        this.f785i = false;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f793r;
    }

    public final void x() {
        if (Build.VERSION.SDK_INT < 21) {
            return;
        }
        WeakHashMap<View, String> weakHashMap = s.f2530a;
        if (!getFitsSystemWindows()) {
            s.t(this, null);
            return;
        }
        if (this.t == null) {
            this.t = new a();
        }
        s.t(this, this.t);
        setSystemUiVisibility(1280);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof f ? new f((f) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new f((ViewGroup.MarginLayoutParams) layoutParams) : new f(layoutParams);
    }
}
