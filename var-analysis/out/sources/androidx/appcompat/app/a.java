package androidx.appcompat.app;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.app.AlertController;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a implements AdapterView.OnItemClickListener {
    public final /* synthetic */ AlertController c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AlertController.b f119d;

    public a(AlertController.b bVar, AlertController alertController) {
        this.f119d = bVar;
        this.c = alertController;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i4, long j4) {
        AlertController.b bVar = this.f119d;
        DialogInterface.OnClickListener onClickListener = bVar.f115h;
        AlertController alertController = this.c;
        onClickListener.onClick(alertController.f91b, i4);
        if (bVar.f116i) {
            return;
        }
        alertController.f91b.dismiss();
    }
}
