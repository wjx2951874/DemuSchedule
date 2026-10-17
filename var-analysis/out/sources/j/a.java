package j;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a implements b0.b {

    /* renamed from: a, reason: collision with root package name */
    public CharSequence f2755a;

    /* renamed from: b, reason: collision with root package name */
    public CharSequence f2756b;
    public Intent c;

    /* renamed from: d, reason: collision with root package name */
    public char f2757d;

    /* renamed from: f, reason: collision with root package name */
    public char f2759f;

    /* renamed from: h, reason: collision with root package name */
    public Drawable f2760h;

    /* renamed from: i, reason: collision with root package name */
    public final Context f2761i;

    /* renamed from: j, reason: collision with root package name */
    public CharSequence f2762j;

    /* renamed from: k, reason: collision with root package name */
    public CharSequence f2763k;

    /* renamed from: e, reason: collision with root package name */
    public int f2758e = 4096;
    public int g = 4096;

    /* renamed from: l, reason: collision with root package name */
    public ColorStateList f2764l = null;

    /* renamed from: m, reason: collision with root package name */
    public PorterDuff.Mode f2765m = null;

    /* renamed from: n, reason: collision with root package name */
    public boolean f2766n = false;
    public boolean o = false;

    /* renamed from: p, reason: collision with root package name */
    public int f2767p = 16;

    public a(Context context, CharSequence charSequence) {
        this.f2761i = context;
        this.f2755a = charSequence;
    }

    @Override // b0.b
    public final b0.b a(g0.b bVar) {
        throw new UnsupportedOperationException();
    }

    @Override // b0.b
    public final g0.b b() {
        return null;
    }

    public final void c() {
        Drawable drawable = this.f2760h;
        if (drawable != null) {
            if (this.f2766n || this.o) {
                Drawable j4 = a0.c.j(drawable);
                this.f2760h = j4;
                Drawable mutate = j4.mutate();
                this.f2760h = mutate;
                if (this.f2766n) {
                    a0.c.h(mutate, this.f2764l);
                }
                if (this.o) {
                    a0.c.i(this.f2760h, this.f2765m);
                }
            }
        }
    }

    @Override // b0.b, android.view.MenuItem
    public final boolean collapseActionView() {
        return false;
    }

    @Override // b0.b, android.view.MenuItem
    public final boolean expandActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // b0.b, android.view.MenuItem
    public final View getActionView() {
        return null;
    }

    @Override // b0.b, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.g;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f2759f;
    }

    @Override // b0.b, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f2762j;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        return this.f2760h;
    }

    @Override // b0.b, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f2764l;
    }

    @Override // b0.b, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f2765m;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.c;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return R.id.home;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // b0.b, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f2758e;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f2757d;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f2755a;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f2756b;
        return charSequence != null ? charSequence : this.f2755a;
    }

    @Override // b0.b, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f2763k;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return false;
    }

    @Override // b0.b, android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f2767p & 1) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f2767p & 2) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f2767p & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        return (this.f2767p & 8) == 0;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // b0.b, android.view.MenuItem
    public final MenuItem setActionView(int i4) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c) {
        this.f2759f = Character.toLowerCase(c);
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c, int i4) {
        this.f2759f = Character.toLowerCase(c);
        this.g = KeyEvent.normalizeMetaState(i4);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z3) {
        this.f2767p = (z3 ? 1 : 0) | (this.f2767p & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z3) {
        this.f2767p = (z3 ? 2 : 0) | (this.f2767p & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setContentDescription(CharSequence charSequence) {
        this.f2762j = charSequence;
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public final b0.b setContentDescription(CharSequence charSequence) {
        this.f2762j = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z3) {
        this.f2767p = (z3 ? 16 : 0) | (this.f2767p & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i4) {
        this.f2760h = x.a.b(this.f2761i, i4);
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f2760h = drawable;
        c();
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f2764l = colorStateList;
        this.f2766n = true;
        c();
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f2765m = mode;
        this.o = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.c = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c) {
        this.f2757d = c;
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c, int i4) {
        this.f2757d = c;
        this.f2758e = KeyEvent.normalizeMetaState(i4);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c, char c4) {
        this.f2757d = c;
        this.f2759f = Character.toLowerCase(c4);
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public final MenuItem setShortcut(char c, char c4, int i4, int i5) {
        this.f2757d = c;
        this.f2758e = KeyEvent.normalizeMetaState(i4);
        this.f2759f = Character.toLowerCase(c4);
        this.g = KeyEvent.normalizeMetaState(i5);
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public final void setShowAsAction(int i4) {
    }

    @Override // b0.b, android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i4) {
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i4) {
        this.f2755a = this.f2761i.getResources().getString(i4);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f2755a = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f2756b = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTooltipText(CharSequence charSequence) {
        this.f2763k = charSequence;
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public final b0.b setTooltipText(CharSequence charSequence) {
        this.f2763k = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z3) {
        this.f2767p = (this.f2767p & 8) | (z3 ? 0 : 8);
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public final MenuItem setActionView(View view) {
        throw new UnsupportedOperationException();
    }
}
