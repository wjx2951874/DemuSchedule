package androidx.activity;

import android.annotation.SuppressLint;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.d;
import androidx.lifecycle.f;
import androidx.lifecycle.h;
import androidx.lifecycle.i;
import java.util.ArrayDeque;
import java.util.Iterator;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class OnBackPressedDispatcher {

    /* renamed from: a, reason: collision with root package name */
    public final Runnable f56a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayDeque<d> f57b = new ArrayDeque<>();

    public class LifecycleOnBackPressedCancellable implements f, androidx.activity.a {

        /* renamed from: a, reason: collision with root package name */
        public final androidx.lifecycle.d f58a;

        /* renamed from: b, reason: collision with root package name */
        public final d f59b;
        public a c;

        public LifecycleOnBackPressedCancellable(androidx.lifecycle.d dVar, d dVar2) {
            this.f58a = dVar;
            this.f59b = dVar2;
            dVar.a(this);
        }

        @Override // androidx.lifecycle.f
        public final void c(h hVar, d.b bVar) {
            if (bVar == d.b.ON_START) {
                OnBackPressedDispatcher onBackPressedDispatcher = OnBackPressedDispatcher.this;
                ArrayDeque<d> arrayDeque = onBackPressedDispatcher.f57b;
                d dVar = this.f59b;
                arrayDeque.add(dVar);
                a aVar = onBackPressedDispatcher.new a(dVar);
                dVar.f68b.add(aVar);
                this.c = aVar;
                return;
            }
            if (bVar != d.b.ON_STOP) {
                if (bVar == d.b.ON_DESTROY) {
                    cancel();
                }
            } else {
                a aVar2 = this.c;
                if (aVar2 != null) {
                    aVar2.cancel();
                }
            }
        }

        @Override // androidx.activity.a
        public final void cancel() {
            this.f58a.b(this);
            this.f59b.f68b.remove(this);
            a aVar = this.c;
            if (aVar != null) {
                aVar.cancel();
                this.c = null;
            }
        }
    }

    public class a implements androidx.activity.a {

        /* renamed from: a, reason: collision with root package name */
        public final d f61a;

        public a(d dVar) {
            this.f61a = dVar;
        }

        @Override // androidx.activity.a
        public final void cancel() {
            ArrayDeque<d> arrayDeque = OnBackPressedDispatcher.this.f57b;
            d dVar = this.f61a;
            arrayDeque.remove(dVar);
            dVar.f68b.remove(this);
        }
    }

    public OnBackPressedDispatcher(ComponentActivity.a aVar) {
        this.f56a = aVar;
    }

    @SuppressLint({"LambdaLast"})
    public final void a(h hVar, d dVar) {
        i j4 = hVar.j();
        if (j4.f1089b == d.c.DESTROYED) {
            return;
        }
        dVar.f68b.add(new LifecycleOnBackPressedCancellable(j4, dVar));
    }

    public final void b() {
        Iterator<d> descendingIterator = this.f57b.descendingIterator();
        while (descendingIterator.hasNext()) {
            d next = descendingIterator.next();
            if (next.f67a) {
                next.a();
                return;
            }
        }
        Runnable runnable = this.f56a;
        if (runnable != null) {
            runnable.run();
        }
    }
}
