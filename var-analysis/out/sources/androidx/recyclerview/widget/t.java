package androidx.recyclerview.widget;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class t extends o {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ u f1548q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(u uVar, Context context) {
        super(context);
        this.f1548q = uVar;
    }

    @Override // androidx.recyclerview.widget.o, androidx.recyclerview.widget.RecyclerView.v
    public final void c(View view, RecyclerView.v.a aVar) {
        u uVar = this.f1548q;
        int[] a4 = uVar.a(uVar.f1436a.getLayoutManager(), view);
        int i4 = a4[0];
        int i5 = a4[1];
        double g = g(Math.max(Math.abs(i4), Math.abs(i5)));
        Double.isNaN(g);
        Double.isNaN(g);
        int ceil = (int) Math.ceil(g / 0.3356d);
        if (ceil > 0) {
            DecelerateInterpolator decelerateInterpolator = this.f1539j;
            aVar.f1358a = i4;
            aVar.f1359b = i5;
            aVar.c = ceil;
            aVar.f1361e = decelerateInterpolator;
            aVar.f1362f = true;
        }
    }

    @Override // androidx.recyclerview.widget.o
    public final float f(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }

    @Override // androidx.recyclerview.widget.o
    public final int g(int i4) {
        return Math.min(100, super.g(i4));
    }
}
