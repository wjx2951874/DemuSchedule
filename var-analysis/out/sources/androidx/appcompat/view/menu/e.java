package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.k;
import java.util.ArrayList;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class e extends BaseAdapter {
    public final f c;

    /* renamed from: d, reason: collision with root package name */
    public int f185d = -1;

    /* renamed from: e, reason: collision with root package name */
    public boolean f186e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f187f;
    public final LayoutInflater g;

    /* renamed from: h, reason: collision with root package name */
    public final int f188h;

    public e(f fVar, LayoutInflater layoutInflater, boolean z3, int i4) {
        this.f187f = z3;
        this.g = layoutInflater;
        this.c = fVar;
        this.f188h = i4;
        b();
    }

    public final void b() {
        f fVar = this.c;
        h hVar = fVar.v;
        if (hVar != null) {
            fVar.i();
            ArrayList<h> arrayList = fVar.f197j;
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                if (arrayList.get(i4) == hVar) {
                    this.f185d = i4;
                    return;
                }
            }
        }
        this.f185d = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final h getItem(int i4) {
        ArrayList<h> l4;
        boolean z3 = this.f187f;
        f fVar = this.c;
        if (z3) {
            fVar.i();
            l4 = fVar.f197j;
        } else {
            l4 = fVar.l();
        }
        int i5 = this.f185d;
        if (i5 >= 0 && i4 >= i5) {
            i4++;
        }
        return l4.get(i4);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList<h> l4;
        boolean z3 = this.f187f;
        f fVar = this.c;
        if (z3) {
            fVar.i();
            l4 = fVar.f197j;
        } else {
            l4 = fVar.l();
        }
        int i4 = this.f185d;
        int size = l4.size();
        return i4 < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i4) {
        return i4;
    }

    @Override // android.widget.Adapter
    public final View getView(int i4, View view, ViewGroup viewGroup) {
        boolean z3 = false;
        if (view == null) {
            view = this.g.inflate(this.f188h, viewGroup, false);
        }
        int i5 = getItem(i4).f212b;
        int i6 = i4 - 1;
        int i7 = i6 >= 0 ? getItem(i6).f212b : i5;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.c.m() && i5 != i7) {
            z3 = true;
        }
        listMenuItemView.setGroupDividerEnabled(z3);
        k.a aVar = (k.a) view;
        if (this.f186e) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.b(getItem(i4));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        b();
        super.notifyDataSetChanged();
    }
}
