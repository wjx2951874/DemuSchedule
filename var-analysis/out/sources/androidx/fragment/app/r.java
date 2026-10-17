package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Transformation;
import androidx.fragment.app.n;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class r {

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final Animation f1001a;

        /* renamed from: b, reason: collision with root package name */
        public final Animator f1002b;

        public a(Animator animator) {
            this.f1001a = null;
            this.f1002b = animator;
        }

        public a(Animation animation) {
            this.f1001a = animation;
            this.f1002b = null;
        }
    }

    public static class b extends AnimationSet implements Runnable {
        public final ViewGroup c;

        /* renamed from: d, reason: collision with root package name */
        public final View f1003d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f1004e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f1005f;
        public boolean g;

        public b(Animation animation, ViewGroup viewGroup, View view) {
            super(false);
            this.g = true;
            this.c = viewGroup;
            this.f1003d = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public final boolean getTransformation(long j4, Transformation transformation) {
            this.g = true;
            if (this.f1004e) {
                return !this.f1005f;
            }
            if (!super.getTransformation(j4, transformation)) {
                this.f1004e = true;
                g0.p.a(this.c, this);
            }
            return true;
        }

        @Override // android.view.animation.Animation
        public final boolean getTransformation(long j4, Transformation transformation, float f4) {
            this.g = true;
            if (this.f1004e) {
                return !this.f1005f;
            }
            if (!super.getTransformation(j4, transformation, f4)) {
                this.f1004e = true;
                g0.p.a(this.c, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z3 = this.f1004e;
            ViewGroup viewGroup = this.c;
            if (z3 || !this.g) {
                viewGroup.endViewTransition(this.f1003d);
                this.f1005f = true;
            } else {
                this.g = false;
                viewGroup.post(this);
            }
        }
    }

    public static a a(Context context, n nVar, boolean z3, boolean z4) {
        int i4;
        n.b bVar = nVar.J;
        boolean z5 = false;
        int i5 = bVar == null ? 0 : bVar.f984f;
        if (z4) {
            if (z3) {
                if (bVar != null) {
                    i4 = bVar.f982d;
                }
                i4 = 0;
            } else {
                if (bVar != null) {
                    i4 = bVar.f983e;
                }
                i4 = 0;
            }
        } else if (z3) {
            if (bVar != null) {
                i4 = bVar.f981b;
            }
            i4 = 0;
        } else {
            if (bVar != null) {
                i4 = bVar.c;
            }
            i4 = 0;
        }
        nVar.Q(0, 0, 0, 0);
        ViewGroup viewGroup = nVar.F;
        if (viewGroup != null && viewGroup.getTag(2131231272) != null) {
            nVar.F.setTag(2131231272, null);
        }
        ViewGroup viewGroup2 = nVar.F;
        if (viewGroup2 != null && viewGroup2.getLayoutTransition() != null) {
            return null;
        }
        if (i4 == 0 && i5 != 0) {
            i4 = i5 != 4097 ? i5 != 4099 ? i5 != 8194 ? -1 : z3 ? 2130837507 : 2130837508 : z3 ? 2130837509 : 2130837510 : z3 ? 2130837511 : 2130837512;
        }
        if (i4 != 0) {
            boolean equals = "anim".equals(context.getResources().getResourceTypeName(i4));
            if (equals) {
                try {
                    Animation loadAnimation = AnimationUtils.loadAnimation(context, i4);
                    if (loadAnimation != null) {
                        return new a(loadAnimation);
                    }
                    z5 = true;
                } catch (Resources.NotFoundException e4) {
                    throw e4;
                } catch (RuntimeException unused) {
                }
            }
            if (!z5) {
                try {
                    Animator loadAnimator = AnimatorInflater.loadAnimator(context, i4);
                    if (loadAnimator != null) {
                        return new a(loadAnimator);
                    }
                } catch (RuntimeException e5) {
                    if (equals) {
                        throw e5;
                    }
                    Animation loadAnimation2 = AnimationUtils.loadAnimation(context, i4);
                    if (loadAnimation2 != null) {
                        return new a(loadAnimation2);
                    }
                }
            }
        }
        return null;
    }
}
