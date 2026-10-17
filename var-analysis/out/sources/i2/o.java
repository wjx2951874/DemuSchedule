package i2;

import android.graphics.PorterDuff;
import android.view.View;
import g0.c0;
import g0.s;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class o {

    public static class a implements g0.m {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f2739a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ c f2740b;

        public a(b bVar, c cVar) {
            this.f2739a = bVar;
            this.f2740b = cVar;
        }

        @Override // g0.m
        public final c0 a(View view, c0 c0Var) {
            return this.f2739a.a(view, c0Var, new c(this.f2740b));
        }
    }

    public interface b {
        c0 a(View view, c0 c0Var, c cVar);
    }

    public static class c {

        /* renamed from: a, reason: collision with root package name */
        public int f2741a;

        /* renamed from: b, reason: collision with root package name */
        public final int f2742b;
        public int c;

        /* renamed from: d, reason: collision with root package name */
        public int f2743d;

        public c(int i4, int i5, int i6, int i7) {
            this.f2741a = i4;
            this.f2742b = i5;
            this.c = i6;
            this.f2743d = i7;
        }

        public c(c cVar) {
            this.f2741a = cVar.f2741a;
            this.f2742b = cVar.f2742b;
            this.c = cVar.c;
            this.f2743d = cVar.f2743d;
        }
    }

    public static void a(View view, b bVar) {
        WeakHashMap<View, String> weakHashMap = s.f2530a;
        s.t(view, new a(bVar, new c(view.getPaddingStart(), view.getPaddingTop(), view.getPaddingEnd(), view.getPaddingBottom())));
        if (view.isAttachedToWindow()) {
            s.p(view);
        } else {
            view.addOnAttachStateChangeListener(new p());
        }
    }

    public static PorterDuff.Mode b(int i4, PorterDuff.Mode mode) {
        if (i4 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i4 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i4 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i4) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
