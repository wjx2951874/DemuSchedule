package v1;

import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.view.menu.h;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.m;
import i2.k;
import java.lang.ref.WeakReference;
import s1.a;
import u0.p;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class f implements j {
    public e c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f3816d = false;

    /* renamed from: e, reason: collision with root package name */
    public int f3817e;

    public static class a implements Parcelable {
        public static final Parcelable.Creator<a> CREATOR = new C0069a();
        public int c;

        /* renamed from: d, reason: collision with root package name */
        public i2.g f3818d;

        /* renamed from: v1.f$a$a, reason: collision with other inner class name */
        public static class C0069a implements Parcelable.Creator<a> {
            @Override // android.os.Parcelable.Creator
            public final a createFromParcel(Parcel parcel) {
                return new a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final a[] newArray(int i4) {
                return new a[i4];
            }
        }

        public a() {
        }

        public a(Parcel parcel) {
            this.c = parcel.readInt();
            this.f3818d = (i2.g) parcel.readParcelable(a.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i4) {
            parcel.writeInt(this.c);
            parcel.writeParcelable(this.f3818d, 0);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final void a(androidx.appcompat.view.menu.f fVar, boolean z3) {
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean c(h hVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public final Parcelable e() {
        a aVar = new a();
        aVar.c = this.c.getSelectedItemId();
        SparseArray<s1.a> badgeDrawables = this.c.getBadgeDrawables();
        i2.g gVar = new i2.g();
        for (int i4 = 0; i4 < badgeDrawables.size(); i4++) {
            int keyAt = badgeDrawables.keyAt(i4);
            s1.a valueAt = badgeDrawables.valueAt(i4);
            if (valueAt == null) {
                throw new IllegalArgumentException("badgeDrawable cannot be null");
            }
            gVar.put(keyAt, valueAt.f3566j);
        }
        aVar.f3818d = gVar;
        return aVar;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void g(Context context, androidx.appcompat.view.menu.f fVar) {
        this.c.B = fVar;
    }

    @Override // androidx.appcompat.view.menu.j
    public final int getId() {
        return this.f3817e;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void h(Parcelable parcelable) {
        int i4;
        boolean z3;
        int max;
        if (parcelable instanceof a) {
            e eVar = this.c;
            a aVar = (a) parcelable;
            int i5 = aVar.c;
            int size = eVar.B.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size) {
                    break;
                }
                MenuItem item = eVar.B.getItem(i6);
                if (i5 == item.getItemId()) {
                    eVar.o = i5;
                    eVar.f3807p = i6;
                    item.setChecked(true);
                    break;
                }
                i6++;
            }
            Context context = this.c.getContext();
            i2.g gVar = aVar.f3818d;
            SparseArray<s1.a> sparseArray = new SparseArray<>(gVar.size());
            for (int i7 = 0; i7 < gVar.size(); i7++) {
                int keyAt = gVar.keyAt(i7);
                a.C0064a c0064a = (a.C0064a) gVar.valueAt(i7);
                if (c0064a == null) {
                    throw new IllegalArgumentException("BadgeDrawable's savedState cannot be null");
                }
                s1.a aVar2 = new s1.a(context);
                int i8 = c0064a.g;
                a.C0064a c0064a2 = aVar2.f3566j;
                int i9 = c0064a2.g;
                k kVar = aVar2.f3562e;
                if (i9 != i8) {
                    c0064a2.g = i8;
                    i4 = keyAt;
                    double d4 = i8;
                    Double.isNaN(d4);
                    Double.isNaN(d4);
                    Double.isNaN(d4);
                    Double.isNaN(d4);
                    Double.isNaN(d4);
                    Double.isNaN(d4);
                    Double.isNaN(d4);
                    aVar2.f3569m = ((int) Math.pow(10.0d, d4 - 1.0d)) - 1;
                    z3 = true;
                    kVar.f2733d = true;
                    aVar2.g();
                    aVar2.invalidateSelf();
                    c0064a = c0064a;
                } else {
                    i4 = keyAt;
                    z3 = true;
                }
                int i10 = c0064a.f3576f;
                if (i10 != -1 && c0064a2.f3576f != (max = Math.max(0, i10))) {
                    c0064a2.f3576f = max;
                    kVar.f2733d = z3;
                    aVar2.g();
                    aVar2.invalidateSelf();
                }
                int i11 = c0064a.c;
                c0064a2.c = i11;
                ColorStateList valueOf = ColorStateList.valueOf(i11);
                n2.f fVar = aVar2.f3561d;
                if (fVar.c.c != valueOf) {
                    fVar.j(valueOf);
                    aVar2.invalidateSelf();
                }
                int i12 = c0064a.f3574d;
                c0064a2.f3574d = i12;
                if (kVar.f2731a.getColor() != i12) {
                    kVar.f2731a.setColor(i12);
                    aVar2.invalidateSelf();
                }
                int i13 = c0064a.f3580k;
                if (c0064a2.f3580k != i13) {
                    c0064a2.f3580k = i13;
                    WeakReference<View> weakReference = aVar2.f3572q;
                    if (weakReference != null && weakReference.get() != null) {
                        View view = aVar2.f3572q.get();
                        WeakReference<FrameLayout> weakReference2 = aVar2.f3573r;
                        aVar2.f(view, weakReference2 != null ? weakReference2.get() : null);
                    }
                }
                c0064a2.f3582m = c0064a.f3582m;
                aVar2.g();
                c0064a2.f3583n = c0064a.f3583n;
                aVar2.g();
                boolean z4 = c0064a.f3581l;
                aVar2.setVisible(z4, false);
                c0064a2.f3581l = z4;
                sparseArray.put(i4, aVar2);
            }
            this.c.setBadgeDrawables(sparseArray);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean j(h hVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean l(m mVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void m(boolean z3) {
        if (this.f3816d) {
            return;
        }
        if (z3) {
            this.c.a();
            return;
        }
        e eVar = this.c;
        androidx.appcompat.view.menu.f fVar = eVar.B;
        if (fVar == null || eVar.f3806n == null) {
            return;
        }
        int size = fVar.size();
        if (size != eVar.f3806n.length) {
            eVar.a();
            return;
        }
        int i4 = eVar.o;
        for (int i5 = 0; i5 < size; i5++) {
            MenuItem item = eVar.B.getItem(i5);
            if (item.isChecked()) {
                eVar.o = item.getItemId();
                eVar.f3807p = i5;
            }
        }
        if (i4 != eVar.o) {
            p.a(eVar, eVar.c);
        }
        int i6 = eVar.f3805m;
        boolean z4 = i6 != -1 ? i6 == 0 : eVar.B.l().size() > 3;
        for (int i7 = 0; i7 < size; i7++) {
            eVar.A.f3816d = true;
            eVar.f3806n[i7].setLabelVisibilityMode(eVar.f3805m);
            eVar.f3806n[i7].setShifting(z4);
            eVar.f3806n[i7].b((h) eVar.B.getItem(i7));
            eVar.A.f3816d = false;
        }
    }
}
