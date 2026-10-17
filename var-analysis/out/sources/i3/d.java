package i3;

import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class d implements Serializable {
    public final Pattern c;

    public d(String str) {
        Pattern compile = Pattern.compile(str);
        c3.b.d(compile, "compile(pattern)");
        this.c = compile;
    }

    public final c a(String str) {
        c3.b.e(str, "input");
        Matcher matcher = this.c.matcher(str);
        c3.b.d(matcher, "nativePattern.matcher(input)");
        if (matcher.matches()) {
            return new c(matcher, str);
        }
        return null;
    }

    public final String toString() {
        String pattern = this.c.toString();
        c3.b.d(pattern, "nativePattern.toString()");
        return pattern;
    }
}
