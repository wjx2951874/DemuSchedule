package n3;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class k extends b {

    /* renamed from: b, reason: collision with root package name */
    public int f3208b;
    public final ArrayList c;

    /* renamed from: d, reason: collision with root package name */
    public b f3209d;

    /* renamed from: e, reason: collision with root package name */
    public int f3210e;

    public k() {
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        arrayList.add(new m(new q3.m()));
        arrayList.add(new m(new q3.f()));
        arrayList.add(new m(new q3.h()));
        arrayList.add(new m(new q3.j()));
        arrayList.add(new m(new q3.e()));
        arrayList.add(new m(new q3.d()));
        arrayList.add(new m(new q3.i()));
        arrayList.add(new m(new q3.n()));
        arrayList.add(new m(new q3.g()));
        arrayList.add(new m(new q3.l()));
        arrayList.add(new m(new q3.b()));
        q3.a aVar = new q3.a();
        h hVar = new h();
        m mVar = new m(aVar, false, hVar);
        m mVar2 = new m(aVar, true, hVar);
        hVar.f3200f = mVar;
        hVar.g = mVar2;
        arrayList.add(hVar);
        arrayList.add(mVar);
        arrayList.add(mVar2);
        e();
    }

    @Override // n3.b
    public final String a() {
        if (this.f3209d == null) {
            b();
            if (this.f3209d == null) {
                this.f3209d = (b) this.c.get(0);
            }
        }
        return this.f3209d.a();
    }

    @Override // n3.b
    public final float b() {
        int i4 = this.f3208b;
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
                    this.f3209d = bVar;
                    f4 = b4;
                }
            }
        }
        return f4;
    }

    @Override // n3.b
    public final int c() {
        return this.f3208b;
    }

    @Override // n3.b
    public final int d(byte[] bArr, int i4) {
        ByteBuffer allocate = ByteBuffer.allocate(i4);
        int i5 = i4 + 0;
        int i6 = 0;
        boolean z3 = false;
        int i7 = 0;
        while (true) {
            boolean z4 = true;
            if (i6 >= i5) {
                break;
            }
            byte b4 = bArr[i6];
            if ((b4 & 128) == 0) {
                int i8 = b4 & 255;
                if (i8 >= 65 && ((i8 <= 90 || i8 >= 97) && i8 <= 122)) {
                    z4 = false;
                }
                if (z4) {
                    if (!z3 || i6 <= i7) {
                        i7 = i6 + 1;
                    } else {
                        allocate.put(bArr, i7, i6 - i7);
                        allocate.put((byte) 32);
                        i7 = i6 + 1;
                        z3 = false;
                    }
                }
            } else {
                z3 = true;
            }
            i6++;
        }
        if (z3 && i6 > i7) {
            allocate.put(bArr, i7, i6 - i7);
        }
        if (allocate.position() != 0) {
            Iterator it = this.c.iterator();
            while (it.hasNext()) {
                b bVar = (b) it.next();
                if (bVar.f3174a) {
                    int d4 = bVar.d(allocate.array(), allocate.position());
                    int i9 = 2;
                    if (d4 == 2 || 0.99f == bVar.b()) {
                        this.f3209d = bVar;
                    } else {
                        i9 = 3;
                        if (d4 == 3) {
                            bVar.f3174a = false;
                            int i10 = this.f3210e - 1;
                            this.f3210e = i10;
                            if (i10 <= 0) {
                            }
                        } else {
                            continue;
                        }
                    }
                    this.f3208b = i9;
                    break;
                }
            }
        }
        return this.f3208b;
    }

    @Override // n3.b
    public final void e() {
        this.f3210e = 0;
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            bVar.e();
            bVar.f3174a = true;
            this.f3210e++;
        }
        this.f3209d = null;
        this.f3208b = 1;
    }
}
