package d;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class n implements Runnable {
    public final /* synthetic */ j c;

    public class a extends androidx.navigation.s {
        public a() {
        }

        @Override // g0.a0
        public final void a() {
            n nVar = n.this;
            nVar.c.f2225q.setAlpha(1.0f);
            j jVar = nVar.c;
            jVar.t.d(null);
            jVar.t = null;
        }

        @Override // androidx.navigation.s, g0.a0
        public final void d() {
            n.this.c.f2225q.setVisibility(0);
        }
    }

    public n(j jVar) {
        this.c = jVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r5 = this;
            d.j r0 = r5.c
            android.widget.PopupWindow r1 = r0.f2226r
            androidx.appcompat.widget.ActionBarContextView r2 = r0.f2225q
            r3 = 55
            r4 = 0
            r1.showAtLocation(r2, r3, r4, r4)
            g0.z r1 = r0.t
            if (r1 == 0) goto L13
            r1.b()
        L13:
            boolean r1 = r0.v
            if (r1 == 0) goto L25
            android.view.ViewGroup r1 = r0.f2229w
            if (r1 == 0) goto L25
            java.util.WeakHashMap<android.view.View, java.lang.String> r2 = g0.s.f2530a
            boolean r1 = r1.isLaidOut()
            if (r1 == 0) goto L25
            r1 = 1
            goto L26
        L25:
            r1 = 0
        L26:
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r1 == 0) goto L44
            androidx.appcompat.widget.ActionBarContextView r1 = r0.f2225q
            r3 = 0
            r1.setAlpha(r3)
            androidx.appcompat.widget.ActionBarContextView r1 = r0.f2225q
            g0.z r1 = g0.s.a(r1)
            r1.a(r2)
            r0.t = r1
            d.n$a r0 = new d.n$a
            r0.<init>()
            r1.d(r0)
            goto L4e
        L44:
            androidx.appcompat.widget.ActionBarContextView r1 = r0.f2225q
            r1.setAlpha(r2)
            androidx.appcompat.widget.ActionBarContextView r0 = r0.f2225q
            r0.setVisibility(r4)
        L4e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: d.n.run():void");
    }
}
