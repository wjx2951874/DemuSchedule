package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class z0 extends r0 {

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference<Context> f644b;

    public z0(Context context, Resources resources) {
        super(resources);
        this.f644b = new WeakReference<>(context);
    }

    @Override // androidx.appcompat.widget.r0, android.content.res.Resources
    public final Drawable getDrawable(int i4) {
        Drawable drawable = super.getDrawable(i4);
        Context context = this.f644b.get();
        if (drawable != null && context != null) {
            q0.d().m(context, i4, drawable);
        }
        return drawable;
    }
}
