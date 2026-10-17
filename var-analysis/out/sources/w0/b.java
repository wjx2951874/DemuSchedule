package w0;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import java.lang.reflect.Method;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b extends a {

    /* renamed from: d, reason: collision with root package name */
    public final SparseIntArray f3857d;

    /* renamed from: e, reason: collision with root package name */
    public final Parcel f3858e;

    /* renamed from: f, reason: collision with root package name */
    public final int f3859f;
    public final int g;

    /* renamed from: h, reason: collision with root package name */
    public final String f3860h;

    /* renamed from: i, reason: collision with root package name */
    public int f3861i;

    /* renamed from: j, reason: collision with root package name */
    public int f3862j;

    /* renamed from: k, reason: collision with root package name */
    public int f3863k;

    public b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new n.b(), new n.b(), new n.b());
    }

    public b(Parcel parcel, int i4, int i5, String str, n.b<String, Method> bVar, n.b<String, Method> bVar2, n.b<String, Class> bVar3) {
        super(bVar, bVar2, bVar3);
        this.f3857d = new SparseIntArray();
        this.f3861i = -1;
        this.f3863k = -1;
        this.f3858e = parcel;
        this.f3859f = i4;
        this.g = i5;
        this.f3862j = i4;
        this.f3860h = str;
    }

    @Override // w0.a
    public final b a() {
        Parcel parcel = this.f3858e;
        int dataPosition = parcel.dataPosition();
        int i4 = this.f3862j;
        if (i4 == this.f3859f) {
            i4 = this.g;
        }
        return new b(parcel, dataPosition, i4, this.f3860h + "  ", this.f3855a, this.f3856b, this.c);
    }

    @Override // w0.a
    public final boolean e() {
        return this.f3858e.readInt() != 0;
    }

    @Override // w0.a
    public final byte[] g() {
        Parcel parcel = this.f3858e;
        int readInt = parcel.readInt();
        if (readInt < 0) {
            return null;
        }
        byte[] bArr = new byte[readInt];
        parcel.readByteArray(bArr);
        return bArr;
    }

    @Override // w0.a
    public final CharSequence h() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f3858e);
    }

    @Override // w0.a
    public final boolean i(int i4) {
        while (this.f3862j < this.g) {
            int i5 = this.f3863k;
            if (i5 == i4) {
                return true;
            }
            if (String.valueOf(i5).compareTo(String.valueOf(i4)) > 0) {
                return false;
            }
            int i6 = this.f3862j;
            Parcel parcel = this.f3858e;
            parcel.setDataPosition(i6);
            int readInt = parcel.readInt();
            this.f3863k = parcel.readInt();
            this.f3862j += readInt;
        }
        return this.f3863k == i4;
    }

    @Override // w0.a
    public final int j() {
        return this.f3858e.readInt();
    }

    @Override // w0.a
    public final <T extends Parcelable> T k() {
        return (T) this.f3858e.readParcelable(b.class.getClassLoader());
    }

    @Override // w0.a
    public final String l() {
        return this.f3858e.readString();
    }

    @Override // w0.a
    public final void n(int i4) {
        v();
        this.f3861i = i4;
        this.f3857d.put(i4, this.f3858e.dataPosition());
        r(0);
        r(i4);
    }

    @Override // w0.a
    public final void o(boolean z3) {
        this.f3858e.writeInt(z3 ? 1 : 0);
    }

    @Override // w0.a
    public final void p(byte[] bArr) {
        Parcel parcel = this.f3858e;
        if (bArr == null) {
            parcel.writeInt(-1);
        } else {
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
    }

    @Override // w0.a
    public final void q(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f3858e, 0);
    }

    @Override // w0.a
    public final void r(int i4) {
        this.f3858e.writeInt(i4);
    }

    @Override // w0.a
    public final void s(Parcelable parcelable) {
        this.f3858e.writeParcelable(parcelable, 0);
    }

    @Override // w0.a
    public final void t(String str) {
        this.f3858e.writeString(str);
    }

    public final void v() {
        int i4 = this.f3861i;
        if (i4 >= 0) {
            int i5 = this.f3857d.get(i4);
            Parcel parcel = this.f3858e;
            int dataPosition = parcel.dataPosition();
            parcel.setDataPosition(i5);
            parcel.writeInt(dataPosition - i5);
            parcel.setDataPosition(dataPosition);
        }
    }
}
