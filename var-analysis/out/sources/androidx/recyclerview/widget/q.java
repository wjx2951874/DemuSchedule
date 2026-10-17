package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class q extends s {
    public q(RecyclerView.l lVar) {
        super(lVar);
    }

    @Override // androidx.recyclerview.widget.s
    public final int b(View view) {
        RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
        this.f1546a.getClass();
        return view.getRight() + ((RecyclerView.m) view.getLayoutParams()).f1337b.right + ((ViewGroup.MarginLayoutParams) mVar).rightMargin;
    }

    @Override // androidx.recyclerview.widget.s
    public final int c(View view) {
        RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
        this.f1546a.getClass();
        Rect rect = ((RecyclerView.m) view.getLayoutParams()).f1337b;
        return view.getMeasuredWidth() + rect.left + rect.right + ((ViewGroup.MarginLayoutParams) mVar).leftMargin + ((ViewGroup.MarginLayoutParams) mVar).rightMargin;
    }

    @Override // androidx.recyclerview.widget.s
    public final int d(View view) {
        RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
        this.f1546a.getClass();
        Rect rect = ((RecyclerView.m) view.getLayoutParams()).f1337b;
        return view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) mVar).topMargin + ((ViewGroup.MarginLayoutParams) mVar).bottomMargin;
    }

    @Override // androidx.recyclerview.widget.s
    public final int e(View view) {
        RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
        this.f1546a.getClass();
        return (view.getLeft() - ((RecyclerView.m) view.getLayoutParams()).f1337b.left) - ((ViewGroup.MarginLayoutParams) mVar).leftMargin;
    }

    @Override // androidx.recyclerview.widget.s
    public final int f() {
        return this.f1546a.f1330n;
    }

    @Override // androidx.recyclerview.widget.s
    public final int g() {
        RecyclerView.l lVar = this.f1546a;
        return lVar.f1330n - lVar.B();
    }

    @Override // androidx.recyclerview.widget.s
    public final int h() {
        return this.f1546a.B();
    }

    @Override // androidx.recyclerview.widget.s
    public final int i() {
        return this.f1546a.f1328l;
    }

    @Override // androidx.recyclerview.widget.s
    public final int j() {
        return this.f1546a.f1329m;
    }

    @Override // androidx.recyclerview.widget.s
    public final int k() {
        return this.f1546a.A();
    }

    @Override // androidx.recyclerview.widget.s
    public final int l() {
        RecyclerView.l lVar = this.f1546a;
        return (lVar.f1330n - lVar.A()) - lVar.B();
    }

    @Override // androidx.recyclerview.widget.s
    public final int m(View view) {
        RecyclerView.l lVar = this.f1546a;
        Rect rect = this.c;
        lVar.G(view, rect);
        return rect.right;
    }

    @Override // androidx.recyclerview.widget.s
    public final int n(View view) {
        RecyclerView.l lVar = this.f1546a;
        Rect rect = this.c;
        lVar.G(view, rect);
        return rect.left;
    }

    @Override // androidx.recyclerview.widget.s
    public final void o(int i4) {
        this.f1546a.K(i4);
    }
}
