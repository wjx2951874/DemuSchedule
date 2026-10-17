package androidx.recyclerview.widget;

import androidx.recyclerview.widget.p;
import java.util.ArrayList;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a implements p.a {

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC0012a f1431d;

    /* renamed from: a, reason: collision with root package name */
    public final p.e f1429a = new p.e(30, 1);

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList<b> f1430b = new ArrayList<>();
    public final ArrayList<b> c = new ArrayList<>();

    /* renamed from: e, reason: collision with root package name */
    public final p f1432e = new p(this);

    /* renamed from: androidx.recyclerview.widget.a$a, reason: collision with other inner class name */
    public interface InterfaceC0012a {
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public int f1433a;

        /* renamed from: b, reason: collision with root package name */
        public int f1434b;
        public Object c;

        /* renamed from: d, reason: collision with root package name */
        public int f1435d;

        public b(Object obj, int i4, int i5, int i6) {
            this.f1433a = i4;
            this.f1434b = i5;
            this.f1435d = i6;
            this.c = obj;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            int i4 = this.f1433a;
            if (i4 != bVar.f1433a) {
                return false;
            }
            if (i4 == 8 && Math.abs(this.f1435d - this.f1434b) == 1 && this.f1435d == bVar.f1434b && this.f1434b == bVar.f1435d) {
                return true;
            }
            if (this.f1435d != bVar.f1435d || this.f1434b != bVar.f1434b) {
                return false;
            }
            Object obj2 = this.c;
            Object obj3 = bVar.c;
            if (obj2 != null) {
                if (!obj2.equals(obj3)) {
                    return false;
                }
            } else if (obj3 != null) {
                return false;
            }
            return true;
        }

        public final int hashCode() {
            return (((this.f1433a * 31) + this.f1434b) * 31) + this.f1435d;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append("[");
            int i4 = this.f1433a;
            sb.append(i4 != 1 ? i4 != 2 ? i4 != 4 ? i4 != 8 ? "??" : "mv" : "up" : "rm" : "add");
            sb.append(",s:");
            sb.append(this.f1434b);
            sb.append("c:");
            sb.append(this.f1435d);
            sb.append(",p:");
            sb.append(this.c);
            sb.append("]");
            return sb.toString();
        }
    }

    public a(w wVar) {
        this.f1431d = wVar;
    }

    public final boolean a(int i4) {
        ArrayList<b> arrayList = this.c;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            b bVar = arrayList.get(i5);
            int i6 = bVar.f1433a;
            if (i6 == 8) {
                if (f(bVar.f1435d, i5 + 1) == i4) {
                    return true;
                }
            } else if (i6 == 1) {
                int i7 = bVar.f1434b;
                int i8 = bVar.f1435d + i7;
                while (i7 < i8) {
                    if (f(i7, i5 + 1) == i4) {
                        return true;
                    }
                    i7++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    public final void b() {
        ArrayList<b> arrayList = this.c;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((w) this.f1431d).a(arrayList.get(i4));
        }
        l(arrayList);
    }

    public final void c() {
        b();
        ArrayList<b> arrayList = this.f1430b;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            b bVar = arrayList.get(i4);
            int i5 = bVar.f1433a;
            InterfaceC0012a interfaceC0012a = this.f1431d;
            if (i5 == 1) {
                w wVar = (w) interfaceC0012a;
                wVar.a(bVar);
                wVar.d(bVar.f1434b, bVar.f1435d);
            } else if (i5 == 2) {
                w wVar2 = (w) interfaceC0012a;
                wVar2.a(bVar);
                int i6 = bVar.f1434b;
                int i7 = bVar.f1435d;
                RecyclerView recyclerView = wVar2.f1551a;
                recyclerView.N(i6, i7, true);
                recyclerView.f1283h0 = true;
                recyclerView.f1278e0.c += i7;
            } else if (i5 == 4) {
                w wVar3 = (w) interfaceC0012a;
                wVar3.a(bVar);
                wVar3.c(bVar.f1434b, bVar.f1435d, bVar.c);
            } else if (i5 == 8) {
                w wVar4 = (w) interfaceC0012a;
                wVar4.a(bVar);
                wVar4.e(bVar.f1434b, bVar.f1435d);
            }
        }
        l(arrayList);
    }

    public final void d(b bVar) {
        int i4;
        int i5 = bVar.f1433a;
        if (i5 == 1 || i5 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int m4 = m(bVar.f1434b, i5);
        int i6 = bVar.f1434b;
        int i7 = bVar.f1433a;
        if (i7 == 2) {
            i4 = 0;
        } else {
            if (i7 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + bVar);
            }
            i4 = 1;
        }
        int i8 = 1;
        for (int i9 = 1; i9 < bVar.f1435d; i9++) {
            int m5 = m((i4 * i9) + bVar.f1434b, bVar.f1433a);
            int i10 = bVar.f1433a;
            if (i10 == 2 ? m5 == m4 : i10 == 4 && m5 == m4 + 1) {
                i8++;
            } else {
                b h4 = h(bVar.c, i10, m4, i8);
                e(h4, i6);
                k(h4);
                if (bVar.f1433a == 4) {
                    i6 += i8;
                }
                m4 = m5;
                i8 = 1;
            }
        }
        Object obj = bVar.c;
        k(bVar);
        if (i8 > 0) {
            b h5 = h(obj, bVar.f1433a, m4, i8);
            e(h5, i6);
            k(h5);
        }
    }

    public final void e(b bVar, int i4) {
        w wVar = (w) this.f1431d;
        wVar.a(bVar);
        int i5 = bVar.f1433a;
        if (i5 != 2) {
            if (i5 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            wVar.c(i4, bVar.f1435d, bVar.c);
        } else {
            int i6 = bVar.f1435d;
            RecyclerView recyclerView = wVar.f1551a;
            recyclerView.N(i4, i6, true);
            recyclerView.f1283h0 = true;
            recyclerView.f1278e0.c += i6;
        }
    }

    public final int f(int i4, int i5) {
        ArrayList<b> arrayList = this.c;
        int size = arrayList.size();
        while (i5 < size) {
            b bVar = arrayList.get(i5);
            int i6 = bVar.f1433a;
            if (i6 == 8) {
                int i7 = bVar.f1434b;
                if (i7 == i4) {
                    i4 = bVar.f1435d;
                } else {
                    if (i7 < i4) {
                        i4--;
                    }
                    if (bVar.f1435d <= i4) {
                        i4++;
                    }
                }
            } else {
                int i8 = bVar.f1434b;
                if (i8 > i4) {
                    continue;
                } else if (i6 == 2) {
                    int i9 = bVar.f1435d;
                    if (i4 < i8 + i9) {
                        return -1;
                    }
                    i4 -= i9;
                } else if (i6 == 1) {
                    i4 += bVar.f1435d;
                }
            }
            i5++;
        }
        return i4;
    }

    public final boolean g() {
        return this.f1430b.size() > 0;
    }

    public final b h(Object obj, int i4, int i5, int i6) {
        b bVar = (b) this.f1429a.a();
        if (bVar == null) {
            return new b(obj, i4, i5, i6);
        }
        bVar.f1433a = i4;
        bVar.f1434b = i5;
        bVar.f1435d = i6;
        bVar.c = obj;
        return bVar;
    }

    public final void i(b bVar) {
        this.c.add(bVar);
        int i4 = bVar.f1433a;
        InterfaceC0012a interfaceC0012a = this.f1431d;
        if (i4 == 1) {
            ((w) interfaceC0012a).d(bVar.f1434b, bVar.f1435d);
            return;
        }
        if (i4 == 2) {
            int i5 = bVar.f1434b;
            int i6 = bVar.f1435d;
            RecyclerView recyclerView = ((w) interfaceC0012a).f1551a;
            recyclerView.N(i5, i6, false);
            recyclerView.f1283h0 = true;
            return;
        }
        if (i4 == 4) {
            ((w) interfaceC0012a).c(bVar.f1434b, bVar.f1435d, bVar.c);
        } else if (i4 == 8) {
            ((w) interfaceC0012a).e(bVar.f1434b, bVar.f1435d);
        } else {
            throw new IllegalArgumentException("Unknown update op type for " + bVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x0145, code lost:
    
        if (r4 > r12.f1434b) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0176, code lost:
    
        r1.set(r3, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x017d, code lost:
    
        if (r11.f1434b == r11.f1435d) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x017f, code lost:
    
        r1.set(r7, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0186, code lost:
    
        if (r6 == null) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0188, code lost:
    
        r1.add(r3, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0183, code lost:
    
        r1.remove(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0171, code lost:
    
        r11.f1435d = r4 - r12.f1435d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x016f, code lost:
    
        if (r4 >= r12.f1434b) goto L97;
     */
    /* JADX WARN: Removed duplicated region for block: B:115:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0009 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x011c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00cc A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j() {
        /*
            Method dump skipped, instructions count: 653
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.a.j():void");
    }

    public final void k(b bVar) {
        bVar.c = null;
        this.f1429a.b(bVar);
    }

    public final void l(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            k((b) arrayList.get(i4));
        }
        arrayList.clear();
    }

    public final int m(int i4, int i5) {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        ArrayList<b> arrayList = this.c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            b bVar = arrayList.get(size);
            int i12 = bVar.f1433a;
            if (i12 == 8) {
                int i13 = bVar.f1434b;
                int i14 = bVar.f1435d;
                if (i13 < i14) {
                    i8 = i13;
                    i7 = i14;
                } else {
                    i7 = i13;
                    i8 = i14;
                }
                if (i4 < i8 || i4 > i7) {
                    if (i4 < i13) {
                        if (i5 == 1) {
                            bVar.f1434b = i13 + 1;
                            i9 = i14 + 1;
                        } else if (i5 == 2) {
                            bVar.f1434b = i13 - 1;
                            i9 = i14 - 1;
                        }
                        bVar.f1435d = i9;
                    }
                } else if (i8 == i13) {
                    if (i5 == 1) {
                        i11 = i14 + 1;
                    } else {
                        if (i5 == 2) {
                            i11 = i14 - 1;
                        }
                        i4++;
                    }
                    bVar.f1435d = i11;
                    i4++;
                } else {
                    if (i5 == 1) {
                        i10 = i13 + 1;
                    } else {
                        if (i5 == 2) {
                            i10 = i13 - 1;
                        }
                        i4--;
                    }
                    bVar.f1434b = i10;
                    i4--;
                }
            } else {
                int i15 = bVar.f1434b;
                if (i15 > i4) {
                    if (i5 == 1) {
                        i6 = i15 + 1;
                    } else if (i5 == 2) {
                        i6 = i15 - 1;
                    }
                    bVar.f1434b = i6;
                } else if (i12 == 1) {
                    i4 -= bVar.f1435d;
                } else if (i12 == 2) {
                    i4 += bVar.f1435d;
                }
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            b bVar2 = arrayList.get(size2);
            if (bVar2.f1433a == 8) {
                int i16 = bVar2.f1435d;
                if (i16 != bVar2.f1434b && i16 >= 0) {
                }
                arrayList.remove(size2);
                k(bVar2);
            } else {
                if (bVar2.f1435d > 0) {
                }
                arrayList.remove(size2);
                k(bVar2);
            }
        }
        return i4;
    }
}
