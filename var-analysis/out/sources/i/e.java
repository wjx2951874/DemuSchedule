package i;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import i.a;
import java.util.ArrayList;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class e extends ActionMode {

    /* renamed from: a, reason: collision with root package name */
    public final Context f2621a;

    /* renamed from: b, reason: collision with root package name */
    public final i.a f2622b;

    public static class a implements a.InterfaceC0042a {

        /* renamed from: a, reason: collision with root package name */
        public final ActionMode.Callback f2623a;

        /* renamed from: b, reason: collision with root package name */
        public final Context f2624b;
        public final ArrayList<e> c = new ArrayList<>();

        /* renamed from: d, reason: collision with root package name */
        public final n.h<Menu, Menu> f2625d = new n.h<>();

        public a(Context context, ActionMode.Callback callback) {
            this.f2624b = context;
            this.f2623a = callback;
        }

        @Override // i.a.InterfaceC0042a
        public final boolean a(i.a aVar, MenuItem menuItem) {
            return this.f2623a.onActionItemClicked(e(aVar), new j.c(this.f2624b, (b0.b) menuItem));
        }

        @Override // i.a.InterfaceC0042a
        public final boolean b(i.a aVar, androidx.appcompat.view.menu.f fVar) {
            e e4 = e(aVar);
            n.h<Menu, Menu> hVar = this.f2625d;
            Menu orDefault = hVar.getOrDefault(fVar, null);
            if (orDefault == null) {
                orDefault = new j.e(this.f2624b, fVar);
                hVar.put(fVar, orDefault);
            }
            return this.f2623a.onCreateActionMode(e4, orDefault);
        }

        @Override // i.a.InterfaceC0042a
        public final void c(i.a aVar) {
            this.f2623a.onDestroyActionMode(e(aVar));
        }

        @Override // i.a.InterfaceC0042a
        public final boolean d(i.a aVar, androidx.appcompat.view.menu.f fVar) {
            e e4 = e(aVar);
            n.h<Menu, Menu> hVar = this.f2625d;
            Menu orDefault = hVar.getOrDefault(fVar, null);
            if (orDefault == null) {
                orDefault = new j.e(this.f2624b, fVar);
                hVar.put(fVar, orDefault);
            }
            return this.f2623a.onPrepareActionMode(e4, orDefault);
        }

        public final e e(i.a aVar) {
            ArrayList<e> arrayList = this.c;
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                e eVar = arrayList.get(i4);
                if (eVar != null && eVar.f2622b == aVar) {
                    return eVar;
                }
            }
            e eVar2 = new e(this.f2624b, aVar);
            arrayList.add(eVar2);
            return eVar2;
        }
    }

    public e(Context context, i.a aVar) {
        this.f2621a = context;
        this.f2622b = aVar;
    }

    @Override // android.view.ActionMode
    public final void finish() {
        this.f2622b.c();
    }

    @Override // android.view.ActionMode
    public final View getCustomView() {
        return this.f2622b.d();
    }

    @Override // android.view.ActionMode
    public final Menu getMenu() {
        return new j.e(this.f2621a, this.f2622b.e());
    }

    @Override // android.view.ActionMode
    public final MenuInflater getMenuInflater() {
        return this.f2622b.f();
    }

    @Override // android.view.ActionMode
    public final CharSequence getSubtitle() {
        return this.f2622b.g();
    }

    @Override // android.view.ActionMode
    public final Object getTag() {
        return this.f2622b.c;
    }

    @Override // android.view.ActionMode
    public final CharSequence getTitle() {
        return this.f2622b.h();
    }

    @Override // android.view.ActionMode
    public final boolean getTitleOptionalHint() {
        return this.f2622b.f2611d;
    }

    @Override // android.view.ActionMode
    public final void invalidate() {
        this.f2622b.i();
    }

    @Override // android.view.ActionMode
    public final boolean isTitleOptional() {
        return this.f2622b.j();
    }

    @Override // android.view.ActionMode
    public final void setCustomView(View view) {
        this.f2622b.k(view);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(int i4) {
        this.f2622b.l(i4);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(CharSequence charSequence) {
        this.f2622b.m(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTag(Object obj) {
        this.f2622b.c = obj;
    }

    @Override // android.view.ActionMode
    public final void setTitle(int i4) {
        this.f2622b.n(i4);
    }

    @Override // android.view.ActionMode
    public final void setTitle(CharSequence charSequence) {
        this.f2622b.o(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTitleOptionalHint(boolean z3) {
        this.f2622b.p(z3);
    }
}
