package c2;

import android.animation.TypeEvaluator;
import android.graphics.drawable.Drawable;
import android.util.Property;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public interface e {

    public static class a implements TypeEvaluator<d> {

        /* renamed from: b, reason: collision with root package name */
        public static final a f1654b = new a();

        /* renamed from: a, reason: collision with root package name */
        public final d f1655a = new d();

        @Override // android.animation.TypeEvaluator
        public final d evaluate(float f4, d dVar, d dVar2) {
            d dVar3 = dVar;
            d dVar4 = dVar2;
            float f5 = dVar3.f1658a;
            float f6 = 1.0f - f4;
            float f7 = (dVar4.f1658a * f4) + (f5 * f6);
            float f8 = dVar3.f1659b;
            float f9 = (dVar4.f1659b * f4) + (f8 * f6);
            float f10 = dVar3.c;
            float f11 = (f4 * dVar4.c) + (f6 * f10);
            d dVar5 = this.f1655a;
            dVar5.f1658a = f7;
            dVar5.f1659b = f9;
            dVar5.c = f11;
            return dVar5;
        }
    }

    public static class b extends Property<e, d> {

        /* renamed from: a, reason: collision with root package name */
        public static final b f1656a = new b();

        public b() {
            super(d.class, "circularReveal");
        }

        @Override // android.util.Property
        public final d get(e eVar) {
            return eVar.getRevealInfo();
        }

        @Override // android.util.Property
        public final void set(e eVar, d dVar) {
            eVar.setRevealInfo(dVar);
        }
    }

    public static class c extends Property<e, Integer> {

        /* renamed from: a, reason: collision with root package name */
        public static final c f1657a = new c();

        public c() {
            super(Integer.class, "circularRevealScrimColor");
        }

        @Override // android.util.Property
        public final Integer get(e eVar) {
            return Integer.valueOf(eVar.getCircularRevealScrimColor());
        }

        @Override // android.util.Property
        public final void set(e eVar, Integer num) {
            eVar.setCircularRevealScrimColor(num.intValue());
        }
    }

    public static class d {

        /* renamed from: a, reason: collision with root package name */
        public float f1658a;

        /* renamed from: b, reason: collision with root package name */
        public float f1659b;
        public float c;

        public d() {
        }

        public d(float f4, float f5, float f6) {
            this.f1658a = f4;
            this.f1659b = f5;
            this.c = f6;
        }
    }

    void a();

    void b();

    int getCircularRevealScrimColor();

    d getRevealInfo();

    void setCircularRevealOverlayDrawable(Drawable drawable);

    void setCircularRevealScrimColor(int i4);

    void setRevealInfo(d dVar);
}
