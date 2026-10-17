package com.azuma.syclass.widget;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.navigation.s;
import c3.b;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class CourseWidgetRefreshReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        b.e(context, "context");
        Context applicationContext = context.getApplicationContext();
        b.d(applicationContext, "app");
        s.H(applicationContext);
        s.s(applicationContext);
    }
}
