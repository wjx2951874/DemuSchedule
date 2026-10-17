package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class ContentFrameLayout extends FrameLayout {
    public TypedValue c;

    /* renamed from: d, reason: collision with root package name */
    public TypedValue f310d;

    /* renamed from: e, reason: collision with root package name */
    public TypedValue f311e;

    /* renamed from: f, reason: collision with root package name */
    public TypedValue f312f;
    public TypedValue g;

    /* renamed from: h, reason: collision with root package name */
    public TypedValue f313h;

    /* renamed from: i, reason: collision with root package name */
    public final Rect f314i;

    /* renamed from: j, reason: collision with root package name */
    public a f315j;

    public interface a {
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f314i = new Rect();
    }

    public final void a(Rect rect) {
        fitSystemWindows(rect);
    }

    public TypedValue getFixedHeightMajor() {
        if (this.g == null) {
            this.g = new TypedValue();
        }
        return this.g;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f313h == null) {
            this.f313h = new TypedValue();
        }
        return this.f313h;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f311e == null) {
            this.f311e = new TypedValue();
        }
        return this.f311e;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f312f == null) {
            this.f312f = new TypedValue();
        }
        return this.f312f;
    }

    public TypedValue getMinWidthMajor() {
        if (this.c == null) {
            this.c = new TypedValue();
        }
        return this.c;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f310d == null) {
            this.f310d = new TypedValue();
        }
        return this.f310d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a aVar = this.f315j;
        if (aVar != null) {
            aVar.getClass();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a aVar = this.f315j;
        if (aVar != null) {
            d.j jVar = ((d.m) aVar).f2259a;
            g0 g0Var = jVar.f2222m;
            if (g0Var != null) {
                g0Var.l();
            }
            if (jVar.f2226r != null) {
                jVar.g.getDecorView().removeCallbacks(jVar.f2227s);
                if (jVar.f2226r.isShowing()) {
                    try {
                        jVar.f2226r.dismiss();
                    } catch (IllegalArgumentException unused) {
                    }
                }
                jVar.f2226r = null;
            }
            g0.z zVar = jVar.t;
            if (zVar != null) {
                zVar.b();
            }
            androidx.appcompat.view.menu.f fVar = jVar.H(0).f2249h;
            if (fVar != null) {
                fVar.c(true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ac A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b3  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r17, int r18) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ContentFrameLayout.onMeasure(int, int):void");
    }

    public void setAttachListener(a aVar) {
        this.f315j = aVar;
    }
}
