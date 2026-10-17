package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.os.Trace;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class m implements Runnable {
    public static final ThreadLocal<m> g = new ThreadLocal<>();

    /* renamed from: h, reason: collision with root package name */
    public static final a f1520h = new a();

    /* renamed from: d, reason: collision with root package name */
    public long f1521d;

    /* renamed from: e, reason: collision with root package name */
    public long f1522e;
    public final ArrayList<RecyclerView> c = new ArrayList<>();

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList<c> f1523f = new ArrayList<>();

    public static class a implements Comparator<c> {
        /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
        
            r1 = -1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:?, code lost:
        
            return r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0020, code lost:
        
            if (r0 != false) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x0017, code lost:
        
            if (r0 == null) goto L18;
         */
        @Override // java.util.Comparator
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final int compare(androidx.recyclerview.widget.m.c r7, androidx.recyclerview.widget.m.c r8) {
            /*
                r6 = this;
                androidx.recyclerview.widget.m$c r7 = (androidx.recyclerview.widget.m.c) r7
                androidx.recyclerview.widget.m$c r8 = (androidx.recyclerview.widget.m.c) r8
                androidx.recyclerview.widget.RecyclerView r0 = r7.f1529d
                r1 = 1
                r2 = 0
                if (r0 != 0) goto Lc
                r3 = 1
                goto Ld
            Lc:
                r3 = 0
            Ld:
                androidx.recyclerview.widget.RecyclerView r4 = r8.f1529d
                if (r4 != 0) goto L13
                r4 = 1
                goto L14
            L13:
                r4 = 0
            L14:
                r5 = -1
                if (r3 == r4) goto L1a
                if (r0 != 0) goto L22
                goto L23
            L1a:
                boolean r0 = r7.f1527a
                boolean r3 = r8.f1527a
                if (r0 == r3) goto L25
                if (r0 == 0) goto L23
            L22:
                r1 = -1
            L23:
                r2 = r1
                goto L36
            L25:
                int r0 = r8.f1528b
                int r1 = r7.f1528b
                int r0 = r0 - r1
                if (r0 == 0) goto L2e
                r2 = r0
                goto L36
            L2e:
                int r7 = r7.c
                int r8 = r8.c
                int r7 = r7 - r8
                if (r7 == 0) goto L36
                r2 = r7
            L36:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.m.a.compare(java.lang.Object, java.lang.Object):int");
        }
    }

    @SuppressLint({"VisibleForTests"})
    public static class b implements RecyclerView.l.c {

        /* renamed from: a, reason: collision with root package name */
        public int f1524a;

        /* renamed from: b, reason: collision with root package name */
        public int f1525b;
        public int[] c;

        /* renamed from: d, reason: collision with root package name */
        public int f1526d;

        public final void a(int i4, int i5) {
            if (i4 < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i5 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i6 = this.f1526d * 2;
            int[] iArr = this.c;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.c = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i6 >= iArr.length) {
                int[] iArr3 = new int[i6 * 2];
                this.c = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.c;
            iArr4[i6] = i4;
            iArr4[i6 + 1] = i5;
            this.f1526d++;
        }

        public final void b(RecyclerView recyclerView, boolean z3) {
            this.f1526d = 0;
            int[] iArr = this.c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.l lVar = recyclerView.f1294n;
            if (recyclerView.f1292m == null || lVar == null || !lVar.f1325i) {
                return;
            }
            if (!z3) {
                if (!(!recyclerView.t || recyclerView.A || recyclerView.f1279f.g())) {
                    lVar.h(this.f1524a, this.f1525b, recyclerView.f1278e0, this);
                }
            } else if (!recyclerView.f1279f.g()) {
                lVar.i(recyclerView.f1292m.a(), this);
            }
            int i4 = this.f1526d;
            if (i4 > lVar.f1326j) {
                lVar.f1326j = i4;
                lVar.f1327k = z3;
                recyclerView.f1275d.l();
            }
        }
    }

    public static class c {

        /* renamed from: a, reason: collision with root package name */
        public boolean f1527a;

        /* renamed from: b, reason: collision with root package name */
        public int f1528b;
        public int c;

        /* renamed from: d, reason: collision with root package name */
        public RecyclerView f1529d;

        /* renamed from: e, reason: collision with root package name */
        public int f1530e;
    }

    public static RecyclerView.z c(RecyclerView recyclerView, int i4, long j4) {
        boolean z3;
        int h4 = recyclerView.g.h();
        int i5 = 0;
        while (true) {
            if (i5 >= h4) {
                z3 = false;
                break;
            }
            RecyclerView.z I = RecyclerView.I(recyclerView.g.g(i5));
            if (I.c == i4 && !I.g()) {
                z3 = true;
                break;
            }
            i5++;
        }
        if (z3) {
            return null;
        }
        RecyclerView.r rVar = recyclerView.f1275d;
        try {
            recyclerView.O();
            RecyclerView.z j5 = rVar.j(i4, j4);
            if (j5 != null) {
                if (!j5.f() || j5.g()) {
                    rVar.a(j5, false);
                } else {
                    rVar.g(j5.f1381a);
                }
            }
            return j5;
        } finally {
            recyclerView.P(false);
        }
    }

    public final void a(RecyclerView recyclerView, int i4, int i5) {
        if (recyclerView.isAttachedToWindow() && this.f1521d == 0) {
            this.f1521d = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        b bVar = recyclerView.f1276d0;
        bVar.f1524a = i4;
        bVar.f1525b = i5;
    }

    public final void b(long j4) {
        c cVar;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        c cVar2;
        ArrayList<RecyclerView> arrayList = this.c;
        int size = arrayList.size();
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            RecyclerView recyclerView3 = arrayList.get(i5);
            if (recyclerView3.getWindowVisibility() == 0) {
                b bVar = recyclerView3.f1276d0;
                bVar.b(recyclerView3, false);
                i4 += bVar.f1526d;
            }
        }
        ArrayList<c> arrayList2 = this.f1523f;
        arrayList2.ensureCapacity(i4);
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            RecyclerView recyclerView4 = arrayList.get(i7);
            if (recyclerView4.getWindowVisibility() == 0) {
                b bVar2 = recyclerView4.f1276d0;
                int abs = Math.abs(bVar2.f1525b) + Math.abs(bVar2.f1524a);
                for (int i8 = 0; i8 < bVar2.f1526d * 2; i8 += 2) {
                    if (i6 >= arrayList2.size()) {
                        cVar2 = new c();
                        arrayList2.add(cVar2);
                    } else {
                        cVar2 = arrayList2.get(i6);
                    }
                    int[] iArr = bVar2.c;
                    int i9 = iArr[i8 + 1];
                    cVar2.f1527a = i9 <= abs;
                    cVar2.f1528b = abs;
                    cVar2.c = i9;
                    cVar2.f1529d = recyclerView4;
                    cVar2.f1530e = iArr[i8];
                    i6++;
                }
            }
        }
        Collections.sort(arrayList2, f1520h);
        for (int i10 = 0; i10 < arrayList2.size() && (recyclerView = (cVar = arrayList2.get(i10)).f1529d) != null; i10++) {
            RecyclerView.z c4 = c(recyclerView, cVar.f1530e, cVar.f1527a ? Long.MAX_VALUE : j4);
            if (c4 != null && c4.f1382b != null && c4.f() && !c4.g() && (recyclerView2 = c4.f1382b.get()) != null) {
                if (recyclerView2.A && recyclerView2.g.h() != 0) {
                    RecyclerView.i iVar = recyclerView2.J;
                    if (iVar != null) {
                        iVar.e();
                    }
                    RecyclerView.l lVar = recyclerView2.f1294n;
                    RecyclerView.r rVar = recyclerView2.f1275d;
                    if (lVar != null) {
                        lVar.b0(rVar);
                        recyclerView2.f1294n.c0(rVar);
                    }
                    rVar.f1344a.clear();
                    rVar.e();
                }
                b bVar3 = recyclerView2.f1276d0;
                bVar3.b(recyclerView2, true);
                if (bVar3.f1526d != 0) {
                    try {
                        int i11 = c0.b.f1577a;
                        Trace.beginSection("RV Nested Prefetch");
                        RecyclerView.w wVar = recyclerView2.f1278e0;
                        RecyclerView.d dVar = recyclerView2.f1292m;
                        wVar.f1365d = 1;
                        wVar.f1366e = dVar.a();
                        wVar.g = false;
                        wVar.f1368h = false;
                        wVar.f1369i = false;
                        for (int i12 = 0; i12 < bVar3.f1526d * 2; i12 += 2) {
                            c(recyclerView2, bVar3.c[i12], j4);
                        }
                        Trace.endSection();
                        cVar.f1527a = false;
                        cVar.f1528b = 0;
                        cVar.c = 0;
                        cVar.f1529d = null;
                        cVar.f1530e = 0;
                    } catch (Throwable th) {
                        int i13 = c0.b.f1577a;
                        Trace.endSection();
                        throw th;
                    }
                }
            }
            cVar.f1527a = false;
            cVar.f1528b = 0;
            cVar.c = 0;
            cVar.f1529d = null;
            cVar.f1530e = 0;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            int i4 = c0.b.f1577a;
            Trace.beginSection("RV Prefetch");
            ArrayList<RecyclerView> arrayList = this.c;
            if (arrayList.isEmpty()) {
                this.f1521d = 0L;
                Trace.endSection();
                return;
            }
            int size = arrayList.size();
            long j4 = 0;
            for (int i5 = 0; i5 < size; i5++) {
                RecyclerView recyclerView = arrayList.get(i5);
                if (recyclerView.getWindowVisibility() == 0) {
                    j4 = Math.max(recyclerView.getDrawingTime(), j4);
                }
            }
            if (j4 == 0) {
                this.f1521d = 0L;
                Trace.endSection();
            } else {
                b(TimeUnit.MILLISECONDS.toNanos(j4) + this.f1522e);
                this.f1521d = 0L;
                Trace.endSection();
            }
        } catch (Throwable th) {
            this.f1521d = 0L;
            int i6 = c0.b.f1577a;
            Trace.endSection();
            throw th;
        }
    }
}
