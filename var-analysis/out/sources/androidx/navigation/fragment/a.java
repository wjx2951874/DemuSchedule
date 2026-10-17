package androidx.navigation.fragment;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import androidx.fragment.app.z;
import androidx.fragment.app.z.m;
import androidx.navigation.i;
import androidx.navigation.q;
import androidx.navigation.s;
import java.util.ArrayDeque;
import java.util.Iterator;

@q.a("fragment")
/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a extends q<C0009a> {

    /* renamed from: a, reason: collision with root package name */
    public final Context f1139a;

    /* renamed from: b, reason: collision with root package name */
    public final z f1140b;
    public final int c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayDeque<Integer> f1141d = new ArrayDeque<>();

    /* renamed from: androidx.navigation.fragment.a$a, reason: collision with other inner class name */
    public static class C0009a extends i {

        /* renamed from: k, reason: collision with root package name */
        public String f1142k;

        public C0009a(q<? extends C0009a> qVar) {
            super(qVar);
        }

        @Override // androidx.navigation.i
        public final void e(Context context, AttributeSet attributeSet) {
            super.e(context, attributeSet);
            TypedArray obtainAttributes = context.getResources().obtainAttributes(attributeSet, s.g);
            String string = obtainAttributes.getString(0);
            if (string != null) {
                this.f1142k = string;
            }
            obtainAttributes.recycle();
        }

        @Override // androidx.navigation.i
        public final String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(super.toString());
            sb.append(" class=");
            String str = this.f1142k;
            if (str == null) {
                str = "null";
            }
            sb.append(str);
            return sb.toString();
        }
    }

    public a(Context context, z zVar, int i4) {
        this.f1139a = context;
        this.f1140b = zVar;
        this.c = i4;
    }

    public static String f(int i4, int i5) {
        return i4 + "-" + i5;
    }

    @Override // androidx.navigation.q
    public final C0009a a() {
        return new C0009a(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0106  */
    @Override // androidx.navigation.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.navigation.i b(androidx.navigation.i r10, android.os.Bundle r11, androidx.navigation.n r12) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.fragment.a.b(androidx.navigation.i, android.os.Bundle, androidx.navigation.n):androidx.navigation.i");
    }

    @Override // androidx.navigation.q
    public final void c(Bundle bundle) {
        int[] intArray = bundle.getIntArray("androidx-nav-fragment:navigator:backStackIds");
        if (intArray != null) {
            ArrayDeque<Integer> arrayDeque = this.f1141d;
            arrayDeque.clear();
            for (int i4 : intArray) {
                arrayDeque.add(Integer.valueOf(i4));
            }
        }
    }

    @Override // androidx.navigation.q
    public final Bundle d() {
        Bundle bundle = new Bundle();
        ArrayDeque<Integer> arrayDeque = this.f1141d;
        int[] iArr = new int[arrayDeque.size()];
        Iterator<Integer> it = arrayDeque.iterator();
        int i4 = 0;
        while (it.hasNext()) {
            iArr[i4] = it.next().intValue();
            i4++;
        }
        bundle.putIntArray("androidx-nav-fragment:navigator:backStackIds", iArr);
        return bundle;
    }

    @Override // androidx.navigation.q
    public final boolean e() {
        ArrayDeque<Integer> arrayDeque = this.f1141d;
        if (arrayDeque.isEmpty()) {
            return false;
        }
        z zVar = this.f1140b;
        if (zVar.N()) {
            Log.i("FragmentNavigator", "Ignoring popBackStack() call: FragmentManager has already saved its state");
            return false;
        }
        zVar.w(zVar.new m(f(arrayDeque.size(), arrayDeque.peekLast().intValue()), -1), false);
        arrayDeque.removeLast();
        return true;
    }
}
