package k2;

import android.graphics.Typeface;
import android.text.TextPaint;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class e extends androidx.activity.result.c {
    public final /* synthetic */ TextPaint c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.activity.result.c f2864d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f2865e;

    public e(d dVar, TextPaint textPaint, androidx.activity.result.c cVar) {
        this.f2865e = dVar;
        this.c = textPaint;
        this.f2864d = cVar;
    }

    @Override // androidx.activity.result.c
    public final void i(int i4) {
        this.f2864d.i(i4);
    }

    @Override // androidx.activity.result.c
    public final void k(Typeface typeface, boolean z3) {
        this.f2865e.d(this.c, typeface);
        this.f2864d.k(typeface, z3);
    }
}
