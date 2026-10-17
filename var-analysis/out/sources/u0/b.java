package u0;

import android.animation.AnimatorListenerAdapter;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b extends l {
    public static final C0066b A;
    public static final c B;
    public static final d C;
    public static final e D;
    public static final f E;

    /* renamed from: z, reason: collision with root package name */
    public static final String[] f3607z = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    public static class a extends Property<Drawable, PointF> {

        /* renamed from: a, reason: collision with root package name */
        public final Rect f3608a;

        public a() {
            super(PointF.class, "boundsOrigin");
            this.f3608a = new Rect();
        }

        @Override // android.util.Property
        public final PointF get(Drawable drawable) {
            drawable.copyBounds(this.f3608a);
            return new PointF(r0.left, r0.top);
        }

        @Override // android.util.Property
        public final void set(Drawable drawable, PointF pointF) {
            Drawable drawable2 = drawable;
            PointF pointF2 = pointF;
            Rect rect = this.f3608a;
            drawable2.copyBounds(rect);
            rect.offsetTo(Math.round(pointF2.x), Math.round(pointF2.y));
            drawable2.setBounds(rect);
        }
    }

    /* renamed from: u0.b$b, reason: collision with other inner class name */
    public static class C0066b extends Property<i, PointF> {
        public C0066b() {
            super(PointF.class, "topLeft");
        }

        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ PointF get(i iVar) {
            return null;
        }

        @Override // android.util.Property
        public final void set(i iVar, PointF pointF) {
            i iVar2 = iVar;
            PointF pointF2 = pointF;
            iVar2.getClass();
            iVar2.f3611a = Math.round(pointF2.x);
            int round = Math.round(pointF2.y);
            iVar2.f3612b = round;
            int i4 = iVar2.f3615f + 1;
            iVar2.f3615f = i4;
            if (i4 == iVar2.g) {
                u.a(iVar2.f3614e, iVar2.f3611a, round, iVar2.c, iVar2.f3613d);
                iVar2.f3615f = 0;
                iVar2.g = 0;
            }
        }
    }

    public static class c extends Property<i, PointF> {
        public c() {
            super(PointF.class, "bottomRight");
        }

        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ PointF get(i iVar) {
            return null;
        }

        @Override // android.util.Property
        public final void set(i iVar, PointF pointF) {
            i iVar2 = iVar;
            PointF pointF2 = pointF;
            iVar2.getClass();
            iVar2.c = Math.round(pointF2.x);
            int round = Math.round(pointF2.y);
            iVar2.f3613d = round;
            int i4 = iVar2.g + 1;
            iVar2.g = i4;
            if (iVar2.f3615f == i4) {
                u.a(iVar2.f3614e, iVar2.f3611a, iVar2.f3612b, iVar2.c, round);
                iVar2.f3615f = 0;
                iVar2.g = 0;
            }
        }
    }

    public static class d extends Property<View, PointF> {
        public d() {
            super(PointF.class, "bottomRight");
        }

        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public final void set(View view, PointF pointF) {
            View view2 = view;
            PointF pointF2 = pointF;
            u.a(view2, view2.getLeft(), view2.getTop(), Math.round(pointF2.x), Math.round(pointF2.y));
        }
    }

    public static class e extends Property<View, PointF> {
        public e() {
            super(PointF.class, "topLeft");
        }

        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public final void set(View view, PointF pointF) {
            View view2 = view;
            PointF pointF2 = pointF;
            u.a(view2, Math.round(pointF2.x), Math.round(pointF2.y), view2.getRight(), view2.getBottom());
        }
    }

    public static class f extends Property<View, PointF> {
        public f() {
            super(PointF.class, "position");
        }

        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public final void set(View view, PointF pointF) {
            View view2 = view;
            PointF pointF2 = pointF;
            int round = Math.round(pointF2.x);
            int round2 = Math.round(pointF2.y);
            u.a(view2, round, round2, view2.getWidth() + round, view2.getHeight() + round2);
        }
    }

    public class g extends AnimatorListenerAdapter {
        private i mViewBounds;

        public g(i iVar) {
            this.mViewBounds = iVar;
        }
    }

    public class h extends o {

        /* renamed from: a, reason: collision with root package name */
        public boolean f3609a = false;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ViewGroup f3610b;

        public h(ViewGroup viewGroup) {
            this.f3610b = viewGroup;
        }

        @Override // u0.o, u0.l.d
        public final void a() {
            t.a(this.f3610b, false);
            this.f3609a = true;
        }

        @Override // u0.o, u0.l.d
        public final void c() {
            t.a(this.f3610b, false);
        }

        @Override // u0.o, u0.l.d
        public final void d() {
            t.a(this.f3610b, true);
        }

        @Override // u0.l.d
        public final void e(l lVar) {
            if (!this.f3609a) {
                t.a(this.f3610b, false);
            }
            lVar.w(this);
        }
    }

    public static class i {

        /* renamed from: a, reason: collision with root package name */
        public int f3611a;

        /* renamed from: b, reason: collision with root package name */
        public int f3612b;
        public int c;

        /* renamed from: d, reason: collision with root package name */
        public int f3613d;

        /* renamed from: e, reason: collision with root package name */
        public final View f3614e;

        /* renamed from: f, reason: collision with root package name */
        public int f3615f;
        public int g;

        public i(View view) {
            this.f3614e = view;
        }
    }

    static {
        new a();
        A = new C0066b();
        B = new c();
        C = new d();
        D = new e();
        E = new f();
    }

    public final void I(s sVar) {
        WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
        View view = sVar.f3684b;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        HashMap hashMap = sVar.f3683a;
        hashMap.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        hashMap.put("android:changeBounds:parent", view.getParent());
    }

    @Override // u0.l
    public final void e(s sVar) {
        I(sVar);
    }

    @Override // u0.l
    public final void h(s sVar) {
        I(sVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x010c  */
    @Override // u0.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.animation.Animator l(android.view.ViewGroup r19, u0.s r20, u0.s r21) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.b.l(android.view.ViewGroup, u0.s, u0.s):android.animation.Animator");
    }

    @Override // u0.l
    public final String[] q() {
        return f3607z;
    }
}
