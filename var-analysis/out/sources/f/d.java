package f;

import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.StateSet;
import f.b;

@SuppressLint({"RestrictedAPI"})
/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class d extends b {

    /* renamed from: p, reason: collision with root package name */
    public a f2426p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f2427q;

    public static class a extends b.c {
        public int[][] H;

        public a(a aVar, d dVar, Resources resources) {
            super(aVar, dVar, resources);
            if (aVar != null) {
                this.H = aVar.H;
            } else {
                this.H = new int[this.g.length][];
            }
        }

        @Override // f.b.c
        public void e() {
            int[][] iArr = this.H;
            int[][] iArr2 = new int[iArr.length][];
            for (int length = iArr.length - 1; length >= 0; length--) {
                int[] iArr3 = this.H[length];
                iArr2[length] = iArr3 != null ? (int[]) iArr3.clone() : null;
            }
            this.H = iArr2;
        }

        public final int f(int[] iArr) {
            int[][] iArr2 = this.H;
            int i4 = this.f2410h;
            for (int i5 = 0; i5 < i4; i5++) {
                if (StateSet.stateSetMatches(iArr2[i5], iArr)) {
                    return i5;
                }
            }
            return -1;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new d(this, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new d(this, resources);
        }
    }

    public d() {
    }

    public d(a aVar, Resources resources) {
        e(new a(aVar, this, resources));
        onStateChange(getState());
    }

    @Override // f.b, android.graphics.drawable.Drawable
    public final void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
        onStateChange(getState());
    }

    @Override // f.b
    public void e(b.c cVar) {
        this.c = cVar;
        int i4 = this.f2399i;
        if (i4 >= 0) {
            Drawable d4 = cVar.d(i4);
            this.f2396e = d4;
            if (d4 != null) {
                c(d4);
            }
        }
        this.f2397f = null;
        if (cVar instanceof a) {
            this.f2426p = (a) cVar;
        }
    }

    @Override // f.b
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public a b() {
        return new a(this.f2426p, this, null);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // f.b, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f2427q) {
            super.mutate();
            this.f2426p.e();
            this.f2427q = true;
        }
        return this;
    }

    @Override // f.b, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean onStateChange = super.onStateChange(iArr);
        int f4 = this.f2426p.f(iArr);
        if (f4 < 0) {
            f4 = this.f2426p.f(StateSet.WILD_CARD);
        }
        return d(f4) || onStateChange;
    }
}
