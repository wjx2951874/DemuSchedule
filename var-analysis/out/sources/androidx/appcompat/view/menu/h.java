package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import g0.b;
import java.util.ArrayList;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class h implements b0.b {
    public g0.b A;
    public MenuItem.OnActionExpandListener B;

    /* renamed from: a, reason: collision with root package name */
    public final int f211a;

    /* renamed from: b, reason: collision with root package name */
    public final int f212b;
    public final int c;

    /* renamed from: d, reason: collision with root package name */
    public final int f213d;

    /* renamed from: e, reason: collision with root package name */
    public CharSequence f214e;

    /* renamed from: f, reason: collision with root package name */
    public CharSequence f215f;
    public Intent g;

    /* renamed from: h, reason: collision with root package name */
    public char f216h;

    /* renamed from: j, reason: collision with root package name */
    public char f218j;

    /* renamed from: l, reason: collision with root package name */
    public Drawable f220l;

    /* renamed from: n, reason: collision with root package name */
    public final f f222n;
    public m o;

    /* renamed from: p, reason: collision with root package name */
    public MenuItem.OnMenuItemClickListener f223p;

    /* renamed from: q, reason: collision with root package name */
    public CharSequence f224q;

    /* renamed from: r, reason: collision with root package name */
    public CharSequence f225r;

    /* renamed from: y, reason: collision with root package name */
    public int f230y;

    /* renamed from: z, reason: collision with root package name */
    public View f231z;

    /* renamed from: i, reason: collision with root package name */
    public int f217i = 4096;

    /* renamed from: k, reason: collision with root package name */
    public int f219k = 4096;

    /* renamed from: m, reason: collision with root package name */
    public int f221m = 0;

    /* renamed from: s, reason: collision with root package name */
    public ColorStateList f226s = null;
    public PorterDuff.Mode t = null;

    /* renamed from: u, reason: collision with root package name */
    public boolean f227u = false;
    public boolean v = false;

    /* renamed from: w, reason: collision with root package name */
    public boolean f228w = false;

    /* renamed from: x, reason: collision with root package name */
    public int f229x = 16;
    public boolean C = false;

    public class a implements b.a {
        public a() {
        }
    }

    public h(f fVar, int i4, int i5, int i6, int i7, CharSequence charSequence, int i8) {
        this.f222n = fVar;
        this.f211a = i5;
        this.f212b = i4;
        this.c = i6;
        this.f213d = i7;
        this.f214e = charSequence;
        this.f230y = i8;
    }

    public static void c(StringBuilder sb, int i4, int i5, String str) {
        if ((i4 & i5) == i5) {
            sb.append(str);
        }
    }

    @Override // b0.b
    public final b0.b a(g0.b bVar) {
        g0.b bVar2 = this.A;
        if (bVar2 != null) {
            bVar2.f2477a = null;
        }
        this.f231z = null;
        this.A = bVar;
        this.f222n.p(true);
        g0.b bVar3 = this.A;
        if (bVar3 != null) {
            bVar3.h(new a());
        }
        return this;
    }

    @Override // b0.b
    public final g0.b b() {
        return this.A;
    }

    @Override // b0.b, android.view.MenuItem
    public final boolean collapseActionView() {
        if ((this.f230y & 8) == 0) {
            return false;
        }
        if (this.f231z == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f222n.d(this);
        }
        return false;
    }

    public final Drawable d(Drawable drawable) {
        if (drawable != null && this.f228w && (this.f227u || this.v)) {
            drawable = a0.c.j(drawable).mutate();
            if (this.f227u) {
                a0.c.h(drawable, this.f226s);
            }
            if (this.v) {
                a0.c.i(drawable, this.t);
            }
            this.f228w = false;
        }
        return drawable;
    }

    public final boolean e() {
        g0.b bVar;
        if ((this.f230y & 8) == 0) {
            return false;
        }
        if (this.f231z == null && (bVar = this.A) != null) {
            this.f231z = bVar.d(this);
        }
        return this.f231z != null;
    }

    @Override // b0.b, android.view.MenuItem
    public final boolean expandActionView() {
        if (!e()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f222n.f(this);
        }
        return false;
    }

    public final void f(boolean z3) {
        this.f229x = z3 ? this.f229x | 32 : this.f229x & (-33);
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // b0.b, android.view.MenuItem
    public final View getActionView() {
        View view = this.f231z;
        if (view != null) {
            return view;
        }
        g0.b bVar = this.A;
        if (bVar == null) {
            return null;
        }
        View d4 = bVar.d(this);
        this.f231z = d4;
        return d4;
    }

    @Override // b0.b, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f219k;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f218j;
    }

    @Override // b0.b, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f224q;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.f212b;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        Drawable drawable = this.f220l;
        if (drawable != null) {
            return d(drawable);
        }
        int i4 = this.f221m;
        if (i4 == 0) {
            return null;
        }
        Drawable c = e.a.c(this.f222n.f190a, i4);
        this.f221m = 0;
        this.f220l = c;
        return d(c);
    }

    @Override // b0.b, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f226s;
    }

    @Override // b0.b, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.t;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.g;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public final int getItemId() {
        return this.f211a;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // b0.b, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f217i;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f216h;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.c;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.o;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public final CharSequence getTitle() {
        return this.f214e;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f215f;
        return charSequence != null ? charSequence : this.f214e;
    }

    @Override // b0.b, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f225r;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return this.o != null;
    }

    @Override // b0.b, android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.C;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f229x & 1) == 1;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f229x & 2) == 2;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f229x & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        g0.b bVar = this.A;
        return (bVar == null || !bVar.g()) ? (this.f229x & 8) == 0 : (this.f229x & 8) == 0 && this.A.b();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // b0.b, android.view.MenuItem
    public final MenuItem setActionView(int i4) {
        int i5;
        f fVar = this.f222n;
        Context context = fVar.f190a;
        View inflate = LayoutInflater.from(context).inflate(i4, (ViewGroup) new LinearLayout(context), false);
        this.f231z = inflate;
        this.A = null;
        if (inflate != null && inflate.getId() == -1 && (i5 = this.f211a) > 0) {
            inflate.setId(i5);
        }
        fVar.f198k = true;
        fVar.p(true);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c) {
        if (this.f218j == c) {
            return this;
        }
        this.f218j = Character.toLowerCase(c);
        this.f222n.p(false);
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c, int i4) {
        if (this.f218j == c && this.f219k == i4) {
            return this;
        }
        this.f218j = Character.toLowerCase(c);
        this.f219k = KeyEvent.normalizeMetaState(i4);
        this.f222n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z3) {
        int i4 = this.f229x;
        int i5 = (z3 ? 1 : 0) | (i4 & (-2));
        this.f229x = i5;
        if (i4 != i5) {
            this.f222n.p(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z3) {
        int i4 = this.f229x;
        int i5 = i4 & 4;
        f fVar = this.f222n;
        if (i5 != 0) {
            fVar.getClass();
            ArrayList<h> arrayList = fVar.f194f;
            int size = arrayList.size();
            fVar.w();
            for (int i6 = 0; i6 < size; i6++) {
                h hVar = arrayList.get(i6);
                if (hVar.f212b == this.f212b) {
                    if (((hVar.f229x & 4) != 0) && hVar.isCheckable()) {
                        boolean z4 = hVar == this;
                        int i7 = hVar.f229x;
                        int i8 = (z4 ? 2 : 0) | (i7 & (-3));
                        hVar.f229x = i8;
                        if (i7 != i8) {
                            hVar.f222n.p(false);
                        }
                    }
                }
            }
            fVar.v();
        } else {
            int i9 = (z3 ? 2 : 0) | (i4 & (-3));
            this.f229x = i9;
            if (i4 != i9) {
                fVar.p(false);
            }
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        setContentDescription(charSequence);
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public final b0.b setContentDescription(CharSequence charSequence) {
        this.f224q = charSequence;
        this.f222n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z3) {
        this.f229x = z3 ? this.f229x | 16 : this.f229x & (-17);
        this.f222n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i4) {
        this.f220l = null;
        this.f221m = i4;
        this.f228w = true;
        this.f222n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f221m = 0;
        this.f220l = drawable;
        this.f228w = true;
        this.f222n.p(false);
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f226s = colorStateList;
        this.f227u = true;
        this.f228w = true;
        this.f222n.p(false);
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.t = mode;
        this.v = true;
        this.f228w = true;
        this.f222n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c) {
        if (this.f216h == c) {
            return this;
        }
        this.f216h = c;
        this.f222n.p(false);
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c, int i4) {
        if (this.f216h == c && this.f217i == i4) {
            return this;
        }
        this.f216h = c;
        this.f217i = KeyEvent.normalizeMetaState(i4);
        this.f222n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.B = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f223p = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c, char c4) {
        this.f216h = c;
        this.f218j = Character.toLowerCase(c4);
        this.f222n.p(false);
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public final MenuItem setShortcut(char c, char c4, int i4, int i5) {
        this.f216h = c;
        this.f217i = KeyEvent.normalizeMetaState(i4);
        this.f218j = Character.toLowerCase(c4);
        this.f219k = KeyEvent.normalizeMetaState(i5);
        this.f222n.p(false);
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public final void setShowAsAction(int i4) {
        int i5 = i4 & 3;
        if (i5 != 0 && i5 != 1 && i5 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f230y = i4;
        f fVar = this.f222n;
        fVar.f198k = true;
        fVar.p(true);
    }

    @Override // b0.b, android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i4) {
        setShowAsAction(i4);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i4) {
        setTitle(this.f222n.f190a.getString(i4));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f214e = charSequence;
        this.f222n.p(false);
        m mVar = this.o;
        if (mVar != null) {
            mVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f215f = charSequence;
        this.f222n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        setTooltipText(charSequence);
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public final b0.b setTooltipText(CharSequence charSequence) {
        this.f225r = charSequence;
        this.f222n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z3) {
        int i4 = this.f229x;
        int i5 = (z3 ? 0 : 8) | (i4 & (-9));
        this.f229x = i5;
        if (i4 != i5) {
            f fVar = this.f222n;
            fVar.f195h = true;
            fVar.p(true);
        }
        return this;
    }

    public final String toString() {
        CharSequence charSequence = this.f214e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // b0.b, android.view.MenuItem
    public final MenuItem setActionView(View view) {
        int i4;
        this.f231z = view;
        this.A = null;
        if (view != null && view.getId() == -1 && (i4 = this.f211a) > 0) {
            view.setId(i4);
        }
        f fVar = this.f222n;
        fVar.f198k = true;
        fVar.p(true);
        return this;
    }
}
