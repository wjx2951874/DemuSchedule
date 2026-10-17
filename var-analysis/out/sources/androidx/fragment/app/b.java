package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.fragment.app.h0;
import java.util.ArrayList;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();
    public final int[] c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList<String> f855d;

    /* renamed from: e, reason: collision with root package name */
    public final int[] f856e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f857f;
    public final int g;

    /* renamed from: h, reason: collision with root package name */
    public final String f858h;

    /* renamed from: i, reason: collision with root package name */
    public final int f859i;

    /* renamed from: j, reason: collision with root package name */
    public final int f860j;

    /* renamed from: k, reason: collision with root package name */
    public final CharSequence f861k;

    /* renamed from: l, reason: collision with root package name */
    public final int f862l;

    /* renamed from: m, reason: collision with root package name */
    public final CharSequence f863m;

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList<String> f864n;
    public final ArrayList<String> o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f865p;

    public class a implements Parcelable.Creator<b> {
        @Override // android.os.Parcelable.Creator
        public final b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final b[] newArray(int i4) {
            return new b[i4];
        }
    }

    public b(Parcel parcel) {
        this.c = parcel.createIntArray();
        this.f855d = parcel.createStringArrayList();
        this.f856e = parcel.createIntArray();
        this.f857f = parcel.createIntArray();
        this.g = parcel.readInt();
        this.f858h = parcel.readString();
        this.f859i = parcel.readInt();
        this.f860j = parcel.readInt();
        this.f861k = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f862l = parcel.readInt();
        this.f863m = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f864n = parcel.createStringArrayList();
        this.o = parcel.createStringArrayList();
        this.f865p = parcel.readInt() != 0;
    }

    public b(androidx.fragment.app.a aVar) {
        int size = aVar.f907a.size();
        this.c = new int[size * 5];
        if (!aVar.g) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f855d = new ArrayList<>(size);
        this.f856e = new int[size];
        this.f857f = new int[size];
        int i4 = 0;
        int i5 = 0;
        while (i4 < size) {
            h0.a aVar2 = aVar.f907a.get(i4);
            int i6 = i5 + 1;
            this.c[i5] = aVar2.f920a;
            ArrayList<String> arrayList = this.f855d;
            n nVar = aVar2.f921b;
            arrayList.add(nVar != null ? nVar.g : null);
            int[] iArr = this.c;
            int i7 = i6 + 1;
            iArr[i6] = aVar2.c;
            int i8 = i7 + 1;
            iArr[i7] = aVar2.f922d;
            int i9 = i8 + 1;
            iArr[i8] = aVar2.f923e;
            iArr[i9] = aVar2.f924f;
            this.f856e[i4] = aVar2.g.ordinal();
            this.f857f[i4] = aVar2.f925h.ordinal();
            i4++;
            i5 = i9 + 1;
        }
        this.g = aVar.f911f;
        this.f858h = aVar.f913i;
        this.f859i = aVar.f854s;
        this.f860j = aVar.f914j;
        this.f861k = aVar.f915k;
        this.f862l = aVar.f916l;
        this.f863m = aVar.f917m;
        this.f864n = aVar.f918n;
        this.o = aVar.o;
        this.f865p = aVar.f919p;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeIntArray(this.c);
        parcel.writeStringList(this.f855d);
        parcel.writeIntArray(this.f856e);
        parcel.writeIntArray(this.f857f);
        parcel.writeInt(this.g);
        parcel.writeString(this.f858h);
        parcel.writeInt(this.f859i);
        parcel.writeInt(this.f860j);
        TextUtils.writeToParcel(this.f861k, parcel, 0);
        parcel.writeInt(this.f862l);
        TextUtils.writeToParcel(this.f863m, parcel, 0);
        parcel.writeStringList(this.f864n);
        parcel.writeStringList(this.o);
        parcel.writeInt(this.f865p ? 1 : 0);
    }
}
