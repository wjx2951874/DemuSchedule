package g0;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class d0 {

    /* renamed from: a, reason: collision with root package name */
    public final e f2513a;

    public static class a extends e {

        /* renamed from: a, reason: collision with root package name */
        public final Window f2514a;

        public a(Window window) {
            this.f2514a = window;
        }
    }

    public static class b extends a {
        public b(Window window) {
            super(window);
        }

        @Override // g0.d0.e
        public final void b(boolean z3) {
            Window window = this.f2514a;
            if (!z3) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-8193));
            } else {
                window.clearFlags(67108864);
                window.addFlags(Integer.MIN_VALUE);
                View decorView2 = window.getDecorView();
                decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() | 8192);
            }
        }
    }

    public static class c extends b {
        public c(Window window) {
            super(window);
        }

        @Override // g0.d0.e
        public final void a(boolean z3) {
            Window window = this.f2514a;
            if (!z3) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-17));
            } else {
                window.clearFlags(134217728);
                window.addFlags(Integer.MIN_VALUE);
                View decorView2 = window.getDecorView();
                decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() | 16);
            }
        }
    }

    public static class d extends e {

        /* renamed from: a, reason: collision with root package name */
        public final WindowInsetsController f2515a;

        public d(WindowInsetsController windowInsetsController) {
            new n.h();
            this.f2515a = windowInsetsController;
        }

        @Override // g0.d0.e
        public final void a(boolean z3) {
            WindowInsetsController windowInsetsController = this.f2515a;
            if (z3) {
                windowInsetsController.setSystemBarsAppearance(16, 16);
            } else {
                windowInsetsController.setSystemBarsAppearance(0, 16);
            }
        }

        @Override // g0.d0.e
        public final void b(boolean z3) {
            WindowInsetsController windowInsetsController = this.f2515a;
            if (z3) {
                windowInsetsController.setSystemBarsAppearance(8, 8);
            } else {
                windowInsetsController.setSystemBarsAppearance(0, 8);
            }
        }
    }

    public static class e {
        public void a(boolean z3) {
        }

        public void b(boolean z3) {
        }
    }

    public d0(Window window) {
        e aVar;
        WindowInsetsController insetsController;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 30) {
            insetsController = window.getInsetsController();
            aVar = new d(insetsController);
        } else if (i4 >= 26) {
            aVar = new c(window);
        } else if (i4 >= 23) {
            aVar = new b(window);
        } else {
            if (i4 < 20) {
                this.f2513a = new e();
                return;
            }
            aVar = new a(window);
        }
        this.f2513a = aVar;
    }

    public d0(WindowInsetsController windowInsetsController) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f2513a = new d(windowInsetsController);
        } else {
            this.f2513a = new e();
        }
    }
}
