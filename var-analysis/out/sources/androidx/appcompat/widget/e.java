package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final View f483a;

    /* renamed from: d, reason: collision with root package name */
    public y0 f485d;

    /* renamed from: e, reason: collision with root package name */
    public y0 f486e;

    /* renamed from: f, reason: collision with root package name */
    public y0 f487f;
    public int c = -1;

    /* renamed from: b, reason: collision with root package name */
    public final j f484b = j.a();

    public e(View view) {
        this.f483a = view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        View view = this.f483a;
        Drawable background = view.getBackground();
        if (background != null) {
            int i4 = Build.VERSION.SDK_INT;
            boolean z3 = true;
            if (i4 <= 21 ? i4 == 21 : this.f485d != null) {
                if (this.f487f == null) {
                    this.f487f = new y0();
                }
                y0 y0Var = this.f487f;
                PorterDuff.Mode mode = null;
                y0Var.f639a = null;
                y0Var.f641d = false;
                y0Var.f640b = null;
                y0Var.c = false;
                WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
                ColorStateList backgroundTintList = i4 >= 21 ? view.getBackgroundTintList() : view instanceof g0.r ? ((g0.r) view).getSupportBackgroundTintList() : null;
                if (backgroundTintList != null) {
                    y0Var.f641d = true;
                    y0Var.f639a = backgroundTintList;
                }
                if (i4 >= 21) {
                    mode = view.getBackgroundTintMode();
                } else if (view instanceof g0.r) {
                    mode = ((g0.r) view).getSupportBackgroundTintMode();
                }
                if (mode != null) {
                    y0Var.c = true;
                    y0Var.f640b = mode;
                }
                if (y0Var.f641d || y0Var.c) {
                    j.e(background, y0Var, view.getDrawableState());
                } else {
                    z3 = false;
                }
                if (z3) {
                    return;
                }
            }
            y0 y0Var2 = this.f486e;
            if (y0Var2 != null) {
                j.e(background, y0Var2, view.getDrawableState());
                return;
            }
            y0 y0Var3 = this.f485d;
            if (y0Var3 != null) {
                j.e(background, y0Var3, view.getDrawableState());
            }
        }
    }

    public final ColorStateList b() {
        y0 y0Var = this.f486e;
        if (y0Var != null) {
            return y0Var.f639a;
        }
        return null;
    }

    public final PorterDuff.Mode c() {
        y0 y0Var = this.f486e;
        if (y0Var != null) {
            return y0Var.f640b;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0077, code lost:
    
        if (r3 != null) goto L27;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(android.util.AttributeSet r9, int r10) {
        /*
            r8 = this;
            android.view.View r0 = r8.f483a
            android.content.Context r1 = r0.getContext()
            int[] r4 = androidx.navigation.s.H
            androidx.appcompat.widget.a1 r1 = androidx.appcompat.widget.a1.m(r1, r9, r4, r10)
            android.view.View r2 = r8.f483a
            android.content.Context r3 = r2.getContext()
            android.content.res.TypedArray r6 = r1.f428b
            r5 = r9
            r7 = r10
            g0.s.q(r2, r3, r4, r5, r6, r7)
            r9 = 0
            boolean r10 = r1.l(r9)     // Catch: java.lang.Throwable -> L9c
            r2 = -1
            if (r10 == 0) goto L40
            int r10 = r1.i(r9, r2)     // Catch: java.lang.Throwable -> L9c
            r8.c = r10     // Catch: java.lang.Throwable -> L9c
            androidx.appcompat.widget.j r10 = r8.f484b     // Catch: java.lang.Throwable -> L9c
            android.content.Context r3 = r0.getContext()     // Catch: java.lang.Throwable -> L9c
            int r4 = r8.c     // Catch: java.lang.Throwable -> L9c
            monitor-enter(r10)     // Catch: java.lang.Throwable -> L9c
            androidx.appcompat.widget.q0 r5 = r10.f518a     // Catch: java.lang.Throwable -> L3d
            android.content.res.ColorStateList r3 = r5.i(r3, r4)     // Catch: java.lang.Throwable -> L3d
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L9c
            if (r3 == 0) goto L40
            r8.g(r3)     // Catch: java.lang.Throwable -> L9c
            goto L40
        L3d:
            r9 = move-exception
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L9c
            throw r9     // Catch: java.lang.Throwable -> L9c
        L40:
            r10 = 1
            boolean r3 = r1.l(r10)     // Catch: java.lang.Throwable -> L9c
            if (r3 == 0) goto L4e
            android.content.res.ColorStateList r3 = r1.b(r10)     // Catch: java.lang.Throwable -> L9c
            g0.s.s(r0, r3)     // Catch: java.lang.Throwable -> L9c
        L4e:
            r3 = 2
            boolean r4 = r1.l(r3)     // Catch: java.lang.Throwable -> L9c
            if (r4 == 0) goto L98
            int r2 = r1.h(r3, r2)     // Catch: java.lang.Throwable -> L9c
            r3 = 0
            android.graphics.PorterDuff$Mode r2 = androidx.appcompat.widget.i0.d(r2, r3)     // Catch: java.lang.Throwable -> L9c
            int r3 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L9c
            r4 = 21
            if (r3 < r4) goto L8f
            e0.b.p(r0, r2)     // Catch: java.lang.Throwable -> L9c
            if (r3 != r4) goto L98
            android.graphics.drawable.Drawable r2 = r0.getBackground()     // Catch: java.lang.Throwable -> L9c
            android.content.res.ColorStateList r3 = e0.b.d(r0)     // Catch: java.lang.Throwable -> L9c
            if (r3 != 0) goto L79
            android.graphics.PorterDuff$Mode r3 = e0.b.f(r0)     // Catch: java.lang.Throwable -> L9c
            if (r3 == 0) goto L7a
        L79:
            r9 = 1
        L7a:
            if (r2 == 0) goto L98
            if (r9 == 0) goto L98
            boolean r9 = r2.isStateful()     // Catch: java.lang.Throwable -> L9c
            if (r9 == 0) goto L8b
            int[] r9 = r0.getDrawableState()     // Catch: java.lang.Throwable -> L9c
            r2.setState(r9)     // Catch: java.lang.Throwable -> L9c
        L8b:
            r0.setBackground(r2)     // Catch: java.lang.Throwable -> L9c
            goto L98
        L8f:
            boolean r9 = r0 instanceof g0.r     // Catch: java.lang.Throwable -> L9c
            if (r9 == 0) goto L98
            g0.r r0 = (g0.r) r0     // Catch: java.lang.Throwable -> L9c
            r0.setSupportBackgroundTintMode(r2)     // Catch: java.lang.Throwable -> L9c
        L98:
            r1.n()
            return
        L9c:
            r9 = move-exception
            r1.n()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.e.d(android.util.AttributeSet, int):void");
    }

    public final void e() {
        this.c = -1;
        g(null);
        a();
    }

    public final void f(int i4) {
        ColorStateList colorStateList;
        this.c = i4;
        j jVar = this.f484b;
        if (jVar != null) {
            Context context = this.f483a.getContext();
            synchronized (jVar) {
                colorStateList = jVar.f518a.i(context, i4);
            }
        } else {
            colorStateList = null;
        }
        g(colorStateList);
        a();
    }

    public final void g(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f485d == null) {
                this.f485d = new y0();
            }
            y0 y0Var = this.f485d;
            y0Var.f639a = colorStateList;
            y0Var.f641d = true;
        } else {
            this.f485d = null;
        }
        a();
    }

    public final void h(ColorStateList colorStateList) {
        if (this.f486e == null) {
            this.f486e = new y0();
        }
        y0 y0Var = this.f486e;
        y0Var.f639a = colorStateList;
        y0Var.f641d = true;
        a();
    }

    public final void i(PorterDuff.Mode mode) {
        if (this.f486e == null) {
            this.f486e = new y0();
        }
        y0 y0Var = this.f486e;
        y0Var.f640b = mode;
        y0Var.c = true;
        a();
    }
}
