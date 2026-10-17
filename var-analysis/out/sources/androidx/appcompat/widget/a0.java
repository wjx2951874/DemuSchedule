package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.WeakHashMap;
import y.g;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    public final TextView f413a;

    /* renamed from: b, reason: collision with root package name */
    public y0 f414b;
    public y0 c;

    /* renamed from: d, reason: collision with root package name */
    public y0 f415d;

    /* renamed from: e, reason: collision with root package name */
    public y0 f416e;

    /* renamed from: f, reason: collision with root package name */
    public y0 f417f;
    public y0 g;

    /* renamed from: h, reason: collision with root package name */
    public y0 f418h;

    /* renamed from: i, reason: collision with root package name */
    public final d0 f419i;

    /* renamed from: j, reason: collision with root package name */
    public int f420j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f421k = -1;

    /* renamed from: l, reason: collision with root package name */
    public Typeface f422l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f423m;

    public class a extends g.a {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f424a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f425b;
        public final /* synthetic */ WeakReference c;

        public a(int i4, int i5, WeakReference weakReference) {
            this.f424a = i4;
            this.f425b = i5;
            this.c = weakReference;
        }

        @Override // y.g.a
        public final void c(int i4) {
        }

        @Override // y.g.a
        public final void d(Typeface typeface) {
            int i4;
            if (Build.VERSION.SDK_INT >= 28 && (i4 = this.f424a) != -1) {
                typeface = Typeface.create(typeface, i4, (this.f425b & 2) != 0);
            }
            a0 a0Var = a0.this;
            if (a0Var.f423m) {
                a0Var.f422l = typeface;
                TextView textView = (TextView) this.c.get();
                if (textView != null) {
                    WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
                    if (textView.isAttachedToWindow()) {
                        textView.post(new b0(textView, typeface, a0Var.f420j));
                    } else {
                        textView.setTypeface(typeface, a0Var.f420j);
                    }
                }
            }
        }
    }

    public a0(TextView textView) {
        this.f413a = textView;
        this.f419i = new d0(textView);
    }

    public static y0 c(Context context, j jVar, int i4) {
        ColorStateList i5;
        synchronized (jVar) {
            i5 = jVar.f518a.i(context, i4);
        }
        if (i5 == null) {
            return null;
        }
        y0 y0Var = new y0();
        y0Var.f641d = true;
        y0Var.f639a = i5;
        return y0Var;
    }

    public static void f(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 30 || inputConnection == null) {
            return;
        }
        CharSequence text = textView.getText();
        if (i4 >= 30) {
            editorInfo.setInitialSurroundingSubText(text, 0);
            return;
        }
        text.getClass();
        if (i4 >= 30) {
            editorInfo.setInitialSurroundingSubText(text, 0);
            return;
        }
        int i5 = editorInfo.initialSelStart;
        int i6 = editorInfo.initialSelEnd;
        int i7 = i5 > i6 ? i6 + 0 : i5 + 0;
        int i8 = i5 > i6 ? i5 - 0 : i6 + 0;
        int length = text.length();
        if (i7 >= 0 && i8 <= length) {
            int i9 = editorInfo.inputType & 4095;
            if (!(i9 == 129 || i9 == 225 || i9 == 18)) {
                if (length <= 2048) {
                    i0.b.a(editorInfo, text, i7, i8);
                    return;
                }
                int i10 = i8 - i7;
                int i11 = i10 > 1024 ? 0 : i10;
                int length2 = text.length() - i8;
                int i12 = 2048 - i11;
                double d4 = i12;
                Double.isNaN(d4);
                Double.isNaN(d4);
                Double.isNaN(d4);
                Double.isNaN(d4);
                Double.isNaN(d4);
                int min = Math.min(length2, i12 - Math.min(i7, (int) (d4 * 0.8d)));
                int min2 = Math.min(i7, i12 - min);
                int i13 = i7 - min2;
                if (Character.isLowSurrogate(text.charAt(i13))) {
                    i13++;
                    min2--;
                }
                if (Character.isHighSurrogate(text.charAt((i8 + min) - 1))) {
                    min--;
                }
                CharSequence concat = i11 != i10 ? TextUtils.concat(text.subSequence(i13, i13 + min2), text.subSequence(i8, min + i8)) : text.subSequence(i13, min2 + i11 + min + i13);
                int i14 = min2 + 0;
                i0.b.a(editorInfo, concat, i14, i11 + i14);
                return;
            }
        }
        i0.b.a(editorInfo, null, 0, 0);
    }

    public final void a(Drawable drawable, y0 y0Var) {
        if (drawable == null || y0Var == null) {
            return;
        }
        j.e(drawable, y0Var, this.f413a.getDrawableState());
    }

    public final void b() {
        y0 y0Var = this.f414b;
        TextView textView = this.f413a;
        if (y0Var != null || this.c != null || this.f415d != null || this.f416e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            a(compoundDrawables[0], this.f414b);
            a(compoundDrawables[1], this.c);
            a(compoundDrawables[2], this.f415d);
            a(compoundDrawables[3], this.f416e);
        }
        if (this.f417f == null && this.g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f417f);
        a(compoundDrawablesRelative[2], this.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00fa  */
    @android.annotation.SuppressLint({"NewApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(android.util.AttributeSet r28, int r29) {
        /*
            Method dump skipped, instructions count: 1091
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.a0.d(android.util.AttributeSet, int):void");
    }

    public final void e(Context context, int i4) {
        String j4;
        ColorStateList b4;
        ColorStateList b5;
        ColorStateList b6;
        a1 a1Var = new a1(context, context.obtainStyledAttributes(i4, androidx.navigation.s.E));
        boolean l4 = a1Var.l(14);
        TextView textView = this.f413a;
        if (l4) {
            textView.setAllCaps(a1Var.a(14, false));
        }
        int i5 = Build.VERSION.SDK_INT;
        if (i5 < 23) {
            if (a1Var.l(3) && (b6 = a1Var.b(3)) != null) {
                textView.setTextColor(b6);
            }
            if (a1Var.l(5) && (b5 = a1Var.b(5)) != null) {
                textView.setLinkTextColor(b5);
            }
            if (a1Var.l(4) && (b4 = a1Var.b(4)) != null) {
                textView.setHintTextColor(b4);
            }
        }
        if (a1Var.l(0) && a1Var.d(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        j(context, a1Var);
        if (i5 >= 26 && a1Var.l(13) && (j4 = a1Var.j(13)) != null) {
            textView.setFontVariationSettings(j4);
        }
        a1Var.n();
        Typeface typeface = this.f422l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.f420j);
        }
    }

    public final void g(int i4, int i5, int i6, int i7) {
        d0 d0Var = this.f419i;
        if (d0Var.i()) {
            DisplayMetrics displayMetrics = d0Var.f468j.getResources().getDisplayMetrics();
            d0Var.j(TypedValue.applyDimension(i7, i4, displayMetrics), TypedValue.applyDimension(i7, i5, displayMetrics), TypedValue.applyDimension(i7, i6, displayMetrics));
            if (d0Var.g()) {
                d0Var.a();
            }
        }
    }

    public final void h(int[] iArr, int i4) {
        d0 d0Var = this.f419i;
        if (d0Var.i()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArr2 = new int[length];
                if (i4 == 0) {
                    iArr2 = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = d0Var.f468j.getResources().getDisplayMetrics();
                    for (int i5 = 0; i5 < length; i5++) {
                        iArr2[i5] = Math.round(TypedValue.applyDimension(i4, iArr[i5], displayMetrics));
                    }
                }
                d0Var.f465f = d0.b(iArr2);
                if (!d0Var.h()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                d0Var.g = false;
            }
            if (d0Var.g()) {
                d0Var.a();
            }
        }
    }

    public final void i(int i4) {
        d0 d0Var = this.f419i;
        if (d0Var.i()) {
            if (i4 == 0) {
                d0Var.f461a = 0;
                d0Var.f463d = -1.0f;
                d0Var.f464e = -1.0f;
                d0Var.c = -1.0f;
                d0Var.f465f = new int[0];
                d0Var.f462b = false;
                return;
            }
            if (i4 != 1) {
                throw new IllegalArgumentException("Unknown auto-size text type: " + i4);
            }
            DisplayMetrics displayMetrics = d0Var.f468j.getResources().getDisplayMetrics();
            d0Var.j(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (d0Var.g()) {
                d0Var.a();
            }
        }
    }

    public final void j(Context context, a1 a1Var) {
        String j4;
        Typeface create;
        Typeface typeface;
        this.f420j = a1Var.h(2, this.f420j);
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 28) {
            int h4 = a1Var.h(11, -1);
            this.f421k = h4;
            if (h4 != -1) {
                this.f420j = (this.f420j & 2) | 0;
            }
        }
        if (!a1Var.l(10) && !a1Var.l(12)) {
            if (a1Var.l(1)) {
                this.f423m = false;
                int h5 = a1Var.h(1, 1);
                if (h5 == 1) {
                    typeface = Typeface.SANS_SERIF;
                } else if (h5 == 2) {
                    typeface = Typeface.SERIF;
                } else if (h5 != 3) {
                    return;
                } else {
                    typeface = Typeface.MONOSPACE;
                }
                this.f422l = typeface;
                return;
            }
            return;
        }
        this.f422l = null;
        int i5 = a1Var.l(12) ? 12 : 10;
        int i6 = this.f421k;
        int i7 = this.f420j;
        if (!context.isRestricted()) {
            try {
                Typeface g = a1Var.g(i5, this.f420j, new a(i6, i7, new WeakReference(this.f413a)));
                if (g != null) {
                    if (i4 >= 28 && this.f421k != -1) {
                        g = Typeface.create(Typeface.create(g, 0), this.f421k, (this.f420j & 2) != 0);
                    }
                    this.f422l = g;
                }
                this.f423m = this.f422l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f422l != null || (j4 = a1Var.j(i5)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f421k == -1) {
            create = Typeface.create(j4, this.f420j);
        } else {
            create = Typeface.create(Typeface.create(j4, 0), this.f421k, (this.f420j & 2) != 0);
        }
        this.f422l = create;
    }
}
