package com.google.android.material.floatingactionbutton;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.util.Property;
import android.util.StateSet;
import android.view.View;
import androidx.navigation.s;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import i2.h;
import java.util.ArrayList;
import java.util.Iterator;
import n2.i;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public i f1981a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f1982b;

    /* renamed from: d, reason: collision with root package name */
    public float f1983d;

    /* renamed from: e, reason: collision with root package name */
    public float f1984e;

    /* renamed from: f, reason: collision with root package name */
    public float f1985f;
    public final i2.h g;

    /* renamed from: h, reason: collision with root package name */
    public q1.g f1986h;

    /* renamed from: i, reason: collision with root package name */
    public q1.g f1987i;

    /* renamed from: j, reason: collision with root package name */
    public Animator f1988j;

    /* renamed from: k, reason: collision with root package name */
    public q1.g f1989k;

    /* renamed from: l, reason: collision with root package name */
    public q1.g f1990l;

    /* renamed from: m, reason: collision with root package name */
    public float f1991m;

    /* renamed from: p, reason: collision with root package name */
    public ArrayList<Animator.AnimatorListener> f1993p;

    /* renamed from: q, reason: collision with root package name */
    public ArrayList<Animator.AnimatorListener> f1994q;

    /* renamed from: r, reason: collision with root package name */
    public ArrayList<e> f1995r;

    /* renamed from: s, reason: collision with root package name */
    public final FloatingActionButton f1996s;
    public final m2.b t;
    public final Matrix v;

    /* renamed from: w, reason: collision with root package name */
    public h2.b f1998w;

    /* renamed from: x, reason: collision with root package name */
    public static final o0.a f1978x = q1.a.c;

    /* renamed from: y, reason: collision with root package name */
    public static final int[] f1979y = {R.attr.state_pressed, R.attr.state_enabled};

    /* renamed from: z, reason: collision with root package name */
    public static final int[] f1980z = {R.attr.state_hovered, R.attr.state_focused, R.attr.state_enabled};
    public static final int[] A = {R.attr.state_focused, R.attr.state_enabled};
    public static final int[] B = {R.attr.state_hovered, R.attr.state_enabled};
    public static final int[] C = {R.attr.state_enabled};
    public static final int[] D = new int[0];
    public boolean c = true;

    /* renamed from: n, reason: collision with root package name */
    public float f1992n = 1.0f;
    public int o = 0;

    /* renamed from: u, reason: collision with root package name */
    public final Rect f1997u = new Rect();

    public class a extends q1.f {
        public a() {
        }

        @Override // android.animation.TypeEvaluator
        public final Matrix evaluate(float f4, Matrix matrix, Matrix matrix2) {
            d.this.f1992n = f4;
            float[] fArr = this.f3388a;
            matrix.getValues(fArr);
            float[] fArr2 = this.f3389b;
            matrix2.getValues(fArr2);
            for (int i4 = 0; i4 < 9; i4++) {
                float f5 = fArr2[i4];
                float f6 = fArr[i4];
                fArr2[i4] = ((f5 - f6) * f4) + f6;
            }
            Matrix matrix3 = this.c;
            matrix3.setValues(fArr2);
            return matrix3;
        }
    }

    public class b extends h {
        public b(d dVar) {
            super();
        }

        @Override // com.google.android.material.floatingactionbutton.d.h
        public final float a() {
            return 0.0f;
        }
    }

    public class c extends h {
        public c() {
            super();
        }

        @Override // com.google.android.material.floatingactionbutton.d.h
        public final float a() {
            d dVar = d.this;
            return dVar.f1983d + dVar.f1984e;
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.d$d, reason: collision with other inner class name */
    public class C0021d extends h {
        public C0021d() {
            super();
        }

        @Override // com.google.android.material.floatingactionbutton.d.h
        public final float a() {
            d dVar = d.this;
            return dVar.f1983d + dVar.f1985f;
        }
    }

    public interface e {
        void a();

        void b();
    }

    public interface f {
    }

    public class g extends h {
        public g() {
            super();
        }

        @Override // com.google.android.material.floatingactionbutton.d.h
        public final float a() {
            return d.this.f1983d;
        }
    }

    public abstract class h extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a, reason: collision with root package name */
        public boolean f2000a;

        public h() {
        }

        public abstract float a();

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            d.this.getClass();
            this.f2000a = false;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            boolean z3 = this.f2000a;
            d dVar = d.this;
            if (!z3) {
                dVar.getClass();
                a();
                this.f2000a = true;
            }
            valueAnimator.getAnimatedFraction();
            dVar.getClass();
        }
    }

    public d(FloatingActionButton floatingActionButton, FloatingActionButton.b bVar) {
        new RectF();
        new RectF();
        this.v = new Matrix();
        this.f1996s = floatingActionButton;
        this.t = bVar;
        i2.h hVar = new i2.h();
        this.g = hVar;
        hVar.a(f1979y, b(new C0021d()));
        hVar.a(f1980z, b(new c()));
        hVar.a(A, b(new c()));
        hVar.a(B, b(new c()));
        hVar.a(C, b(new g()));
        hVar.a(D, b(new b(this)));
        this.f1991m = floatingActionButton.getRotation();
    }

    public static ValueAnimator b(h hVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(f1978x);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(hVar);
        valueAnimator.addUpdateListener(hVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    public final AnimatorSet a(q1.g gVar, float f4, float f5, float f6) {
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float[] fArr = {f4};
        FloatingActionButton floatingActionButton = this.f1996s;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) property, fArr);
        gVar.c("opacity").a(ofFloat);
        arrayList.add(ofFloat);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.SCALE_X, f5);
        gVar.c("scale").a(ofFloat2);
        int i4 = Build.VERSION.SDK_INT;
        if (i4 == 26) {
            ofFloat2.setEvaluator(new h2.a());
        }
        arrayList.add(ofFloat2);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.SCALE_Y, f5);
        gVar.c("scale").a(ofFloat3);
        if (i4 == 26) {
            ofFloat3.setEvaluator(new h2.a());
        }
        arrayList.add(ofFloat3);
        Matrix matrix = this.v;
        matrix.reset();
        floatingActionButton.getDrawable();
        ObjectAnimator ofObject = ObjectAnimator.ofObject(floatingActionButton, new q1.e(), new a(), new Matrix(matrix));
        gVar.c("iconScale").a(ofObject);
        arrayList.add(ofObject);
        AnimatorSet animatorSet = new AnimatorSet();
        s.y(animatorSet, arrayList);
        return animatorSet;
    }

    public float c() {
        return this.f1983d;
    }

    public void d(Rect rect) {
        int sizeDimension = this.f1982b ? (0 - this.f1996s.getSizeDimension()) / 2 : 0;
        int max = Math.max(sizeDimension, (int) Math.ceil(this.c ? c() + this.f1985f : 0.0f));
        int max2 = Math.max(sizeDimension, (int) Math.ceil(r0 * 1.5f));
        rect.set(max, max2, max, max2);
    }

    public void e() {
        i2.h hVar = this.g;
        ValueAnimator valueAnimator = hVar.c;
        if (valueAnimator != null) {
            valueAnimator.end();
            hVar.c = null;
        }
    }

    public void f() {
    }

    public void g(int[] iArr) {
        h.b bVar;
        ValueAnimator valueAnimator;
        i2.h hVar = this.g;
        ArrayList<h.b> arrayList = hVar.f2715a;
        int size = arrayList.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                bVar = null;
                break;
            }
            bVar = arrayList.get(i4);
            if (StateSet.stateSetMatches(bVar.f2719a, iArr)) {
                break;
            } else {
                i4++;
            }
        }
        h.b bVar2 = hVar.f2716b;
        if (bVar == bVar2) {
            return;
        }
        if (bVar2 != null && (valueAnimator = hVar.c) != null) {
            valueAnimator.cancel();
            hVar.c = null;
        }
        hVar.f2716b = bVar;
        if (bVar != null) {
            ValueAnimator valueAnimator2 = bVar.f2720b;
            hVar.c = valueAnimator2;
            valueAnimator2.start();
        }
    }

    public void h(float f4, float f5, float f6) {
        l();
        throw null;
    }

    public final void i() {
        ArrayList<e> arrayList = this.f1995r;
        if (arrayList != null) {
            Iterator<e> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }
    }

    public void j() {
    }

    public void k() {
        if (Build.VERSION.SDK_INT == 19) {
            float f4 = this.f1991m % 90.0f;
            FloatingActionButton floatingActionButton = this.f1996s;
            if (f4 != 0.0f) {
                if (floatingActionButton.getLayerType() != 1) {
                    floatingActionButton.setLayerType(1, null);
                }
            } else if (floatingActionButton.getLayerType() != 0) {
                floatingActionButton.setLayerType(0, null);
            }
        }
    }

    public final void l() {
        d(this.f1997u);
        throw new NullPointerException("Didn't initialize content background");
    }
}
