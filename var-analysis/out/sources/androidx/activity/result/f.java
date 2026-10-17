package androidx.activity.result;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.activity.result.f;
import androidx.lifecycle.d;
import androidx.lifecycle.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public Random f77a = new Random();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f78b = new HashMap();
    public final HashMap c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f79d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public ArrayList<String> f80e = new ArrayList<>();

    /* renamed from: f, reason: collision with root package name */
    public final transient HashMap f81f = new HashMap();
    public final HashMap g = new HashMap();

    /* renamed from: h, reason: collision with root package name */
    public final Bundle f82h = new Bundle();

    public static class a<O> {

        /* renamed from: a, reason: collision with root package name */
        public final androidx.activity.result.b<O> f83a;

        /* renamed from: b, reason: collision with root package name */
        public final b.a<?, O> f84b;

        public a(androidx.activity.result.b<O> bVar, b.a<?, O> aVar) {
            this.f83a = bVar;
            this.f84b = aVar;
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final androidx.lifecycle.d f85a;

        /* renamed from: b, reason: collision with root package name */
        public final ArrayList<androidx.lifecycle.f> f86b = new ArrayList<>();

        public b(androidx.lifecycle.d dVar) {
            this.f85a = dVar;
        }
    }

    public final boolean a(int i4, int i5, Intent intent) {
        androidx.activity.result.b<O> bVar;
        String str = (String) this.f78b.get(Integer.valueOf(i4));
        if (str == null) {
            return false;
        }
        this.f80e.remove(str);
        a aVar = (a) this.f81f.get(str);
        if (aVar != null && (bVar = aVar.f83a) != 0) {
            bVar.a(aVar.f84b.c(intent, i5));
            return true;
        }
        this.g.remove(str);
        this.f82h.putParcelable(str, new androidx.activity.result.a(intent, i5));
        return true;
    }

    public abstract void b(int i4, b.a aVar, @SuppressLint({"UnknownNullness"}) Object obj);

    public final d c(final String str, androidx.lifecycle.h hVar, final b.a aVar, final androidx.activity.result.b bVar) {
        i j4 = hVar.j();
        if (j4.f1089b.a(d.c.STARTED)) {
            throw new IllegalStateException("LifecycleOwner " + hVar + " is attempting to register while current state is " + j4.f1089b + ". LifecycleOwners must call register before they are STARTED.");
        }
        int e4 = e(str);
        HashMap hashMap = this.f79d;
        b bVar2 = (b) hashMap.get(str);
        if (bVar2 == null) {
            bVar2 = new b(j4);
        }
        androidx.lifecycle.f fVar = new androidx.lifecycle.f() { // from class: androidx.activity.result.ActivityResultRegistry$1
            @Override // androidx.lifecycle.f
            public final void c(androidx.lifecycle.h hVar2, d.b bVar3) {
                boolean equals = d.b.ON_START.equals(bVar3);
                String str2 = str;
                f fVar2 = f.this;
                if (!equals) {
                    if (d.b.ON_STOP.equals(bVar3)) {
                        fVar2.f81f.remove(str2);
                        return;
                    } else {
                        if (d.b.ON_DESTROY.equals(bVar3)) {
                            fVar2.f(str2);
                            return;
                        }
                        return;
                    }
                }
                HashMap hashMap2 = fVar2.f81f;
                b bVar4 = bVar;
                b.a aVar2 = aVar;
                hashMap2.put(str2, new f.a(bVar4, aVar2));
                HashMap hashMap3 = fVar2.g;
                if (hashMap3.containsKey(str2)) {
                    Object obj = hashMap3.get(str2);
                    hashMap3.remove(str2);
                    bVar4.a(obj);
                }
                Bundle bundle = fVar2.f82h;
                a aVar3 = (a) bundle.getParcelable(str2);
                if (aVar3 != null) {
                    bundle.remove(str2);
                    bVar4.a(aVar2.c(aVar3.f72d, aVar3.c));
                }
            }
        };
        bVar2.f85a.a(fVar);
        bVar2.f86b.add(fVar);
        hashMap.put(str, bVar2);
        return new d(this, str, e4, aVar);
    }

    public final e d(String str, b.a aVar, androidx.activity.result.b bVar) {
        int e4 = e(str);
        this.f81f.put(str, new a(bVar, aVar));
        HashMap hashMap = this.g;
        if (hashMap.containsKey(str)) {
            Object obj = hashMap.get(str);
            hashMap.remove(str);
            bVar.a(obj);
        }
        Bundle bundle = this.f82h;
        androidx.activity.result.a aVar2 = (androidx.activity.result.a) bundle.getParcelable(str);
        if (aVar2 != null) {
            bundle.remove(str);
            bVar.a(aVar.c(aVar2.f72d, aVar2.c));
        }
        return new e(this, str, e4, aVar);
    }

    public final int e(String str) {
        int nextInt;
        HashMap hashMap;
        HashMap hashMap2 = this.c;
        Integer num = (Integer) hashMap2.get(str);
        if (num != null) {
            return num.intValue();
        }
        do {
            nextInt = this.f77a.nextInt(2147418112) + 65536;
            hashMap = this.f78b;
        } while (hashMap.containsKey(Integer.valueOf(nextInt)));
        hashMap.put(Integer.valueOf(nextInt), str);
        hashMap2.put(str, Integer.valueOf(nextInt));
        return nextInt;
    }

    public final void f(String str) {
        Integer num;
        if (!this.f80e.contains(str) && (num = (Integer) this.c.remove(str)) != null) {
            this.f78b.remove(num);
        }
        this.f81f.remove(str);
        HashMap hashMap = this.g;
        if (hashMap.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + hashMap.get(str));
            hashMap.remove(str);
        }
        Bundle bundle = this.f82h;
        if (bundle.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + bundle.getParcelable(str));
            bundle.remove(str);
        }
        HashMap hashMap2 = this.f79d;
        b bVar = (b) hashMap2.get(str);
        if (bVar != null) {
            ArrayList<androidx.lifecycle.f> arrayList = bVar.f86b;
            Iterator<androidx.lifecycle.f> it = arrayList.iterator();
            while (it.hasNext()) {
                bVar.f85a.b(it.next());
            }
            arrayList.clear();
            hashMap2.remove(str);
        }
    }
}
