package k2;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextPaint;
import android.util.Log;
import android.util.TypedValue;
import androidx.navigation.s;
import y.g;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final ColorStateList f2850a;

    /* renamed from: b, reason: collision with root package name */
    public final ColorStateList f2851b;
    public final String c;

    /* renamed from: d, reason: collision with root package name */
    public final int f2852d;

    /* renamed from: e, reason: collision with root package name */
    public final int f2853e;

    /* renamed from: f, reason: collision with root package name */
    public final float f2854f;
    public final float g;

    /* renamed from: h, reason: collision with root package name */
    public final float f2855h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f2856i;

    /* renamed from: j, reason: collision with root package name */
    public final float f2857j;

    /* renamed from: k, reason: collision with root package name */
    public float f2858k;

    /* renamed from: l, reason: collision with root package name */
    public final int f2859l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f2860m = false;

    /* renamed from: n, reason: collision with root package name */
    public Typeface f2861n;

    public class a extends g.a {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.activity.result.c f2862a;

        public a(androidx.activity.result.c cVar) {
            this.f2862a = cVar;
        }

        @Override // y.g.a
        public final void c(int i4) {
            d.this.f2860m = true;
            this.f2862a.i(i4);
        }

        @Override // y.g.a
        public final void d(Typeface typeface) {
            d dVar = d.this;
            dVar.f2861n = Typeface.create(typeface, dVar.f2852d);
            dVar.f2860m = true;
            this.f2862a.k(dVar.f2861n, false);
        }
    }

    public d(Context context, int i4) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i4, s.f1229w0);
        this.f2858k = obtainStyledAttributes.getDimension(0, 0.0f);
        this.f2850a = c.a(context, obtainStyledAttributes, 3);
        c.a(context, obtainStyledAttributes, 4);
        c.a(context, obtainStyledAttributes, 5);
        this.f2852d = obtainStyledAttributes.getInt(2, 0);
        this.f2853e = obtainStyledAttributes.getInt(1, 1);
        int i5 = obtainStyledAttributes.hasValue(12) ? 12 : 10;
        this.f2859l = obtainStyledAttributes.getResourceId(i5, 0);
        this.c = obtainStyledAttributes.getString(i5);
        obtainStyledAttributes.getBoolean(14, false);
        this.f2851b = c.a(context, obtainStyledAttributes, 6);
        this.f2854f = obtainStyledAttributes.getFloat(7, 0.0f);
        this.g = obtainStyledAttributes.getFloat(8, 0.0f);
        this.f2855h = obtainStyledAttributes.getFloat(9, 0.0f);
        obtainStyledAttributes.recycle();
        if (Build.VERSION.SDK_INT < 21) {
            this.f2856i = false;
            this.f2857j = 0.0f;
        } else {
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(i4, s.f1219p0);
            this.f2856i = obtainStyledAttributes2.hasValue(0);
            this.f2857j = obtainStyledAttributes2.getFloat(0, 0.0f);
            obtainStyledAttributes2.recycle();
        }
    }

    public final void a() {
        String str;
        Typeface typeface = this.f2861n;
        int i4 = this.f2852d;
        if (typeface == null && (str = this.c) != null) {
            this.f2861n = Typeface.create(str, i4);
        }
        if (this.f2861n == null) {
            int i5 = this.f2853e;
            this.f2861n = i5 != 1 ? i5 != 2 ? i5 != 3 ? Typeface.DEFAULT : Typeface.MONOSPACE : Typeface.SERIF : Typeface.SANS_SERIF;
            this.f2861n = Typeface.create(this.f2861n, i4);
        }
    }

    public final void b(Context context, androidx.activity.result.c cVar) {
        a();
        int i4 = this.f2859l;
        if (i4 == 0) {
            this.f2860m = true;
        }
        if (this.f2860m) {
            cVar.k(this.f2861n, true);
            return;
        }
        try {
            a aVar = new a(cVar);
            if (context.isRestricted()) {
                aVar.a(-4);
            } else {
                g.a(context, i4, new TypedValue(), 0, aVar, false);
            }
        } catch (Resources.NotFoundException unused) {
            this.f2860m = true;
            cVar.i(1);
        } catch (Exception e4) {
            Log.d("TextAppearance", "Error loading font " + this.c, e4);
            this.f2860m = true;
            cVar.i(-3);
        }
    }

    public final void c(Context context, TextPaint textPaint, androidx.activity.result.c cVar) {
        a();
        d(textPaint, this.f2861n);
        b(context, new e(this, textPaint, cVar));
        ColorStateList colorStateList = this.f2850a;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        ColorStateList colorStateList2 = this.f2851b;
        textPaint.setShadowLayer(this.f2855h, this.f2854f, this.g, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public final void d(TextPaint textPaint, Typeface typeface) {
        textPaint.setTypeface(typeface);
        int style = (typeface.getStyle() ^ (-1)) & this.f2852d;
        textPaint.setFakeBoldText((style & 1) != 0);
        textPaint.setTextSkewX((style & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f2858k);
        if (Build.VERSION.SDK_INT < 21 || !this.f2856i) {
            return;
        }
        textPaint.setLetterSpacing(this.f2857j);
    }
}
