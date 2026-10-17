package i;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.navigation.s;
import g0.a0;
import g0.z;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class g {
    public Interpolator c;

    /* renamed from: d, reason: collision with root package name */
    public a0 f2656d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f2657e;

    /* renamed from: b, reason: collision with root package name */
    public long f2655b = -1;

    /* renamed from: f, reason: collision with root package name */
    public final a f2658f = new a();

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList<z> f2654a = new ArrayList<>();

    public class a extends s {

        /* renamed from: c1, reason: collision with root package name */
        public boolean f2659c1 = false;

        /* renamed from: d1, reason: collision with root package name */
        public int f2660d1 = 0;

        public a() {
        }

        @Override // g0.a0
        public final void a() {
            int i4 = this.f2660d1 + 1;
            this.f2660d1 = i4;
            g gVar = g.this;
            if (i4 == gVar.f2654a.size()) {
                a0 a0Var = gVar.f2656d;
                if (a0Var != null) {
                    a0Var.a();
                }
                this.f2660d1 = 0;
                this.f2659c1 = false;
                gVar.f2657e = false;
            }
        }

        @Override // androidx.navigation.s, g0.a0
        public final void d() {
            if (this.f2659c1) {
                return;
            }
            this.f2659c1 = true;
            a0 a0Var = g.this.f2656d;
            if (a0Var != null) {
                a0Var.d();
            }
        }
    }

    public final void a() {
        if (this.f2657e) {
            Iterator<z> it = this.f2654a.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
            this.f2657e = false;
        }
    }

    public final void b() {
        View view;
        if (this.f2657e) {
            return;
        }
        Iterator<z> it = this.f2654a.iterator();
        while (it.hasNext()) {
            z next = it.next();
            long j4 = this.f2655b;
            if (j4 >= 0) {
                next.c(j4);
            }
            Interpolator interpolator = this.c;
            if (interpolator != null && (view = next.f2547a.get()) != null) {
                view.animate().setInterpolator(interpolator);
            }
            if (this.f2656d != null) {
                next.d(this.f2658f);
            }
            View view2 = next.f2547a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.f2657e = true;
    }
}
