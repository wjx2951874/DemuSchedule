package f;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import f.b;
import f.d;
import n.i;

@SuppressLint({"RestrictedAPI"})
/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a extends f.d implements a0.e {

    /* renamed from: r, reason: collision with root package name */
    public b f2386r;

    /* renamed from: s, reason: collision with root package name */
    public f f2387s;
    public int t;

    /* renamed from: u, reason: collision with root package name */
    public int f2388u;
    public boolean v;

    /* renamed from: f.a$a, reason: collision with other inner class name */
    public static class C0038a extends f {

        /* renamed from: a, reason: collision with root package name */
        public final Animatable f2389a;

        public C0038a(Animatable animatable) {
            this.f2389a = animatable;
        }

        @Override // f.a.f
        public final void c() {
            this.f2389a.start();
        }

        @Override // f.a.f
        public final void d() {
            this.f2389a.stop();
        }
    }

    public static class b extends d.a {
        public n.e<Long> I;
        public i<Integer> J;

        public b(b bVar, a aVar, Resources resources) {
            super(bVar, aVar, resources);
            i<Integer> iVar;
            if (bVar != null) {
                this.I = bVar.I;
                iVar = bVar.J;
            } else {
                this.I = new n.e<>();
                iVar = new i<>();
            }
            this.J = iVar;
        }

        @Override // f.d.a, f.b.c
        public final void e() {
            this.I = this.I.clone();
            this.J = this.J.clone();
        }

        @Override // f.d.a, android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            return new a(this, null);
        }

        @Override // f.d.a, android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            return new a(this, resources);
        }
    }

    public static class c extends f {

        /* renamed from: a, reason: collision with root package name */
        public final v0.c f2390a;

        public c(v0.c cVar) {
            this.f2390a = cVar;
        }

        @Override // f.a.f
        public final void c() {
            this.f2390a.start();
        }

        @Override // f.a.f
        public final void d() {
            this.f2390a.stop();
        }
    }

    public static class d extends f {

        /* renamed from: a, reason: collision with root package name */
        public final ObjectAnimator f2391a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f2392b;

        public d(AnimationDrawable animationDrawable, boolean z3, boolean z4) {
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            int i4 = z3 ? numberOfFrames - 1 : 0;
            int i5 = z3 ? 0 : numberOfFrames - 1;
            e eVar = new e(animationDrawable, z3);
            ObjectAnimator ofInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i4, i5);
            ofInt.setAutoCancel(true);
            ofInt.setDuration(eVar.c);
            ofInt.setInterpolator(eVar);
            this.f2392b = z4;
            this.f2391a = ofInt;
        }

        @Override // f.a.f
        public final boolean a() {
            return this.f2392b;
        }

        @Override // f.a.f
        public final void b() {
            this.f2391a.reverse();
        }

        @Override // f.a.f
        public final void c() {
            this.f2391a.start();
        }

        @Override // f.a.f
        public final void d() {
            this.f2391a.cancel();
        }
    }

    public static class e implements TimeInterpolator {

        /* renamed from: a, reason: collision with root package name */
        public int[] f2393a;

        /* renamed from: b, reason: collision with root package name */
        public int f2394b;
        public int c;

        public e(AnimationDrawable animationDrawable, boolean z3) {
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            this.f2394b = numberOfFrames;
            int[] iArr = this.f2393a;
            if (iArr == null || iArr.length < numberOfFrames) {
                this.f2393a = new int[numberOfFrames];
            }
            int[] iArr2 = this.f2393a;
            int i4 = 0;
            for (int i5 = 0; i5 < numberOfFrames; i5++) {
                int duration = animationDrawable.getDuration(z3 ? (numberOfFrames - i5) - 1 : i5);
                iArr2[i5] = duration;
                i4 += duration;
            }
            this.c = i4;
        }

        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f4) {
            int i4 = (int) ((f4 * this.c) + 0.5f);
            int i5 = this.f2394b;
            int[] iArr = this.f2393a;
            int i6 = 0;
            while (i6 < i5) {
                int i7 = iArr[i6];
                if (i4 < i7) {
                    break;
                }
                i4 -= i7;
                i6++;
            }
            return (i6 / i5) + (i6 < i5 ? i4 / this.c : 0.0f);
        }
    }

    public static abstract class f {
        public boolean a() {
            return false;
        }

        public void b() {
        }

        public abstract void c();

        public abstract void d();
    }

    public a() {
        this(null, null);
    }

    public a(b bVar, Resources resources) {
        this.t = -1;
        this.f2388u = -1;
        e(new b(bVar, this, resources));
        onStateChange(getState());
        jumpToCurrentState();
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0282, code lost:
    
        r5.onStateChange(r5.getState());
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0289, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x025b, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException(r25.getPositionDescription() + ": <transition> tag requires 'fromId' & 'toId' attributes");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static f.a g(android.content.Context r21, android.content.res.Resources.Theme r22, android.content.res.Resources r23, android.util.AttributeSet r24, android.content.res.XmlResourceParser r25) {
        /*
            Method dump skipped, instructions count: 682
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f.a.g(android.content.Context, android.content.res.Resources$Theme, android.content.res.Resources, android.util.AttributeSet, android.content.res.XmlResourceParser):f.a");
    }

    @Override // f.d, f.b
    public final b.c b() {
        return new b(this.f2386r, this, null);
    }

    @Override // f.d, f.b
    public final void e(b.c cVar) {
        super.e(cVar);
        if (cVar instanceof b) {
            this.f2386r = (b) cVar;
        }
    }

    @Override // f.d
    /* renamed from: f */
    public final d.a b() {
        return new b(this.f2386r, this, null);
    }

    @Override // f.b, android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        super.jumpToCurrentState();
        f fVar = this.f2387s;
        if (fVar != null) {
            fVar.d();
            this.f2387s = null;
            d(this.t);
            this.t = -1;
            this.f2388u = -1;
        }
    }

    @Override // f.d, f.b, android.graphics.drawable.Drawable
    public final Drawable mutate() {
        if (!this.v) {
            super.mutate();
            this.f2386r.e();
            this.v = true;
        }
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0107  */
    @Override // f.d, f.b, android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onStateChange(int[] r18) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f.a.onStateChange(int[]):boolean");
    }

    @Override // f.b, android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z3, boolean z4) {
        boolean visible = super.setVisible(z3, z4);
        f fVar = this.f2387s;
        if (fVar != null && (visible || z4)) {
            if (z3) {
                fVar.c();
            } else {
                jumpToCurrentState();
            }
        }
        return visible;
    }
}
