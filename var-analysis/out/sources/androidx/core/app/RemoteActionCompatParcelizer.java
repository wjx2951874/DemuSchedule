package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcelable;
import androidx.core.graphics.drawable.IconCompat;
import w0.a;
import w0.c;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(a aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        c cVar = remoteActionCompat.f813a;
        if (aVar.i(1)) {
            cVar = aVar.m();
        }
        remoteActionCompat.f813a = (IconCompat) cVar;
        CharSequence charSequence = remoteActionCompat.f814b;
        if (aVar.i(2)) {
            charSequence = aVar.h();
        }
        remoteActionCompat.f814b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (aVar.i(3)) {
            charSequence2 = aVar.h();
        }
        remoteActionCompat.c = charSequence2;
        Parcelable parcelable = remoteActionCompat.f815d;
        if (aVar.i(4)) {
            parcelable = aVar.k();
        }
        remoteActionCompat.f815d = (PendingIntent) parcelable;
        remoteActionCompat.f816e = aVar.f(5, remoteActionCompat.f816e);
        remoteActionCompat.f817f = aVar.f(6, remoteActionCompat.f817f);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, a aVar) {
        aVar.getClass();
        IconCompat iconCompat = remoteActionCompat.f813a;
        aVar.n(1);
        aVar.u(iconCompat);
        CharSequence charSequence = remoteActionCompat.f814b;
        aVar.n(2);
        aVar.q(charSequence);
        CharSequence charSequence2 = remoteActionCompat.c;
        aVar.n(3);
        aVar.q(charSequence2);
        PendingIntent pendingIntent = remoteActionCompat.f815d;
        aVar.n(4);
        aVar.s(pendingIntent);
        boolean z3 = remoteActionCompat.f816e;
        aVar.n(5);
        aVar.o(z3);
        boolean z4 = remoteActionCompat.f817f;
        aVar.n(6);
        aVar.o(z4);
    }
}
