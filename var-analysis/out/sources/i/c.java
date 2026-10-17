package i;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class c extends ContextWrapper {

    /* renamed from: a, reason: collision with root package name */
    public int f2612a;

    /* renamed from: b, reason: collision with root package name */
    public Resources.Theme f2613b;
    public LayoutInflater c;

    /* renamed from: d, reason: collision with root package name */
    public Configuration f2614d;

    /* renamed from: e, reason: collision with root package name */
    public Resources f2615e;

    public c() {
        super(null);
    }

    public c(Context context, int i4) {
        super(context);
        this.f2612a = i4;
    }

    public final void a(Configuration configuration) {
        if (this.f2615e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f2614d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f2614d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public final void b() {
        if (this.f2613b == null) {
            this.f2613b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f2613b.setTo(theme);
            }
        }
        this.f2613b.applyStyle(this.f2612a, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        if (this.f2615e == null) {
            Configuration configuration = this.f2614d;
            this.f2615e = configuration == null ? super.getResources() : createConfigurationContext(configuration).getResources();
        }
        return this.f2615e;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.c == null) {
            this.c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        Resources.Theme theme = this.f2613b;
        if (theme != null) {
            return theme;
        }
        if (this.f2612a == 0) {
            this.f2612a = 2131820945;
        }
        b();
        return this.f2613b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i4) {
        if (this.f2612a != i4) {
            this.f2612a = i4;
            b();
        }
    }
}
