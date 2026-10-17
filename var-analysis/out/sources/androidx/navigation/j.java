package androidx.navigation;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.fragment.app.g0;
import androidx.navigation.i;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class j extends i implements Iterable<i> {

    /* renamed from: k, reason: collision with root package name */
    public final n.i<i> f1162k;

    /* renamed from: l, reason: collision with root package name */
    public int f1163l;

    /* renamed from: m, reason: collision with root package name */
    public String f1164m;

    public class a implements Iterator<i> {
        public int c = -1;

        /* renamed from: d, reason: collision with root package name */
        public boolean f1165d = false;

        public a() {
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.c + 1 < j.this.f1162k.f();
        }

        @Override // java.util.Iterator
        public final i next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.f1165d = true;
            n.i<i> iVar = j.this.f1162k;
            int i4 = this.c + 1;
            this.c = i4;
            return iVar.g(i4);
        }

        @Override // java.util.Iterator
        public final void remove() {
            if (!this.f1165d) {
                throw new IllegalStateException("You must call next() before you can remove an element");
            }
            j jVar = j.this;
            jVar.f1162k.g(this.c).f1153d = null;
            n.i<i> iVar = jVar.f1162k;
            int i4 = this.c;
            Object[] objArr = iVar.f3073e;
            Object obj = objArr[i4];
            Object obj2 = n.i.g;
            if (obj != obj2) {
                objArr[i4] = obj2;
                iVar.c = true;
            }
            this.c = i4 - 1;
            this.f1165d = false;
        }
    }

    public j(q<? extends j> qVar) {
        super(qVar);
        this.f1162k = new n.i<>();
    }

    @Override // androidx.navigation.i
    public final i.a d(g0 g0Var) {
        i.a d4 = super.d(g0Var);
        a aVar = new a();
        while (aVar.hasNext()) {
            i.a d5 = ((i) aVar.next()).d(g0Var);
            if (d5 != null && (d4 == null || d5.compareTo(d4) > 0)) {
                d4 = d5;
            }
        }
        return d4;
    }

    @Override // androidx.navigation.i
    public final void e(Context context, AttributeSet attributeSet) {
        super.e(context, attributeSet);
        TypedArray obtainAttributes = context.getResources().obtainAttributes(attributeSet, s.E0);
        int resourceId = obtainAttributes.getResourceId(0, 0);
        if (resourceId != this.f1154e) {
            this.f1163l = resourceId;
            this.f1164m = null;
            this.f1164m = i.c(context, resourceId);
            obtainAttributes.recycle();
            return;
        }
        throw new IllegalArgumentException("Start destination " + resourceId + " cannot use the same id as the graph " + this);
    }

    public final void f(i iVar) {
        int i4 = iVar.f1154e;
        if (i4 == 0) {
            throw new IllegalArgumentException("Destinations must have an id. Call setId() or include an android:id in your navigation XML.");
        }
        if (i4 == this.f1154e) {
            throw new IllegalArgumentException("Destination " + iVar + " cannot have the same id as graph " + this);
        }
        n.i<i> iVar2 = this.f1162k;
        i iVar3 = (i) iVar2.d(i4, null);
        if (iVar3 == iVar) {
            return;
        }
        if (iVar.f1153d != null) {
            throw new IllegalStateException("Destination already has a parent set. Call NavGraph.remove() to remove the previous parent.");
        }
        if (iVar3 != null) {
            iVar3.f1153d = null;
        }
        iVar.f1153d = this;
        iVar2.e(iVar.f1154e, iVar);
    }

    public final i g(int i4, boolean z3) {
        j jVar;
        i iVar = (i) this.f1162k.d(i4, null);
        if (iVar != null) {
            return iVar;
        }
        if (!z3 || (jVar = this.f1153d) == null) {
            return null;
        }
        return jVar.g(i4, true);
    }

    @Override // java.lang.Iterable
    public final Iterator<i> iterator() {
        return new a();
    }

    @Override // androidx.navigation.i
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" startDestination=");
        i g = g(this.f1163l, true);
        if (g == null) {
            str = this.f1164m;
            if (str == null) {
                sb.append("0x");
                str = Integer.toHexString(this.f1163l);
            }
        } else {
            sb.append("{");
            sb.append(g.toString());
            str = "}";
        }
        sb.append(str);
        return sb.toString();
    }
}
