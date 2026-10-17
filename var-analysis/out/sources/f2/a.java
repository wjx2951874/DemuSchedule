package f2;

import android.content.Context;
import android.util.TypedValue;
import k2.b;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f2465a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2466b;
    public final int c;

    /* renamed from: d, reason: collision with root package name */
    public final float f2467d;

    public a(Context context) {
        TypedValue a4 = b.a(context, 2130903344);
        this.f2465a = (a4 == null || a4.type != 18 || a4.data == 0) ? false : true;
        TypedValue a5 = b.a(context, 2130903343);
        this.f2466b = a5 != null ? a5.data : 0;
        TypedValue a6 = b.a(context, 2130903242);
        this.c = a6 != null ? a6.data : 0;
        this.f2467d = context.getResources().getDisplayMetrics().density;
    }
}
