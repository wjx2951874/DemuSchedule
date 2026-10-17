package d;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class t {

    /* renamed from: d, reason: collision with root package name */
    public static t f2278d;

    /* renamed from: a, reason: collision with root package name */
    public long f2279a;

    /* renamed from: b, reason: collision with root package name */
    public long f2280b;
    public int c;

    public final void a(long j4, double d4, double d5) {
        float f4 = (j4 - 946728000000L) / 8.64E7f;
        double d6 = (0.01720197f * f4) + 6.24006f;
        double sin = Math.sin(d6) * 0.03341960161924362d;
        Double.isNaN(d6);
        double sin2 = (Math.sin(r4 * 3.0f) * 5.236000106378924E-6d) + (Math.sin(2.0f * r4) * 3.4906598739326E-4d) + sin + d6 + 1.796593063d + 3.141592653589793d;
        Double.isNaN(f4 - 9.0E-4f);
        double round = Math.round(r11 - r7) + 9.0E-4f;
        Double.isNaN(round);
        double sin3 = (Math.sin(2.0d * sin2) * (-0.0069d)) + (Math.sin(d6) * 0.0053d) + round + ((-d5) / 360.0d);
        double asin = Math.asin(Math.sin(0.4092797040939331d) * Math.sin(sin2));
        double d7 = 0.01745329238474369d * d4;
        double sin4 = (Math.sin(-0.10471975803375244d) - (Math.sin(asin) * Math.sin(d7))) / (Math.cos(asin) * Math.cos(d7));
        if (sin4 >= 1.0d) {
            this.c = 1;
        } else {
            if (sin4 > -1.0d) {
                double acos = (float) (Math.acos(sin4) / 6.283185307179586d);
                Double.isNaN(acos);
                this.f2279a = Math.round((sin3 + acos) * 8.64E7d) + 946728000000L;
                Double.isNaN(acos);
                long round2 = Math.round((sin3 - acos) * 8.64E7d) + 946728000000L;
                this.f2280b = round2;
                if (round2 >= j4 || this.f2279a <= j4) {
                    this.c = 1;
                    return;
                } else {
                    this.c = 0;
                    return;
                }
            }
            this.c = 0;
        }
        this.f2279a = -1L;
        this.f2280b = -1L;
    }
}
