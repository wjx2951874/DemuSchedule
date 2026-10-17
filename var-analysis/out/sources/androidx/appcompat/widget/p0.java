package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.lang.reflect.Method;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class p0 extends n0 implements o0 {
    public static final Method F;
    public o0 E;

    public static class a extends j0 {

        /* renamed from: p, reason: collision with root package name */
        public final int f574p;

        /* renamed from: q, reason: collision with root package name */
        public final int f575q;

        /* renamed from: r, reason: collision with root package name */
        public o0 f576r;

        /* renamed from: s, reason: collision with root package name */
        public androidx.appcompat.view.menu.h f577s;

        public a(Context context, boolean z3) {
            super(context, z3);
            if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
                this.f574p = 21;
                this.f575q = 22;
            } else {
                this.f574p = 22;
                this.f575q = 21;
            }
        }

        @Override // androidx.appcompat.widget.j0, android.view.View
        public final boolean onHoverEvent(MotionEvent motionEvent) {
            androidx.appcompat.view.menu.e eVar;
            int i4;
            int pointToPosition;
            int i5;
            if (this.f576r != null) {
                ListAdapter adapter = getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    i4 = headerViewListAdapter.getHeadersCount();
                    eVar = (androidx.appcompat.view.menu.e) headerViewListAdapter.getWrappedAdapter();
                } else {
                    eVar = (androidx.appcompat.view.menu.e) adapter;
                    i4 = 0;
                }
                androidx.appcompat.view.menu.h item = (motionEvent.getAction() == 10 || (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i5 = pointToPosition - i4) < 0 || i5 >= eVar.getCount()) ? null : eVar.getItem(i5);
                androidx.appcompat.view.menu.h hVar = this.f577s;
                if (hVar != item) {
                    androidx.appcompat.view.menu.f fVar = eVar.c;
                    if (hVar != null) {
                        this.f576r.a(fVar, hVar);
                    }
                    this.f577s = item;
                    if (item != null) {
                        this.f576r.h(fVar, item);
                    }
                }
            }
            return super.onHoverEvent(motionEvent);
        }

        @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
        public final boolean onKeyDown(int i4, KeyEvent keyEvent) {
            ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
            if (listMenuItemView != null && i4 == this.f574p) {
                if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            }
            if (listMenuItemView == null || i4 != this.f575q) {
                return super.onKeyDown(i4, keyEvent);
            }
            setSelection(-1);
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((androidx.appcompat.view.menu.e) adapter).c.c(false);
            return true;
        }

        public void setHoverListener(o0 o0Var) {
            this.f576r = o0Var;
        }

        @Override // androidx.appcompat.widget.j0, android.widget.AbsListView
        public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
            super.setSelector(drawable);
        }
    }

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                F = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    public p0(Context context, int i4, int i5) {
        super(context, null, i4, i5);
    }

    @Override // androidx.appcompat.widget.o0
    public final void a(androidx.appcompat.view.menu.f fVar, MenuItem menuItem) {
        o0 o0Var = this.E;
        if (o0Var != null) {
            o0Var.a(fVar, menuItem);
        }
    }

    @Override // androidx.appcompat.widget.o0
    public final void h(androidx.appcompat.view.menu.f fVar, androidx.appcompat.view.menu.h hVar) {
        o0 o0Var = this.E;
        if (o0Var != null) {
            o0Var.h(fVar, hVar);
        }
    }

    @Override // androidx.appcompat.widget.n0
    public final j0 q(Context context, boolean z3) {
        a aVar = new a(context, z3);
        aVar.setHoverListener(this);
        return aVar;
    }
}
