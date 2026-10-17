package i2;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class k {
    public float c;

    /* renamed from: e, reason: collision with root package name */
    public WeakReference<b> f2734e;

    /* renamed from: f, reason: collision with root package name */
    public k2.d f2735f;

    /* renamed from: a, reason: collision with root package name */
    public final TextPaint f2731a = new TextPaint(1);

    /* renamed from: b, reason: collision with root package name */
    public final a f2732b = new a();

    /* renamed from: d, reason: collision with root package name */
    public boolean f2733d = true;

    public class a extends androidx.activity.result.c {
        public a() {
        }

        @Override // androidx.activity.result.c
        public final void i(int i4) {
            k kVar = k.this;
            kVar.f2733d = true;
            b bVar = kVar.f2734e.get();
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // androidx.activity.result.c
        public final void k(Typeface typeface, boolean z3) {
            if (z3) {
                return;
            }
            k kVar = k.this;
            kVar.f2733d = true;
            b bVar = kVar.f2734e.get();
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    public interface b {
        void a();

        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public k(b bVar) {
        this.f2734e = new WeakReference<>(null);
        this.f2734e = new WeakReference<>(bVar);
    }

    public final float a(String str) {
        if (!this.f2733d) {
            return this.c;
        }
        float measureText = str == null ? 0.0f : this.f2731a.measureText((CharSequence) str, 0, str.length());
        this.c = measureText;
        this.f2733d = false;
        return measureText;
    }

    public final void b(k2.d dVar, Context context) {
        if (this.f2735f != dVar) {
            this.f2735f = dVar;
            if (dVar != null) {
                TextPaint textPaint = this.f2731a;
                dVar.a();
                dVar.d(textPaint, dVar.f2861n);
                a aVar = this.f2732b;
                dVar.b(context, new k2.e(dVar, textPaint, aVar));
                b bVar = this.f2734e.get();
                if (bVar != null) {
                    textPaint.drawableState = bVar.getState();
                }
                dVar.c(context, textPaint, aVar);
                this.f2733d = true;
            }
            b bVar2 = this.f2734e.get();
            if (bVar2 != null) {
                bVar2.a();
                bVar2.onStateChange(bVar2.getState());
            }
        }
    }
}
