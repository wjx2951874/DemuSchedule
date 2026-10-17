package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import androidx.appcompat.widget.j;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class q0 {

    /* renamed from: i, reason: collision with root package name */
    public static q0 f581i;

    /* renamed from: a, reason: collision with root package name */
    public WeakHashMap<Context, n.i<ColorStateList>> f583a;

    /* renamed from: b, reason: collision with root package name */
    public n.h<String, e> f584b;
    public n.i<String> c;

    /* renamed from: d, reason: collision with root package name */
    public final WeakHashMap<Context, n.e<WeakReference<Drawable.ConstantState>>> f585d = new WeakHashMap<>(0);

    /* renamed from: e, reason: collision with root package name */
    public TypedValue f586e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f587f;
    public f g;

    /* renamed from: h, reason: collision with root package name */
    public static final PorterDuff.Mode f580h = PorterDuff.Mode.SRC_IN;

    /* renamed from: j, reason: collision with root package name */
    public static final c f582j = new c();

    public static class a implements e {
        @Override // androidx.appcompat.widget.q0.e
        public final Drawable a(Context context, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return f.a.g(context, theme, context.getResources(), attributeSet, xmlResourceParser);
            } catch (Exception e4) {
                Log.e("AsldcInflateDelegate", "Exception while inflating <animated-selector>", e4);
                return null;
            }
        }
    }

    public static class b implements e {
        @Override // androidx.appcompat.widget.q0.e
        public final Drawable a(Context context, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                Resources resources = context.getResources();
                v0.c cVar = new v0.c(context);
                cVar.inflate(resources, xmlResourceParser, attributeSet, theme);
                return cVar;
            } catch (Exception e4) {
                Log.e("AvdcInflateDelegate", "Exception while inflating <animated-vector>", e4);
                return null;
            }
        }
    }

    public static class c extends n.f<Integer, PorterDuffColorFilter> {
        public c() {
            super(6);
        }
    }

    public static class d implements e {
        @Override // androidx.appcompat.widget.q0.e
        public final Drawable a(Context context, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) {
            String classAttribute = attributeSet.getClassAttribute();
            if (classAttribute == null) {
                return null;
            }
            try {
                Drawable drawable = (Drawable) d.class.getClassLoader().loadClass(classAttribute).asSubclass(Drawable.class).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                if (Build.VERSION.SDK_INT >= 21) {
                    drawable.inflate(context.getResources(), xmlResourceParser, attributeSet, theme);
                } else {
                    drawable.inflate(context.getResources(), xmlResourceParser, attributeSet);
                }
                return drawable;
            } catch (Exception e4) {
                Log.e("DrawableDelegate", "Exception while inflating <drawable>", e4);
                return null;
            }
        }
    }

    public interface e {
        Drawable a(Context context, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme);
    }

    public interface f {
    }

    public static class g implements e {
        @Override // androidx.appcompat.widget.q0.e
        public final Drawable a(Context context, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                Resources resources = context.getResources();
                v0.i iVar = new v0.i();
                iVar.inflate(resources, xmlResourceParser, attributeSet, theme);
                return iVar;
            } catch (Exception e4) {
                Log.e("VdcInflateDelegate", "Exception while inflating <vector>", e4);
                return null;
            }
        }
    }

    public static synchronized q0 d() {
        q0 q0Var;
        synchronized (q0.class) {
            if (f581i == null) {
                q0 q0Var2 = new q0();
                f581i = q0Var2;
                j(q0Var2);
            }
            q0Var = f581i;
        }
        return q0Var;
    }

    public static synchronized PorterDuffColorFilter h(int i4, PorterDuff.Mode mode) {
        PorterDuffColorFilter a4;
        synchronized (q0.class) {
            c cVar = f582j;
            cVar.getClass();
            int i5 = (i4 + 31) * 31;
            a4 = cVar.a(Integer.valueOf(mode.hashCode() + i5));
            if (a4 == null) {
                a4 = new PorterDuffColorFilter(i4, mode);
                cVar.b(Integer.valueOf(mode.hashCode() + i5), a4);
            }
        }
        return a4;
    }

    public static void j(q0 q0Var) {
        if (Build.VERSION.SDK_INT < 24) {
            q0Var.a("vector", new g());
            q0Var.a("animated-vector", new b());
            q0Var.a("animated-selector", new a());
            q0Var.a("drawable", new d());
        }
    }

    public final void a(String str, e eVar) {
        if (this.f584b == null) {
            this.f584b = new n.h<>();
        }
        this.f584b.put(str, eVar);
    }

    public final synchronized void b(Context context, long j4, Drawable drawable) {
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState != null) {
            n.e<WeakReference<Drawable.ConstantState>> eVar = this.f585d.get(context);
            if (eVar == null) {
                eVar = new n.e<>();
                this.f585d.put(context, eVar);
            }
            eVar.f(j4, new WeakReference<>(constantState));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.drawable.Drawable c(android.content.Context r12, int r13) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.q0.c(android.content.Context, int):android.graphics.drawable.Drawable");
    }

    public final synchronized Drawable e(Context context, long j4) {
        n.e<WeakReference<Drawable.ConstantState>> eVar = this.f585d.get(context);
        if (eVar == null) {
            return null;
        }
        WeakReference weakReference = (WeakReference) eVar.e(j4, null);
        if (weakReference != null) {
            Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            int i4 = androidx.navigation.s.i(eVar.f3052d, eVar.f3054f, j4);
            if (i4 >= 0) {
                Object[] objArr = eVar.f3053e;
                Object obj = objArr[i4];
                Object obj2 = n.e.g;
                if (obj != obj2) {
                    objArr[i4] = obj2;
                    eVar.c = true;
                }
            }
        }
        return null;
    }

    public final synchronized Drawable f(Context context, int i4) {
        return g(context, i4, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x002b, code lost:
    
        if (((r0 instanceof v0.i) || "android.graphics.drawable.VectorDrawable".equals(r0.getClass().getName())) == false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x011b, code lost:
    
        a0.c.i(r13, r3);
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ea A[Catch: all -> 0x00cc, TryCatch #1 {all -> 0x00cc, blocks: (B:3:0x0001, B:6:0x002d, B:8:0x0032, B:10:0x0038, B:12:0x003e, B:15:0x004c, B:18:0x005d, B:20:0x0061, B:21:0x0068, B:25:0x00ea, B:27:0x00f0, B:29:0x00f6, B:31:0x00fc, B:33:0x0102, B:34:0x0106, B:38:0x011b, B:43:0x0117, B:44:0x0121, B:48:0x0138, B:59:0x016e, B:60:0x0198, B:65:0x01a5, B:69:0x0082, B:71:0x0086, B:74:0x0092, B:75:0x009a, B:81:0x00a6, B:83:0x00b9, B:85:0x00c3, B:86:0x00cf, B:87:0x00d6, B:90:0x00d8, B:92:0x00e1, B:93:0x0056, B:95:0x0008, B:97:0x0013, B:99:0x0017, B:105:0x01aa, B:106:0x01b3), top: B:2:0x0001, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00f0 A[Catch: all -> 0x00cc, TryCatch #1 {all -> 0x00cc, blocks: (B:3:0x0001, B:6:0x002d, B:8:0x0032, B:10:0x0038, B:12:0x003e, B:15:0x004c, B:18:0x005d, B:20:0x0061, B:21:0x0068, B:25:0x00ea, B:27:0x00f0, B:29:0x00f6, B:31:0x00fc, B:33:0x0102, B:34:0x0106, B:38:0x011b, B:43:0x0117, B:44:0x0121, B:48:0x0138, B:59:0x016e, B:60:0x0198, B:65:0x01a5, B:69:0x0082, B:71:0x0086, B:74:0x0092, B:75:0x009a, B:81:0x00a6, B:83:0x00b9, B:85:0x00c3, B:86:0x00cf, B:87:0x00d6, B:90:0x00d8, B:92:0x00e1, B:93:0x0056, B:95:0x0008, B:97:0x0013, B:99:0x0017, B:105:0x01aa, B:106:0x01b3), top: B:2:0x0001, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f6 A[Catch: all -> 0x00cc, TryCatch #1 {all -> 0x00cc, blocks: (B:3:0x0001, B:6:0x002d, B:8:0x0032, B:10:0x0038, B:12:0x003e, B:15:0x004c, B:18:0x005d, B:20:0x0061, B:21:0x0068, B:25:0x00ea, B:27:0x00f0, B:29:0x00f6, B:31:0x00fc, B:33:0x0102, B:34:0x0106, B:38:0x011b, B:43:0x0117, B:44:0x0121, B:48:0x0138, B:59:0x016e, B:60:0x0198, B:65:0x01a5, B:69:0x0082, B:71:0x0086, B:74:0x0092, B:75:0x009a, B:81:0x00a6, B:83:0x00b9, B:85:0x00c3, B:86:0x00cf, B:87:0x00d6, B:90:0x00d8, B:92:0x00e1, B:93:0x0056, B:95:0x0008, B:97:0x0013, B:99:0x0017, B:105:0x01aa, B:106:0x01b3), top: B:2:0x0001, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01a5 A[Catch: all -> 0x00cc, TRY_LEAVE, TryCatch #1 {all -> 0x00cc, blocks: (B:3:0x0001, B:6:0x002d, B:8:0x0032, B:10:0x0038, B:12:0x003e, B:15:0x004c, B:18:0x005d, B:20:0x0061, B:21:0x0068, B:25:0x00ea, B:27:0x00f0, B:29:0x00f6, B:31:0x00fc, B:33:0x0102, B:34:0x0106, B:38:0x011b, B:43:0x0117, B:44:0x0121, B:48:0x0138, B:59:0x016e, B:60:0x0198, B:65:0x01a5, B:69:0x0082, B:71:0x0086, B:74:0x0092, B:75:0x009a, B:81:0x00a6, B:83:0x00b9, B:85:0x00c3, B:86:0x00cf, B:87:0x00d6, B:90:0x00d8, B:92:0x00e1, B:93:0x0056, B:95:0x0008, B:97:0x0013, B:99:0x0017, B:105:0x01aa, B:106:0x01b3), top: B:2:0x0001, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized android.graphics.drawable.Drawable g(android.content.Context r13, int r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.q0.g(android.content.Context, int, boolean):android.graphics.drawable.Drawable");
    }

    public final synchronized ColorStateList i(Context context, int i4) {
        ColorStateList colorStateList;
        n.i<ColorStateList> iVar;
        try {
            WeakHashMap<Context, n.i<ColorStateList>> weakHashMap = this.f583a;
            ColorStateList colorStateList2 = null;
            colorStateList = (weakHashMap == null || (iVar = weakHashMap.get(context)) == null) ? null : (ColorStateList) iVar.d(i4, null);
            if (colorStateList == null) {
                f fVar = this.g;
                if (fVar != null) {
                    colorStateList2 = ((j.a) fVar).c(context, i4);
                }
                if (colorStateList2 != null) {
                    if (this.f583a == null) {
                        this.f583a = new WeakHashMap<>();
                    }
                    n.i<ColorStateList> iVar2 = this.f583a.get(context);
                    if (iVar2 == null) {
                        iVar2 = new n.i<>();
                        this.f583a.put(context, iVar2);
                    }
                    iVar2.a(i4, colorStateList2);
                }
                colorStateList = colorStateList2;
            }
        } catch (Throwable th) {
            throw th;
        }
        return colorStateList;
    }

    public final synchronized void k(Context context) {
        n.e<WeakReference<Drawable.ConstantState>> eVar = this.f585d.get(context);
        if (eVar != null) {
            eVar.b();
        }
    }

    public final synchronized void l(j.a aVar) {
        this.g = aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006e A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m(android.content.Context r7, int r8, android.graphics.drawable.Drawable r9) {
        /*
            r6 = this;
            androidx.appcompat.widget.q0$f r0 = r6.g
            r1 = 0
            if (r0 == 0) goto L6f
            androidx.appcompat.widget.j$a r0 = (androidx.appcompat.widget.j.a) r0
            android.graphics.PorterDuff$Mode r2 = androidx.appcompat.widget.j.f517b
            int[] r3 = r0.f519a
            boolean r3 = androidx.appcompat.widget.j.a.a(r3, r8)
            r4 = 1
            r5 = -1
            if (r3 == 0) goto L17
            r8 = 2130903228(0x7f0300bc, float:1.7413268E38)
            goto L46
        L17:
            int[] r3 = r0.c
            boolean r3 = androidx.appcompat.widget.j.a.a(r3, r8)
            if (r3 == 0) goto L23
            r8 = 2130903226(0x7f0300ba, float:1.7413264E38)
            goto L46
        L23:
            int[] r0 = r0.f521d
            boolean r0 = androidx.appcompat.widget.j.a.a(r0, r8)
            if (r0 == 0) goto L2e
            android.graphics.PorterDuff$Mode r2 = android.graphics.PorterDuff.Mode.MULTIPLY
            goto L43
        L2e:
            r0 = 2131165228(0x7f07002c, float:1.7944667E38)
            if (r8 != r0) goto L3e
            r8 = 1109603123(0x42233333, float:40.8)
            int r8 = java.lang.Math.round(r8)
            r0 = 16842800(0x1010030, float:2.3693693E-38)
            goto L48
        L3e:
            r0 = 2131165210(0x7f07001a, float:1.794463E38)
            if (r8 != r0) goto L4a
        L43:
            r8 = 16842801(0x1010031, float:2.3693695E-38)
        L46:
            r0 = r8
            r8 = -1
        L48:
            r3 = 1
            goto L4d
        L4a:
            r8 = -1
            r0 = 0
            r3 = 0
        L4d:
            if (r3 == 0) goto L6b
            boolean r3 = androidx.appcompat.widget.i0.a(r9)
            if (r3 == 0) goto L59
            android.graphics.drawable.Drawable r9 = r9.mutate()
        L59:
            int r7 = androidx.appcompat.widget.v0.c(r7, r0)
            android.graphics.PorterDuffColorFilter r7 = androidx.appcompat.widget.j.c(r7, r2)
            r9.setColorFilter(r7)
            if (r8 == r5) goto L69
            r9.setAlpha(r8)
        L69:
            r7 = 1
            goto L6c
        L6b:
            r7 = 0
        L6c:
            if (r7 == 0) goto L6f
            r1 = 1
        L6f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.q0.m(android.content.Context, int, android.graphics.drawable.Drawable):boolean");
    }
}
