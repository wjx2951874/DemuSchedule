package u0;

import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public static final v f3686a;

    /* renamed from: b, reason: collision with root package name */
    public static final a f3687b;

    public static class a extends Property<View, Float> {
        public a() {
            super(Float.class, "translationAlpha");
        }

        @Override // android.util.Property
        public final Float get(View view) {
            return Float.valueOf(u.f3686a.L(view));
        }

        @Override // android.util.Property
        public final void set(View view, Float f4) {
            float floatValue = f4.floatValue();
            u.f3686a.M(view, floatValue);
        }
    }

    public static class b extends Property<View, Rect> {
        public b() {
            super(Rect.class, "clipBounds");
        }

        @Override // android.util.Property
        public final Rect get(View view) {
            WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
            return view.getClipBounds();
        }

        @Override // android.util.Property
        public final void set(View view, Rect rect) {
            WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
            view.setClipBounds(rect);
        }
    }

    static {
        int i4 = Build.VERSION.SDK_INT;
        f3686a = i4 >= 29 ? new a0() : i4 >= 23 ? new z() : i4 >= 22 ? new y() : i4 >= 21 ? new w() : new v();
        f3687b = new a();
        new b();
    }

    public static void a(View view, int i4, int i5, int i6, int i7) {
        f3686a.z(view, i4, i5, i6, i7);
    }
}
