package u0;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public static final u0.a f3673a = new u0.a();

    /* renamed from: b, reason: collision with root package name */
    public static final ThreadLocal<WeakReference<n.b<ViewGroup, ArrayList<l>>>> f3674b = new ThreadLocal<>();
    public static final ArrayList<ViewGroup> c = new ArrayList<>();

    public static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
        public final l c;

        /* renamed from: d, reason: collision with root package name */
        public final ViewGroup f3675d;

        /* renamed from: u0.p$a$a, reason: collision with other inner class name */
        public class C0067a extends o {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ n.b f3676a;

            public C0067a(n.b bVar) {
                this.f3676a = bVar;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // u0.l.d
            public final void e(l lVar) {
                ((ArrayList) this.f3676a.getOrDefault(a.this.f3675d, null)).remove(lVar);
                lVar.w(this);
            }
        }

        public a(ViewGroup viewGroup, l lVar) {
            this.c = lVar;
            this.f3675d = viewGroup;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:11:0x004e  */
        /* JADX WARN: Removed duplicated region for block: B:128:0x01ee A[EDGE_INSN: B:128:0x01ee->B:129:0x01ee BREAK  A[LOOP:1: B:17:0x0087->B:29:0x01e4], SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:132:0x01f4  */
        /* JADX WARN: Removed duplicated region for block: B:142:0x0215  */
        /* JADX WARN: Removed duplicated region for block: B:151:0x0241  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x008c  */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean onPreDraw() {
            /*
                Method dump skipped, instructions count: 709
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: u0.p.a.onPreDraw():boolean");
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            ViewGroup viewGroup = this.f3675d;
            viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
            viewGroup.removeOnAttachStateChangeListener(this);
            p.c.remove(viewGroup);
            ArrayList<l> orDefault = p.b().getOrDefault(viewGroup, null);
            if (orDefault != null && orDefault.size() > 0) {
                Iterator<l> it = orDefault.iterator();
                while (it.hasNext()) {
                    it.next().y(viewGroup);
                }
            }
            this.c.j(true);
        }
    }

    public static void a(ViewGroup viewGroup, l lVar) {
        ArrayList<ViewGroup> arrayList = c;
        if (arrayList.contains(viewGroup)) {
            return;
        }
        WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
        if (viewGroup.isLaidOut()) {
            arrayList.add(viewGroup);
            if (lVar == null) {
                lVar = f3673a;
            }
            l clone = lVar.clone();
            ArrayList<l> orDefault = b().getOrDefault(viewGroup, null);
            if (orDefault != null && orDefault.size() > 0) {
                Iterator<l> it = orDefault.iterator();
                while (it.hasNext()) {
                    it.next().v(viewGroup);
                }
            }
            if (clone != null) {
                clone.i(viewGroup, true);
            }
            if (((k) viewGroup.getTag(2131231214)) != null) {
                throw null;
            }
            viewGroup.setTag(2131231214, null);
            if (clone != null) {
                a aVar = new a(viewGroup, clone);
                viewGroup.addOnAttachStateChangeListener(aVar);
                viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
            }
        }
    }

    public static n.b<ViewGroup, ArrayList<l>> b() {
        n.b<ViewGroup, ArrayList<l>> bVar;
        ThreadLocal<WeakReference<n.b<ViewGroup, ArrayList<l>>>> threadLocal = f3674b;
        WeakReference<n.b<ViewGroup, ArrayList<l>>> weakReference = threadLocal.get();
        if (weakReference != null && (bVar = weakReference.get()) != null) {
            return bVar;
        }
        n.b<ViewGroup, ArrayList<l>> bVar2 = new n.b<>();
        threadLocal.set(new WeakReference<>(bVar2));
        return bVar2;
    }
}
