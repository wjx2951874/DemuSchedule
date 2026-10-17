package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.h0;
import androidx.fragment.app.n;
import androidx.lifecycle.d;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.yaml.snakeyaml.emitter.Emitter;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public abstract class z {
    public boolean A;
    public boolean B;
    public ArrayList<androidx.fragment.app.a> C;
    public ArrayList<Boolean> D;
    public ArrayList<n> E;
    public c0 F;
    public final g G;

    /* renamed from: b, reason: collision with root package name */
    public boolean f1030b;

    /* renamed from: d, reason: collision with root package name */
    public ArrayList<androidx.fragment.app.a> f1031d;

    /* renamed from: e, reason: collision with root package name */
    public ArrayList<n> f1032e;
    public OnBackPressedDispatcher g;

    /* renamed from: k, reason: collision with root package name */
    public final y f1037k;

    /* renamed from: l, reason: collision with root package name */
    public final CopyOnWriteArrayList<d0> f1038l;

    /* renamed from: m, reason: collision with root package name */
    public int f1039m;

    /* renamed from: n, reason: collision with root package name */
    public w<?> f1040n;
    public androidx.activity.result.c o;

    /* renamed from: p, reason: collision with root package name */
    public n f1041p;

    /* renamed from: q, reason: collision with root package name */
    public n f1042q;

    /* renamed from: r, reason: collision with root package name */
    public final e f1043r;

    /* renamed from: s, reason: collision with root package name */
    public final f f1044s;
    public androidx.activity.result.e t;

    /* renamed from: u, reason: collision with root package name */
    public androidx.activity.result.e f1045u;
    public androidx.activity.result.e v;

    /* renamed from: w, reason: collision with root package name */
    public ArrayDeque<k> f1046w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f1047x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f1048y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f1049z;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList<l> f1029a = new ArrayList<>();
    public final g0 c = new g0();

    /* renamed from: f, reason: collision with root package name */
    public final x f1033f = new x(this);

    /* renamed from: h, reason: collision with root package name */
    public final c f1034h = new c();

    /* renamed from: i, reason: collision with root package name */
    public final AtomicInteger f1035i = new AtomicInteger();

    /* renamed from: j, reason: collision with root package name */
    public final Map<String, Bundle> f1036j = Collections.synchronizedMap(new HashMap());

    public class a implements androidx.activity.result.b<androidx.activity.result.a> {
        public a() {
        }

        @Override // androidx.activity.result.b
        public final void a(androidx.activity.result.a aVar) {
            StringBuilder sb;
            androidx.activity.result.a aVar2 = aVar;
            z zVar = z.this;
            k pollFirst = zVar.f1046w.pollFirst();
            if (pollFirst == null) {
                sb = new StringBuilder("No IntentSenders were started for ");
                sb.append(this);
            } else {
                g0 g0Var = zVar.c;
                String str = pollFirst.c;
                n d4 = g0Var.d(str);
                if (d4 != null) {
                    d4.r(pollFirst.f1054d, aVar2.c, aVar2.f72d);
                    return;
                } else {
                    sb = new StringBuilder("Intent Sender result delivered for unknown Fragment ");
                    sb.append(str);
                }
            }
            Log.w("FragmentManager", sb.toString());
        }
    }

    public class b implements androidx.activity.result.b<Map<String, Boolean>> {
        public b() {
        }

        @Override // androidx.activity.result.b
        @SuppressLint({"SyntheticAccessor"})
        public final void a(Map<String, Boolean> map) {
            StringBuilder sb;
            Map<String, Boolean> map2 = map;
            ArrayList arrayList = new ArrayList(map2.values());
            int[] iArr = new int[arrayList.size()];
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                iArr[i4] = ((Boolean) arrayList.get(i4)).booleanValue() ? 0 : -1;
            }
            z zVar = z.this;
            k pollFirst = zVar.f1046w.pollFirst();
            if (pollFirst == null) {
                sb = new StringBuilder("No permissions were requested for ");
                sb.append(this);
            } else {
                g0 g0Var = zVar.c;
                String str = pollFirst.c;
                if (g0Var.d(str) != null) {
                    return;
                }
                sb = new StringBuilder("Permission request result delivered for unknown Fragment ");
                sb.append(str);
            }
            Log.w("FragmentManager", sb.toString());
        }
    }

    public class c extends androidx.activity.d {
        public c() {
        }

        @Override // androidx.activity.d
        public final void a() {
            z zVar = z.this;
            zVar.y(true);
            if (zVar.f1034h.f67a) {
                zVar.Q();
            } else {
                zVar.g.b();
            }
        }
    }

    public class d {
        public d(z zVar) {
        }
    }

    public class e extends v {
        public e() {
        }

        @Override // androidx.fragment.app.v
        public final n a(String str) {
            Context context = z.this.f1040n.f1023d;
            Object obj = n.T;
            try {
                return v.c(context.getClassLoader(), str).getConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (IllegalAccessException e4) {
                throw new n.c(u0.g("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e4);
            } catch (InstantiationException e5) {
                throw new n.c(u0.g("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e5);
            } catch (NoSuchMethodException e6) {
                throw new n.c(u0.g("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e6);
            } catch (InvocationTargetException e7) {
                throw new n.c(u0.g("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e7);
            }
        }
    }

    public class f implements v0 {
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            z.this.y(true);
        }
    }

    public class h implements d0 {
        public final /* synthetic */ n c;

        public h(n nVar) {
            this.c = nVar;
        }

        @Override // androidx.fragment.app.d0
        public final void c(n nVar) {
            this.c.t(nVar);
        }
    }

    public class i implements androidx.activity.result.b<androidx.activity.result.a> {
        public i() {
        }

        @Override // androidx.activity.result.b
        public final void a(androidx.activity.result.a aVar) {
            StringBuilder sb;
            androidx.activity.result.a aVar2 = aVar;
            z zVar = z.this;
            k pollFirst = zVar.f1046w.pollFirst();
            if (pollFirst == null) {
                sb = new StringBuilder("No Activities were started for result for ");
                sb.append(this);
            } else {
                g0 g0Var = zVar.c;
                String str = pollFirst.c;
                n d4 = g0Var.d(str);
                if (d4 != null) {
                    d4.r(pollFirst.f1054d, aVar2.c, aVar2.f72d);
                    return;
                } else {
                    sb = new StringBuilder("Activity result delivered for unknown Fragment ");
                    sb.append(str);
                }
            }
            Log.w("FragmentManager", sb.toString());
        }
    }

    public static class j extends b.a<androidx.activity.result.h, androidx.activity.result.a> {
        @Override // b.a
        public final Intent a(ComponentActivity componentActivity, Object obj) {
            Bundle bundleExtra;
            androidx.activity.result.h hVar = (androidx.activity.result.h) obj;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent intent2 = hVar.f87d;
            if (intent2 != null && (bundleExtra = intent2.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                intent2.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (intent2.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    hVar = new androidx.activity.result.h(hVar.c, null, hVar.f88e, hVar.f89f);
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", hVar);
            if (z.J(2)) {
                Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
            }
            return intent;
        }

        @Override // b.a
        public final Object c(Intent intent, int i4) {
            return new androidx.activity.result.a(intent, i4);
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class k implements Parcelable {
        public static final Parcelable.Creator<k> CREATOR = new a();
        public final String c;

        /* renamed from: d, reason: collision with root package name */
        public final int f1054d;

        public class a implements Parcelable.Creator<k> {
            @Override // android.os.Parcelable.Creator
            public final k createFromParcel(Parcel parcel) {
                return new k(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final k[] newArray(int i4) {
                return new k[i4];
            }
        }

        public k(Parcel parcel) {
            this.c = parcel.readString();
            this.f1054d = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i4) {
            parcel.writeString(this.c);
            parcel.writeInt(this.f1054d);
        }
    }

    public interface l {
        boolean a(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2);
    }

    public class m implements l {

        /* renamed from: a, reason: collision with root package name */
        public final String f1055a;

        /* renamed from: b, reason: collision with root package name */
        public final int f1056b;
        public final int c = 1;

        public m(String str, int i4) {
            this.f1055a = str;
            this.f1056b = i4;
        }

        @Override // androidx.fragment.app.z.l
        public final boolean a(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
            n nVar = z.this.f1042q;
            if (nVar == null || this.f1056b >= 0 || this.f1055a != null || !nVar.i().Q()) {
                return z.this.R(arrayList, arrayList2, this.f1055a, this.f1056b, this.c);
            }
            return false;
        }
    }

    public z() {
        Collections.synchronizedMap(new HashMap());
        Collections.synchronizedMap(new HashMap());
        new d(this);
        this.f1037k = new y(this);
        this.f1038l = new CopyOnWriteArrayList<>();
        this.f1039m = -1;
        this.f1043r = new e();
        this.f1044s = new f();
        this.f1046w = new ArrayDeque<>();
        this.G = new g();
    }

    public static boolean J(int i4) {
        return Log.isLoggable("FragmentManager", i4);
    }

    public static boolean K(n nVar) {
        nVar.getClass();
        Iterator it = nVar.v.c.f().iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            n nVar2 = (n) it.next();
            if (nVar2 != null) {
                z3 = K(nVar2);
            }
            if (z3) {
                return true;
            }
        }
        return false;
    }

    public static boolean L(n nVar) {
        if (nVar == null) {
            return true;
        }
        return nVar.D && (nVar.t == null || L(nVar.f976w));
    }

    public static boolean M(n nVar) {
        if (nVar == null) {
            return true;
        }
        z zVar = nVar.t;
        return nVar.equals(zVar.f1042q) && M(zVar.f1041p);
    }

    public static void b0(n nVar) {
        if (J(2)) {
            Log.v("FragmentManager", "show: " + nVar);
        }
        if (nVar.A) {
            nVar.A = false;
            nVar.K = !nVar.K;
        }
    }

    public final void A(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, int i4, int i5) {
        ViewGroup viewGroup;
        g0 g0Var;
        g0 g0Var2;
        g0 g0Var3;
        int i6;
        ArrayList<androidx.fragment.app.a> arrayList3 = arrayList;
        ArrayList<Boolean> arrayList4 = arrayList2;
        boolean z3 = arrayList3.get(i4).f919p;
        ArrayList<n> arrayList5 = this.E;
        if (arrayList5 == null) {
            this.E = new ArrayList<>();
        } else {
            arrayList5.clear();
        }
        ArrayList<n> arrayList6 = this.E;
        g0 g0Var4 = this.c;
        arrayList6.addAll(g0Var4.g());
        n nVar = this.f1042q;
        int i7 = i4;
        boolean z4 = false;
        while (true) {
            int i8 = 1;
            if (i7 >= i5) {
                g0 g0Var5 = g0Var4;
                this.E.clear();
                if (!z3 && this.f1039m >= 1) {
                    for (int i9 = i4; i9 < i5; i9++) {
                        Iterator<h0.a> it = arrayList.get(i9).f907a.iterator();
                        while (it.hasNext()) {
                            n nVar2 = it.next().f921b;
                            if (nVar2 == null || nVar2.t == null) {
                                g0Var = g0Var5;
                            } else {
                                g0Var = g0Var5;
                                g0Var.h(g(nVar2));
                            }
                            g0Var5 = g0Var;
                        }
                    }
                }
                for (int i10 = i4; i10 < i5; i10++) {
                    androidx.fragment.app.a aVar = arrayList.get(i10);
                    if (arrayList2.get(i10).booleanValue()) {
                        aVar.c(-1);
                        aVar.h();
                    } else {
                        aVar.c(1);
                        aVar.g();
                    }
                }
                boolean booleanValue = arrayList2.get(i5 - 1).booleanValue();
                for (int i11 = i4; i11 < i5; i11++) {
                    androidx.fragment.app.a aVar2 = arrayList.get(i11);
                    if (booleanValue) {
                        for (int size = aVar2.f907a.size() - 1; size >= 0; size--) {
                            n nVar3 = aVar2.f907a.get(size).f921b;
                            if (nVar3 != null) {
                                g(nVar3).k();
                            }
                        }
                    } else {
                        Iterator<h0.a> it2 = aVar2.f907a.iterator();
                        while (it2.hasNext()) {
                            n nVar4 = it2.next().f921b;
                            if (nVar4 != null) {
                                g(nVar4).k();
                            }
                        }
                    }
                }
                O(this.f1039m, true);
                HashSet hashSet = new HashSet();
                for (int i12 = i4; i12 < i5; i12++) {
                    Iterator<h0.a> it3 = arrayList.get(i12).f907a.iterator();
                    while (it3.hasNext()) {
                        n nVar5 = it3.next().f921b;
                        if (nVar5 != null && (viewGroup = nVar5.F) != null) {
                            hashSet.add(s0.f(viewGroup, H()));
                        }
                    }
                }
                Iterator it4 = hashSet.iterator();
                while (it4.hasNext()) {
                    s0 s0Var = (s0) it4.next();
                    s0Var.f1009d = booleanValue;
                    s0Var.g();
                    s0Var.c();
                }
                for (int i13 = i4; i13 < i5; i13++) {
                    androidx.fragment.app.a aVar3 = arrayList.get(i13);
                    if (arrayList2.get(i13).booleanValue() && aVar3.f854s >= 0) {
                        aVar3.f854s = -1;
                    }
                    aVar3.getClass();
                }
                return;
            }
            androidx.fragment.app.a aVar4 = arrayList3.get(i7);
            if (arrayList4.get(i7).booleanValue()) {
                g0Var2 = g0Var4;
                int i14 = 1;
                ArrayList<n> arrayList7 = this.E;
                ArrayList<h0.a> arrayList8 = aVar4.f907a;
                int size2 = arrayList8.size() - 1;
                while (size2 >= 0) {
                    h0.a aVar5 = arrayList8.get(size2);
                    int i15 = aVar5.f920a;
                    if (i15 != i14) {
                        if (i15 != 3) {
                            switch (i15) {
                                case 8:
                                    nVar = null;
                                    break;
                                case 9:
                                    nVar = aVar5.f921b;
                                    break;
                                case Emitter.MAX_INDENT /* 10 */:
                                    aVar5.f925h = aVar5.g;
                                    break;
                            }
                            size2--;
                            i14 = 1;
                        }
                        arrayList7.add(aVar5.f921b);
                        size2--;
                        i14 = 1;
                    }
                    arrayList7.remove(aVar5.f921b);
                    size2--;
                    i14 = 1;
                }
            } else {
                ArrayList<n> arrayList9 = this.E;
                int i16 = 0;
                while (true) {
                    ArrayList<h0.a> arrayList10 = aVar4.f907a;
                    if (i16 < arrayList10.size()) {
                        h0.a aVar6 = arrayList10.get(i16);
                        int i17 = aVar6.f920a;
                        if (i17 != i8) {
                            if (i17 != 2) {
                                if (i17 == 3 || i17 == 6) {
                                    arrayList9.remove(aVar6.f921b);
                                    n nVar6 = aVar6.f921b;
                                    if (nVar6 == nVar) {
                                        arrayList10.add(i16, new h0.a(9, nVar6));
                                        i16++;
                                        g0Var3 = g0Var4;
                                        i6 = 1;
                                        nVar = null;
                                    }
                                } else if (i17 != 7) {
                                    if (i17 == 8) {
                                        arrayList10.add(i16, new h0.a(9, nVar));
                                        i16++;
                                        nVar = aVar6.f921b;
                                    }
                                }
                                g0Var3 = g0Var4;
                                i6 = 1;
                            } else {
                                n nVar7 = aVar6.f921b;
                                int i18 = nVar7.f978y;
                                int size3 = arrayList9.size() - 1;
                                boolean z5 = false;
                                while (size3 >= 0) {
                                    g0 g0Var6 = g0Var4;
                                    n nVar8 = arrayList9.get(size3);
                                    if (nVar8.f978y == i18) {
                                        if (nVar8 == nVar7) {
                                            z5 = true;
                                        } else {
                                            if (nVar8 == nVar) {
                                                arrayList10.add(i16, new h0.a(9, nVar8));
                                                i16++;
                                                nVar = null;
                                            }
                                            h0.a aVar7 = new h0.a(3, nVar8);
                                            aVar7.c = aVar6.c;
                                            aVar7.f923e = aVar6.f923e;
                                            aVar7.f922d = aVar6.f922d;
                                            aVar7.f924f = aVar6.f924f;
                                            arrayList10.add(i16, aVar7);
                                            arrayList9.remove(nVar8);
                                            i16++;
                                            nVar = nVar;
                                        }
                                    }
                                    size3--;
                                    g0Var4 = g0Var6;
                                }
                                g0Var3 = g0Var4;
                                i6 = 1;
                                if (z5) {
                                    arrayList10.remove(i16);
                                    i16--;
                                } else {
                                    aVar6.f920a = 1;
                                    arrayList9.add(nVar7);
                                }
                            }
                            i16 += i6;
                            g0Var4 = g0Var3;
                            i8 = 1;
                        }
                        g0Var3 = g0Var4;
                        i6 = 1;
                        arrayList9.add(aVar6.f921b);
                        i16 += i6;
                        g0Var4 = g0Var3;
                        i8 = 1;
                    } else {
                        g0Var2 = g0Var4;
                    }
                }
            }
            z4 = z4 || aVar4.g;
            i7++;
            arrayList3 = arrayList;
            arrayList4 = arrayList2;
            g0Var4 = g0Var2;
        }
    }

    public final void B(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
    }

    public final n C(String str) {
        return this.c.c(str);
    }

    public final n D(int i4) {
        g0 g0Var = this.c;
        ArrayList arrayList = (ArrayList) g0Var.f903b;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                for (f0 f0Var : ((HashMap) g0Var.c).values()) {
                    if (f0Var != null) {
                        n nVar = f0Var.c;
                        if (nVar.f977x == i4) {
                            return nVar;
                        }
                    }
                }
                return null;
            }
            n nVar2 = (n) arrayList.get(size);
            if (nVar2 != null && nVar2.f977x == i4) {
                return nVar2;
            }
        }
    }

    public final n E(String str) {
        g0 g0Var = this.c;
        if (str != null) {
            ArrayList arrayList = (ArrayList) g0Var.f903b;
            int size = arrayList.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                n nVar = (n) arrayList.get(size);
                if (nVar != null && str.equals(nVar.f979z)) {
                    return nVar;
                }
            }
        }
        if (str != null) {
            for (f0 f0Var : ((HashMap) g0Var.c).values()) {
                if (f0Var != null) {
                    n nVar2 = f0Var.c;
                    if (str.equals(nVar2.f979z)) {
                        return nVar2;
                    }
                }
            }
        } else {
            g0Var.getClass();
        }
        return null;
    }

    public final ViewGroup F(n nVar) {
        ViewGroup viewGroup = nVar.F;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (nVar.f978y > 0 && this.o.l()) {
            View h4 = this.o.h(nVar.f978y);
            if (h4 instanceof ViewGroup) {
                return (ViewGroup) h4;
            }
        }
        return null;
    }

    public final v G() {
        n nVar = this.f1041p;
        return nVar != null ? nVar.t.G() : this.f1043r;
    }

    public final v0 H() {
        n nVar = this.f1041p;
        return nVar != null ? nVar.t.H() : this.f1044s;
    }

    public final void I(n nVar) {
        if (J(2)) {
            Log.v("FragmentManager", "hide: " + nVar);
        }
        if (nVar.A) {
            return;
        }
        nVar.A = true;
        nVar.K = true ^ nVar.K;
        a0(nVar);
    }

    public final boolean N() {
        return this.f1048y || this.f1049z;
    }

    public final void O(int i4, boolean z3) {
        Object obj;
        w<?> wVar;
        if (this.f1040n == null && i4 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z3 || i4 != this.f1039m) {
            this.f1039m = i4;
            g0 g0Var = this.c;
            Iterator it = ((ArrayList) g0Var.f903b).iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                obj = g0Var.c;
                if (!hasNext) {
                    break;
                }
                f0 f0Var = (f0) ((HashMap) obj).get(((n) it.next()).g);
                if (f0Var != null) {
                    f0Var.k();
                }
            }
            Iterator it2 = ((HashMap) obj).values().iterator();
            while (true) {
                boolean z4 = false;
                if (!it2.hasNext()) {
                    break;
                }
                f0 f0Var2 = (f0) it2.next();
                if (f0Var2 != null) {
                    f0Var2.k();
                    n nVar = f0Var2.c;
                    if (nVar.f970n) {
                        if (!(nVar.f974s > 0)) {
                            z4 = true;
                        }
                    }
                    if (z4) {
                        g0Var.i(f0Var2);
                    }
                }
            }
            c0();
            if (this.f1047x && (wVar = this.f1040n) != null && this.f1039m == 7) {
                wVar.o();
                this.f1047x = false;
            }
        }
    }

    public final void P() {
        if (this.f1040n == null) {
            return;
        }
        this.f1048y = false;
        this.f1049z = false;
        this.F.g = false;
        for (n nVar : this.c.g()) {
            if (nVar != null) {
                nVar.v.P();
            }
        }
    }

    public final boolean Q() {
        y(false);
        x(true);
        n nVar = this.f1042q;
        if (nVar != null && nVar.i().Q()) {
            return true;
        }
        boolean R = R(this.C, this.D, null, -1, 0);
        if (R) {
            this.f1030b = true;
            try {
                T(this.C, this.D);
            } finally {
                e();
            }
        }
        d0();
        u();
        this.c.b();
        return R;
    }

    public final boolean R(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, String str, int i4, int i5) {
        int i6;
        ArrayList<androidx.fragment.app.a> arrayList3 = this.f1031d;
        if (arrayList3 == null) {
            return false;
        }
        if (str == null && i4 < 0 && (i5 & 1) == 0) {
            int size = arrayList3.size() - 1;
            if (size < 0) {
                return false;
            }
            arrayList.add(this.f1031d.remove(size));
            arrayList2.add(Boolean.TRUE);
        } else {
            if (str != null || i4 >= 0) {
                int size2 = arrayList3.size() - 1;
                while (size2 >= 0) {
                    androidx.fragment.app.a aVar = this.f1031d.get(size2);
                    if ((str != null && str.equals(aVar.f913i)) || (i4 >= 0 && i4 == aVar.f854s)) {
                        break;
                    }
                    size2--;
                }
                if (size2 < 0) {
                    return false;
                }
                if ((i5 & 1) != 0) {
                    while (true) {
                        size2--;
                        if (size2 < 0) {
                            break;
                        }
                        androidx.fragment.app.a aVar2 = this.f1031d.get(size2);
                        if (str == null || !str.equals(aVar2.f913i)) {
                            if (i4 < 0 || i4 != aVar2.f854s) {
                                break;
                            }
                        }
                    }
                }
                i6 = size2;
            } else {
                i6 = -1;
            }
            if (i6 == this.f1031d.size() - 1) {
                return false;
            }
            for (int size3 = this.f1031d.size() - 1; size3 > i6; size3--) {
                arrayList.add(this.f1031d.remove(size3));
                arrayList2.add(Boolean.TRUE);
            }
        }
        return true;
    }

    public final void S(n nVar) {
        if (J(2)) {
            Log.v("FragmentManager", "remove: " + nVar + " nesting=" + nVar.f974s);
        }
        boolean z3 = !(nVar.f974s > 0);
        if (!nVar.B || z3) {
            g0 g0Var = this.c;
            synchronized (((ArrayList) g0Var.f903b)) {
                ((ArrayList) g0Var.f903b).remove(nVar);
            }
            nVar.f969m = false;
            if (K(nVar)) {
                this.f1047x = true;
            }
            nVar.f970n = true;
            a0(nVar);
        }
    }

    public final void T(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        B(arrayList, arrayList2);
        int size = arrayList.size();
        int i4 = 0;
        int i5 = 0;
        while (i4 < size) {
            if (!arrayList.get(i4).f919p) {
                if (i5 != i4) {
                    A(arrayList, arrayList2, i5, i4);
                }
                i5 = i4 + 1;
                if (arrayList2.get(i4).booleanValue()) {
                    while (i5 < size && arrayList2.get(i5).booleanValue() && !arrayList.get(i5).f919p) {
                        i5++;
                    }
                }
                A(arrayList, arrayList2, i4, i5);
                i4 = i5 - 1;
            }
            i4++;
        }
        if (i5 != size) {
            A(arrayList, arrayList2, i5, size);
        }
    }

    public final void U(Parcelable parcelable) {
        y yVar;
        int i4;
        f0 f0Var;
        if (parcelable == null) {
            return;
        }
        b0 b0Var = (b0) parcelable;
        if (b0Var.c == null) {
            return;
        }
        g0 g0Var = this.c;
        ((HashMap) g0Var.c).clear();
        Iterator<e0> it = b0Var.c.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            yVar = this.f1037k;
            if (!hasNext) {
                break;
            }
            e0 next = it.next();
            if (next != null) {
                n nVar = this.F.f875b.get(next.f884d);
                if (nVar != null) {
                    if (J(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + nVar);
                    }
                    f0Var = new f0(yVar, g0Var, nVar, next);
                } else {
                    f0Var = new f0(this.f1037k, this.c, this.f1040n.f1023d.getClassLoader(), G(), next);
                }
                n nVar2 = f0Var.c;
                nVar2.t = this;
                if (J(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + nVar2.g + "): " + nVar2);
                }
                f0Var.m(this.f1040n.f1023d.getClassLoader());
                g0Var.h(f0Var);
                f0Var.f899e = this.f1039m;
            }
        }
        c0 c0Var = this.F;
        c0Var.getClass();
        Iterator it2 = new ArrayList(c0Var.f875b.values()).iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            n nVar3 = (n) it2.next();
            if ((((HashMap) g0Var.c).get(nVar3.g) != null ? 1 : 0) == 0) {
                if (J(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + nVar3 + " that was not found in the set of active Fragments " + b0Var.c);
                }
                this.F.b(nVar3);
                nVar3.t = this;
                f0 f0Var2 = new f0(yVar, g0Var, nVar3);
                f0Var2.f899e = 1;
                f0Var2.k();
                nVar3.f970n = true;
                f0Var2.k();
            }
        }
        ArrayList<String> arrayList = b0Var.f866d;
        ((ArrayList) g0Var.f903b).clear();
        if (arrayList != null) {
            for (String str : arrayList) {
                n c4 = g0Var.c(str);
                if (c4 == null) {
                    throw new IllegalStateException(u0.g("No instantiated fragment for (", str, ")"));
                }
                if (J(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + c4);
                }
                g0Var.a(c4);
            }
        }
        if (b0Var.f867e != null) {
            this.f1031d = new ArrayList<>(b0Var.f867e.length);
            int i5 = 0;
            while (true) {
                androidx.fragment.app.b[] bVarArr = b0Var.f867e;
                if (i5 >= bVarArr.length) {
                    break;
                }
                androidx.fragment.app.b bVar = bVarArr[i5];
                bVar.getClass();
                androidx.fragment.app.a aVar = new androidx.fragment.app.a(this);
                int i6 = 0;
                int i7 = 0;
                while (true) {
                    int[] iArr = bVar.c;
                    if (i6 >= iArr.length) {
                        break;
                    }
                    h0.a aVar2 = new h0.a();
                    int i8 = i6 + 1;
                    aVar2.f920a = iArr[i6];
                    if (J(2)) {
                        Log.v("FragmentManager", "Instantiate " + aVar + " op #" + i7 + " base fragment #" + iArr[i8]);
                    }
                    String str2 = bVar.f855d.get(i7);
                    aVar2.f921b = str2 != null ? C(str2) : null;
                    aVar2.g = d.c.values()[bVar.f856e[i7]];
                    aVar2.f925h = d.c.values()[bVar.f857f[i7]];
                    int i9 = i8 + 1;
                    int i10 = iArr[i8];
                    aVar2.c = i10;
                    int i11 = i9 + 1;
                    int i12 = iArr[i9];
                    aVar2.f922d = i12;
                    int i13 = i11 + 1;
                    int i14 = iArr[i11];
                    aVar2.f923e = i14;
                    int i15 = iArr[i13];
                    aVar2.f924f = i15;
                    aVar.f908b = i10;
                    aVar.c = i12;
                    aVar.f909d = i14;
                    aVar.f910e = i15;
                    aVar.b(aVar2);
                    i7++;
                    i6 = i13 + 1;
                }
                aVar.f911f = bVar.g;
                aVar.f913i = bVar.f858h;
                aVar.f854s = bVar.f859i;
                aVar.g = true;
                aVar.f914j = bVar.f860j;
                aVar.f915k = bVar.f861k;
                aVar.f916l = bVar.f862l;
                aVar.f917m = bVar.f863m;
                aVar.f918n = bVar.f864n;
                aVar.o = bVar.o;
                aVar.f919p = bVar.f865p;
                aVar.c(1);
                if (J(2)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i5 + " (index " + aVar.f854s + "): " + aVar);
                    PrintWriter printWriter = new PrintWriter(new p0());
                    aVar.f("  ", printWriter, false);
                    printWriter.close();
                }
                this.f1031d.add(aVar);
                i5++;
            }
        } else {
            this.f1031d = null;
        }
        this.f1035i.set(b0Var.f868f);
        String str3 = b0Var.g;
        if (str3 != null) {
            n C = C(str3);
            this.f1042q = C;
            q(C);
        }
        ArrayList<String> arrayList2 = b0Var.f869h;
        if (arrayList2 != null) {
            while (i4 < arrayList2.size()) {
                Bundle bundle = b0Var.f870i.get(i4);
                bundle.setClassLoader(this.f1040n.f1023d.getClassLoader());
                this.f1036j.put(arrayList2.get(i4), bundle);
                i4++;
            }
        }
        this.f1046w = new ArrayDeque<>(b0Var.f871j);
    }

    public final b0 V() {
        int i4;
        androidx.fragment.app.b[] bVarArr;
        ArrayList<String> arrayList;
        int size;
        Iterator it = f().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            s0 s0Var = (s0) it.next();
            if (s0Var.f1010e) {
                s0Var.f1010e = false;
                s0Var.c();
            }
        }
        Iterator it2 = f().iterator();
        while (it2.hasNext()) {
            ((s0) it2.next()).e();
        }
        y(true);
        this.f1048y = true;
        this.F.g = true;
        g0 g0Var = this.c;
        g0Var.getClass();
        HashMap hashMap = (HashMap) g0Var.c;
        ArrayList<e0> arrayList2 = new ArrayList<>(hashMap.size());
        Iterator it3 = hashMap.values().iterator();
        while (true) {
            bVarArr = null;
            bVarArr = null;
            if (!it3.hasNext()) {
                break;
            }
            f0 f0Var = (f0) it3.next();
            if (f0Var != null) {
                n nVar = f0Var.c;
                e0 e0Var = new e0(nVar);
                if (nVar.c <= -1 || e0Var.o != null) {
                    e0Var.o = nVar.f961d;
                } else {
                    Bundle bundle = new Bundle();
                    nVar.C(bundle);
                    nVar.Q.b(bundle);
                    b0 V = nVar.v.V();
                    if (V != null) {
                        bundle.putParcelable("android:support:fragments", V);
                    }
                    f0Var.f896a.j(false);
                    Bundle bundle2 = bundle.isEmpty() ? null : bundle;
                    if (nVar.G != null) {
                        f0Var.o();
                    }
                    if (nVar.f962e != null) {
                        if (bundle2 == null) {
                            bundle2 = new Bundle();
                        }
                        bundle2.putSparseParcelableArray("android:view_state", nVar.f962e);
                    }
                    if (nVar.f963f != null) {
                        if (bundle2 == null) {
                            bundle2 = new Bundle();
                        }
                        bundle2.putBundle("android:view_registry_state", nVar.f963f);
                    }
                    if (!nVar.I) {
                        if (bundle2 == null) {
                            bundle2 = new Bundle();
                        }
                        bundle2.putBoolean("android:user_visible_hint", nVar.I);
                    }
                    e0Var.o = bundle2;
                    if (nVar.f966j != null) {
                        if (bundle2 == null) {
                            e0Var.o = new Bundle();
                        }
                        e0Var.o.putString("android:target_state", nVar.f966j);
                        int i5 = nVar.f967k;
                        if (i5 != 0) {
                            e0Var.o.putInt("android:target_req_state", i5);
                        }
                    }
                }
                arrayList2.add(e0Var);
                if (J(2)) {
                    Log.v("FragmentManager", "Saved state of " + nVar + ": " + e0Var.o);
                }
            }
        }
        if (arrayList2.isEmpty()) {
            if (J(2)) {
                Log.v("FragmentManager", "saveAllState: no fragments!");
            }
            return null;
        }
        g0 g0Var2 = this.c;
        synchronized (((ArrayList) g0Var2.f903b)) {
            if (((ArrayList) g0Var2.f903b).isEmpty()) {
                arrayList = null;
            } else {
                arrayList = new ArrayList<>(((ArrayList) g0Var2.f903b).size());
                Iterator it4 = ((ArrayList) g0Var2.f903b).iterator();
                while (it4.hasNext()) {
                    n nVar2 = (n) it4.next();
                    arrayList.add(nVar2.g);
                    if (J(2)) {
                        Log.v("FragmentManager", "saveAllState: adding fragment (" + nVar2.g + "): " + nVar2);
                    }
                }
            }
        }
        ArrayList<androidx.fragment.app.a> arrayList3 = this.f1031d;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            bVarArr = new androidx.fragment.app.b[size];
            for (i4 = 0; i4 < size; i4++) {
                bVarArr[i4] = new androidx.fragment.app.b(this.f1031d.get(i4));
                if (J(2)) {
                    Log.v("FragmentManager", "saveAllState: adding back stack #" + i4 + ": " + this.f1031d.get(i4));
                }
            }
        }
        b0 b0Var = new b0();
        b0Var.c = arrayList2;
        b0Var.f866d = arrayList;
        b0Var.f867e = bVarArr;
        b0Var.f868f = this.f1035i.get();
        n nVar3 = this.f1042q;
        if (nVar3 != null) {
            b0Var.g = nVar3.g;
        }
        b0Var.f869h.addAll(this.f1036j.keySet());
        b0Var.f870i.addAll(this.f1036j.values());
        b0Var.f871j = new ArrayList<>(this.f1046w);
        return b0Var;
    }

    public final void W() {
        synchronized (this.f1029a) {
            boolean z3 = true;
            if (this.f1029a.size() != 1) {
                z3 = false;
            }
            if (z3) {
                this.f1040n.f1024e.removeCallbacks(this.G);
                this.f1040n.f1024e.post(this.G);
                d0();
            }
        }
    }

    public final void X(n nVar, boolean z3) {
        ViewGroup F = F(nVar);
        if (F == null || !(F instanceof t)) {
            return;
        }
        ((t) F).setDrawDisappearingViewsLast(!z3);
    }

    public final void Y(n nVar, d.c cVar) {
        if (nVar.equals(C(nVar.g)) && (nVar.f975u == null || nVar.t == this)) {
            nVar.M = cVar;
            return;
        }
        throw new IllegalArgumentException("Fragment " + nVar + " is not an active fragment of FragmentManager " + this);
    }

    public final void Z(n nVar) {
        if (nVar == null || (nVar.equals(C(nVar.g)) && (nVar.f975u == null || nVar.t == this))) {
            n nVar2 = this.f1042q;
            this.f1042q = nVar;
            q(nVar2);
            q(this.f1042q);
            return;
        }
        throw new IllegalArgumentException("Fragment " + nVar + " is not an active fragment of FragmentManager " + this);
    }

    public final f0 a(n nVar) {
        if (J(2)) {
            Log.v("FragmentManager", "add: " + nVar);
        }
        f0 g4 = g(nVar);
        nVar.t = this;
        g0 g0Var = this.c;
        g0Var.h(g4);
        if (!nVar.B) {
            g0Var.a(nVar);
            nVar.f970n = false;
            if (nVar.G == null) {
                nVar.K = false;
            }
            if (K(nVar)) {
                this.f1047x = true;
            }
        }
        return g4;
    }

    public final void a0(n nVar) {
        ViewGroup F = F(nVar);
        if (F != null) {
            n.b bVar = nVar.J;
            if ((bVar == null ? 0 : bVar.f983e) + (bVar == null ? 0 : bVar.f982d) + (bVar == null ? 0 : bVar.c) + (bVar == null ? 0 : bVar.f981b) > 0) {
                if (F.getTag(2131231272) == null) {
                    F.setTag(2131231272, nVar);
                }
                n nVar2 = (n) F.getTag(2131231272);
                n.b bVar2 = nVar.J;
                boolean z3 = bVar2 != null ? bVar2.f980a : false;
                if (nVar2.J == null) {
                    return;
                }
                nVar2.f().f980a = z3;
            }
        }
    }

    public final void b(d0 d0Var) {
        this.f1038l.add(d0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    @android.annotation.SuppressLint({"SyntheticAccessor"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(androidx.fragment.app.w<?> r3, androidx.activity.result.c r4, androidx.fragment.app.n r5) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.z.c(androidx.fragment.app.w, androidx.activity.result.c, androidx.fragment.app.n):void");
    }

    public final void c0() {
        Iterator it = this.c.e().iterator();
        while (it.hasNext()) {
            f0 f0Var = (f0) it.next();
            n nVar = f0Var.c;
            if (nVar.H) {
                if (this.f1030b) {
                    this.B = true;
                } else {
                    nVar.H = false;
                    f0Var.k();
                }
            }
        }
    }

    public final void d(n nVar) {
        if (J(2)) {
            Log.v("FragmentManager", "attach: " + nVar);
        }
        if (nVar.B) {
            nVar.B = false;
            if (nVar.f969m) {
                return;
            }
            this.c.a(nVar);
            if (J(2)) {
                Log.v("FragmentManager", "add from attach: " + nVar);
            }
            if (K(nVar)) {
                this.f1047x = true;
            }
        }
    }

    public final void d0() {
        synchronized (this.f1029a) {
            if (!this.f1029a.isEmpty()) {
                this.f1034h.f67a = true;
                return;
            }
            c cVar = this.f1034h;
            ArrayList<androidx.fragment.app.a> arrayList = this.f1031d;
            cVar.f67a = (arrayList != null ? arrayList.size() : 0) > 0 && M(this.f1041p);
        }
    }

    public final void e() {
        this.f1030b = false;
        this.D.clear();
        this.C.clear();
    }

    public final HashSet f() {
        HashSet hashSet = new HashSet();
        Iterator it = this.c.e().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((f0) it.next()).c.F;
            if (viewGroup != null) {
                hashSet.add(s0.f(viewGroup, H()));
            }
        }
        return hashSet;
    }

    public final f0 g(n nVar) {
        String str = nVar.g;
        g0 g0Var = this.c;
        f0 f0Var = (f0) ((HashMap) g0Var.c).get(str);
        if (f0Var != null) {
            return f0Var;
        }
        f0 f0Var2 = new f0(this.f1037k, g0Var, nVar);
        f0Var2.m(this.f1040n.f1023d.getClassLoader());
        f0Var2.f899e = this.f1039m;
        return f0Var2;
    }

    public final void h(n nVar) {
        if (J(2)) {
            Log.v("FragmentManager", "detach: " + nVar);
        }
        if (nVar.B) {
            return;
        }
        nVar.B = true;
        if (nVar.f969m) {
            if (J(2)) {
                Log.v("FragmentManager", "remove from detach: " + nVar);
            }
            g0 g0Var = this.c;
            synchronized (((ArrayList) g0Var.f903b)) {
                ((ArrayList) g0Var.f903b).remove(nVar);
            }
            nVar.f969m = false;
            if (K(nVar)) {
                this.f1047x = true;
            }
            a0(nVar);
        }
    }

    public final void i(Configuration configuration) {
        for (n nVar : this.c.g()) {
            if (nVar != null) {
                nVar.onConfigurationChanged(configuration);
                nVar.v.i(configuration);
            }
        }
    }

    public final boolean j() {
        if (this.f1039m < 1) {
            return false;
        }
        for (n nVar : this.c.g()) {
            if (nVar != null) {
                if (!nVar.A ? nVar.v.j() : false) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean k() {
        if (this.f1039m < 1) {
            return false;
        }
        ArrayList<n> arrayList = null;
        boolean z3 = false;
        for (n nVar : this.c.g()) {
            if (nVar != null && L(nVar)) {
                if (!nVar.A ? nVar.v.k() | false : false) {
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    arrayList.add(nVar);
                    z3 = true;
                }
            }
        }
        if (this.f1032e != null) {
            for (int i4 = 0; i4 < this.f1032e.size(); i4++) {
                n nVar2 = this.f1032e.get(i4);
                if (arrayList == null || !arrayList.contains(nVar2)) {
                    nVar2.getClass();
                }
            }
        }
        this.f1032e = arrayList;
        return z3;
    }

    public final void l() {
        this.A = true;
        y(true);
        Iterator it = f().iterator();
        while (it.hasNext()) {
            ((s0) it.next()).e();
        }
        t(-1);
        this.f1040n = null;
        this.o = null;
        this.f1041p = null;
        if (this.g != null) {
            Iterator<androidx.activity.a> it2 = this.f1034h.f68b.iterator();
            while (it2.hasNext()) {
                it2.next().cancel();
            }
            this.g = null;
        }
        androidx.activity.result.e eVar = this.t;
        if (eVar != null) {
            eVar.f76d.f(eVar.c);
            androidx.activity.result.e eVar2 = this.f1045u;
            eVar2.f76d.f(eVar2.c);
            androidx.activity.result.e eVar3 = this.v;
            eVar3.f76d.f(eVar3.c);
        }
    }

    public final void m() {
        for (n nVar : this.c.g()) {
            if (nVar != null) {
                nVar.J();
            }
        }
    }

    public final void n(boolean z3) {
        for (n nVar : this.c.g()) {
            if (nVar != null) {
                nVar.K(z3);
            }
        }
    }

    public final boolean o() {
        if (this.f1039m < 1) {
            return false;
        }
        for (n nVar : this.c.g()) {
            if (nVar != null) {
                if (!nVar.A ? nVar.v.o() : false) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void p() {
        if (this.f1039m < 1) {
            return;
        }
        for (n nVar : this.c.g()) {
            if (nVar != null && !nVar.A) {
                nVar.v.p();
            }
        }
    }

    public final void q(n nVar) {
        if (nVar == null || !nVar.equals(C(nVar.g))) {
            return;
        }
        nVar.t.getClass();
        boolean M = M(nVar);
        Boolean bool = nVar.f968l;
        if (bool == null || bool.booleanValue() != M) {
            nVar.f968l = Boolean.valueOf(M);
            nVar.A(M);
            a0 a0Var = nVar.v;
            a0Var.d0();
            a0Var.q(a0Var.f1042q);
        }
    }

    public final void r(boolean z3) {
        for (n nVar : this.c.g()) {
            if (nVar != null) {
                nVar.L(z3);
            }
        }
    }

    public final boolean s() {
        boolean z3 = false;
        if (this.f1039m < 1) {
            return false;
        }
        for (n nVar : this.c.g()) {
            if (nVar != null && L(nVar) && nVar.M()) {
                z3 = true;
            }
        }
        return z3;
    }

    public final void t(int i4) {
        try {
            this.f1030b = true;
            for (f0 f0Var : ((HashMap) this.c.c).values()) {
                if (f0Var != null) {
                    f0Var.f899e = i4;
                }
            }
            O(i4, false);
            Iterator it = f().iterator();
            while (it.hasNext()) {
                ((s0) it.next()).e();
            }
            this.f1030b = false;
            y(true);
        } catch (Throwable th) {
            this.f1030b = false;
            throw th;
        }
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        n nVar = this.f1041p;
        if (nVar != null) {
            sb.append(nVar.getClass().getSimpleName());
            sb.append("{");
            obj = this.f1041p;
        } else {
            w<?> wVar = this.f1040n;
            if (wVar == null) {
                sb.append("null");
                sb.append("}}");
                return sb.toString();
            }
            sb.append(wVar.getClass().getSimpleName());
            sb.append("{");
            obj = this.f1040n;
        }
        sb.append(Integer.toHexString(System.identityHashCode(obj)));
        sb.append("}");
        sb.append("}}");
        return sb.toString();
    }

    public final void u() {
        if (this.B) {
            this.B = false;
            c0();
        }
    }

    public final void v(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String a4 = p.g.a(str, "    ");
        g0 g0Var = this.c;
        g0Var.getClass();
        String str2 = str + "    ";
        HashMap hashMap = (HashMap) g0Var.c;
        if (!hashMap.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (f0 f0Var : hashMap.values()) {
                printWriter.print(str);
                if (f0Var != null) {
                    n nVar = f0Var.c;
                    printWriter.println(nVar);
                    nVar.e(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        ArrayList arrayList = (ArrayList) g0Var.f903b;
        int size3 = arrayList.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i4 = 0; i4 < size3; i4++) {
                n nVar2 = (n) arrayList.get(i4);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i4);
                printWriter.print(": ");
                printWriter.println(nVar2.toString());
            }
        }
        ArrayList<n> arrayList2 = this.f1032e;
        if (arrayList2 != null && (size2 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i5 = 0; i5 < size2; i5++) {
                n nVar3 = this.f1032e.get(i5);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i5);
                printWriter.print(": ");
                printWriter.println(nVar3.toString());
            }
        }
        ArrayList<androidx.fragment.app.a> arrayList3 = this.f1031d;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i6 = 0; i6 < size; i6++) {
                androidx.fragment.app.a aVar = this.f1031d.get(i6);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i6);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.f(a4, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f1035i.get());
        synchronized (this.f1029a) {
            int size4 = this.f1029a.size();
            if (size4 > 0) {
                printWriter.print(str);
                printWriter.println("Pending Actions:");
                for (int i7 = 0; i7 < size4; i7++) {
                    Object obj = (l) this.f1029a.get(i7);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i7);
                    printWriter.print(": ");
                    printWriter.println(obj);
                }
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f1040n);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.o);
        if (this.f1041p != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f1041p);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f1039m);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f1048y);
        printWriter.print(" mStopped=");
        printWriter.print(this.f1049z);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.A);
        if (this.f1047x) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f1047x);
        }
    }

    public final void w(l lVar, boolean z3) {
        if (!z3) {
            if (this.f1040n == null) {
                if (!this.A) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            if (N()) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.f1029a) {
            if (this.f1040n == null) {
                if (!z3) {
                    throw new IllegalStateException("Activity has been destroyed");
                }
            } else {
                this.f1029a.add(lVar);
                W();
            }
        }
    }

    public final void x(boolean z3) {
        if (this.f1030b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f1040n == null) {
            if (!this.A) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f1040n.f1024e.getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z3 && N()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.C == null) {
            this.C = new ArrayList<>();
            this.D = new ArrayList<>();
        }
        this.f1030b = false;
    }

    public final boolean y(boolean z3) {
        boolean z4;
        x(z3);
        boolean z5 = false;
        while (true) {
            ArrayList<androidx.fragment.app.a> arrayList = this.C;
            ArrayList<Boolean> arrayList2 = this.D;
            synchronized (this.f1029a) {
                if (this.f1029a.isEmpty()) {
                    z4 = false;
                } else {
                    int size = this.f1029a.size();
                    z4 = false;
                    for (int i4 = 0; i4 < size; i4++) {
                        z4 |= this.f1029a.get(i4).a(arrayList, arrayList2);
                    }
                    this.f1029a.clear();
                    this.f1040n.f1024e.removeCallbacks(this.G);
                }
            }
            if (!z4) {
                d0();
                u();
                this.c.b();
                return z5;
            }
            z5 = true;
            this.f1030b = true;
            try {
                T(this.C, this.D);
            } finally {
                e();
            }
        }
    }

    public final void z(androidx.fragment.app.a aVar, boolean z3) {
        if (z3 && (this.f1040n == null || this.A)) {
            return;
        }
        x(z3);
        aVar.a(this.C, this.D);
        this.f1030b = true;
        try {
            T(this.C, this.D);
            e();
            d0();
            u();
            this.c.b();
        } catch (Throwable th) {
            e();
            throw th;
        }
    }
}
