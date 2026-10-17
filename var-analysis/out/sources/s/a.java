package s;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.TypedValue;
import android.util.Xml;
import androidx.navigation.s;
import com.xiaomi.xms.wearable.node.DataSubscribeResult;
import java.util.HashMap;
import p.g;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f3546a;

    /* renamed from: b, reason: collision with root package name */
    public int f3547b;
    public float c;

    /* renamed from: d, reason: collision with root package name */
    public String f3548d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f3549e;

    /* renamed from: f, reason: collision with root package name */
    public int f3550f;

    public a(String str, int i4, Object obj) {
        this.f3546a = i4;
        b(obj);
    }

    public a(a aVar, Object obj) {
        aVar.getClass();
        this.f3546a = aVar.f3546a;
        b(obj);
    }

    public static void a(Context context, XmlResourceParser xmlResourceParser, HashMap hashMap) {
        int integer;
        float dimension;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), s.J0);
        int indexCount = obtainStyledAttributes.getIndexCount();
        String str = null;
        Object obj = null;
        int i4 = 0;
        for (int i5 = 0; i5 < indexCount; i5++) {
            int index = obtainStyledAttributes.getIndex(i5);
            int i6 = 1;
            if (index == 0) {
                str = obtainStyledAttributes.getString(index);
                if (str != null && str.length() > 0) {
                    str = Character.toUpperCase(str.charAt(0)) + str.substring(1);
                }
            } else if (index == 1) {
                obj = Boolean.valueOf(obtainStyledAttributes.getBoolean(index, false));
                i4 = 6;
            } else {
                if (index == 3) {
                    i6 = 3;
                } else if (index == 2) {
                    i6 = 4;
                } else {
                    if (index == 7) {
                        dimension = TypedValue.applyDimension(1, obtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics());
                    } else if (index == 4) {
                        dimension = obtainStyledAttributes.getDimension(index, 0.0f);
                    } else if (index == 5) {
                        obj = Float.valueOf(obtainStyledAttributes.getFloat(index, Float.NaN));
                        i4 = 2;
                    } else if (index == 6) {
                        integer = obtainStyledAttributes.getInteger(index, -1);
                        obj = Integer.valueOf(integer);
                        i4 = i6;
                    } else if (index == 8) {
                        obj = obtainStyledAttributes.getString(index);
                        i4 = 5;
                    }
                    obj = Float.valueOf(dimension);
                    i4 = 7;
                }
                integer = obtainStyledAttributes.getColor(index, 0);
                obj = Integer.valueOf(integer);
                i4 = i6;
            }
        }
        if (str != null && obj != null) {
            hashMap.put(str, new a(str, i4, obj));
        }
        obtainStyledAttributes.recycle();
    }

    public final void b(Object obj) {
        switch (g.b(this.f3546a)) {
            case 0:
                this.f3547b = ((Integer) obj).intValue();
                break;
            case 1:
            case 6:
                this.c = ((Float) obj).floatValue();
                break;
            case 2:
            case 3:
                this.f3550f = ((Integer) obj).intValue();
                break;
            case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                this.f3548d = (String) obj;
                break;
            case 5:
                this.f3549e = ((Boolean) obj).booleanValue();
                break;
        }
    }
}
