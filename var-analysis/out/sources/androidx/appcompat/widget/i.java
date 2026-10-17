package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.widget.CompoundButton;
import java.lang.reflect.Field;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final CompoundButton f508a;

    /* renamed from: b, reason: collision with root package name */
    public ColorStateList f509b = null;
    public PorterDuff.Mode c = null;

    /* renamed from: d, reason: collision with root package name */
    public boolean f510d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f511e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f512f;

    public i(CompoundButton compoundButton) {
        this.f508a = compoundButton;
    }

    public final void a() {
        Drawable drawable;
        int i4 = Build.VERSION.SDK_INT;
        CompoundButton compoundButton = this.f508a;
        if (i4 >= 23) {
            drawable = compoundButton.getButtonDrawable();
        } else {
            if (!j0.c.f2803b) {
                try {
                    Field declaredField = CompoundButton.class.getDeclaredField("mButtonDrawable");
                    j0.c.f2802a = declaredField;
                    declaredField.setAccessible(true);
                } catch (NoSuchFieldException e4) {
                    Log.i("CompoundButtonCompat", "Failed to retrieve mButtonDrawable field", e4);
                }
                j0.c.f2803b = true;
            }
            Field field = j0.c.f2802a;
            if (field != null) {
                try {
                    drawable = (Drawable) field.get(compoundButton);
                } catch (IllegalAccessException e5) {
                    Log.i("CompoundButtonCompat", "Failed to get button drawable via reflection", e5);
                    j0.c.f2802a = null;
                }
            }
            drawable = null;
        }
        if (drawable != null) {
            if (this.f510d || this.f511e) {
                Drawable mutate = a0.c.j(drawable).mutate();
                if (this.f510d) {
                    a0.c.h(mutate, this.f509b);
                }
                if (this.f511e) {
                    a0.c.i(mutate, this.c);
                }
                if (mutate.isStateful()) {
                    mutate.setState(compoundButton.getDrawableState());
                }
                compoundButton.setButtonDrawable(mutate);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0054 A[Catch: all -> 0x0083, TryCatch #0 {all -> 0x0083, blocks: (B:3:0x0019, B:5:0x0020, B:8:0x0026, B:10:0x0036, B:12:0x003c, B:14:0x0042, B:15:0x004d, B:17:0x0054, B:18:0x005b, B:20:0x0062, B:22:0x0072, B:23:0x0076, B:25:0x007a), top: B:2:0x0019 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0062 A[Catch: all -> 0x0083, TryCatch #0 {all -> 0x0083, blocks: (B:3:0x0019, B:5:0x0020, B:8:0x0026, B:10:0x0036, B:12:0x003c, B:14:0x0042, B:15:0x004d, B:17:0x0054, B:18:0x005b, B:20:0x0062, B:22:0x0072, B:23:0x0076, B:25:0x007a), top: B:2:0x0019 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(android.util.AttributeSet r9, int r10) {
        /*
            r8 = this;
            android.widget.CompoundButton r6 = r8.f508a
            android.content.Context r0 = r6.getContext()
            int[] r2 = androidx.navigation.s.t
            androidx.appcompat.widget.a1 r7 = androidx.appcompat.widget.a1.m(r0, r9, r2, r10)
            android.content.Context r1 = r6.getContext()
            android.content.res.TypedArray r4 = r7.f428b
            r0 = r6
            r3 = r9
            r5 = r10
            g0.s.q(r0, r1, r2, r3, r4, r5)
            r9 = 1
            boolean r10 = r7.l(r9)     // Catch: java.lang.Throwable -> L83
            r0 = 0
            if (r10 == 0) goto L33
            int r10 = r7.i(r9, r0)     // Catch: java.lang.Throwable -> L83
            if (r10 == 0) goto L33
            android.content.Context r1 = r6.getContext()     // Catch: android.content.res.Resources.NotFoundException -> L32 java.lang.Throwable -> L83
            android.graphics.drawable.Drawable r10 = e.a.c(r1, r10)     // Catch: android.content.res.Resources.NotFoundException -> L32 java.lang.Throwable -> L83
            r6.setButtonDrawable(r10)     // Catch: android.content.res.Resources.NotFoundException -> L32 java.lang.Throwable -> L83
            goto L34
        L32:
        L33:
            r9 = 0
        L34:
            if (r9 != 0) goto L4d
            boolean r9 = r7.l(r0)     // Catch: java.lang.Throwable -> L83
            if (r9 == 0) goto L4d
            int r9 = r7.i(r0, r0)     // Catch: java.lang.Throwable -> L83
            if (r9 == 0) goto L4d
            android.content.Context r10 = r6.getContext()     // Catch: java.lang.Throwable -> L83
            android.graphics.drawable.Drawable r9 = e.a.c(r10, r9)     // Catch: java.lang.Throwable -> L83
            r6.setButtonDrawable(r9)     // Catch: java.lang.Throwable -> L83
        L4d:
            r9 = 2
            boolean r10 = r7.l(r9)     // Catch: java.lang.Throwable -> L83
            if (r10 == 0) goto L5b
            android.content.res.ColorStateList r9 = r7.b(r9)     // Catch: java.lang.Throwable -> L83
            j0.c.a(r6, r9)     // Catch: java.lang.Throwable -> L83
        L5b:
            r9 = 3
            boolean r10 = r7.l(r9)     // Catch: java.lang.Throwable -> L83
            if (r10 == 0) goto L7f
            r10 = -1
            int r9 = r7.h(r9, r10)     // Catch: java.lang.Throwable -> L83
            r10 = 0
            android.graphics.PorterDuff$Mode r9 = androidx.appcompat.widget.i0.d(r9, r10)     // Catch: java.lang.Throwable -> L83
            int r10 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L83
            r0 = 21
            if (r10 < r0) goto L76
            h0.b.v(r6, r9)     // Catch: java.lang.Throwable -> L83
            goto L7f
        L76:
            boolean r10 = r6 instanceof j0.i     // Catch: java.lang.Throwable -> L83
            if (r10 == 0) goto L7f
            j0.i r6 = (j0.i) r6     // Catch: java.lang.Throwable -> L83
            r6.setSupportButtonTintMode(r9)     // Catch: java.lang.Throwable -> L83
        L7f:
            r7.n()
            return
        L83:
            r9 = move-exception
            r7.n()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.i.b(android.util.AttributeSet, int):void");
    }
}
