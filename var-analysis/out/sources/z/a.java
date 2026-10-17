package z;

import android.graphics.Color;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a {
    static {
        new ThreadLocal();
    }

    public static int a(int i4, int i5) {
        int alpha = Color.alpha(i5);
        int alpha2 = Color.alpha(i4);
        int i6 = 255 - (((255 - alpha2) * (255 - alpha)) / 255);
        return Color.argb(i6, b(Color.red(i4), alpha2, Color.red(i5), alpha, i6), b(Color.green(i4), alpha2, Color.green(i5), alpha, i6), b(Color.blue(i4), alpha2, Color.blue(i5), alpha, i6));
    }

    public static int b(int i4, int i5, int i6, int i7, int i8) {
        if (i8 == 0) {
            return 0;
        }
        return (((255 - i5) * (i6 * i7)) + ((i4 * 255) * i5)) / (i8 * 255);
    }

    public static int c(int i4, int i5) {
        if (i5 < 0 || i5 > 255) {
            throw new IllegalArgumentException("alpha must be between 0 and 255.");
        }
        return (i4 & 16777215) | (i5 << 24);
    }
}
