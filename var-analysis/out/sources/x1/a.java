package x1;

import a0.c;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.view.View;
import com.google.android.material.button.MaterialButton;
import g0.s;
import java.util.WeakHashMap;
import l2.a;
import l2.b;
import n2.f;
import n2.i;
import n2.m;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a {
    public static final boolean t;

    /* renamed from: a, reason: collision with root package name */
    public final MaterialButton f3873a;

    /* renamed from: b, reason: collision with root package name */
    public i f3874b;
    public int c;

    /* renamed from: d, reason: collision with root package name */
    public int f3875d;

    /* renamed from: e, reason: collision with root package name */
    public int f3876e;

    /* renamed from: f, reason: collision with root package name */
    public int f3877f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public int f3878h;

    /* renamed from: i, reason: collision with root package name */
    public PorterDuff.Mode f3879i;

    /* renamed from: j, reason: collision with root package name */
    public ColorStateList f3880j;

    /* renamed from: k, reason: collision with root package name */
    public ColorStateList f3881k;

    /* renamed from: l, reason: collision with root package name */
    public ColorStateList f3882l;

    /* renamed from: m, reason: collision with root package name */
    public Drawable f3883m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f3884n = false;
    public boolean o = false;

    /* renamed from: p, reason: collision with root package name */
    public boolean f3885p = false;

    /* renamed from: q, reason: collision with root package name */
    public boolean f3886q;

    /* renamed from: r, reason: collision with root package name */
    public LayerDrawable f3887r;

    /* renamed from: s, reason: collision with root package name */
    public int f3888s;

    static {
        t = Build.VERSION.SDK_INT >= 21;
    }

    public a(MaterialButton materialButton, i iVar) {
        this.f3873a = materialButton;
        this.f3874b = iVar;
    }

    public final m a() {
        LayerDrawable layerDrawable = this.f3887r;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return (m) (this.f3887r.getNumberOfLayers() > 2 ? this.f3887r.getDrawable(2) : this.f3887r.getDrawable(1));
    }

    public final f b(boolean z3) {
        LayerDrawable layerDrawable = this.f3887r;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (f) (t ? (LayerDrawable) ((InsetDrawable) this.f3887r.getDrawable(0)).getDrawable() : this.f3887r).getDrawable(!z3 ? 1 : 0);
    }

    public final void c(i iVar) {
        this.f3874b = iVar;
        if (b(false) != null) {
            b(false).setShapeAppearanceModel(iVar);
        }
        if (b(true) != null) {
            b(true).setShapeAppearanceModel(iVar);
        }
        if (a() != null) {
            a().setShapeAppearanceModel(iVar);
        }
    }

    public final void d(int i4, int i5) {
        WeakHashMap<View, String> weakHashMap = s.f2530a;
        MaterialButton materialButton = this.f3873a;
        int paddingStart = materialButton.getPaddingStart();
        int paddingTop = materialButton.getPaddingTop();
        int paddingEnd = materialButton.getPaddingEnd();
        int paddingBottom = materialButton.getPaddingBottom();
        int i6 = this.f3876e;
        int i7 = this.f3877f;
        this.f3877f = i5;
        this.f3876e = i4;
        if (!this.o) {
            e();
        }
        materialButton.setPaddingRelative(paddingStart, (paddingTop + i4) - i6, paddingEnd, (paddingBottom + i5) - i7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v12, types: [android.graphics.drawable.LayerDrawable, android.graphics.drawable.RippleDrawable] */
    public final void e() {
        InsetDrawable insetDrawable;
        f fVar = new f(this.f3874b);
        MaterialButton materialButton = this.f3873a;
        fVar.h(materialButton.getContext());
        c.h(fVar, this.f3880j);
        PorterDuff.Mode mode = this.f3879i;
        if (mode != null) {
            c.i(fVar, mode);
        }
        float f4 = this.f3878h;
        ColorStateList colorStateList = this.f3881k;
        fVar.c.f3110k = f4;
        fVar.invalidateSelf();
        f.b bVar = fVar.c;
        if (bVar.f3104d != colorStateList) {
            bVar.f3104d = colorStateList;
            fVar.onStateChange(fVar.getState());
        }
        f fVar2 = new f(this.f3874b);
        fVar2.setTint(0);
        float f5 = this.f3878h;
        int u3 = this.f3884n ? androidx.navigation.s.u(materialButton, 2130903242) : 0;
        fVar2.c.f3110k = f5;
        fVar2.invalidateSelf();
        ColorStateList valueOf = ColorStateList.valueOf(u3);
        f.b bVar2 = fVar2.c;
        if (bVar2.f3104d != valueOf) {
            bVar2.f3104d = valueOf;
            fVar2.onStateChange(fVar2.getState());
        }
        if (t) {
            f fVar3 = new f(this.f3874b);
            this.f3883m = fVar3;
            c.g(fVar3, -1);
            ?? rippleDrawable = new RippleDrawable(b.b(this.f3882l), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{fVar2, fVar}), this.c, this.f3876e, this.f3875d, this.f3877f), this.f3883m);
            this.f3887r = rippleDrawable;
            insetDrawable = rippleDrawable;
        } else {
            l2.a aVar = new l2.a(new a.C0052a(new f(this.f3874b)));
            this.f3883m = aVar;
            c.h(aVar, b.b(this.f3882l));
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{fVar2, fVar, this.f3883m});
            this.f3887r = layerDrawable;
            insetDrawable = new InsetDrawable((Drawable) layerDrawable, this.c, this.f3876e, this.f3875d, this.f3877f);
        }
        materialButton.setInternalBackground(insetDrawable);
        f b4 = b(false);
        if (b4 != null) {
            b4.i(this.f3888s);
        }
    }

    public final void f() {
        f b4 = b(false);
        f b5 = b(true);
        if (b4 != null) {
            float f4 = this.f3878h;
            ColorStateList colorStateList = this.f3881k;
            b4.c.f3110k = f4;
            b4.invalidateSelf();
            f.b bVar = b4.c;
            if (bVar.f3104d != colorStateList) {
                bVar.f3104d = colorStateList;
                b4.onStateChange(b4.getState());
            }
            if (b5 != null) {
                float f5 = this.f3878h;
                int u3 = this.f3884n ? androidx.navigation.s.u(this.f3873a, 2130903242) : 0;
                b5.c.f3110k = f5;
                b5.invalidateSelf();
                ColorStateList valueOf = ColorStateList.valueOf(u3);
                f.b bVar2 = b5.c;
                if (bVar2.f3104d != valueOf) {
                    bVar2.f3104d = valueOf;
                    b5.onStateChange(b5.getState());
                }
            }
        }
    }
}
