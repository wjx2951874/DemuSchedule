package d;

import android.app.Dialog;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import g0.e;
import java.lang.ref.WeakReference;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class p extends Dialog implements h {
    public j c;

    /* renamed from: d, reason: collision with root package name */
    public final a f2262d;

    public class a implements e.a {
        public final /* synthetic */ p c;

        public a(androidx.appcompat.app.b bVar) {
            this.c = bVar;
        }

        @Override // g0.e.a
        public final boolean f(KeyEvent keyEvent) {
            return this.c.b(keyEvent);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public p(android.content.Context r5, int r6) {
        /*
            r4 = this;
            r0 = 1
            r1 = 2130903315(0x7f030113, float:1.7413445E38)
            if (r6 != 0) goto L15
            android.util.TypedValue r2 = new android.util.TypedValue
            r2.<init>()
            android.content.res.Resources$Theme r3 = r5.getTheme()
            r3.resolveAttribute(r1, r2, r0)
            int r2 = r2.resourceId
            goto L16
        L15:
            r2 = r6
        L16:
            r4.<init>(r5, r2)
            d.p$a r2 = new d.p$a
            r3 = r4
            androidx.appcompat.app.b r3 = (androidx.appcompat.app.b) r3
            r2.<init>(r3)
            r4.f2262d = r2
            d.i r2 = r4.a()
            if (r6 != 0) goto L37
            android.util.TypedValue r6 = new android.util.TypedValue
            r6.<init>()
            android.content.res.Resources$Theme r5 = r5.getTheme()
            r5.resolveAttribute(r1, r6, r0)
            int r6 = r6.resourceId
        L37:
            r5 = r2
            d.j r5 = (d.j) r5
            r5.P = r6
            r2.k()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: d.p.<init>(android.content.Context, int):void");
    }

    public final i a() {
        if (this.c == null) {
            n.d<WeakReference<i>> dVar = i.c;
            this.c = new j(getContext(), getWindow(), this, this);
        }
        return this.c;
    }

    @Override // android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        a().c(view, layoutParams);
    }

    final boolean b(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // d.h
    public final void c() {
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        a().l();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return g0.e.b(this.f2262d, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    public final <T extends View> T findViewById(int i4) {
        return (T) a().e(i4);
    }

    @Override // d.h
    public final void h() {
    }

    @Override // d.h
    public final void i() {
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        a().i();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        a().h();
        super.onCreate(bundle);
        a().k();
    }

    @Override // android.app.Dialog
    public final void onStop() {
        super.onStop();
        a().o();
    }

    @Override // android.app.Dialog
    public final void setContentView(int i4) {
        a().r(i4);
    }

    @Override // android.app.Dialog
    public final void setContentView(View view) {
        a().s(view);
    }

    @Override // android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        a().t(view, layoutParams);
    }

    @Override // android.app.Dialog
    public final void setTitle(int i4) {
        super.setTitle(i4);
        a().v(getContext().getString(i4));
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        a().v(charSequence);
    }
}
