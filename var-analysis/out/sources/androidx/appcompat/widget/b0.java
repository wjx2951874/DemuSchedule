package androidx.appcompat.widget;

import android.graphics.Typeface;
import android.widget.TextView;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b0 implements Runnable {
    public final /* synthetic */ TextView c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Typeface f430d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f431e;

    public b0(TextView textView, Typeface typeface, int i4) {
        this.c = textView;
        this.f430d = typeface;
        this.f431e = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.setTypeface(this.f430d, this.f431e);
    }
}
