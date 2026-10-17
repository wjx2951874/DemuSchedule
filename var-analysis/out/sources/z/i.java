package z;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.ParcelFileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import y.c;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class i extends l {
    @Override // z.l
    public final Typeface a(Context context, c.b bVar, Resources resources, int i4) {
        try {
            c.C0072c[] c0072cArr = bVar.f3894a;
            int length = c0072cArr.length;
            FontFamily.Builder builder = null;
            int i5 = 0;
            while (true) {
                int i6 = 1;
                if (i5 >= length) {
                    break;
                }
                c.C0072c c0072c = c0072cArr[i5];
                try {
                    Font.Builder weight = new Font.Builder(resources, c0072c.f3899f).setWeight(c0072c.f3896b);
                    if (!c0072c.c) {
                        i6 = 0;
                    }
                    Font build = weight.setSlant(i6).setTtcIndex(c0072c.f3898e).setFontVariationSettings(c0072c.f3897d).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(build);
                    } else {
                        builder.addFont(build);
                    }
                } catch (IOException unused) {
                }
                i5++;
            }
            if (builder == null) {
                return null;
            }
            return new Typeface.CustomFallbackBuilder(builder.build()).setStyle(new FontStyle((i4 & 1) != 0 ? 700 : 400, (i4 & 2) != 0 ? 1 : 0)).build();
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // z.l
    public final Typeface b(Context context, d0.l[] lVarArr, int i4) {
        int i5;
        ParcelFileDescriptor openFileDescriptor;
        ContentResolver contentResolver = context.getContentResolver();
        try {
            int length = lVarArr.length;
            FontFamily.Builder builder = null;
            while (true) {
                int i6 = 1;
                if (i5 >= length) {
                    if (builder == null) {
                        return null;
                    }
                    return new Typeface.CustomFallbackBuilder(builder.build()).setStyle(new FontStyle((i4 & 1) != 0 ? 700 : 400, (i4 & 2) != 0 ? 1 : 0)).build();
                }
                d0.l lVar = lVarArr[i5];
                try {
                    openFileDescriptor = contentResolver.openFileDescriptor(lVar.f2338a, "r", null);
                } catch (IOException unused) {
                }
                if (openFileDescriptor == null) {
                    i5 = openFileDescriptor == null ? i5 + 1 : 0;
                } else {
                    try {
                        Font.Builder weight = new Font.Builder(openFileDescriptor).setWeight(lVar.c);
                        if (!lVar.f2340d) {
                            i6 = 0;
                        }
                        Font build = weight.setSlant(i6).setTtcIndex(lVar.f2339b).build();
                        if (builder == null) {
                            builder = new FontFamily.Builder(build);
                        } else {
                            builder.addFont(build);
                        }
                    } catch (Throwable th) {
                        try {
                            openFileDescriptor.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                openFileDescriptor.close();
            }
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // z.l
    public final Typeface c(Context context, InputStream inputStream) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    @Override // z.l
    public final Typeface d(Context context, Resources resources, int i4, String str, int i5) {
        try {
            Font build = new Font.Builder(resources, i4).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(build).build()).setStyle(build.getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // z.l
    public final d0.l f(int i4, d0.l[] lVarArr) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }
}
