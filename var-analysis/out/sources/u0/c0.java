package u0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;
import u0.l;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public abstract class c0 extends l {
    public static final String[] A = {"android:visibility:visibility", "android:visibility:parent"};

    /* renamed from: z, reason: collision with root package name */
    public int f3620z = 3;

    public static class a extends AnimatorListenerAdapter implements l.d {

        /* renamed from: a, reason: collision with root package name */
        public final View f3621a;

        /* renamed from: b, reason: collision with root package name */
        public final int f3622b;
        public final ViewGroup c;

        /* renamed from: e, reason: collision with root package name */
        public boolean f3624e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f3625f = false;

        /* renamed from: d, reason: collision with root package name */
        public final boolean f3623d = true;

        public a(View view, int i4) {
            this.f3621a = view;
            this.f3622b = i4;
            this.c = (ViewGroup) view.getParent();
            f(true);
        }

        @Override // u0.l.d
        public final void a() {
        }

        @Override // u0.l.d
        public final void b(l lVar) {
        }

        @Override // u0.l.d
        public final void c() {
            f(false);
        }

        @Override // u0.l.d
        public final void d() {
            f(true);
        }

        @Override // u0.l.d
        public final void e(l lVar) {
            if (!this.f3625f) {
                u.f3686a.B(this.f3621a, this.f3622b);
                ViewGroup viewGroup = this.c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            f(false);
            lVar.w(this);
        }

        public final void f(boolean z3) {
            ViewGroup viewGroup;
            if (!this.f3623d || this.f3624e == z3 || (viewGroup = this.c) == null) {
                return;
            }
            this.f3624e = z3;
            t.a(viewGroup, z3);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.f3625f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (!this.f3625f) {
                u.f3686a.B(this.f3621a, this.f3622b);
                ViewGroup viewGroup = this.c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            f(false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public final void onAnimationPause(Animator animator) {
            if (this.f3625f) {
                return;
            }
            u.f3686a.B(this.f3621a, this.f3622b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public final void onAnimationResume(Animator animator) {
            if (this.f3625f) {
                return;
            }
            u.f3686a.B(this.f3621a, 0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public boolean f3626a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f3627b;
        public int c;

        /* renamed from: d, reason: collision with root package name */
        public int f3628d;

        /* renamed from: e, reason: collision with root package name */
        public ViewGroup f3629e;

        /* renamed from: f, reason: collision with root package name */
        public ViewGroup f3630f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x006d, code lost:
    
        if (r9 == 0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0077, code lost:
    
        if (r0.f3629e == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0087, code lost:
    
        if (r0.c == 0) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0059 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static u0.c0.b J(u0.s r8, u0.s r9) {
        /*
            u0.c0$b r0 = new u0.c0$b
            r0.<init>()
            r1 = 0
            r0.f3626a = r1
            r0.f3627b = r1
            java.lang.String r2 = "android:visibility:parent"
            r3 = 0
            r4 = -1
            java.lang.String r5 = "android:visibility:visibility"
            if (r8 == 0) goto L2f
            java.util.HashMap r6 = r8.f3683a
            boolean r7 = r6.containsKey(r5)
            if (r7 == 0) goto L2f
            java.lang.Object r7 = r6.get(r5)
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            r0.c = r7
            java.lang.Object r6 = r6.get(r2)
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            r0.f3629e = r6
            goto L33
        L2f:
            r0.c = r4
            r0.f3629e = r3
        L33:
            if (r9 == 0) goto L52
            java.util.HashMap r6 = r9.f3683a
            boolean r7 = r6.containsKey(r5)
            if (r7 == 0) goto L52
            java.lang.Object r3 = r6.get(r5)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r0.f3628d = r3
            java.lang.Object r2 = r6.get(r2)
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            r0.f3630f = r2
            goto L56
        L52:
            r0.f3628d = r4
            r0.f3630f = r3
        L56:
            r2 = 1
            if (r8 == 0) goto L7a
            if (r9 == 0) goto L7a
            int r8 = r0.c
            int r9 = r0.f3628d
            if (r8 != r9) goto L68
            android.view.ViewGroup r3 = r0.f3629e
            android.view.ViewGroup r4 = r0.f3630f
            if (r3 != r4) goto L68
            return r0
        L68:
            if (r8 == r9) goto L70
            if (r8 != 0) goto L6d
            goto L89
        L6d:
            if (r9 != 0) goto L8d
            goto L80
        L70:
            android.view.ViewGroup r8 = r0.f3630f
            if (r8 != 0) goto L75
            goto L89
        L75:
            android.view.ViewGroup r8 = r0.f3629e
            if (r8 != 0) goto L8d
            goto L80
        L7a:
            if (r8 != 0) goto L83
            int r8 = r0.f3628d
            if (r8 != 0) goto L83
        L80:
            r0.f3627b = r2
            goto L8b
        L83:
            if (r9 != 0) goto L8d
            int r8 = r0.c
            if (r8 != 0) goto L8d
        L89:
            r0.f3627b = r1
        L8b:
            r0.f3626a = r2
        L8d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.c0.J(u0.s, u0.s):u0.c0$b");
    }

    public final void I(s sVar) {
        View view = sVar.f3684b;
        int visibility = view.getVisibility();
        HashMap hashMap = sVar.f3683a;
        hashMap.put("android:visibility:visibility", Integer.valueOf(visibility));
        hashMap.put("android:visibility:parent", view.getParent());
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        hashMap.put("android:visibility:screenLocation", iArr);
    }

    @Override // u0.l
    public final void e(s sVar) {
        I(sVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0043, code lost:
    
        if (J(o(r3, false), r(r3, false)).f3626a != false) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01ed  */
    @Override // u0.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.animation.Animator l(android.view.ViewGroup r22, u0.s r23, u0.s r24) {
        /*
            Method dump skipped, instructions count: 737
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.c0.l(android.view.ViewGroup, u0.s, u0.s):android.animation.Animator");
    }

    @Override // u0.l
    public final String[] q() {
        return A;
    }

    @Override // u0.l
    public final boolean s(s sVar, s sVar2) {
        if (sVar == null && sVar2 == null) {
            return false;
        }
        if (sVar != null && sVar2 != null && sVar2.f3683a.containsKey("android:visibility:visibility") != sVar.f3683a.containsKey("android:visibility:visibility")) {
            return false;
        }
        b J = J(sVar, sVar2);
        if (J.f3626a) {
            return J.c == 0 || J.f3628d == 0;
        }
        return false;
    }
}
