package g0;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import java.util.Locale;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final ClipData f2478a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2479b;
    public final int c;

    /* renamed from: d, reason: collision with root package name */
    public final Uri f2480d;

    /* renamed from: e, reason: collision with root package name */
    public final Bundle f2481e;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final ClipData f2482a;

        /* renamed from: b, reason: collision with root package name */
        public final int f2483b;
        public int c;

        /* renamed from: d, reason: collision with root package name */
        public Uri f2484d;

        /* renamed from: e, reason: collision with root package name */
        public Bundle f2485e;

        public a(ClipData clipData, int i4) {
            this.f2482a = clipData;
            this.f2483b = i4;
        }
    }

    public c(a aVar) {
        ClipData clipData = aVar.f2482a;
        clipData.getClass();
        this.f2478a = clipData;
        int i4 = aVar.f2483b;
        if (i4 < 0) {
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too low)", "source", 0, 3));
        }
        if (i4 > 3) {
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too high)", "source", 0, 3));
        }
        this.f2479b = i4;
        int i5 = aVar.c;
        if ((i5 & 1) == i5) {
            this.c = i5;
            this.f2480d = aVar.f2484d;
            this.f2481e = aVar.f2485e;
        } else {
            throw new IllegalArgumentException("Requested flags 0x" + Integer.toHexString(i5) + ", but only 0x" + Integer.toHexString(1) + " are allowed");
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ContentInfoCompat{clip=");
        sb.append(this.f2478a);
        sb.append(", source=");
        int i4 = this.f2479b;
        sb.append(i4 != 0 ? i4 != 1 ? i4 != 2 ? i4 != 3 ? String.valueOf(i4) : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP");
        sb.append(", flags=");
        int i5 = this.c;
        sb.append((i5 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i5));
        sb.append(", linkUri=");
        sb.append(this.f2480d);
        sb.append(", extras=");
        sb.append(this.f2481e);
        sb.append("}");
        return sb.toString();
    }
}
