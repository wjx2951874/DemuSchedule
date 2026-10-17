package androidx.fragment.app;

import android.util.Log;
import androidx.fragment.app.h0;
import androidx.fragment.app.n;
import androidx.fragment.app.z;
import com.xiaomi.xms.wearable.node.DataSubscribeResult;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import org.yaml.snakeyaml.emitter.Emitter;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a extends h0 implements z.l {

    /* renamed from: q, reason: collision with root package name */
    public final z f852q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f853r;

    /* renamed from: s, reason: collision with root package name */
    public int f854s;

    public a(z zVar) {
        zVar.G();
        w<?> wVar = zVar.f1040n;
        if (wVar != null) {
            wVar.f1023d.getClassLoader();
        }
        this.f854s = -1;
        this.f852q = zVar;
    }

    @Override // androidx.fragment.app.z.l
    public final boolean a(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2) {
        if (z.J(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.g) {
            return true;
        }
        z zVar = this.f852q;
        if (zVar.f1031d == null) {
            zVar.f1031d = new ArrayList<>();
        }
        zVar.f1031d.add(this);
        return true;
    }

    public final void c(int i4) {
        if (this.g) {
            if (z.J(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i4);
            }
            ArrayList<h0.a> arrayList = this.f907a;
            int size = arrayList.size();
            for (int i5 = 0; i5 < size; i5++) {
                h0.a aVar = arrayList.get(i5);
                n nVar = aVar.f921b;
                if (nVar != null) {
                    nVar.f974s += i4;
                    if (z.J(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + aVar.f921b + " to " + aVar.f921b.f974s);
                    }
                }
            }
        }
    }

    public final int d(boolean z3) {
        if (this.f853r) {
            throw new IllegalStateException("commit already called");
        }
        if (z.J(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new p0());
            f("  ", printWriter, true);
            printWriter.close();
        }
        this.f853r = true;
        boolean z4 = this.g;
        z zVar = this.f852q;
        this.f854s = z4 ? zVar.f1035i.getAndIncrement() : -1;
        zVar.w(this, z3);
        return this.f854s;
    }

    public final void e(int i4, n nVar, String str, int i5) {
        Class<?> cls = nVar.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str2 = nVar.f979z;
            if (str2 != null && !str.equals(str2)) {
                throw new IllegalStateException("Can't change tag of fragment " + nVar + ": was " + nVar.f979z + " now " + str);
            }
            nVar.f979z = str;
        }
        if (i4 != 0) {
            if (i4 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + nVar + " with tag " + str + " to container view with no id");
            }
            int i6 = nVar.f977x;
            if (i6 != 0 && i6 != i4) {
                throw new IllegalStateException("Can't change container ID of fragment " + nVar + ": was " + nVar.f977x + " now " + i4);
            }
            nVar.f977x = i4;
            nVar.f978y = i4;
        }
        b(new h0.a(i5, nVar));
        nVar.t = this.f852q;
    }

    public final void f(String str, PrintWriter printWriter, boolean z3) {
        String str2;
        if (z3) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f913i);
            printWriter.print(" mIndex=");
            printWriter.print(this.f854s);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f853r);
            if (this.f911f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f911f));
            }
            if (this.f908b != 0 || this.c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f908b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.c));
            }
            if (this.f909d != 0 || this.f910e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f909d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f910e));
            }
            if (this.f914j != 0 || this.f915k != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f914j));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f915k);
            }
            if (this.f916l != 0 || this.f917m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f916l));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f917m);
            }
        }
        ArrayList<h0.a> arrayList = this.f907a;
        if (arrayList.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            h0.a aVar = arrayList.get(i4);
            switch (aVar.f920a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case Emitter.MAX_INDENT /* 10 */:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + aVar.f920a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i4);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(aVar.f921b);
            if (z3) {
                if (aVar.c != 0 || aVar.f922d != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.c));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f922d));
                }
                if (aVar.f923e != 0 || aVar.f924f != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f923e));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f924f));
                }
            }
        }
    }

    public final void g() {
        ArrayList<h0.a> arrayList = this.f907a;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            h0.a aVar = arrayList.get(i4);
            n nVar = aVar.f921b;
            if (nVar != null) {
                if (nVar.J != null) {
                    nVar.f().f980a = false;
                }
                int i5 = this.f911f;
                if (nVar.J != null || i5 != 0) {
                    nVar.f();
                    nVar.J.f984f = i5;
                }
                ArrayList<String> arrayList2 = this.f918n;
                ArrayList<String> arrayList3 = this.o;
                nVar.f();
                n.b bVar = nVar.J;
                bVar.g = arrayList2;
                bVar.f985h = arrayList3;
            }
            int i6 = aVar.f920a;
            z zVar = this.f852q;
            switch (i6) {
                case 1:
                    nVar.Q(aVar.c, aVar.f922d, aVar.f923e, aVar.f924f);
                    zVar.X(nVar, false);
                    zVar.a(nVar);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f920a);
                case 3:
                    nVar.Q(aVar.c, aVar.f922d, aVar.f923e, aVar.f924f);
                    zVar.S(nVar);
                    break;
                case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                    nVar.Q(aVar.c, aVar.f922d, aVar.f923e, aVar.f924f);
                    zVar.I(nVar);
                    break;
                case 5:
                    nVar.Q(aVar.c, aVar.f922d, aVar.f923e, aVar.f924f);
                    zVar.X(nVar, false);
                    z.b0(nVar);
                    break;
                case 6:
                    nVar.Q(aVar.c, aVar.f922d, aVar.f923e, aVar.f924f);
                    zVar.h(nVar);
                    break;
                case 7:
                    nVar.Q(aVar.c, aVar.f922d, aVar.f923e, aVar.f924f);
                    zVar.X(nVar, false);
                    zVar.d(nVar);
                    break;
                case 8:
                    zVar.Z(nVar);
                    break;
                case 9:
                    zVar.Z(null);
                    break;
                case Emitter.MAX_INDENT /* 10 */:
                    zVar.Y(nVar, aVar.f925h);
                    break;
            }
        }
    }

    public final void h() {
        ArrayList<h0.a> arrayList = this.f907a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            h0.a aVar = arrayList.get(size);
            n nVar = aVar.f921b;
            if (nVar != null) {
                if (nVar.J != null) {
                    nVar.f().f980a = true;
                }
                int i4 = this.f911f;
                int i5 = i4 != 4097 ? i4 != 4099 ? i4 != 8194 ? 0 : 4097 : 4099 : 8194;
                if (nVar.J != null || i5 != 0) {
                    nVar.f();
                    nVar.J.f984f = i5;
                }
                ArrayList<String> arrayList2 = this.o;
                ArrayList<String> arrayList3 = this.f918n;
                nVar.f();
                n.b bVar = nVar.J;
                bVar.g = arrayList2;
                bVar.f985h = arrayList3;
            }
            int i6 = aVar.f920a;
            z zVar = this.f852q;
            switch (i6) {
                case 1:
                    nVar.Q(aVar.c, aVar.f922d, aVar.f923e, aVar.f924f);
                    zVar.X(nVar, true);
                    zVar.S(nVar);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f920a);
                case 3:
                    nVar.Q(aVar.c, aVar.f922d, aVar.f923e, aVar.f924f);
                    zVar.a(nVar);
                    break;
                case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                    nVar.Q(aVar.c, aVar.f922d, aVar.f923e, aVar.f924f);
                    zVar.getClass();
                    z.b0(nVar);
                    break;
                case 5:
                    nVar.Q(aVar.c, aVar.f922d, aVar.f923e, aVar.f924f);
                    zVar.X(nVar, true);
                    zVar.I(nVar);
                    break;
                case 6:
                    nVar.Q(aVar.c, aVar.f922d, aVar.f923e, aVar.f924f);
                    zVar.d(nVar);
                    break;
                case 7:
                    nVar.Q(aVar.c, aVar.f922d, aVar.f923e, aVar.f924f);
                    zVar.X(nVar, true);
                    zVar.h(nVar);
                    break;
                case 8:
                    zVar.Z(null);
                    break;
                case 9:
                    zVar.Z(nVar);
                    break;
                case Emitter.MAX_INDENT /* 10 */:
                    zVar.Y(nVar, aVar.g);
                    break;
            }
        }
    }

    public final a i(n nVar) {
        z zVar;
        if (nVar == null || (zVar = nVar.t) == null || zVar == this.f852q) {
            b(new h0.a(8, nVar));
            return this;
        }
        throw new IllegalStateException("Cannot setPrimaryNavigation for Fragment attached to a different FragmentManager. Fragment " + nVar.toString() + " is already attached to a FragmentManager.");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f854s >= 0) {
            sb.append(" #");
            sb.append(this.f854s);
        }
        if (this.f913i != null) {
            sb.append(" ");
            sb.append(this.f913i);
        }
        sb.append("}");
        return sb.toString();
    }
}
