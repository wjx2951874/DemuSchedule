package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.appcompat.widget.a0;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a1 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f427a;

    /* renamed from: b, reason: collision with root package name */
    public final TypedArray f428b;
    public TypedValue c;

    public a1(Context context, TypedArray typedArray) {
        this.f427a = context;
        this.f428b = typedArray;
    }

    public static a1 m(Context context, AttributeSet attributeSet, int[] iArr, int i4) {
        return new a1(context, context.obtainStyledAttributes(attributeSet, iArr, i4, 0));
    }

    public final boolean a(int i4, boolean z3) {
        return this.f428b.getBoolean(i4, z3);
    }

    public final ColorStateList b(int i4) {
        int resourceId;
        ColorStateList b4;
        TypedArray typedArray = this.f428b;
        return (!typedArray.hasValue(i4) || (resourceId = typedArray.getResourceId(i4, 0)) == 0 || (b4 = e.a.b(this.f427a, resourceId)) == null) ? typedArray.getColorStateList(i4) : b4;
    }

    public final int c(int i4, int i5) {
        return this.f428b.getDimensionPixelOffset(i4, i5);
    }

    public final int d(int i4, int i5) {
        return this.f428b.getDimensionPixelSize(i4, i5);
    }

    public final Drawable e(int i4) {
        int resourceId;
        TypedArray typedArray = this.f428b;
        return (!typedArray.hasValue(i4) || (resourceId = typedArray.getResourceId(i4, 0)) == 0) ? typedArray.getDrawable(i4) : e.a.c(this.f427a, resourceId);
    }

    public final Drawable f(int i4) {
        int resourceId;
        Drawable g;
        if (!this.f428b.hasValue(i4) || (resourceId = this.f428b.getResourceId(i4, 0)) == 0) {
            return null;
        }
        j a4 = j.a();
        Context context = this.f427a;
        synchronized (a4) {
            g = a4.f518a.g(context, resourceId, true);
        }
        return g;
    }

    public final Typeface g(int i4, int i5, a0.a aVar) {
        int resourceId = this.f428b.getResourceId(i4, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.c == null) {
            this.c = new TypedValue();
        }
        TypedValue typedValue = this.c;
        Context context = this.f427a;
        if (context.isRestricted()) {
            return null;
        }
        return y.g.a(context, resourceId, typedValue, i5, aVar, true);
    }

    public final int h(int i4, int i5) {
        return this.f428b.getInt(i4, i5);
    }

    public final int i(int i4, int i5) {
        return this.f428b.getResourceId(i4, i5);
    }

    public final String j(int i4) {
        return this.f428b.getString(i4);
    }

    public final CharSequence k(int i4) {
        return this.f428b.getText(i4);
    }

    public final boolean l(int i4) {
        return this.f428b.hasValue(i4);
    }

    public final void n() {
        this.f428b.recycle();
    }
}
