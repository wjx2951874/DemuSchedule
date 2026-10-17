package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcelable;
import com.xiaomi.xms.wearable.node.DataSubscribeResult;
import java.nio.charset.Charset;
import w0.a;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(a aVar) {
        Parcelable parcelable;
        IconCompat iconCompat = new IconCompat();
        int i4 = iconCompat.f824a;
        if (aVar.i(1)) {
            i4 = aVar.j();
        }
        iconCompat.f824a = i4;
        byte[] bArr = iconCompat.c;
        if (aVar.i(2)) {
            bArr = aVar.g();
        }
        iconCompat.c = bArr;
        Parcelable parcelable2 = iconCompat.f826d;
        if (aVar.i(3)) {
            parcelable2 = aVar.k();
        }
        iconCompat.f826d = parcelable2;
        int i5 = iconCompat.f827e;
        if (aVar.i(4)) {
            i5 = aVar.j();
        }
        iconCompat.f827e = i5;
        int i6 = iconCompat.f828f;
        if (aVar.i(5)) {
            i6 = aVar.j();
        }
        iconCompat.f828f = i6;
        Parcelable parcelable3 = iconCompat.g;
        if (aVar.i(6)) {
            parcelable3 = aVar.k();
        }
        iconCompat.g = (ColorStateList) parcelable3;
        String str = iconCompat.f830i;
        if (aVar.i(7)) {
            str = aVar.l();
        }
        iconCompat.f830i = str;
        String str2 = iconCompat.f831j;
        if (aVar.i(8)) {
            str2 = aVar.l();
        }
        iconCompat.f831j = str2;
        iconCompat.f829h = PorterDuff.Mode.valueOf(iconCompat.f830i);
        switch (iconCompat.f824a) {
            case -1:
                parcelable = iconCompat.f826d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.f825b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                parcelable = iconCompat.f826d;
                if (parcelable == null) {
                    byte[] bArr2 = iconCompat.c;
                    iconCompat.f825b = bArr2;
                    iconCompat.f824a = 3;
                    iconCompat.f827e = 0;
                    iconCompat.f828f = bArr2.length;
                    return iconCompat;
                }
                iconCompat.f825b = parcelable;
                return iconCompat;
            case 2:
            case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
            case 6:
                String str3 = new String(iconCompat.c, Charset.forName("UTF-16"));
                iconCompat.f825b = str3;
                if (iconCompat.f824a == 2 && iconCompat.f831j == null) {
                    iconCompat.f831j = str3.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.f825b = iconCompat.c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, a aVar) {
        aVar.getClass();
        iconCompat.f830i = iconCompat.f829h.name();
        switch (iconCompat.f824a) {
            case -1:
            case 1:
            case 5:
                iconCompat.f826d = (Parcelable) iconCompat.f825b;
                break;
            case 2:
                iconCompat.c = ((String) iconCompat.f825b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.c = (byte[]) iconCompat.f825b;
                break;
            case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
            case 6:
                iconCompat.c = iconCompat.f825b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i4 = iconCompat.f824a;
        if (-1 != i4) {
            aVar.n(1);
            aVar.r(i4);
        }
        byte[] bArr = iconCompat.c;
        if (bArr != null) {
            aVar.n(2);
            aVar.p(bArr);
        }
        Parcelable parcelable = iconCompat.f826d;
        if (parcelable != null) {
            aVar.n(3);
            aVar.s(parcelable);
        }
        int i5 = iconCompat.f827e;
        if (i5 != 0) {
            aVar.n(4);
            aVar.r(i5);
        }
        int i6 = iconCompat.f828f;
        if (i6 != 0) {
            aVar.n(5);
            aVar.r(i6);
        }
        ColorStateList colorStateList = iconCompat.g;
        if (colorStateList != null) {
            aVar.n(6);
            aVar.s(colorStateList);
        }
        String str = iconCompat.f830i;
        if (str != null) {
            aVar.n(7);
            aVar.t(str);
        }
        String str2 = iconCompat.f831j;
        if (str2 != null) {
            aVar.n(8);
            aVar.t(str2);
        }
    }
}
