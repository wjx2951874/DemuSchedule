package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.LayoutInflater;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public abstract class w<E> extends androidx.activity.result.c {
    public final Activity c;

    /* renamed from: d, reason: collision with root package name */
    public final Context f1023d;

    /* renamed from: e, reason: collision with root package name */
    public final Handler f1024e;

    /* renamed from: f, reason: collision with root package name */
    public final a0 f1025f;

    public w(q qVar) {
        Handler handler = new Handler();
        this.f1025f = new a0();
        this.c = qVar;
        if (qVar == null) {
            throw new NullPointerException("context == null");
        }
        this.f1023d = qVar;
        this.f1024e = handler;
    }

    public abstract q m();

    public abstract LayoutInflater n();

    public abstract void o();
}
