package v1;

import android.view.View;
import androidx.appcompat.view.menu.h;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class d implements View.OnClickListener {
    public final /* synthetic */ e c;

    public d(e eVar) {
        this.c = eVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        h itemData = ((b) view).getItemData();
        e eVar = this.c;
        if (eVar.B.q(itemData, eVar.A, 0)) {
            return;
        }
        itemData.setChecked(true);
    }
}
