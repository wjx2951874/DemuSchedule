package q2;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.n0;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class m implements AdapterView.OnItemClickListener {
    public final /* synthetic */ n c;

    public m(n nVar) {
        this.c = nVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i4, long j4) {
        Object item;
        n nVar = this.c;
        if (i4 < 0) {
            n0 n0Var = nVar.f3428f;
            item = !n0Var.b() ? null : n0Var.f550e.getSelectedItem();
        } else {
            item = nVar.getAdapter().getItem(i4);
        }
        n.a(nVar, item);
        AdapterView.OnItemClickListener onItemClickListener = nVar.getOnItemClickListener();
        n0 n0Var2 = nVar.f3428f;
        if (onItemClickListener != null) {
            if (view == null || i4 < 0) {
                view = n0Var2.b() ? n0Var2.f550e.getSelectedView() : null;
                i4 = !n0Var2.b() ? -1 : n0Var2.f550e.getSelectedItemPosition();
                j4 = !n0Var2.b() ? Long.MIN_VALUE : n0Var2.f550e.getSelectedItemId();
            }
            onItemClickListener.onItemClick(n0Var2.f550e, view, i4, j4);
        }
        n0Var2.dismiss();
    }
}
