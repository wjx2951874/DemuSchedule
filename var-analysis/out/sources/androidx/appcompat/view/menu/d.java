package androidx.appcompat.view.menu;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.b;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.k;
import java.util.ArrayList;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class d implements j, AdapterView.OnItemClickListener {
    public Context c;

    /* renamed from: d, reason: collision with root package name */
    public LayoutInflater f180d;

    /* renamed from: e, reason: collision with root package name */
    public f f181e;

    /* renamed from: f, reason: collision with root package name */
    public ExpandedMenuView f182f;
    public j.a g;

    /* renamed from: h, reason: collision with root package name */
    public a f183h;

    public class a extends BaseAdapter {
        public int c = -1;

        public a() {
            b();
        }

        public final void b() {
            f fVar = d.this.f181e;
            h hVar = fVar.v;
            if (hVar != null) {
                fVar.i();
                ArrayList<h> arrayList = fVar.f197j;
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    if (arrayList.get(i4) == hVar) {
                        this.c = i4;
                        return;
                    }
                }
            }
            this.c = -1;
        }

        @Override // android.widget.Adapter
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final h getItem(int i4) {
            d dVar = d.this;
            f fVar = dVar.f181e;
            fVar.i();
            ArrayList<h> arrayList = fVar.f197j;
            dVar.getClass();
            int i5 = i4 + 0;
            int i6 = this.c;
            if (i6 >= 0 && i5 >= i6) {
                i5++;
            }
            return arrayList.get(i5);
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            d dVar = d.this;
            f fVar = dVar.f181e;
            fVar.i();
            int size = fVar.f197j.size();
            dVar.getClass();
            int i4 = size + 0;
            return this.c < 0 ? i4 : i4 - 1;
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i4) {
            return i4;
        }

        @Override // android.widget.Adapter
        public final View getView(int i4, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = d.this.f180d.inflate(2131427344, viewGroup, false);
            }
            ((k.a) view).b(getItem(i4));
            return view;
        }

        @Override // android.widget.BaseAdapter
        public final void notifyDataSetChanged() {
            b();
            super.notifyDataSetChanged();
        }
    }

    public d(Context context) {
        this.c = context;
        this.f180d = LayoutInflater.from(context);
    }

    @Override // androidx.appcompat.view.menu.j
    public final void a(f fVar, boolean z3) {
        j.a aVar = this.g;
        if (aVar != null) {
            aVar.a(fVar, z3);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean c(h hVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public final Parcelable e() {
        if (this.f182f == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.f182f;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        return bundle;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void g(Context context, f fVar) {
        if (this.c != null) {
            this.c = context;
            if (this.f180d == null) {
                this.f180d = LayoutInflater.from(context);
            }
        }
        this.f181e = fVar;
        a aVar = this.f183h;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final int getId() {
        return 0;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void h(Parcelable parcelable) {
        SparseArray<Parcelable> sparseParcelableArray = ((Bundle) parcelable).getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.f182f.restoreHierarchyState(sparseParcelableArray);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final void i(j.a aVar) {
        this.g = aVar;
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean j(h hVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean l(m mVar) {
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        g gVar = new g(mVar);
        Context context = mVar.f190a;
        b.a aVar = new b.a(context);
        AlertController.b bVar = aVar.f121a;
        d dVar = new d(bVar.f110a);
        gVar.f210e = dVar;
        dVar.g = gVar;
        mVar.b(dVar, context);
        d dVar2 = gVar.f210e;
        if (dVar2.f183h == null) {
            dVar2.f183h = dVar2.new a();
        }
        bVar.g = dVar2.f183h;
        bVar.f115h = gVar;
        View view = mVar.o;
        if (view != null) {
            bVar.f113e = view;
        } else {
            bVar.c = mVar.f201n;
            bVar.f112d = mVar.f200m;
        }
        bVar.f114f = gVar;
        androidx.appcompat.app.b a4 = aVar.a();
        gVar.f209d = a4;
        a4.setOnDismissListener(gVar);
        WindowManager.LayoutParams attributes = gVar.f209d.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        gVar.f209d.show();
        j.a aVar2 = this.g;
        if (aVar2 == null) {
            return true;
        }
        aVar2.b(mVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void m(boolean z3) {
        a aVar = this.f183h;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i4, long j4) {
        this.f181e.q(this.f183h.getItem(i4), this, 0);
    }
}
