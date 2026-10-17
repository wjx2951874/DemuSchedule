package n2;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import androidx.navigation.s;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final s f3121a;

    /* renamed from: b, reason: collision with root package name */
    public final s f3122b;
    public final s c;

    /* renamed from: d, reason: collision with root package name */
    public final s f3123d;

    /* renamed from: e, reason: collision with root package name */
    public final c f3124e;

    /* renamed from: f, reason: collision with root package name */
    public final c f3125f;
    public final c g;

    /* renamed from: h, reason: collision with root package name */
    public final c f3126h;

    /* renamed from: i, reason: collision with root package name */
    public final e f3127i;

    /* renamed from: j, reason: collision with root package name */
    public final e f3128j;

    /* renamed from: k, reason: collision with root package name */
    public final e f3129k;

    /* renamed from: l, reason: collision with root package name */
    public final e f3130l;

    public i() {
        this.f3121a = new h();
        this.f3122b = new h();
        this.c = new h();
        this.f3123d = new h();
        this.f3124e = new n2.a(0.0f);
        this.f3125f = new n2.a(0.0f);
        this.g = new n2.a(0.0f);
        this.f3126h = new n2.a(0.0f);
        this.f3127i = new e();
        this.f3128j = new e();
        this.f3129k = new e();
        this.f3130l = new e();
    }

    public static a a(Context context, int i4, int i5, n2.a aVar) {
        if (i5 != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i4);
            i4 = i5;
            context = contextThemeWrapper;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i4, s.f1226u0);
        try {
            int i6 = obtainStyledAttributes.getInt(0, 0);
            int i7 = obtainStyledAttributes.getInt(3, i6);
            int i8 = obtainStyledAttributes.getInt(4, i6);
            int i9 = obtainStyledAttributes.getInt(2, i6);
            int i10 = obtainStyledAttributes.getInt(1, i6);
            c c = c(obtainStyledAttributes, 5, aVar);
            c c4 = c(obtainStyledAttributes, 8, c);
            c c5 = c(obtainStyledAttributes, 9, c);
            c c6 = c(obtainStyledAttributes, 7, c);
            c c7 = c(obtainStyledAttributes, 6, c);
            a aVar2 = new a();
            s q4 = s.q(i7);
            aVar2.f3131a = q4;
            float b4 = a.b(q4);
            if (b4 != -1.0f) {
                aVar2.f3134e = new n2.a(b4);
            }
            aVar2.f3134e = c4;
            s q5 = s.q(i8);
            aVar2.f3132b = q5;
            float b5 = a.b(q5);
            if (b5 != -1.0f) {
                aVar2.f3135f = new n2.a(b5);
            }
            aVar2.f3135f = c5;
            s q6 = s.q(i9);
            aVar2.c = q6;
            float b6 = a.b(q6);
            if (b6 != -1.0f) {
                aVar2.g = new n2.a(b6);
            }
            aVar2.g = c6;
            s q7 = s.q(i10);
            aVar2.f3133d = q7;
            float b7 = a.b(q7);
            if (b7 != -1.0f) {
                aVar2.f3136h = new n2.a(b7);
            }
            aVar2.f3136h = c7;
            return aVar2;
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static a b(Context context, AttributeSet attributeSet, int i4, int i5) {
        n2.a aVar = new n2.a(0);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.f1217o0, i4, i5);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(1, 0);
        obtainStyledAttributes.recycle();
        return a(context, resourceId, resourceId2, aVar);
    }

    public static c c(TypedArray typedArray, int i4, c cVar) {
        TypedValue peekValue = typedArray.peekValue(i4);
        if (peekValue == null) {
            return cVar;
        }
        int i5 = peekValue.type;
        return i5 == 5 ? new n2.a(TypedValue.complexToDimensionPixelSize(peekValue.data, typedArray.getResources().getDisplayMetrics())) : i5 == 6 ? new g(peekValue.getFraction(1.0f, 1.0f)) : cVar;
    }

    public final boolean d(RectF rectF) {
        boolean z3 = this.f3130l.getClass().equals(e.class) && this.f3128j.getClass().equals(e.class) && this.f3127i.getClass().equals(e.class) && this.f3129k.getClass().equals(e.class);
        float a4 = this.f3124e.a(rectF);
        return z3 && ((this.f3125f.a(rectF) > a4 ? 1 : (this.f3125f.a(rectF) == a4 ? 0 : -1)) == 0 && (this.f3126h.a(rectF) > a4 ? 1 : (this.f3126h.a(rectF) == a4 ? 0 : -1)) == 0 && (this.g.a(rectF) > a4 ? 1 : (this.g.a(rectF) == a4 ? 0 : -1)) == 0) && ((this.f3122b instanceof h) && (this.f3121a instanceof h) && (this.c instanceof h) && (this.f3123d instanceof h));
    }

    public final i e(float f4) {
        a aVar = new a(this);
        aVar.f3134e = new n2.a(f4);
        aVar.f3135f = new n2.a(f4);
        aVar.g = new n2.a(f4);
        aVar.f3136h = new n2.a(f4);
        return new i(aVar);
    }

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public s f3131a;

        /* renamed from: b, reason: collision with root package name */
        public s f3132b;
        public s c;

        /* renamed from: d, reason: collision with root package name */
        public s f3133d;

        /* renamed from: e, reason: collision with root package name */
        public c f3134e;

        /* renamed from: f, reason: collision with root package name */
        public c f3135f;
        public c g;

        /* renamed from: h, reason: collision with root package name */
        public c f3136h;

        /* renamed from: i, reason: collision with root package name */
        public final e f3137i;

        /* renamed from: j, reason: collision with root package name */
        public final e f3138j;

        /* renamed from: k, reason: collision with root package name */
        public final e f3139k;

        /* renamed from: l, reason: collision with root package name */
        public final e f3140l;

        public a() {
            this.f3131a = new h();
            this.f3132b = new h();
            this.c = new h();
            this.f3133d = new h();
            this.f3134e = new n2.a(0.0f);
            this.f3135f = new n2.a(0.0f);
            this.g = new n2.a(0.0f);
            this.f3136h = new n2.a(0.0f);
            this.f3137i = new e();
            this.f3138j = new e();
            this.f3139k = new e();
            this.f3140l = new e();
        }

        public static float b(s sVar) {
            if (sVar instanceof h) {
                return ((h) sVar).f3120c1;
            }
            if (sVar instanceof d) {
                return ((d) sVar).f3082c1;
            }
            return -1.0f;
        }

        public final i a() {
            return new i(this);
        }

        public a(i iVar) {
            this.f3131a = new h();
            this.f3132b = new h();
            this.c = new h();
            this.f3133d = new h();
            this.f3134e = new n2.a(0.0f);
            this.f3135f = new n2.a(0.0f);
            this.g = new n2.a(0.0f);
            this.f3136h = new n2.a(0.0f);
            this.f3137i = new e();
            this.f3138j = new e();
            this.f3139k = new e();
            this.f3140l = new e();
            this.f3131a = iVar.f3121a;
            this.f3132b = iVar.f3122b;
            this.c = iVar.c;
            this.f3133d = iVar.f3123d;
            this.f3134e = iVar.f3124e;
            this.f3135f = iVar.f3125f;
            this.g = iVar.g;
            this.f3136h = iVar.f3126h;
            this.f3137i = iVar.f3127i;
            this.f3138j = iVar.f3128j;
            this.f3139k = iVar.f3129k;
            this.f3140l = iVar.f3130l;
        }
    }

    public i(a aVar) {
        this.f3121a = aVar.f3131a;
        this.f3122b = aVar.f3132b;
        this.c = aVar.c;
        this.f3123d = aVar.f3133d;
        this.f3124e = aVar.f3134e;
        this.f3125f = aVar.f3135f;
        this.g = aVar.g;
        this.f3126h = aVar.f3136h;
        this.f3127i = aVar.f3137i;
        this.f3128j = aVar.f3138j;
        this.f3129k = aVar.f3139k;
        this.f3130l = aVar.f3140l;
    }
}
