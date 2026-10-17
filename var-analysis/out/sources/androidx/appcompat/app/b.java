package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController;
import androidx.core.widget.NestedScrollView;
import d.p;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b extends p implements DialogInterface {

    /* renamed from: e, reason: collision with root package name */
    public final AlertController f120e;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final AlertController.b f121a;

        /* renamed from: b, reason: collision with root package name */
        public final int f122b;

        public a(Context context) {
            int d4 = b.d(context, 0);
            this.f121a = new AlertController.b(new ContextThemeWrapper(context, b.d(context, d4)));
            this.f122b = d4;
        }

        public final b a() {
            AlertController.b bVar = this.f121a;
            b bVar2 = new b(bVar.f110a, this.f122b);
            View view = bVar.f113e;
            AlertController alertController = bVar2.f120e;
            if (view != null) {
                alertController.o = view;
            } else {
                CharSequence charSequence = bVar.f112d;
                if (charSequence != null) {
                    alertController.f92d = charSequence;
                    TextView textView = alertController.f100m;
                    if (textView != null) {
                        textView.setText(charSequence);
                    }
                }
                Drawable drawable = bVar.c;
                if (drawable != null) {
                    alertController.f98k = drawable;
                    alertController.f97j = 0;
                    ImageView imageView = alertController.f99l;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                        alertController.f99l.setImageDrawable(drawable);
                    }
                }
            }
            if (bVar.g != null) {
                AlertController.RecycleListView recycleListView = (AlertController.RecycleListView) bVar.f111b.inflate(alertController.f105s, (ViewGroup) null);
                int i4 = bVar.f116i ? alertController.t : alertController.f106u;
                ListAdapter listAdapter = bVar.g;
                if (listAdapter == null) {
                    listAdapter = new AlertController.d(bVar.f110a, i4);
                }
                alertController.f102p = listAdapter;
                alertController.f103q = bVar.f117j;
                if (bVar.f115h != null) {
                    recycleListView.setOnItemClickListener(new androidx.appcompat.app.a(bVar, alertController));
                }
                if (bVar.f116i) {
                    recycleListView.setChoiceMode(1);
                }
                alertController.f93e = recycleListView;
            }
            bVar2.setCancelable(true);
            bVar2.setCanceledOnTouchOutside(true);
            bVar2.setOnCancelListener(null);
            bVar2.setOnDismissListener(null);
            DialogInterface.OnKeyListener onKeyListener = bVar.f114f;
            if (onKeyListener != null) {
                bVar2.setOnKeyListener(onKeyListener);
            }
            return bVar2;
        }
    }

    public b(Context context, int i4) {
        super(context, d(context, i4));
        this.f120e = new AlertController(getContext(), this, getWindow());
    }

    public static int d(Context context, int i4) {
        if (((i4 >>> 24) & 255) >= 1) {
            return i4;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(2130903081, typedValue, true);
        return typedValue.resourceId;
    }

    /* JADX WARN: Code restructure failed: missing block: B:119:0x0233, code lost:
    
        r4.setVisibility(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0231, code lost:
    
        if (r4 != null) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0227, code lost:
    
        if (r4 != null) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0290, code lost:
    
        if (r2 != null) goto L135;
     */
    /* JADX WARN: Removed duplicated region for block: B:121:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0262  */
    @Override // d.p, android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r17) {
        /*
            Method dump skipped, instructions count: 742
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.b.onCreate(android.os.Bundle):void");
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i4, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f120e.f96i;
        if (nestedScrollView != null && nestedScrollView.g(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i4, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i4, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f120e.f96i;
        if (nestedScrollView != null && nestedScrollView.g(keyEvent)) {
            return true;
        }
        return super.onKeyUp(i4, keyEvent);
    }

    @Override // d.p, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        AlertController alertController = this.f120e;
        alertController.f92d = charSequence;
        TextView textView = alertController.f100m;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
