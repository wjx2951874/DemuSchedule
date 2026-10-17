package androidx.activity;

import android.content.Intent;
import android.content.IntentSender;
import androidx.activity.ComponentActivity;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class c implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IntentSender.SendIntentException f65d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ComponentActivity.b f66e;

    public c(ComponentActivity.b bVar, int i4, IntentSender.SendIntentException sendIntentException) {
        this.f66e = bVar;
        this.c = i4;
        this.f65d = sendIntentException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f66e.a(this.c, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", this.f65d));
    }
}
