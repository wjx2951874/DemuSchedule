package androidx.appcompat.widget;

import android.content.ClipData;
import android.content.ClipDescription;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputContentInfo;
import g0.c;
import i0.f;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class t implements i0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f597a;

    public t(View view) {
        this.f597a = view;
    }

    public final boolean a(i0.f fVar, int i4, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 25 && (i4 & 1) != 0) {
            try {
                fVar.f2665a.a();
                InputContentInfo inputContentInfo = (InputContentInfo) fVar.f2665a.d();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", inputContentInfo);
            } catch (Exception e4) {
                Log.w("ReceiveContent", "Can't insert content from IME; requestPermission() failed", e4);
                return false;
            }
        }
        ClipDescription c = fVar.f2665a.c();
        f.c cVar = fVar.f2665a;
        c.a aVar = new c.a(new ClipData(c, new ClipData.Item(cVar.e())), 2);
        aVar.f2484d = cVar.b();
        aVar.f2485e = bundle;
        return g0.s.l(this.f597a, new g0.c(aVar)) == null;
    }
}
