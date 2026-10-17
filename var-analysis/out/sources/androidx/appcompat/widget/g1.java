package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class g1 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f501a;

    /* renamed from: b, reason: collision with root package name */
    public final View f502b;
    public final TextView c;

    /* renamed from: d, reason: collision with root package name */
    public final WindowManager.LayoutParams f503d;

    /* renamed from: e, reason: collision with root package name */
    public final Rect f504e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f505f;
    public final int[] g;

    public g1(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f503d = layoutParams;
        this.f504e = new Rect();
        this.f505f = new int[2];
        this.g = new int[2];
        this.f501a = context;
        View inflate = LayoutInflater.from(context).inflate(2131427355, (ViewGroup) null);
        this.f502b = inflate;
        this.c = (TextView) inflate.findViewById(2131231013);
        layoutParams.setTitle(g1.class.getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = 2131820549;
        layoutParams.flags = 24;
    }
}
