package p2;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import n.h;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a extends l0.a {
    public static final Parcelable.Creator<a> CREATOR = new C0061a();

    /* renamed from: e, reason: collision with root package name */
    public final h<String, Bundle> f3291e;

    /* renamed from: p2.a$a, reason: collision with other inner class name */
    public static class C0061a implements Parcelable.ClassLoaderCreator<a> {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return new a(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i4) {
            return new a[i4];
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        public final a createFromParcel(Parcel parcel, ClassLoader classLoader) {
            return new a(parcel, classLoader);
        }
    }

    public a() {
        throw null;
    }

    public a(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int readInt = parcel.readInt();
        String[] strArr = new String[readInt];
        parcel.readStringArray(strArr);
        Bundle[] bundleArr = new Bundle[readInt];
        parcel.readTypedArray(bundleArr, Bundle.CREATOR);
        this.f3291e = new h<>(readInt);
        for (int i4 = 0; i4 < readInt; i4++) {
            this.f3291e.put(strArr[i4], bundleArr[i4]);
        }
    }

    public final String toString() {
        return "ExtendableSavedState{" + Integer.toHexString(System.identityHashCode(this)) + " states=" + this.f3291e + "}";
    }

    @Override // l0.a, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeParcelable(this.c, i4);
        h<String, Bundle> hVar = this.f3291e;
        int i5 = hVar.f3071e;
        parcel.writeInt(i5);
        String[] strArr = new String[i5];
        Bundle[] bundleArr = new Bundle[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            strArr[i6] = hVar.h(i6);
            bundleArr[i6] = hVar.j(i6);
        }
        parcel.writeStringArray(strArr);
        parcel.writeTypedArray(bundleArr, 0);
    }
}
