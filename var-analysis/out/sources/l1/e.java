package l1;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.widget.Button;
import com.google.android.material.button.MaterialButton;
import g0.s;
import i3.j;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import u2.c;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f2921a = new e();

    /* renamed from: b, reason: collision with root package name */
    public static final List<String> f2922b = v2.e.i("#2563EB", "#0F766E", "#7C3AED", "#E11D48", "#EA580C");

    public static void a(MaterialButton materialButton, Context context) {
        c3.b.e(context, "context");
        int c = c(context);
        materialButton.setStrokeColor(ColorStateList.valueOf(c));
        materialButton.setBackgroundTintList(ColorStateList.valueOf(x.a.a(context, 2131034327)));
        materialButton.setTextColor(c);
    }

    public static void b(Button button, int i4) {
        if (button instanceof MaterialButton) {
            ((MaterialButton) button).setBackgroundTintList(ColorStateList.valueOf(i4));
        } else {
            s.s(button, ColorStateList.valueOf(i4));
        }
        button.setTextColor(-1);
    }

    public static int c(Context context) {
        c3.b.e(context, "context");
        String string = context.getSharedPreferences("theme_color", 0).getString("primary", "#2563EB");
        if (string == null) {
            string = "#2563EB";
        }
        Integer e4 = e(string);
        return e4 != null ? e4.intValue() : Color.parseColor("#2563EB");
    }

    public static String d(String str) {
        c3.b.e(str, "value");
        String obj = j.Q(str).toString();
        if (!i3.g.y(obj, "#")) {
            obj = "#".concat(obj);
        }
        Pattern compile = Pattern.compile("^#[0-9a-fA-F]{6}$");
        c3.b.d(compile, "compile(pattern)");
        c3.b.e(obj, "input");
        if (!compile.matcher(obj).matches()) {
            return null;
        }
        String upperCase = obj.toUpperCase(Locale.ROOT);
        c3.b.d(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        return upperCase;
    }

    public static Integer e(String str) {
        Object aVar;
        String d4;
        c3.b.e(str, "value");
        try {
            d4 = d(str);
        } catch (Throwable th) {
            aVar = new c.a(th);
        }
        if (d4 == null) {
            return null;
        }
        aVar = Integer.valueOf(Color.parseColor(d4));
        return (Integer) (aVar instanceof c.a ? null : aVar);
    }
}
