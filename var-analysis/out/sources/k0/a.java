package k0;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import k0.b;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public abstract class a extends BaseAdapter implements Filterable, b.a {

    /* renamed from: i, reason: collision with root package name */
    public k0.b f2835i;

    /* renamed from: d, reason: collision with root package name */
    public boolean f2831d = true;

    /* renamed from: e, reason: collision with root package name */
    public Cursor f2832e = null;
    public boolean c = false;

    /* renamed from: f, reason: collision with root package name */
    public int f2833f = -1;
    public C0046a g = new C0046a();

    /* renamed from: h, reason: collision with root package name */
    public b f2834h = new b();

    /* renamed from: k0.a$a, reason: collision with other inner class name */
    public class C0046a extends ContentObserver {
        public C0046a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public final boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z3) {
            Cursor cursor;
            a aVar = a.this;
            if (!aVar.f2831d || (cursor = aVar.f2832e) == null || cursor.isClosed()) {
                return;
            }
            aVar.c = aVar.f2832e.requery();
        }
    }

    public class b extends DataSetObserver {
        public b() {
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            a aVar = a.this;
            aVar.c = true;
            aVar.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public final void onInvalidated() {
            a aVar = a.this;
            aVar.c = false;
            aVar.notifyDataSetInvalidated();
        }
    }

    public a(Context context) {
    }

    public abstract void b(View view, Cursor cursor);

    public void c(Cursor cursor) {
        Cursor cursor2 = this.f2832e;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                C0046a c0046a = this.g;
                if (c0046a != null) {
                    cursor2.unregisterContentObserver(c0046a);
                }
                b bVar = this.f2834h;
                if (bVar != null) {
                    cursor2.unregisterDataSetObserver(bVar);
                }
            }
            this.f2832e = cursor;
            if (cursor != null) {
                C0046a c0046a2 = this.g;
                if (c0046a2 != null) {
                    cursor.registerContentObserver(c0046a2);
                }
                b bVar2 = this.f2834h;
                if (bVar2 != null) {
                    cursor.registerDataSetObserver(bVar2);
                }
                this.f2833f = cursor.getColumnIndexOrThrow("_id");
                this.c = true;
                notifyDataSetChanged();
            } else {
                this.f2833f = -1;
                this.c = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    public abstract String d(Cursor cursor);

    public abstract View e(ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public final int getCount() {
        Cursor cursor;
        if (!this.c || (cursor = this.f2832e) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i4, View view, ViewGroup viewGroup) {
        if (!this.c) {
            return null;
        }
        this.f2832e.moveToPosition(i4);
        if (view == null) {
            c cVar = (c) this;
            view = cVar.f2841l.inflate(cVar.f2840k, viewGroup, false);
        }
        b(view, this.f2832e);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        if (this.f2835i == null) {
            this.f2835i = new k0.b(this);
        }
        return this.f2835i;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i4) {
        Cursor cursor;
        if (!this.c || (cursor = this.f2832e) == null) {
            return null;
        }
        cursor.moveToPosition(i4);
        return this.f2832e;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i4) {
        Cursor cursor;
        if (this.c && (cursor = this.f2832e) != null && cursor.moveToPosition(i4)) {
            return this.f2832e.getLong(this.f2833f);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i4, View view, ViewGroup viewGroup) {
        if (!this.c) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (!this.f2832e.moveToPosition(i4)) {
            throw new IllegalStateException("couldn't move cursor to position " + i4);
        }
        if (view == null) {
            view = e(viewGroup);
        }
        b(view, this.f2832e);
        return view;
    }
}
