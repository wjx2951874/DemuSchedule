package n3;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class j extends b {

    /* renamed from: b, reason: collision with root package name */
    public int f3205b;
    public final ArrayList c;

    /* renamed from: d, reason: collision with root package name */
    public b f3206d;

    /* renamed from: e, reason: collision with root package name */
    public int f3207e;

    public j() {
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        arrayList.add(new g());
        arrayList.add(new n());
        arrayList.add(new a());
        arrayList.add(new l());
        arrayList.add(new c());
        arrayList.add(new d());
        arrayList.add(new e());
        e();
    }

    @Override // n3.b
    public final String a() {
        if (this.f3206d == null) {
            b();
            if (this.f3206d == null) {
                this.f3206d = (b) this.c.get(0);
            }
        }
        return this.f3206d.a();
    }

    @Override // n3.b
    public final float b() {
        int i4 = this.f3205b;
        if (i4 == 2) {
            return 0.99f;
        }
        if (i4 == 3) {
            return 0.01f;
        }
        Iterator it = this.c.iterator();
        float f4 = 0.0f;
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (bVar.f3174a) {
                float b4 = bVar.b();
                if (f4 < b4) {
                    this.f3206d = bVar;
                    f4 = b4;
                }
            }
        }
        return f4;
    }

    @Override // n3.b
    public final int c() {
        return this.f3205b;
    }

    @Override // n3.b
    public final int d(byte[] bArr, int i4) {
        byte[] bArr2 = new byte[i4];
        int i5 = i4 + 0;
        boolean z3 = true;
        int i6 = 0;
        for (int i7 = 0; i7 < i5; i7++) {
            byte b4 = bArr[i7];
            if ((b4 & 128) != 0) {
                bArr2[i6] = b4;
                i6++;
                z3 = true;
            } else if (z3) {
                bArr2[i6] = b4;
                i6++;
                z3 = false;
            }
        }
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (bVar.f3174a) {
                int d4 = bVar.d(bArr2, i6);
                int i8 = 2;
                if (d4 == 2 || 0.99f == bVar.b()) {
                    this.f3206d = bVar;
                } else {
                    i8 = 3;
                    if (d4 == 3) {
                        bVar.f3174a = false;
                        int i9 = this.f3207e - 1;
                        this.f3207e = i9;
                        if (i9 <= 0) {
                        }
                    } else {
                        continue;
                    }
                }
                this.f3205b = i8;
                break;
            }
        }
        return this.f3205b;
    }

    @Override // n3.b
    public final void e() {
        this.f3207e = 0;
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            bVar.e();
            bVar.f3174a = true;
            this.f3207e++;
        }
        this.f3206d = null;
        this.f3205b = 1;
    }
}
