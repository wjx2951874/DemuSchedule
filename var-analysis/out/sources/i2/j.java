package i2;

import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.fragment.app.u0;
import java.lang.reflect.Constructor;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class j {

    /* renamed from: j, reason: collision with root package name */
    public static boolean f2721j;

    /* renamed from: k, reason: collision with root package name */
    public static Constructor<StaticLayout> f2722k;

    /* renamed from: l, reason: collision with root package name */
    public static TextDirectionHeuristic f2723l;

    /* renamed from: a, reason: collision with root package name */
    public CharSequence f2724a;

    /* renamed from: b, reason: collision with root package name */
    public final TextPaint f2725b;
    public final int c;

    /* renamed from: d, reason: collision with root package name */
    public int f2726d;

    /* renamed from: h, reason: collision with root package name */
    public boolean f2729h;

    /* renamed from: e, reason: collision with root package name */
    public Layout.Alignment f2727e = Layout.Alignment.ALIGN_NORMAL;

    /* renamed from: f, reason: collision with root package name */
    public int f2728f = Integer.MAX_VALUE;
    public boolean g = true;

    /* renamed from: i, reason: collision with root package name */
    public TextUtils.TruncateAt f2730i = null;

    public static class a extends Exception {
        public a(Exception exc) {
            super(u0.e(exc, new StringBuilder("Error thrown initializing StaticLayout ")), exc);
        }
    }

    public j(CharSequence charSequence, TextPaint textPaint, int i4) {
        this.f2724a = charSequence;
        this.f2725b = textPaint;
        this.c = i4;
        this.f2726d = charSequence.length();
    }

    public final StaticLayout a() {
        StaticLayout.Builder obtain;
        StaticLayout build;
        if (this.f2724a == null) {
            this.f2724a = "";
        }
        int max = Math.max(0, this.c);
        CharSequence charSequence = this.f2724a;
        int i4 = this.f2728f;
        TextPaint textPaint = this.f2725b;
        if (i4 == 1) {
            charSequence = TextUtils.ellipsize(charSequence, textPaint, max, this.f2730i);
        }
        int min = Math.min(charSequence.length(), this.f2726d);
        this.f2726d = min;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 23) {
            if (this.f2729h) {
                this.f2727e = Layout.Alignment.ALIGN_OPPOSITE;
            }
            obtain = StaticLayout.Builder.obtain(charSequence, 0, min, textPaint, max);
            obtain.setAlignment(this.f2727e);
            obtain.setIncludePad(this.g);
            obtain.setTextDirection(this.f2729h ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
            TextUtils.TruncateAt truncateAt = this.f2730i;
            if (truncateAt != null) {
                obtain.setEllipsize(truncateAt);
            }
            obtain.setMaxLines(this.f2728f);
            build = obtain.build();
            return build;
        }
        if (!f2721j) {
            try {
                f2723l = this.f2729h && i5 >= 23 ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
                Class cls = Integer.TYPE;
                Class cls2 = Float.TYPE;
                Constructor<StaticLayout> declaredConstructor = StaticLayout.class.getDeclaredConstructor(CharSequence.class, cls, cls, TextPaint.class, cls, Layout.Alignment.class, TextDirectionHeuristic.class, cls2, cls2, Boolean.TYPE, TextUtils.TruncateAt.class, cls, cls);
                f2722k = declaredConstructor;
                declaredConstructor.setAccessible(true);
                f2721j = true;
            } catch (Exception e4) {
                throw new a(e4);
            }
        }
        try {
            Constructor<StaticLayout> constructor = f2722k;
            constructor.getClass();
            TextDirectionHeuristic textDirectionHeuristic = f2723l;
            textDirectionHeuristic.getClass();
            return constructor.newInstance(charSequence, 0, Integer.valueOf(this.f2726d), textPaint, Integer.valueOf(max), this.f2727e, textDirectionHeuristic, Float.valueOf(1.0f), Float.valueOf(0.0f), Boolean.valueOf(this.g), null, Integer.valueOf(max), Integer.valueOf(this.f2728f));
        } catch (Exception e5) {
            throw new a(e5);
        }
    }
}
