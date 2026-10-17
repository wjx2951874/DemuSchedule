package u0;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.util.Property;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class j<T> extends Property<T, Float> {

    /* renamed from: a, reason: collision with root package name */
    public final Property<T, PointF> f3643a;

    /* renamed from: b, reason: collision with root package name */
    public final PathMeasure f3644b;
    public final float c;

    /* renamed from: d, reason: collision with root package name */
    public final float[] f3645d;

    /* renamed from: e, reason: collision with root package name */
    public final PointF f3646e;

    /* renamed from: f, reason: collision with root package name */
    public float f3647f;

    public j(Property<T, PointF> property, Path path) {
        super(Float.class, property.getName());
        this.f3645d = new float[2];
        this.f3646e = new PointF();
        this.f3643a = property;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        this.f3644b = pathMeasure;
        this.c = pathMeasure.getLength();
    }

    @Override // android.util.Property
    public final Float get(Object obj) {
        return Float.valueOf(this.f3647f);
    }

    @Override // android.util.Property
    public final void set(Object obj, Float f4) {
        Float f5 = f4;
        this.f3647f = f5.floatValue();
        PathMeasure pathMeasure = this.f3644b;
        float floatValue = f5.floatValue() * this.c;
        float[] fArr = this.f3645d;
        pathMeasure.getPosTan(floatValue, fArr, null);
        PointF pointF = this.f3646e;
        pointF.x = fArr[0];
        pointF.y = fArr[1];
        this.f3643a.set(obj, pointF);
    }
}
