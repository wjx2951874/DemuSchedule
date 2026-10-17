package i;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.widget.a1;
import androidx.appcompat.widget.i0;
import androidx.navigation.s;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class f extends MenuInflater {

    /* renamed from: e, reason: collision with root package name */
    public static final Class<?>[] f2626e;

    /* renamed from: f, reason: collision with root package name */
    public static final Class<?>[] f2627f;

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f2628a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f2629b;
    public final Context c;

    /* renamed from: d, reason: collision with root package name */
    public Object f2630d;

    public static class a implements MenuItem.OnMenuItemClickListener {
        public static final Class<?>[] c = {MenuItem.class};

        /* renamed from: a, reason: collision with root package name */
        public final Object f2631a;

        /* renamed from: b, reason: collision with root package name */
        public final Method f2632b;

        public a(Object obj, String str) {
            this.f2631a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f2632b = cls.getMethod(str, c);
            } catch (Exception e4) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e4);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public final boolean onMenuItemClick(MenuItem menuItem) {
            Method method = this.f2632b;
            try {
                Class<?> returnType = method.getReturnType();
                Class<?> cls = Boolean.TYPE;
                Object obj = this.f2631a;
                if (returnType == cls) {
                    return ((Boolean) method.invoke(obj, menuItem)).booleanValue();
                }
                method.invoke(obj, menuItem);
                return true;
            } catch (Exception e4) {
                throw new RuntimeException(e4);
            }
        }
    }

    public class b {
        public CharSequence A;
        public CharSequence B;

        /* renamed from: a, reason: collision with root package name */
        public final Menu f2633a;

        /* renamed from: h, reason: collision with root package name */
        public boolean f2638h;

        /* renamed from: i, reason: collision with root package name */
        public int f2639i;

        /* renamed from: j, reason: collision with root package name */
        public int f2640j;

        /* renamed from: k, reason: collision with root package name */
        public CharSequence f2641k;

        /* renamed from: l, reason: collision with root package name */
        public CharSequence f2642l;

        /* renamed from: m, reason: collision with root package name */
        public int f2643m;

        /* renamed from: n, reason: collision with root package name */
        public char f2644n;
        public int o;

        /* renamed from: p, reason: collision with root package name */
        public char f2645p;

        /* renamed from: q, reason: collision with root package name */
        public int f2646q;

        /* renamed from: r, reason: collision with root package name */
        public int f2647r;

        /* renamed from: s, reason: collision with root package name */
        public boolean f2648s;
        public boolean t;

        /* renamed from: u, reason: collision with root package name */
        public boolean f2649u;
        public int v;

        /* renamed from: w, reason: collision with root package name */
        public int f2650w;

        /* renamed from: x, reason: collision with root package name */
        public String f2651x;

        /* renamed from: y, reason: collision with root package name */
        public String f2652y;

        /* renamed from: z, reason: collision with root package name */
        public g0.b f2653z;
        public ColorStateList C = null;
        public PorterDuff.Mode D = null;

        /* renamed from: b, reason: collision with root package name */
        public int f2634b = 0;
        public int c = 0;

        /* renamed from: d, reason: collision with root package name */
        public int f2635d = 0;

        /* renamed from: e, reason: collision with root package name */
        public int f2636e = 0;

        /* renamed from: f, reason: collision with root package name */
        public boolean f2637f = true;
        public boolean g = true;

        public b(Menu menu) {
            this.f2633a = menu;
        }

        public final <T> T a(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, f.this.c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception e4) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e4);
                return null;
            }
        }

        public final void b(MenuItem menuItem) {
            boolean z3 = false;
            menuItem.setChecked(this.f2648s).setVisible(this.t).setEnabled(this.f2649u).setCheckable(this.f2647r >= 1).setTitleCondensed(this.f2642l).setIcon(this.f2643m);
            int i4 = this.v;
            if (i4 >= 0) {
                menuItem.setShowAsAction(i4);
            }
            String str = this.f2652y;
            f fVar = f.this;
            if (str != null) {
                if (fVar.c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                if (fVar.f2630d == null) {
                    fVar.f2630d = f.a(fVar.c);
                }
                menuItem.setOnMenuItemClickListener(new a(fVar.f2630d, this.f2652y));
            }
            if (this.f2647r >= 2) {
                if (menuItem instanceof androidx.appcompat.view.menu.h) {
                    androidx.appcompat.view.menu.h hVar = (androidx.appcompat.view.menu.h) menuItem;
                    hVar.f229x = (hVar.f229x & (-5)) | 4;
                } else if (menuItem instanceof j.c) {
                    j.c cVar = (j.c) menuItem;
                    try {
                        Method method = cVar.f2771e;
                        b0.b bVar = cVar.f2770d;
                        if (method == null) {
                            cVar.f2771e = bVar.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                        }
                        cVar.f2771e.invoke(bVar, Boolean.TRUE);
                    } catch (Exception e4) {
                        Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e4);
                    }
                }
            }
            String str2 = this.f2651x;
            if (str2 != null) {
                menuItem.setActionView((View) a(str2, f.f2626e, fVar.f2628a));
                z3 = true;
            }
            int i5 = this.f2650w;
            if (i5 > 0) {
                if (z3) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                } else {
                    menuItem.setActionView(i5);
                }
            }
            g0.b bVar2 = this.f2653z;
            if (bVar2 != null) {
                if (menuItem instanceof b0.b) {
                    ((b0.b) menuItem).a(bVar2);
                } else {
                    Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
                }
            }
            CharSequence charSequence = this.A;
            boolean z4 = menuItem instanceof b0.b;
            if (z4) {
                ((b0.b) menuItem).setContentDescription(charSequence);
            } else if (Build.VERSION.SDK_INT >= 26) {
                menuItem.setContentDescription(charSequence);
            }
            CharSequence charSequence2 = this.B;
            if (z4) {
                ((b0.b) menuItem).setTooltipText(charSequence2);
            } else if (Build.VERSION.SDK_INT >= 26) {
                menuItem.setTooltipText(charSequence2);
            }
            char c = this.f2644n;
            int i6 = this.o;
            if (z4) {
                ((b0.b) menuItem).setAlphabeticShortcut(c, i6);
            } else if (Build.VERSION.SDK_INT >= 26) {
                menuItem.setAlphabeticShortcut(c, i6);
            }
            char c4 = this.f2645p;
            int i7 = this.f2646q;
            if (z4) {
                ((b0.b) menuItem).setNumericShortcut(c4, i7);
            } else if (Build.VERSION.SDK_INT >= 26) {
                menuItem.setNumericShortcut(c4, i7);
            }
            PorterDuff.Mode mode = this.D;
            if (mode != null) {
                if (z4) {
                    ((b0.b) menuItem).setIconTintMode(mode);
                } else if (Build.VERSION.SDK_INT >= 26) {
                    menuItem.setIconTintMode(mode);
                }
            }
            ColorStateList colorStateList = this.C;
            if (colorStateList != null) {
                if (z4) {
                    ((b0.b) menuItem).setIconTintList(colorStateList);
                } else if (Build.VERSION.SDK_INT >= 26) {
                    menuItem.setIconTintList(colorStateList);
                }
            }
        }
    }

    static {
        Class<?>[] clsArr = {Context.class};
        f2626e = clsArr;
        f2627f = clsArr;
    }

    public f(Context context) {
        super(context);
        this.c = context;
        Object[] objArr = {context};
        this.f2628a = objArr;
        this.f2629b = objArr;
    }

    public static Object a(Context context) {
        return (!(context instanceof Activity) && (context instanceof ContextWrapper)) ? a(((ContextWrapper) context).getBaseContext()) : context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Menu menu) {
        int i4;
        g0.b bVar;
        ColorStateList colorStateList;
        b bVar2 = new b(menu);
        int eventType = xmlResourceParser.getEventType();
        while (true) {
            i4 = 2;
            if (eventType == 2) {
                String name = xmlResourceParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
                eventType = xmlResourceParser.next();
            } else {
                eventType = xmlResourceParser.next();
                if (eventType == 1) {
                    break;
                }
            }
        }
        boolean z3 = false;
        boolean z4 = false;
        String str = null;
        while (!z3) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            Menu menu2 = bVar2.f2633a;
            if (eventType != i4) {
                if (eventType == 3) {
                    String name2 = xmlResourceParser.getName();
                    if (z4 && name2.equals(str)) {
                        z4 = false;
                        str = null;
                    } else if (name2.equals("group")) {
                        bVar2.f2634b = 0;
                        bVar2.c = 0;
                        bVar2.f2635d = 0;
                        bVar2.f2636e = 0;
                        bVar2.f2637f = true;
                        bVar2.g = true;
                    } else if (name2.equals("item")) {
                        if (!bVar2.f2638h) {
                            g0.b bVar3 = bVar2.f2653z;
                            if (bVar3 == null || !bVar3.a()) {
                                bVar2.f2638h = true;
                                bVar2.b(menu2.add(bVar2.f2634b, bVar2.f2639i, bVar2.f2640j, bVar2.f2641k));
                            } else {
                                bVar2.f2638h = true;
                                bVar2.b(menu2.addSubMenu(bVar2.f2634b, bVar2.f2639i, bVar2.f2640j, bVar2.f2641k).getItem());
                            }
                        }
                    } else if (name2.equals("menu")) {
                        z3 = true;
                    }
                }
            } else if (!z4) {
                String name3 = xmlResourceParser.getName();
                boolean equals = name3.equals("group");
                f fVar = f.this;
                if (equals) {
                    TypedArray obtainStyledAttributes = fVar.c.obtainStyledAttributes(attributeSet, s.f1228w);
                    bVar2.f2634b = obtainStyledAttributes.getResourceId(1, 0);
                    bVar2.c = obtainStyledAttributes.getInt(3, 0);
                    bVar2.f2635d = obtainStyledAttributes.getInt(4, 0);
                    bVar2.f2636e = obtainStyledAttributes.getInt(5, 0);
                    bVar2.f2637f = obtainStyledAttributes.getBoolean(2, true);
                    bVar2.g = obtainStyledAttributes.getBoolean(0, true);
                    obtainStyledAttributes.recycle();
                } else if (name3.equals("item")) {
                    Context context = fVar.c;
                    a1 a1Var = new a1(context, context.obtainStyledAttributes(attributeSet, s.f1230x));
                    bVar2.f2639i = a1Var.i(2, 0);
                    bVar2.f2640j = (a1Var.h(5, bVar2.c) & (-65536)) | (a1Var.h(6, bVar2.f2635d) & 65535);
                    bVar2.f2641k = a1Var.k(7);
                    bVar2.f2642l = a1Var.k(8);
                    bVar2.f2643m = a1Var.i(0, 0);
                    String j4 = a1Var.j(9);
                    bVar2.f2644n = j4 == null ? (char) 0 : j4.charAt(0);
                    bVar2.o = a1Var.h(16, 4096);
                    String j5 = a1Var.j(10);
                    bVar2.f2645p = j5 == null ? (char) 0 : j5.charAt(0);
                    bVar2.f2646q = a1Var.h(20, 4096);
                    bVar2.f2647r = a1Var.l(11) ? a1Var.a(11, false) : bVar2.f2636e;
                    bVar2.f2648s = a1Var.a(3, false);
                    bVar2.t = a1Var.a(4, bVar2.f2637f);
                    bVar2.f2649u = a1Var.a(1, bVar2.g);
                    bVar2.v = a1Var.h(21, -1);
                    bVar2.f2652y = a1Var.j(12);
                    bVar2.f2650w = a1Var.i(13, 0);
                    bVar2.f2651x = a1Var.j(15);
                    String j6 = a1Var.j(14);
                    boolean z5 = j6 != null;
                    if (z5 && bVar2.f2650w == 0 && bVar2.f2651x == null) {
                        bVar = (g0.b) bVar2.a(j6, f2627f, fVar.f2629b);
                    } else {
                        if (z5) {
                            Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                        }
                        bVar = null;
                    }
                    bVar2.f2653z = bVar;
                    bVar2.A = a1Var.k(17);
                    bVar2.B = a1Var.k(22);
                    if (a1Var.l(19)) {
                        bVar2.D = i0.d(a1Var.h(19, -1), bVar2.D);
                        colorStateList = null;
                    } else {
                        colorStateList = null;
                        bVar2.D = null;
                    }
                    if (a1Var.l(18)) {
                        bVar2.C = a1Var.b(18);
                    } else {
                        bVar2.C = colorStateList;
                    }
                    a1Var.n();
                    bVar2.f2638h = false;
                } else if (name3.equals("menu")) {
                    bVar2.f2638h = true;
                    SubMenu addSubMenu = menu2.addSubMenu(bVar2.f2634b, bVar2.f2639i, bVar2.f2640j, bVar2.f2641k);
                    bVar2.b(addSubMenu.getItem());
                    b(xmlResourceParser, attributeSet, addSubMenu);
                } else {
                    str = name3;
                    z4 = true;
                }
            }
            eventType = xmlResourceParser.next();
            i4 = 2;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i4, Menu menu) {
        if (!(menu instanceof b0.a)) {
            super.inflate(i4, menu);
            return;
        }
        XmlResourceParser xmlResourceParser = null;
        try {
            try {
                try {
                    xmlResourceParser = this.c.getResources().getLayout(i4);
                    b(xmlResourceParser, Xml.asAttributeSet(xmlResourceParser), menu);
                    xmlResourceParser.close();
                } catch (XmlPullParserException e4) {
                    throw new InflateException("Error inflating menu XML", e4);
                }
            } catch (IOException e5) {
                throw new InflateException("Error inflating menu XML", e5);
            }
        } catch (Throwable th) {
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
            throw th;
        }
    }
}
