package y;

import java.util.ArrayList;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final int[] f3903a;

    /* renamed from: b, reason: collision with root package name */
    public final float[] f3904b;

    public d(int i4, int i5) {
        this.f3903a = new int[]{i4, i5};
        this.f3904b = new float[]{0.0f, 1.0f};
    }

    public d(int i4, int i5, int i6) {
        this.f3903a = new int[]{i4, i5, i6};
        this.f3904b = new float[]{0.0f, 0.5f, 1.0f};
    }

    public d(ArrayList arrayList, ArrayList arrayList2) {
        int size = arrayList.size();
        this.f3903a = new int[size];
        this.f3904b = new float[size];
        for (int i4 = 0; i4 < size; i4++) {
            this.f3903a[i4] = ((Integer) arrayList.get(i4)).intValue();
            this.f3904b[i4] = ((Float) arrayList2.get(i4)).floatValue();
        }
    }
}
