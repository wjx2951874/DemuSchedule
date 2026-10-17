package androidx.navigation;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import androidx.lifecycle.d;
import androidx.navigation.e;
import com.xiaomi.xms.wearable.node.DataSubscribeResult;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class NavController {

    /* renamed from: a, reason: collision with root package name */
    public final Context f1102a;

    /* renamed from: b, reason: collision with root package name */
    public final Activity f1103b;
    public m c;

    /* renamed from: d, reason: collision with root package name */
    public j f1104d;

    /* renamed from: e, reason: collision with root package name */
    public Bundle f1105e;

    /* renamed from: f, reason: collision with root package name */
    public Parcelable[] f1106f;
    public boolean g;

    /* renamed from: i, reason: collision with root package name */
    public androidx.lifecycle.h f1108i;

    /* renamed from: j, reason: collision with root package name */
    public g f1109j;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayDeque f1107h = new ArrayDeque();

    /* renamed from: k, reason: collision with root package name */
    public final r f1110k = new r();

    /* renamed from: l, reason: collision with root package name */
    public final CopyOnWriteArrayList<b> f1111l = new CopyOnWriteArrayList<>();

    /* renamed from: m, reason: collision with root package name */
    public final androidx.lifecycle.g f1112m = new androidx.lifecycle.f() { // from class: androidx.navigation.NavController.1
        @Override // androidx.lifecycle.f
        public final void c(androidx.lifecycle.h hVar, d.b bVar) {
            d.c cVar;
            NavController navController = NavController.this;
            if (navController.f1104d != null) {
                Iterator it = navController.f1107h.iterator();
                while (it.hasNext()) {
                    e eVar = (e) it.next();
                    eVar.getClass();
                    switch (e.a.f1130a[bVar.ordinal()]) {
                        case 1:
                        case 2:
                            cVar = d.c.CREATED;
                            break;
                        case 3:
                        case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                            cVar = d.c.STARTED;
                            break;
                        case 5:
                            cVar = d.c.RESUMED;
                            break;
                        case 6:
                            cVar = d.c.DESTROYED;
                            break;
                        default:
                            throw new IllegalArgumentException("Unexpected event value " + bVar);
                    }
                    eVar.f1127h = cVar;
                    eVar.c();
                }
            }
        }
    };

    /* renamed from: n, reason: collision with root package name */
    public final a f1113n = new a();
    public boolean o = true;

    public class a extends androidx.activity.d {
        public a() {
        }

        @Override // androidx.activity.d
        public final void a() {
            NavController navController = NavController.this;
            if (!navController.f1107h.isEmpty() && navController.f(navController.c().f1154e, true)) {
                navController.a();
            }
        }
    }

    public interface b {
        void a(i iVar);
    }

    public NavController(Context context) {
        this.f1102a = context;
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                break;
            }
            if (context instanceof Activity) {
                this.f1103b = (Activity) context;
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        r rVar = this.f1110k;
        rVar.a(new k(rVar));
        this.f1110k.a(new androidx.navigation.a(this.f1102a));
    }

    public final boolean a() {
        ArrayDeque arrayDeque;
        i iVar;
        do {
            arrayDeque = this.f1107h;
            if (arrayDeque.isEmpty() || !(((e) arrayDeque.peekLast()).c instanceof j)) {
                break;
            }
        } while (f(((e) arrayDeque.peekLast()).c.f1154e, true));
        if (arrayDeque.isEmpty()) {
            return false;
        }
        i iVar2 = ((e) arrayDeque.peekLast()).c;
        if (iVar2 instanceof androidx.navigation.b) {
            Iterator descendingIterator = arrayDeque.descendingIterator();
            while (descendingIterator.hasNext()) {
                iVar = ((e) descendingIterator.next()).c;
                if (!(iVar instanceof j) && !(iVar instanceof androidx.navigation.b)) {
                    break;
                }
            }
        }
        iVar = null;
        HashMap hashMap = new HashMap();
        Iterator descendingIterator2 = arrayDeque.descendingIterator();
        while (descendingIterator2.hasNext()) {
            e eVar = (e) descendingIterator2.next();
            d.c cVar = eVar.f1128i;
            d.c cVar2 = d.c.RESUMED;
            i iVar3 = eVar.c;
            if (iVar2 != null && iVar3.f1154e == iVar2.f1154e) {
                if (cVar != cVar2) {
                    hashMap.put(eVar, cVar2);
                }
                iVar2 = iVar2.f1153d;
            } else if (iVar == null || iVar3.f1154e != iVar.f1154e) {
                eVar.f1128i = d.c.CREATED;
                eVar.c();
            } else {
                d.c cVar3 = d.c.STARTED;
                if (cVar == cVar2) {
                    eVar.f1128i = cVar3;
                    eVar.c();
                } else if (cVar != cVar3) {
                    hashMap.put(eVar, cVar3);
                }
                iVar = iVar.f1153d;
            }
        }
        Iterator it = arrayDeque.iterator();
        while (it.hasNext()) {
            e eVar2 = (e) it.next();
            d.c cVar4 = (d.c) hashMap.get(eVar2);
            if (cVar4 != null) {
                eVar2.f1128i = cVar4;
                eVar2.c();
            } else {
                eVar2.c();
            }
        }
        e eVar3 = (e) arrayDeque.peekLast();
        Iterator<b> it2 = this.f1111l.iterator();
        while (it2.hasNext()) {
            it2.next().a(eVar3.c);
        }
        return true;
    }

    public final i b(int i4) {
        j jVar = this.f1104d;
        if (jVar == null) {
            return null;
        }
        if (jVar.f1154e == i4) {
            return jVar;
        }
        ArrayDeque arrayDeque = this.f1107h;
        i iVar = arrayDeque.isEmpty() ? this.f1104d : ((e) arrayDeque.getLast()).c;
        return (iVar instanceof j ? (j) iVar : iVar.f1153d).g(i4, true);
    }

    public final i c() {
        ArrayDeque arrayDeque = this.f1107h;
        e eVar = arrayDeque.isEmpty() ? null : (e) arrayDeque.getLast();
        if (eVar != null) {
            return eVar.c;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(int r7, androidx.navigation.n r8) {
        /*
            r6 = this;
            java.util.ArrayDeque r0 = r6.f1107h
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto Lb
            androidx.navigation.j r0 = r6.f1104d
            goto L13
        Lb:
            java.lang.Object r0 = r0.getLast()
            androidx.navigation.e r0 = (androidx.navigation.e) r0
            androidx.navigation.i r0 = r0.c
        L13:
            if (r0 == 0) goto L9d
            androidx.navigation.c r1 = r0.b(r7)
            if (r1 == 0) goto L2a
            android.os.Bundle r2 = r1.f1120b
            int r3 = r1.f1119a
            if (r2 == 0) goto L2b
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            r4.putAll(r2)
            goto L2c
        L2a:
            r3 = r7
        L2b:
            r4 = 0
        L2c:
            if (r3 != 0) goto L3f
            r2 = -1
            int r5 = r8.f1171b
            if (r5 == r2) goto L3f
            boolean r7 = r8.c
            boolean r7 = r6.f(r5, r7)
            if (r7 == 0) goto L94
            r6.a()
            goto L94
        L3f:
            if (r3 == 0) goto L95
            androidx.navigation.i r2 = r6.b(r3)
            if (r2 != 0) goto L91
            android.content.Context r8 = r6.f1102a
            java.lang.String r2 = androidx.navigation.i.c(r8, r3)
            java.lang.String r3 = " cannot be found from the current destination "
            if (r1 == 0) goto L77
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Navigation destination "
            r4.<init>(r5)
            r4.append(r2)
            java.lang.String r2 = " referenced from action "
            r4.append(r2)
            java.lang.String r7 = androidx.navigation.i.c(r8, r7)
            r4.append(r7)
            r4.append(r3)
            r4.append(r0)
            java.lang.String r7 = r4.toString()
            r1.<init>(r7)
            throw r1
        L77:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r1 = "Navigation action/destination "
            r8.<init>(r1)
            r8.append(r2)
            r8.append(r3)
            r8.append(r0)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        L91:
            r6.e(r2, r4, r8)
        L94:
            return
        L95:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "Destination id == 0 can only be used in conjunction with a valid navOptions.popUpTo"
            r7.<init>(r8)
            throw r7
        L9d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "no current navigation node"
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.NavController.d(int, androidx.navigation.n):void");
    }

    public final void e(i iVar, Bundle bundle, n nVar) {
        int i4;
        boolean z3 = false;
        boolean f4 = (nVar == null || (i4 = nVar.f1171b) == -1) ? false : f(i4, nVar.c);
        q c = this.f1110k.c(iVar.c);
        Bundle a4 = iVar.a(bundle);
        i b4 = c.b(iVar, a4, nVar);
        ArrayDeque arrayDeque = this.f1107h;
        if (b4 != null) {
            if (!(b4 instanceof androidx.navigation.b)) {
                while (!arrayDeque.isEmpty() && (((e) arrayDeque.peekLast()).c instanceof androidx.navigation.b) && f(((e) arrayDeque.peekLast()).c.f1154e, true)) {
                }
            }
            ArrayDeque arrayDeque2 = new ArrayDeque();
            if (iVar instanceof j) {
                i iVar2 = b4;
                do {
                    iVar2 = iVar2.f1153d;
                    if (iVar2 != null) {
                        arrayDeque2.addFirst(new e(iVar2, a4, this.f1108i, this.f1109j));
                        if (!arrayDeque.isEmpty() && ((e) arrayDeque.getLast()).c == iVar2) {
                            f(iVar2.f1154e, true);
                        }
                    }
                    if (iVar2 == null) {
                        break;
                    }
                } while (iVar2 != iVar);
            }
            i iVar3 = arrayDeque2.isEmpty() ? b4 : ((e) arrayDeque2.getFirst()).c;
            while (iVar3 != null && b(iVar3.f1154e) == null) {
                iVar3 = iVar3.f1153d;
                if (iVar3 != null) {
                    arrayDeque2.addFirst(new e(iVar3, a4, this.f1108i, this.f1109j));
                }
            }
            i iVar4 = arrayDeque2.isEmpty() ? b4 : ((e) arrayDeque2.getLast()).c;
            while (!arrayDeque.isEmpty() && (((e) arrayDeque.getLast()).c instanceof j) && ((j) ((e) arrayDeque.getLast()).c).g(iVar4.f1154e, false) == null && f(((e) arrayDeque.getLast()).c.f1154e, true)) {
            }
            arrayDeque.addAll(arrayDeque2);
            if (arrayDeque.isEmpty() || ((e) arrayDeque.getFirst()).c != this.f1104d) {
                arrayDeque.addFirst(new e(this.f1104d, a4, this.f1108i, this.f1109j));
            }
            arrayDeque.add(new e(b4, b4.a(a4), this.f1108i, this.f1109j));
        } else if (nVar != null && nVar.f1170a) {
            e eVar = (e) arrayDeque.peekLast();
            if (eVar != null) {
                eVar.f1124d = a4;
            }
            z3 = true;
        }
        h();
        if (f4 || b4 != null || z3) {
            a();
        }
    }

    public final boolean f(int i4, boolean z3) {
        boolean z4;
        androidx.lifecycle.r remove;
        ArrayDeque arrayDeque = this.f1107h;
        boolean z5 = false;
        if (arrayDeque.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator descendingIterator = arrayDeque.descendingIterator();
        while (true) {
            if (!descendingIterator.hasNext()) {
                z4 = false;
                break;
            }
            i iVar = ((e) descendingIterator.next()).c;
            q c = this.f1110k.c(iVar.c);
            if (z3 || iVar.f1154e != i4) {
                arrayList.add(c);
            }
            if (iVar.f1154e == i4) {
                z4 = true;
                break;
            }
        }
        if (!z4) {
            Log.i("NavController", "Ignoring popBackStack to destination " + i.c(this.f1102a, i4) + " as it was not found on the current back stack");
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext() && ((q) it.next()).e()) {
            e eVar = (e) arrayDeque.removeLast();
            if (eVar.f1125e.f1089b.a(d.c.CREATED)) {
                eVar.f1128i = d.c.DESTROYED;
                eVar.c();
            }
            g gVar = this.f1109j;
            if (gVar != null && (remove = gVar.f1143b.remove(eVar.g)) != null) {
                remove.a();
            }
            z5 = true;
        }
        h();
        return z5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x02bf, code lost:
    
        if (r1 == false) goto L147;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g(int r21, android.os.Bundle r22) {
        /*
            Method dump skipped, instructions count: 722
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.NavController.g(int, android.os.Bundle):void");
    }

    public final void h() {
        boolean z3 = false;
        if (this.o) {
            Iterator it = this.f1107h.iterator();
            int i4 = 0;
            while (it.hasNext()) {
                if (!(((e) it.next()).c instanceof j)) {
                    i4++;
                }
            }
            if (i4 > 1) {
                z3 = true;
            }
        }
        this.f1113n.f67a = z3;
    }
}
