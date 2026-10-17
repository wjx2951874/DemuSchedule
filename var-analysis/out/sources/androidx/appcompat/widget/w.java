package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.view.View;
import androidx.appcompat.widget.x;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class w extends l0 {

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ x.d f623l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ x f624m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(x xVar, View view, x.d dVar) {
        super(view);
        this.f624m = xVar;
        this.f623l = dVar;
    }

    @Override // androidx.appcompat.widget.l0
    public final j.f b() {
        return this.f623l;
    }

    @Override // androidx.appcompat.widget.l0
    @SuppressLint({"SyntheticAccessor"})
    public final boolean c() {
        x xVar = this.f624m;
        if (xVar.getInternalPopup().b()) {
            return true;
        }
        xVar.f629h.e(xVar.getTextDirection(), xVar.getTextAlignment());
        return true;
    }
}
