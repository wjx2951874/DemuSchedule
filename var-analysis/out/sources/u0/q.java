package u0;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import u0.l;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class q extends l {
    public int B;

    /* renamed from: z, reason: collision with root package name */
    public ArrayList<l> f3678z = new ArrayList<>();
    public boolean A = true;
    public boolean C = false;
    public int D = 0;

    public class a extends o {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ l f3679a;

        public a(l lVar) {
            this.f3679a = lVar;
        }

        @Override // u0.l.d
        public final void e(l lVar) {
            this.f3679a.z();
            lVar.w(this);
        }
    }

    public static class b extends o {

        /* renamed from: a, reason: collision with root package name */
        public final q f3680a;

        public b(q qVar) {
            this.f3680a = qVar;
        }

        @Override // u0.o, u0.l.d
        public final void b(l lVar) {
            q qVar = this.f3680a;
            if (qVar.C) {
                return;
            }
            qVar.G();
            qVar.C = true;
        }

        @Override // u0.l.d
        public final void e(l lVar) {
            q qVar = this.f3680a;
            int i4 = qVar.B - 1;
            qVar.B = i4;
            if (i4 == 0) {
                qVar.C = false;
                qVar.n();
            }
            lVar.w(this);
        }
    }

    @Override // u0.l
    public final void B(l.c cVar) {
        this.f3665u = cVar;
        this.D |= 8;
        int size = this.f3678z.size();
        for (int i4 = 0; i4 < size; i4++) {
            this.f3678z.get(i4).B(cVar);
        }
    }

    @Override // u0.l
    public final void D(androidx.activity.result.c cVar) {
        super.D(cVar);
        this.D |= 4;
        if (this.f3678z != null) {
            for (int i4 = 0; i4 < this.f3678z.size(); i4++) {
                this.f3678z.get(i4).D(cVar);
            }
        }
    }

    @Override // u0.l
    public final void E() {
        this.D |= 2;
        int size = this.f3678z.size();
        for (int i4 = 0; i4 < size; i4++) {
            this.f3678z.get(i4).E();
        }
    }

    @Override // u0.l
    public final void F(long j4) {
        this.f3651d = j4;
    }

    @Override // u0.l
    public final String H(String str) {
        String H = super.H(str);
        for (int i4 = 0; i4 < this.f3678z.size(); i4++) {
            StringBuilder sb = new StringBuilder();
            sb.append(H);
            sb.append("\n");
            sb.append(this.f3678z.get(i4).H(str + "  "));
            H = sb.toString();
        }
        return H;
    }

    public final void I(l lVar) {
        this.f3678z.add(lVar);
        lVar.f3657k = this;
        long j4 = this.f3652e;
        if (j4 >= 0) {
            lVar.A(j4);
        }
        if ((this.D & 1) != 0) {
            lVar.C(this.f3653f);
        }
        if ((this.D & 2) != 0) {
            lVar.E();
        }
        if ((this.D & 4) != 0) {
            lVar.D(this.v);
        }
        if ((this.D & 8) != 0) {
            lVar.B(this.f3665u);
        }
    }

    @Override // u0.l
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public final void A(long j4) {
        ArrayList<l> arrayList;
        this.f3652e = j4;
        if (j4 < 0 || (arrayList = this.f3678z) == null) {
            return;
        }
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            this.f3678z.get(i4).A(j4);
        }
    }

    @Override // u0.l
    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public final void C(TimeInterpolator timeInterpolator) {
        this.D |= 1;
        ArrayList<l> arrayList = this.f3678z;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                this.f3678z.get(i4).C(timeInterpolator);
            }
        }
        this.f3653f = timeInterpolator;
    }

    public final void L(int i4) {
        if (i4 == 0) {
            this.A = true;
        } else if (i4 == 1) {
            this.A = false;
        } else {
            throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i4);
        }
    }

    @Override // u0.l
    public final void a(l.d dVar) {
        super.a(dVar);
    }

    @Override // u0.l
    public final void b(View view) {
        for (int i4 = 0; i4 < this.f3678z.size(); i4++) {
            this.f3678z.get(i4).b(view);
        }
        this.f3654h.add(view);
    }

    @Override // u0.l
    public final void d() {
        super.d();
        int size = this.f3678z.size();
        for (int i4 = 0; i4 < size; i4++) {
            this.f3678z.get(i4).d();
        }
    }

    @Override // u0.l
    public final void e(s sVar) {
        View view = sVar.f3684b;
        if (t(view)) {
            Iterator<l> it = this.f3678z.iterator();
            while (it.hasNext()) {
                l next = it.next();
                if (next.t(view)) {
                    next.e(sVar);
                    sVar.c.add(next);
                }
            }
        }
    }

    @Override // u0.l
    public final void g(s sVar) {
        int size = this.f3678z.size();
        for (int i4 = 0; i4 < size; i4++) {
            this.f3678z.get(i4).g(sVar);
        }
    }

    @Override // u0.l
    public final void h(s sVar) {
        View view = sVar.f3684b;
        if (t(view)) {
            Iterator<l> it = this.f3678z.iterator();
            while (it.hasNext()) {
                l next = it.next();
                if (next.t(view)) {
                    next.h(sVar);
                    sVar.c.add(next);
                }
            }
        }
    }

    @Override // u0.l
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public final l clone() {
        q qVar = (q) super.clone();
        qVar.f3678z = new ArrayList<>();
        int size = this.f3678z.size();
        for (int i4 = 0; i4 < size; i4++) {
            l clone = this.f3678z.get(i4).clone();
            qVar.f3678z.add(clone);
            clone.f3657k = qVar;
        }
        return qVar;
    }

    @Override // u0.l
    public final void m(ViewGroup viewGroup, p.c cVar, p.c cVar2, ArrayList<s> arrayList, ArrayList<s> arrayList2) {
        long j4 = this.f3651d;
        int size = this.f3678z.size();
        for (int i4 = 0; i4 < size; i4++) {
            l lVar = this.f3678z.get(i4);
            if (j4 > 0 && (this.A || i4 == 0)) {
                long j5 = lVar.f3651d;
                if (j5 > 0) {
                    lVar.F(j5 + j4);
                } else {
                    lVar.F(j4);
                }
            }
            lVar.m(viewGroup, cVar, cVar2, arrayList, arrayList2);
        }
    }

    @Override // u0.l
    public final void v(View view) {
        super.v(view);
        int size = this.f3678z.size();
        for (int i4 = 0; i4 < size; i4++) {
            this.f3678z.get(i4).v(view);
        }
    }

    @Override // u0.l
    public final void w(l.d dVar) {
        super.w(dVar);
    }

    @Override // u0.l
    public final void x(View view) {
        for (int i4 = 0; i4 < this.f3678z.size(); i4++) {
            this.f3678z.get(i4).x(view);
        }
        this.f3654h.remove(view);
    }

    @Override // u0.l
    public final void y(ViewGroup viewGroup) {
        super.y(viewGroup);
        int size = this.f3678z.size();
        for (int i4 = 0; i4 < size; i4++) {
            this.f3678z.get(i4).y(viewGroup);
        }
    }

    @Override // u0.l
    public final void z() {
        if (this.f3678z.isEmpty()) {
            G();
            n();
            return;
        }
        b bVar = new b(this);
        Iterator<l> it = this.f3678z.iterator();
        while (it.hasNext()) {
            it.next().a(bVar);
        }
        this.B = this.f3678z.size();
        if (this.A) {
            Iterator<l> it2 = this.f3678z.iterator();
            while (it2.hasNext()) {
                it2.next().z();
            }
            return;
        }
        for (int i4 = 1; i4 < this.f3678z.size(); i4++) {
            this.f3678z.get(i4 - 1).a(new a(this.f3678z.get(i4)));
        }
        l lVar = this.f3678z.get(0);
        if (lVar != null) {
            lVar.z();
        }
    }
}
