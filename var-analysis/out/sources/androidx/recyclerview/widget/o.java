package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class o extends RecyclerView.v {

    /* renamed from: k, reason: collision with root package name */
    public PointF f1540k;

    /* renamed from: l, reason: collision with root package name */
    public final DisplayMetrics f1541l;

    /* renamed from: n, reason: collision with root package name */
    public float f1543n;

    /* renamed from: i, reason: collision with root package name */
    public final LinearInterpolator f1538i = new LinearInterpolator();

    /* renamed from: j, reason: collision with root package name */
    public final DecelerateInterpolator f1539j = new DecelerateInterpolator();

    /* renamed from: m, reason: collision with root package name */
    public boolean f1542m = false;
    public int o = 0;

    /* renamed from: p, reason: collision with root package name */
    public int f1544p = 0;

    public o(Context context) {
        this.f1541l = context.getResources().getDisplayMetrics();
    }

    public static int e(int i4, int i5, int i6, int i7, int i8) {
        if (i8 == -1) {
            return i6 - i4;
        }
        if (i8 != 0) {
            if (i8 == 1) {
                return i7 - i5;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i9 = i6 - i4;
        if (i9 > 0) {
            return i9;
        }
        int i10 = i7 - i5;
        if (i10 < 0) {
            return i10;
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    @Override // androidx.recyclerview.widget.RecyclerView.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void c(android.view.View r11, androidx.recyclerview.widget.RecyclerView.v.a r12) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.o.c(android.view.View, androidx.recyclerview.widget.RecyclerView$v$a):void");
    }

    public float f(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    public int g(int i4) {
        float abs = Math.abs(i4);
        if (!this.f1542m) {
            this.f1543n = f(this.f1541l);
            this.f1542m = true;
        }
        return (int) Math.ceil(abs * this.f1543n);
    }
}
