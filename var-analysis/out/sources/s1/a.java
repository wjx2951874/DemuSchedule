package s1;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.navigation.s;
import i2.k;
import i2.n;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import k2.c;
import k2.d;
import n2.f;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a extends Drawable implements k.b {
    public final WeakReference<Context> c;

    /* renamed from: d, reason: collision with root package name */
    public final f f3561d;

    /* renamed from: e, reason: collision with root package name */
    public final k f3562e;

    /* renamed from: f, reason: collision with root package name */
    public final Rect f3563f;
    public final float g;

    /* renamed from: h, reason: collision with root package name */
    public final float f3564h;

    /* renamed from: i, reason: collision with root package name */
    public final float f3565i;

    /* renamed from: j, reason: collision with root package name */
    public final C0064a f3566j;

    /* renamed from: k, reason: collision with root package name */
    public float f3567k;

    /* renamed from: l, reason: collision with root package name */
    public float f3568l;

    /* renamed from: m, reason: collision with root package name */
    public int f3569m;

    /* renamed from: n, reason: collision with root package name */
    public float f3570n;
    public float o;

    /* renamed from: p, reason: collision with root package name */
    public float f3571p;

    /* renamed from: q, reason: collision with root package name */
    public WeakReference<View> f3572q;

    /* renamed from: r, reason: collision with root package name */
    public WeakReference<FrameLayout> f3573r;

    /* renamed from: s1.a$a, reason: collision with other inner class name */
    public static final class C0064a implements Parcelable {
        public static final Parcelable.Creator<C0064a> CREATOR = new C0065a();
        public int c;

        /* renamed from: d, reason: collision with root package name */
        public int f3574d;

        /* renamed from: e, reason: collision with root package name */
        public int f3575e;

        /* renamed from: f, reason: collision with root package name */
        public int f3576f;
        public int g;

        /* renamed from: h, reason: collision with root package name */
        public final String f3577h;

        /* renamed from: i, reason: collision with root package name */
        public final int f3578i;

        /* renamed from: j, reason: collision with root package name */
        public final int f3579j;

        /* renamed from: k, reason: collision with root package name */
        public int f3580k;

        /* renamed from: l, reason: collision with root package name */
        public boolean f3581l;

        /* renamed from: m, reason: collision with root package name */
        public int f3582m;

        /* renamed from: n, reason: collision with root package name */
        public int f3583n;

        /* renamed from: s1.a$a$a, reason: collision with other inner class name */
        public static class C0065a implements Parcelable.Creator<C0064a> {
            @Override // android.os.Parcelable.Creator
            public final C0064a createFromParcel(Parcel parcel) {
                return new C0064a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final C0064a[] newArray(int i4) {
                return new C0064a[i4];
            }
        }

        public C0064a(Context context) {
            this.f3575e = 255;
            this.f3576f = -1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(2131820911, s.f1229w0);
            obtainStyledAttributes.getDimension(0, 0.0f);
            ColorStateList a4 = c.a(context, obtainStyledAttributes, 3);
            c.a(context, obtainStyledAttributes, 4);
            c.a(context, obtainStyledAttributes, 5);
            obtainStyledAttributes.getInt(2, 0);
            obtainStyledAttributes.getInt(1, 1);
            int i4 = obtainStyledAttributes.hasValue(12) ? 12 : 10;
            obtainStyledAttributes.getResourceId(i4, 0);
            obtainStyledAttributes.getString(i4);
            obtainStyledAttributes.getBoolean(14, false);
            c.a(context, obtainStyledAttributes, 6);
            obtainStyledAttributes.getFloat(7, 0.0f);
            obtainStyledAttributes.getFloat(8, 0.0f);
            obtainStyledAttributes.getFloat(9, 0.0f);
            obtainStyledAttributes.recycle();
            if (Build.VERSION.SDK_INT >= 21) {
                TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(2131820911, s.f1219p0);
                obtainStyledAttributes2.hasValue(0);
                obtainStyledAttributes2.getFloat(0, 0.0f);
                obtainStyledAttributes2.recycle();
            }
            this.f3574d = a4.getDefaultColor();
            this.f3577h = context.getString(2131755070);
            this.f3578i = 2131689472;
            this.f3579j = 2131755072;
            this.f3581l = true;
        }

        public C0064a(Parcel parcel) {
            this.f3575e = 255;
            this.f3576f = -1;
            this.c = parcel.readInt();
            this.f3574d = parcel.readInt();
            this.f3575e = parcel.readInt();
            this.f3576f = parcel.readInt();
            this.g = parcel.readInt();
            this.f3577h = parcel.readString();
            this.f3578i = parcel.readInt();
            this.f3580k = parcel.readInt();
            this.f3582m = parcel.readInt();
            this.f3583n = parcel.readInt();
            this.f3581l = parcel.readInt() != 0;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i4) {
            parcel.writeInt(this.c);
            parcel.writeInt(this.f3574d);
            parcel.writeInt(this.f3575e);
            parcel.writeInt(this.f3576f);
            parcel.writeInt(this.g);
            parcel.writeString(this.f3577h.toString());
            parcel.writeInt(this.f3578i);
            parcel.writeInt(this.f3580k);
            parcel.writeInt(this.f3582m);
            parcel.writeInt(this.f3583n);
            parcel.writeInt(this.f3581l ? 1 : 0);
        }
    }

    public a(Context context) {
        d dVar;
        Context context2;
        WeakReference<Context> weakReference = new WeakReference<>(context);
        this.c = weakReference;
        n.c(context, n.f2738b, "Theme.MaterialComponents");
        Resources resources = context.getResources();
        this.f3563f = new Rect();
        this.f3561d = new f();
        this.g = resources.getDimensionPixelSize(2131099844);
        this.f3565i = resources.getDimensionPixelSize(2131099843);
        this.f3564h = resources.getDimensionPixelSize(2131099849);
        k kVar = new k(this);
        this.f3562e = kVar;
        kVar.f2731a.setTextAlign(Paint.Align.CENTER);
        this.f3566j = new C0064a(context);
        Context context3 = weakReference.get();
        if (context3 == null || kVar.f2735f == (dVar = new d(context3, 2131820911)) || (context2 = weakReference.get()) == null) {
            return;
        }
        kVar.b(dVar, context2);
        g();
    }

    @Override // i2.k.b
    public final void a() {
        invalidateSelf();
    }

    public final String b() {
        if (d() <= this.f3569m) {
            return NumberFormat.getInstance().format(d());
        }
        Context context = this.c.get();
        return context == null ? "" : context.getString(2131755073, Integer.valueOf(this.f3569m), "+");
    }

    public final FrameLayout c() {
        WeakReference<FrameLayout> weakReference = this.f3573r;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final int d() {
        if (e()) {
            return this.f3566j.f3576f;
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (getBounds().isEmpty() || this.f3566j.f3575e == 0 || !isVisible()) {
            return;
        }
        this.f3561d.draw(canvas);
        if (e()) {
            Rect rect = new Rect();
            String b4 = b();
            k kVar = this.f3562e;
            kVar.f2731a.getTextBounds(b4, 0, b4.length(), rect);
            canvas.drawText(b4, this.f3567k, this.f3568l + (rect.height() / 2), kVar.f2731a);
        }
    }

    public final boolean e() {
        return this.f3566j.f3576f != -1;
    }

    public final void f(View view, FrameLayout frameLayout) {
        this.f3572q = new WeakReference<>(view);
        this.f3573r = new WeakReference<>(frameLayout);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        g();
        invalidateSelf();
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b4, code lost:
    
        if (r1.getLayoutDirection() == 0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00bf, code lost:
    
        r1 = ((r5.left - r10.o) + r0) + r2.f3582m;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00cc, code lost:
    
        r1 = ((r5.right + r10.o) - r0) - r2.f3582m;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00bd, code lost:
    
        if (r1.getLayoutDirection() == 0) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g() {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s1.a.g():void");
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f3566j.f3575e;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f3563f.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f3563f.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return false;
    }

    @Override // android.graphics.drawable.Drawable, i2.k.b
    public final boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i4) {
        this.f3566j.f3575e = i4;
        this.f3562e.f2731a.setAlpha(i4);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
