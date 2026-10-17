package j;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import n.h;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class e extends b implements Menu {

    /* renamed from: d, reason: collision with root package name */
    public final b0.a f2778d;

    public e(Context context, b0.a aVar) {
        super(context);
        if (aVar == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.f2778d = aVar;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i4) {
        return c(this.f2778d.add(i4));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i4, int i5, int i6, int i7) {
        return c(this.f2778d.add(i4, i5, i6, i7));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i4, int i5, int i6, CharSequence charSequence) {
        return c(this.f2778d.add(i4, i5, i6, charSequence));
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return c(this.f2778d.add(charSequence));
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i4, int i5, int i6, ComponentName componentName, Intent[] intentArr, Intent intent, int i7, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr != null ? new MenuItem[menuItemArr.length] : null;
        int addIntentOptions = this.f2778d.addIntentOptions(i4, i5, i6, componentName, intentArr, intent, i7, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i8 = 0; i8 < length; i8++) {
                menuItemArr[i8] = c(menuItemArr2[i8]);
            }
        }
        return addIntentOptions;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i4) {
        return d(this.f2778d.addSubMenu(i4));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i4, int i5, int i6, int i7) {
        return d(this.f2778d.addSubMenu(i4, i5, i6, i7));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i4, int i5, int i6, CharSequence charSequence) {
        return d(this.f2778d.addSubMenu(i4, i5, i6, charSequence));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return d(this.f2778d.addSubMenu(charSequence));
    }

    @Override // android.view.Menu
    public final void clear() {
        h<b0.b, MenuItem> hVar = this.f2769b;
        if (hVar != null) {
            hVar.clear();
        }
        h<b0.c, SubMenu> hVar2 = this.c;
        if (hVar2 != null) {
            hVar2.clear();
        }
        this.f2778d.clear();
    }

    @Override // android.view.Menu
    public final void close() {
        this.f2778d.close();
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i4) {
        return c(this.f2778d.findItem(i4));
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i4) {
        return c(this.f2778d.getItem(i4));
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        return this.f2778d.hasVisibleItems();
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i4, KeyEvent keyEvent) {
        return this.f2778d.isShortcutKey(i4, keyEvent);
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i4, int i5) {
        return this.f2778d.performIdentifierAction(i4, i5);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i4, KeyEvent keyEvent, int i5) {
        return this.f2778d.performShortcut(i4, keyEvent, i5);
    }

    @Override // android.view.Menu
    public final void removeGroup(int i4) {
        if (this.f2769b != null) {
            int i5 = 0;
            while (true) {
                h<b0.b, MenuItem> hVar = this.f2769b;
                if (i5 >= hVar.f3071e) {
                    break;
                }
                if (hVar.h(i5).getGroupId() == i4) {
                    this.f2769b.i(i5);
                    i5--;
                }
                i5++;
            }
        }
        this.f2778d.removeGroup(i4);
    }

    @Override // android.view.Menu
    public final void removeItem(int i4) {
        if (this.f2769b != null) {
            int i5 = 0;
            while (true) {
                h<b0.b, MenuItem> hVar = this.f2769b;
                if (i5 >= hVar.f3071e) {
                    break;
                }
                if (hVar.h(i5).getItemId() == i4) {
                    this.f2769b.i(i5);
                    break;
                }
                i5++;
            }
        }
        this.f2778d.removeItem(i4);
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i4, boolean z3, boolean z4) {
        this.f2778d.setGroupCheckable(i4, z3, z4);
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i4, boolean z3) {
        this.f2778d.setGroupEnabled(i4, z3);
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i4, boolean z3) {
        this.f2778d.setGroupVisible(i4, z3);
    }

    @Override // android.view.Menu
    public final void setQwertyMode(boolean z3) {
        this.f2778d.setQwertyMode(z3);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f2778d.size();
    }
}
